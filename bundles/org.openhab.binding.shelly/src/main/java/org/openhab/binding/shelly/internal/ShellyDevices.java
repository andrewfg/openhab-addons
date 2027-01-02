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

import static org.openhab.binding.shelly.internal.ShellyBindingConstants.*;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.eclipse.jdt.annotation.NonNullByDefault;
import org.openhab.core.thing.ThingTypeUID;

/**
 * The {@link ShellyDevices} class defines common constants related to Shelly devices, which are
 * used across the whole binding.
 *
 * @author Markus Michels - Initial contribution
 */
@NonNullByDefault
public class ShellyDevices {

    // Device Types
    public static final String SHELLYDT_1 = "SHSW-1";
    public static final String SHELLYDT_1PM = "SHSW-PM";
    public static final String SHELLYDT_1L = "SHSW-L";
    public static final String SHELLYDT_PLUG = "SHPLG-1";
    public static final String SHELLYDT_PLUG2 = "SHPLG2-1"; // Gen1 Plug variant
    public static final String SHELLYDT_PLUGS = "SHPLG-S";
    public static final String SHELLYDT_PLUGU1 = "SHPLG-U1";
    public static final String SHELLYDT_PLUGU1_2 = "SHPLG-US";
    public static final String SHELLYDT_SHELLY2 = "SHSW-21";
    public static final String SHELLYDT_SHELLY25 = "SHSW-25";
    public static final String SHELLYDT_SHPRO = "SHSW-44";
    public static final String SHELLYDT_EM = "SHEM";
    public static final String SHELLYDT_3EM = "SHEM-3";
    public static final String SHELLYDT_HT = "SHHT-1";
    public static final String SHELLYDT_SMOKE = "SHSM-01";
    public static final String SHELLYDT_FLOOD = "SHWT-1";
    public static final String SHELLYDT_DOORWINDOW = "SHDW-1";
    public static final String SHELLYDT_DOORWINDOW2 = "SHDW-2";
    public static final String SHELLYDT_UNI = "SHUNI-1";
    public static final String SHELLYDT_MOTION = "SHMOS-01";
    public static final String SHELLYDT_MOTION2 = "SHMOS-02";
    public static final String SHELLYDT_SENSE = "SHSEN-1";
    public static final String SHELLYDT_GAS = "SHGS-1";
    public static final String SHELLYDT_DIMMER = "SHDM-1";
    public static final String SHELLYDT_DIMMER2 = "SHDM-2";
    public static final String SHELLYDT_IX3 = "SHIX3-1";
    public static final String SHELLYDT_BULB = "SHBLB-1";
    public static final String SHELLYDT_DUO = "SHBDUO-1";
    public static final String SHELLYDT_DUORGBW = "SHCB-1";
    public static final String SHELLYDT_VINTAGE = "SHVIN-1";
    public static final String SHELLYDT_RGBW2 = "SHRGBW2";
    public static final String SHELLYDT_BUTTON1 = "SHBTN-1";
    public static final String SHELLYDT_BUTTON2 = "SHBTN-2";
    public static final String SHELLYDT_TRV = "SHTRV-01";

    // Shelly Plus Series
    public static final String SHELLYDT_PLUS1 = "SNSW-001X16EU";
    public static final String SHELLYDT_PLUS1G3 = "S3SW-001X16EU";
    public static final String SHELLYDT_PLUS1G4 = "S4SW-001X16EU";
    public static final String SHELLYDT_PLUS1PM = "SNSW-001P16EU";
    public static final String SHELLYDT_PLUS1PMG3 = "S3SW-001P16EU";
    public static final String SHELLYDT_PLUS1PMG4 = "S4SW-001P16EU";
    public static final String SHELLYDT_PLUS1UL = "SNSW-001X15UL";
    public static final String SHELLYDT_PLUS1PMUL = "SNSW-001P15UL";
    public static final String SHELLYDT_PLUS1L = "S3SW-0A1X1EUL";
    public static final String SHELLYDT_PLUS1LG4 = "S4SW-0A1X1EUL";
    public static final String SHELLYDT_PLUS2L = "S3SW-0A2X4EUL";
    public static final String SHELLYDT_PLUS2LG4 = "S4SW-0A2X4EUL";
    public static final String SHELLYDT_PLUS2PM = "SNSW-002P16EU";
    public static final String SHELLYDT_PLUS2PM_2 = "SNSW-102P16EU";
    public static final String SHELLYDT_PLUS2PMG3 = "S3SW-002P16EU";
    public static final String SHELLYDT_PLUS2PMG4 = "S4SW-002P16EU";
    public static final String SHELLYDT_PLUS2PMUL = "SNSW-002P15UL";
    public static final String SHELLYDT_PLUSSHUTTER = "S3SH-0A2P4EU";
    public static final String SHELLYDT_PLUSPLUGS = "SNPL-00112EU";
    public static final String SHELLYDT_PLUSPLUGS_2 = "SNPL-10112EU";
    public static final String SHELLYDT_PLUSPLUGSG3 = "S3PL-00112EU"; // Shelly Plug-S G3
    public static final String SHELLYDT_PLUSPLUGSAZ = "S3PL-10112EU"; // Shelly AZ Plug
    public static final String SHELLYDT_PLUSPLUGOUTDOORSG3 = "S3PL-20112EU";
    public static final String SHELLYDT_PLUSPLUGMG3 = "S3PL-30110EU"; // Shelly Plug M Gen 3
    public static final String SHELLYDT_PLUSPLUGPMG3 = "S3PL-30116EU"; // Shelly Plug PM Gen 3 (no relay)
    public static final String SHELLYDT_PLUSPLUGIT = "SNPL-00110IT";
    public static final String SHELLYDT_PLUSPLUGUK = "SNPL-00112UK";
    public static final String SHELLYDT_PLUSPLUGUS = "SNPL-00116US";
    public static final String SHELLYDT_PLUSPLUGUSG4 = "S4PL-00116US"; // Shelly Plug US Gen4
    public static final String SHELLYDT_PLUSI4 = "SNSN-0024X";
    public static final String SHELLYDT_PLUSI4G3 = "S3SN-0024X";
    public static final String SHELLYDT_PLUSI4G4 = "S4SN-0A24X";
    public static final String SHELLYDT_PLUSI4DC = "SNSN-0D24X";
    public static final String SHELLYDT_PLUSHT = "SNSN-0013A";
    public static final String SHELLYDT_PLUSHTG3 = "S3SN-0U12A";
    public static final String SHELLYDT_PLUSAZHTG3 = "S3SN-1U12A"; // Shelly AZ H&T
    public static final String SHELLYDT_PLUSSMOKE = "SNSN-0031Z";
    public static final String SHELLYDT_PLUSFLOODG4 = "S4SN-0071A"; // Shelly Flood Gen4
    public static final String SHELLYDT_PLUSFLOODSG4 = "S4SN-0071Z"; // Shelly Flood S Gen4
    public static final String SHELLYDT_PLUSPRESENCE = "S4SN-0U61X"; // Shelly Presence Gen4
    public static final String SHELLYDT_PLUSUNI = "SNSN-0043X";
    public static final String SHELLYDT_PLUSDIMMEREU = "SNDM-0011EU";
    public static final String SHELLYDT_PLUSDIMMERUS = "SNDM-0013US";
    public static final String SHELLYDT_PLUSDIMMERG3 = "S3DM-0A101WWL";
    public static final String SHELLYDT_PLUSDIMMERG4US = "S4DM-0A102US";
    public static final String SHELLYDT_PLUSDIMMERG4 = "S4DM-0A101WWL";
    public static final String SHELLYDT_PLUSDIMMER10V = "SNDM-00100WW";
    public static final String SHELLYDT_PLUSDIMMER10V_2 = "SNGW-0A11WW010"; // Gen2: alt SKU
    public static final String SHELLYDT_PLUSDIMMER0110VG3 = "S3DM-0010WW";
    public static final String SHELLYDT_PLUSDIMMERDALIG3 = "S3DM-0A1WW";
    public static final String SHELLYDT_PLUSDIMMER0110VG4 = "S4DM-0010WW";
    public static final String SHELLYDT_PLUSDIMMERDALIG4 = "S4DM-0A1WW";
    public static final String SHELLYDT_PLUSWALLDISPLAY = "SAWD-0A1XX10EU1";
    public static final String SHELLYDT_PLUSWALLDISPLAYX1I = "SAWD-6A1XX10EU0";
    public static final String SHELLYDT_PLUSWALLDISPLAYX2 = "SAWD-2A1XX10EU1";
    public static final String SHELLYDT_PLUSWALLDISPLAYX2I = "SAWD-5A1XX10EU0";
    public static final String SHELLYDT_PLUSWALLDISPLAYXL = "SAWD-3A1XE10EU2";
    public static final String SHELLYDT_PLUSRGBWPM = "SNDC-0D4P10WW";
    public static final String SHELLYDT_PRORGBWWPM = "SPDC-0D5PE16EU";
    public static final String SHELLYDT_PLUSSTRIP = "S4PL-00416EU";
    public static final String SHELLYDT_PLUSSTRIP_2 = "S4PL-10416EU";
    public static final String SHELLYDT_PLUSPLUGCPM = "S4PL-00116EU"; // Shelly Plus Plug CPM (Gen4)
    public static final String SHELLYDT_PLUSEM = "S3EM-002CXCEU";
    public static final String SHELLYDT_PLUSEMG4 = "S4EM-002CXCEU";
    public static final String SHELLYDT_PLUS3EM63 = "S3EM-003CXCEU63";
    public static final String SHELLYDT_PLUSBLUGW = "SNGW-BT01";
    public static final String SHELLYDT_PLUSBLUGWG3 = "S3GW-1DBT001";

