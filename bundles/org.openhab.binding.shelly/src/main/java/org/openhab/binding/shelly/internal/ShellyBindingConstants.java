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
package org.openhab.binding.shelly.internal;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.core.thing.type.ChannelTypeUID;

/**
 * The {@link ShellyBindingConstants} class defines common constants, which are
 * used across the whole binding.
 *
 * @author Markus Michels - Initial contribution
 */
@NonNullByDefault
public class ShellyBindingConstants {

    public static final String VENDOR = "Shelly";
    public static final String BINDING_ID = "shelly";
    public static final String SYSTEM_ID = "system";

    // Thing Configuration Properties
    public static final String CONFIG_DEVICEIP = "deviceIp";
    public static final String CONFIG_DEVICEADDRESS = "deviceAddress";
    public static final String CONFIG_HTTP_USERID = "userId";
    public static final String CONFIG_HTTP_PASSWORD = "password";
    public static final String CONFIG_UPDATE_INTERVAL = "updateInterval";

    public static final String PROPERTY_SERVICE_NAME = "serviceName";
    public static final String PROPERTY_DEV_NAME = "deviceName";
    public static final String PROPERTY_DEV_TYPE = "deviceType";
    public static final String PROPERTY_DEV_MODE = "deviceMode";
    public static final String PROPERTY_DEV_GEN = "deviceGeneration";
    public static final String PROPERTY_DEV_AUTH = "deviceAuth";
    public static final String PROPERTY_GW_DEVICE = "gatewayDevice";
    public static final String PROPERTY_ADDON_FIRMWARE = "addonFirmware";
    public static final String PROPERTY_HWREV = "deviceHwRev";
    public static final String PROPERTY_HWBATCH = "deviceHwBatch";
    public static final String PROPERTY_UPDATE_PERIOD = "devUpdatePeriod";
    public static final String PROPERTY_NUM_RELAYS = "numberRelays";
    public static final String PROPERTY_NUM_ROLLERS = "numberRollers";
    public static final String PROPERTY_NUM_METER = "numberMeters";
    public static final String PROPERTY_LAST_ACTIVE = "lastActive";
    public static final String PROPERTY_WIFI_NETW = "wifiNetwork";
    public static final String PROPERTY_UPDATE_STATUS = "updateStatus";
    public static final String PROPERTY_UPDATE_AVAILABLE = "updateAvailable";
    public static final String PROPERTY_UPDATE_CURR_VERS = "updateCurrentVersion";
    public static final String PROPERTY_UPDATE_NEW_VERS = "updateNewVersion";
    public static final String PROPERTY_COAP_DESCR = "coapDeviceDescr";
    public static final String PROPERTY_COAP_VERSION = "coapVersion";
    public static final String PROPERTY_COIOTAUTO = "coiotAutoEnable";
    public static final String PROPERTY_CHANNEL_SCHEMA_VERSION = "channelSchemaVersion";

    /*
     * Channel Groups Used at Runtime
     *
     * CHANNEL_GROUP_DEV_STATUS device Firmware, uptime, WiFi, heartbeat
     * CHANNEL_GROUP_RELAY_CONTROL relay1..n Relay output, input, timers
     * CHANNEL_GROUP_ROL_CONTROL roller Rollershutter, position, safety
     * CHANNEL_GROUP_DIMMER_CONTROL dimmer Brightness
     * CHANNEL_GROUP_LIGHT_CONTROL control Light power, color mode, timers
     * CHANNEL_GROUP_COLOR_CONTROL color HSB, RGBW values
     * CHANNEL_GROUP_WHITE_CONTROL white White brightness and temperature
     * CHANNEL_GROUP_LIGHT_CHANNEL channel1..n RGBW2 individual white channels (deprecated, see light1..n)
     * CHANNEL_GROUP_LIGHT_INDEX light1..n RGBW2/RGBW PM individual white channels
     * CHANNEL_GROUP_METER meter1..n Watts, kWh, voltage, current
     * CHANNEL_GROUP_NMETER nmeter 3EM neutral current
     * CHANNEL_GROUP_SENSOR sensors All environmental readings
     * CHANNEL_GROUP_BATTERY battery Level, low-battery flag
     * CHANNEL_GROUP_CONTROL control TRV mode, setpoint, boost
     * CHANNEL_GROUP_STATUS status1..n Button/input events
     *
     */

    // Relay
    public static final String CHANNEL_GROUP_RELAY_CONTROL = "relay";
    public static final String CHANNEL_OUTPUT_NAME = "outputName";
    public static final String CHANNEL_OUTPUT = "output";
    public static final String CHANNEL_INPUT = "input";
    public static final String CHANNEL_INPUT1 = "input1";
    public static final String CHANNEL_INPUT2 = "input2";
    public static final String CHANNEL_BRIGHTNESS = "brightness";

    public static final String CHANNEL_TIMER_AUTOON = "autoOn";
    public static final String CHANNEL_TIMER_AUTOOFF = "autoOff";
    public static final String CHANNEL_TIMER_ACTIVE = "timerActive";
    public static final String CHANNEL_DALI_DEVICES = "daliDeviceCount";
    public static final String CHANNEL_DALI_SCAN_ACTIVE = "daliScanActive";

    // Roller
    public static final String CHANNEL_GROUP_ROL_CONTROL = "roller";
    public static final String CHANNEL_ROL_CONTROL_CONTROL = "control";
    public static final String CHANNEL_ROL_CONTROL_POS = "rollerpos";
    public static final String CHANNEL_ROL_CONTROL_FAV = "rollerFav";
    public static final String CHANNEL_ROL_CONTROL_TIMER = "timer";
    public static final String CHANNEL_ROL_CONTROL_STATE = "state";
    public static final String CHANNEL_ROL_CONTROL_STOPR = "stopReason";
    public static final String CHANNEL_ROL_CONTROL_SAFETY = "safety";

    // Dimmer
    public static final String CHANNEL_GROUP_DIMMER_CONTROL = CHANNEL_GROUP_RELAY_CONTROL;

    // Power meter
    public static final String CHANNEL_GROUP_METER = "meter";
    public static final String CHANNEL_METER_CURRENTWATTS = "currentWatts";
    public static final String CHANNEL_METER_CURRENTPOWER = "currentPower";
    public static final String CHANNEL_METER_LASTMIN = "lastPower";
    public static final String CHANNEL_METER_LASTMIN1 = CHANNEL_METER_LASTMIN + "1"; // deprecated, use ENERGYHISTMIN1
    public static final String CHANNEL_METER_ENERGYHISTMIN1 = "energyHistMin1"; // energy of the previous minute
    public static final String CHANNEL_METER_ENERGYHISTMIN2 = "energyHistMin2"; // energy 2 minutes ago
    public static final String CHANNEL_METER_ENERGYHISTMIN3 = "energyHistMin3"; // energy 3 minutes ago
    // average of energyHistMin1/2/3 (Wh/minute), i.e. NOT a raw by_minute[] sample like the channels above
    public static final String CHANNEL_METER_ENERGYAVGLAST3MIN = "energyAvgLast3Min";
    public static final String CHANNEL_METER_TOTALKWH = "totalKWH";
    public static final String CHANNEL_METER_TOTALENERGY = "totalEnergy";
    public static final String CHANNEL_EMETER_TOTALRET = "returnedKWH";
    public static final String CHANNEL_EMETER_RETURNEDENERGY = "returnedEnergy";
    public static final String CHANNEL_EMETER_REACTWATTS = "reactiveWatts"; // deprecated, use CHANNEL_EMETER_REACTPOWER
    public static final String CHANNEL_EMETER_REACTPOWER = "reactivePower";
    public static final String CHANNEL_EMETER_APPARENT = "apparentPower";
    public static final String CHANNEL_EMETER_VOLTAGE = "voltage";
    public static final String CHANNEL_EMETER_CURRENT = "current";
    public static final String CHANNEL_EMETER_FREQUENCY = "frequency";
    public static final String CHANNEL_EMETER_PFACTOR = "powerFactor";
    public static final String CHANNEL_EMETER_RESETTOTAL = "resetTotals"; // meterN group (switch/pm1/em1 devices)
    public static final String CHANNEL_GROUP_NMETER = "nmeter";
    public static final String CHANNEL_NMETER_CURRENT = "ncurrent";
    public static final String CHANNEL_NMETER_IXSUM = "ixsum";
    public static final String CHANNEL_NMETER_MISMATCH = "nmismatch";
    public static final String CHANNEL_NMETER_MTRESHHOLD = "nmTreshhold"; // deprecated, use CHANNEL_NMETER_THRESHOLD
    public static final String CHANNEL_NMETER_THRESHOLD = "nmThreshold";

