# akko_mobile_automation

# Mobile Login – Automated Tests (Appium + Kotlin + JUnit5 + Allure)

## What’s covered
- ✅ Successful login 
- ✅ Client-side validation (empty/short/invalid phone, empty password)
- ✅ Server-side auth failures (wrong password / unknown phone)

## Folder structure
src/test/kotlin/
├─ base/DriverManager.kt        # Appium driver setup (already in repo)
├─ page/LoginPage.kt            # Page Object: actions & assertions
└─ test/
├─ LoginModels.kt           # Data models (enum + data class)
└─ LoginParameterizedTest.kt# Parameterized test matrix

## Pre-reqs
1) Emulator/device running and visible in `adb devices`
2) Appium server running on http://127.0.0.1:4723
3) Update IDs in `LoginPage.kt` once using `uiautomatorviewer`/Layout Inspector.
4) `DriverManager` configured with your APK/package/activity.

## Run
# clean + execute tests
./gradlew clean test

# Allure report (choose one)
allure serve build/allure-results
# or
./gradlew allureReport && ./gradlew allureServe





