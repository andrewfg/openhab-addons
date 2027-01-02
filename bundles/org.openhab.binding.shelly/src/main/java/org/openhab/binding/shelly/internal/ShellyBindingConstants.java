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
    public static final ChannelTypeUID TYPE_UID_ADV_POWER = new ChannelTypeUID(BINDING_ID, "powerAdvanced");
    public static final ChannelTypeUID TYPE_UID_ADV_BRIGHT = new ChannelTypeUID(BINDING_ID, "brightnessAdvanced");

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

    public static final String CHANNEL_TYPE_COLOREFFECTBULB = "colorEffectBulb";
    public static final String CHANNEL_TYPE_INPUTSTATE = "inputState";
    public static final String CHANNEL_TYPE_METERRESETTOTALS = "meterResetTotals";
    public static final String CHANNEL_TYPE_SENSORCONTACT = "sensorContact";
    public static final String CHANNEL_TYPE_SYSTEM_ATMOSPHERIC_HUMIDITY = "system:atmospheric-humidity";
    public static final String CHANNEL_TYPE_SYSTEM_BATTERY_LEVEL = "system:battery-level";
    public static final String CHANNEL_TYPE_SYSTEM_BUTTON = "system:button";
    public static final String CHANNEL_TYPE_SYSTEM_COLOR_TEMPERATURE = "system:color-temperature";
    public static final String CHANNEL_TYPE_SYSTEM_COLOR_TEMPERATURE_ABS = "system:color-temperature-abs";
    public static final String CHANNEL_TYPE_SYSTEM_INDOOR_TEMPERATURE = "system:indoor-temperature";
    public static final String CHANNEL_TYPE_SYSTEM_LOW_BATTERY = "system:low-battery";
    public static final String CHANNEL_TYPE_SYSTEM_OUTDOOR_TEMPERATURE = "system:outdoor-temperature";
    public static final String CHANNEL_TYPE_TIMERAUTOOFF = "timerAutoOff";
    public static final String CHANNEL_TYPE_TIMERAUTOON = "timerAutoOn";
    public static final String CHANNEL_TYPE_WHITEBRIGHTNESS = "whiteBrightness";

    public static final String CHARSET_UTF_8 = "UTF-8";

    public static final String COIOT_EXTERNAL_TEMPERATURE = "external_temperature";
    public static final String COIOT_EXTERNAL_TEMPERATURE_C = "external temperature c";
    public static final String COIOT_MULTICAST = "Multicast";
    public static final String COIOT_OVERTEMP = "Overtemp";
    public static final String COIOT_RELAY0 = "relay0";
    public static final String COIOT_SENSORERROR = "sensorerror";
    public static final String COIOT_VSWITCH = "vswitch";

    public static final String DEVICE_TYPE_BLU = "BLU";

    public static final String ERR_API_CALL_NOT_IMPLEMENTED = "API call not implemented";
    public static final String ERR_REQUEST_NOT_SUPPORTED = "Request not supported";
    public static final String ERR_UNABLE_TO_CONVERT_API_RESULT_TO_OBJECT = "Unable to convert API result to object";
    public static final String ERR_UPDATE_FOR_INVALID_RELAY_INDEX = "Update for invalid relay index";

    public static final String HTTP_ACCEPT_RANGES = "accept-ranges";
    public static final String HTTP_CACHE_CONTROL = "Cache-Control";
    public static final String HTTP_ETAG = "ETag";
    public static final String HTTP_GET = "GET";
    public static final String HTTP_LAST_MODIFIED = "Last-Modified";
    public static final String HTTP_NO_CACHE = "no-cache";
    public static final String HTTP_ORIGIN = "Origin";
    public static final String HTTP_POST = "POST";
    public static final String HTTP_X_FRAME_OPTIONS = "X-Frame-Options";

    public static final String KEY_CODE = "code";
    public static final String KEY_IMGWIFI = "imgWiFi";

    public static final String LABEL_DEVICE_ALARM = "Device Alarm";
    public static final String LABEL_OK = "Ok";

    public static final String LANG_EN = "en";

    public static final String MODEL_SHELLY1 = "shelly1";
    public static final String MODEL_SHELLY1L = "shelly1l";
    public static final String MODEL_SHELLY1MINI = "shelly1mini";
    public static final String MODEL_SHELLY1PM = "shelly1pm";
    public static final String MODEL_SHELLY1PMMINI = "shelly1pmmini";
    public static final String MODEL_SHELLY4PRO = "shelly4pro";
    public static final String MODEL_SHELLYBLUBUTTON = "shellyblubutton";
    public static final String MODEL_SHELLYBLUDISTANCE = "shellybludistance";
    public static final String MODEL_SHELLYBLUDW = "shellybludw";
    public static final String MODEL_SHELLYBLUGW = "shellyblugw";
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
    public static final String MODEL_SHELLYCOLORBULB = "shellycolorbulb";
    public static final String MODEL_SHELLYDIMMER = "shellydimmer";
    public static final String MODEL_SHELLYDIMMER2 = "shellydimmer2";
    public static final String MODEL_SHELLYDW = "shellydw";
    public static final String MODEL_SHELLYDW2 = "shellydw2";
    public static final String MODEL_SHELLYEM = "shellyem";
    public static final String MODEL_SHELLYEM3 = "shellyem3";
    public static final String MODEL_SHELLYEMMINI = "shellyemmini";
    public static final String MODEL_SHELLYFLOOD = "shellyflood";
    public static final String MODEL_SHELLYGAS = "shellygas";
    public static final String MODEL_SHELLYHT = "shellyht";
    public static final String MODEL_SHELLYIX3 = "shellyix3";
    public static final String MODEL_SHELLYMOTION = "shellymotion";
    public static final String MODEL_SHELLYPLUGUSG4 = "shellyplugusg4";
    public static final String MODEL_SHELLYPLUS1 = "shellyplus1";
    public static final String MODEL_SHELLYPLUS10V = "shellyplus10v";
    public static final String MODEL_SHELLYPLUS1L = "shellyplus1l";
    public static final String MODEL_SHELLYPLUS1PM = "shellyplus1pm";
    public static final String MODEL_SHELLYPLUS2L = "shellyplus2l";
    public static final String MODEL_SHELLYPLUS2PM_RELAY = "shellyplus2pm-relay";
    public static final String MODEL_SHELLYPLUS2PM_ROLLER = "shellyplus2pm-roller";
    public static final String MODEL_SHELLYPLUS3EM63 = "shellyplus3em63";
    public static final String MODEL_SHELLYPLUSCOLORBULB = "shellypluscolorbulb";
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
    public static final String MODEL_SHELLYPLUSPLUGUS = "shellyplusplugus";
    public static final String MODEL_SHELLYPLUSPRESENCE = "shellypluspresence";
    public static final String MODEL_SHELLYPLUSRGBWPM = "shellyplusrgbwpm";
    public static final String MODEL_SHELLYPLUSSHUTTER = "shellyplusshutter";
    public static final String MODEL_SHELLYPLUSSMOKE = "shellyplussmoke";
    public static final String MODEL_SHELLYPLUSSTRIP = "shellyplusstrip";
    public static final String MODEL_SHELLYPLUSUNI = "shellyplusuni";
    public static final String MODEL_SHELLYPLUSWDUS = "shellypluswdus";
    public static final String MODEL_SHELLYPMMINI = "shellypmmini";
    public static final String MODEL_SHELLYPRO1 = "shellypro1";
    public static final String MODEL_SHELLYPRO1CB = "shellypro1cb";
    public static final String MODEL_SHELLYPRO1PM = "shellypro1pm";
    public static final String MODEL_SHELLYPRO2 = "shellypro2";
    public static final String MODEL_SHELLYPRO2PM_RELAY = "shellypro2pm-relay";
    public static final String MODEL_SHELLYPRO2PM_ROLLER = "shellypro2pm-roller";
    public static final String MODEL_SHELLYPRO3 = "shellypro3";
    public static final String MODEL_SHELLYPRO3EM = "shellypro3em";
    public static final String MODEL_SHELLYPRO3EM400 = "shellypro3em400";
    public static final String MODEL_SHELLYPRO3EM63 = "shellypro3em63";
    public static final String MODEL_SHELLYPRO4PM = "shellypro4pm";
    public static final String MODEL_SHELLYPROCB = "shellyprocb";
    public static final String MODEL_SHELLYPRODIMMER10V = "shellyprodimmer10v";
    public static final String MODEL_SHELLYPRODIMMER1PM = "shellyprodimmer1pm";
    public static final String MODEL_SHELLYPRODM2PM = "shellyprodm2pm";
    public static final String MODEL_SHELLYPROEM50 = "shellyproem50";
    public static final String MODEL_SHELLYPRORGBWWPM = "shellyprorgbwwpm";
    public static final String MODEL_SHELLYSENSE = "shellysense";
    public static final String MODEL_SHELLYSMOKE = "shellysmoke";
    public static final String MODEL_SHELLYTRV = "shellytrv";
    public static final String MODEL_SHELLYUNI = "shellyuni";
    public static final String MODEL_SHELLYVINTAGE = "shellyvintage";
    public static final String MODEL_SHELLYWALLDISPLAY = "shellywalldisplay";

    public static final String I18N_ACTION_RESTART_INFO = "action.restart.info";
    public static final String I18N_FWUPDATE_FAILED = "fwupdate.failed";
    public static final String I18N_OFFLINE_STATUS_ERROR_FWUPGRADE = "offline.status-error-fwupgrade";
    public static final String I18N_OFFLINE_STATUS_ERROR_RESTARTED = "offline.status-error-restarted";
    public static final String I18N_OFFLINE_STATUS_ERROR_UNEXPECTED_ERROR = "offline.status-error-unexpected-error";
    public static final String I18N_OFFLINE_STATUS_ERROR_WATCHDOG = "offline.status-error-watchdog";

    public static final String MSG_SOCKET_CLOSED = "Socket closed";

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

    public static final String VALUE_CONNECTED = "connected";
    public static final String VALUE_ENABLED = "enabled";
    public static final String VALUE_FAILED = "failed";
    public static final String VALUE_NO = "no";
    public static final String VALUE_OK = "ok";
    public static final String VALUE_YES = "yes";

    public static final String VERSION_MASTER = "master";
}
