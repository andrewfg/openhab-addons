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
package org.openhab.binding.shelly.internal.manager;

import static org.openhab.binding.shelly.internal.ShellyBindingConstants.COIOT_MULTICAST;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.I18N_ACTION_RESTART_INFO;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.I18N_OFFLINE_STATUS_ERROR_RESTARTED;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.KEY_LOG;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.KEY_LOG1;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.LABEL_CHECK_FOR_UPDATE;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.LABEL_DISABLE_BLUETOOTH;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.LABEL_DISABLE_CLOUD;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.LABEL_DISABLE_DEBUG;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.LABEL_DISABLE_DEBUG_LOG_STREAMING;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.LABEL_DISABLE_ETHERNET;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.LABEL_DISABLE_RANGE_EXTENDER;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.LABEL_DISABLE_WIFI_RECOVERY;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.LABEL_DISABLE_WIFI_ROAMING;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.LABEL_ENABLE_BLUETOOTH;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.LABEL_ENABLE_CLOUD;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.LABEL_ENABLE_DEBUG;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.LABEL_ENABLE_DEBUG_LOG_STREAMING;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.LABEL_ENABLE_ETHERNET;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.LABEL_ENABLE_RANGE_EXTENDER;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.LABEL_ENABLE_WIFI_RECOVERY;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.LABEL_ENABLE_WIFI_ROAMING;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.LABEL_GET_DEBUG_LOG;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.LABEL_GET_DEBUG_LOG1;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.LABEL_OK;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.LABEL_OK_CAPS;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.LABEL_PROTECT_DEVICE;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.LABEL_REBOOT_DEVICE;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.LABEL_RECONNECT_WIFI;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.LABEL_RESET_STATISTICS;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.LABEL_SET_COIOT_MULTICAST_MODE;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.LABEL_SET_COIOT_PEER_MODE;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.MSG_ACTION_APROAMING_CONFIRM;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.MSG_ACTION_APROAMING_DISABLE;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.MSG_ACTION_APROAMING_ENABLE;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.MSG_ACTION_APROAMING_FAILED;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.MSG_ACTION_CHECKUPD_FAILED;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.MSG_ACTION_DEBUGLOG_CONFIRM;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.MSG_ACTION_DEBUGLOG_DISABLE;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.MSG_ACTION_DEBUGLOG_ENABLE;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.MSG_ACTION_DEBUGLOG_FAILED;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.MSG_ACTION_DEBUG_CONFIRM;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.MSG_ACTION_DEBUG_DISABLE;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.MSG_ACTION_DEBUG_ENABLE;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.MSG_ACTION_GETDEBUG_FAILED;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.MSG_ACTION_PROTECT_APPLIED;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.MSG_ACTION_PROTECT_APPLY_CONFIGURED;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.MSG_ACTION_PROTECT_ID_MISSING;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.MSG_ACTION_PROTECT_STATE;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.MSG_ACTION_RESETSTA_CONFIRM;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.MSG_ACTION_RESETSTA_FAILED;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.MSG_ACTION_RESETSTA_INFO;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.MSG_ACTION_RESET_CONFIRM;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.MSG_ACTION_RESET_WARNING;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.MSG_ACTION_RESSTATS_CONFIRM;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.MSG_ACTION_RESTART_CONFIRM;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.MSG_ACTION_SETBLUETOOTH_CONFIRM;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.MSG_ACTION_SETBLUETOOTH_DISABLE;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.MSG_ACTION_SETBLUETOOTH_ENABLE;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.MSG_ACTION_SETBLUETOOTH_FAILED;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.MSG_ACTION_SETCLOUD_CONFIG;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.MSG_ACTION_SETETHERNET_CONFIRM;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.MSG_ACTION_SETETHERNET_DISABLE;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.MSG_ACTION_SETETHERNET_ENABLE;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.MSG_ACTION_SETETHERNET_FAILED;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.MSG_ACTION_SETWIFIRANGEEXT_CONFIRM;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.MSG_ACTION_SETWIFIRANGEEXT_DISABLE;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.MSG_ACTION_SETWIFIRANGEEXT_ENABLE;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.MSG_ACTION_SETWIFIRANGEEXT_FAILED;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.MSG_ACTION_SETWIFIREC_CONFIRM;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.MSG_ACTION_SETWIFIREC_DISABLE;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.MSG_ACTION_SETWIFIREC_ENABLE;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.MSG_ACTION_SETWIFIREC_FAILED;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.MSG_COIOT_CURRENT_PEER;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.MSG_COIOT_MODE_MCAST;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.MSG_COIOT_MODE_NOT_SUPPORED;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.MSG_COIOT_MODE_PEER;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.MSG_COIOT_MULTICAST_NOT_SUPPORTED;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.MSG_COIOT_NEW_PEER;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.PROPERTY_SERVICE_NAME;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.VALUE_ENABLED;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.VALUE_NO;
import static org.openhab.binding.shelly.internal.ShellyBindingConstants.VALUE_YES;
import static org.openhab.binding.shelly.internal.api1.Shelly1ApiJsonDTO.SHELLY_COIOT_MCAST;
import static org.openhab.binding.shelly.internal.manager.ShellyManagerConstants.*;
import static org.openhab.binding.shelly.internal.util.ShellyUtils.*;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jetty.client.HttpClient;
import org.eclipse.jetty.http.HttpStatus;
import org.openhab.binding.shelly.internal.ShellyBindingConstants;
import org.openhab.binding.shelly.internal.ShellyHandlerFactory;
import org.openhab.binding.shelly.internal.api.ShellyApiException;
import org.openhab.binding.shelly.internal.api.ShellyApiInterface;
import org.openhab.binding.shelly.internal.api.ShellyDeviceProfile;
import org.openhab.binding.shelly.internal.api1.Shelly1ApiJsonDTO.ShellyOtaCheckResult;
import org.openhab.binding.shelly.internal.api1.Shelly1ApiJsonDTO.ShellySettingsLogin;
import org.openhab.binding.shelly.internal.api1.Shelly1CoapJSonDTO;
import org.openhab.binding.shelly.internal.api1.Shelly1HttpApi;
import org.openhab.binding.shelly.internal.config.ShellyApiConfiguration;
import org.openhab.binding.shelly.internal.handler.ShellyManagerInterface;
import org.openhab.binding.shelly.internal.provider.ShellyTranslationProvider;
import org.openhab.core.thing.ThingStatusDetail;
import org.osgi.service.cm.ConfigurationAdmin;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * {@link ShellyManagerActionPage} implements the Shelly Manager's action page
 *
 * @author Markus Michels - Initial contribution
 * @author Leo Siepel - Render device action results and logs safely
 */
