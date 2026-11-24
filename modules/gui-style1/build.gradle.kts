plugins {
    id("kuruma.fabric-module")
}

kurumaModule {
    displayName.set("Kuruma GUI: Style 1")
    description.set("Click-menu style 1: the dark card menu.")
}

dependencies {
    implementation(project(path = ":modules:api", configuration = "namedElements"))
    implementation(project(path = ":modules:render", configuration = "namedElements"))
}
