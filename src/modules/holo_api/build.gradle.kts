plugins {
    id("fabric-loom")
}

base {
    archivesName.set("holo_api")
}

// API модуль не имеет зависимостей от других модулей проекта.
// Здесь живут публичные контракты, DTO и default-реализации settings,
// которыми feature-модули пользуются без зависимости на runtime-слой.

loom {
    // API не содержит mixins
}

dependencies {
    // Только базовые зависимости (определены в root build.gradle.kts)
}

tasks.jar {
    manifest {
        attributes(mapOf(
            "Implementation-Title" to "Holo API",
            "Implementation-Version" to project.version.toString(),
            "Holo-API-Version" to (project.findProperty("api_version")?.toString() ?: project.version.toString())
        ))
    }
}