@NonNullByDefault
public class ShellyManagerActionPage extends ShellyManagerPage {
    private final Logger logger = LoggerFactory.getLogger(ShellyManagerActionPage.class);

    public ShellyManagerActionPage(ConfigurationAdmin configurationAdmin, ShellyTranslationProvider translationProvider,
            HttpClient httpClient, String localIp, int localPort, ShellyHandlerFactory handlerFactory,
            ShellyManagerCache<String, FwRepoEntry> firmwareRepo, ShellyManagerCache<String, FwArchList> firmwareArch) {
        super(configurationAdmin, translationProvider, httpClient, localIp, localPort, handlerFactory, firmwareRepo,
                firmwareArch);
    }

    @Override
    public ShellyMgrResponse generateContent(String path, Map<String, String[]> parameters) throws ShellyApiException {
        String action = getUrlParm(parameters, URLPARM_ACTION);
        String uid = getUrlParm(parameters, URLPARM_UID);
        String update = getUrlParm(parameters, URLPARM_UPDATE);
        if (uid.isEmpty() || action.isEmpty()) {
            return new ShellyMgrResponse("Invalid action parameters.", HttpStatus.BAD_REQUEST_400);
        }

        Map<String, String> properties = new HashMap<>();
        properties.put(ATTRIBUTE_METATAG, "");
        properties.put(ATTRIBUTE_CSS_HEADER, "");
        properties.put(ATTRIBUTE_CSS_FOOTER, "");
        String html = loadHTML(HEADER_HTML, properties);

        ShellyManagerInterface th = getThingHandler(uid);
        if (th != null) {
            fillProperties(properties, uid, th);

            Map<String, String> actions = getActions(th.getProfile());
            String actionUrl = SHELLY_MGR_OVERVIEW_URI;
            String actionButtonLabel = LABEL_OK_CAPS; // Default
            String serviceName = getValue(properties, PROPERTY_SERVICE_NAME);
            String message = "";

            ShellyApiConfiguration config = th.getApiConfig();
            ShellyDeviceProfile profile = th.getProfile();
            ShellyApiInterface api = th.getApi();
            new Shelly1HttpApi(uid, config, httpClient);

            int refreshTimer = 0;
            switch (action) {
                case ACTION_RES_STATS:
                    th.resetStats();
                    message = getMessageP(MSG_ACTION_RESSTATS_CONFIRM, MCINFO);
                    refreshTimer = 3;
                    break;
                case ACTION_RESTART:
                    if (VALUE_YES.equalsIgnoreCase(update)) {
                        message = getMessageP(I18N_ACTION_RESTART_INFO, MCINFO);
                        actionButtonLabel = LABEL_OK;
                        new Thread(() -> { // schedule asynchronous reboot
                            try {
                                api.deviceReboot();
                            } catch (ShellyApiException e) {
                                // maybe the device restarts before returning the http response
                            }
                            setRestarted(th, uid); // refresh after reboot
                        }, "OH-binding-" + ShellyBindingConstants.BINDING_ID + "-" + uid + "-deviceReboot").start();
                        refreshTimer = profile.isMotion ? 60 : 30;
                    } else {
                        message = getMessageS(MSG_ACTION_RESTART_CONFIRM, MCINFO);
                        actionUrl = buildActionUrl(uid, action);
                    }
                    break;
                case ACTION_PROTECT:
                    // Get device settings
                    String userId = config.getUserId();
                    String password = config.getPassword();
                    if (userId.isBlank() || password.isBlank()) {
                        message = getMessageP(MSG_ACTION_PROTECT_ID_MISSING, MCWARNING);
                        break;
                    }

                    if (!VALUE_YES.equalsIgnoreCase(update)) {
                        ShellySettingsLogin status = api.getLoginSettings();
                        message = getHtmlMessage(MSG_ACTION_PROTECT_STATE,
                                getBool(status.enabled) ? VALUE_ENABLED : "disabled")
                                + getMessageP(MSG_ACTION_PROTECT_APPLY_CONFIGURED, MCINFO);
                        actionUrl = buildActionUrl(uid, action);
                    } else {
                        api.setLoginCredentials(userId, password);
                        message = getMessageP(MSG_ACTION_PROTECT_APPLIED, MCINFO);
                        refreshTimer = 3;
                    }
                    break;
                case ACTION_SETCOIOT_MCAST:
                case ACTION_SETCOIOT_PEER:
                    if ((profile.settings.coiot == null) || (profile.settings.coiot.peer == null)) {
                        // feature not available
                        message = getHtmlMessage(MSG_COIOT_MODE_NOT_SUPPORED, MCWARNING, action);
                        break;
                    }

                    String peer = getString(profile.settings.coiot.peer);
                    boolean mcast = peer.isEmpty() || SHELLY_COIOT_MCAST.equalsIgnoreCase(peer) || profile.isMotion;
                    String newPeer = mcast ? localIp + ":" + Shelly1CoapJSonDTO.COIOT_PORT : SHELLY_COIOT_MCAST;
                    String displayPeer = mcast ? newPeer : COIOT_MULTICAST;

                    if (profile.isMotion && action.equalsIgnoreCase(ACTION_SETCOIOT_MCAST)) {
                        // feature not available
                        message = getMessageP(MSG_COIOT_MULTICAST_NOT_SUPPORTED, "warning", displayPeer);
                        break;
                    }

                    if (!VALUE_YES.equalsIgnoreCase(update)) {
                        message = getMessageP(MSG_COIOT_CURRENT_PEER, MCMESSAGE, mcast ? COIOT_MULTICAST : peer)
                                + getMessageP(MSG_COIOT_NEW_PEER, MCINFO, displayPeer)
                                + getMessageP(mcast ? MSG_COIOT_MODE_PEER : MSG_COIOT_MODE_MCAST, MCMESSAGE);
                        actionUrl = buildActionUrl(uid, action);
                    } else {
                        new Thread(() -> { // schedule asynchronous reboot
                            try {
                                api.setCoIoTPeer(newPeer);
                                api.deviceReboot();
                            } catch (ShellyApiException e) {
                                // maybe the device restarts before returning the http response
                            }
                            setRestarted(th, uid); // refresh after reboot
                        }, "OH-binding-" + ShellyBindingConstants.BINDING_ID + "-" + uid + "-reboot").start();

                        // The device needs a restart after changing the peer mode
                        message = getMessageP(I18N_ACTION_RESTART_INFO, MCINFO);
                        refreshTimer = 30;
                    }
                    break;
                case ACTION_ENCLOUD:
                case ACTION_DISCLOUD:
                    boolean enabled = action.equals(ACTION_ENCLOUD);
                    api.setCloud(enabled);
                    message = getMessageP(MSG_ACTION_SETCLOUD_CONFIG, MCINFO, enabled ? VALUE_ENABLED : "disabled");
                    refreshTimer = 20;
                    break;
                case ACTION_RESET:
                    if (!VALUE_YES.equalsIgnoreCase(update)) {
                        message = getMessageP(MSG_ACTION_RESET_WARNING, MCWARNING, serviceName);
                        actionUrl = buildActionUrl(uid, action);
                    } else {
                        new Thread(() -> { // schedule asynchronous reboot
                            try {
                                api.factoryReset();
                                setRestarted(th, uid);
                            } catch (ShellyApiException e) {
                                // maybe the device restarts before returning the http response
                            }
                        }, "OH-binding-" + ShellyBindingConstants.BINDING_ID + "-" + uid + "-factoryReset").start();
                        message = getMessageP(MSG_ACTION_RESET_CONFIRM, MCINFO, serviceName);
                        refreshTimer = 5;
                    }
                    break;
                case ACTION_OTACHECK:
                    try {
                        ShellyOtaCheckResult result = api.checkForUpdate();
                        message = escapeHtml(getMessage("action.checkupd." + result.status));
                    } catch (ShellyApiException e) {
                        // maybe the device restarts before returning the http response
                        message = getMessageP(MSG_ACTION_CHECKUPD_FAILED, MCWARNING, e.toString());
                    }
                    refreshTimer = 3;
                    break;
                case ACTION_ENDEBUG:
                case ACTION_DISDEBUG:
                    boolean enable = ACTION_ENDEBUG.equalsIgnoreCase(action);
                    if (!VALUE_YES.equalsIgnoreCase(update)) {
                        message = getHtmlMessage(enable ? MSG_ACTION_DEBUG_ENABLE : MSG_ACTION_DEBUG_DISABLE);
                        actionUrl = buildActionUrl(uid, action);
                    } else {
                        new Thread(() -> { // schedule asynchronous reboot
                            try {
                                api.setDebug(enable);
                            } catch (ShellyApiException e) {
                                // maybe the device restarts before returning the http response
                            }
                        }, "OH-binding-" + ShellyBindingConstants.BINDING_ID + "-" + uid + "-setDebug").start();

                        message = getHtmlMessage(MSG_ACTION_DEBUG_CONFIRM, enable ? VALUE_ENABLED : "disabled");
                        refreshTimer = 3;
                    }
                    break;
                case ACTION_ENDEBUGLOG:
                case ACTION_DISDEBUGLOG:
                    boolean enableDebugLog = ACTION_ENDEBUGLOG.equalsIgnoreCase(action);
                    if (!VALUE_YES.equalsIgnoreCase(update)) {
                        message = getHtmlMessage(enableDebugLog ? MSG_ACTION_DEBUGLOG_ENABLE : MSG_ACTION_DEBUGLOG_DISABLE);
                        actionUrl = buildActionUrl(uid, action);
                    } else {
                        try {
                            api.setDebugLogEnabled(enableDebugLog);
                            message = getHtmlMessage(MSG_ACTION_DEBUGLOG_CONFIRM,
                                    enableDebugLog ? VALUE_ENABLED : "disabled");
                        } catch (ShellyApiException e) {
                            message = getHtmlMessage(MSG_ACTION_DEBUGLOG_FAILED, e.toString());
                        }
                        refreshTimer = 3;
                    }
                    break;
                case ACTION_RESSTA:
                    if (!VALUE_YES.equalsIgnoreCase(update)) {
                        message = getHtmlMessage(MSG_ACTION_RESETSTA_INFO);
                        actionUrl = buildActionUrl(uid, action);
                    } else {
                        try {
                            api.resetStaCache();
                            message = getHtmlMessage(MSG_ACTION_RESETSTA_CONFIRM);
                        } catch (ShellyApiException e) {
                            message = getMessageP(MSG_ACTION_RESETSTA_FAILED, MCWARNING, e.toString());
                        }
                        refreshTimer = 10;
                    }
                    break;
                case ACTION_ENWIFIREC:
                case ACTION_DISWIFIREC:
                    enable = ACTION_ENWIFIREC.equalsIgnoreCase(action);
                    if (!VALUE_YES.equalsIgnoreCase(update)) {
                        message = getHtmlMessage(enable ? MSG_ACTION_SETWIFIREC_ENABLE : MSG_ACTION_SETWIFIREC_DISABLE);
                        actionUrl = buildActionUrl(uid, action);
                    } else {
                        try {
                            api.setWiFiRecovery(enable);
                            message = getHtmlMessage(MSG_ACTION_SETWIFIREC_CONFIRM, enable ? VALUE_ENABLED : "disabled");
                        } catch (ShellyApiException e) {
                            message = getHtmlMessage(MSG_ACTION_SETWIFIREC_FAILED, e.toString());
                        }
                        refreshTimer = 3;
                    }
                    break;
                case ACTION_ENAPROAMING:
                case ACTION_DISAPROAMING:
                    enable = ACTION_ENAPROAMING.equalsIgnoreCase(action);
                    if (!VALUE_YES.equalsIgnoreCase(update)) {
                        message = getHtmlMessage(enable ? MSG_ACTION_APROAMING_ENABLE : MSG_ACTION_APROAMING_DISABLE);
                        actionUrl = buildActionUrl(uid, action);
                    } else {
                        try {
                            api.setApRoaming(enable);
                            message = getHtmlMessage(MSG_ACTION_APROAMING_CONFIRM, enable ? VALUE_ENABLED : "disabled");
                        } catch (ShellyApiException e) {
                            message = getHtmlMessage(MSG_ACTION_APROAMING_FAILED, e.toString());
                        }
                        refreshTimer = 3;
                    }
                    break;
                case ACTION_ENRANGEEXT:
                case ACTION_DISRANGEEXT:
                    enable = ACTION_ENRANGEEXT.equalsIgnoreCase(action);
                    if (!VALUE_YES.equalsIgnoreCase(update)) {
                        message = getHtmlMessage(
                                enable ? MSG_ACTION_SETWIFIRANGEEXT_ENABLE : MSG_ACTION_SETWIFIRANGEEXT_DISABLE);
                        actionUrl = buildActionUrl(uid, action);
                    } else {
                        try {
                            boolean res = api.setWiFiRangeExtender(enable);
                            if (res) {
                                message = getMessageP(I18N_ACTION_RESTART_INFO, MCINFO);
                                actionButtonLabel = LABEL_OK;
                                actionUrl = buildActionUrl(uid, ACTION_RESTART);
                            } else {
                                message = getHtmlMessage(MSG_ACTION_SETWIFIRANGEEXT_CONFIRM, res ? VALUE_YES : VALUE_NO);
                                refreshTimer = 5;
                            }
                        } catch (ShellyApiException e) {
                            message = getHtmlMessage(MSG_ACTION_SETWIFIRANGEEXT_FAILED, e.toString());
                            refreshTimer = 10;
                        }
                    }
                    break;

                case ACTION_ENETHERNET:
                case ACTION_DISETHERNET:
                    enable = ACTION_ENETHERNET.equalsIgnoreCase(action);
                    if (!VALUE_YES.equalsIgnoreCase(update)) {
                        message = getHtmlMessage(enable ? MSG_ACTION_SETETHERNET_ENABLE : MSG_ACTION_SETETHERNET_DISABLE);
                        actionUrl = buildActionUrl(uid, action);
                    } else {
                        try {
                            boolean res = api.setEthernet(enable);
                            if (res) {
                                message = getMessageP(I18N_ACTION_RESTART_INFO, MCINFO);
                                actionButtonLabel = LABEL_OK;
                                actionUrl = buildActionUrl(uid, ACTION_RESTART);
                            } else {
                                message = getHtmlMessage(MSG_ACTION_SETETHERNET_CONFIRM, res ? VALUE_YES : VALUE_NO);
                                refreshTimer = 5;
                            }
                        } catch (ShellyApiException e) {
                            message = getHtmlMessage(MSG_ACTION_SETETHERNET_FAILED, e.toString());
                            refreshTimer = 10;
                        }
                    }
                    break;
                case ACTION_ENBLUETOOTH:
                case ACTION_DISBLUETOOTH:
                    enable = ACTION_ENBLUETOOTH.equalsIgnoreCase(action);
                    if (!VALUE_YES.equalsIgnoreCase(update)) {
                        message = getHtmlMessage(enable ? MSG_ACTION_SETBLUETOOTH_ENABLE : MSG_ACTION_SETBLUETOOTH_DISABLE);
                        actionUrl = buildActionUrl(uid, action);
                    } else {
                        try {
                            boolean res = api.setBluetooth(enable);
                            if (res) {
                                message = getMessageP(I18N_ACTION_RESTART_INFO, MCINFO);
                                actionButtonLabel = LABEL_OK;
                                actionUrl = buildActionUrl(uid, ACTION_RESTART);
                            } else {
                                message = getHtmlMessage(MSG_ACTION_SETBLUETOOTH_CONFIRM, res ? VALUE_YES : VALUE_NO);
                                refreshTimer = 5;
                            }
                        } catch (ShellyApiException e) {
                            message = getHtmlMessage(MSG_ACTION_SETBLUETOOTH_FAILED, e.toString());
                            refreshTimer = 10;
                        }
                    }
                    break;

                case ACTION_GETDEB:
                case ACTION_GETDEB1:
                    try {
                        String log = api.getDebugLog(ACTION_GETDEB.equalsIgnoreCase(action) ? KEY_LOG : KEY_LOG1);
                        message = escapeHtml(log).replace("\r\n", "\n").replace("\r", "\n").replace("\n", "<br>");
                    } catch (ShellyApiException e) {
                        message = getHtmlMessage(MSG_ACTION_GETDEBUG_FAILED, e.toString());
                    }
                    break;
                case ACTION_NONE:
                    break;
                default:
                    logger.warn("{}: {}", LOG_PREFIX, getMessage("action.unknown", action));
            }

            properties.put(ATTRIBUTE_ACTION, getString(actions.get(action))); // get description for command
            properties.put(ATTRIBUTE_ACTION_BUTTON, actionButtonLabel);
            properties.put(ATTRIBUTE_ACTION_URL, actionUrl);
            properties.put(ATTRIBUTE_REFRESH, String.valueOf(refreshTimer));
            html += loadHTML(ACTION_HTML, properties, Map.of(ATTRIBUTE_MESSAGE, message));

            th.requestUpdates(1, refreshTimer > 0); // trigger background update
        }

        properties.clear();
        html += loadHTML(FOOTER_HTML, properties);
        return new ShellyMgrResponse(html, HttpStatus.OK_200);
    }