    public static final String CHANNEL_GROUP_SENSOR = "sensors";
    public static final String CHANNEL_SENSOR_TEMP = "temperature";
    public static final String CHANNEL_SENSOR_HUM = "humidity";
    public static final String CHANNEL_SENSOR_LUX = "lux";
    public static final String CHANNEL_SENSOR_PPM = "ppm";
    public static final String CHANNEL_SENSOR_VOLTAGE = "voltage";
    public static final String CHANNEL_SENSOR_ILLUM = "illumination";
    public static final String CHANNEL_SENSOR_VIBRATION = "vibration";
    public static final String CHANNEL_SENSOR_TILT = "tilt";
    public static final String CHANNEL_SENSOR_FLOOD = "flood";
    public static final String CHANNEL_SENSOR_SMOKE = "smoke";
    public static final String CHANNEL_SENSOR_MUTE = "mute"; // Smoke, Flood Gen4
    public static final String CHANNEL_SENSOR_STATE = "state";
    public static final String CHANNEL_SENSOR_VALVE = "valve";
    public static final String CHANNEL_SENSOR_SSTATE = "status"; // Shelly Gas
    public static final String CHANNEL_SENSOR_MOTION_ACT = "motionActive";
    public static final String CHANNEL_SENSOR_MOTION = "motion";
    public static final String CHANNEL_SENSOR_MOTION_TS = "motionTimestamp";
    public static final String CHANNEL_SENSOR_SLEEPTIME = "sensorSleepTime";
    public static final String CHANNEL_SENSOR_ALARM_STATE = "alarmState";
    public static final String CHANNEL_SENSOR_ERROR = "lastError";
    public static final String CHANNEL_SENSOR_ROTATIONX = "rotationX"; // BLU Remote
    public static final String CHANNEL_SENSOR_ROTATIONY = "rotationY"; // BLU Remote
    public static final String CHANNEL_SENSOR_ROTATIONZ = "rotationZ"; // BLU Remote
    public static final String CHANNEL_SENSOR_CHANNEL = "channel"; // BLU Remote
    public static final String CHANNEL_SENSOR_STEPS = "steps"; // BLU Remote
    public static final String CHANNEL_SENSOR_PRESENCE = "presence"; // Shelly Presence: zone occupancy (ON=detected)
    public static final String CHANNEL_SENSOR_OBJECT_COUNT = "objectCount"; // Shelly Presence: objects in zone
    public static final String CHANNEL_SENSOR_DIRECTION = "direction"; // BLU Remote
    public static final String CHANNEL_SENSOR_DISTANCE = "distance"; // BLU DIstance
    public static final String CHANNEL_SENSOR_RAINST = "rainStatus"; // BLU Weather
    public static final String CHANNEL_SENSOR_WINDSP = "windSpeed"; // BLU Weather
    public static final String CHANNEL_SENSOR_WINDDIR = "windDirection"; // BLU Weather
    public static final String CHANNEL_SENSOR_GUSTSP = "gustSpeed"; // BLU Weather
    public static final String CHANNEL_SENSOR_UV = "uvIndex"; // BLU Weather
    public static final String CHANNEL_SENSOR_PRESSURE = "pressure"; // BLU Weather
    public static final String CHANNEL_SENSOR_DEWPOINT = "dewPoint"; // BLU Weather
    public static final String CHANNEL_SENSOR_PRECIPITATION = "precipitation"; // BLU Weather
    public static final String CHANNEL_SENSOR_WINDDIR_STR = "windDirectionStr"; // BLU Weather
    public static final String CHANNEL_SENSOR_APPARENT_TEMP = "apparentTemp"; // BLU Weather
    public static final String CHANNEL_SENSOR_SEALEVEL_PRESSURE = "seaLevelPressure"; // BLU Weather

    // Control channels
    public static final String CHANNEL_CONTROL_SETTEMP = "targetTemp"; // TRV
    public static final String CHANNEL_CONTROL_POSITION = "position"; // TRV
    public static final String CHANNEL_CONTROL_MODE = "mode"; // TRV
    public static final String CHANNEL_CONTROL_BCONTROL = "boost"; // TRV
    public static final String CHANNEL_CONTROL_BTIMER = "boostTimer"; // TRV
    public static final String CHANNEL_CONTROL_SCHEDULE = "schedule"; // TRV
    public static final String CHANNEL_CONTROL_PROFILE = "selectedProfile"; // TRV
    public static final String CHANNEL_CONTROL_ALARM_MODE = "alarmMode"; // Flood Gen4
    public static final String CHANNEL_CONTROL_REPORT_HOLDOFF = "reportHoldoff"; // Flood Gen4

    // External sensors for Shelly1/1PM
    public static final String CHANNEL_ESENSOR_TEMP1 = CHANNEL_SENSOR_TEMP + "1";
    public static final String CHANNEL_ESENSOR_TEMP2 = CHANNEL_SENSOR_TEMP + "2";
    public static final String CHANNEL_ESENSOR_TEMP3 = CHANNEL_SENSOR_TEMP + "3";
    public static final String CHANNEL_ESENSOR_TEMP4 = CHANNEL_SENSOR_TEMP + "4";
    public static final String CHANNEL_ESENSOR_TEMP5 = CHANNEL_SENSOR_TEMP + "5";
    public static final String CHANNEL_ESENSOR_HUMIDITY = CHANNEL_SENSOR_HUM;
    public static final String CHANNEL_ESENSOR_VOLTAGE = CHANNEL_SENSOR_VOLTAGE;
    public static final String CHANNEL_ESENSOR_DIGITALINPUT = "digitalInput";
    public static final String CHANNEL_ESENSOR_ANALOGINPUT = "analogInput";
    public static final String CHANNEL_ESENSOR_INPUT = "input";
    public static final String CHANNEL_ESENSOR_INPUT1 = CHANNEL_ESENSOR_INPUT + "1";

    public static final String CHANNEL_GROUP_CONTROL = "control";
    public static final String CHANNEL_CTRL_SENSOR_ENABLE = "sensorEnable"; // Shelly Presence: enable/disable radar
    public static final String CHANNEL_SENSE_KEY = "key";

    public static final String CHANNEL_GROUP_BATTERY = "battery";
    public static final String CHANNEL_SENSOR_BAT_LEVEL = "batteryLevel";
    public static final String CHANNEL_SENSOR_BAT_LOW = "lowBattery";
    public static final String CHANNEL_SENSOR_CAPACITOR_VOLTAGE = "capacitorVoltage"; // BLU Weather

    // Wall Display Media Player
    public static final String CHANNEL_GROUP_MEDIA = "media";
    public static final String CHANNEL_MEDIA_CONTROL = "mediaControl";
    public static final String CHANNEL_MEDIA_VOLUME = "volume";
    public static final String CHANNEL_MEDIA_TITLE = "title";
    public static final String CHANNEL_MEDIA_ARTIST = "artist";
    public static final String CHANNEL_MEDIA_ALBUM = "album";
    public static final String CHANNEL_MEDIA_TYPE = "mediaType";
    public static final String CHANNEL_MEDIA_PLAY_MEDIA_ID = "playMediaId";
    public static final String CHANNEL_MEDIA_PLAY_RADIO_FAV_ID = "playRadioFavId";

    // Wall Display Thermostat reuses the "control" group and CHANNEL_CONTROL_SETTEMP ("targetTemp") from the TRV
    // channel set; current_C/output are covered by the existing sensors#temperature / relay#output channels.
    public static final String CHANNEL_THERMOSTAT_ENABLE = "thermostatEnable";

    public static final String CHANNEL_GROUP_LIGHT_CONTROL = "control";
    public static final String CHANNEL_LIGHT_COLOR_MODE = "mode";
    public static final String CHANNEL_LIGHT_POWER = "power";
    public static final String CHANNEL_LIGHT_DEFSTATE = "defaultState";
    public static final String CHANNEL_GROUP_LIGHT_CHANNEL = "channel";
    public static final String CHANNEL_GROUP_LIGHT_INDEX = "light";

    // Bulb/RGBW2 in color mode
    public static final String CHANNEL_GROUP_COLOR_CONTROL = "color";
    public static final String CHANNEL_COLOR_PICKER = "hsb";
    public static final String CHANNEL_COLOR_FULL = "full";
    public static final String CHANNEL_COLOR_RED = "red";
    public static final String CHANNEL_COLOR_GREEN = "green";
    public static final String CHANNEL_COLOR_BLUE = "blue";
    public static final String CHANNEL_COLOR_WHITE = "white";
    public static final String CHANNEL_COLOR_GAIN = "gain";
    public static final String CHANNEL_COLOR_EFFECT = "effect";

    // Bulb/RGBW2/Dup in White Mode
    public static final String CHANNEL_GROUP_WHITE_CONTROL = "white";
    public static final String CHANNEL_COLOR_TEMP_PCT = "temperature-pct";
    public static final String CHANNEL_COLOR_TEMP = "temperature";

    // full channel names
    public static final String CHAN_FULL_CONTROL_POWER = CHANNEL_GROUP_LIGHT_CONTROL + "#" + CHANNEL_LIGHT_POWER;
    public static final String CHAN_FULL_CONTROL_BRIGHT = CHANNEL_GROUP_LIGHT_CONTROL + "#" + CHANNEL_BRIGHTNESS;
    public static final String CHAN_FULL_PRIMARY_COLOR = CHANNEL_GROUP_COLOR_CONTROL + "#" + CHANNEL_COLOR_PICKER;
    public static final String CHAN_FULL_WHITE_BRIGHT = CHANNEL_GROUP_WHITE_CONTROL + "#" + CHANNEL_BRIGHTNESS;

    // advanced channel types
    public static final ChannelTypeUID TYPE_UID_ADV_POWER = new ChannelTypeUID(BINDING_ID,
            ShellyBindingConstants.KEY_POWERADVANCED);
    public static final ChannelTypeUID TYPE_UID_ADV_BRIGHT = new ChannelTypeUID(BINDING_ID,
            ShellyBindingConstants.KEY_BRIGHTNESSADVANCED);

    // Device Status
    public static final String CHANNEL_GROUP_DEV_STATUS = "device";
    public static final String CHANNEL_DEVST_NAME = "deviceName";
    public static final String CHANNEL_DEVST_GATEWAY = "gatewayDevice";
    public static final String CHANNEL_DEVST_UPTIME = "uptime";
    public static final String CHANNEL_DEVST_HEARTBEAT = "heartBeat";
    public static final String CHANNEL_DEVST_RSSI = "wifiSignal";
    public static final String CHANNEL_DEVST_ITEMP = "internalTemp";
    public static final String CHANNEL_DEVST_WAKEUP = "wakeupReason";
    public static final String CHANNEL_DEVST_WAKEUP_PERIOD = "wakeupPeriod";
    public static final String CHANNEL_DEVST_RESTARTREQ = "restartReq";
    public static final String CHANNEL_DEVST_ALARM = "alarm";
    public static final String CHANNEL_DEVST_ACCUWATTS = "accumulatedWatts";
    public static final String CHANNEL_DEVST_ACCUMULATEDPOWER = "accumulatedPower";
    public static final String CHANNEL_DEVST_ACCURETURNED = "accumulatedReturned"; // deprecated, use
                                                                                   // CHANNEL_DEVST_ACCURETURNEDENERGY
    public static final String CHANNEL_DEVST_ACCURETURNEDENERGY = "accumulatedReturnedEnergy";
    public static final String CHANNEL_DEVST_ACCUAPPARENT = "accumulatedApparent";
    public static final String CHANNEL_DEVST_ACCUTOTAL = "accumulatedWTotal"; // deprecated, use
                                                                              // CHANNEL_DEVST_TOTALENERGY
    public static final String CHANNEL_DEVST_TOTALKWH = "totalKWH"; // deprecated (device group), use
                                                                    // CHANNEL_DEVST_TOTALENERGY
    public static final String CHANNEL_DEVST_TOTALENERGY = "totalEnergy";
    public static final String CHANNEL_DEVST_RESETTOTAL = CHANNEL_EMETER_RESETTOTAL; // device group (3EM only)

