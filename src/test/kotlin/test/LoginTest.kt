package test

import base.DriverManager
import io.qameta.allure.*
import org.junit.jupiter.api.*
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.MethodSource
import page.LoginPage
import kotlin.test.assertTrue
import kotlin.test.assertFalse

@Epic("Authentication")
@Feature("Login")
@TestMethodOrder(MethodOrderer.DisplayName::class)
class LoginParameterizedTest {

    companion object {
        @JvmStatic
        @BeforeAll fun beforeAll() = DriverManager.start()
        @JvmStatic
        @AfterAll  fun afterAll()  = DriverManager.stop()

        @JvmStatic
        fun loginCases() = listOf(
            // === VALID ===
            CredCase("valid creds",          "9995555555", "258814",  ExpectedOutcome.SUCCESS),

            // === INVALID FORMAT / VALIDATION ===
            CredCase("empty both",           "",           "",        ExpectedOutcome.FAIL_VALIDATION),
            CredCase("empty phone",          "",           "258814",  ExpectedOutcome.FAIL_VALIDATION),
            CredCase("empty pass",           "9995555555", "",        ExpectedOutcome.FAIL_VALIDATION),
            CredCase("short phone",          "12345",      "258814",  ExpectedOutcome.FAIL_VALIDATION),
            CredCase("non numeric phone",    "abcd1234",   "258814",  ExpectedOutcome.FAIL_VALIDATION),

            // === WRONG AUTH ===
            CredCase("wrong password",       "9995555555", "wrongpw", ExpectedOutcome.FAIL_AUTH),
            CredCase("unknown phone",        "8887776666", "258814",  ExpectedOutcome.FAIL_AUTH)
        )
    }

    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("01 – Login matrix")
    @ParameterizedTest(name = "{index} => {0}")
    @MethodSource("loginCases")
    @Description("Covers success path, client-side validation, and server-side auth errors.")
    fun matrix(case: CredCase) {
        val page = LoginPage()
        step("Attempt login: ${case.name}") {
            page.login(case.phone, case.pass)
        }

        when (case.outcome) {
            ExpectedOutcome.SUCCESS -> {
                step("Expect home screen") {
                    assertTrue(page.isHomeVisible(12), "Home not visible for '${case.name}'")
                }
            }
            ExpectedOutcome.FAIL_VALIDATION -> {
                step("Expect validation error") {
                    val err = page.errorText(5)
                    // Either an inline error/toast appears OR we’re still on login (no home)
                    assertTrue(err != null || !page.isHomeVisible(3),
                        "Expected validation failure for '${case.name}', but no error and home is visible")
                }
            }
            ExpectedOutcome.FAIL_AUTH -> {
                step("Expect auth error (toast/text) and remain on login") {
                    val err = page.errorText(6)
                    assertFalse(page.isHomeVisible(3), "Unexpectedly reached home for '${case.name}'")
                    assertTrue(err != null, "Expected auth error message for '${case.name}'")
                }
            }
        }
    }

    private fun <T> step(name: String, block: () -> T): T {
        Allure.step(name)
        return block()
    }
}
