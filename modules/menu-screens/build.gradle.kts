plugins {
    id("kuruma.fabric-module")
}

kurumaModule {
    displayName.set("Kuruma Start Screens")
    description.set("Main menus, pause menus and leave prompts in the client's styles, with moving GIF backgrounds.")
}

dependencies {
    implementation(project(path = ":modules:api", configuration = "namedElements"))
    implementation(project(path = ":modules:render", configuration = "namedElements"))
}
