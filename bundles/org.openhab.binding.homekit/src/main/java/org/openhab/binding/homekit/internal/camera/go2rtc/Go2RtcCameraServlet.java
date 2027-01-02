/*
 * Copyright (c) 2010-2027 Contributors to the openHAB project
 *
 * See the NOTICE file(s) distributed with this work for additional
 * information.
 *
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Public License 2.0 which is available at
 * http://www.eclipse.org/legal/epl-2.0
 *
 * SPDX-License-Identifier: EPL-2.0
 */
package org.openhab.binding.homekit.internal.camera.go2rtc;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.Instant;
import java.util.Dictionary;
import java.util.Hashtable;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.core.auth.AuthenticationException;
import org.openhab.core.io.rest.auth.AnonymousUserSecurityContext;
import org.openhab.core.io.rest.auth.AuthFilter;
import org.openhab.core.net.HttpServiceUtil;
import org.openhab.core.net.NetworkAddressService;
import org.osgi.framework.BundleContext;
import org.osgi.framework.ServiceRegistration;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;
import org.osgi.service.component.annotations.Reference;
import org.osgi.service.component.annotations.ReferenceCardinality;
import org.osgi.service.component.annotations.ReferencePolicy;
import org.osgi.service.servlet.whiteboard.HttpWhiteboardConstants;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import jakarta.servlet.Servlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.ws.rs.core.HttpHeaders;
import jakarta.ws.rs.core.SecurityContext;

/**
 * Serves the browser viewer of a HomeKit camera on openHAB's own origin. A GET opens the camera stream on demand and
 * returns a viewer page; the page posts its WebRTC offer back to this servlet, which relays it to go2rtc. The browser
 * therefore never contacts go2rtc directly, so its certificate and scheme do not matter to the browser.
 *
 * @author Andrew Fiddian-Green - Initial contribution
 */
@NonNullByDefault
@Component(immediate = true, service = { Servlet.class, Go2RtcCameraServlet.class }, property = {
        HttpWhiteboardConstants.HTTP_WHITEBOARD_SERVLET_PATTERN + "=" + Go2RtcCameraServlet.PATH + "/*",
        HttpWhiteboardConstants.HTTP_WHITEBOARD_SERVLET_NAME + "=homekit-camera",
        // The Main UI context also owns "/". Without this select the UI servlet handles a camera path the default
        // context did not claim, sendError(404)s, and its error page replaces the response with the UI not-found page.
        HttpWhiteboardConstants.HTTP_WHITEBOARD_CONTEXT_SELECT + "=" + Go2RtcCameraServlet.UI_OR_DEFAULT_CONTEXT,
        "service.ranking:Integer=100" })
public class Go2RtcCameraServlet extends HttpServlet {

    private final Logger logger = LoggerFactory.getLogger(Go2RtcCameraServlet.class);

    /**
     * Provides the viewer of one camera, starting the camera stream if necessary.
     */
    public interface BrowserStreamProvider {

        /**
         * How the viewer of this camera asks for openHAB credentials.
         */
        enum CredentialsPolicy {
            /** Follow API Security: Implicit User Role and Trusted Networks grant anonymous access. */
            DEFAULT,
            /** Always prompt for credentials, even when API Security allows anonymous access. */
            ALWAYS,
            /** Never prompt for credentials, even when API Security refuses anonymous access. */
            NEVER
        }

        /**
         * The credentials policy of this camera.
         */
        default CredentialsPolicy getCredentialsPolicy() {
            return CredentialsPolicy.DEFAULT;
        }

        /**
         * Opens the camera stream for a browser and waits until it is available.
         *
         * @return true if the stream is available, false if it could not be opened in time
         * @throws InterruptedException if the waiting thread is interrupted
         */
        boolean openBrowserStream() throws InterruptedException;

        /**
         * Exchanges the browser's WebRTC offer for an answer from go2rtc.
         *
         * @param offer the browser's SDP offer
         * @return the SDP answer, or null if go2rtc rejects the offer because the stream is not open
         * @throws IOException if go2rtc cannot be reached
         */
        @Nullable
        String answerBrowserOffer(String offer) throws IOException;

