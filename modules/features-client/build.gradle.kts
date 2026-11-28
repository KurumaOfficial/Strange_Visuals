plugins {
    id("kuruma.fabric-module")
}

kurumaModule {
    displayName.set("Kuruma Features: Client")
    description.set("Client-side features: input, language, style switching, theme and the others that belong to the client itself.")
}

dependencies {
    implementation(project(path = ":modules:api", configuration = "namedElements"))
}

loom {
    accessWidenerPath.set(file("src/main/resources/kuruma_features_client.accesswidener"))
}
