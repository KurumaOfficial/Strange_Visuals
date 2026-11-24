package dev.kuruma.gradle

/**
 * The style parity law of ADR-0026, checked from sources: there is one pool of features and one
 * pool of settings, and every GUI and HUD style shows all of it.
 *
 * - A HUD style reads every method of every element view (`api/hud/ *View.java`). A method counts
 *   as read when a source of the style, or of the shared render module, that names the view calls
 *   it. `hasContent` is the core's and is never required.
 * - A GUI style reads every method of every view of the parts it draws outside its menu
 *   (`api/gui/ *View.java`: the chat translator's bar, item previews), by the same rule.
 * - A GUI style handles every kind of setting: its sources name every concrete setting class.
 *
 * What a style deliberately leaves out is listed with its reason in the residuals file; a gap that
 * is not listed fails the build, and so does a listed residual that is no longer a gap, so the list
 * cannot rot.
 */
object StyleParity {

    data class Gap(val module: String, val owner: String, val member: String) {
        override fun toString() = "$module $owner.$member"
    }

    private val MEMBER = Regex("""^ {4}(?:default\s+)?(?!static\b|enum\b|interface\b|record\b|class\b)[\w<>\[\], .?]+\s+(\w+)\([^)]*\)\s*[;{]""",
        RegexOption.MULTILINE)
    private val CALL = Regex("""\.(\w+)\(""")
    private val SKIPPED = setOf("hasContent")

    /** The methods a view interface declares at its top level. */
    fun viewMethods(source: String): Set<String> =
        MEMBER.findAll(source).map { it.groupValues[1] }.filter { it !in SKIPPED }.toSet()

    /**
     * The view methods each HUD style does not read.
     *
     * @param views view name to its source
     * @param styles module name to the sources of its classes
     * @param shared sources every style draws through (the render module)
     */
    fun hudGaps(
        views: Map<String, String>, styles: Map<String, List<String>>, shared: List<String>,
        rendererSources: Map<String, String> = emptyMap()
    ): List<Gap> {
        val gaps = mutableListOf<Gap>()
        for ((module, sources) in styles.toSortedMap()) {
            val renderers = rendererSources.filter { (renderer, _) ->
                val simpleName = Regex.escape(renderer)
                val qualifiedName = Regex.escape("dev.kuruma.render.hud.$renderer")
                val imported = Regex("""(?m)^import\s+$qualifiedName\s*;""")
                val construction = Regex("""\bnew\s+$simpleName\s*\(""")
                val qualifiedConstruction = Regex("""\bnew\s+$qualifiedName\s*\(""")
                sources.any { source ->
                    qualifiedConstruction.containsMatchIn(source) ||
                        imported.containsMatchIn(source) && construction.containsMatchIn(source)
                }
            }.values
            for ((view, source) in views.toSortedMap()) {
                val name = Regex("""\b${Regex.escape(view)}\b""")
                val called = (sources + shared + renderers).filter { name.containsMatchIn(it) }
                    .flatMap { file -> CALL.findAll(file).map { it.groupValues[1] } }.toSet()
                viewMethods(source).filter { it !in called }.sorted().forEach { gaps += Gap(module, view, it) }
            }
        }
        return gaps
    }

    /**
     * The setting classes each GUI style never names. A style that builds its settings with the
     * shared rows ([SettingRows.of], or a shared screen that does) reads them through [settingRows];
     * one that opens the shared dock screen reads them through [dockRows], and one that opens the
     * shared style 7 screen through [style7Rows].
     */
    fun guiGaps(
        settingClasses: Set<String>, styles: Map<String, List<String>>, settingRows: String? = null,
        dockRows: String? = null, style7Rows: String? = null
    ): List<Gap> {
        val gaps = mutableListOf<Gap>()
        val sharedRowsCall = Regex(
            """\b(?:SettingRows\s*\.\s*of|new\s+(?:dev\.kuruma\.render\.menu\.)?(?:CatalogMenuScreen|PanelMenuScreen))\s*\("""
        )
        val dockCall = Regex("""\bnew\s+(?:dev\.kuruma\.render\.menu\.)?DockMenuScreen\s*\(""")
        val style7Call = Regex("""\bnew\s+(?:dev\.kuruma\.render\.menu\.)?Style7MenuScreen\s*\(""")
        for ((module, sources) in styles.toSortedMap()) {
            val shared = listOfNotNull(
                settingRows?.takeIf { sources.any(sharedRowsCall::containsMatchIn) },
                dockRows?.takeIf { sources.any(dockCall::containsMatchIn) },
                style7Rows?.takeIf { sources.any(style7Call::containsMatchIn) }
            )
            for (setting in settingClasses.sorted()) {
                val name = Regex("""\b${Regex.escape(setting)}\b""")
                if (sources.none { name.containsMatchIn(it) } && shared.none { name.containsMatchIn(it) }) {
                    gaps += Gap(module, setting, "*")
                }
            }
        }
        return gaps
    }

    /**
     * The residuals file: one `module Owner.member reason` per line; blank lines and lines starting
     * with `#` are ignored. Every residual needs a reason.
     */
    fun residuals(text: String): Map<Gap, String> {
        val out = linkedMapOf<Gap, String>()
        text.lineSequence().map { it.trim() }.filter { it.isNotEmpty() && !it.startsWith("#") }.forEach { line ->
            val parts = line.split(Regex("\\s+"), limit = 3)
            require(parts.size == 3 && '.' in parts[1]) { "residual needs 'module Owner.member reason': $line" }
            val owner = parts[1].substringBefore('.')
            out[Gap(parts[0], owner, parts[1].substringAfter('.'))] = parts[2]
        }
        return out
    }

    /** Problems: gaps not listed as residuals, and residuals that are no longer gaps. */
    fun problems(gaps: List<Gap>, residuals: Map<Gap, String>): List<String> {
        val unlisted = gaps.filter { it !in residuals }.map { "not read and not a listed residual: $it" }
        val stale = residuals.keys.filter { it !in gaps }.map { "listed residual is no longer a gap: $it" }
        return unlisted + stale
    }
}