    public static final String CHANNEL_DEVST_CHARGER = "charger";
    public static final String CHANNEL_DEVST_UPDATE = "updateAvailable";
    public static final String CHANNEL_DEVST_DEBUG = "deviceDebug";
    public static final String CHANNEL_DEVST_SELFTTEST = "selfTest";
    public static final String CHANNEL_DEVST_VOLTAGE = "supplyVoltage";
    public static final String CHANNEL_DEVST_CALIBRATED = "calibrated";
    public static final String CHANNEL_DEVST_FIRMWARE = "firmware";
    public static final String CHANNEL_DEVST_RELAY_IN_THERMOSTAT = "relayInThermostat";
    public static final String CHANNEL_DEVST_SENSOR_IN_THERMOSTAT = "sensorInThermostat";

    // Diagnostics (Gen2+ only)
    public static final String CHANNEL_GROUP_DIAG = "diagnostics";
    public static final String CHANNEL_DIAG_TOTALMEM = "totalMem";
    public static final String CHANNEL_DIAG_FREEMEM = "freeMem";
    public static final String CHANNEL_DIAG_TOTALFS = "totalFS";
    public static final String CHANNEL_DIAG_FREEFS = "freeFS";
    public static final String CHANNEL_DIAG_RESTARTS = "restarts";
    public static final String CHANNEL_DIAG_TIMEOUTERRORS = "timeoutErrors";
    public static final String CHANNEL_DIAG_ALARMS = "alarms";
    public static final String CHANNEL_DIAG_LASTALARM = "lastAlarm";
    public static final String CHANNEL_DIAG_PROTOCOLERRORS = "protocolErrors";
    public static final String CHANNEL_DIAG_MAXITEMP = "maxInternalTemp";

    public static final String CHANNEL_LED_STATUS_DISABLE = "statusLed";
    public static final String CHANNEL_LED_POWER_DISABLE = "powerLed";
    public static final String CHANNEL_DEVST_SCREEN = "screen"; // Wall Display
    // Button/xi3
    public static final String CHANNEL_GROUP_STATUS = "status";
    public static final String CHANNEL_STATUS_EVENTTYPE = "lastEvent";
    public static final String CHANNEL_STATUS_EVENTTYPE1 = CHANNEL_STATUS_EVENTTYPE + "1";
    public static final String CHANNEL_STATUS_EVENTTYPE2 = CHANNEL_STATUS_EVENTTYPE + "2";
    public static final String CHANNEL_STATUS_EVENTCOUNT = "eventCount";
    public static final String CHANNEL_STATUS_EVENTCOUNT1 = CHANNEL_STATUS_EVENTCOUNT + "1";
    public static final String CHANNEL_STATUS_EVENTCOUNT2 = CHANNEL_STATUS_EVENTCOUNT + "2";

    // LoRa
    public static final String CHANNEL_GROUP_LORA = "lora";
    public static final String CHANNEL_LORA_RXDATA = "dataRx"; // Regular String
    public static final String CHANNEL_LORA_TXDATA = "dataTx"; // Regular String
    public static final String CHANNEL_LORA_RXDATARAW = "dataRxRaw"; // BASE64-encoded string
    public static final String CHANNEL_LORA_TXDATARAW = "dataTxRaw";// BASE64-encoded string
    public static final String CHANNEL_LORA_RXBYTES = "bytesRx";
    public static final String CHANNEL_LORA_TXBYTES = "bytesTx";
    public static final String CHANNEL_LORA_TXERRORS = "errorsTx";
    public static final String CHANNEL_LORA_RSSI = "rssi";
    public static final String CHANNEL_LORA_SNR = "snr";
    public static final String CHANNEL_LORA_AIRTIME = "airtime";

    // General
    public static final String CHANNEL_LAST_UPDATE = "lastUpdate";
    public static final String CHANNEL_EVENT_TRIGGER = "event";
    public static final String CHANNEL_BUTTON_TRIGGER = "button";
    public static final String CHANNEL_BUTTON_TRIGGER1 = CHANNEL_BUTTON_TRIGGER + "1";
    public static final String CHANNEL_BUTTON_TRIGGER2 = CHANNEL_BUTTON_TRIGGER + "2";

    public static final String SHELLY_API_MIN_FWVERSION = "v1.8.2";
    public static final String SHELLY_API_MIN_FWCOIOT = "v1.6";// v1.6.0+
    public static final String SHELLY_API_FWCOIOT2 = "v1.8";// CoAP 2 with FW 1.8+
    public static final String SHELLY_API_FW_110 = "v1.10"; // FW 1.10 or newer detected, activates some add feature
    public static final String SHELLY2_API_MIN_FWVERSION = "v0.10.1"; // Gen 2 minimum FW

    // Unprefixed (unlike the "v"-prefixed Gen1 constants above) to match Gen2+ profile.fwVersion (e.g. "1.2.3")
    public static final String SHELLY2_API_FW_BLEAUTOSCAN = "2.0"; // FW 2.0+: BLE.SetConfig enable flag removed

    // Alarm types/messages
    public static final String ALARM_TYPE_NONE = "NONE";
    public static final String ALARM_TYPE_RESTARTED = "RESTARTED";
    public static final String ALARM_TYPE_OVERTEMP = "OVERTEMP";
    public static final String ALARM_TYPE_OVERPOWER = "OVERPOWER";
    public static final String ALARM_TYPE_OVERLOAD = "OVERLOAD";
    public static final String ALARM_TYPE_LOADERR = "LOAD_ERROR";
    public static final String ALARM_TYPE_SENSOR_ERROR = "SENSOR_ERROR";
    public static final String ALARM_TYPE_LOW_BATTERY = "LOW_BATTERY";
    public static final String ALARM_TYPE_VALVE_ERROR = "VALVE_ERROR";
    public static final String ALARM_TYPE_BTH_ENCRYPTED = "BTH_ENCRYPTED";
    public static final String ALARM_TYPE_BTH_UNKNOWN_TYPE = "BTH_UNKNOWN_TYPE";
    public static final String ALARM_TYPE_FLOOD = "FLOOD";
    public static final String ALARM_TYPE_MUTED = "ALARM_MUTED";
    public static final String ALARM_TYPE_LORA_RECEIVED = "LORA_RECEIVED";
    public static final String EVENT_TYPE_VIBRATION = "VIBRATION";

    // Event types
    public static final String EVENT_TYPE_RELAY = "relay";
    public static final String EVENT_TYPE_ROLLER = "roller";
    public static final String EVENT_TYPE_LIGHT = "light";
    public static final String EVENT_TYPE_SENSORDATA = "report";

    // URI for the EventServlet
    public static final String SHELLY1_CALLBACK_URI = "/shelly/event";
    public static final String SHELLY2_CALLBACK_URI = "/shelly/wsevent";

    public static final int DIM_STEPSIZE = 5;

    // Formatting: Number of scaling digits
    public static final int DIGITS_NONE = 0;
    public static final int DIGITS_WATT = 2;
    public static final int DIGITS_VAR = 2;
    public static final int DIGITS_KWH = 3;
    public static final int DIGITS_VOLT = 2;
    public static final int DIGITS_VOLT_PRECISE = 3;
    public static final int DIGITS_AMPERE = 3;
    public static final int DIGITS_FREQUENCY = 2;
    public static final int DIGITS_TEMP = 1;
    public static final int DIGITS_LUX = 0;
    public static final int DIGITS_PERCENT = 1;
    public static final int DIGITS_ROTATION = 1;
    public static final int DIGITS_DISTANCE = 0;
    public static final int DIGITS_WIND = 2; // BTHome 0x44 Speed has 0.01 m/s resolution
    public static final int DIGITS_PRECIPITATION = 1;
    public static final int DIGITS_PRESSURE = 2; // BTHome 0x04 Pressure has 0.01 hPa resolution
    public static final int DIGITS_UV = 0; // UV Index is conventionally reported as a whole number (0-11+)

    public static final int SHELLY_API_TIMEOUT_MS = 10000;
    public static final int UPDATE_STATUS_INTERVAL_SECONDS = 3; // check for updates every x sec
    public static final int UPDATE_SKIP_COUNT = 20; // update every x triggers or when a key was pressed
    public static final int UPDATE_MIN_DELAY = 15;// update every x triggers or when a key was pressed
    public static final int UPDATE_SETTINGS_INTERVAL_SECONDS = 60; // check for updates every x sec
    public static final int HEALTH_CHECK_INTERVAL_SEC = 300; // Health check interval, 5min
    public static final int VIBRATION_FILTER_SEC = 5; // Absorb duplicate vibration events for xx sec

    public static final String BUNDLE_RESOURCE_SNIPLETS = "sniplets"; // where to find code sniplets in the bundle
    public static final String BUNDLE_RESOURCE_SCRIPTS = "scripts"; // where to find scrips in the bundle

    public static final int DEFAULT_LOCAL_PORT = 8080;

    public static final String ALIAS_SHELLY2API = "shelly2api";
    public static final String ALIAS_SHELLY2SERVLET = "shelly2servlet";

    public static final String AUTH_ALGORITHM = "algorithm";
    public static final String AUTH_AUTH = "auth";
    public static final String AUTH_NONCE = "nonce";
    public static final String AUTH_REALM = "realm";

