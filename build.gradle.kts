import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

plugins {
    kotlin("jvm") version "1.9.25"
    kotlin("plugin.spring") version "1.9.25"
    id("org.springframework.boot") version "3.3.5"
    id("io.spring.dependency-management") version "1.1.6"
    `maven-publish`
}

group = "com.example.cpay"
version = System.getenv("VERSION") ?: "0.0.2-SNAPSHOT"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

repositories {
    mavenCentral()
}

dependencies {
    // Core Spring Boot (minimal)
    implementation("org.springframework.boot:spring-boot-starter")
    implementation("org.springframework.boot:spring-boot-starter-web")

    // Kotlin support
    implementation("org.jetbrains.kotlin:kotlin-reflect")
    implementation("org.jetbrains.kotlin:kotlin-stdlib-jdk8")

    // Jackson for JSON serialization
    implementation("com.fasterxml.jackson.module:jackson-module-kotlin")
    implementation("com.fasterxml.jackson.datatype:jackson-datatype-jsr310")

    // Validation
    implementation("org.springframework.boot:spring-boot-starter-validation")

    // OpenAPI/Swagger annotations for DTOs
    implementation("org.springdoc:springdoc-openapi-starter-webmvc-ui:2.3.0")

    // Logging
    implementation("io.github.microutils:kotlin-logging-jvm:3.0.5")

    // Testing
    testImplementation("org.springframework.boot:spring-boot-starter-test")
    testImplementation("io.mockk:mockk:1.13.9")
    testImplementation("org.jetbrains.kotlin:kotlin-test-junit5")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

kotlin {
    compilerOptions {
        freeCompilerArgs.addAll("-Xjsr305=strict")
    }
}

tasks.withType<Test> {
    useJUnitPlatform()
}

tasks.named<org.springframework.boot.gradle.tasks.bundling.BootJar>("bootJar") {
    enabled = false
}

tasks.named<Jar>("jar") {
    enabled = true
    archiveClassifier.set("")
}

publishing {
    publications {
        create<MavenPublication>("maven") {
            from(components["java"])

            artifactId = "cpay-common-dto"

            pom {
                name.set("CPAY Common DTO Library")
                description.set("Shared data transfer objects for CPAY microservices")
                url.set("https://github.com/example/core-common-dto")

                licenses {
                    license {
                        name.set("Proprietary")
                        url.set("https://example.com/license")
                    }
                }

                developers {
                    developer {
                        id.set("cpay-team")
                        name.set("CPAY Development Team")
                        email.set("dev@example.com")
                    }
                }
            }
        }
    }

    repositories {
        val codeArtifactUrl = System.getenv("CODEARTIFACT_REPOSITORY_URL")
        if (!codeArtifactUrl.isNullOrBlank()) {
            maven {
                name = "CodeArtifact"
                url = uri(codeArtifactUrl)
                credentials {
                    username = "aws"
                    password = System.getenv("CODEARTIFACT_AUTH_TOKEN") ?: ""
                }
            }
        }
    }
}
