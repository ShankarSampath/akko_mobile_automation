// page/LoginPage.kt
package page

import base.DriverManager
import org.openqa.selenium.By
import org.openqa.selenium.support.ui.ExpectedConditions.*
import org.openqa.selenium.support.ui.WebDriverWait
import java.time.Duration
import utils.Diag

class LoginPage {
    // Your known-good ids
    private val phoneId = "com.getakko.mobile:id/phoneInput"
    private val passId  = "com.getakko.mobile:id/passwordInput"
    private val btnId   = "com.getakko.mobile:id/loginButton"

    private val phone    = By.id(phoneId)
    private val pass     = By.id(passId)
    private val loginBtn = By.id(btnId)

    // Fallbacks (in case build variant strips the package)
    private val phoneAlt = By.id("phoneInput")
    private val passAlt  = By.id("passwordInput")
    private val btnAlt   = By.id("loginButton")

    // WebView fallbacks (if login is inside a web form)
    private val webPhoneCss = By.cssSelector("input[type='tel'], input[name*='phone'], input[id*='phone']")
    private val webPassCss  = By.cssSelector("input[type='password'], input[name*='pass'], input[id*='pass']")
    private val webBtnCss   = By.cssSelector("button, [role='button'], input[type='submit']")

    private fun tryWebViewLogin(timeout: Long = 5): Boolean {
        val d = DriverManager.driver
        return try {
            val ctx = d.contextHandles.firstOrNull { it.contains("WEBVIEW") }
            if (ctx == null) return false
            d.context(ctx)                      // ← use method, not assignment
            Diag.dump("in-webview")

            val wait = WebDriverWait(d, Duration.ofSeconds(timeout))
            wait.until(presenceOfElementLocated(webPhoneCss))
            true
        } catch (_: Exception) {
            runCatching { d.context("NATIVE_APP") }   // ← setter method
            false
        }
    }

    fun login(p: String, pw: String) {
        val d = DriverManager.driver
        // ... native or webview path ...
        // after web login click:
        runCatching { d.context("NATIVE_APP") }       // ← setter method
    }


    fun login(p: String, pw: String) {
        val d = DriverManager.driver

        // 1) Try native
        if (waitForNativeLogin()) {
            val phoneEl = runCatching { d.findElement(phone) }.getOrElse { d.findElement(phoneAlt) }
            val passEl  = runCatching { d.findElement(pass)  }.getOrElse { d.findElement(passAlt)  }
            val btnEl   = runCatching { d.findElement(loginBtn) }.getOrElse { d.findElement(btnAlt) }

            phoneEl.clear(); phoneEl.sendKeys(p)
            passEl.clear();  passEl.sendKeys(pw)
            btnEl.click()
            Diag.dump("after-native-login-click")
            return
        }

        // 2) If native didn’t appear, try WebView
        if (tryWebViewLogin()) {
            val wait = WebDriverWait(d, Duration.ofSeconds(15))
            val phoneEl = wait.until(presenceOfElementLocated(webPhoneCss))
            val passEl  = wait.until(presenceOfElementLocated(webPassCss))
            val btnEl   = wait.until(elementToBeClickable(webBtnCss))

            phoneEl.clear(); phoneEl.sendKeys(p)
            passEl.clear();  passEl.sendKeys(pw)
            btnEl.click()
            Diag.dump("after-web-login-click")
            // switch back to native if needed
            runCatching { d.context = "NATIVE_APP" }
            return
        }

        // 3) Nothing found: dump and fail fast with clues
        Diag.dump("login-not-found")
        error("""
            Login inputs not found.
            • Activity & contexts printed above.
            • See build/diag/login-not-found.png and .xml
            • If a permission/onboarding dialog is present, handle it before calling LoginPage.
        """.trimIndent())
    }
}
