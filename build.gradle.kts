plugins {
    kotlin("jvm") version "2.4.21"
    application
}

group = "com.dev.lab"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
}

kotlin {
    jvmToolchain(25)
}

tasks.withType<JavaExec>().configureEach {
    enableAssertions = true
}

application {
    mainClass = "com.dev.lab.algorithm.MainKt"
}

tasks.test {
    useJUnitPlatform()
}
