plugins {
    id("kuruma.fabric-module")
}

kurumaModule {
    displayName.set("Kuruma Features: HUD")
    description.set("HUD features: the data of every HUD element. Styles draw them; these features never do.")
}

dependencies {
    implementation(project(path = ":modules:api", configuration = "namedElements"))
}

loom {
    accessWidenerPath.set(file("src/main/resources/kuruma_features_hud.accesswidener"))
}

// The roles the player badge knows (ADR-0239) are fixed when the mod is built: the file named by
// the kuruma_roles_file property (roles/roles.json by default) is checked to be a JSON object and
// packed as assets/kuruma/roles.json. A missing file means an empty directory.
val rolesFile = providers.gradleProperty("kuruma_roles_file").orElse("roles/roles.json")
val rolesOutput = layout.buildDirectory.dir("generated/roles")

val generateRoles = tasks.register("generateRoles") {
    val source = rolesFile.map { rootProject.layout.projectDirectory.file(it).asFile }
    inputs.property("rolesFile", rolesFile)
    inputs.files(source).optional().withPropertyName("rolesContent")
    outputs.dir(rolesOutput)
    doLast {
        val file = source.get()
        val text = if (file.isFile) file.readText(Charsets.UTF_8) else """{"version": 1, "roles": [], "players": []}"""
        val parsed = try {
            groovy.json.JsonSlurper().parseText(text)
        } catch (failure: Exception) {
            throw GradleException("The roles file ${file.path} is not valid JSON: ${failure.message}")
        }
        if (parsed !is Map<*, *>) {
            throw GradleException("The roles file ${file.path} must hold one JSON object")
        }
        val target = rolesOutput.get().file("assets/kuruma/roles.json").asFile
        target.parentFile.mkdirs()
        target.writeText(groovy.json.JsonOutput.prettyPrint(groovy.json.JsonOutput.toJson(parsed)) + "\n", Charsets.UTF_8)
    }
}

sourceSets.named("main") {
    resources.srcDir(generateRoles.map { rolesOutput.get() })
}
