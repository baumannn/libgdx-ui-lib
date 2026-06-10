plugins {
    kotlin("jvm") version "2.4.0"
    `maven-publish`
}

group = "com.bmnn"
version = "1.0.0"

repositories {
    mavenCentral()
}

dependencies {
    api(libs.gdx)
}

kotlin {
    jvmToolchain(17)
}

publishing {
    publications {
        create<MavenPublication>("maven") {
            from(components["java"])
        }
    }
}