    public static Map<String, String> getActions(ShellyDeviceProfile profile) {
        Map<String, String> list = new LinkedHashMap<>();
        boolean gen2 = profile.isGen2;

        list.put(ACTION_RES_STATS, LABEL_RESET_STATISTICS);
        if (!profile.isBlu) {
            list.put(ACTION_RESTART, LABEL_REBOOT_DEVICE);
        }
        if (!gen2 || !profile.isBlu) {
            list.put(ACTION_PROTECT, LABEL_PROTECT_DEVICE);
        }

        if (profile.settings.coiot != null && profile.settings.coiot.peer != null) {
            boolean mcast = profile.settings.coiot.peer.isEmpty()
                    || SHELLY_COIOT_MCAST.equalsIgnoreCase(profile.settings.coiot.peer) || profile.isMotion;
            list.put(mcast ? ACTION_SETCOIOT_PEER : ACTION_SETCOIOT_MCAST,
                    mcast ? LABEL_SET_COIOT_PEER_MODE : LABEL_SET_COIOT_MULTICAST_MODE);
        }
        if (profile.isSensor && !profile.isMotion && profile.settings.wifiSta != null
                && getBool(profile.settings.wifiSta.enabled)) {
            // FW 1.10+: Reset STA list, force WiFi rescan and connect to stringest AP
            list.put(ACTION_RESSTA, LABEL_RECONNECT_WIFI);
        }
        if (!gen2 && profile.settings.apRoaming != null && profile.settings.apRoaming.enabled != null) {
            list.put(!profile.settings.apRoaming.enabled ? ACTION_ENAPROAMING : ACTION_DISAPROAMING,
                    !profile.settings.apRoaming.enabled ? LABEL_ENABLE_WIFI_ROAMING : LABEL_DISABLE_WIFI_ROAMING);
        }
        if (!gen2 && profile.settings.wifiRecoveryReboot != null) {
            list.put(!profile.settings.wifiRecoveryReboot ? ACTION_ENWIFIREC : ACTION_DISWIFIREC,
                    !profile.settings.wifiRecoveryReboot ? LABEL_ENABLE_WIFI_RECOVERY : LABEL_DISABLE_WIFI_RECOVERY);
        }
        if (profile.settings.wifiAp != null && profile.settings.wifiAp.rangeExtender != null) {
            list.put(!profile.settings.wifiAp.rangeExtender ? ACTION_ENRANGEEXT : ACTION_DISRANGEEXT,
                    !profile.settings.wifiAp.rangeExtender ? LABEL_ENABLE_RANGE_EXTENDER : LABEL_DISABLE_RANGE_EXTENDER);
        }
        if (profile.settings.ethernet != null) {
            list.put(!profile.settings.ethernet ? ACTION_ENETHERNET : ACTION_DISETHERNET,
                    !profile.settings.ethernet ? LABEL_ENABLE_ETHERNET : LABEL_DISABLE_ETHERNET);
        }
        if (profile.settings.bluetooth != null) {
            list.put(!profile.settings.bluetooth ? ACTION_ENBLUETOOTH : ACTION_DISBLUETOOTH,
                    !profile.settings.bluetooth ? LABEL_ENABLE_BLUETOOTH : LABEL_DISABLE_BLUETOOTH);
        }

        if (!profile.isBlu) {
            boolean set = profile.settings.cloud != null && getBool(profile.settings.cloud.enabled);
            list.put(set ? ACTION_DISCLOUD : ACTION_ENCLOUD, set ? LABEL_DISABLE_CLOUD : LABEL_ENABLE_CLOUD);

            list.put(ACTION_RESET, "-Factory Reset");
        }

        if (!gen2 && profile.extFeatures) {
            list.put(ACTION_OTACHECK, LABEL_CHECK_FOR_UPDATE);
            boolean debugEnable = getBool(profile.settings.debugEnable);
            list.put(!debugEnable ? ACTION_ENDEBUG : ACTION_DISDEBUG, !debugEnable ? LABEL_ENABLE_DEBUG : LABEL_DISABLE_DEBUG);
            if (debugEnable) {
                list.put(ACTION_GETDEB, LABEL_GET_DEBUG_LOG);
                list.put(ACTION_GETDEB1, LABEL_GET_DEBUG_LOG1);
            }
        }
        if (profile.capDebugLog) {
            // Live device state isn't tracked in the profile, so offer both actions unconditionally
            list.put(ACTION_ENDEBUGLOG, LABEL_ENABLE_DEBUG_LOG_STREAMING);
            list.put(ACTION_DISDEBUGLOG, LABEL_DISABLE_DEBUG_LOG_STREAMING);
        }

        return list;
    }

    private String buildActionUrl(String uid, String action) {
        return SHELLY_MGR_ACTION_URI + "?" + URLPARM_ACTION + "=" + action + "&" + URLPARM_UID + "=" + urlEncode(uid)
                + "&" + URLPARM_UPDATE + "=yes";
    }

    private void setRestarted(ShellyManagerInterface th, String uid) {
        th.setThingOfflineAndDisconnect(ThingStatusDetail.GONE, I18N_OFFLINE_STATUS_ERROR_RESTARTED);
        scheduleUpdate(th, uid + "_upgrade", 25); // wait 25s before refresh
    }
}
