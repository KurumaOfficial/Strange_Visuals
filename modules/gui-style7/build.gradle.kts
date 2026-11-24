plugins {
    id("kuruma.fabric-module")
}

kurumaModule {
    displayName.set("Kuruma GUI: Style 7")
    description.set("Click-menu style 7: a window with a sidebar of pages and module cards in two columns.")
}

dependencies {
    implementation(project(path = ":modules:api", configuration = "namedElements"))
    implementation(project(path = ":modules:render", configuration = "namedElements"))
}
