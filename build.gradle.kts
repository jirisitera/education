plugins {
    id("java")
    id("com.gradleup.shadow") version "9.4.0"
    id("xyz.jpenilla.run-paper") version "3.0.2"
}
group = "com.japicraft"
version = "1.0.0"
repositories {
    mavenCentral()
    maven {url = uri("https://repo.papermc.io/repository/maven-public/")}
}
dependencies {
    compileOnly("io.papermc.paper:paper-api:1.21.11-R0.1-SNAPSHOT")
}
java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(25))
}
tasks {
    shadowJar {
        archiveBaseName = "education"
        archiveClassifier = ""
        archiveVersion = ""
        manifest {
            attributes["paperweight-mappings-namespace"] = "mojang"
        }
    }
    runServer {
        minecraftVersion("1.21.11")
        downloadPlugins {
        }
    }
}
