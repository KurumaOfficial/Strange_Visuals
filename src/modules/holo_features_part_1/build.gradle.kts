plugins {
    id("fabric-loom")
}

base {
    archivesName.set("holo_features_part_1")
}

dependencies {
    // Зависимость от API и render-утилит (модульная архитектура!)
    implementation(project(":holo_api"))
    // Рендер-утилиты (H-1: выделены из holo_api)
    implementation(project(":holo_rendering"))
}