    // Shelly Pro Series
    public static final String SHELLYDT_PRO1 = "SPSW-001XE16EU";
    public static final String SHELLYDT_PRO1_2 = "SPSW-101XE16EU";
    public static final String SHELLYDT_PRO1_3 = "SPSW-201XE16EU";
    public static final String SHELLYDT_PRO1UL = "SPSW-201XE15UL";
    public static final String SHELLYDT_PRO1PM = "SPSW-001PE16EU";
    public static final String SHELLYDT_PRO1PM_2 = "SPSW-101PE16EU";
    public static final String SHELLYDT_PRO1PM_3 = "SPSW-201PE16EU";
    public static final String SHELLYDT_PRO1PMUL = "SPSW-201PE15UL";
    public static final String SHELLYDT_PRO1CB = "SPCB-01VENEU";
    public static final String SHELLYDT_PRO2CB = "SPCB-02VENEU";
    public static final String SHELLYDT_PRO3CB = "SPCB-03VENEU";
    public static final String SHELLYDT_PRO4CB = "SPCB-04VENEU";
    public static final String SHELLYDT_PRO2 = "SPSW-002XE16EU";
    public static final String SHELLYDT_PRO2_2 = "SPSW-102XE16EU";
    public static final String SHELLYDT_PRO2_3 = "SPSW-202XE16EU";
    public static final String SHELLYDT_PRO2PM = "SPSW-002PE16EU";
    public static final String SHELLYDT_PRO2PM_2 = "SPSW-102PE16EU";
    public static final String SHELLYDT_PRO2PM_3 = "SPSW-202PE16EU";
    public static final String SHELLYDT_PRO3 = "SPSW-003XE16EU";
    public static final String SHELLYDT_PRO4PM = "SPSW-004PE16EU";
    public static final String SHELLYDT_PRO4PM_2 = "SPSW-104PE16EU";
    public static final String SHELLYDT_PRO4PM_3 = "SPSW-204PE16EU";
    public static final String SHELLYDT_4PRO = "SHPSW04P";
    public static final String SHELLYDT_PROEM50 = "SPEM-002CEBEU50";
    public static final String SHELLYDT_PRO3EM = "SPEM-003CEBEU";
    public static final String SHELLYDT_PRO3EM_2 = "SPEM-003CEBEU120";
    public static final String SHELLYDT_PRO3EM3CT63 = "SPEM-003CEBEU63";
    public static final String SHELLYDT_PRO3EM400 = "SPEM-003CEBEU400";
    public static final String SHELLYDT_PRODIMMER1PM = "SPDM-001PE01EU";
    public static final String SHELLYDT_PRODIMMER2PM = "SPDM-002PE01EU";
    public static final String SHELLYDT_PRODIMMER10V = "SPCC-001PE10EU";

    // Shelly Plus Mini Series
    public static final String SHELLYDT_MINI_1 = "SNSW-001X8EU";
    public static final String SHELLYDT_MINI_1G3 = "S3SW-001X8EU";
    public static final String SHELLYDT_MINI_1G4 = "S4SW-001X8EU";
    public static final String SHELLYDT_MINI_1PM = "SNSW-001P8EU";
    public static final String SHELLYDT_MINI_1PMG3 = "S3SW-001P8EU";
    public static final String SHELLYDT_MINI_1PMG4 = "S4SW-001P8EU";
    public static final String SHELLYDT_MINI_PM = "SNPM-001PCEU16";
    public static final String SHELLYDT_MINI_PMG3 = "S3PM-001PCEU16";
    public static final String SHELLYDT_MINI_EM = "S4EM-001PXCEU16"; // PM was renamed to EM in Gen4
    public static final String SHELLYDT_EM63G4 = "S4EM-001CXCEU63";

    // Shelly Gen3 Bulb Series
    public static final String SHELLYDT_DUOBULBG3 = "S3BL-D010009AEU"; // Shelly Duo Bulb E27 Gen3
    public static final String SHELLYDT_COLORBULBG3 = "S3BL-C010007AEU"; // Shelly Multicolor Bulb E27 Gen3

    // Shelly BLU Series
    public static final String SHELLYDT_BLUCLASS_BUTTON = "SBBT";
    public static final String SHELLYDT_BLUCLASS_HT = "SBHT";
    public static final String SHELLYDT_BLUCLASS_DW = "SBDW";
    public static final String SHELLYDT_BLUCLASS_MOTION = "SBMO";
    public static final String SHELLYDT_BLUCLASS_DISTANCE = "SBDI";
    public static final String SHELLYDT_BLUCLASS_REMOTE = "SBRC";
    public static final String SHELLYDT_BLUCLASS_WS = "SBWS";

    public static final String SHELLYDT_BLUBUTTON1 = "SBBT-002C";
    public static final String SHELLYDT_BLUTOUGHZB = "SBBT-102C";
    public static final String SHELLYDT_BLUWALLSWITCH4 = "SBBT-004CEU";
    public static final String SHELLYDT_BLURCBUTTON4 = "SBBT-004CUS";
    public static final String SHELLYDT_BLURCBUTTON4ZB = "SBBT-104CUS";
    public static final String SHELLYDT_BLUHT = "SBHT-003C";
    public static final String SHELLYDT_BLUHTZB = "SBHT-203C";
    public static final String SHELLYDT_BLUHTDISPLAYZB = "SBHT-103C";
    public static final String SHELLYDT_BLUDW = "SBDW-002C";
    public static final String SHELLYDT_BLUDWZB = "SBDW-103C";
    public static final String SHELLYDT_BLUMOTION = "SBMO-003Z";
    public static final String SHELLYDT_BLUMOTIONZB = "SBMO-103Z";
    public static final String SHELLYDT_BLUDISTANCE = "SBDI-003E";
    public static final String SHELLYDT_BLUREMOTE = "SBRC-005B";
    public static final String SHELLYDT_BLUWS90 = "SBWS-90CM";

    // Thing Type ID prefixes
    public static final String THING_TYPE_SHELLYPLUS_PREFIX = "shellyplus";
    public static final String THING_TYPE_SHELLYPRO_PREFIX = "shellypro";

    // Service name prefixes
    public static final String SERVICE_NAME_SHELLYPLUSRANGE_PREFIX = "shellyplusrange";
    public static final String SERVICE_NAME_SHELLYPLUG_PREFIX = "shellyplug";
    public static final String SERVICE_NAME_SHELLYPLUGS_PREFIX = "shellyplugs";
    public static final String SERVICE_NAME_SHELLYPLUGU1_PREFIX = "shellyplugu1"; // Shelly Plug US
    public static final String SERVICE_NAME_SHELLYRGBW2_PREFIX = "shellyrgbw2";

    // Password protected or unknown device
    public static final String THING_TYPE_SHELLYPROTECTED_STR = "shellydevice";
    public static final String THING_TYPE_SHELLYUNKNOWN_STR = "shellyunknown";

    // model identifiers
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

    // List of all Thing Type UIDs
    public static final ThingTypeUID THING_TYPE_SHELLY1 = new ThingTypeUID(BINDING_ID, MODEL_SHELLY1);
    public static final ThingTypeUID THING_TYPE_SHELLY1L = new ThingTypeUID(BINDING_ID, MODEL_SHELLY1L);
    public static final ThingTypeUID THING_TYPE_SHELLY1PM = new ThingTypeUID(BINDING_ID, MODEL_SHELLY1PM);
    public static final ThingTypeUID THING_TYPE_SHELLYEM = new ThingTypeUID(BINDING_ID, MODEL_SHELLYEM);
    public static final ThingTypeUID THING_TYPE_SHELLY3EM = new ThingTypeUID(BINDING_ID, MODEL_SHELLYEM3);
    public static final ThingTypeUID THING_TYPE_SHELLY2_RELAY = new ThingTypeUID(BINDING_ID, MODEL_SHELLY2_RELAY);
    public static final ThingTypeUID THING_TYPE_SHELLY2_ROLLER = new ThingTypeUID(BINDING_ID, MODEL_SHELLY2_ROLLER);
    public static final ThingTypeUID THING_TYPE_SHELLY25_RELAY = new ThingTypeUID(BINDING_ID, MODEL_SHELLY25_RELAY);
    public static final ThingTypeUID THING_TYPE_SHELLY25_ROLLER = new ThingTypeUID(BINDING_ID, MODEL_SHELLY25_ROLLER);
    public static final ThingTypeUID THING_TYPE_SHELLY4PRO = new ThingTypeUID(BINDING_ID, MODEL_SHELLY4PRO);
    public static final ThingTypeUID THING_TYPE_SHELLYPLUG = new ThingTypeUID(BINDING_ID, "shellyplug");
    public static final ThingTypeUID THING_TYPE_SHELLYPLUGS = new ThingTypeUID(BINDING_ID, "shellyplugs");
    public static final ThingTypeUID THING_TYPE_SHELLYPLUGU1 = new ThingTypeUID(BINDING_ID, "shellyplugu1");
    public static final ThingTypeUID THING_TYPE_SHELLYUNI = new ThingTypeUID(BINDING_ID, MODEL_SHELLYUNI);
    public static final ThingTypeUID THING_TYPE_SHELLYDIMMER = new ThingTypeUID(BINDING_ID, MODEL_SHELLYDIMMER);
    public static final ThingTypeUID THING_TYPE_SHELLYDIMMER2 = new ThingTypeUID(BINDING_ID, MODEL_SHELLYDIMMER2);
    public static final ThingTypeUID THING_TYPE_SHELLYIX3 = new ThingTypeUID(BINDING_ID, MODEL_SHELLYIX3);
    public static final ThingTypeUID THING_TYPE_SHELLYBULB = new ThingTypeUID(BINDING_ID, MODEL_SHELLYBULB);
    public static final ThingTypeUID THING_TYPE_SHELLYDUO = new ThingTypeUID(BINDING_ID, MODEL_SHELLYBULBDUO);
    public static final ThingTypeUID THING_TYPE_SHELLYVINTAGE = new ThingTypeUID(BINDING_ID, MODEL_SHELLYVINTAGE);
    public static final ThingTypeUID THING_TYPE_SHELLYDUORGBW = new ThingTypeUID(BINDING_ID, MODEL_SHELLYCOLORBULB);
    public static final ThingTypeUID THING_TYPE_SHELLYHT = new ThingTypeUID(BINDING_ID, MODEL_SHELLYHT);
    public static final ThingTypeUID THING_TYPE_SHELLYSENSE = new ThingTypeUID(BINDING_ID, MODEL_SHELLYSENSE);
    public static final ThingTypeUID THING_TYPE_SHELLYSMOKE = new ThingTypeUID(BINDING_ID, MODEL_SHELLYSMOKE);
    public static final ThingTypeUID THING_TYPE_SHELLYGAS = new ThingTypeUID(BINDING_ID, MODEL_SHELLYGAS);
    public static final ThingTypeUID THING_TYPE_SHELLYFLOOD = new ThingTypeUID(BINDING_ID, MODEL_SHELLYFLOOD);
    public static final ThingTypeUID THING_TYPE_SHELLYDOORWIN = new ThingTypeUID(BINDING_ID, MODEL_SHELLYDW);
    public static final ThingTypeUID THING_TYPE_SHELLYDOORWIN2 = new ThingTypeUID(BINDING_ID, MODEL_SHELLYDW2);
    public static final ThingTypeUID THING_TYPE_SHELLYTRV = new ThingTypeUID(BINDING_ID, MODEL_SHELLYTRV);
    public static final ThingTypeUID THING_TYPE_SHELLYBUTTON1 = new ThingTypeUID(BINDING_ID, MODEL_SHELLYBUTTON1);
    public static final ThingTypeUID THING_TYPE_SHELLYBUTTON2 = new ThingTypeUID(BINDING_ID, MODEL_SHELLYBUTTON2);
    public static final ThingTypeUID THING_TYPE_SHELLYMOTION = new ThingTypeUID(BINDING_ID, MODEL_SHELLYMOTION);
    public static final ThingTypeUID THING_TYPE_SHELLYRGBW2_COLOR = new ThingTypeUID(BINDING_ID,
            MODEL_SHELLYRGBW2_COLOR);
    public static final ThingTypeUID THING_TYPE_SHELLYRGBW2_WHITE = new ThingTypeUID(BINDING_ID,
            MODEL_SHELLYRGBW2_WHITE);
    public static final ThingTypeUID THING_TYPE_SHELLYPROTECTED = new ThingTypeUID(BINDING_ID,
            THING_TYPE_SHELLYPROTECTED_STR);
    public static final ThingTypeUID THING_TYPE_SHELLYUNKNOWN = new ThingTypeUID(BINDING_ID,
            THING_TYPE_SHELLYUNKNOWN_STR);

