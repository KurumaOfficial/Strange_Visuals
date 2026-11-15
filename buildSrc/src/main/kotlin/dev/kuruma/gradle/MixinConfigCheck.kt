package dev.kuruma.gradle

import com.google.gson.JsonArray
import com.google.gson.JsonObject
import com.google.gson.JsonParseException
import com.google.gson.JsonParser

/**
 * Checks that every mixin a `*.mixins.json` lists has a source file in the module.
 *
 * The compiler never reads mixin configurations, so a listed class that does not exist passes the
 * build and crashes the client at start (Docs/Fix/009). This makes it a build failure instead.
 */
object MixinConfigCheck {

    private val SECTIONS = listOf("mixins", "client", "server")

    /**
     * @param configs file name and text of each mixin configuration of the module
     * @param sourcePaths module-relative paths of the module's Java sources, `/`-separated
     * @return one message per problem; empty when every listed mixin exists
     */
    fun check(configs: List<Pair<String, String>>, sourcePaths: Set<String>): List<String> {
        val problems = mutableListOf<String>()
        for ((name, text) in configs) {
            val root = try {
                JsonParser.parseString(text) as? JsonObject
            } catch (e: JsonParseException) {
                null
            }
            if (root == null) {
                problems += "$name: not a JSON object"
                continue
            }
            val pkg = root.get("package")?.asString
            if (pkg.isNullOrBlank()) {
                problems += "$name: no 'package'"
                continue
            }
            for (section in SECTIONS) {
                val entries = root.get(section) as? JsonArray ?: continue
                for (entry in entries) {
                    val className = entry.asString
                    val file = "src/main/java/" + (pkg + "." + className).replace('.', '/') + ".java"
                    if (file !in sourcePaths) {
                        problems += "$name lists mixin '$className' but $file does not exist"
                    }
                }
            }
        }
        return problems
    }
}
