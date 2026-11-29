plugins {
    // this is necessary to avoid the plugins to be loaded multiple times
    // in each subproject's classloader
    alias(libs.plugins.androidApplication) apply false
    alias(libs.plugins.androidMultiplatformLibrary) apply false
    alias(libs.plugins.composeMultiplatform) apply false
    alias(libs.plugins.composeCompiler) apply false
    alias(libs.plugins.kotlinJvm) apply false
    alias(libs.plugins.kotlinMultiplatform) apply false
    alias(libs.plugins.mavenPublish) apply false
}

subprojects {
    if (name.startsWith("inspecto-")) {
        group = findProperty("INSPECTO_GROUP")?.toString() ?: "io.github.ugurbuga"
        version = findProperty("INSPECTO_VERSION")?.toString() ?: "1.0.0-alpha21"

        plugins.withId("com.vanniktech.maven.publish") {
            configure<com.vanniktech.maven.publish.MavenPublishBaseExtension> {
                coordinates(
                    rootProject.property("INSPECTO_GROUP") as String,
                    name,
                    rootProject.property("INSPECTO_VERSION") as String
                )
                pom {
                    name.set(project.name)
                    description.set("Kotlin Multiplatform Network Inspection Library - ${project.name}")
                    url.set("https://github.com/ugurbuga/inspecto")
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
                        connection.set("scm:git:github.com/ugurbuga/inspecto.git")
                        developerConnection.set("scm:git:ssh://github.com/ugurbuga/inspecto.git")
                        url.set("https://github.com/ugurbuga/inspecto")
                    }
                }
            }
        }
    }
}