    // Shelly Plus
    public static final ThingTypeUID THING_TYPE_SHELLYPLUS1 = new ThingTypeUID(BINDING_ID, MODEL_SHELLYPLUS1);
    public static final ThingTypeUID THING_TYPE_SHELLYPLUS1PM = new ThingTypeUID(BINDING_ID, MODEL_SHELLYPLUS1PM);
    public static final ThingTypeUID THING_TYPE_SHELLYPLUS1L = new ThingTypeUID(BINDING_ID, MODEL_SHELLYPLUS1L);
    public static final ThingTypeUID THING_TYPE_SHELLYPLUS2PM_RELAY = new ThingTypeUID(BINDING_ID,
            MODEL_SHELLYPLUS2PM_RELAY);
    public static final ThingTypeUID THING_TYPE_SHELLYPLUS2PM_ROLLER = new ThingTypeUID(BINDING_ID,
            MODEL_SHELLYPLUS2PM_ROLLER);
    public static final ThingTypeUID THING_TYPE_SHELLYPLUS2L = new ThingTypeUID(BINDING_ID, MODEL_SHELLYPLUS2L);
    public static final ThingTypeUID THING_TYPE_SHELLYPLUSSHUTTER = new ThingTypeUID(BINDING_ID,
            MODEL_SHELLYPLUSSHUTTER);
    public static final ThingTypeUID THING_TYPE_SHELLYPLUSI4 = new ThingTypeUID(BINDING_ID, MODEL_SHELLYPLUSI4);
    public static final ThingTypeUID THING_TYPE_SHELLYPLUSI4DC = new ThingTypeUID(BINDING_ID, MODEL_SHELLYPLUSI4DC);
    public static final ThingTypeUID THING_TYPE_SHELLYPLUSHT = new ThingTypeUID(BINDING_ID, MODEL_SHELLYPLUSHT);
    public static final ThingTypeUID THING_TYPE_SHELLYPLUSUNI = new ThingTypeUID(BINDING_ID, MODEL_SHELLYPLUSUNI);
    public static final ThingTypeUID THING_TYPE_SHELLYPLUSSMOKE = new ThingTypeUID(BINDING_ID, MODEL_SHELLYPLUSSMOKE);
    public static final ThingTypeUID THING_TYPE_SHELLYPLUSFLOOD = new ThingTypeUID(BINDING_ID, MODEL_SHELLYPLUSFLOOD);
    public static final ThingTypeUID THING_TYPE_SHELLYPLUSPRESENCE = new ThingTypeUID(BINDING_ID,
            MODEL_SHELLYPLUSPRESENCE);
    public static final ThingTypeUID THING_TYPE_SHELLYPLUSPLUGS = new ThingTypeUID(BINDING_ID, MODEL_SHELLYPLUSPLUG);
    public static final ThingTypeUID THING_TYPE_SHELLYPLUSPLUGUS = new ThingTypeUID(BINDING_ID, MODEL_SHELLYPLUSPLUGUS);
    public static final ThingTypeUID THING_TYPE_SHELLYPLUSPLUGCPM = new ThingTypeUID(BINDING_ID,
            MODEL_SHELLYPLUSPLUGCPM);
    public static final ThingTypeUID THING_TYPE_SHELLYPLUSPLUGPM = new ThingTypeUID(BINDING_ID, MODEL_SHELLYPLUSPLUGPM);
    public static final ThingTypeUID THING_TYPE_SHELLYPLUGUSG4 = new ThingTypeUID(BINDING_ID, MODEL_SHELLYPLUGUSG4);
    public static final ThingTypeUID THING_TYPE_SHELLYPLUSDIMMERUS = new ThingTypeUID(BINDING_ID, MODEL_SHELLYPLUSWDUS);
    public static final ThingTypeUID THING_TYPE_SHELLYPLUSDIMMER10V = new ThingTypeUID(BINDING_ID, MODEL_SHELLYPLUS10V);
    public static final ThingTypeUID THING_TYPE_SHELLYPLUSDIMMER = new ThingTypeUID(BINDING_ID, MODEL_SHELLYPLUSDIMMER);
    public static final ThingTypeUID THING_TYPE_SHELLYPLUSDALIDIMMER = new ThingTypeUID(BINDING_ID,
            MODEL_SHELLYPLUSDALIDIMMER);
    public static final ThingTypeUID THING_TYPE_SHELLYPLUSRGBWPM = new ThingTypeUID(BINDING_ID, MODEL_SHELLYPLUSRGBWPM);
    public static final ThingTypeUID THING_TYPE_SHELLYPRORGBWWPM = new ThingTypeUID(BINDING_ID, MODEL_SHELLYPRORGBWWPM);
    public static final ThingTypeUID THING_TYPE_SHELLYPLUSSTRIP = new ThingTypeUID(BINDING_ID, MODEL_SHELLYPLUSSTRIP);
    public static final ThingTypeUID THING_TYPE_SHELLYPLUSEM = new ThingTypeUID(BINDING_ID, MODEL_SHELLYPLUSEM);
    public static final ThingTypeUID THING_TYPE_SHELLYPLUS3EM63 = new ThingTypeUID(BINDING_ID, MODEL_SHELLYPLUS3EM63);
    public static final ThingTypeUID THING_TYPE_SHELLYPLUSBLUGW = new ThingTypeUID(BINDING_ID, MODEL_SHELLYBLUGW);

    // Shelly Wall Display
    public static final ThingTypeUID THING_TYPE_SHELLYPLUSWALLDISPLAY = new ThingTypeUID(BINDING_ID,
            MODEL_SHELLYWALLDISPLAY);

    // Shelly Plus Mini Series
    public static final ThingTypeUID THING_TYPE_SHELLYMINI_1 = new ThingTypeUID(BINDING_ID, MODEL_SHELLY1MINI);
    public static final ThingTypeUID THING_TYPE_SHELLYMINI_PM = new ThingTypeUID(BINDING_ID, MODEL_SHELLYPMMINI);
    public static final ThingTypeUID THING_TYPE_SHELLYMINI_1PM = new ThingTypeUID(BINDING_ID, MODEL_SHELLY1PMMINI);
    public static final ThingTypeUID THING_TYPE_SHELLYMINI_EM = new ThingTypeUID(BINDING_ID, MODEL_SHELLYEMMINI);

    // Shelly Pro
    public static final ThingTypeUID THING_TYPE_SHELLYPRO1 = new ThingTypeUID(BINDING_ID, MODEL_SHELLYPRO1);
    public static final ThingTypeUID THING_TYPE_SHELLYPRO1PM = new ThingTypeUID(BINDING_ID, MODEL_SHELLYPRO1PM);
    public static final ThingTypeUID THING_TYPE_SHELLYPRO1CB = new ThingTypeUID(BINDING_ID, MODEL_SHELLYPRO1CB);
    public static final ThingTypeUID THING_TYPE_SHELLYPROCB = new ThingTypeUID(BINDING_ID, MODEL_SHELLYPROCB);
    public static final ThingTypeUID THING_TYPE_SHELLYPRO2 = new ThingTypeUID(BINDING_ID, MODEL_SHELLYPRO2);
    public static final ThingTypeUID THING_TYPE_SHELLYPRO2PM_RELAY = new ThingTypeUID(BINDING_ID,
            MODEL_SHELLYPRO2PM_RELAY);
    public static final ThingTypeUID THING_TYPE_SHELLYPRO2PM_ROLLER = new ThingTypeUID(BINDING_ID,
            MODEL_SHELLYPRO2PM_ROLLER);
    public static final ThingTypeUID THING_TYPE_SHELLYPRO3 = new ThingTypeUID(BINDING_ID, MODEL_SHELLYPRO3);
    public static final ThingTypeUID THING_TYPE_SHELLYPRO4PM = new ThingTypeUID(BINDING_ID, MODEL_SHELLYPRO4PM);
    public static final ThingTypeUID THING_TYPE_SHELLYPROEM50 = new ThingTypeUID(BINDING_ID, MODEL_SHELLYPROEM50);
    public static final ThingTypeUID THING_TYPE_SHELLYPRO3EM = new ThingTypeUID(BINDING_ID, MODEL_SHELLYPRO3EM);
    public static final ThingTypeUID THING_TYPE_SHELLYPRO3EM63 = new ThingTypeUID(BINDING_ID, MODEL_SHELLYPRO3EM63);
    public static final ThingTypeUID THING_TYPE_SHELLYPRO3EM400 = new ThingTypeUID(BINDING_ID, MODEL_SHELLYPRO3EM400);
    public static final ThingTypeUID THING_TYPE_SHELLYPRODIMMER1PM = new ThingTypeUID(BINDING_ID,
            MODEL_SHELLYPRODIMMER1PM);
    public static final ThingTypeUID THING_TYPE_SHELLYPRODIMMER2PM = new ThingTypeUID(BINDING_ID, MODEL_SHELLYPRODM2PM);
    public static final ThingTypeUID THING_TYPE_SHELLYPRODIMMER10V = new ThingTypeUID(BINDING_ID,
            MODEL_SHELLYPRODIMMER10V);

