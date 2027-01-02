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

import static org.openhab.binding.shelly.internal.ShellyBindingConstants.*;
import static org.openhab.binding.shelly.internal.api.ShellyDeviceProfile.extractFwVersion;
import static org.openhab.binding.shelly.internal.manager.ShellyManagerConstants.*;
import static org.openhab.binding.shelly.internal.util.ShellyUtils.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jetty.client.HttpClient;
import org.eclipse.jetty.http.HttpStatus;
import org.openhab.binding.shelly.internal.ShellyHandlerFactory;
import org.openhab.binding.shelly.internal.api.ShellyApiException;
import org.openhab.binding.shelly.internal.api.ShellyDeviceProfile;
import org.openhab.binding.shelly.internal.config.ShellyApiConfiguration;
import org.openhab.binding.shelly.internal.handler.ShellyDeviceStats;
import org.openhab.binding.shelly.internal.handler.ShellyDeviceStats.ShellyDeviceAlarm;
import org.openhab.binding.shelly.internal.handler.ShellyManagerInterface;
import org.openhab.binding.shelly.internal.provider.ShellyTranslationProvider;
import org.openhab.binding.shelly.internal.util.ShellyVersionComparator;
import org.openhab.core.library.types.DecimalType;
import org.openhab.core.library.types.OnOffType;
import org.openhab.core.thing.ThingStatus;
import org.openhab.core.types.State;
import org.openhab.core.types.UnDefType;
import org.osgi.service.cm.ConfigurationAdmin;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * {@link ShellyManagerOtaPage} implements the Shelly Manager's device overview page
 *
 * @author Markus Michels - Initial contribution
 * @author Leo Siepel - Escape device and firmware details in the overview
 */
@NonNullByDefault
public class ShellyManagerOverviewPage extends ShellyManagerPage {
    private final Logger logger = LoggerFactory.getLogger(ShellyManagerOverviewPage.class);

    public ShellyManagerOverviewPage(ConfigurationAdmin configurationAdmin,
            ShellyTranslationProvider translationProvider, HttpClient httpClient, String localIp, int localPort,
            ShellyHandlerFactory handlerFactory, ShellyManagerCache<String, FwRepoEntry> firmwareRepo,
            ShellyManagerCache<String, FwArchList> firmwareArch) {
        super(configurationAdmin, translationProvider, httpClient, localIp, localPort, handlerFactory, firmwareRepo,
                firmwareArch);
    }

