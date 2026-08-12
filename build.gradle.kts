import com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar
import org.gradle.api.publish.PublishingExtension
import org.gradle.api.publish.maven.MavenPublication

group = "com.planetrealms"

plugins {
    id("io.freefair.lombok") version "9.5.0" apply false
    id("com.gradleup.shadow") version "9.6.1" apply false
}

subprojects {
    group = rootProject.group

    apply(plugin = "java-library")
    apply(plugin = "maven-publish")
    apply(plugin = "io.freefair.lombok")
    apply(plugin = "com.gradleup.shadow")

    repositories {
        mavenCentral()
        mavenLocal()
    }

    dependencies {
        add("implementation", "org.jetbrains:annotations:26.1.0")
        add("api", "com.planetrealms:PREvents:0.1-SNAPSHOT")
        add("api", "com.planetrealms:PRProtocol-shadow:0.1-SNAPSHOT")
    }

    // Configure shadow JAR
    tasks.withType<ShadowJar>().configureEach {
        archiveClassifier.set("")

        // Merge service files to avoid duplicates
        mergeServiceFiles()
    }

    // Publish only the shadow jar as the artifact
    configure<PublishingExtension> {
        publications {
            create<MavenPublication>("mavenJava") {
                artifactId = "PRTestEvents-${project.name}"
                from(components["java"])
            }
        }
    }
}