    public static final String BTH_ACCELERATION = "Acceleration";
    public static final String BTH_ACCELERATIONSIGNED = "AccelerationSigned";
    public static final String BTH_BATTERYCHARGING = "BatteryCharging";
    public static final String BTH_BATTERYLOW = "BatteryLow";
    public static final String BTH_BTHRAW = "bthRaw";
    public static final String BTH_BTHTEXT = "bthText";
    public static final String BTH_CARBONMONOXIDE = "CarbonMonoxide";
    public static final String BTH_CHANNEL = "Channel";
    public static final String BTH_CO2 = "Co2";
    public static final String BTH_COLD = "Cold";
    public static final String BTH_CONDUCTIVITY = "Conductivity";
    public static final String BTH_CONNECTIVITY = "Connectivity";
    public static final String BTH_DEVICEID = "DeviceId";
    public static final String BTH_DEWPOINT = "Dewpoint";
    public static final String BTH_DISTANCE_M = "Distance_m";
    public static final String BTH_DISTANCE_MM = "Distance_mm";
    public static final String BTH_DOOR = "Door";
    public static final String BTH_DURATION = "Duration";
    public static final String BTH_FIRMWARE24 = "Firmware24";
    public static final String BTH_FIRMWARE32 = "Firmware32";
    public static final String BTH_GARAGEDOOR = "GarageDoor";
    public static final String BTH_GENERICBOOLEAN = "GenericBoolean";
    public static final String BTH_GYROSCOPE = "Gyroscope";
    public static final String BTH_HEAT = "Heat";
    public static final String BTH_ILLUMINANCE = "Illuminance";
    public static final String BTH_LIGHT = "Light";
    public static final String BTH_LIGHTLEVEL = "LightLevel";
    public static final String BTH_LOCK = "Lock";
    public static final String BTH_MASS_KG = "Mass_kg";
    public static final String BTH_MASS_LB = "Mass_lb";
    public static final String BTH_MOISTURE = "Moisture";
    public static final String BTH_MOISTURE16 = "Moisture16";
    public static final String BTH_MOISTURE8 = "Moisture8";
    public static final String BTH_MOVING = "Moving";
    public static final String BTH_OCCUPANCY = "Occupancy";
    public static final String BTH_OPENING = "Opening";
    public static final String BTH_PID = "pid";
    public static final String BTH_PLUG = "Plug";
    public static final String BTH_PM10 = "PM10";
    public static final String BTH_PM2_5 = "PM2_5";
    public static final String BTH_PRECIPITATION = "Precipitation";
    public static final String BTH_PRESENCE = "Presence";
    public static final String BTH_PRESSURE = "Pressure";
    public static final String BTH_PROBLEM = "Problem";
    public static final String BTH_ROTATIONALSPEED = "RotationalSpeed";
    public static final String BTH_RUNNING = "Running";
    public static final String BTH_SAFETY = "Safety";
    public static final String BTH_SETTINGSREVISION = "SettingsRevision";
    public static final String BTH_SMOKE = "Smoke";
    public static final String BTH_SOUND = "Sound";
    public static final String BTH_SPEEDSIGNED = "SpeedSigned";
    public static final String BTH_TAMPER = "Tamper";
    public static final String BTH_TIMESTAMP = "Timestamp";
    public static final String BTH_TVOC = "TVOC";
    public static final String BTH_UVINDEX = "UVIndex";
    public static final String BTH_VIBRATION = "Vibration";
    public static final String BTH_VOLUMEFLOWRATE = "VolumeFlowRate";
    public static final String BTH_VOLUMESTORAGE = "VolumeStorage";
    public static final String BTH_WATER = "Water";
    public static final String BTH_WINDOW = "Window";

    public static final String CHANNEL_TYPE_BOOSTCONTROL = "boostControl";
    public static final String CHANNEL_TYPE_COLORBLUE = "colorBlue";
    public static final String CHANNEL_TYPE_COLOREFFECTBULB = "colorEffectBulb";
    public static final String CHANNEL_TYPE_COLOREFFECTRGBW2 = "colorEffectRGBW2";
    public static final String CHANNEL_TYPE_COLORFULL = "colorFull";
    public static final String CHANNEL_TYPE_COLORGAIN = "colorGain";
    public static final String CHANNEL_TYPE_COLORGREEN = "colorGreen";
    public static final String CHANNEL_TYPE_COLORMAIN = "colorMain";
    public static final String CHANNEL_TYPE_COLORRED = "colorRed";
    public static final String CHANNEL_TYPE_COLORWHITE = "colorWhite";
    public static final String CHANNEL_TYPE_CONTROLMODE = "controlMode";
    public static final String CHANNEL_TYPE_CONTROLPROFILE = "controlProfile";
    public static final String CHANNEL_TYPE_CONTROLSCHEDULE = "controlSchedule";
    public static final String CHANNEL_TYPE_DEVICEFIRMWARE = "deviceFirmware";
    public static final String CHANNEL_TYPE_DIAGALARMS = "diagAlarms";
    public static final String CHANNEL_TYPE_DIAGFREEFS = "diagFreeFS";
    public static final String CHANNEL_TYPE_DIAGFREEMEM = "diagFreeMem";
    public static final String CHANNEL_TYPE_DIAGLASTALARM = "diagLastAlarm";
    public static final String CHANNEL_TYPE_DIAGMAXINTERNALTEMP = "diagMaxInternalTemp";
    public static final String CHANNEL_TYPE_DIAGPROTOCOLERRORS = "diagProtocolErrors";
    public static final String CHANNEL_TYPE_DIAGRESTARTS = "diagRestarts";
    public static final String CHANNEL_TYPE_DIAGTIMEOUTERRORS = "diagTimeoutErrors";
    public static final String CHANNEL_TYPE_DIAGTOTALFS = "diagTotalFS";
    public static final String CHANNEL_TYPE_DIAGTOTALMEM = "diagTotalMem";
    public static final String CHANNEL_TYPE_DIMMERBRIGHTNESS = "dimmerBrightness";
    public static final String CHANNEL_TYPE_DISPLAYSCREEN = "displayScreen";
    public static final String CHANNEL_TYPE_FLOODALARMMODE = "floodAlarmMode";
    public static final String CHANNEL_TYPE_FLOODREPORTHOLDOFF = "floodReportHoldoff";
    public static final String CHANNEL_TYPE_INPUTSTATE = "inputState";
    public static final String CHANNEL_TYPE_LASTPOWER1 = "lastPower1";
    public static final String CHANNEL_TYPE_LEDPOWERDISABLE = "ledPowerDisable";
    public static final String CHANNEL_TYPE_LEDSTATUSDISABLE = "ledStatusDisable";
    public static final String CHANNEL_TYPE_LORAAIRTIME = "loraAirtime";
    public static final String CHANNEL_TYPE_LORARXBYTES = "loraRxBytes";
    public static final String CHANNEL_TYPE_LORARXDATA = "loraRxData";
    public static final String CHANNEL_TYPE_LORARXDATARAW = "loraRxDataRaw";
    public static final String CHANNEL_TYPE_LORASIGNAL = "loraSignal";
    public static final String CHANNEL_TYPE_LORASNR = "loraSNR";
    public static final String CHANNEL_TYPE_LORATXBYTES = "loraTxBytes";
    public static final String CHANNEL_TYPE_LORATXDATA = "loraTxData";
    public static final String CHANNEL_TYPE_LORATXDATARAW = "loraTxDataRaw";
    public static final String CHANNEL_TYPE_LORATXERRORS = "loraTxErrors";
    public static final String CHANNEL_TYPE_MEDIAALBUM = "mediaAlbum";
    public static final String CHANNEL_TYPE_MEDIAARTIST = "mediaArtist";
    public static final String CHANNEL_TYPE_MEDIACONTENTTYPE = "mediaContentType";
    public static final String CHANNEL_TYPE_MEDIATITLE = "mediaTitle";
    public static final String CHANNEL_TYPE_METERACCUAPPARENT = "meterAccuApparent";
    public static final String CHANNEL_TYPE_METERACCURETURNED = "meterAccuReturned";
    public static final String CHANNEL_TYPE_METERACCUTOTAL = "meterAccuTotal";
    public static final String CHANNEL_TYPE_METERACCUWATTS = "meterAccuWatts";
    public static final String CHANNEL_TYPE_METERAPPARENTPOWER = "meterApparentPower";
    public static final String CHANNEL_TYPE_METERCURRENT = "meterCurrent";
    public static final String CHANNEL_TYPE_METERFREQUENCY = "meterFrequency";
    public static final String CHANNEL_TYPE_METERPOWERFACTOR = "meterPowerFactor";
    public static final String CHANNEL_TYPE_METERREACTIVE = "meterReactive";
    public static final String CHANNEL_TYPE_METERREACTIVEPOWER = "meterReactivePower";
    public static final String CHANNEL_TYPE_METERRESETTOTALS = "meterResetTotals";
    public static final String CHANNEL_TYPE_METERRETURNED = "meterReturned";
    public static final String CHANNEL_TYPE_METERRETURNEDENERGY = "meterReturnedEnergy";
    public static final String CHANNEL_TYPE_METERTOTAL = "meterTotal";
    public static final String CHANNEL_TYPE_METERVOLTAGE = "meterVoltage";
    public static final String CHANNEL_TYPE_METERWATTS = "meterWatts";
    public static final String CHANNEL_TYPE_PRESENCESENSORENABLE = "presenceSensorEnable";
    public static final String CHANNEL_TYPE_RELAYOUTPUT = "relayOutput";
    public static final String CHANNEL_TYPE_ROLLERFAVORITE = "rollerFavorite";
    public static final String CHANNEL_TYPE_ROLLERPOSITION = "rollerPosition";
    public static final String CHANNEL_TYPE_ROLLERSAFETY = "rollerSafety";
    public static final String CHANNEL_TYPE_ROLLERSHUTTER = "rollerShutter";
    public static final String CHANNEL_TYPE_ROLLERSTATE = "rollerState";
    public static final String CHANNEL_TYPE_ROLLERSTOP = "rollerStop";
    public static final String CHANNEL_TYPE_SENSEKEY = "senseKey";
    public static final String CHANNEL_TYPE_SENSORADC = "sensorADC";
    public static final String CHANNEL_TYPE_SENSORAPPARENTTEMP = "sensorApparentTemp";
    public static final String CHANNEL_TYPE_SENSORCAPACITORVOLTAGE = "sensorCapacitorVoltage";
    public static final String CHANNEL_TYPE_SENSORCHANNEL = "sensorChannel";
    public static final String CHANNEL_TYPE_SENSORCONTACT = "sensorContact";
    public static final String CHANNEL_TYPE_SENSORDEWPOINT = "sensorDewPoint";
    public static final String CHANNEL_TYPE_SENSORDIRECTION = "sensorDirection";
    public static final String CHANNEL_TYPE_SENSORDISTANCE = "sensorDistance";
    public static final String CHANNEL_TYPE_SENSORERROR = "sensorError";
    public static final String CHANNEL_TYPE_SENSOREXTANALOGINPUT = "sensorExtAnalogInput";
    public static final String CHANNEL_TYPE_SENSOREXTDIGITALINPUT = "sensorExtDigitalInput";
    public static final String CHANNEL_TYPE_SENSOREXTVOLT = "sensorExtVolt";
    public static final String CHANNEL_TYPE_SENSORFLOOD = "sensorFlood";
    public static final String CHANNEL_TYPE_SENSORGUSTSPEED = "sensorGustSpeed";
    public static final String CHANNEL_TYPE_SENSORILLUMINATION = "sensorIllumination";
    public static final String CHANNEL_TYPE_SENSORLUX = "sensorLux";
    public static final String CHANNEL_TYPE_SENSORMOTION = "sensorMotion";
    public static final String CHANNEL_TYPE_SENSORMUTE = "sensorMute";
    public static final String CHANNEL_TYPE_SENSOROBJECTCOUNT = "sensorObjectCount";
    public static final String CHANNEL_TYPE_SENSORPOSITION = "sensorPosition";
    public static final String CHANNEL_TYPE_SENSORPPM = "sensorPPM";
    public static final String CHANNEL_TYPE_SENSORPRECIPITATION = "sensorPrecipitation";
    public static final String CHANNEL_TYPE_SENSORPRESENCE = "sensorPresence";
    public static final String CHANNEL_TYPE_SENSORPRESSURE = "sensorPressure";
    public static final String CHANNEL_TYPE_SENSORRAIN = "sensorRain";
    public static final String CHANNEL_TYPE_SENSORROTATIONX = "sensorRotationX";
    public static final String CHANNEL_TYPE_SENSORROTATIONY = "sensorRotationY";
    public static final String CHANNEL_TYPE_SENSORROTATIONZ = "sensorRotationZ";
    public static final String CHANNEL_TYPE_SENSORSEALEVELPRESSURE = "sensorSeaLevelPressure";
    public static final String CHANNEL_TYPE_SENSORSMOKE = "sensorSmoke";
    public static final String CHANNEL_TYPE_SENSORSTATE = "sensorState";
    public static final String CHANNEL_TYPE_SENSORSTEPS = "sensorSteps";
    public static final String CHANNEL_TYPE_SENSORTILT = "sensorTilt";
    public static final String CHANNEL_TYPE_SENSORUVINDEX = "sensorUvIndex";
    public static final String CHANNEL_TYPE_SENSORVALVE = "sensorValve";
    public static final String CHANNEL_TYPE_SENSORVIBRATION = "sensorVibration";
    public static final String CHANNEL_TYPE_SENSORWAKEUP = "sensorWakeup";
    public static final String CHANNEL_TYPE_SENSORWINDDIRECTION = "sensorWindDirection";
    public static final String CHANNEL_TYPE_SENSORWINDDIRECTIONSTR = "sensorWindDirectionStr";
    public static final String CHANNEL_TYPE_SENSORWINDSPEED = "sensorWindSpeed";
    public static final String CHANNEL_TYPE_SYSTEM_ATMOSPHERIC_HUMIDITY = "system:atmospheric-humidity";
    public static final String CHANNEL_TYPE_SYSTEM_BATTERY_LEVEL = "system:battery-level";
    public static final String CHANNEL_TYPE_SYSTEM_BUTTON = "system:button";
    public static final String CHANNEL_TYPE_SYSTEM_COLOR_TEMPERATURE = "system:color-temperature";
    public static final String CHANNEL_TYPE_SYSTEM_COLOR_TEMPERATURE_ABS = "system:color-temperature-abs";
    public static final String CHANNEL_TYPE_SYSTEM_INDOOR_TEMPERATURE = "system:indoor-temperature";
    public static final String CHANNEL_TYPE_SYSTEM_LOW_BATTERY = "system:low-battery";
    public static final String CHANNEL_TYPE_SYSTEM_OUTDOOR_TEMPERATURE = "system:outdoor-temperature";
    public static final String CHANNEL_TYPE_SYSTEM_POWER = "system:power";
    public static final String CHANNEL_TYPE_SYSTEM_VOLUME = "system:volume";
    public static final String CHANNEL_TYPE_TIMERAUTOOFF = "timerAutoOff";
    public static final String CHANNEL_TYPE_TIMERAUTOON = "timerAutoOn";
    public static final String CHANNEL_TYPE_WHITEBRIGHTNESS = "whiteBrightness";

