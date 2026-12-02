package dev.kuruma.gradle

/**
 * `modules.json` names the styles of each style module (ADR-0365): that list decides which modules a
 * build with an allowed set of styles keeps. This check keeps the list true to the code. The string
 * literals shaped like a style id (`"style6"`, `"style2_new"`) in a style module's sources are the ids
 * it registers - the style modules contain nothing else of that shape - so the two sets must be equal:
 * a style added to a module without a line in `modules.json` would be dropped from a build that allows
 * it, a line without a style would keep a module for nothing.
 */
object StyleCatalogCheck {

    private val LITERAL = Regex(""""(style[0-9]+(?:_[a-z0-9]+)*)"""")

    /** The style-id-shaped string literals of [source]. */
    fun literals(source: String): Set<String> = LITERAL.findAll(source).map { it.groupValues[1] }.toSet()

    /** @param literals the style-id-shaped literals of each style module's sources, by module name */
    fun problems(catalog: ModuleCatalog, literals: Map<String, Set<String>>): List<String> {
        val problems = mutableListOf<String>()
        for (module in catalog.modules.filter { StyleSurface.of(it.kind) != null }) {
            val found = literals[module.name].orEmpty()
            for (id in module.styles.filterNot { it in found }) {
                problems += "${module.name}: modules.json lists '$id', but the module's code never names it"
            }
            for (id in found.filterNot { it in module.styles }.sorted()) {
                problems += "${module.name}: the code names the style '$id', which modules.json does not list for it"
            }
        }
        return problems
    }
}
