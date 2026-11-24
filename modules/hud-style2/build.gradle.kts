plugins {
    id("kuruma.fabric-module")
}

kurumaModule {
    displayName.set("Kuruma HUD: Styles 2, 8")
    description.set("HUD layouts of style 2 and the two layouts of style 8.")
}

dependencies {
    implementation(project(path = ":modules:api", configuration = "namedElements"))
    implementation(project(path = ":modules:render", configuration = "namedElements"))
}
