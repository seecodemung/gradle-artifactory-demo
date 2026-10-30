plugins {
    application
}

group = "com.example"
// CI can override this: ./gradlew build -Pversion=1.2.3
version = (findProperty("version") as String?)?.takeIf { it != "unspecified" } ?: "0.1.0-SNAPSHOT"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

repositories {
    // Later you can point this at an Artifactory "virtual" repo instead.
    mavenCentral()
}

dependencies {
    implementation("com.google.code.gson:gson:2.11.0")

    testImplementation(platform("org.junit:junit-bom:5.11.3"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

application {
    mainClass = "com.example.greeting.App"
}

tasks.test {
    useJUnitPlatform()
}

// Build a single runnable "fat" JAR (app + dependencies) for the container image.
tasks.register<Jar>("fatJar") {
    group = "build"
    description = "Assembles a runnable JAR that includes all dependencies."
    archiveClassifier = "all"
    duplicatesStrategy = DuplicatesStrategy.EXCLUDE
    manifest { attributes["Main-Class"] = application.mainClass.get() }
    from(sourceSets.main.get().output)
    dependsOn(configurations.runtimeClasspath)
    from({ configurations.runtimeClasspath.get().map { if (it.isDirectory) it else zipTree(it) } })
}

tasks.build {
    dependsOn("fatJar")
}
