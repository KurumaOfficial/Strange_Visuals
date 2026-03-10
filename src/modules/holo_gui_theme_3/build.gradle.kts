plugins {
    id("fabric-loom")
}

base {
    archivesName.set("holo_gui_theme_3")
}

dependencies {
    implementation(project(":holo_api"))
    implementation(project(":holo_rendering"))
}
