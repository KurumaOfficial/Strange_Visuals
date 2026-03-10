plugins {
    id("fabric-loom")
}

base {
    archivesName.set("holo_dev_gui")
}

dependencies {
    // Зависимость только от API — все core-сервисы доступны через HoloCoreAccessor
    implementation(project(":holo_api"))
    // Рендер-утилить (H-1: выделены из holo_api)
    implementation(project(":holo_rendering"))
}

loom {
    // Dev GUI не содержит mixins
}