    // Shelly Gen3 Bulb Series
    public static final ThingTypeUID THING_TYPE_SHELLYPLUSDUOBULB = new ThingTypeUID(BINDING_ID,
            MODEL_SHELLYPLUSDUOBULB);
    public static final ThingTypeUID THING_TYPE_SHELLYPLUSCOLORBULB = new ThingTypeUID(BINDING_ID,
            MODEL_SHELLYPLUSCOLORBULB);

    // Shelly Blu series
    public static final ThingTypeUID THING_TYPE_SHELLYBLUBUTTON1 = new ThingTypeUID(BINDING_ID, MODEL_SHELLYBLUBUTTON);
    public static final ThingTypeUID THING_TYPE_SHELLYBLUWALLSWITCH4 = new ThingTypeUID(BINDING_ID,
            MODEL_SHELLYBLUWALLSWITCH4);
    public static final ThingTypeUID THING_TYPE_SHELLYBLURCBUTTON4 = new ThingTypeUID(BINDING_ID,
            MODEL_SHELLYBLURCBUTTON4);
    public static final ThingTypeUID THING_TYPE_SHELLYBLUHT = new ThingTypeUID(BINDING_ID, MODEL_SHELLYBLUHT);
    public static final ThingTypeUID THING_TYPE_SHELLYBLUDW = new ThingTypeUID(BINDING_ID, MODEL_SHELLYBLUDW);
    public static final ThingTypeUID THING_TYPE_SHELLYBLUMOTION = new ThingTypeUID(BINDING_ID, MODEL_SHELLYBLUMOTION);
    public static final ThingTypeUID THING_TYPE_SHELLYBLUDISTANCE = new ThingTypeUID(BINDING_ID,
            MODEL_SHELLYBLUDISTANCE);
    public static final ThingTypeUID THING_TYPE_SHELLYBLUREMOTE = new ThingTypeUID(BINDING_ID, MODEL_SHELLYBLUREMOTE);
    public static final ThingTypeUID THING_TYPE_SHELLYBLUWS90 = new ThingTypeUID(BINDING_ID, MODEL_SHELLYBLUWS90);

    /*
     * Thing type classes: Various logic is depending on device types/classes
     * Make sure to add a new device/thing type to those groups if it requires special handling
     */

    // Dimmer devices
    public static final Set<ThingTypeUID> GROUP_DIMMER_THING_TYPES = Set.of( //
            THING_TYPE_SHELLYDIMMER, THING_TYPE_SHELLYDIMMER2, // Gen 1
            THING_TYPE_SHELLYPLUSDIMMER, THING_TYPE_SHELLYPLUSDIMMERUS, THING_TYPE_SHELLYPLUSDIMMER10V, // Plus
            THING_TYPE_SHELLYPLUSDALIDIMMER, // Plus DALI
            THING_TYPE_SHELLYPRODIMMER1PM, THING_TYPE_SHELLYPRODIMMER2PM, THING_TYPE_SHELLYPRODIMMER10V); // Pro

    // Duo devices (tunable white / RGBCCT bulbs: Gen1 Duo, Gen1 Color Bulb, Gen1 Vintage, Gen3 Duo Bulb, Gen3
    // Multicolor Bulb)
    public static final Set<ThingTypeUID> GROUP_DUO_THING_TYPES = Set.of( //
            THING_TYPE_SHELLYDUO, THING_TYPE_SHELLYDUORGBW, THING_TYPE_SHELLYVINTAGE, THING_TYPE_SHELLYPLUSDUOBULB,
            THING_TYPE_SHELLYPLUSCOLORBULB);

    // RGBW2 devices (LED strip controllers with separate R/G/B/W channels)
    public static final Set<ThingTypeUID> GROUP_RGBW2_THING_TYPES = Set.of( //
            THING_TYPE_SHELLYRGBW2_COLOR, THING_TYPE_SHELLYRGBW2_WHITE, THING_TYPE_SHELLYPLUSRGBWPM,
            THING_TYPE_SHELLYPRORGBWWPM);

    // All Light Bulbs / RGBW devices
    public static final Set<ThingTypeUID> GROUP_LIGHT_THING_TYPES = Stream
            .of(GROUP_DUO_THING_TYPES, GROUP_RGBW2_THING_TYPES, Set.of(THING_TYPE_SHELLYBULB)).flatMap(Set::stream)
            .collect(Collectors.toUnmodifiableSet());

    // iX Decvices
    public static final Set<ThingTypeUID> GROUP_IX_THING_TYPES = Set.of( //
            THING_TYPE_SHELLYIX3, THING_TYPE_SHELLYPLUSI4, THING_TYPE_SHELLYPLUSI4DC);

    // Single Button devices
    public static final Set<ThingTypeUID> GROUP_BUTTON_THING_TYPES = Set.of( //
            THING_TYPE_SHELLYBUTTON1, THING_TYPE_SHELLYBUTTON2, THING_TYPE_SHELLYBLUBUTTON1);

    // Multi Button Devices
    public static final Set<ThingTypeUID> GROUP_MULTIBUTTON_THING_TYPES = Set.of( //
            THING_TYPE_SHELLYBLUWALLSWITCH4, THING_TYPE_SHELLYBLURCBUTTON4, THING_TYPE_SHELLYBLUDISTANCE,
            THING_TYPE_SHELLYBLUREMOTE);

    // HT Sensors
    public static final Set<ThingTypeUID> GROUP_HT_THING_TYPES = Set.of( //
            THING_TYPE_SHELLYHT, THING_TYPE_SHELLYPLUSHT, THING_TYPE_SHELLYBLUHT);

    // DW Sensors
    public static final Set<ThingTypeUID> GROUP_DOORWINDOW_THING_TYPES = Set.of(THING_TYPE_SHELLYDOORWIN,
            THING_TYPE_SHELLYDOORWIN2, THING_TYPE_SHELLYBLUDW);

    // Motion Sensors
    public static final Set<ThingTypeUID> GROUP_MOTION_THING_TYPES = Set.of(THING_TYPE_SHELLYMOTION,
            THING_TYPE_SHELLYBLUMOTION);

    // Smoke Sensors
    public static final Set<ThingTypeUID> GROUP_SMOKE_THING_TYPES = Set.of(THING_TYPE_SHELLYSMOKE,
            THING_TYPE_SHELLYPLUSSMOKE);

    // Presence Sensors (mmWave radar)
    public static final Set<ThingTypeUID> GROUP_PRESENCE_THING_TYPES = Set.of(THING_TYPE_SHELLYPLUSPRESENCE);

    // Flood Sensors
    public static final Set<ThingTypeUID> GROUP_FLOOD_THING_TYPES = Set.of(THING_TYPE_SHELLYFLOOD,
            THING_TYPE_SHELLYPLUSFLOOD);

    // Gas Sensors
    public static final Set<ThingTypeUID> GROUP_GAS_THING_TYPES = Set.of(THING_TYPE_SHELLYGAS);

    // UNI Sensors
    public static final Set<ThingTypeUID> GROUP_UNI_THING_TYPES = Set.of( //
            THING_TYPE_SHELLYUNI, THING_TYPE_SHELLYPLUSUNI);

    // 3EM devices (not the regular EM)
    public static final Set<ThingTypeUID> GROUP_3EM_THING_TYPES = Set.of( //
            THING_TYPE_SHELLY3EM, THING_TYPE_SHELLYPLUS3EM63, //
            THING_TYPE_SHELLYPRO3EM, THING_TYPE_SHELLYPRO3EM63, THING_TYPE_SHELLYPRO3EM400);

    // em1-clamp meter devices, single or dual clamp; Pro EM-50 additionally exposes a dry-contact relay
    public static final Set<ThingTypeUID> GROUP_EM1_THING_TYPES = Set.of( //
            THING_TYPE_SHELLYPLUSEM, THING_TYPE_SHELLYMINI_EM, THING_TYPE_SHELLYPROEM50);

    // Mini Devices
    public static final Set<ThingTypeUID> GROUP_MINI_THING_TYPES = Set.of(THING_TYPE_SHELLYMINI_1,
            THING_TYPE_SHELLYMINI_PM, THING_TYPE_SHELLYMINI_1PM, THING_TYPE_SHELLYMINI_EM);

    // BLU Devices
    public static final Set<ThingTypeUID> GROUP_BLU_THING_TYPES = Set.of( //
            THING_TYPE_SHELLYBLUBUTTON1, THING_TYPE_SHELLYBLUWALLSWITCH4, THING_TYPE_SHELLYBLURCBUTTON4,
            THING_TYPE_SHELLYBLUHT, THING_TYPE_SHELLYBLUDW, THING_TYPE_SHELLYBLUMOTION, THING_TYPE_SHELLYBLUDISTANCE,
            THING_TYPE_SHELLYBLUREMOTE, THING_TYPE_SHELLYBLUWS90);

    // Wall Displays
    public static final Set<ThingTypeUID> GROUP_WALLDISPLAY_THING_TYPES = Set.of(THING_TYPE_SHELLYPLUSWALLDISPLAY);

    /*
     * Mapping of device type (model id from device profile) to thing type
     */

