// utils/Diag.kt
package utils

import base.DriverManager.driver
import org.openqa.selenium.OutputType
import org.openqa.selenium.TakesScreenshot
import java.io.File

object Diag {
    fun dump(tag: String) {
        try {
            val dir = File("build/diag").apply { mkdirs() }
            // screenshot
            val shot = (driver as TakesScreenshot).getScreenshotAs(OutputType.FILE)
            shot.copyTo(File(dir, "${tag}.png"), overwrite = true)
            // page source
            File(dir, "${tag}.xml").writeText(driver.pageSource)
            // activity + contexts
            println("DIAG[$tag] activity=${try { driver.currentActivity() } catch (_:Throwable) {"n/a"}}")
            println("DIAG[$tag] contexts=${try { driver.contextHandles } catch (_:Throwable) {"n/a"}}")
        } catch (e: Throwable) {
            println("DIAG[$tag] dump failed: ${e.message}")
        }
    }
}
