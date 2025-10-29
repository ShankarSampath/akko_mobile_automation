package base

import io.appium.java_client.android.AndroidDriver
import io.appium.java_client.android.options.UiAutomator2Options
import java.net.URI
import java.time.Duration

object Config {
    const val APP = "/Users/shankar/assignment/akko_mobile_automation/apps/512.apk"
    const val APP_PACKAGE = "com.getakko.mobile"
    const val APP_ACTIVITY = "com.getakko.mobile.MainActivity"
    const val AVD_NAME = "Pixel_6_Pro_API_29"
    const val APPIUM_SERVER = "http://127.0.0.1:4723"
    const val DEVICE_NAME = "Android Emulator" // any non-empty string is fine for emulator
}

object DriverManager {
    lateinit var driver: AndroidDriver

    fun start() {
        val opts = UiAutomator2Options()
            .setPlatformName("Android")
            .setAutomationName("UiAutomator2")
            .setDeviceName(Config.DEVICE_NAME)
            .setApp(Config.APP)                      // remove if you want to attach to installed app only
            .setAppPackage(Config.APP_PACKAGE)
            .setAppActivity(Config.APP_ACTIVITY)
            .setAppWaitPackage(Config.APP_PACKAGE)
            .setAppWaitActivity("*")
            .setAutoGrantPermissions(true)
            .setNewCommandTimeout(Duration.ofSeconds(180))
            .setAvd(Config.AVD_NAME)                 // auto-boot emulator
            .setAvdLaunchTimeout(Duration.ofSeconds(240))

        val serverUrl = URI.create(Config.APPIUM_SERVER).toURL()
        driver = AndroidDriver(serverUrl, opts)      // <— pass options directly (no Capabilities cast)
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15))
    }

    fun stop() {
        if (this::driver.isInitialized) driver.quit()
    }
}
