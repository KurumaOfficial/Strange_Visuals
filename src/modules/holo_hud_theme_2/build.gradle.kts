plugins {
    id("fabric-loom")
}

base {
    archivesName.set("holo_hud_theme_2")
}

dependencies {
    implementation(project(":holo_api"))
    implementation(project(":holo_rendering"))
}
