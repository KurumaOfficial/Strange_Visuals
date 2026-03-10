plugins {
    id("fabric-loom")
}

base {
    archivesName.set("holo_features_part_3")
}

dependencies {
    implementation(project(":holo_api"))
    implementation(project(":holo_rendering"))
}