        /**
         * Exchanges the browser's WebRTC offer, carrying the browser microphone, for an answer from go2rtc. go2rtc
         * publishes the microphone audio to the camera talk stream.
         *
         * @param offer the browser's SDP offer
         * @return the SDP answer, or null if go2rtc rejects the offer because the stream is not open
         * @throws IOException if go2rtc cannot be reached
         */
        @Nullable
        String answerBrowserTalkOffer(String offer) throws IOException;
    }

    public static final String PATH = "/homekit/camera";

    private static final Duration LOGIN_FAILURE_COOLDOWN = Duration.ofSeconds(2);
    private static final int MAX_TRACKED_CLIENTS = 1000;
    private static final String WEBRTC_SUFFIX = "/webrtc";
    private static final String TALK_SUFFIX = "/talk";
    /** Header accepted by {@link AuthFilter} in addition to {@code Authorization}. */
    private static final String OPENHAB_TOKEN_HEADER = "X-OPENHAB-TOKEN";
    private static final String HTTPS_REQUIRED = "HTTPS is required";
    private static final Pattern CAMERA_UID_KEY = Pattern.compile("[A-Za-z0-9._-]+");

    protected static final String UI_OR_DEFAULT_CONTEXT = "(|(osgi.http.whiteboard.context.name=default)"
            + "(osgi.http.whiteboard.context.name=org.openhab.ui.context))";

