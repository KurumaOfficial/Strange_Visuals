package dev.kuruma.gradle

import com.google.gson.JsonObject
import com.google.gson.JsonParseException
import com.google.gson.JsonParser

/** The subset of `fabric.mod.json` the build gates reason about. */
data class FabricModMetadata(
    val id: String?,
    val environment: String?,
    val license: String?,
    val depends: Set<String>,
    val nestedJars: List<String>,
    val mixinConfigs: List<String>,
    /** The hash of the style selection in `custom."kuruma:styles"` (ADR-0366); null when absent. */
    val stylesHash: String? = null,
) {
    companion object {
        /** Parses [json]; a malformed document is reported through [IllegalArgumentException]. */
        fun parse(json: String): FabricModMetadata {
            val root = try {
                JsonParser.parseString(json)
            } catch (e: JsonParseException) {
                throw IllegalArgumentException("fabric.mod.json is not valid JSON: ${e.message}", e)
            }
            require(root.isJsonObject) { "fabric.mod.json must be a JSON object" }
            val obj = root.asJsonObject
            return FabricModMetadata(
                id = obj.string("id"),
                environment = obj.string("environment"),
                license = obj.string("license"),
                depends = obj.get("depends")?.takeIf { it.isJsonObject }?.asJsonObject?.keySet().orEmpty(),
                nestedJars = obj.entries("jars") { it.string("file") },
                mixinConfigs = obj.entries("mixins") { it.string("config") },
                stylesHash = obj.get("custom")?.takeIf { it.isJsonObject }?.asJsonObject
                    ?.get(StyleSelection.METADATA_KEY)?.takeIf { it.isJsonObject }?.asJsonObject?.string("hash"),
            )
        }

        private fun JsonObject.string(key: String): String? =
            get(key)?.takeIf { it.isJsonPrimitive && it.asJsonPrimitive.isString }?.asString

        /** Array entries are either plain strings or objects resolved through [fromObject]. */
        private fun JsonObject.entries(key: String, fromObject: (JsonObject) -> String?): List<String> {
            val array = get(key)?.takeIf { it.isJsonArray }?.asJsonArray ?: return emptyList()
            return array.mapNotNull { element ->
                when {
                    element.isJsonPrimitive && element.asJsonPrimitive.isString -> element.asString
                    element.isJsonObject -> fromObject(element.asJsonObject)
                    else -> null
                }
            }
        }
    }
}
