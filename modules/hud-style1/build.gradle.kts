plugins {
    id("kuruma.fabric-module")
}

kurumaModule {
    displayName.set("Kuruma HUD: Styles 1, 5, 6, 7")
    description.set("HUD layouts 1, 5, 6 and 7 built on the shared card renderers of style 1.")
}

dependencies {
    implementation(project(path = ":modules:api", configuration = "namedElements"))
    implementation(project(path = ":modules:render", configuration = "namedElements"))
}