    @Override
    public ShellyMgrResponse generateContent(String path, Map<String, String[]> parameters) throws ShellyApiException {
        String filter = getUrlParm(parameters, URLPARM_FILTER).toLowerCase(Locale.ROOT);
        String action = getUrlParm(parameters, URLPARM_ACTION).toLowerCase(Locale.ROOT);
        String uidParm = getUrlParm(parameters, URLPARM_UID).toLowerCase(Locale.ROOT);

        logger.debug("Generating overview for {} devices", getThingHandlers().size());

        Map<String, String> properties = new HashMap<>();
        TreeMap<String, ShellyManagerInterface> sortedMap = new TreeMap<>();
        for (Map.Entry<String, ShellyManagerInterface> th : getThingHandlers().entrySet()) { // sort by Device Name
            ShellyManagerInterface handler = th.getValue();
            sortedMap.put(getDisplayName(handler.getThing().getProperties(), handler.getThing()), handler);
        }

        String html = loadHTML(HEADER_HTML, properties,
                Map.of(ATTRIBUTE_METATAG, HTML_LT_META_HTTP_DASH_EQUIV_EQ_DQUOTE_REFRESH_DQUOTE, ATTRIBUTE_CSS_HEADER,
                        loadHTML(OVERVIEW_HEADER, properties)));
        html += loadHTML(OVERVIEW_HTML, properties);

        int filteredDevices = 0;
        for (Map.Entry<String, ShellyManagerInterface> handler : sortedMap.entrySet()) {
            try {
                ShellyManagerInterface th = handler.getValue();
                ThingStatus status = th.getThing().getStatus();
                ShellyDeviceProfile profile = th.getProfile();
                String uid = getString(th.getThing().getUID().getAsString()); // handler.getKey();

                if (action.equals(ACTION_REFRESH) && (uidParm.isEmpty() || uidParm.equals(uid))) {
                    // Refresh thing status, this is asynchronosly and takes 0-3sec
                    th.requestUpdates(1, true);
                } else if (action.equals(ACTION_RES_STATS) && (uidParm.isEmpty() || uidParm.equals(uid))) {
                    th.resetStats();
                } else if (action.equals(ACTION_OTACHECK) && (uidParm.isEmpty() || uidParm.equals(uid))) {
                    th.resetStats();
                }

                Map<String, String> warnings = getStatusWarnings(th);
                if (applyFilter(th, filter) || (filter.equals(FILTER_ATTENTION) && !warnings.isEmpty())) {
                    filteredDevices++;
                    properties.clear();
                    fillProperties(properties, uid, handler.getValue());
                    String deviceType = getDeviceType(properties);

                    properties.put(ATTRIBUTE_DISPLAY_NAME, getDisplayName(properties, handler.getValue().getThing()));
                    if (!warnings.isEmpty() && (status != ThingStatus.UNKNOWN)) {
                        properties.put(ATTRIBUTE_STATUS_ICON, ICON_ATTENTION);
                    }
                    String firmwareSelection = "";
                    String actionList = "";
                    if (!"unknown".equalsIgnoreCase(deviceType) && (status == ThingStatus.ONLINE)) {
                        firmwareSelection = fillFirmwareHtml(profile, uid, deviceType);
                        actionList = fillActionHtml(th, uid);
                    }
                    if (profile.isBlu) {
                        properties.put(ATTRIBUTE_DISPLAY_NAME, profile.thingName);
                        properties.put(ATTRIBUTE_DEVICEIP, PATH_N_SLASH_A);
                        properties.put(PROPERTY_WIFI_NETW, KEY_BLUETOOTH);
                    }
                    html += loadHTML(OVERVIEW_DEVICE, properties,
                            Map.of(ATTRIBUTE_DEV_STATUS, fillDeviceStatus(warnings), ATTRIBUTE_FIRMWARE_SEL,
                                    firmwareSelection, ATTRIBUTE_ACTION_LIST, actionList));
                }
            } catch (ShellyApiException e) {
                logger.debug("{}: Exception", LOG_PREFIX, e);
            }
        }

        properties.clear();
        String numberDevices = "<span class=\"footerDevices\">Number of devices: " + filteredDevices + " of "
                + getThingHandlers().size() + HTML_NBSP_LT_SLASH_SPAN_GT;
        html += loadHTML(FOOTER_HTML, properties,
                Map.of(KEY_NUMBERDEVICES, numberDevices, ATTRIBUTE_CSS_FOOTER, loadHTML(OVERVIEW_FOOTER, properties)));
        return new ShellyMgrResponse(html, HttpStatus.OK_200);
    }

