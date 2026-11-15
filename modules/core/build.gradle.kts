plugins {
    id("kuruma.fabric-module")
}

kurumaModule {
    displayName.set("Kuruma Core")
    description.set("Runtime implementations of the Kuruma API contracts.")
}

dependencies {
    api(project(path = ":modules:api", configuration = "namedElements"))
    implementation(project(path = ":modules:render", configuration = "namedElements"))
}
