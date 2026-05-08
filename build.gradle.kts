version = "v2.0.0"
group = "land.chipmunk.parker2991.skibot"
description = "a minecraft java client bot for the server kaboom.pw"

plugins {
  id("com.gradleup.shadow") version "9.2.2"
  kotlin("jvm") version "2.3.21"
  application
}

kotlin {
  jvmToolchain(25)
}

repositories {
  mavenCentral()

  maven("https://repo.opencollab.dev/maven-releases/")

  maven("https://repo.opencollab.dev/maven-snapshots/")

  maven("https://jitpack.io/")

  maven("https://repo.opencollab.dev/main/")

  maven("https://maven.maxhenkel.de/repository/public/")
}

dependencies {
  implementation("org.geysermc.mcprotocollib:protocol:1.21.11-SNAPSHOT")

  implementation("org.yaml:snakeyaml:2.2")

  implementation("net.kyori:adventure-text-serializer-ansi:4.26.1")

  implementation("net.kyori:adventure-text-serializer-plain:4.26.1")

  implementation("net.kyori:adventure-text-serializer-legacy:4.26.1")

  implementation("net.kyori:adventure-text-serializer-gson:4.26.1")

  implementation("org.jline:jline:4.0.15:jdk11")

  implementation("com.varabyte.kotter:kotter:1.3.0")
}


application {
  mainClass.set("land.chipmunk.parker2991.skibot.Main")
}