    private static final String VIEWER_PAGE = """
            <!DOCTYPE html>
            <html>
            <head>
            <meta charset="utf-8">
            <meta name="viewport" content="width=device-width, initial-scale=1">
            <title>Camera</title>
            <style>
            html, body { margin: 0; height: 100%; overflow: hidden; background: #000; color: #fff; font-family: sans-serif; }
            video { position: absolute; inset: 0; width: 100%; height: 100%; object-fit: cover; }
            body.whole video { object-fit: contain; }
            .control { position: absolute; transition: opacity 0.3s; }
            body.idle .control { opacity: 0; pointer-events: none; }
            .button { box-sizing: border-box; width: 3.25rem; height: 3.25rem; padding: 0; border: 0; border-radius: 50%; background: rgba(0, 0, 0, 0.6); color: #fff; font-size: 1.25rem; display: flex; align-items: center; justify-content: center; cursor: pointer; }
            .button:disabled { opacity: 0.4; cursor: default; }
            .button svg { width: 60%; height: 60%; fill: none; stroke: currentColor; stroke-width: 2; stroke-linecap: round; stroke-linejoin: round; }
            .button.active { background: #c62828; }
            #talk { left: 50%; bottom: 1rem; transform: translateX(-50%); }
            #fit { left: 0.6rem; top: 0.6rem; }
            #speaker { right: 0.6rem; top: calc(50% + 2.5rem); }
            #speaker.muted .wave, #speaker:not(.muted) .slash { display: none; }
            #volume-wrap { right: 0.6rem; top: calc(50% - 6rem); width: 2.5rem; height: 8rem; }
            #volume { position: absolute; left: 50%; top: 50%; width: 8rem; margin: 0; transform: translate(-50%, -50%) rotate(-90deg); }
            #message { position: absolute; left: 0; right: 0; top: 50%; transform: translateY(-50%); padding: 0 1rem; text-align: center; pointer-events: none; }
            body:not(.watch) .watch-only { display: none; }
            body.watch .button { width: 2.75rem; height: 2.75rem; }
            body.watch #volume-wrap { display: none; }
            body.watch #fit { left: 50%; top: 8%; transform: translateX(-50%); }
            body.watch #talk { bottom: 8%; }
            body.watch #speaker { left: 8%; right: auto; top: 50%; transform: translateY(-50%); }
            body.watch #volume-up { right: 8%; top: 36%; transform: translateY(-50%); }
            body.watch #volume-down { right: 8%; top: 64%; transform: translateY(-50%); }
            </style>
            </head>
            <body>
            <video id="video" autoplay muted playsinline></video>
            <button id="fit" class="control button" type="button" aria-label="Show whole picture" aria-pressed="false">
            <svg viewBox="0 0 24 24"><path d="M4 9V4h5M15 4h5v5M20 15v5h-5M9 20H4v-5"/></svg>
            </button>
            <div id="volume-wrap" class="control"><input id="volume" type="range" min="0" max="100" value="100" aria-label="Volume"></div>
            <button id="speaker" class="control button" type="button" aria-label="Unmute">
            <svg viewBox="0 0 24 24"><path d="M4 9h3l5-4v14l-5-4H4z"/><path class="wave" d="M16 9a4 4 0 0 1 0 6"/><path class="slash" d="M16 9l5 6M21 9l-5 6"/></svg>
            </button>
            <button id="volume-up" class="control button watch-only" type="button" aria-label="Volume up">+</button>
            <button id="volume-down" class="control button watch-only" type="button" aria-label="Volume down">&minus;</button>
            <button id="talk" class="control button" type="button" aria-label="Talk" aria-pressed="false" disabled>
            <svg viewBox="0 0 24 24"><rect x="9" y="3" width="6" height="11" rx="3"/><path d="M5 11a7 7 0 0 0 14 0M12 18v3"/></svg>
            </button>
            <div id="message"></div>
            <script>
            (() => {
              const base = location.pathname.endsWith('/') ? location.pathname.slice(0, -1) : location.pathname;
              const video = document.getElementById('video');
              const talkButton = document.getElementById('talk');
              const message = document.getElementById('message');
              const speaker = document.getElementById('speaker');
              const volume = document.getElementById('volume');
              const fit = document.getElementById('fit');

              const shortSide = Math.min(window.innerWidth, window.innerHeight);
              const longSide = Math.max(window.innerWidth, window.innerHeight);
              const layout = new URLSearchParams(location.search).get('layout');
              const watch = layout === 'watch' || (layout !== 'wide' && shortSide < 480 && shortSide >= longSide * 0.9);
              document.body.classList.toggle('watch', watch);
              document.body.classList.toggle('whole', !watch);
              fit.setAttribute('aria-pressed', String(!watch));

              const exchange = async (pc, path) => {
                await pc.setLocalDescription(await pc.createOffer());
                await new Promise((resolve) => {
                  if (pc.iceGatheringState === 'complete') { resolve(); return; }
                  const timer = setTimeout(resolve, 3000);
                  pc.addEventListener('icegatheringstatechange', () => {
                    if (pc.iceGatheringState === 'complete') { clearTimeout(timer); resolve(); }
                  });
                });
                if (pc.signalingState === 'closed') { return; }
                const response = await fetch(base + path, {
                  method: 'POST',
                  headers: { 'Content-Type': 'application/sdp' },
                  body: pc.localDescription.sdp
                });
                if (!response.ok) { throw new Error('HTTP ' + response.status); }
                const answer = await response.text();
                if (pc.signalingState !== 'closed') { await pc.setRemoteDescription({ type: 'answer', sdp: answer }); }
              };

              let talk = null;
              let session = 0;
              let listen = null;
              let hideTimer = 0;

              const setTalkState = (on) => {
                talkButton.classList.toggle('active', on);
                talkButton.setAttribute('aria-pressed', String(on));
                talkButton.setAttribute('aria-label', on ? 'Stop talk' : 'Talk');
              };
              const stopTalk = () => {
                if (talk) {
                  talk.stream.getTracks().forEach((track) => track.stop());
                  talk.pc.close();
                  talk = null;
                }
                setTalkState(false);
              };
              if (navigator.mediaDevices && navigator.mediaDevices.getUserMedia) {
                talkButton.disabled = false;
                talkButton.addEventListener('click', async () => {
                  if (talk) { stopTalk(); return; }
                  const started = session;
                  const pc = new RTCPeerConnection({});
                  talkButton.disabled = true;
                  try {
                    const stream = await navigator.mediaDevices.getUserMedia({ audio: true });
                    if (started !== session) {
                      stream.getTracks().forEach((track) => track.stop());
                      pc.close();
                      return;
                    }
                    talk = { pc, stream };
                    // sendonly, because go2rtc treats a sendrecv audio offer as a viewer and rejects it when no producer exists
                    stream.getAudioTracks().forEach((track) => pc.addTransceiver(track, { direction: 'sendonly', streams: [stream] }));
                    setTalkState(true);
                    message.textContent = '';
                    await exchange(pc, '/talk');
                  } catch (e) {
                    message.textContent = 'Talk failed: ' + e.message;
                    pc.close();
                    stopTalk();
                  } finally {
                    talkButton.disabled = false;
                  }
                });
              } else {
                message.textContent = 'Talk requires a secure (HTTPS) connection';
              }

              const start = async () => {
                if (listen) { return; }
                const started = session;
                const pc = new RTCPeerConnection({});
                const media = new MediaStream();
                pc.ontrack = (event) => media.addTrack(event.track);
                listen = pc;
                video.srcObject = media;
                video.muted = true;
                message.textContent = '';
                pc.addTransceiver('video', { direction: 'recvonly' });
                pc.addTransceiver('audio', { direction: 'recvonly' });
                try {
                  await exchange(pc, '/webrtc');
                } catch (e) {
                  if (started === session) { message.textContent = 'Camera stream unavailable: ' + e.message; }
                  if (listen === pc) { listen = null; }
                  pc.close();
                }
              };
              const stop = () => {
                session++;
                if (listen) { listen.close(); listen = null; }
                video.srcObject = null;
                stopTalk();
              };

              const showControls = () => {
                document.body.classList.remove('idle');
                clearTimeout(hideTimer);
                hideTimer = setTimeout(() => { if (!talk) { document.body.classList.add('idle'); } }, 3000);
              };
              ['pointerdown', 'pointermove', 'keydown', 'focusin'].forEach((type) => document.addEventListener(type, showControls));
              showControls();

              const setVolume = (value) => {
                video.volume = Math.min(1, Math.max(0, value));
                video.muted = video.volume === 0;
                volume.value = String(Math.round(video.volume * 100));
                updateSpeaker();
              };
              const updateSpeaker = () => {
                const silent = video.muted || video.volume === 0;
                speaker.classList.toggle('muted', silent);
                speaker.setAttribute('aria-label', silent ? 'Unmute' : 'Mute');
              };
              video.addEventListener('volumechange', updateSpeaker);
              speaker.addEventListener('click', () => {
                if (video.muted) { setVolume(video.volume || 1); } else { video.muted = true; updateSpeaker(); }
              });
              volume.addEventListener('input', () => setVolume(Number(volume.value) / 100));
              document.getElementById('volume-up').addEventListener('click', () => setVolume(video.volume + 0.1));
              document.getElementById('volume-down').addEventListener('click', () => setVolume(video.volume - 0.1));
              fit.addEventListener('click', () => {
                fit.setAttribute('aria-pressed', String(document.body.classList.toggle('whole')));
              });
              updateSpeaker();

              document.addEventListener('visibilitychange', () => {
                if (document.hidden) { stop(); } else { start(); }
              });
              window.addEventListener('pagehide', stop);
              if (!document.hidden) { start(); }
            })();
            </script>
            </body>
            </html>
            """;

