plugins {
    id("fabric-loom")
}

base {
    archivesName.set("holo_hooks")
}

dependencies {
    // Core-сервисы получаются через HoloCoreAccessor из API;
    // concrete render/font утилиты подключаются отдельным модулем holo_rendering.
    implementation(project(":holo_api"))
    implementation(project(":holo_rendering"))
}
