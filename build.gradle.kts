plugins {
    kotlin("jvm") version "2.2.20"
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
    implementation("io.modelcontextprotocol:kotlin-sdk-server:0.7.7")
    implementation("io.modelcontextprotocol:kotlin-sdk-client:0.7.7")
    implementation("io.ktor:ktor-server-core:2.0.0")
    implementation("io.ktor:ktor-client-core:2.0.0")
    implementation("io.modelcontextprotocol:kotlin-sdk:0.7.7")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.10.2")
    implementation("io.ktor:ktor-server-sse:3.3.2")

}

tasks.test {
    useJUnitPlatform()
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(17))
    }
}

tasks.withType<JavaExec> {
    javaLauncher.set(
        javaToolchains.launcherFor {
            languageVersion.set(JavaLanguageVersion.of(17))
        }
    )
}
kotlin {
    jvmToolchain(17)
}
