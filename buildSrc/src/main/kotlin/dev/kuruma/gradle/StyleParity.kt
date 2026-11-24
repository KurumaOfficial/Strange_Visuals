package dev.kuruma.gradle

/**
 * The style parity law of ADR-0026, checked from sources (ADR-0145): there is one pool of features
 * and one pool of settings, and every GUI and HUD layout shows all of it.
 *
 * - The unit of a HUD check is a layout, not a module. A HUD module's layouts are the constants
 *   `NAME("id")` of its enum named `Layout` or `…Layout`, or the module alone (`hud-styleN` →
 *   `styleN`) when it has none. The class implementing `HudStyle` builds the renderer table: the
 *   arms of a `switch` on the layout constants are each layout's own entries, everything outside the
 *   switch is shared by all of them.
 * - A layout puts a renderer for every element type of `HudElements`.
 * - A layout reads every method of every element view (`api/hud/ *View.java`). The sources that
 *   count are the classes its table names, and, transitively, the classes those name - in the module
 *   and in the render module; a render class nobody reaches does not count. A method is read when it
 *   is called on a variable declared with the view's type (`view.size()`, `view::size`); calls on
 *   other objects with the same name do not count. `hasContent` is the core's and is never required.
 * - A GUI style reads every method of every view of the parts it draws outside its menu
 *   (`api/gui/ *View.java`) by the same rule, from all its classes and what they reach.
 * - A GUI style handles every kind of setting: the sources it reaches name every concrete setting
 *   class.
 * - Comments and string literals are removed before any of this, so a mention in a comment counts
 *   for nothing.
 *
 * A renderer shared by layouts through a constructor flag is checked as a whole; a layout whose
 * reading differs gets its own renderer class.
 *
 * What a layout deliberately leaves out is listed with its reason in the residuals file; a gap that
 * is not listed fails the build, and so does a listed residual that is no longer a gap, so the list
 * cannot rot.
 */
object StyleParity {

    data class Gap(val module: String, val owner: String, val member: String) {
        override fun toString() = "$module $owner.$member"
    }

    /** The Java sources of one module: simple class name (the file's) to its text. */
    class Module(val name: String, val classes: Map<String, String>)

    private val MEMBER = Regex("""^ {4}(?! )(?:default\s+)?(?!static\b|enum\b|interface\b|record\b|class\b)[\w<>\[\], .?]+\s+(\w+)\([^)]*\)\s*[;{]""",
        RegexOption.MULTILINE)
    private val SKIPPED = setOf("hasContent")
    private val TYPE_NAME = Regex("""\b([A-Z]\w*)\b""")
    private val ELEMENT = Regex("""public\s+static\s+final\s+HudElementType<\w+>\s+(\w+)\s*=""")
    private val RENDER_IMPORT = Regex("""(?m)^import\s+dev\.kuruma\.render(?:\.\w+)*\.(\w+)\s*;""")
    private val RENDER_QUALIFIED = Regex("""\bdev\.kuruma\.render\.(?:[a-z]\w*\.)*([A-Z]\w*)""")

    /** The methods a view interface declares at its top level. */
    fun viewMethods(source: String): Set<String> =
        MEMBER.findAll(source).map { it.groupValues[1] }.filter { it !in SKIPPED }.toSet()

    /** The element types `HudElements` declares. */
    fun elementTypes(source: String): List<String> = ELEMENT.findAll(strip(source)).map { it.groupValues[1] }.toList()

    /** Java source without comments, and with every string, text block and char literal emptied. */
    fun strip(source: String): String {
        val out = StringBuilder(source.length)
        var i = 0
        val n = source.length
        while (i < n) {
            val c = source[i]
            when {
                source.startsWith("//", i) -> {
                    val end = source.indexOf('\n', i)
                    i = if (end < 0) n else end
                }
                source.startsWith("/*", i) -> {
                    val end = source.indexOf("*/", i + 2)
                    i = if (end < 0) n else end + 2
                    out.append(' ')
                }
                source.startsWith("\"\"\"", i) -> {
                    val end = source.indexOf("\"\"\"", i + 3)
                    i = if (end < 0) n else end + 3
                    out.append("\"\"")
                }
                c == '"' || c == '\'' -> {
                    var j = i + 1
                    while (j < n && source[j] != c && source[j] != '\n') {
                        if (source[j] == '\\') j++
                        j++
                    }
                    out.append(c).append(c)
                    i = j + 1
                }
                else -> {
                    out.append(c)
                    i++
                }
            }
        }
        return out.toString()
    }

