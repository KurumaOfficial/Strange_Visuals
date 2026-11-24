plugins {
    id("kuruma.fabric-module")
}

kurumaModule {
    displayName.set("Kuruma GUI: Rain")
    description.set("Rain Visuals' click menu: a window with a sidebar of pages and module cards in two columns.")
}

dependencies {
    implementation(project(path = ":modules:api", configuration = "namedElements"))
    implementation(project(path = ":modules:render", configuration = "namedElements"))
}