    public static final Map<String, ThingTypeUID> THING_TYPE_BY_DEVICE_TYPE = Map.ofEntries(
            // Gen 1
            Map.entry(SHELLYDT_1PM, THING_TYPE_SHELLY1PM), //
            Map.entry(SHELLYDT_1L, THING_TYPE_SHELLY1L), //
            Map.entry(SHELLYDT_1, THING_TYPE_SHELLY1), //
            Map.entry(SHELLYDT_PLUG, THING_TYPE_SHELLYPLUG), //
            Map.entry(SHELLYDT_PLUG2, THING_TYPE_SHELLYPLUG), //
            Map.entry(SHELLYDT_PLUGS, THING_TYPE_SHELLYPLUGS), //
            Map.entry(SHELLYDT_PLUGU1, THING_TYPE_SHELLYPLUGU1), //
            Map.entry(SHELLYDT_PLUGU1_2, THING_TYPE_SHELLYPLUGU1), //
            Map.entry(SHELLYDT_SHPRO, THING_TYPE_SHELLY4PRO), //
            Map.entry(SHELLYDT_IX3, THING_TYPE_SHELLYIX3), //
            Map.entry(SHELLYDT_DIMMER, THING_TYPE_SHELLYDIMMER), //
            Map.entry(SHELLYDT_DIMMER2, THING_TYPE_SHELLYDIMMER2), //
            Map.entry(SHELLYDT_DUO, THING_TYPE_SHELLYDUO), //
            Map.entry(SHELLYDT_DUORGBW, THING_TYPE_SHELLYDUORGBW), //
            Map.entry(SHELLYDT_BULB, THING_TYPE_SHELLYBULB), //
            Map.entry(SHELLYDT_VINTAGE, THING_TYPE_SHELLYVINTAGE), //
            Map.entry(SHELLYDT_3EM, THING_TYPE_SHELLY3EM), //
            Map.entry(SHELLYDT_EM, THING_TYPE_SHELLYEM), //
            Map.entry(SHELLYDT_HT, THING_TYPE_SHELLYHT), //
            Map.entry(SHELLYDT_MOTION, THING_TYPE_SHELLYMOTION), //
            Map.entry(SHELLYDT_MOTION2, THING_TYPE_SHELLYMOTION), //
            Map.entry(SHELLYDT_DOORWINDOW, THING_TYPE_SHELLYDOORWIN), //
            Map.entry(SHELLYDT_DOORWINDOW2, THING_TYPE_SHELLYDOORWIN2), //
            Map.entry(SHELLYDT_SMOKE, THING_TYPE_SHELLYSMOKE), //
            Map.entry(SHELLYDT_FLOOD, THING_TYPE_SHELLYFLOOD), //
            Map.entry(SHELLYDT_UNI, THING_TYPE_SHELLYUNI), //
            Map.entry(SHELLYDT_GAS, THING_TYPE_SHELLYGAS), //
            Map.entry(SHELLYDT_SENSE, THING_TYPE_SHELLYSENSE), //
            Map.entry(SHELLYDT_BUTTON1, THING_TYPE_SHELLYBUTTON1),
            Map.entry(SHELLYDT_BUTTON2, THING_TYPE_SHELLYBUTTON2), //
            Map.entry(SHELLYDT_TRV, THING_TYPE_SHELLYTRV), //

            // Plus Series
            Map.entry(SHELLYDT_PLUS1, THING_TYPE_SHELLYPLUS1), //
            Map.entry(SHELLYDT_PLUS1G3, THING_TYPE_SHELLYPLUS1), //
            Map.entry(SHELLYDT_PLUS1G4, THING_TYPE_SHELLYPLUS1), //
            Map.entry(SHELLYDT_PLUS1UL, THING_TYPE_SHELLYPLUS1), //
            Map.entry(SHELLYDT_PLUS1PM, THING_TYPE_SHELLYPLUS1PM),
            Map.entry(SHELLYDT_PLUS1PMG3, THING_TYPE_SHELLYPLUS1PM),
            Map.entry(SHELLYDT_PLUS1PMG4, THING_TYPE_SHELLYPLUS1PM),
            Map.entry(SHELLYDT_PLUS1PMUL, THING_TYPE_SHELLYPLUS1PM),
            Map.entry(SHELLYDT_PLUS1L, THING_TYPE_SHELLYPLUS1L), //
            Map.entry(SHELLYDT_PLUS1LG4, THING_TYPE_SHELLYPLUS1L), //
            Map.entry(SHELLYDT_PLUS2L, THING_TYPE_SHELLYPLUS2L), //
            Map.entry(SHELLYDT_PLUS2LG4, THING_TYPE_SHELLYPLUS2L),
            Map.entry(SHELLYDT_PLUSSHUTTER, THING_TYPE_SHELLYPLUSSHUTTER),
            Map.entry(SHELLYDT_PLUSPLUGS, THING_TYPE_SHELLYPLUSPLUGS),
            Map.entry(SHELLYDT_PLUSPLUGS_2, THING_TYPE_SHELLYPLUSPLUGS),
            Map.entry(SHELLYDT_PLUSPLUGSG3, THING_TYPE_SHELLYPLUSPLUGS),
            Map.entry(SHELLYDT_PLUSPLUGSAZ, THING_TYPE_SHELLYPLUSPLUGS),
            Map.entry(SHELLYDT_PLUSPLUGIT, THING_TYPE_SHELLYPLUSPLUGS),
            Map.entry(SHELLYDT_PLUSPLUGOUTDOORSG3, THING_TYPE_SHELLYPLUSPLUGS),
            Map.entry(SHELLYDT_PLUSPLUGUK, THING_TYPE_SHELLYPLUSPLUGS),
            Map.entry(SHELLYDT_PLUSPLUGMG3, THING_TYPE_SHELLYPLUSPLUGS), // Shelly Plug M G3
            Map.entry(SHELLYDT_PLUSPLUGUS, THING_TYPE_SHELLYPLUSPLUGUS),
            Map.entry(SHELLYDT_PLUSPLUGUSG4, THING_TYPE_SHELLYPLUGUSG4),
            Map.entry(SHELLYDT_PLUSPLUGCPM, THING_TYPE_SHELLYPLUSPLUGCPM),
            Map.entry(SHELLYDT_PLUSPLUGPMG3, THING_TYPE_SHELLYPLUSPLUGPM),
            Map.entry(SHELLYDT_PLUSSTRIP, THING_TYPE_SHELLYPLUSSTRIP),
            Map.entry(SHELLYDT_PLUSSTRIP_2, THING_TYPE_SHELLYPLUSSTRIP),
            Map.entry(SHELLYDT_PLUSI4, THING_TYPE_SHELLYPLUSI4), //
            Map.entry(SHELLYDT_PLUSI4G3, THING_TYPE_SHELLYPLUSI4),
            Map.entry(SHELLYDT_PLUSI4G4, THING_TYPE_SHELLYPLUSI4),
            Map.entry(SHELLYDT_PLUSI4DC, THING_TYPE_SHELLYPLUSI4DC),
            Map.entry(SHELLYDT_PLUSHT, THING_TYPE_SHELLYPLUSHT), //
            Map.entry(SHELLYDT_PLUSHTG3, THING_TYPE_SHELLYPLUSHT),
            Map.entry(SHELLYDT_PLUSAZHTG3, THING_TYPE_SHELLYPLUSHT),
            Map.entry(SHELLYDT_PLUSSMOKE, THING_TYPE_SHELLYPLUSSMOKE),
            Map.entry(SHELLYDT_PLUSFLOODG4, THING_TYPE_SHELLYPLUSFLOOD),
            Map.entry(SHELLYDT_PLUSFLOODSG4, THING_TYPE_SHELLYPLUSFLOOD),
            Map.entry(SHELLYDT_PLUSUNI, THING_TYPE_SHELLYPLUSUNI),
            Map.entry(SHELLYDT_PLUSDIMMEREU, THING_TYPE_SHELLYPLUSDIMMER),
            Map.entry(SHELLYDT_PLUSDIMMERUS, THING_TYPE_SHELLYPLUSDIMMERUS),
            Map.entry(SHELLYDT_PLUSDIMMERG4US, THING_TYPE_SHELLYPLUSDIMMERUS),
            Map.entry(SHELLYDT_PLUSDIMMER10V, THING_TYPE_SHELLYPLUSDIMMER10V),
            Map.entry(SHELLYDT_PLUSDIMMER10V_2, THING_TYPE_SHELLYPLUSDIMMER10V),
            Map.entry(SHELLYDT_PLUSDIMMER0110VG3, THING_TYPE_SHELLYPLUSDIMMER10V),
            Map.entry(SHELLYDT_PLUSDIMMER0110VG4, THING_TYPE_SHELLYPLUSDIMMER10V),
            Map.entry(SHELLYDT_PLUSDIMMERG3, THING_TYPE_SHELLYPLUSDIMMER),
            Map.entry(SHELLYDT_PLUSDIMMERG4, THING_TYPE_SHELLYPLUSDIMMER),
            Map.entry(SHELLYDT_PLUSDIMMERDALIG3, THING_TYPE_SHELLYPLUSDALIDIMMER),
            Map.entry(SHELLYDT_PLUSDIMMERDALIG4, THING_TYPE_SHELLYPLUSDALIDIMMER),
            Map.entry(SHELLYDT_PLUSRGBWPM, THING_TYPE_SHELLYPLUSRGBWPM),
            Map.entry(SHELLYDT_PRORGBWWPM, THING_TYPE_SHELLYPRORGBWWPM),
            Map.entry(SHELLYDT_PLUSEM, THING_TYPE_SHELLYPLUSEM), //
            Map.entry(SHELLYDT_PLUSEMG4, THING_TYPE_SHELLYPLUSEM),
            Map.entry(SHELLYDT_PLUS3EM63, THING_TYPE_SHELLYPLUS3EM63),
            Map.entry(SHELLYDT_PLUSBLUGW, THING_TYPE_SHELLYPLUSBLUGW), //
            Map.entry(SHELLYDT_PLUSBLUGWG3, THING_TYPE_SHELLYPLUSBLUGW),

            // Plus Mini Series
            Map.entry(SHELLYDT_MINI_1, THING_TYPE_SHELLYMINI_1), //
            Map.entry(SHELLYDT_MINI_1G3, THING_TYPE_SHELLYMINI_1),
            Map.entry(SHELLYDT_MINI_1G4, THING_TYPE_SHELLYMINI_1),
            Map.entry(SHELLYDT_MINI_PM, THING_TYPE_SHELLYMINI_PM),
            Map.entry(SHELLYDT_MINI_PMG3, THING_TYPE_SHELLYMINI_PM),
            Map.entry(SHELLYDT_MINI_EM, THING_TYPE_SHELLYMINI_EM), Map.entry(SHELLYDT_EM63G4, THING_TYPE_SHELLYMINI_EM),
            Map.entry(SHELLYDT_MINI_1PM, THING_TYPE_SHELLYMINI_1PM),
            Map.entry(SHELLYDT_MINI_1PMG3, THING_TYPE_SHELLYMINI_1PM),
            Map.entry(SHELLYDT_MINI_1PMG4, THING_TYPE_SHELLYMINI_1PM),

            // Pro Series
            Map.entry(SHELLYDT_PRO1, THING_TYPE_SHELLYPRO1), //
            Map.entry(SHELLYDT_PRO1_2, THING_TYPE_SHELLYPRO1), //
            Map.entry(SHELLYDT_PRO1_3, THING_TYPE_SHELLYPRO1), //
            Map.entry(SHELLYDT_PRO1UL, THING_TYPE_SHELLYPRO1), //
            Map.entry(SHELLYDT_PRO1PM, THING_TYPE_SHELLYPRO1PM), //
            Map.entry(SHELLYDT_PRO1PM_2, THING_TYPE_SHELLYPRO1PM),
            Map.entry(SHELLYDT_PRO1PM_3, THING_TYPE_SHELLYPRO1PM), //
            Map.entry(SHELLYDT_PRO1PMUL, THING_TYPE_SHELLYPRO1PM), //
            Map.entry(SHELLYDT_PRO1CB, THING_TYPE_SHELLYPROCB), //
            Map.entry(SHELLYDT_PRO2CB, THING_TYPE_SHELLYPROCB), //
            Map.entry(SHELLYDT_PRO3CB, THING_TYPE_SHELLYPROCB), //
            Map.entry(SHELLYDT_PRO4CB, THING_TYPE_SHELLYPROCB), //
            Map.entry(SHELLYDT_PRO2, THING_TYPE_SHELLYPRO2), //
            Map.entry(SHELLYDT_PRO2_2, THING_TYPE_SHELLYPRO2), //
            Map.entry(SHELLYDT_PRO2_3, THING_TYPE_SHELLYPRO2), //
            Map.entry(SHELLYDT_PRO3, THING_TYPE_SHELLYPRO3), //
            Map.entry(SHELLYDT_PRO4PM, THING_TYPE_SHELLYPRO4PM), //
            Map.entry(SHELLYDT_PRO4PM_2, THING_TYPE_SHELLYPRO4PM), //
            Map.entry(SHELLYDT_PRO4PM_3, THING_TYPE_SHELLYPRO4PM), //
            Map.entry(SHELLYDT_4PRO, THING_TYPE_SHELLYPRO4PM), //
            Map.entry(SHELLYDT_PROEM50, THING_TYPE_SHELLYPROEM50), //
            Map.entry(SHELLYDT_PRO3EM, THING_TYPE_SHELLYPRO3EM), //
            Map.entry(SHELLYDT_PRO3EM_2, THING_TYPE_SHELLYPRO3EM), //
            Map.entry(SHELLYDT_PRO3EM3CT63, THING_TYPE_SHELLYPRO3EM63), //
            Map.entry(SHELLYDT_PRO3EM400, THING_TYPE_SHELLYPRO3EM400), //
            Map.entry(SHELLYDT_PRODIMMER1PM, THING_TYPE_SHELLYPRODIMMER1PM), //
            Map.entry(SHELLYDT_PRODIMMER2PM, THING_TYPE_SHELLYPRODIMMER2PM), //
            Map.entry(SHELLYDT_PRODIMMER10V, THING_TYPE_SHELLYPRODIMMER10V), //

            // Gen3 Bulb Series
            Map.entry(SHELLYDT_DUOBULBG3, THING_TYPE_SHELLYPLUSDUOBULB), //
            Map.entry(SHELLYDT_COLORBULBG3, THING_TYPE_SHELLYPLUSCOLORBULB), //

            // BLU Series
            Map.entry(SHELLYDT_BLUBUTTON1, THING_TYPE_SHELLYBLUBUTTON1),
            Map.entry(SHELLYDT_BLUTOUGHZB, THING_TYPE_SHELLYBLUBUTTON1),
            Map.entry(SHELLYDT_BLUWALLSWITCH4, THING_TYPE_SHELLYBLUWALLSWITCH4),
            Map.entry(SHELLYDT_BLURCBUTTON4, THING_TYPE_SHELLYBLURCBUTTON4),
            Map.entry(SHELLYDT_BLURCBUTTON4ZB, THING_TYPE_SHELLYBLURCBUTTON4),
            Map.entry(SHELLYDT_BLUHT, THING_TYPE_SHELLYBLUHT), //
            Map.entry(SHELLYDT_BLUHTZB, THING_TYPE_SHELLYBLUHT), //
            Map.entry(SHELLYDT_BLUHTDISPLAYZB, THING_TYPE_SHELLYBLUHT), //
            Map.entry(SHELLYDT_BLUDW, THING_TYPE_SHELLYBLUDW), //
            Map.entry(SHELLYDT_BLUDWZB, THING_TYPE_SHELLYBLUDW),
            Map.entry(SHELLYDT_BLUMOTION, THING_TYPE_SHELLYBLUMOTION),
            Map.entry(SHELLYDT_BLUMOTIONZB, THING_TYPE_SHELLYBLUMOTION),
            Map.entry(SHELLYDT_BLUDISTANCE, THING_TYPE_SHELLYBLUDISTANCE),
            Map.entry(SHELLYDT_BLUREMOTE, THING_TYPE_SHELLYBLUREMOTE),
            Map.entry(SHELLYDT_BLUWS90, THING_TYPE_SHELLYBLUWS90),

            Map.entry(SHELLYDT_BLUCLASS_BUTTON, THING_TYPE_SHELLYBLUBUTTON1), //
            Map.entry(SHELLYDT_BLUCLASS_HT, THING_TYPE_SHELLYBLUHT), //
            Map.entry(SHELLYDT_BLUCLASS_DW, THING_TYPE_SHELLYBLUDW),
            Map.entry(SHELLYDT_BLUCLASS_MOTION, THING_TYPE_SHELLYBLUMOTION),
            Map.entry(SHELLYDT_BLUCLASS_DISTANCE, THING_TYPE_SHELLYBLUDISTANCE),
            Map.entry(SHELLYDT_BLUCLASS_REMOTE, THING_TYPE_SHELLYBLUREMOTE),
            Map.entry(SHELLYDT_BLUCLASS_WS, THING_TYPE_SHELLYBLUWS90),

            // Wall displays
            Map.entry(SHELLYDT_PLUSWALLDISPLAY, THING_TYPE_SHELLYPLUSWALLDISPLAY),
            Map.entry(SHELLYDT_PLUSWALLDISPLAYX1I, THING_TYPE_SHELLYPLUSWALLDISPLAY),
            Map.entry(SHELLYDT_PLUSWALLDISPLAYX2, THING_TYPE_SHELLYPLUSWALLDISPLAY),
            Map.entry(SHELLYDT_PLUSWALLDISPLAYX2I, THING_TYPE_SHELLYPLUSWALLDISPLAY),
            Map.entry(SHELLYDT_PLUSWALLDISPLAYXL, THING_TYPE_SHELLYPLUSWALLDISPLAY),

            // Presence sensor
            Map.entry(SHELLYDT_PLUSPRESENCE, THING_TYPE_SHELLYPLUSPRESENCE));