    private static final long serialVersionUID = 1L;

    private final Map<String, BrowserStreamProvider> providers = new ConcurrentHashMap<>();
    private final Map<String, ServiceRegistration<Servlet>> aliases = new ConcurrentHashMap<>();
    private final NetworkAddressService networkAddressService;
    private final BundleContext bundleContext;
    private final Map<String, Instant> lastLoginFailures = new ConcurrentHashMap<>();
    private volatile @Nullable AuthFilter authFilter;

    @Activate
    public Go2RtcCameraServlet(@Reference NetworkAddressService networkAddressService, BundleContext bundleContext) {
        this.networkAddressService = networkAddressService;
        this.bundleContext = bundleContext;
    }

    @Reference(cardinality = ReferenceCardinality.OPTIONAL, policy = ReferencePolicy.DYNAMIC)
    protected void setAuthFilter(AuthFilter authFilter) {
        this.authFilter = authFilter;
    }

    protected void unsetAuthFilter(AuthFilter authFilter) {
        if (Objects.equals(this.authFilter, authFilter)) {
            this.authFilter = null;
        }
    }

    /**
     * Returns the openHAB URL that serves the viewer of the given camera.
     *
     * @param cameraUidKey the uid the camera is registered under
     * @return the URL, or null if the openHAB address or HTTP port cannot be determined
     */
    public @Nullable String viewerUrl(String cameraUidKey) {
        String ipAddress = networkAddressService.getPrimaryIpv4HostAddress();
        if (ipAddress == null) {
            return null;
        }
        int httpsPort = HttpServiceUtil.getHttpServicePortSecure(bundleContext);
        if (httpsPort != -1) {
            return "https://" + ipAddress + ":" + httpsPort + PATH + "/" + cameraUidKey;
        }
        int port = HttpServiceUtil.getHttpServicePort(bundleContext);
        if (port == -1) {
            return null;
        }
        return "http://" + ipAddress + ":" + port + PATH + "/" + cameraUidKey;
    }

