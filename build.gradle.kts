plugins {
    // this is necessary to avoid the plugins to be loaded multiple times
    // in each subproject's classloader
    alias(libs.plugins.androidApplication) apply false
    alias(libs.plugins.androidMultiplatformLibrary) apply false
    alias(libs.plugins.composeMultiplatform) apply false
    alias(libs.plugins.composeCompiler) apply false
    alias(libs.plugins.kotlinJvm) apply false
    alias(libs.plugins.kotlinMultiplatform) apply false
    alias(libs.plugins.ksp) apply false
    alias(libs.plugins.mavenPublish) apply false
}

subprojects {
    if (name.startsWith("previo-")) {
        group = findProperty("PREVIO_GROUP")?.toString() ?: "io.github.ugurbuga"
        version = findProperty("PREVIO_VERSION")?.toString() ?: "1.0.0-alpha17"

        plugins.withId("com.vanniktech.maven.publish") {
            configure<com.vanniktech.maven.publish.MavenPublishBaseExtension> {
                coordinates(
                    rootProject.property("PREVIO_GROUP") as String,
                    name,
                    rootProject.property("PREVIO_VERSION") as String
                )

                pom {
                    name.set(project.name)
                    description.set("Automated Runtime Preview Explorer for Compose Multiplatform")
                    url.set("https://github.com/ugurbuga/previo")
                    licenses {
                        license {
                            name.set("The Apache Software License, Version 2.0")
                            url.set("http://www.apache.org/licenses/LICENSE-2.0.txt")
                        }
                    }
                    developers {
                        developer {
                            id.set("ugurbuga")
                            name.set("Uğur Buğa")
                            email.set("ugurbuga00@gmail.com")
                        }
                    }
                    scm {
                        connection.set("scm:git:github.com/ugurbuga/previo.git")
                        developerConnection.set("scm:git:ssh://github.com/ugurbuga/previo.git")
                        url.set("https://github.com/ugurbuga/previo")
                    }
                }
            }
        }

        plugins.withId("maven-publish") {
            configure<org.gradle.api.publish.PublishingExtension> {
                repositories {
                    maven {
                        name = "GitHubPackages"
                        url = uri("https://maven.pkg.github.com/ugurbuga/previo")
                        credentials {
                            username = findProperty("gpr.user") as String? ?: System.getenv("GITHUB_ACTOR")
                            password = findProperty("gpr.key") as String? ?: System.getenv("GITHUB_TOKEN")
                        }
                    }
                }
            }
        }
    }
}
