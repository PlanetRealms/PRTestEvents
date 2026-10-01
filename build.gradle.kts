import org.gradle.api.publish.PublishingExtension
import org.gradle.api.publish.maven.MavenPublication
import org.gradle.jvm.tasks.Jar

group = "com.planetrealms"

plugins {
    base
    id("com.planetrealms.java-conventions") version "1.2.1" apply false
    id("io.freefair.lombok") version "9.5.0" apply false
    id("com.gradleup.shadow") version "9.6.1" apply false
}

subprojects {
    group = rootProject.group

    apply(plugin = "com.planetrealms.java-conventions")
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
        add("api", "com.planetrealms:PRProtocol-all:0.1-SNAPSHOT")
    }

    configure<PublishingExtension> {
        publications {
            create<MavenPublication>("mavenJava") {
                artifactId = "${rootProject.name}-${project.name}"
                from(components["java"])
            }
        }
    }

    tasks.withType<Jar>().configureEach {
        archiveBaseName.set("${rootProject.name}-${project.name}")
    }
}

tasks.register<Copy>("collectJars") {
    dependsOn(subprojects.map { it.tasks.named("jar") })

    from(subprojects.map {
        it.tasks.named<Jar>("jar").flatMap { jar ->
            jar.archiveFile
        }
    })

    into(layout.buildDirectory.dir("output"))
}

tasks.named("build") {
    dependsOn(subprojects.map { it.tasks.named("build") })
    finalizedBy("collectJars")
}
