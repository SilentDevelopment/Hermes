package io.github.silentdevelopment.hermes.id;

/**
 * Common predefined locale ids for convenience and consistency.
 * Any valid locale id can still be created via {@link LocaleId#of(String)}.
 */
public final class StandardLocales {

    private StandardLocales() {}

    //<editor-fold desc="Locales">
    /**
     * Common predefined locale ids for convenience and consistency.
     * Any valid locale id can still be created via {@link LocaleId#of(String)}.
     */

    // languages

    public static final LocaleId EN = LocaleId.of("en"); // English
    /* Planned defaults
    public static final LocaleId FR = LocaleId.of("fr"); // French
    public static final LocaleId DE = LocaleId.of("de"); // German
    public static final LocaleId ES = LocaleId.of("es"); // Spanish
    public static final LocaleId PT = LocaleId.of("pt"); // Portuguese
    public static final LocaleId IT = LocaleId.of("it"); // Italian
    public static final LocaleId NL = LocaleId.of("nl"); // Dutch
    public static final LocaleId SV = LocaleId.of("sv"); // Swedish
    public static final LocaleId NO = LocaleId.of("no"); // Norwegian
    public static final LocaleId DA = LocaleId.of("da"); // Danish
    public static final LocaleId FI = LocaleId.of("fi"); // Finnish
    public static final LocaleId PL = LocaleId.of("pl"); // Polish
    public static final LocaleId CS = LocaleId.of("cs"); // Czech
    public static final LocaleId SK = LocaleId.of("sk"); // Slovak
    public static final LocaleId HU = LocaleId.of("hu"); // Hungarian
    public static final LocaleId RO = LocaleId.of("ro"); // Romanian
    public static final LocaleId BG = LocaleId.of("bg"); // Bulgarian
    public static final LocaleId HR = LocaleId.of("hr"); // Croatian
    public static final LocaleId SR = LocaleId.of("sr"); // Serbian
    public static final LocaleId SL = LocaleId.of("sl"); // Slovenian
    public static final LocaleId ET = LocaleId.of("et"); // Estonian
    public static final LocaleId LV = LocaleId.of("lv"); // Latvian
    public static final LocaleId LT = LocaleId.of("lt"); // Lithuanian
    public static final LocaleId EL = LocaleId.of("el"); // Greek
    public static final LocaleId TR = LocaleId.of("tr"); // Turkish
    public static final LocaleId UK = LocaleId.of("uk"); // Ukrainian
    public static final LocaleId RU = LocaleId.of("ru"); // Russian
    public static final LocaleId BE = LocaleId.of("be"); // Belarusian
    public static final LocaleId MK = LocaleId.of("mk"); // Macedonian
    public static final LocaleId SQ = LocaleId.of("sq"); // Albanian
    public static final LocaleId BS = LocaleId.of("bs"); // Bosnian
    public static final LocaleId IS = LocaleId.of("is"); // Icelandic
    public static final LocaleId GA = LocaleId.of("ga"); // Irish
    public static final LocaleId MT = LocaleId.of("mt"); // Maltese
    public static final LocaleId CY = LocaleId.of("cy"); // Welsh

    public static final LocaleId AR = LocaleId.of("ar"); // Arabic
    public static final LocaleId HE = LocaleId.of("he"); // Hebrew
    public static final LocaleId FA = LocaleId.of("fa"); // Persian
    public static final LocaleId UR = LocaleId.of("ur"); // Urdu

    public static final LocaleId HI = LocaleId.of("hi"); // Hindi
    public static final LocaleId BN = LocaleId.of("bn"); // Bengali
    public static final LocaleId PA = LocaleId.of("pa"); // Punjabi
    public static final LocaleId GU = LocaleId.of("gu"); // Gujarati
    public static final LocaleId MR = LocaleId.of("mr"); // Marathi
    public static final LocaleId TA = LocaleId.of("ta"); // Tamil
    public static final LocaleId TE = LocaleId.of("te"); // Telugu
    public static final LocaleId KN = LocaleId.of("kn"); // Kannada
    public static final LocaleId ML = LocaleId.of("ml"); // Malayalam
    public static final LocaleId SI = LocaleId.of("si"); // Sinhala
    public static final LocaleId NE = LocaleId.of("ne"); // Nepali

    public static final LocaleId TH = LocaleId.of("th"); // Thai
    public static final LocaleId VI = LocaleId.of("vi"); // Vietnamese
    public static final LocaleId ID = LocaleId.of("id"); // Indonesian
    public static final LocaleId MS = LocaleId.of("ms"); // Malay
    public static final LocaleId TL = LocaleId.of("tl"); // Tagalog
    public static final LocaleId KO = LocaleId.of("ko"); // Korean
    public static final LocaleId JA = LocaleId.of("ja"); // Japanese
    public static final LocaleId ZH = LocaleId.of("zh"); // Chinese

    public static final LocaleId SW = LocaleId.of("sw"); // Swahili
    public static final LocaleId AM = LocaleId.of("am"); // Amharic
    public static final LocaleId ZU = LocaleId.of("zu"); // Zulu
    public static final LocaleId AF = LocaleId.of("af"); // Afrikaans

    public static final LocaleId AZ = LocaleId.of("az"); // Azerbaijani
    public static final LocaleId HY = LocaleId.of("hy"); // Armenian
    public static final LocaleId KA = LocaleId.of("ka"); // Georgian
    public static final LocaleId KK = LocaleId.of("kk"); // Kazakh
    public static final LocaleId KY = LocaleId.of("ky"); // Kyrgyz
    public static final LocaleId UZ = LocaleId.of("uz"); // Uzbek
    public static final LocaleId MN = LocaleId.of("mn"); // Mongolian

    // regional variants

    public static final LocaleId EN_US = LocaleId.of("en-US"); // English (United States)
    public static final LocaleId EN_GB = LocaleId.of("en-GB"); // English (United Kingdom)
    public static final LocaleId EN_CA = LocaleId.of("en-CA"); // English (Canada)
    public static final LocaleId EN_AU = LocaleId.of("en-AU"); // English (Australia)
    public static final LocaleId EN_NZ = LocaleId.of("en-NZ"); // English (New Zealand)
    public static final LocaleId EN_IE = LocaleId.of("en-IE"); // English (Ireland)
    public static final LocaleId EN_IN = LocaleId.of("en-IN"); // English (India)
    public static final LocaleId EN_ZA = LocaleId.of("en-ZA"); // English (South Africa)
    public static final LocaleId EN_SG = LocaleId.of("en-SG"); // English (Singapore)

    public static final LocaleId FR_FR = LocaleId.of("fr-FR"); // French (France)
    public static final LocaleId FR_CA = LocaleId.of("fr-CA"); // French (Canada)
    public static final LocaleId FR_BE = LocaleId.of("fr-BE"); // French (Belgium)
    public static final LocaleId FR_CH = LocaleId.of("fr-CH"); // French (Switzerland)

    public static final LocaleId DE_DE = LocaleId.of("de-DE"); // German (Germany)
    public static final LocaleId DE_AT = LocaleId.of("de-AT"); // German (Austria)
    public static final LocaleId DE_CH = LocaleId.of("de-CH"); // German (Switzerland)

    public static final LocaleId ES_ES = LocaleId.of("es-ES"); // Spanish (Spain)
    public static final LocaleId ES_MX = LocaleId.of("es-MX"); // Spanish (Mexico)
    public static final LocaleId ES_AR = LocaleId.of("es-AR"); // Spanish (Argentina)
    public static final LocaleId ES_CO = LocaleId.of("es-CO"); // Spanish (Colombia)
    public static final LocaleId ES_CL = LocaleId.of("es-CL"); // Spanish (Chile)
    public static final LocaleId ES_PE = LocaleId.of("es-PE"); // Spanish (Peru)
    public static final LocaleId ES_US = LocaleId.of("es-US"); // Spanish (United States)

    public static final LocaleId PT_BR = LocaleId.of("pt-BR"); // Portuguese (Brazil)
    public static final LocaleId PT_PT = LocaleId.of("pt-PT"); // Portuguese (Portugal)

    public static final LocaleId IT_IT = LocaleId.of("it-IT"); // Italian (Italy)
    public static final LocaleId IT_CH = LocaleId.of("it-CH"); // Italian (Switzerland)

    public static final LocaleId NL_NL = LocaleId.of("nl-NL"); // Dutch (Netherlands)
    public static final LocaleId NL_BE = LocaleId.of("nl-BE"); // Dutch (Belgium)

    public static final LocaleId SV_SE = LocaleId.of("sv-SE"); // Swedish (Sweden)
    public static final LocaleId SV_FI = LocaleId.of("sv-FI"); // Swedish (Finland)

    public static final LocaleId NO_NO = LocaleId.of("no-NO"); // Norwegian (Norway)
    public static final LocaleId DA_DK = LocaleId.of("da-DK"); // Danish (Denmark)
    public static final LocaleId FI_FI = LocaleId.of("fi-FI"); // Finnish (Finland)

    public static final LocaleId PL_PL = LocaleId.of("pl-PL"); // Polish (Poland)
    public static final LocaleId CS_CZ = LocaleId.of("cs-CZ"); // Czech (Czech Republic)
    public static final LocaleId SK_SK = LocaleId.of("sk-SK"); // Slovak (Slovakia)
    public static final LocaleId HU_HU = LocaleId.of("hu-HU"); // Hungarian (Hungary)
    public static final LocaleId RO_RO = LocaleId.of("ro-RO"); // Romanian (Romania)
    public static final LocaleId BG_BG = LocaleId.of("bg-BG"); // Bulgarian (Bulgaria)
    public static final LocaleId HR_HR = LocaleId.of("hr-HR"); // Croatian (Croatia)
    public static final LocaleId SR_RS = LocaleId.of("sr-RS"); // Serbian (Serbia)
    public static final LocaleId SL_SI = LocaleId.of("sl-SI"); // Slovenian (Slovenia)
    public static final LocaleId EL_GR = LocaleId.of("el-GR"); // Greek (Greece)
    public static final LocaleId TR_TR = LocaleId.of("tr-TR"); // Turkish (Turkey)
    public static final LocaleId UK_UA = LocaleId.of("uk-UA"); // Ukrainian (Ukraine)
    public static final LocaleId RU_RU = LocaleId.of("ru-RU"); // Russian (Russia)
    public static final LocaleId MK_MK = LocaleId.of("mk-MK"); // Macedonian (North Macedonia)

    public static final LocaleId AR_SA = LocaleId.of("ar-SA"); // Arabic (Saudi Arabia)
    public static final LocaleId AR_AE = LocaleId.of("ar-AE"); // Arabic (United Arab Emirates)
    public static final LocaleId AR_EG = LocaleId.of("ar-EG"); // Arabic (Egypt)
    public static final LocaleId HE_IL = LocaleId.of("he-IL"); // Hebrew (Israel)
    public static final LocaleId FA_IR = LocaleId.of("fa-IR"); // Persian (Iran)
    public static final LocaleId UR_PK = LocaleId.of("ur-PK"); // Urdu (Pakistan)
    public static final LocaleId UR_IN = LocaleId.of("ur-IN"); // Urdu (India)

    public static final LocaleId HI_IN = LocaleId.of("hi-IN"); // Hindi (India)
    public static final LocaleId BN_BD = LocaleId.of("bn-BD"); // Bengali (Bangladesh)
    public static final LocaleId BN_IN = LocaleId.of("bn-IN"); // Bengali (India)
    public static final LocaleId PA_IN = LocaleId.of("pa-IN"); // Punjabi (India)
    public static final LocaleId GU_IN = LocaleId.of("gu-IN"); // Gujarati (India)
    public static final LocaleId MR_IN = LocaleId.of("mr-IN"); // Marathi (India)
    public static final LocaleId TA_IN = LocaleId.of("ta-IN"); // Tamil (India)
    public static final LocaleId TA_LK = LocaleId.of("ta-LK"); // Tamil (Sri Lanka)
    public static final LocaleId TE_IN = LocaleId.of("te-IN"); // Telugu (India)
    public static final LocaleId KN_IN = LocaleId.of("kn-IN"); // Kannada (India)
    public static final LocaleId ML_IN = LocaleId.of("ml-IN"); // Malayalam (India)
    public static final LocaleId NE_NP = LocaleId.of("ne-NP"); // Nepali (Nepal)

    public static final LocaleId TH_TH = LocaleId.of("th-TH"); // Thai (Thailand)
    public static final LocaleId VI_VN = LocaleId.of("vi-VN"); // Vietnamese (Vietnam)
    public static final LocaleId ID_ID = LocaleId.of("id-ID"); // Indonesian (Indonesia)
    public static final LocaleId MS_MY = LocaleId.of("ms-MY"); // Malay (Malaysia)
    public static final LocaleId KO_KR = LocaleId.of("ko-KR"); // Korean (South Korea)
    public static final LocaleId JA_JP = LocaleId.of("ja-JP"); // Japanese (Japan)
    public static final LocaleId ZH_CN = LocaleId.of("zh-CN"); // Chinese (China)
    public static final LocaleId ZH_TW = LocaleId.of("zh-TW"); // Chinese (Taiwan)
    public static final LocaleId ZH_HK = LocaleId.of("zh-HK"); // Chinese (Hong Kong)
    public static final LocaleId ZH_SG = LocaleId.of("zh-SG"); // Chinese (Singapore)

    public static final LocaleId SW_KE = LocaleId.of("sw-KE"); // Swahili (Kenya)
    public static final LocaleId SW_TZ = LocaleId.of("sw-TZ"); // Swahili (Tanzania)
    public static final LocaleId AM_ET = LocaleId.of("am-ET"); // Amharic (Ethiopia)
    public static final LocaleId AF_ZA = LocaleId.of("af-ZA"); // Afrikaans (South Africa)
    public static final LocaleId ZU_ZA = LocaleId.of("zu-ZA"); // Zulu (South Africa)
     */
    //</editor-fold>
}