    private String fillFirmwareHtml(ShellyDeviceProfile profile, String uid, String deviceType)
            throws ShellyApiException {
        String html = HTML_NL_TAB_TAB_TAB_TAB_LT_SELECT_NAME_EQ_DQUOTE_FWLI;
        html += HTML_TAB_TAB_TAB_TAB_TAB_LT_OPTION_VALUE_EQ_DQUOTE_DQ;

        String pVersion = "";
        String bVersion = "";
        String updateUrl = SHELLY_MGR_FWUPDATE_URI + "?" + URLPARM_UID + "=" + urlEncode(uid);
        try {
            if (!profile.isGen2) { // currently there is no public firmware repo for Gen2
                logger.debug("{}: Load firmware version list for device type {}", LOG_PREFIX, deviceType);
                FwRepoEntry fw = getFirmwareRepoEntry(deviceType, profile.device.mode);

                pVersion = extractFwVersion(fw.version);
                bVersion = extractFwVersion(fw.betaVer);
            } else {
                pVersion = extractFwVersion(getString(profile.status.update.newVersion));
                bVersion = extractFwVersion(getString(profile.status.update.betaVersion));
            }
            if (!pVersion.isEmpty()) {
                html += "\t\t\t\t\t<option value=\"" + updateUrl + "&" + URLPARM_VERSION + "=" + FWPROD + "\">Release "
                        + escapeHtml(pVersion) + HTML_LT_SLASH_OPTION_GT_NL;
            }
            if (!bVersion.isEmpty()) {
                html += "\t\t\t\t\t<option value=\"" + updateUrl + "&" + URLPARM_VERSION + "=" + FWBETA + "\">Beta "
                        + escapeHtml(bVersion) + HTML_LT_SLASH_OPTION_GT_NL;
            }

            if (!profile.isGen2) { // currently no online repo for Gen2
                ArrayList<FwArchEntry> versions = getFirmwareArchiveList(deviceType).versions;
                if (versions != null && !versions.isEmpty()) {
                    html += HTML_TAB_TAB_TAB_TAB_TAB_LT_OPTION_VALUE_EQ_DQUOTE_DQ_2;
                    for (int i = versions.size() - 1; i >= 0; i--) {
                        String version = getString(versions.get(i).version);
                        ShellyVersionComparator comparator = new ShellyVersionComparator();
                        if (!version.equalsIgnoreCase(pVersion) && !version.equalsIgnoreCase(bVersion)
                                && comparator.compare(version, SHELLY_API_MIN_FWCOIOT) >= 0
                                || version.contains(VERSION_MASTER)) {
                            html += "\t\t\t\t\t<option value=\"" + updateUrl + "&amp;" + URLPARM_VERSION + "="
                                    + urlEncode(version) + "\">" + escapeHtml(version) + HTML_LT_SLASH_OPTION_GT_NL;
                        }
                    }
                }
            }
        } catch (

        ShellyApiException e) {
            logger.debug("{}: Unable to retrieve firmware list: {}", LOG_PREFIX, e.toString());
        }

        html += "\t\t\t\t\t<option class=\"select-hr\" value=\"" + SHELLY_MGR_FWUPDATE_URI + "?uid=" + urlEncode(uid);
        if (!profile.isBlu) {
            html += "&connection=custom\">Custom URL";
        } else {
            html += "\">Check Device App";
        }
        html += HTML_LT_SLASH_OPTION_GT_NL_TAB_TAB_TAB_TAB_LT_SLASH_S;

        return html;
    }

    private String fillActionHtml(ShellyManagerInterface handler, String uid) {
        String html = "\n\t\t\t\t<select name=\"actionList\" id=\"actionList\" onchange=\"shellyManagerNavigate('"
                + SHELLY_MGR_ACTION_URI + "?uid=" + urlEncode(uid) + "&" + URLPARM_ACTION
                + HTML_EQ_SQUOTE_PLUS_THIS_DOT_OPTIONS_LBRACKET_THIS_DO;
        html += HTML_TAB_TAB_TAB_TAB_TAB_LT_OPTION_VALUE_EQ_DQUOTE_DQ_3;

        Map<String, String> actionList = ShellyManagerActionPage.getActions(handler.getProfile());
        for (Map.Entry<String, String> a : actionList.entrySet()) {
            String value = a.getValue();
            String seperator = "";
            if (value.startsWith("-")) {
                // seperator = "class=\"select-hr\" ";
                html += HTML_TAB_TAB_TAB_TAB_TAB_LT_OPTION_CLASS_EQ_DQUOTE_SE;
                value = substringAfterLast(value, "-");
            }
            html += "\t\t\t\t\t<option " + seperator + "value=\"" + a.getKey()
                    + (value.startsWith(ACTION_NONE) ? " disabled " : "") + "\">" + value + HTML_LT_SLASH_OPTION_GT_NL;
        }
        html += HTML_TAB_TAB_TAB_TAB_LT_SLASH_SELECT_GT_NL_TAB_TAB_TA;
        return html;
    }

    private boolean applyFilter(ShellyManagerInterface handler, String filter) {
        ThingStatus status = handler.getThing().getStatus();
        ShellyDeviceProfile profile = handler.getProfile();

        switch (filter) {
            case FILTER_ONLINE:
                return status == ThingStatus.ONLINE;
            case FILTER_INACTIVE:
                return status != ThingStatus.ONLINE;
            case FILTER_ATTENTION:
                return false;
            case FILTER_UPDATE:
                // return handler.getChannelValue(CHANNEL_GROUP_DEV_STATUS, CHANNEL_DEVST_UPDATE) == OnOffType.ON;
                return getBool(profile.status.update.hasUpdate);
            case FILTER_UNPROTECTED:
                if (profile.device.auth != null) {
                    return !profile.device.auth;
                }
            case "*":
            default:
                return true;
        }
    }