    public static final String COIOT_ALARM_STATE = "alarm state";
    public static final String COIOT_BRIGHTNESS = "Brightness";
    public static final String COIOT_COLORTEMPERATURE = "colortemperature";
    public static final String COIOT_CONCENTRATION = "concentration";
    public static final String COIOT_ENERGY_COUNTER = "energy counter";
    public static final String COIOT_EXTERNAL_TEMPERATURE = "external_temperature";
    public static final String COIOT_EXTERNAL_TEMPERATURE_C = "external temperature c";
    public static final String COIOT_EXTERNAL_TEMPERATURE_F = "external temperature f";
    public static final String COIOT_EXTTEMP = "extTemp";
    public static final String COIOT_EXT_HUMIDITY = "ext_humidity";
    public static final String COIOT_EXT_HUMIDITY_ARRAY = "ext_humidity_array";
    public static final String COIOT_EXT_POWER = "ext_power";
    public static final String COIOT_EXT_TEMPERATURE = "ext_temperature";
    public static final String COIOT_EXT_TEMPERATURE_ARRAY = "ext_temperature_array";
    public static final String COIOT_E_CNT = "e cnt";
    public static final String COIOT_INPUT = "Input";
    public static final String COIOT_INPUT_EVENT = "input event";
    public static final String COIOT_INPUT_EVENT_COUNTER = "input event counter";
    public static final String COIOT_LUMINOSITYLEVEL = "luminositylevel";
    public static final String COIOT_MULTICAST = "Multicast";
    public static final String COIOT_NETWORK_ERROR = "Network error";
    public static final String COIOT_NETWORK_INITIALIZATION_FAILED = "Network initialization failed";
    public static final String COIOT_OUTPUT = "Output";
    public static final String COIOT_OVERTEMP = "Overtemp";
    public static final String COIOT_PF = "pf";
    public static final String COIOT_RELAY0 = "relay0";
    public static final String COIOT_SELF_TEST_STATE = "self-test state";
    public static final String COIOT_SENSORERROR = "sensorerror";
    public static final String COIOT_SENSOR_STATE = "sensor state";
    public static final String COIOT_TC = "tc";
    public static final String COIOT_TEMPERATURE_C = "temperature c";
    public static final String COIOT_TEMPERATURE_C_CAPITAL = "Temperature C";
    public static final String COIOT_TEMPERATURE_F = "temperature f";
    public static final String COIOT_TEMPERATURE_F_CAPITAL = "Temperature F";
    public static final String COIOT_TF = "tf";
    public static final String COIOT_TOSTATE = "tostate";
    public static final String COIOT_VSWITCH = "vswitch";

    public static final String DEVICE_TYPE_BLU = "BLU";

    public static final String ERR_API_CALL_NOT_IMPLEMENTED = "API call not implemented";
    public static final String ERR_REQUEST_NOT_SUPPORTED = "Request not supported";
    public static final String ERR_UNABLE_TO_CONVERT_API_RESULT_TO_OBJECT = "Unable to convert API result to object";
    public static final String ERR_UPDATE_FOR_INVALID_RELAY_INDEX = "Update for invalid relay index";
    public static final String ERR_API_CALL_NOT_IMPLEMENTED_FOR_THIS_LED_TYPE = "API call not implemented for this LED type";
    public static final String ERR_API_TIMEOUT_OR_INCONSISTENT_RESULT = "API Timeout or inconsistent result";
    public static final String ERR_INVALID_ROLLERINDEX_ON_GETROLLERSTATUS = "Invalid rollerIndex on getRollerStatus";
    public static final String ERR_INVALID_SCRIPT_ID = "Invalid Script Id";
    public static final String ERR_METER_RESET_IS_ONLY_SUPPORTED_BY_THE_LIGHT_COMPONENT = "Meter reset is only supported by the Light component";
    public static final String ERR_NO_RELAY_SETTINGS = "No relay settings";
    public static final String ERR_ROLLER_POSITION = "roller position";
    public static final String ERR_RPC_SOCKET_IS_NOT_CONNECTED = "RPC socket is not connected";
    public static final String ERR_SCRIPT_CREATE_RETURNED_NO_SCRIPT_ID = "Script.Create returned no script id";
    public static final String ERR_UNABLE_TO_CREATE_JSON_OBJECT = "Unable to create JSON object";
    public static final String ERR_UPDATE_FOR_INVALID_ROLLER_INDEX = "Update for invalid roller index";
    public static final String ERR_VERSIONSTRING_IS_NULL = "versionString is null";

    public static final String GEN_G3 = "g3";
    public static final String GEN_G4 = "g4";

