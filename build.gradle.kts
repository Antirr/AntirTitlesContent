plugins {
    id("java")
}

group = "me.antir"
version = "0.1"

val hytaleHome: String by project
val hytalePatchline: String by project
val hytaleServerJar = "$hytaleHome/install/$hytalePatchline/package/game/latest/Server/HytaleServer.jar"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(25)
    }
}

repositories {
    mavenCentral()
}

dependencies {
    implementation(files(hytaleServerJar))
    implementation("me.antir:AntirTitles")
}
