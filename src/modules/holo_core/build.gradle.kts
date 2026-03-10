plugins {
    id("fabric-loom")
}

base {
    archivesName.set("holo_core")
}

dependencies {
    // Зависимость от API
    implementation(project(":holo_api"))
    // Рендер-утилиты (H-1: выделены из holo_api)
    implementation(project(":holo_rendering"))
}

loom {
    // Core не содержит mixins (они в holo_hooks)
}

tasks.jar {
    manifest {
        attributes(
            "Implementation-Title" to "Holo Core",
            "Implementation-Version" to project.version
        )
    }
}
