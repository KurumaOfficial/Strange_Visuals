plugins {
    id("fabric-loom")
}

base {
    archivesName.set("holo_features_part_2")
}

dependencies {
    implementation(project(":holo_api"))
    // Рендер-утилиты (H-1: выделены из holo_api)
    implementation(project(":holo_rendering"))
}
