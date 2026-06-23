plugins {
    kotlin("jvm") version "1.9.23"
}

group = "org.sadovodBase"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
      implementation("com.fasterxml.jackson.module:jackson-module-kotlin:2.17.1")
}

tasks.test {
    useJUnitPlatform()
}