    /** The methods of [view] called on a variable of that type in [source] (stripped). */
    fun reads(source: String, view: String): Set<String> {
        if (!Regex("""\b${Regex.escape(view)}\b""").containsMatchIn(source)) return emptySet()
        val variables = Regex("""\b${Regex.escape(view)}\s+(\w+)\s*[,)=;:]""").findAll(source).map { it.groupValues[1] }.toSet()
        val out = mutableSetOf<String>()
        for (variable in variables) {
            val receiver = """(?:(?<![\w.])|(?<=\bthis\.))${Regex.escape(variable)}"""
            Regex("""$receiver\s*\.\s*(\w+)\s*\(""").findAll(source).forEach { out += it.groupValues[1] }
            Regex("""$receiver\s*::\s*(\w+)""").findAll(source).forEach { out += it.groupValues[1] }
        }
        return out
    }

    private class Graph(module: Module?, render: Map<String, String>, excluded: Set<String>) {
        val local: Map<String, String> = module?.classes.orEmpty().mapValues { strip(it.value) }
        val shared: Map<String, String> = render.mapValues { strip(it.value) }
        val excluded = excluded

        /** Classes [source] names: its own module's first, the render module's through imports and full names. */
        fun references(source: String, inModule: Boolean, self: String?): Set<Pair<Boolean, String>> {
            val out = mutableSetOf<Pair<Boolean, String>>()
            if (inModule) {
                val imported = RENDER_IMPORT.findAll(source).map { it.groupValues[1] }.toSet()
                (imported + RENDER_QUALIFIED.findAll(source).map { it.groupValues[1] }).filter { it in shared }
                    .forEach { out += false to it }
                TYPE_NAME.findAll(source).map { it.groupValues[1] }
                    .filter { it in local && it !in imported && it != self }.forEach { out += true to it }
            } else {
                TYPE_NAME.findAll(source).map { it.groupValues[1] }.filter { it in shared && it != self }
                    .forEach { out += false to it }
            }
            return out
        }

        /** Every class reached from [seeds], [excluded] module classes neither counted nor followed. */
        fun closure(seeds: Set<Pair<Boolean, String>>): List<String> {
            val seen = linkedSetOf<Pair<Boolean, String>>()
            val todo = ArrayDeque(seeds)
            while (todo.isNotEmpty()) {
                val next = todo.removeFirst()
                if (next in seen || next.first && next.second in excluded) continue
                seen += next
                val source = if (next.first) local.getValue(next.second) else shared.getValue(next.second)
                todo += references(source, next.first, next.second)
            }
            return seen.map { if (it.first) local.getValue(it.second) else shared.getValue(it.second) }
        }
    }

    private fun matchBrace(text: String, open: Int): Int {
        var depth = 0
        for (i in open until text.length) {
            when (text[i]) {
                '{' -> depth++
                '}' -> if (--depth == 0) return i
            }
        }
        throw IllegalArgumentException("unbalanced braces")
    }

    /** A HUD layout: its id, and the part of the table class it is built from. */
    data class Layout(val id: String, val table: String)

