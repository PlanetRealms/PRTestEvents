import org.gradle.api.publish.PublishingExtension
import org.gradle.api.publish.maven.MavenPublication

group = "com.planetrealms"

plugins {
    id("io.freefair.lombok") version "9.5.0" apply false
}

subprojects {
    group = rootProject.group

    apply(plugin = "java-library")
    apply(plugin = "maven-publish")
    apply(plugin = "io.freefair.lombok")

    repositories {
        mavenCentral()
        mavenLocal()
    }

    dependencies {
        add("implementation", "org.jetbrains:annotations:26.1.0")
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