    public synchronized void addProvider(String cameraUidKey, BrowserStreamProvider provider) {
        providers.put(cameraUidKey, provider);
        registerAlias(cameraUidKey);
    }

    public synchronized void removeProvider(String cameraUidKey, BrowserStreamProvider provider) {
        if (!providers.remove(cameraUidKey, provider)) {
            return;
        }
        ServiceRegistration<Servlet> registration = aliases.remove(cameraUidKey);
        if (registration != null) {
            try {
                registration.unregister();
            } catch (IllegalStateException e) {
                // The whiteboard already dropped the registration.
            }
        }
    }

    @Deactivate
    synchronized void deactivate() {
        aliases.values().forEach(registration -> {
            try {
                registration.unregister();
            } catch (IllegalStateException e) {
                // The whiteboard already dropped the registration.
            }
        });
        aliases.clear();
        providers.clear();
    }

    /**
     * Registers an exact path for this camera in the default and Main UI HTTP contexts. The UI servlet is mapped to
     * {@code /*} in the UI context; an exact camera path wins over that mapping, so the UI cannot answer the URL with
     * its not-found page.
     */
    private void registerAlias(String cameraUidKey) {
        if (!CAMERA_UID_KEY.matcher(cameraUidKey).matches()) {
            return;
        }
        if (aliases.containsKey(cameraUidKey)) {
            return;
        }
        Dictionary<String, Object> props = new Hashtable<>();
        String path = PATH + "/" + cameraUidKey;
        props.put(HttpWhiteboardConstants.HTTP_WHITEBOARD_SERVLET_PATTERN, new String[] { path, path + "/*" });
        props.put(HttpWhiteboardConstants.HTTP_WHITEBOARD_SERVLET_NAME, "homekit-camera-" + cameraUidKey);
        props.put(HttpWhiteboardConstants.HTTP_WHITEBOARD_CONTEXT_SELECT, UI_OR_DEFAULT_CONTEXT);
        props.put("service.ranking", Integer.valueOf(100));
        try {
            ServiceRegistration<Servlet> registration = bundleContext.registerService(Servlet.class, new CameraAlias(),
                    props);
            if (registration != null) {
                aliases.put(cameraUidKey, registration);
            }
        } catch (IllegalStateException e) {
            // The bundle is stopping.
        }
    }

    private final class CameraAlias extends HttpServlet {

        private static final long serialVersionUID = 1L;

        @Override
        @NonNullByDefault({})
        protected void service(HttpServletRequest request, HttpServletResponse response)
                throws ServletException, IOException {
            Go2RtcCameraServlet.this.service(request, response);
        }
    }

