plugins {
    kotlin("jvm") version "1.9.24"
}

repositories { mavenCentral() }

kotlin {
    jvmToolchain(17)
}

dependencies {
    // JUnit 5
    testImplementation("org.junit.jupiter:junit-jupiter:5.11.0")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")

    // Parameterized tests
    testImplementation("org.junit.jupiter:junit-jupiter-params:5.11.0")

    // Selenium/Appium (adjust versions if you already pinned them)
    testImplementation("org.seleniumhq.selenium:selenium-java:4.20.0")
    testImplementation("io.appium:java-client:9.2.2")

    // Allure JUnit5
    testImplementation("io.qameta.allure:allure-junit5:2.29.0")
}

tasks.test {
    useJUnitPlatform()
    systemProperty("junit.jupiter.extensions.autodetection.enabled", "true")
}
