package dev.kuruma.gradle

import com.google.gson.JsonElement
import com.google.gson.JsonObject
import com.google.gson.JsonParseException
import com.google.gson.JsonParser
import java.io.File
import javax.lang.model.SourceVersion

/**
 * The role a module plays in the dependency law. The kind, not a per-module flag, decides whether a
 * module is required, whether it ships only in the debug bundle, and what it may depend on.
 */
enum class ModuleKind(val jsonName: String, val required: Boolean, val debugOnly: Boolean) {
    API("api", required = true, debugOnly = false),
    RENDER("render", required = true, debugOnly = false),
    CORE("core", required = true, debugOnly = false),
    HOOKS("hooks", required = true, debugOnly = false),
    FEATURES("features", required = false, debugOnly = false),
    GUI_STYLE("gui-style", required = false, debugOnly = false),
    HUD_STYLE("hud-style", required = false, debugOnly = false),
    MENU_STYLE("menu-style", required = false, debugOnly = false),
    DEVTOOLS("devtools", required = false, debugOnly = true);

    /** Kinds a module of this kind may compile against (Gradle dependency + imports). */
    val compileTargets: Set<ModuleKind>
        get() = when (this) {
            API -> emptySet()
            RENDER -> setOf(API)
            CORE, HOOKS, FEATURES, GUI_STYLE, HUD_STYLE, MENU_STYLE -> setOf(API, RENDER)
            DEVTOOLS -> entries.filterNot { it == DEVTOOLS }.toSet()
        }

    /** Kinds a module of this kind may require at runtime without importing them. */
    val runtimeOnlyTargets: Set<ModuleKind>
        get() = when (this) {
            HOOKS, GUI_STYLE, HUD_STYLE, MENU_STYLE -> setOf(CORE)
            else -> emptySet()
        }

    /** Infrastructure kinds exist at most once; content kinds may have any number of modules. */
    val singleton: Boolean
        get() = required || debugOnly

    companion object {
        fun fromJson(name: String): ModuleKind =
            entries.firstOrNull { it.jsonName == name }
                ?: throw IllegalArgumentException(
                    "unknown module kind '$name'; expected one of ${entries.joinToString { it.jsonName }}"
                )
    }
}

/**
 * One entry of `modules.json`. Everything else about a module is derived from its name, except the
 * ids of the styles a style module registers ([styles], ADR-0365): a build that allows only some
 * styles drops the modules none of whose styles it allows.
 */
data class ModuleSpec(val name: String, val kind: ModuleKind, val styles: List<String> = emptyList()) {
    val projectPath: String get() = ":modules:$name"
    val modId: String get() = "kuruma_" + name.replace('-', '_')
    val packageRoot: String get() = "dev.kuruma." + name.replace('-', '.')
    val archiveBaseName: String get() = "kuruma-$name"

    fun jarFileName(version: String): String = "$archiveBaseName-$version.jar"
}

/** Validated view of `modules.json`, the single source of truth for the module set. */
class ModuleCatalog private constructor(val modules: List<ModuleSpec>) {

    fun byName(name: String): ModuleSpec? = modules.firstOrNull { it.name == name }

    fun byProjectPath(path: String): ModuleSpec? = modules.firstOrNull { it.projectPath == path }

    fun byModId(modId: String): ModuleSpec? = modules.firstOrNull { it.modId == modId }

    /** The module owning [qualifiedName], or null when the name is outside every module. */
    fun ownerOf(qualifiedName: String): ModuleSpec? =
        modules.firstOrNull { qualifiedName == it.packageRoot || qualifiedName.startsWith(it.packageRoot + ".") }

    /**
     * Applies the `-Pmodules=a,b,c` selection. A blank selection keeps every module. Required
     * modules can never be dropped; unknown names fail instead of being ignored.
     */
    fun select(selection: String?): List<ModuleSpec> {
        if (selection.isNullOrBlank()) return modules
        val requested = selection.split(',').map { it.trim() }.filter { it.isNotEmpty() }
        val unknown = requested.filter { byName(it) == null }
        require(unknown.isEmpty()) { "-Pmodules names unknown modules: ${unknown.joinToString()}" }
        val dropped = modules.filter { it.kind.required && it.name !in requested }
        require(dropped.isEmpty()) {
            "-Pmodules cannot remove required modules: ${dropped.joinToString { it.name }}"
        }
        return modules.filter { it.name in requested }
    }

