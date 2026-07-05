import org.gradle.api.publish.PublishingExtension
import org.gradle.api.publish.maven.MavenPublication

group = "com.planetrealms"

plugins {
    id("io.freefair.lombok") version "8.14" apply false
}

subprojects {
    group = rootProject.group
    version = "0.1-SNAPSHOT"

    apply(plugin = "java-library")
    apply(plugin = "maven-publish")
    apply(plugin = "io.freefair.lombok")

    repositories {
        mavenCentral()
        mavenLocal()
    }

    dependencies {
        add("implementation", "org.jetbrains:annotations:26.0.2")
        add("api", "com.planetrealms:PREvents:0.1-SNAPSHOT")
    }

    configure<PublishingExtension> {
        publications {
            create<MavenPublication>("mavenJava") {
                artifactId = "PRTestEvents-${project.name}"
                from(components["java"])
            }
        }
    }
}