    @Override
    @NonNullByDefault({})
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        BrowserStreamProvider provider = providerFor(request, null);
        if (provider == null) {
            reject(response, HttpServletResponse.SC_NOT_FOUND);
            logger.debug("doGet() error code={}", HttpServletResponse.SC_NOT_FOUND);
            return;
        }
        if (!authorized(request, response, provider)) {
            logger.debug("doGet() not authorized");
            return;
        }
        boolean available;
        try {
            available = provider.openBrowserStream();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            reject(response, HttpServletResponse.SC_SERVICE_UNAVAILABLE);
            logger.debug("doGet() error code={}", HttpServletResponse.SC_SERVICE_UNAVAILABLE);
            return;
        }
        if (!available) {
            reject(response, HttpServletResponse.SC_SERVICE_UNAVAILABLE);
            logger.debug("doGet() error code={}", HttpServletResponse.SC_SERVICE_UNAVAILABLE);
            return;
        }
        response.setStatus(HttpServletResponse.SC_OK);
        response.setContentType("text/html;charset=UTF-8");
        response.setHeader("Cache-Control", "no-store");
        response.getWriter().write(VIEWER_PAGE);
        logger.debug("doGet() response code={}", HttpServletResponse.SC_OK);
    }

    @Override
    @NonNullByDefault({})
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String pathInfo = request.getPathInfo();
        boolean talk = pathInfo != null && pathInfo.endsWith(TALK_SUFFIX);
        String suffix = talk ? TALK_SUFFIX : WEBRTC_SUFFIX;
        if (pathInfo == null || (!talk && !pathInfo.endsWith(WEBRTC_SUFFIX))) {
            reject(response, HttpServletResponse.SC_NOT_FOUND);
            logger.debug("doPost() error code={}", HttpServletResponse.SC_NOT_FOUND);
            return;
        }
        BrowserStreamProvider provider = providerFor(request,
                pathInfo.substring(0, pathInfo.length() - suffix.length()));
        if (provider == null) {
            reject(response, HttpServletResponse.SC_NOT_FOUND);
            logger.debug("doPost() error code={}", HttpServletResponse.SC_NOT_FOUND);
            return;
        }
        if (!authorized(request, response, provider)) {
            logger.debug("doPost() not authorized");
            return;
        }
        final int maxOfferBytes = 64 * 1024;
        byte[] offerBytes = request.getInputStream().readNBytes(maxOfferBytes + 1);
        if (offerBytes.length > maxOfferBytes) {
            reject(response, HttpServletResponse.SC_REQUEST_ENTITY_TOO_LARGE);
            logger.debug("doPost() error code={}", HttpServletResponse.SC_REQUEST_ENTITY_TOO_LARGE);
            return;
        }
        String offer = new String(offerBytes, StandardCharsets.UTF_8);
        String answer;
        try {
            answer = talk ? provider.answerBrowserTalkOffer(offer) : provider.answerBrowserOffer(offer);
        } catch (IOException e) {
            reject(response, HttpServletResponse.SC_BAD_GATEWAY);
            logger.debug("doPost() error code={}", HttpServletResponse.SC_BAD_GATEWAY);
            return;
        }
        if (answer == null) {
            reject(response, HttpServletResponse.SC_SERVICE_UNAVAILABLE);
            logger.debug("doPost() error code={}", HttpServletResponse.SC_SERVICE_UNAVAILABLE);
            return;
        }
        response.setStatus(HttpServletResponse.SC_OK);
        response.setContentType("application/sdp");
        response.setHeader("Cache-Control", "no-store");
        response.getWriter().write(answer);
        logger.debug("doPost() response code={}", HttpServletResponse.SC_OK);
    }

    /**
     * Applies openHAB API Security to the request. Implicit User Role and Trusted Networks are accepted unless the
     * camera policy is {@link BrowserStreamProvider.CredentialsPolicy#ALWAYS}, in which case an anonymous context is
     * refused. A browser answers the Basic challenge with its own login dialog; an API token entered as the user name
     * with an empty password is also accepted, see {@link AuthFilter}. Credentials are challenged for and accepted only
     * over HTTPS. Under {@link BrowserStreamProvider.CredentialsPolicy#NEVER} the request is always allowed and never
     * challenged. The request is refused if the authentication service is unavailable.
     * 
     * @return true if the request may proceed; otherwise the response has been completed
     */
    private boolean authorized(HttpServletRequest request, HttpServletResponse response, BrowserStreamProvider provider)
            throws IOException {
        AuthFilter filter = this.authFilter;
        if (filter == null) {
            reject(response, HttpServletResponse.SC_SERVICE_UNAVAILABLE);
            logger.debug("authorized() authentication service unavailable");
            return false;
        }
        boolean secure = request.isSecure();
        boolean presentedCredentials = presentedCredentials(request);
        // Do not parse credentials that arrived in clear text, even if API Security would allow anonymous access.
        if (!secure && presentedCredentials) {
            return rejectInsecure(response, "refusing credentials on an insecure connection");
        }
        BrowserStreamProvider.CredentialsPolicy policy = provider.getCredentialsPolicy();
        boolean requireLogin = policy == BrowserStreamProvider.CredentialsPolicy.ALWAYS;
        String client = request.getRemoteAddr();
        if ((requireLogin || presentedCredentials) && loginFailureCoolingDown(client)) {
            reject(response, 429); // Too Many Requests
            return false;
        }
        SecurityContext context = null;
        boolean failed = false;
        try {
            context = filter.getSecurityContext(request, false);
        } catch (AuthenticationException | IllegalArgumentException e) {
            failed = true;
            logger.debug("authorized() invalid credentials from {}: {}", client, e.getMessage());
        }
        if (failed) {
            recordLoginFailure(client);
        }
        if (accessGranted(context, requireLogin)) {
            // A real user context was built from credentials, so accept it only over HTTPS.
            if (!secure && !(context instanceof AnonymousUserSecurityContext)) {
                return rejectInsecure(response, "refusing an authenticated session on an insecure connection");
            }
            return true;
        }
        if (policy == BrowserStreamProvider.CredentialsPolicy.NEVER) {
            return true;
        }
        if (!secure) {
            return rejectInsecure(response, "HTTPS required before challenging for credentials");
        }
        response.setHeader("WWW-Authenticate", "Basic realm=\"openHAB camera\", charset=\"UTF-8\"");
        reject(response, HttpServletResponse.SC_UNAUTHORIZED);
        return false;
    }

    private boolean rejectInsecure(HttpServletResponse response, String reason) throws IOException {
        reject(response, HttpServletResponse.SC_FORBIDDEN, HTTPS_REQUIRED);
        logger.debug("authorized() {}", reason);
        return false;
    }

    /**
     * Returns whether API Security produced a context that is sufficient for this camera.
     *
     * @param context the context from API Security, or null when access was not granted
     * @param requireLogin true when an anonymous context must be refused
     * @return true when the request may proceed
     */
    private static boolean accessGranted(@Nullable SecurityContext context, boolean requireLogin) {
        if (context == null || (requireLogin && context instanceof AnonymousUserSecurityContext)) {
            return false;
        }
        return true;
    }

    private static boolean presentedCredentials(HttpServletRequest request) {
        return request.getHeader(HttpHeaders.AUTHORIZATION) != null || request.getHeader(OPENHAB_TOKEN_HEADER) != null;
    }

    private boolean loginFailureCoolingDown(@Nullable String client) {
        Instant lastFailure = client == null ? null : lastLoginFailures.get(client);
        return lastFailure != null && lastFailure.plus(LOGIN_FAILURE_COOLDOWN).isAfter(Instant.now());
    }

    private void recordLoginFailure(@Nullable String client) {
        if (client == null) {
            return;
        }
        if (lastLoginFailures.size() > MAX_TRACKED_CLIENTS) {
            Instant expiry = Instant.now().minus(LOGIN_FAILURE_COOLDOWN);
            lastLoginFailures.values().removeIf(time -> time.isBefore(expiry));
        }
        lastLoginFailures.put(client, Instant.now());
    }

    /**
     * Sets the status without {@link HttpServletResponse#sendError(int)}. sendError dispatches to the Main UI 404
     * error page, which replaces this response with the UI not-found page.
     */
    private static void reject(HttpServletResponse response, int status) throws IOException {
        reject(response, status, "camera stream not available");
    }

    private static void reject(HttpServletResponse response, int status, String message) throws IOException {
        response.setStatus(status);
        response.setContentType("text/plain;charset=UTF-8");
        response.setHeader("Cache-Control", "no-store");
        response.getWriter().write(message);
    }

    /**
     * Returns the provider for the camera uid in the request. {@code pathInfoOverride} is the path info with a
     * {@code /webrtc} or {@code /talk} suffix removed. An exact servlet mapping leaves path info empty, so the ID is
     * also taken from the request URI.
     */
    private @Nullable BrowserStreamProvider providerFor(HttpServletRequest request, @Nullable String pathInfoOverride) {
        String cameraUidKey = cameraUidKey(pathInfoOverride != null ? pathInfoOverride : request.getPathInfo());
        if (cameraUidKey == null) {
            cameraUidKey = cameraUidKey(requestUriPath(request));
        }
        return cameraUidKey == null ? null : providers.get(cameraUidKey);
    }

    private static @Nullable String cameraUidKey(@Nullable String path) {
        if (path == null) {
            return null;
        }
        int camera = path.indexOf(PATH + "/");
        String uidKey = camera >= 0 ? path.substring(camera + PATH.length() + 1)
                : path.startsWith("/") ? path.substring(1) : path;
        int slash = uidKey.indexOf('/');
        if (slash >= 0) {
            uidKey = uidKey.substring(0, slash);
        }
        return uidKey.isEmpty() ? null : uidKey;
    }

    private static @Nullable String requestUriPath(HttpServletRequest request) {
        String uri = request.getRequestURI();
        if (uri == null) {
            return null;
        }
        String contextPath = request.getContextPath();
        if (contextPath != null && !contextPath.isEmpty() && uri.startsWith(contextPath)) {
            return uri.substring(contextPath.length());
        }
        return uri;
    }
}