    public static final String HTTP_ACCEPT_RANGES = "accept-ranges";
    public static final String HTTP_CACHE_CONTROL = "Cache-Control";
    public static final String HTTP_ETAG = "ETag";
    public static final String HTTP_GET = "GET";
    public static final String HTTP_LAST_MODIFIED = "Last-Modified";
    public static final String HTTP_NO_CACHE = "no-cache";
    public static final String HTTP_NO_REFERRER = "no-referrer";
    public static final String HTTP_NO_STORE = "no-store";
    public static final String HTTP_ORIGIN = "Origin";
    public static final String HTTP_POST = "POST";
    public static final String HTTP_PRAGMA = "Pragma";
    public static final String HTTP_REFERRER_POLICY = "Referrer-Policy";
    public static final String HTTP_SAMEORIGIN = "SAMEORIGIN";
    public static final String HTTP_X_FRAME_OPTIONS = "X-Frame-Options";
    public static final String HTTP_X_SHELLY_LOGIN_STATE = "X-Shelly-Login-State";

    public static final String INF_CONNECTION_REPLACED = "Connection replaced";
    public static final String INF_INVALID_REMOTE_IP = "Invalid remote IP";
    public static final String INF_RESTART_REQUIRED = "restart required";
    public static final String INF_SOCKET_CLOSED = "Socket closed";
    public static final String INF_THING_DISPOSED = "Thing disposed";
    public static final String INF_THING_NOT_ACTIVE = "Thing not active";
    public static final String INF_UPDATE_INITIATED = "Update initiated";
    public static final String INF_WEBSOCKET_CONNECTION_CLOSED_ABNORMALLY = "WebSocket connection closed abnormally";
    public static final String INF_WEBSOCKET_ERROR = "WebSocket error";

    public static final String KEY_ALARMCOUNT = "alarmCount";
    public static final String KEY_BLUETOOTH = "Bluetooth";
    public static final String KEY_BRIGHTNESSADVANCED = "brightnessAdvanced";
    public static final String KEY_BYE = "Bye";
    public static final String KEY_CB = "cb";
    public static final String KEY_CIT = "cit";
    public static final String KEY_CODE = "code";
    public static final String KEY_COIOT_DISABLED = "COIOT_DISABLED";
    public static final String KEY_DENY = "DENY";
    public static final String KEY_DEVICERESTARTS = "deviceRestarts";
    public static final String KEY_DOWN = "down";
    public static final String KEY_DOWNLOAD = "download";
    public static final String KEY_ERROR = "error";
    public static final String KEY_GEN = "gen";
    public static final String KEY_IMGWIFI = "imgWiFi";
    public static final String KEY_LASTUPTIME = "lastUptime";
    public static final String KEY_LOG = "log";
    public static final String KEY_LOG1 = "log1";
    public static final String KEY_LONG_SHORT_PRESSED = "LONG_SHORT_PRESSED";
    public static final String KEY_NEW = "new";
    public static final String KEY_NNW = "NNW";
    public static final String KEY_NO_COIOT_DISCOVERY = "NO_COIOT_DISCOVERY";
    public static final String KEY_NO_COIOT_MULTICAST = "NO_COIOT_MULTICAST";
    public static final String KEY_NUMBERDEVICES = "numberDevices";
    public static final String KEY_NW = "NW";
    public static final String KEY_POWERADVANCED = "powerAdvanced";
    public static final String KEY_PRODUCTION_TEST = "production_test";
    public static final String KEY_PROTOCOLMESSAGES = "protocolMessages";
    public static final String KEY_READ = "read";
    public static final String KEY_REMAININGWATCHDOG = "remainingWatchdog";
    public static final String KEY_SHORT_LONG_PRESSED = "SHORT_LONG_PRESSED";
    public static final String KEY_STABLE = "stable";
    public static final String KEY_THINGHANDLER = "thingHandler";
    public static final String KEY_THINGNAME = "thingName";
    public static final String KEY_THINGSTATUS = "thingStatus";
    public static final String KEY_THINGSTATUSDESCR = "thingStatusDescr";
    public static final String KEY_THINGSTATUSDETAIL = "thingStatusDetail";
    public static final String KEY_TIMEOUT = "timeout";
    public static final String KEY_TIMEOUTSRECOVERED = "timeoutsRecovered";
    public static final String KEY_TRIPLE_PRESSED = "TRIPLE_PRESSED";
    public static final String KEY_UP = "up";
    public static final String KEY_USB = "USB";
    public static final String KEY_WIFIRSSI = "wifiRssi";
    public static final String KEY_WIFISIGNALRSSI = "wifiSignalRssi";
    public static final String KEY_WNW = "WNW";
    public static final String KEY_WSW = "WSW";

    public static final String LABEL_BATTERY_LOW = "Battery Low";
    public static final String LABEL_CHECK_FOR_UPDATE = "Check for Update";
    public static final String LABEL_COIOT_DISCOVERY = "CoIoT Discovery";
    public static final String LABEL_COIOT_MULTICAST = "CoIoT Multicast";
    public static final String LABEL_COIOT_STATUS = "CoIoT Status";
    public static final String LABEL_DEVICE_ALARM = "Device Alarm";
    public static final String LABEL_DISABLED_IN_SETTINGS = "Disabled in settings";
    public static final String LABEL_DISABLE_BLUETOOTH = "Disable Bluetooth";
    public static final String LABEL_DISABLE_CLOUD = "Disable Cloud";
    public static final String LABEL_DISABLE_DEBUG = "Disable Debug";
    public static final String LABEL_DISABLE_DEBUG_LOG_STREAMING = "Disable Debug Log Streaming";
    public static final String LABEL_DISABLE_ETHERNET = "Disable Ethernet";
    public static final String LABEL_DISABLE_RANGE_EXTENDER = "Disable Range Extender";
    public static final String LABEL_DISABLE_WIFI_RECOVERY = "Disable WiFi Recovery";
    public static final String LABEL_DISABLE_WIFI_ROAMING = "Disable WiFi Roaming";
    public static final String LABEL_ENABLE_BLUETOOTH = "Enable Bluetooth";
    public static final String LABEL_ENABLE_CLOUD = "Enable Cloud";
    public static final String LABEL_ENABLE_DEBUG = "Enable Debug";
    public static final String LABEL_ENABLE_DEBUG_LOG_STREAMING = "Enable Debug Log Streaming";
    public static final String LABEL_ENABLE_ETHERNET = "Enable Ethernet";
    public static final String LABEL_ENABLE_RANGE_EXTENDER = "Enable Range Extender";
    public static final String LABEL_ENABLE_WIFI_RECOVERY = "Enable WiFi Recovery";
    public static final String LABEL_ENABLE_WIFI_ROAMING = "Enable WiFi Roaming";
    public static final String LABEL_GET_DEBUG_LOG = "Get Debug log";
    public static final String LABEL_GET_DEBUG_LOG1 = "Get Debug log1";
    public static final String LABEL_HTTP_GET_FAILED = "HTTP GET failed";
    public static final String LABEL_INVALID_REQUEST = "Invalid Request";
    public static final String LABEL_INVALID_URL_OR_SYNTAX = "Invalid URL or syntax";
    public static final String LABEL_OK = "Ok";
    public static final String LABEL_OK_CAPS = "OK";
    public static final String LABEL_PROTECT_DEVICE = "Protect Device";
    public static final String LABEL_REBOOT_DEVICE = "Reboot Device";
    public static final String LABEL_RECONNECT_WIFI = "Reconnect WiFi";
    public static final String LABEL_RESET_STATISTICS = "Reset Statistics";
    public static final String LABEL_SET_COIOT_MULTICAST_MODE = "Set CoIoT Multicast Mode";
    public static final String LABEL_SET_COIOT_PEER_MODE = "Set CoIoT Peer Mode";
    public static final String LABEL_SHA_256_IS_UNAVAILABLE = "SHA-256 is unavailable";
    public static final String LABEL_THING_STATUS = "Thing Status";
    public static final String LABEL_WEAK_WIFI_SIGNAL = "Weak WiFi Signal";

    public static final String MARKER_NOT_CALIBRATED = "not calibrated";
    public static final String MARKER_UNABLE_TO_CREATE_OBJECT_OF_TYPE = "Unable to create object of type";