    // Relay devices (mode="relay")
    public static final Map<String, ThingTypeUID> RELAY_THING_TYPE_BY_DEVICE_TYPE = Map.ofEntries(
            // Gen1 Series
            Map.entry(SHELLYDT_SHELLY2, THING_TYPE_SHELLY2_RELAY),
            Map.entry(SHELLYDT_SHELLY25, THING_TYPE_SHELLY25_RELAY),

            // Plus Series
            Map.entry(SHELLYDT_PLUS2PM, THING_TYPE_SHELLYPLUS2PM_RELAY),
            Map.entry(SHELLYDT_PLUS2PM_2, THING_TYPE_SHELLYPLUS2PM_RELAY),
            Map.entry(SHELLYDT_PLUS2PMG3, THING_TYPE_SHELLYPLUS2PM_RELAY),
            Map.entry(SHELLYDT_PLUS2PMG4, THING_TYPE_SHELLYPLUS2PM_RELAY),
            Map.entry(SHELLYDT_PLUS2PMUL, THING_TYPE_SHELLYPLUS2PM_RELAY),

            // Pro Series
            Map.entry(SHELLYDT_PRO2PM, THING_TYPE_SHELLYPRO2PM_RELAY),
            Map.entry(SHELLYDT_PRO2PM_2, THING_TYPE_SHELLYPRO2PM_RELAY),
            Map.entry(SHELLYDT_PRO2PM_3, THING_TYPE_SHELLYPRO2PM_RELAY));

    // Roller devices (mode="roller")
    public static final Map<String, ThingTypeUID> ROLLER_THING_TYPE_BY_DEVICE_TYPE = Map.ofEntries(
            // Gen1 Series
            Map.entry(SHELLYDT_SHELLY2, THING_TYPE_SHELLY2_ROLLER),
            Map.entry(SHELLYDT_SHELLY25, THING_TYPE_SHELLY25_ROLLER),

            // Plus Series
            Map.entry(SHELLYDT_PLUS2PM, THING_TYPE_SHELLYPLUS2PM_ROLLER),
            Map.entry(SHELLYDT_PLUS2PM_2, THING_TYPE_SHELLYPLUS2PM_ROLLER),
            Map.entry(SHELLYDT_PLUS2PMUL, THING_TYPE_SHELLYPLUS2PM_ROLLER),
            Map.entry(SHELLYDT_PLUS2PMG3, THING_TYPE_SHELLYPLUS2PM_ROLLER),
            Map.entry(SHELLYDT_PLUS2PMG4, THING_TYPE_SHELLYPLUS2PM_ROLLER),

            // Pro Series
            Map.entry(SHELLYDT_PRO2PM, THING_TYPE_SHELLYPRO2PM_ROLLER),
            Map.entry(SHELLYDT_PRO2PM_2, THING_TYPE_SHELLYPRO2PM_ROLLER),
            Map.entry(SHELLYDT_PRO2PM_3, THING_TYPE_SHELLYPRO2PM_ROLLER));

