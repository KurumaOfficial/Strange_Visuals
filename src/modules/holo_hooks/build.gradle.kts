plugins {
    id("fabric-loom")
}

base {
    archivesName.set("holo_hooks")
}

dependencies {
    // Зависимость ТОЛЬКО от API — все core-сервисы доступны через HoloCoreAccessor
    implementation(project(":holo_api"))    // Рендер-утилиты (H-1: выделены из holo_api)
    implementation(project(":holo_rendering"))
}
