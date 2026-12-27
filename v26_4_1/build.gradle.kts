plugins {
    id("buildlogic.java-conventions")
    id("io.papermc.paperweight.userdev")
}

java.toolchain.languageVersion = JavaLanguageVersion.of(25)

dependencies {
    api(project(":movecraft-api"))
    paperweight.paperDevBundle("26.4.1.build.+")
}

description = "Movecraft-v26_4_1"
paperweight.reobfArtifactConfiguration = io.papermc.paperweight.userdev.ReobfArtifactConfiguration.MOJANG_PRODUCTION