    public static final String MODEL_PLUGMG3 = "plugmg3";
    public static final String MODEL_PLUGPM = "plugpm";
    public static final String MODEL_PLUGSG3 = "plugsg3";
    public static final String MODEL_PLUGUS = "plugus";
    public static final String MODEL_SHELLY0110DIMG3 = "shelly0110dimg3";
    public static final String MODEL_SHELLY0110DIMG4 = "shelly0110dimg4";
    public static final String MODEL_SHELLY1 = "shelly1";
    public static final String MODEL_SHELLY1G3 = "shelly1g3";
    public static final String MODEL_SHELLY1G4 = "shelly1g4";
    public static final String MODEL_SHELLY1L = "shelly1l";
    public static final String MODEL_SHELLY1LG4 = "shelly1lg4";
    public static final String MODEL_SHELLY1MINI = "shelly1mini";
    public static final String MODEL_SHELLY1MINIG3 = "shelly1minig3";
    public static final String MODEL_SHELLY1MINIG4 = "shelly1minig4";
    public static final String MODEL_SHELLY1PM = "shelly1pm";
    public static final String MODEL_SHELLY1PMG3 = "shelly1pmg3";
    public static final String MODEL_SHELLY1PMG4 = "shelly1pmg4";
    public static final String MODEL_SHELLY1PMMINI = "shelly1pmmini";
    public static final String MODEL_SHELLY1PMMINIG3 = "shelly1pmminig3";
    public static final String MODEL_SHELLY1PMMINIG4 = "shelly1pmminig4";
    public static final String MODEL_SHELLY25_RELAY = "shelly25-relay";
    public static final String MODEL_SHELLY25_ROLLER = "shelly25-roller";
    public static final String MODEL_SHELLY2LG4 = "shelly2lg4";
    public static final String MODEL_SHELLY2PMG4 = "shelly2pmg4";
    public static final String MODEL_SHELLY2_RELAY = "shelly2-relay";
    public static final String MODEL_SHELLY2_ROLLER = "shelly2-roller";
    public static final String MODEL_SHELLY3EM63G3 = "shelly3em63g3";
    public static final String MODEL_SHELLY4PRO = "shelly4pro";
    public static final String MODEL_SHELLYAZHT = "shellyazht";
    public static final String MODEL_SHELLYBLUBUTTON = "shellyblubutton";
    public static final String MODEL_SHELLYBLUDISTANCE = "shellybludistance";
    public static final String MODEL_SHELLYBLUDW = "shellybludw";
    public static final String MODEL_SHELLYBLUGW = "shellyblugw";
    public static final String MODEL_SHELLYBLUGWG3 = "shellyblugwg3";
    public static final String MODEL_SHELLYBLUHT = "shellybluht";
    public static final String MODEL_SHELLYBLUMOTION = "shellyblumotion";
    public static final String MODEL_SHELLYBLURCBUTTON4 = "shellyblurcbutton4";
    public static final String MODEL_SHELLYBLUREMOTE = "shellybluremote";
    public static final String MODEL_SHELLYBLUWALLSWITCH4 = "shellybluwallswitch4";
    public static final String MODEL_SHELLYBLUWS90 = "shellybluws90";
    public static final String MODEL_SHELLYBULB = "shellybulb";
    public static final String MODEL_SHELLYBULBDUO = "shellybulbduo";
    public static final String MODEL_SHELLYBUTTON1 = "shellybutton1";
    public static final String MODEL_SHELLYBUTTON2 = "shellybutton2";
    public static final String MODEL_SHELLYCOLORBLBG3 = "shellycolorblbg3";
    public static final String MODEL_SHELLYCOLORBULB = "shellycolorbulb";
    public static final String MODEL_SHELLYDDIMMERG3 = "shellyddimmerg3";
    public static final String MODEL_SHELLYDDIMMERG4 = "shellyddimmerg4";
    public static final String MODEL_SHELLYDIMMER = "shellydimmer";
    public static final String MODEL_SHELLYDIMMER2 = "shellydimmer2";
    public static final String MODEL_SHELLYDIMMERG3 = "shellydimmerg3";
    public static final String MODEL_SHELLYDIMMERG4 = "shellydimmerg4";
    public static final String MODEL_SHELLYDIMMERG4US = "shellydimmerg4us";
    public static final String MODEL_SHELLYDUOBULBG3 = "shellyduobulbg3";
    public static final String MODEL_SHELLYDW = "shellydw";
    public static final String MODEL_SHELLYDW2 = "shellydw2";
    public static final String MODEL_SHELLYEM = "shellyem";
    public static final String MODEL_SHELLYEM3 = "shellyem3";
    public static final String MODEL_SHELLYEMG3 = "shellyemg3";
    public static final String MODEL_SHELLYEMG4 = "shellyemg4";
    public static final String MODEL_SHELLYEMMINI = "shellyemmini";
    public static final String MODEL_SHELLYEMMINIG4 = "shellyemminig4";
    public static final String MODEL_SHELLYFLOOD = "shellyflood";
    public static final String MODEL_SHELLYFLOODG4 = "shellyfloodg4";
    public static final String MODEL_SHELLYFLOODSG4 = "shellyfloodsg4";
    public static final String MODEL_SHELLYGAS = "shellygas";
    public static final String MODEL_SHELLYHT = "shellyht";
    public static final String MODEL_SHELLYI4G3 = "shellyi4g3";
    public static final String MODEL_SHELLYI4G4 = "shellyi4g4";
    public static final String MODEL_SHELLYIX3 = "shellyix3";
    public static final String MODEL_SHELLYMOTION = "shellymotion";
    public static final String MODEL_SHELLYMOTION2 = "shellymotion2";
    public static final String MODEL_SHELLYMOTIONSENSOR = "shellymotionsensor";
    public static final String MODEL_SHELLYOUTDOORSG3 = "shellyoutdoorsg3";
    public static final String MODEL_SHELLYPLUGMG3 = "shellyplugmg3";
    public static final String MODEL_SHELLYPLUGPMG3 = "shellyplugpmg3";
    public static final String MODEL_SHELLYPLUGPMGEN3 = "shellyplugpmgen3";
    public static final String MODEL_SHELLYPLUGSG3 = "shellyplugsg3";
    public static final String MODEL_SHELLYPLUGUS = "shellyplugus";
    public static final String MODEL_SHELLYPLUGUSG4 = "shellyplugusg4";
    public static final String MODEL_SHELLYPLUS010V = "shellyplus010v";
    public static final String MODEL_SHELLYPLUS1 = "shellyplus1";
    public static final String MODEL_SHELLYPLUS10V = "shellyplus10v";
    public static final String MODEL_SHELLYPLUS1L = "shellyplus1l";
    public static final String MODEL_SHELLYPLUS1PM = "shellyplus1pm";
    public static final String MODEL_SHELLYPLUS2L = "shellyplus2l";
    public static final String MODEL_SHELLYPLUS2PM_RELAY = "shellyplus2pm-relay";
    public static final String MODEL_SHELLYPLUS2PM_ROLLER = "shellyplus2pm-roller";
    public static final String MODEL_SHELLYPLUS3EM63 = "shellyplus3em63";
    public static final String MODEL_SHELLYPLUSCOLORBULB = "shellypluscolorbulb";
    public static final String MODEL_SHELLYPLUSDALIDIMMER = "shellyplusdalidimmer";
    public static final String MODEL_SHELLYPLUSDIMMER = "shellyplusdimmer";
    public static final String MODEL_SHELLYPLUSDUOBULB = "shellyplusduobulb";
    public static final String MODEL_SHELLYPLUSEM = "shellyplusem";
    public static final String MODEL_SHELLYPLUSFLOOD = "shellyplusflood";
    public static final String MODEL_SHELLYPLUSHT = "shellyplusht";
    public static final String MODEL_SHELLYPLUSI4 = "shellyplusi4";
    public static final String MODEL_SHELLYPLUSI4DC = "shellyplusi4dc";
    public static final String MODEL_SHELLYPLUSPLUG = "shellyplusplug";
    public static final String MODEL_SHELLYPLUSPLUGCPM = "shellyplusplugcpm";
    public static final String MODEL_SHELLYPLUSPLUGPM = "shellyplusplugpm";
    public static final String MODEL_SHELLYPLUSPLUGS = "shellyplusplugs";
    public static final String MODEL_SHELLYPLUSPLUGUS = "shellyplusplugus";
    public static final String MODEL_SHELLYPLUSPRESENCE = "shellypluspresence";
    public static final String MODEL_SHELLYPLUSRGBWPM = "shellyplusrgbwpm";
    public static final String MODEL_SHELLYPLUSSHUTTER = "shellyplusshutter";
    public static final String MODEL_SHELLYPLUSSMOKE = "shellyplussmoke";
    public static final String MODEL_SHELLYPLUSSTRIP = "shellyplusstrip";
    public static final String MODEL_SHELLYPLUSUNI = "shellyplusuni";
    public static final String MODEL_SHELLYPLUSWDUS = "shellypluswdus";
    public static final String MODEL_SHELLYPMMINI = "shellypmmini";
    public static final String MODEL_SHELLYPMMINIG3 = "shellypmminig3";
    public static final String MODEL_SHELLYPRESENCE = "shellypresence";
    public static final String MODEL_SHELLYPRESENCEG4 = "shellypresenceg4";
    public static final String MODEL_SHELLYPRO0110PM = "shellypro0110pm";
    public static final String MODEL_SHELLYPRO1 = "shellypro1";
    public static final String MODEL_SHELLYPRO1CB = "shellypro1cb";
    public static final String MODEL_SHELLYPRO1PM = "shellypro1pm";
    public static final String MODEL_SHELLYPRO2 = "shellypro2";
    public static final String MODEL_SHELLYPRO2CB = "shellypro2cb";
    public static final String MODEL_SHELLYPRO2PM_RELAY = "shellypro2pm-relay";
    public static final String MODEL_SHELLYPRO2PM_ROLLER = "shellypro2pm-roller";
    public static final String MODEL_SHELLYPRO3 = "shellypro3";
    public static final String MODEL_SHELLYPRO3CB = "shellypro3cb";
    public static final String MODEL_SHELLYPRO3EM = "shellypro3em";
    public static final String MODEL_SHELLYPRO3EM3CT63 = "shellypro3em3ct63";
    public static final String MODEL_SHELLYPRO3EM400 = "shellypro3em400";
    public static final String MODEL_SHELLYPRO3EM63 = "shellypro3em63";
    public static final String MODEL_SHELLYPRO4CB = "shellypro4cb";
    public static final String MODEL_SHELLYPRO4PM = "shellypro4pm";
    public static final String MODEL_SHELLYPROCB = "shellyprocb";
    public static final String MODEL_SHELLYPRODIMMER10V = "shellyprodimmer10v";
    public static final String MODEL_SHELLYPRODIMMER1PM = "shellyprodimmer1pm";
    public static final String MODEL_SHELLYPRODIMMER2PM = "shellyprodimmer2pm";
    public static final String MODEL_SHELLYPRODM1PM = "shellyprodm1pm";
    public static final String MODEL_SHELLYPRODM2PM = "shellyprodm2pm";
    public static final String MODEL_SHELLYPROEM50 = "shellyproem50";
    public static final String MODEL_SHELLYPRORGBWWPM = "shellyprorgbwwpm";
    public static final String MODEL_SHELLYPSTRIPG4 = "shellypstripg4";
    public static final String MODEL_SHELLYRGBW2_COLOR = "shellyrgbw2-color";
    public static final String MODEL_SHELLYRGBW2_WHITE = "shellyrgbw2-white";
    public static final String MODEL_SHELLYSENSE = "shellysense";
    public static final String MODEL_SHELLYSMOKE = "shellysmoke";
    public static final String MODEL_SHELLYTRV = "shellytrv";
    public static final String MODEL_SHELLYUNI = "shellyuni";
    public static final String MODEL_SHELLYVINTAGE = "shellyvintage";
    public static final String MODEL_SHELLYWALLDISPLAY = "shellywalldisplay";

