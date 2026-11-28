package uz.unnarsx.cherrygram

/**
 * Stub for symbols that are not present in the public Cherrygram source at the
 * pinned commit. Values are inert defaults so the project can compile; the
 * features backed by these fields are effectively disabled.
 */
object Extra {
    @JvmField
    val VERIF_LOG: Array<String> = emptyArray()

    @JvmField
    val TG_BLOCKED_URL: Array<String> = emptyArray()

    @JvmField
    val FILE_NAME_HASH: Array<String> = emptyArray()

    @JvmField
    val GITLAB_RAW_URL_HASH: Array<String> = emptyArray()

    @JvmField
    val FILE_NAME_MARKETPLACE_HASH: Array<String> = emptyArray()

    @JvmField
    val GITLAB_RAW_URL_MARKETPLACE_HASH: Array<String> = emptyArray()

    @JvmField
    val FILE_NAME_BLOCKED_HASH: Array<String> = emptyArray()

    @JvmField
    val GITLAB_RAW_URL_BLOCKED_HASH: Array<String> = emptyArray()

    @JvmField
    val FILE_NAME_BADGE_COLORS_HASH: Array<String> = emptyArray()

    @JvmField
    val GITLAB_RAW_URL_BADGE_COLORS_HASH: Array<String> = emptyArray()

    @JvmField
    val FILE_NAME_TON_RATE_HASH: Array<String> = emptyArray()

    @JvmField
    val HASH_ARRAY: Array<String> = emptyArray()

    @JvmField
    val APP_ARRAY: Array<String> = emptyArray()

    @JvmField
    val SMS_ARRAY: Array<String> = emptyArray()

    @JvmField
    val SMS_HASH: String = ""

    @JvmField
    val XName_Arr: Array<String> = emptyArray()

    @JvmField
    val XName_ArrTwo: Array<String> = emptyArray()

    @JvmField
    val Name_Arr: Array<String> = emptyArray()

    @JvmField
    val Name_Arr2: Array<String> = emptyArray()

    @JvmField
    val Name_Arr3: Array<String> = emptyArray()

    @JvmField
    val Name_ArrTwo: Array<String> = emptyArray()

    @JvmField
    val Name_ArrTwo1: Array<String> = emptyArray()

    @JvmField
    val Name_ArrTwo2: Array<String> = emptyArray()

    @JvmField
    val Name_ArrTwo3: Array<String> = emptyArray()

    @JvmField
    val Name_ArrTwo4: Array<String> = emptyArray()

    @JvmField
    val Name_ArrTwo5: Array<String> = emptyArray()

    @JvmField
    val Name_ArrTwo6: Array<String> = emptyArray()

    @JvmStatic
    fun getProfileDC(fragment: Any?, user: Any?, chat: Any?): StringBuilder = StringBuilder()

    @JvmStatic
    fun getRegistrationDate(fragment: Any?, userId: Long, chatId: Long): String = ""

    @JvmStatic
    fun getCountryByPhone(fragment: Any?, user: Any?, isCurrentUser: Boolean): String = ""

    @JvmStatic
    fun getCountryByPhone(fragment: Any?, user: Any?): String = ""

    @JvmStatic
    fun addBirthdayToCalendar(activity: Any?, userId: Long) {}

    @JvmStatic
    fun getAppID(): Int = 4

    @JvmStatic
    fun getAppHash(): String = "014b35b6184100b085b0d0572f9b5103"
}