    private Map<String, String> getStatusWarnings(ShellyManagerInterface handler) {
        ThingStatus status = handler.getThing().getStatus();
        ShellyDeviceStats stats = handler.getStats();
        ShellyDeviceProfile profile = handler.getProfile();
        ShellyApiConfiguration config = handler.getApiConfig();
        TreeMap<String, String> result = new TreeMap<>();

        if (status != ThingStatus.ONLINE && status != ThingStatus.UNKNOWN) {
            result.put(LABEL_THING_STATUS, status.toString());
        }
        State wifiSignal = handler.getChannelValue(CHANNEL_GROUP_DEV_STATUS, CHANNEL_DEVST_RSSI);
        if ((profile.alwaysOn || (profile.hasBattery && (status == ThingStatus.ONLINE)))
                && wifiSignal instanceof DecimalType signal && signal.intValue() < 2) {
            result.put(LABEL_WEAK_WIFI_SIGNAL, wifiSignal.toString());
        }
        if (profile.hasBattery) {
            State lowBattery = handler.getChannelValue(CHANNEL_GROUP_BATTERY, CHANNEL_SENSOR_BAT_LOW);
            if ((lowBattery == OnOffType.ON)) {
                lowBattery = handler.getChannelValue(CHANNEL_GROUP_BATTERY, CHANNEL_SENSOR_BAT_LEVEL);
                result.put(LABEL_BATTERY_LOW, lowBattery.toString());
            }
        }

        ShellyDeviceAlarm lastAlarm = stats.lastAlarm.get();
        if (lastAlarm != null && lastAlarm.message().equalsIgnoreCase(ALARM_TYPE_RESTARTED)) {
            result.put(LABEL_DEVICE_ALARM, ALARM_TYPE_RESTARTED + " (" + convertTimestamp(lastAlarm.timeStamp()) + ")");
        }

        if (getBool(profile.status.overtemperature)) {
            result.put(LABEL_DEVICE_ALARM, ALARM_TYPE_OVERTEMP);
        }
        if (getBool(profile.status.overload)) {
            result.put(LABEL_DEVICE_ALARM, ALARM_TYPE_OVERLOAD);
        }
        if (getBool(profile.status.loaderror)) {
            result.put(LABEL_DEVICE_ALARM, ALARM_TYPE_LOADERR);
        }
        if (profile.isSensor) {
            State sensorError = handler.getChannelValue(CHANNEL_GROUP_SENSOR, CHANNEL_SENSOR_ERROR);
            if (sensorError != UnDefType.NULL) {
                if (!sensorError.toString().isEmpty()) {
                    result.put(LABEL_DEVICE_ALARM, ALARM_TYPE_SENSOR_ERROR);
                }
            }
        }
        if (profile.alwaysOn && (status == ThingStatus.ONLINE)) {
            if (config.getEnableCoIOT() && profile.settings.coiot != null) {
                if (profile.settings.coiot.enabled != null && !profile.settings.coiot.enabled) {
                    result.put(LABEL_COIOT_STATUS, KEY_COIOT_DISABLED);
                } else {
                    long protocolMessages = stats.protocolMessages.get();
                    if (protocolMessages == 0) {
                        result.put(LABEL_COIOT_DISCOVERY, KEY_NO_COIOT_DISCOVERY);
                    } else if (protocolMessages < 2) {
                        result.put(LABEL_COIOT_MULTICAST, KEY_NO_COIOT_MULTICAST);
                    }
                }
            }
        }

        return result;
    }

    private String fillDeviceStatus(Map<String, String> devStatus) {
        if (devStatus.isEmpty()) {
            return "";
        }

        String result = HTML_TAB_TAB_TAB_TAB_LT_TR_GT_LT_TD_COLSPAN_EQ_DQUOTE;
        for (Map.Entry<String, String> ds : devStatus.entrySet()) {
            result += "\t\t\t\t<tr><td>" + escapeHtml(ds.getKey()) + HTML_LT_SLASH_TD_GT_LT_TD_GT + escapeHtml(ds.getValue())
                    + HTML_LT_SLASH_TD_GT_LT_SLASH_TR_GT_NL;
        }
        return result;
    }
}
