plugins {
    id("fabric-loom") apply false
    id("maven-publish")
}

// ═══════════════════════════════════════════════════════════════════════════════
// ОБЩАЯ КОНФИГУРАЦИЯ ДЛЯ ВСЕХ ПОДПРОЕКТОВ
// ═══════════════════════════════════════════════════════════════════════════════

allprojects {
    group = property("maven_group") as String
    version = property("mod_version") as String
}

subprojects {
    apply(plugin = "fabric-loom")
    apply(plugin = "maven-publish")

    repositories {
        mavenCentral()
        maven("https://maven.fabricmc.net/")
    }

    // Java 21
    extensions.configure<JavaPluginExtension> {
        toolchain {
            languageVersion.set(JavaLanguageVersion.of(21))
        }
        withSourcesJar()
    }

    tasks.withType<JavaCompile>().configureEach {
        options.encoding = "UTF-8"
        options.release.set(21)
        options.compilerArgs.addAll(listOf(
            "-Xlint:all",
            "-Xlint:-processing",
            "-Xlint:-serial"
        ))
    }

    tasks.withType<ProcessResources>().configureEach {
        val props = mapOf(
            "version" to project.version,
            "minecraft_version" to project.property("minecraft_version"),
            "loader_version" to project.property("loader_version"),
            "api_version" to (project.findProperty("api_version") ?: project.version)
        )
        inputs.properties(props)
        filesMatching("fabric.mod.json") {
            expand(props)
        }
    }

    // Общие зависимости для всех модулей
    dependencies {
        val minecraft_version: String by project
        val yarn_mappings: String by project
        val loader_version: String by project
        val fabric_version: String by project

        "minecraft"("com.mojang:minecraft:$minecraft_version")
        "mappings"("net.fabricmc:yarn:$yarn_mappings:v2")
        "modImplementation"("net.fabricmc:fabric-loader:$loader_version")
        "modImplementation"("net.fabricmc.fabric-api:fabric-api:$fabric_version")

        // Annotations
        "compileOnly"("org.jetbrains:annotations:26.0.1")
    }
}

// ═══════════════════════════════════════════════════════════════════════════════
// ЗАДАЧА СБОРКИ ВСЕХ JAR В ОДНУ ПАПКУ
// ═══════════════════════════════════════════════════════════════════════════════

tasks.register<Copy>("collectJars") {
    description = "Собирает все remapped JAR модулей в BuildREADY/mods"
    group = "build"

    dependsOn(subprojects.map { it.tasks.named("remapJar") })

    doFirst {
        delete("${rootDir}/BuildREADY/mods")
    }

    from(subprojects.map { "${it.layout.buildDirectory.get().asFile}/libs" }) {
        // Только финальные remapped jar'ы (имя модуля + версия)
        include("*.jar")
        // Исключаем служебные артефакты
        exclude("*-sources.jar")
        exclude("*-dev.jar")
        exclude("*-dev-shadow.jar")
    }
    into("${rootDir}/BuildREADY/mods")

    doLast {
        println("═══════════════════════════════════════════════════════════════")
        println(" ✅ JAR файлы собраны в: ${rootDir}/BuildREADY/mods")
        println("═══════════════════════════════════════════════════════════════")
        // Выводим список скопированных файлов
        fileTree("${rootDir}/BuildREADY/mods").files.forEach {
            println("    → ${it.name}")
        }
        println("═══════════════════════════════════════════════════════════════")
    }
}

// ═══════════════════════════════════════════════════════════════════════════════
// АВТОМАТИЧЕСКИЙ СБОР JAR ПРИ СБОРКЕ
// ═══════════════════════════════════════════════════════════════════════════════

// Корневая задача build, которая собирает все подпроекты и копирует JAR
tasks.register("build") {
    description = "Собирает все модули и копирует JAR в BuildREADY/mods"
    group = "build"

    dependsOn(subprojects.map { it.tasks.named("build") })
    finalizedBy(tasks.named("collectJars"))
}

// Дополнительный алиас для полной сборки
tasks.register("buildAll") {
    description = "Алиас для build — собирает все модули и копирует JAR в BuildREADY/mods"
    group = "build"

    dependsOn(tasks.named("build"))
}