    /** The layouts of a HUD module, each with the table text that builds it (stripped). */
    fun layouts(module: Module): List<Layout> {
        val tables = module.classes.filterValues { Regex("""\bimplements\s+HudStyle\b""").containsMatchIn(strip(it)) }
        require(tables.size == 1) { "${module.name}: one class implements HudStyle, found ${tables.keys.sorted()}" }
        val table = strip(tables.values.single())
        val constants = linkedMapOf<String, String>()
        val enum = Regex("""\benum\s+(\w*Layout)\s*\{([^;}]*)""")
        module.classes.values.forEach { raw ->
            enum.findAll(raw).forEach { match ->
                Regex("""(\w+)\s*\(\s*"([^"]+)"""").findAll(match.groupValues[2])
                    .forEach { constants[it.groupValues[1]] = it.groupValues[2] }
            }
        }
        if (constants.isEmpty()) {
            return listOf(Layout(module.name.removePrefix("hud-"), table))
        }
        for (switch in Regex("""\bswitch\s*\(\s*[\w.()]+\s*\)\s*\{""").findAll(table)) {
            val open = switch.range.last
            val close = matchBrace(table, open)
            val body = table.substring(open + 1, close)
            val arms = Regex("""\bcase\s+([\w\s,]+?)\s*->""").findAll(body).toList()
            val labels = arms.map { arm -> arm.groupValues[1].split(',').map { it.trim() } }
            if (arms.isEmpty() || labels.flatten().any { it !in constants }) continue
            val own = mutableMapOf<String, String>()
            arms.forEachIndexed { index, arm ->
                val end = if (index + 1 < arms.size) arms[index + 1].range.first else body.length
                labels[index].forEach { own[it] = body.substring(arm.range.last + 1, end) }
            }
            val common = table.substring(0, open + 1) + table.substring(close)
            return constants.map { (constant, id) -> Layout(id, common + own[constant].orEmpty()) }
        }
        return constants.values.map { Layout(it, table) }
    }

    /**
     * The view methods and element types each HUD layout leaves out.
     *
     * @param views view name to its source
     * @param elements the element types of `HudElements`
     * @param render the render module's classes
     */
    fun hudGaps(views: Map<String, String>, elements: List<String>, modules: List<Module>, render: Map<String, String>): List<Gap> {
        val gaps = mutableListOf<Gap>()
        val viewMethods = views.toSortedMap().mapValues { viewMethods(it.value) }
        for (module in modules.sortedBy { it.name }) {
            val excluded = module.classes.filterValues {
                Regex("""\bimplements\s+HudStyle(?:Provider)?\b""").containsMatchIn(strip(it))
            }.keys
            val graph = Graph(module, render, excluded)
            for (layout in layouts(module)) {
                val unit = "${module.name}:${layout.id}"
                val present = Regex("""\bHudElements\s*\.\s*(\w+)""").findAll(layout.table).map { it.groupValues[1] }.toSet()
                elements.filter { it !in present }.forEach { gaps += Gap(unit, "HudElements", it) }
                val reached = graph.closure(graph.references(layout.table, true, null))
                gaps += viewGaps(unit, viewMethods, reached)
            }
        }
        return gaps
    }

    /** The methods of the GUI views each GUI style does not read, from all its classes and what they reach. */
    fun guiViewGaps(views: Map<String, String>, modules: List<Module>, render: Map<String, String>): List<Gap> {
        val viewMethods = views.toSortedMap().mapValues { viewMethods(it.value) }
        return modules.sortedBy { it.name }.flatMap { module ->
            val graph = Graph(module, render, emptySet())
            viewGaps(module.name, viewMethods, graph.closure(module.classes.keys.map { true to it }.toSet()))
        }
    }

    private fun viewGaps(unit: String, viewMethods: Map<String, Set<String>>, sources: List<String>): List<Gap> =
        viewMethods.flatMap { (view, methods) ->
            val read = sources.flatMap { reads(it, view) }.toSet()
            methods.filter { it !in read }.sorted().map { Gap(unit, view, it) }
        }

    /**
     * The setting classes each GUI style never names: neither its own classes nor the render classes
     * they reach (the shared rows, the shared screens and what those draw with).
     */
    fun guiGaps(settingClasses: Set<String>, modules: List<Module>, render: Map<String, String>): List<Gap> {
        val gaps = mutableListOf<Gap>()
        for (module in modules.sortedBy { it.name }) {
            val graph = Graph(module, render, emptySet())
            val reached = graph.closure(module.classes.keys.map { true to it }.toSet())
            for (setting in settingClasses.sorted()) {
                val name = Regex("""\b${Regex.escape(setting)}\b""")
                if (reached.none { name.containsMatchIn(it) }) {
                    gaps += Gap(module.name, setting, "*")
                }
            }
        }
        return gaps
    }

    /**
     * The residuals file: one `unit Owner.member reason` per line (a HUD unit is `module:layout`);
     * blank lines and lines starting with `#` are ignored. Every residual needs a reason.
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