    /*
     * Aggregated list of supported devices / thing types
     */
    public static final Set<ThingTypeUID> SUPPORTED_THING_TYPES = new HashSet<>();
    static {
        SUPPORTED_THING_TYPES.addAll(THING_TYPE_BY_DEVICE_TYPE.values());
        SUPPORTED_THING_TYPES.addAll(RELAY_THING_TYPE_BY_DEVICE_TYPE.values());
        SUPPORTED_THING_TYPES.addAll(ROLLER_THING_TYPE_BY_DEVICE_TYPE.values());
        SUPPORTED_THING_TYPES.addAll(GROUP_RGBW2_THING_TYPES);
        SUPPORTED_THING_TYPES.addAll(Set.of(//
                THING_TYPE_SHELLYUNKNOWN, THING_TYPE_SHELLYPROTECTED, THING_TYPE_SHELLYPRO1CB));
    }

    /*
     * serviceName / thingType mapping
     */
    public static final Map<String, ThingTypeUID> THING_TYPE_BY_SERVICE_NAME = Map.ofEntries(
            // Shelly Gen1
            Map.entry(MODEL_SHELLY1, THING_TYPE_SHELLY1), //
            Map.entry(MODEL_SHELLY1PM, THING_TYPE_SHELLY1PM), //
            Map.entry(MODEL_SHELLY1L, THING_TYPE_SHELLY1L), //
            Map.entry(MODEL_SHELLYEM3, THING_TYPE_SHELLY3EM), // Product name is 3EM
            Map.entry(MODEL_SHELLYEM, THING_TYPE_SHELLYEM), //
            Map.entry(MODEL_SHELLY4PRO, THING_TYPE_SHELLY4PRO), //
            Map.entry(MODEL_SHELLYDIMMER2, THING_TYPE_SHELLYDIMMER2), //
            Map.entry(MODEL_SHELLYDIMMER, THING_TYPE_SHELLYDIMMER), //
            Map.entry(MODEL_SHELLYIX3, THING_TYPE_SHELLYIX3), //
            Map.entry(MODEL_SHELLYCOLORBULB, THING_TYPE_SHELLYDUORGBW),
            Map.entry(MODEL_SHELLYVINTAGE, THING_TYPE_SHELLYVINTAGE), //
            Map.entry(MODEL_SHELLYBULB, THING_TYPE_SHELLYBULB), //
            Map.entry(MODEL_SHELLYBULBDUO, THING_TYPE_SHELLYDUO), //
            Map.entry(MODEL_SHELLYHT, THING_TYPE_SHELLYHT), //
            Map.entry(MODEL_SHELLYSMOKE, THING_TYPE_SHELLYSMOKE), //
            Map.entry(MODEL_SHELLYGAS, THING_TYPE_SHELLYGAS), //
            Map.entry(MODEL_SHELLYFLOOD, THING_TYPE_SHELLYFLOOD), //
            Map.entry(MODEL_SHELLYTRV, THING_TYPE_SHELLYTRV), //
            Map.entry(MODEL_SHELLYDW, THING_TYPE_SHELLYDOORWIN), //
            Map.entry(MODEL_SHELLYDW2, THING_TYPE_SHELLYDOORWIN2), //
            Map.entry(MODEL_SHELLYSENSE, THING_TYPE_SHELLYSENSE), //
            Map.entry(MODEL_SHELLYBUTTON1, THING_TYPE_SHELLYBUTTON1), //
            Map.entry(MODEL_SHELLYBUTTON2, THING_TYPE_SHELLYBUTTON2), //
            Map.entry(MODEL_SHELLYUNI, THING_TYPE_SHELLYUNI), //
            Map.entry(MODEL_SHELLYMOTION, THING_TYPE_SHELLYMOTION),
            Map.entry(MODEL_SHELLYMOTIONSENSOR, THING_TYPE_SHELLYMOTION),
            Map.entry(MODEL_SHELLYMOTION2, THING_TYPE_SHELLYMOTION),

            // Shelly Plus Series
            Map.entry(MODEL_SHELLYPLUS1, THING_TYPE_SHELLYPLUS1), //
            Map.entry(MODEL_SHELLY1G3, THING_TYPE_SHELLYPLUS1), //
            Map.entry(MODEL_SHELLY1G4, THING_TYPE_SHELLYPLUS1), //
            Map.entry(MODEL_SHELLYPLUS1PM, THING_TYPE_SHELLYPLUS1PM), //
            Map.entry(MODEL_SHELLY1PMG3, THING_TYPE_SHELLYPLUS1PM), //
            Map.entry(MODEL_SHELLY1PMG4, THING_TYPE_SHELLYPLUS1PM), //
            Map.entry(MODEL_SHELLYPLUS1L, THING_TYPE_SHELLYPLUS1L), //
            Map.entry(MODEL_SHELLY1LG4, THING_TYPE_SHELLYPLUS1L), //
            Map.entry(MODEL_SHELLYPLUS2PM_RELAY, THING_TYPE_SHELLYPLUS2PM_RELAY),
            Map.entry(MODEL_SHELLYPLUS2PM_ROLLER, THING_TYPE_SHELLYPLUS2PM_ROLLER),
            Map.entry(MODEL_SHELLY2PMG4, THING_TYPE_SHELLYPLUS2PM_RELAY),
            Map.entry(MODEL_SHELLYPLUSSHUTTER, THING_TYPE_SHELLYPLUSSHUTTER),
            Map.entry(MODEL_SHELLYPLUS2L, THING_TYPE_SHELLYPLUS2L), //
            Map.entry(MODEL_SHELLY2LG4, THING_TYPE_SHELLYPLUS2L), //
            Map.entry("shellyplugu1", THING_TYPE_SHELLYPLUGU1), //
            Map.entry(MODEL_SHELLYPLUGUS, THING_TYPE_SHELLYPLUSPLUGUS),
            Map.entry(MODEL_SHELLYPLUSPLUG, THING_TYPE_SHELLYPLUSPLUGS), //
            Map.entry(MODEL_SHELLYPLUSPLUGS, THING_TYPE_SHELLYPLUSPLUGS), //
            Map.entry(MODEL_SHELLYPLUGSG3, THING_TYPE_SHELLYPLUSPLUGS),
            Map.entry(MODEL_SHELLYPLUGMG3, THING_TYPE_SHELLYPLUSPLUGS),
            Map.entry(MODEL_SHELLYOUTDOORSG3, THING_TYPE_SHELLYPLUSPLUGS),
            Map.entry(MODEL_SHELLYPLUSPLUGUS, THING_TYPE_SHELLYPLUSPLUGUS),
            Map.entry(MODEL_SHELLYPLUGUSG4, THING_TYPE_SHELLYPLUGUSG4),
            Map.entry(MODEL_SHELLYPLUSPLUGCPM, THING_TYPE_SHELLYPLUSPLUGCPM),
            Map.entry(MODEL_SHELLYPLUGPMG3, THING_TYPE_SHELLYPLUSPLUGPM),
            Map.entry(MODEL_SHELLYPLUGPMGEN3, THING_TYPE_SHELLYPLUSPLUGPM),
            Map.entry(MODEL_SHELLYPLUSPLUGPM, THING_TYPE_SHELLYPLUSPLUGPM),
            Map.entry(MODEL_SHELLYPLUSI4, THING_TYPE_SHELLYPLUSI4), //
            Map.entry(MODEL_SHELLYI4G3, THING_TYPE_SHELLYPLUSI4), //
            Map.entry(MODEL_SHELLYI4G4, THING_TYPE_SHELLYPLUSI4), //
            Map.entry(MODEL_SHELLYPLUSI4DC, THING_TYPE_SHELLYPLUSI4DC), //
            Map.entry(MODEL_SHELLYPLUSHT, THING_TYPE_SHELLYPLUSHT), //
            Map.entry(MODEL_SHELLYAZHT, THING_TYPE_SHELLYPLUSHT), //
            Map.entry(MODEL_SHELLYPLUSSMOKE, THING_TYPE_SHELLYPLUSSMOKE),
            Map.entry(MODEL_SHELLYPLUSFLOOD, THING_TYPE_SHELLYPLUSFLOOD), //
            Map.entry(MODEL_SHELLYFLOODG4, THING_TYPE_SHELLYPLUSFLOOD),
            Map.entry(MODEL_SHELLYFLOODSG4, THING_TYPE_SHELLYPLUSFLOOD),
            Map.entry(MODEL_SHELLYPLUSUNI, THING_TYPE_SHELLYPLUSUNI),
            Map.entry(MODEL_SHELLYPLUSWDUS, THING_TYPE_SHELLYPLUSDIMMERUS),
            Map.entry(MODEL_SHELLYDIMMERG4US, THING_TYPE_SHELLYPLUSDIMMERUS),
            Map.entry(MODEL_SHELLYPLUS10V, THING_TYPE_SHELLYPLUSDIMMER10V),
            Map.entry(MODEL_SHELLYPLUSDIMMER, THING_TYPE_SHELLYPLUSDIMMER),
            Map.entry(MODEL_SHELLYDIMMERG3, THING_TYPE_SHELLYPLUSDIMMER),
            Map.entry(MODEL_SHELLYDIMMERG4, THING_TYPE_SHELLYPLUSDIMMER),
            Map.entry(MODEL_SHELLYDDIMMERG3, THING_TYPE_SHELLYPLUSDALIDIMMER),
            Map.entry(MODEL_SHELLYDDIMMERG4, THING_TYPE_SHELLYPLUSDALIDIMMER),
            Map.entry(MODEL_SHELLYPLUS010V, THING_TYPE_SHELLYPLUSDIMMER10V), // Gen2 alt
            Map.entry(MODEL_SHELLY0110DIMG3, THING_TYPE_SHELLYPLUSDIMMER10V), // Gen3
            Map.entry(MODEL_SHELLY0110DIMG4, THING_TYPE_SHELLYPLUSDIMMER10V), // Gen4
            Map.entry(MODEL_SHELLYPLUSRGBWPM, THING_TYPE_SHELLYPLUSRGBWPM),
            Map.entry(MODEL_SHELLYPRORGBWWPM, THING_TYPE_SHELLYPRORGBWWPM),
            Map.entry(MODEL_SHELLYPLUSSTRIP, THING_TYPE_SHELLYPLUSSTRIP), //
            Map.entry(MODEL_SHELLYPSTRIPG4, THING_TYPE_SHELLYPLUSSTRIP),
            Map.entry(MODEL_SHELLYBLUGW, THING_TYPE_SHELLYPLUSBLUGW), //
            Map.entry(MODEL_SHELLYBLUGWG3, THING_TYPE_SHELLYPLUSBLUGW), //
            Map.entry(MODEL_SHELLYPLUSEM, THING_TYPE_SHELLYPLUSEM), //
            Map.entry(MODEL_SHELLYEMG3, THING_TYPE_SHELLYPLUSEM), //
            Map.entry(MODEL_SHELLYEMG4, THING_TYPE_SHELLYPLUSEM), //
            Map.entry(MODEL_SHELLYPLUS3EM63, THING_TYPE_SHELLYPLUS3EM63), //
            Map.entry(MODEL_SHELLY3EM63G3, THING_TYPE_SHELLYPLUS3EM63), //

            // Wall Display
            Map.entry(MODEL_SHELLYWALLDISPLAY, THING_TYPE_SHELLYPLUSWALLDISPLAY),

            // Shelly Plus Mini Series
            Map.entry(MODEL_SHELLY1MINI, THING_TYPE_SHELLYMINI_1), //
            Map.entry(MODEL_SHELLY1MINIG3, THING_TYPE_SHELLYMINI_1), //
            Map.entry(MODEL_SHELLY1MINIG4, THING_TYPE_SHELLYMINI_1), //
            Map.entry(MODEL_SHELLYPMMINI, THING_TYPE_SHELLYMINI_PM), //
            Map.entry(MODEL_SHELLYPMMINIG3, THING_TYPE_SHELLYMINI_PM), //
            Map.entry(MODEL_SHELLYEMMINI, THING_TYPE_SHELLYMINI_EM), // PM device was renamed to EM
            Map.entry(MODEL_SHELLYEMMINIG4, THING_TYPE_SHELLYMINI_EM),
            Map.entry(MODEL_SHELLY1PMMINI, THING_TYPE_SHELLYMINI_1PM), //
            Map.entry(MODEL_SHELLY1PMMINIG3, THING_TYPE_SHELLYMINI_1PM),
            Map.entry(MODEL_SHELLY1PMMINIG4, THING_TYPE_SHELLYMINI_1PM),

            // Shelly Pro Series
            Map.entry(MODEL_SHELLYPRO1, THING_TYPE_SHELLYPRO1), //
            Map.entry(MODEL_SHELLYPRO1PM, THING_TYPE_SHELLYPRO1PM), //
            Map.entry(MODEL_SHELLYPROCB, THING_TYPE_SHELLYPROCB), //
            Map.entry(MODEL_SHELLYPRO1CB, THING_TYPE_SHELLYPROCB), //
            Map.entry(MODEL_SHELLYPRO2CB, THING_TYPE_SHELLYPROCB), //
            Map.entry(MODEL_SHELLYPRO3CB, THING_TYPE_SHELLYPROCB), //
            Map.entry(MODEL_SHELLYPRO4CB, THING_TYPE_SHELLYPROCB), //
            Map.entry(MODEL_SHELLYPRO2PM_RELAY, THING_TYPE_SHELLYPRO2PM_RELAY),
            Map.entry(MODEL_SHELLYPRO2PM_ROLLER, THING_TYPE_SHELLYPRO2PM_ROLLER),
            Map.entry(MODEL_SHELLYPRO2, THING_TYPE_SHELLYPRO2), //
            Map.entry(MODEL_SHELLYPRO3, THING_TYPE_SHELLYPRO3), //
            Map.entry(MODEL_SHELLYPRO4PM, THING_TYPE_SHELLYPRO4PM), //
            Map.entry(MODEL_SHELLYPROEM50, THING_TYPE_SHELLYPROEM50), //
            Map.entry(MODEL_SHELLYPRO3EM, THING_TYPE_SHELLYPRO3EM), //
            Map.entry(MODEL_SHELLYPRO3EM63, THING_TYPE_SHELLYPRO3EM63), //
            Map.entry(MODEL_SHELLYPRO3EM3CT63, THING_TYPE_SHELLYPRO3EM63), //
            Map.entry(MODEL_SHELLYPRO3EM400, THING_TYPE_SHELLYPRO3EM400),
            Map.entry(MODEL_SHELLYPRODIMMER1PM, THING_TYPE_SHELLYPRODIMMER1PM),
            Map.entry(MODEL_SHELLYPRODM1PM, THING_TYPE_SHELLYPRODIMMER1PM),
            Map.entry(MODEL_SHELLYPRODIMMER2PM, THING_TYPE_SHELLYPRODIMMER2PM),
            Map.entry(MODEL_SHELLYPRODM2PM, THING_TYPE_SHELLYPRODIMMER2PM),
            Map.entry(MODEL_SHELLYPRODIMMER10V, THING_TYPE_SHELLYPRODIMMER10V),
            Map.entry(MODEL_SHELLYPRO0110PM, THING_TYPE_SHELLYPRODIMMER10V),

            // Shelly Gen3 Bulb Series - firmware mDNS name and thing-type-id alias both map to the same UID
            Map.entry(MODEL_SHELLYDUOBULBG3, THING_TYPE_SHELLYPLUSDUOBULB), //
            Map.entry(MODEL_SHELLYPLUSDUOBULB, THING_TYPE_SHELLYPLUSDUOBULB), //
            Map.entry(MODEL_SHELLYCOLORBLBG3, THING_TYPE_SHELLYPLUSCOLORBULB), //
            Map.entry(MODEL_SHELLYPLUSCOLORBULB, THING_TYPE_SHELLYPLUSCOLORBULB), //

            // Shelly BLU Series
            Map.entry(MODEL_SHELLYBLUBUTTON, THING_TYPE_SHELLYBLUBUTTON1), //
            Map.entry(MODEL_SHELLYBLUWALLSWITCH4, THING_TYPE_SHELLYBLUWALLSWITCH4), //
            Map.entry(MODEL_SHELLYBLURCBUTTON4, THING_TYPE_SHELLYBLURCBUTTON4), //
            Map.entry(MODEL_SHELLYBLUHT, THING_TYPE_SHELLYBLUHT), //
            Map.entry(MODEL_SHELLYBLUDW, THING_TYPE_SHELLYBLUDW), //
            Map.entry(MODEL_SHELLYBLUMOTION, THING_TYPE_SHELLYBLUMOTION), //
            Map.entry(MODEL_SHELLYBLUDISTANCE, THING_TYPE_SHELLYBLUDISTANCE), //
            Map.entry(MODEL_SHELLYBLUREMOTE, THING_TYPE_SHELLYBLUREMOTE), //
            Map.entry(MODEL_SHELLYBLUWS90, THING_TYPE_SHELLYBLUWS90), //

            // Presence sensor
            Map.entry(MODEL_SHELLYPLUSPRESENCE, THING_TYPE_SHELLYPLUSPRESENCE), //
            Map.entry(MODEL_SHELLYPRESENCEG4, THING_TYPE_SHELLYPLUSPRESENCE), //
            Map.entry(MODEL_SHELLYPRESENCE, THING_TYPE_SHELLYPLUSPRESENCE), // older firmware

            // Password protected device
            Map.entry(THING_TYPE_SHELLYPROTECTED_STR, THING_TYPE_SHELLYPROTECTED));