    companion object {
        const val SCHEMA_VERSION = 1
        private val NAME = Regex("[a-z][a-z0-9]*(-[a-z][a-z0-9]*)*")
        private val ROOT_KEYS = setOf("schemaVersion", "modules")
        private val MODULE_KEYS = setOf("name", "kind", "styles")
        /** The id of a style: the number, then an optional layout suffix (`style2_new`). */
        val STYLE_ID = Regex("style[0-9]+(_[a-z][a-z0-9]*)*")

        fun load(file: File): ModuleCatalog {
            require(file.isFile) { "module catalog not found: $file" }
            return parse(file.readText(Charsets.UTF_8))
        }

        fun parse(json: String): ModuleCatalog {
            val root = try {
                JsonParser.parseString(json)
            } catch (e: JsonParseException) {
                throw IllegalArgumentException("modules.json is not valid JSON: ${e.message}", e)
            }
            require(root.isJsonObject) { "modules.json must be a JSON object" }
            val rootObject = root.asJsonObject
            rejectUnknownKeys(rootObject, ROOT_KEYS, "modules.json")
            val schemaVersion = rootObject.get("schemaVersion")
            require(schemaVersion != null && schemaVersion.isInt() && schemaVersion.asInt == SCHEMA_VERSION) {
                "modules.json schemaVersion must be $SCHEMA_VERSION"
            }
            val entries = rootObject.get("modules")
            require(entries != null && entries.isJsonArray) { "modules.json needs a 'modules' array" }
            val modules = entries.asJsonArray.mapIndexed { index, element -> parseModule(element, index) }
            validate(modules)
            return ModuleCatalog(modules)
        }

        private fun parseModule(element: JsonElement, index: Int): ModuleSpec {
            val where = "modules[$index]"
            require(element.isJsonObject) { "$where must be an object" }
            val entry = element.asJsonObject
            rejectUnknownKeys(entry, MODULE_KEYS, where)
            val name = requireString(entry, "name", where)
            require(NAME.matches(name)) {
                "$where: name '$name' must be lowercase words separated by '-', each starting with a letter"
            }
            val kind = ModuleKind.fromJson(requireString(entry, "kind", where))
            val spec = ModuleSpec(name, kind, parseStyles(entry, kind, where))
            require(SourceVersion.isName(spec.packageRoot)) {
                "$where: name '$name' does not map to a legal Java package (${spec.packageRoot})"
            }
            return spec
        }

        private fun parseStyles(entry: JsonObject, kind: ModuleKind, where: String): List<String> {
            val element = entry.get("styles") ?: run {
                require(StyleSurface.of(kind) == null) { "$where: a ${kind.jsonName} module must list the ids of its 'styles'" }
                return emptyList()
            }
            require(StyleSurface.of(kind) != null) { "$where: only style modules have 'styles', not kind ${kind.jsonName}" }
            require(element.isJsonArray && element.asJsonArray.size() > 0) { "$where: 'styles' must be a non-empty array" }
            val ids = element.asJsonArray.map { item ->
                require(item.isJsonPrimitive && item.asJsonPrimitive.isString) { "$where: 'styles' holds strings only" }
                item.asString.also { require(STYLE_ID.matches(it)) { "$where: style id '$it' must look like style2 or style2_new" } }
            }
            require(ids.toSet().size == ids.size) { "$where: 'styles' lists an id twice" }
            return ids
        }

        private fun validate(modules: List<ModuleSpec>) {
            val duplicateNames = modules.groupBy { it.name }.filterValues { it.size > 1 }.keys
            require(duplicateNames.isEmpty()) { "duplicate module names: ${duplicateNames.joinToString()}" }
            val duplicateIds = modules.groupBy { it.modId }.filterValues { it.size > 1 }.keys
            require(duplicateIds.isEmpty()) { "module names collide on mod id: ${duplicateIds.joinToString()}" }
            modules.filter { it.kind.singleton }.groupBy { it.kind }.filterValues { it.size > 1 }.forEach { (kind, specs) ->
                throw IllegalArgumentException(
                    "kind '${kind.jsonName}' allows one module, found: ${specs.joinToString { it.name }}"
                )
            }
            for (surface in StyleSurface.entries) {
                modules.filter { StyleSurface.of(it.kind) == surface }.flatMap { module -> module.styles.map { it to module.name } }
                    .groupBy({ it.first }, { it.second }).filterValues { it.size > 1 }.forEach { (id, owners) ->
                        throw IllegalArgumentException("${surface.key} style '$id' is registered by ${owners.joinToString()}")
                    }
            }
            for (outer in modules) {
                val nested = modules.firstOrNull { it !== outer && it.packageRoot.startsWith(outer.packageRoot + ".") }
                require(nested == null) {
                    "package ${nested?.packageRoot} of '${nested?.name}' is nested in package ${outer.packageRoot} of '${outer.name}'"
                }
            }
        }

        private fun rejectUnknownKeys(obj: JsonObject, allowed: Set<String>, where: String) {
            val unknown = obj.keySet() - allowed
            require(unknown.isEmpty()) { "$where has unknown keys: ${unknown.joinToString()}" }
        }

        private fun requireString(obj: JsonObject, key: String, where: String): String {
            val value = obj.get(key)
            require(value != null && value.isJsonPrimitive && value.asJsonPrimitive.isString) {
                "$where needs a string '$key'"
            }
            return value.asString
        }

        private fun JsonElement.isInt(): Boolean =
            isJsonPrimitive && asJsonPrimitive.isNumber && asString.toIntOrNull() != null
    }
}
