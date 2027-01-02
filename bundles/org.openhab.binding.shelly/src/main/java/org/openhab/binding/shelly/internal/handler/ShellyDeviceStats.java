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
package org.openhab.binding.shelly.internal.handler;

import static org.openhab.binding.shelly.internal.ShellyBindingConstants.*;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.eclipse.jdt.annotation.Nullable;
import org.openhab.binding.shelly.internal.util.ShellyUtils;

/***
 * {@link ShellyDeviceStats} some statistical values for the thing
 *
 * @author Markus Michels - Initial contribution
 */
@NonNullByDefault
public class ShellyDeviceStats {

    public static final int MAX_INTERNAL_TEMP_UNSET = Integer.MIN_VALUE;

    public record ShellyDeviceAlarm(String message, long timeStamp) {
    }

    public final AtomicLong lastUptime = new AtomicLong(0);
    public final AtomicLong restarts = new AtomicLong(0);
    public final AtomicInteger timeoutErrors = new AtomicInteger(0);
    public final AtomicInteger timeoutsRecovered = new AtomicInteger(0);
    public final AtomicLong remainingWatchdog = new AtomicLong(0);
    public final AtomicLong alarms = new AtomicLong(0);
    public final AtomicReference<@Nullable ShellyDeviceAlarm> lastAlarm = new AtomicReference<>();
    public final AtomicLong protocolMessages = new AtomicLong(0);
    public final AtomicInteger protocolErrors = new AtomicInteger(0);
    public final AtomicInteger wifiRssi = new AtomicInteger(0);
    public final AtomicInteger maxInternalTemp = new AtomicInteger(MAX_INTERNAL_TEMP_UNSET);

    public Map<String, String> asProperties() {
        Map<String, String> prop = new HashMap<>();
        prop.put(KEY_LASTUPTIME, String.valueOf(lastUptime));
        prop.put(KEY_DEVICERESTARTS, String.valueOf(restarts));
        prop.put(CHANNEL_DIAG_TIMEOUTERRORS, String.valueOf(timeoutErrors));
        prop.put(KEY_TIMEOUTSRECOVERED, String.valueOf(timeoutsRecovered));
        prop.put(KEY_REMAININGWATCHDOG, String.valueOf(remainingWatchdog));
        prop.put(KEY_ALARMCOUNT, String.valueOf(alarms));
        ShellyDeviceAlarm alarm = lastAlarm.get();
        if (alarm != null) {
            prop.put(CHANNEL_DIAG_LASTALARM, alarm.message);
            prop.put("lastAlarmTs", ShellyUtils.convertTimestamp(alarm.timeStamp));
        }
        prop.put(KEY_PROTOCOLMESSAGES, String.valueOf(protocolMessages));
        prop.put(CHANNEL_DIAG_PROTOCOLERRORS, String.valueOf(protocolErrors));
        prop.put(KEY_WIFIRSSI, String.valueOf(wifiRssi));
        int maxTemp = maxInternalTemp.get();
        prop.put(CHANNEL_DIAG_MAXITEMP, maxTemp != MAX_INTERNAL_TEMP_UNSET ? String.valueOf(maxTemp) : PATH_N_SLASH_A);
        return prop;
    }
}
