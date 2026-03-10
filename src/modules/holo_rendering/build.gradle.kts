plugins {
    id("fabric-loom")
}

base {
    archivesName.set("holo_rendering")
}

// Модуль рендеринга: конкретные рендер-утилиты (ShapeRenderer, FontRenderer, Fonts,
// ScissorStack, StringUtil).
// Выделен из holo_api (H-1), чтобы concrete rendering-код не жил рядом с контрактами.
// Java-код модуля самодостаточен, но Fabric metadata держит зависимость на holo_api,
// потому что round_rect shader-assets пока поставляются shared minecraft-namespace ресурсами от holo_api.

dependencies {
    // Только базовые зависимости (определены в root build.gradle.kts)
    // Нет зависимостей от других holo_* модулей
}

loom {
    // holo_rendering не содержит mixins
}

tasks.jar {
    manifest {
        attributes(mapOf(
            "Implementation-Title" to "Holo Rendering",
            "Implementation-Version" to project.version.toString()
        ))
    }
}
