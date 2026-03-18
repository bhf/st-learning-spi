plugins {
    `java`
    application
}

group = "com.bhf.learning"
version = "0.1.0"

repositories {
    mavenCentral()
}


dependencies {

    testImplementation(libs.junit.jupiter)
    testRuntimeOnly(libs.junit.jupiter.engine)
    testRuntimeOnly(libs.junit.platform.launcher)
}

application {
    mainClass.set("com.bhf.learning.Main")
}

// Ensure annotation processor path is set for the compile task
tasks.withType<JavaCompile> {
    options.annotationProcessorPath = configurations.annotationProcessor.get()
}

// Use JUnit Platform for JUnit 5
tasks.test {
    useJUnitPlatform()
}

// Forward system properties passed to Gradle (`-D`) into the forked application JVM
tasks.named<JavaExec>("run") {
    doFirst {
        System.getProperties().forEach { k, v ->
            if (k != null && v != null) {
                systemProperties[k.toString()] = v
            }
        }
    }
}