    public static final String MSG_ACTION_APROAMING_CONFIRM = "action.aproaming-confirm";
    public static final String MSG_ACTION_APROAMING_DISABLE = "action.aproaming-disable";
    public static final String MSG_ACTION_APROAMING_ENABLE = "action.aproaming-enable";
    public static final String MSG_ACTION_APROAMING_FAILED = "action.aproaming-failed";
    public static final String MSG_ACTION_CHECKUPD_FAILED = "action.checkupd.failed";
    public static final String MSG_ACTION_DEBUGLOG_CONFIRM = "action.debuglog-confirm";
    public static final String MSG_ACTION_DEBUGLOG_DISABLE = "action.debuglog-disable";
    public static final String MSG_ACTION_DEBUGLOG_ENABLE = "action.debuglog-enable";
    public static final String MSG_ACTION_DEBUGLOG_FAILED = "action.debuglog-failed";
    public static final String MSG_ACTION_DEBUG_CONFIRM = "action.debug-confirm";
    public static final String MSG_ACTION_DEBUG_DISABLE = "action.debug-disable";
    public static final String MSG_ACTION_DEBUG_ENABLE = "action.debug-enable";
    public static final String MSG_ACTION_GETDEBUG_FAILED = "action.getdebug-failed";
    public static final String MSG_ACTION_PROTECT_APPLIED = "action.protect.applied";
    public static final String MSG_ACTION_PROTECT_APPLY_CONFIGURED = "action.protect.apply-configured";
    public static final String MSG_ACTION_PROTECT_ID_MISSING = "action.protect.id-missing";
    public static final String MSG_ACTION_PROTECT_STATE = "action.protect.state";
    public static final String MSG_ACTION_RESETSTA_CONFIRM = "action.resetsta-confirm";
    public static final String MSG_ACTION_RESETSTA_FAILED = "action.resetsta-failed";
    public static final String MSG_ACTION_RESETSTA_INFO = "action.resetsta-info";
    public static final String MSG_ACTION_RESET_CONFIRM = "action.reset.confirm";
    public static final String MSG_ACTION_RESET_WARNING = "action.reset.warning";
    public static final String MSG_ACTION_RESSTATS_CONFIRM = "action.resstats.confirm";
    public static final String MSG_ACTION_RESTART_CONFIRM = "action.restart.confirm";
    public static final String MSG_ACTION_RESTART_INFO = "action.restart.info";
    public static final String MSG_ACTION_SETBLUETOOTH_CONFIRM = "action.setbluetooth-confirm";
    public static final String MSG_ACTION_SETBLUETOOTH_DISABLE = "action.setbluetooth-disable";
    public static final String MSG_ACTION_SETBLUETOOTH_ENABLE = "action.setbluetooth-enable";
    public static final String MSG_ACTION_SETBLUETOOTH_FAILED = "action.setbluetooth-failed";
    public static final String MSG_ACTION_SETCLOUD_CONFIG = "action.setcloud.config";
    public static final String MSG_ACTION_SETETHERNET_CONFIRM = "action.setethernet-confirm";
    public static final String MSG_ACTION_SETETHERNET_DISABLE = "action.setethernet-disable";
    public static final String MSG_ACTION_SETETHERNET_ENABLE = "action.setethernet-enable";
    public static final String MSG_ACTION_SETETHERNET_FAILED = "action.setethernet-failed";
    public static final String MSG_ACTION_SETWIFIRANGEEXT_CONFIRM = "action.setwifirangeext-confirm";
    public static final String MSG_ACTION_SETWIFIRANGEEXT_DISABLE = "action.setwifirangeext-disable";
    public static final String MSG_ACTION_SETWIFIRANGEEXT_ENABLE = "action.setwifirangeext-enable";
    public static final String MSG_ACTION_SETWIFIRANGEEXT_FAILED = "action.setwifirangeext-failed";
    public static final String MSG_ACTION_SETWIFIREC_CONFIRM = "action.setwifirec-confirm";
    public static final String MSG_ACTION_SETWIFIREC_DISABLE = "action.setwifirec-disable";
    public static final String MSG_ACTION_SETWIFIREC_ENABLE = "action.setwifirec-enable";
    public static final String MSG_ACTION_SETWIFIREC_FAILED = "action.setwifirec-failed";
    public static final String MSG_COIOT_CURRENT_PEER = "coiot.current-peer";
    public static final String MSG_COIOT_MODE_MCAST = "coiot.mode-mcast";
    public static final String MSG_COIOT_MODE_NOT_SUPPORED = "coiot.mode-not-suppored";
    public static final String MSG_COIOT_MODE_PEER = "coiot.mode-peer";
    public static final String MSG_COIOT_MULTICAST_NOT_SUPPORTED = "coiot.multicast-not-supported";
    public static final String MSG_COIOT_NEW_PEER = "coiot.new-peer";
    public static final String MSG_CONFIG_STATUS_ERROR_MISSING_DEVICE_ADDRESS = "config-status.error.missing-device-address";
    public static final String MSG_CONFIG_STATUS_ERROR_NETWORK_CONFIG = "config-status.error.network-config";
    public static final String MSG_CONFIG_STATUS_ERROR_RESOLVE_FAILED = "config-status.error.resolve-failed";
    public static final String MSG_DIMMER_NOT_CALIBRATED = "dimmer.not-calibrated";
    public static final String MSG_FWUPDATE_CONFIRM = "fwupdate.confirm";
    public static final String MSG_FWUPDATE_FAILED = "fwupdate.failed";
    public static final String MSG_FWUPDATE_NOTFOUND = "fwupdate.notfound";
    public static final String MSG_MANAGER_ACTION_CHECKUPD_NEW = "manager.action.checkupd.new";
    public static final String MSG_OFFLINE_CONF_ERROR_ACCESS_DENIED = "offline.conf-error-access-denied";
    public static final String MSG_OFFLINE_CONF_ERROR_NO_CREDENTIALS = "offline.conf-error-no-credentials";
    public static final String MSG_OFFLINE_CONF_ERROR_WRONG_MODE = "offline.conf-error-wrong-mode";
    public static final String MSG_OFFLINE_DEVICE_UNSUPPORTED = "offline.device-unsupported";
    public static final String MSG_OFFLINE_STATUS_ERROR_BLU_NOT_CONNECTED = "offline.status-error-blu-not-connected";
    public static final String MSG_OFFLINE_STATUS_ERROR_BLU_SENSOR_UNAVAILABLE = "offline.status-error-blu-sensor-unavailable";
    public static final String MSG_OFFLINE_STATUS_ERROR_BLU_TIMEOUT = "offline.status-error-blu-timeout";
    public static final String MSG_OFFLINE_STATUS_ERROR_CONNECT = "offline.status-error-connect";
    public static final String MSG_OFFLINE_STATUS_ERROR_FWCOMPLETED = "offline.status-error-fwcompleted";
    public static final String MSG_OFFLINE_STATUS_ERROR_FWUPGRADE = "offline.status-error-fwupgrade";
    public static final String MSG_OFFLINE_STATUS_ERROR_UNEXPECTED_API_RESULT = "offline.status-error-unexpected-api-result";
    public static final String MSG_OFFLINE_STATUS_ERROR_RESTARTED = "offline.status-error-restarted";
    public static final String MSG_OFFLINE_STATUS_ERROR_UNEXPECTED_ERROR = "offline.status-error-unexpected-error";
    public static final String MSG_OFFLINE_STATUS_ERROR_WATCHDOG = "offline.status-error-watchdog";
    public static final String MSG_ROLLER_CALIBRATING = "roller.calibrating";
    public static final String MSG_STATUS_CONFIG_PENDING = "status.config_pending";
    public static final String MSG_THING_DISPOSED = "Thing disposed";
    public static final String MSG_THING_NOT_ACTIVE = "Thing not active";
    public static final String MSG_UNABLE_TO_CREATE_JSON_OBJECT = "Unable to create JSON object";
    public static final String MSG_UNABLE_TO_CREATE_OBJECT_OF_TYPE = "Unable to create object of type";
    public static final String MSG_UPDATE_FOR_INVALID_ROLLER_INDEX = "Update for invalid roller index";
    public static final String MSG_UPDATE_INITIATED = "Update initiated";
    public static final String MSG_VERSIONSTRING_IS_NULL = "versionString is null";
    public static final String MSG_WEBSOCKET_CONNECTION_CLOSED_ABNORMALLY = "WebSocket connection closed abnormally";
    public static final String MSG_WEBSOCKET_ERROR = "WebSocket error";
    public static final String MSG_VERSIONCHECK_TOOOLD = "versioncheck.tooold";
    public static final String MSG_VERSIONCHECK_UPDATE = "versioncheck.update";

    public static final String NAME_SHELLYCOAPLISTENER = "ShellyCoapListener";
    public static final String NAME_SHELLYMANAGERTHREADPOOL = "ShellyManagerThreadpool";

    public static final String SENSOR_BATTERY = "Battery";
    public static final String SENSOR_BUTTON = "Button";
    public static final String SENSOR_COUNT = "Count";
    public static final String SENSOR_CURRENT = "Current";
    public static final String SENSOR_DIRECTION = "Direction";
    public static final String SENSOR_ENERGY = "Energy";
    public static final String SENSOR_GAS = "Gas";
    public static final String SENSOR_HUMIDITY = "Humidity";
    public static final String SENSOR_MOTION = "Motion";
    public static final String SENSOR_POWER = "Power";
    public static final String SENSOR_POWER_W = "Power_W";
    public static final String SENSOR_ROTATION = "Rotation";
    public static final String SENSOR_SPEED = "Speed";
    public static final String SENSOR_STATE = "State";
    public static final String SENSOR_TEMPERATURE = "Temperature";
    public static final String SENSOR_VOLTAGE = "Voltage";
    public static final String SENSOR_VOLUME = "Volume";

    public static final String URL_HTTP = "http";
    public static final String URL_HTTPS = "https";

    public static final String VALUE_CONNECTED = "connected";
    public static final String VALUE_DISABLED = "disabled";
    public static final String VALUE_ENABLED = "enabled";
    public static final String VALUE_FAILED = "failed";
    public static final String VALUE_NO = "no";
    public static final String VALUE_OK = "ok";
    public static final String VALUE_YES = "yes";

    public static final String VERSION_MASTER = "master";
}
