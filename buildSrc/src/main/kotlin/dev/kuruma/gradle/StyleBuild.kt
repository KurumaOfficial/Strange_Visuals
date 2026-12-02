package dev.kuruma.gradle

import com.google.gson.GsonBuilder
import com.google.gson.JsonArray
import com.google.gson.JsonObject
import com.google.gson.JsonParseException
import com.google.gson.JsonParser
import java.security.MessageDigest

/** The three places a style is chosen: the click menu, the HUD layout and the start screens. */
enum class StyleSurface(val key: String, val kind: ModuleKind, val gradleProperty: String) {
    GUI("gui", ModuleKind.GUI_STYLE, "kuruma_gui_styles"),
    HUD("hud", ModuleKind.HUD_STYLE, "kuruma_hud_styles"),
    START("start", ModuleKind.MENU_STYLE, "kuruma_start_styles");

    companion object {
        fun of(kind: ModuleKind): StyleSurface? = entries.firstOrNull { it.kind == kind }
    }
}

/**
 * Which styles a build offers (ADR-0365). A surface without tokens offers every style it has; a
 * surface with tokens offers the styles whose id is a token or a layout of one (`style2` covers
 * `style2` and `style2_new`, `style2_new` alone covers only that one). The order of the tokens
 * is the order of preference: the first installed style of the list is the default.
 *
 * The same selection decides which modules go into the bundle, is packed into the core as
 * `build_styles.json` and has its [hash] in the root `fabric.mod.json`, so the runtime and the
 * gates read one fact.
 */
class StyleSelection private constructor(private val tokens: Map<StyleSurface, List<String>>) {

    val restricted: Boolean get() = tokens.isNotEmpty()

    /** The tokens of [surface]; `null` when every style of the surface is offered. */
    fun tokens(surface: StyleSurface): List<String>? = tokens[surface]

    fun allows(surface: StyleSurface, id: String): Boolean =
        tokens[surface]?.any { matches(it, id) } ?: true

    /** A style module stays when it registers a style its surface allows; other modules always stay. */
    fun keeps(module: ModuleSpec): Boolean {
        val surface = StyleSurface.of(module.kind) ?: return true
        return module.styles.any { allows(surface, it) }
    }

    /** The text that is hashed; identical to what `dev.kuruma.core.style.BuildStyles` builds at runtime. */
    fun canonical(): String = buildString {
        append(HEADER).append('\n')
        for (surface in StyleSurface.entries) {
            append(surface.key).append('=').append(tokens[surface]?.joinToString(",") ?: "*").append('\n')
        }
    }

    fun hash(): String = sha256(canonical())

    /** The content of `build_styles.json`. */
    fun json(): String {
        val root = JsonObject()
        root.addProperty("version", VERSION)
        for (surface in StyleSurface.entries) {
            val list = tokens[surface] ?: continue
            root.add(surface.key, JsonArray().also { array -> list.forEach { array.add(it) } })
        }
        root.addProperty("hash", hash())
        return GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create().toJson(root) + "\n"
    }

    override fun toString(): String =
        if (!restricted) "all styles" else StyleSurface.entries.joinToString("; ") { "${it.key}=${tokens[it]?.joinToString(",") ?: "*"}" }

    companion object {
        const val VERSION = 1
        const val HEADER = "kuruma-styles/1"
        const val RESOURCE = "dev/kuruma/core/style/build_styles.json"
        /** The root metadata key whose object holds the hash. */
        const val METADATA_KEY = "kuruma:styles"
        private val TOKEN = Regex("[a-z][a-z0-9_]*")

        val ALL = StyleSelection(emptyMap())

        fun matches(token: String, id: String): Boolean = id == token || id.startsWith(token + "_")

        fun sha256(text: String): String =
            MessageDigest.getInstance("SHA-256").digest(text.toByteArray(Charsets.UTF_8)).joinToString("") { "%02x".format(it) }

        /** A list as written on the command line: ids separated by commas or blanks; blank means "all". */
        fun parseList(text: String?): List<String>? {
            val items = text.orEmpty().split(',', ' ', '\t', '\n').map { it.trim() }.filter { it.isNotEmpty() }.distinct()
            return items.ifEmpty { null }
        }

        /**
         * The selection of the Gradle properties: [gui], [hud] and [start] list the styles of each
         * surface; [both] is the shorthand for the GUI and the HUD lists that are not given. A start
         * list that is not given follows the GUI list. Unknown ids fail the build.
         */
        fun fromProperties(gui: String?, hud: String?, start: String?, both: String?, catalog: ModuleCatalog): StyleSelection {
            val guiTokens = parseList(gui) ?: parseList(both)
            val hudTokens = parseList(hud) ?: parseList(both)
            val explicitStart = parseList(start)
            val startTokens = explicitStart ?: guiTokens
            val result = mutableMapOf<StyleSurface, List<String>>()
            guiTokens?.let { result[StyleSurface.GUI] = it }
            hudTokens?.let { result[StyleSurface.HUD] = it }
            startTokens?.let { result[StyleSurface.START] = it }
            for ((surface, list) in result) {
                val bad = list.filterNot { TOKEN.matches(it) }
                require(bad.isEmpty()) { "${surface.gradleProperty}: '${bad.joinToString()}' is not a style id such as style6" }
            }
            val selection = StyleSelection(result)
            val derivedStart = explicitStart == null
            for ((surface, list) in result) {
                if (surface == StyleSurface.START && derivedStart) continue
                val known = catalog.modules.filter { StyleSurface.of(it.kind) == surface }.flatMap { it.styles }
                val unknown = list.filter { token -> known.none { matches(token, it) } }
                require(unknown.isEmpty()) {
                    "${surface.gradleProperty} names styles this project does not have: ${unknown.joinToString()}; known: ${known.sorted().joinToString()}"
                }
            }
            return selection
        }

        /** Reads `build_styles.json`; the result is checked against its own hash by the caller. */
        fun parseJson(text: String): ParsedResource {
            val root = try {
                JsonParser.parseString(text)
            } catch (e: JsonParseException) {
                throw IllegalArgumentException("build_styles.json is not valid JSON: ${e.message}", e)
            }
            require(root.isJsonObject) { "build_styles.json must be a JSON object" }
            val obj = root.asJsonObject
            val lists = StyleSurface.entries.mapNotNull { surface ->
                val array = obj.get(surface.key) ?: return@mapNotNull null
                require(array.isJsonArray) { "build_styles.json: '${surface.key}' must be an array" }
                surface to array.asJsonArray.map { it.asString }
            }.toMap()
            val hash = obj.get("hash")?.takeIf { it.isJsonPrimitive }?.asString
            return ParsedResource(StyleSelection(lists), hash)
        }
    }

    class ParsedResource(val selection: StyleSelection, val hash: String?) {
        val consistent: Boolean get() = hash == selection.hash()
    }
}
