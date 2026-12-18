plugins {
    kotlin("jvm") version "2.4.10"
    id("dev.detekt") version "2.0.0-alpha.7"
    id("org.jlleitschuh.gradle.ktlint") version "15.0.0"
    id("org.sonarqube") version "7.6.0.18749"
    jacoco
}

group = "com.example"
version = "0.0.1-SNAPSHOT"
description = "LearnlyQuality"

repositories {
    mavenCentral()
}

kotlin {
    jvmToolchain(21)
}

dependencies {
    testImplementation(kotlin("test-junit5"))
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.test {
    useJUnitPlatform()
    testLogging {
        events("passed", "failed", "skipped")
        showStandardStreams = false
    }
    finalizedBy(tasks.jacocoTestReport)
}

tasks.jacocoTestReport {
    reports {
        xml.required = true
        html.required = true
    }
}

tasks.jacocoTestCoverageVerification {
    violationRules {
        rule {
            limit {
                counter = "LINE"
                minimum = "0.90".toBigDecimal()
            }
        }
    }
}

tasks.check {
    dependsOn(tasks.jacocoTestCoverageVerification)
}

detekt {
    buildUponDefaultConfig = true
}

sonar {
    properties {
        property("sonar.projectKey", "learnly-quality")
        property("sonar.projectName", "Learnly Quality")
        property("sonar.host.url", "http://localhost:9000")
        property("sonar.coverage.jacoco.xmlReportPaths", "build/reports/jacoco/test/jacocoTestReport.xml")
    }
}