    /*
     * Capabilities for specific thing types
     */

    // Number of meters, if they can't be auto-detected
    public static final Map<ThingTypeUID, Integer> THING_TYPE_CAP_NUM_METERS = Map.ofEntries( //
            // no power metering, verified against shelly-api-docs.shelly.cloud
            Map.entry(THING_TYPE_SHELLY1, 0), //
            Map.entry(THING_TYPE_SHELLY1L, 0), //
            Map.entry(THING_TYPE_SHELLYPLUS1, 0), //
            Map.entry(THING_TYPE_SHELLYPRO1, 0), //
            Map.entry(THING_TYPE_SHELLYMINI_1, 0), //
            Map.entry(THING_TYPE_SHELLYPRO2, 0), //
            Map.entry(THING_TYPE_SHELLYPRO3, 0), //
            Map.entry(THING_TYPE_SHELLYPLUS1L, 0), //
            Map.entry(THING_TYPE_SHELLYPLUS2L, 0), //
            Map.entry(THING_TYPE_SHELLYPROEM50, 2), //
            Map.entry(THING_TYPE_SHELLY3EM, 3), //
            Map.entry(THING_TYPE_SHELLYPLUS3EM63, 3), //
            Map.entry(THING_TYPE_SHELLYPRO3EM, 3), //
            Map.entry(THING_TYPE_SHELLYPRO3EM63, 3), //
            Map.entry(THING_TYPE_SHELLYPRO3EM400, 3), //
            Map.entry(THING_TYPE_SHELLYPRODIMMER1PM, 1), //
            Map.entry(THING_TYPE_SHELLYPRODIMMER2PM, 2), //
            Map.entry(THING_TYPE_SHELLYPRODIMMER10V, 1), //
            Map.entry(THING_TYPE_SHELLYPLUSDIMMER, 1), //
            Map.entry(THING_TYPE_SHELLYPLUSDIMMERUS, 1), //
            Map.entry(THING_TYPE_SHELLYPLUSCOLORBULB, 1), //
            Map.entry(THING_TYPE_SHELLYPLUSDUOBULB, 1));

    // Number of inputs
    public static final Map<ThingTypeUID, Integer> THING_TYPE_CAP_NUM_INPUTS = Map.ofEntries( //
            Map.entry(THING_TYPE_SHELLYBLUBUTTON1, 1), //
            Map.entry(THING_TYPE_SHELLYBLUWALLSWITCH4, 4), //
            Map.entry(THING_TYPE_SHELLYBLURCBUTTON4, 4), //
            Map.entry(THING_TYPE_SHELLYBLUHT, 1), //
            Map.entry(THING_TYPE_SHELLYBLUDW, 1), //
            Map.entry(THING_TYPE_SHELLYBLUMOTION, 0), // button is inside the housing
            Map.entry(THING_TYPE_SHELLYBLUDISTANCE, 0), // button is inside the housing
            Map.entry(THING_TYPE_SHELLYBLUREMOTE, 2), //
            Map.entry(THING_TYPE_SHELLYBLUWS90, 0)); // no physical button
}
