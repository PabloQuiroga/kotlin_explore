plugins {
    kotlin("jvm") version "2.4.10"
    alias(libs.plugins.detekt)
}

group = "org.siar"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
}

kotlin {
    jvmToolchain(21)
}

tasks.test {
    useJUnitPlatform()
}

detekt {
    buildUponDefaultConfig = true
    allRules = false
    config.setFrom("$projectDir/config/detekt/detekt.yml")
    baseline = file("$projectDir/config/detekt/baseline.xml")
}

tasks.register("installGitHooks", Copy::class.java) {
    group = "git hooks"
    description = "Installs Git hooks from the 'git-hooks' directory to .git/hooks"

    from(rootProject.projectDir.resolve("git-hooks"))
    into(rootProject.projectDir.resolve(".git/hooks"))

    // Ensure the copied files are executable
    doLast {
        rootProject.projectDir.resolve(".git/hooks").listFiles()?.forEach { file ->
            if (file.isFile) {
                file.setExecutable(true)
            }
        }
    }
}
