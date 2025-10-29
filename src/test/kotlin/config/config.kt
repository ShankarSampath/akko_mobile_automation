// src/test/kotlin/config/Config.kt
package config

object Config {
    const val APPIUM_SERVER_URL = "http://127.0.0.1:4723"
    const val APK_PATH = "/Users/shankar/assignment/akko_mobile_automation/apps/512.apk"
    const val DEVICE_NAME = "emulator-5554"

    // fill these from Step 1
    const val APP_PACKAGE = "com.akko.app"
    const val APP_ACTIVITY = "com.akko.app.ui.MainActivity"

    // optional
    val PLATFORM_VERSION: String? = null
}
