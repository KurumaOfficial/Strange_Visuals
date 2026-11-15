package dev.kuruma.gradle

import java.io.File

/**
 * Static gate for one module. It keeps the three dependency planes in agreement: the Gradle project
 * dependencies, the `depends` block of `fabric.mod.json`, and the `import` statements. It also
 * rejects the source patterns the project forbids outright.
 *
 * <p>Compile and runtime dependencies are separate planes with separate laws. A module may compile
 * against one kind and require another kind only at runtime; that runtime plane is what lets a
 * single module be launched for development without weakening the compile law.
 */
object ModuleGate {

    private val PACKAGE = Regex("""^\s*package\s+([\w.]+)\s*;""")
    private val IMPORT = Regex("""^\s*import\s+(?:static\s+)?([\w.]+?)(\.\*)?\s*;""")

    private val FORBIDDEN: List<Pair<Regex, String>> = listOf(
        Regex("""Class\.forName|getDeclaredMethod|getDeclaredField|setAccessible\(true\)""") to "reflection",
        Regex("""catch\s*\([^)]*\bignored\s*\)""") to "ignored exception",
        Regex("""System\.(out|err)\b""") to "System.out/err instead of the logger",
        Regex("""\.printStackTrace\(""") to "printStackTrace instead of the logger",
        Regex("""\b(TODO|FIXME)\b""") to "TODO/FIXME in runtime sources",
        Regex("""[A-Za-z]:\\\\|/Users/|/home/""") to "hardcoded absolute path",
        Regex("�") to "encoding damage (U+FFFD)",
    )

    /**
     * @param compileDependencies names of the modules this module compiles against and may import
     * @param runtimeDependencies names of the modules this module only needs when it runs
     * @param sources Java sources of the module's main source set, as (display path, file) pairs
     * @return human readable violations; empty when the module is clean
     */
    fun check(
        module: ModuleSpec,
        catalog: ModuleCatalog,
        compileDependencies: Set<String>,
        runtimeDependencies: Set<String>,
        metadata: FabricModMetadata,
        sources: Iterable<Pair<String, File>>,
    ): List<String> {
        val problems = mutableListOf<String>()
        val compileSpecs = resolve(catalog, compileDependencies, problems)
        val runtimeSpecs = resolve(catalog, runtimeDependencies - compileDependencies, problems)
        checkCompileLaw(module, compileSpecs, problems)
        checkRuntimeLaw(module, runtimeSpecs, problems)
        checkMetadata(module, catalog, metadata, compileSpecs + runtimeSpecs, problems)
        val importable = compileSpecs.mapTo(mutableSetOf(module)) { it }
        for ((path, file) in sources) {
            checkSource(path, file, module, catalog, importable, problems)
        }
        return problems
    }

    private fun resolve(catalog: ModuleCatalog, names: Set<String>, problems: MutableList<String>): List<ModuleSpec> {
        val specs = mutableListOf<ModuleSpec>()
        for (name in names) {
            val spec = catalog.byName(name)
            if (spec == null) {
                problems += "Gradle dependency on unknown module '$name'"
            } else {
                specs += spec
            }
        }
        return specs
    }

    private fun checkCompileLaw(module: ModuleSpec, dependencies: List<ModuleSpec>, problems: MutableList<String>) {
        for (dependency in dependencies) {
            if (dependency.kind !in module.kind.compileTargets) {
                problems += "kind '${module.kind.jsonName}' must not compile against " +
                    "'${dependency.name}' (kind '${dependency.kind.jsonName}')"
            }
        }
    }

    private fun checkRuntimeLaw(module: ModuleSpec, dependencies: List<ModuleSpec>, problems: MutableList<String>) {
        for (dependency in dependencies) {
            if (dependency.kind !in module.kind.runtimeOnlyTargets) {
                problems += "kind '${module.kind.jsonName}' must not depend on " +
                    "'${dependency.name}' (kind '${dependency.kind.jsonName}') at runtime only"
            }
        }
    }

    private fun checkMetadata(
        module: ModuleSpec,
        catalog: ModuleCatalog,
        metadata: FabricModMetadata,
        dependencies: List<ModuleSpec>,
        problems: MutableList<String>,
    ) {
        if (metadata.id != module.modId) {
            problems += "fabric.mod.json id is '${metadata.id}', expected '${module.modId}'"
        }
        val declared = metadata.depends.filter { it.startsWith("kuruma") }.toSet()
        for (dependency in dependencies) {
            if (dependency.modId !in declared) {
                problems += "Gradle dependency '${dependency.name}' is missing from fabric.mod.json depends"
            }
        }
        for (modId in declared - dependencies.map { it.modId }.toSet()) {
            val target = catalog.byModId(modId)
            when {
                target == null -> problems += "fabric.mod.json depends on unknown module id '$modId'"
                target.kind !in module.kind.runtimeOnlyTargets ->
                    problems += "fabric.mod.json depends on '$modId' without a Gradle dependency, and kind " +
                        "'${module.kind.jsonName}' may not depend on kind '${target.kind.jsonName}' at runtime only"
            }
        }
    }

    private fun checkSource(
        path: String,
        file: File,
        module: ModuleSpec,
        catalog: ModuleCatalog,
        importable: Set<ModuleSpec>,
        problems: MutableList<String>,
    ) {
        file.useLines(Charsets.UTF_8) { lines ->
            lines.forEachIndexed { index, line ->
                val where = "$path:${index + 1}"
                PACKAGE.find(line)?.let { match ->
                    if (catalog.ownerOf(match.groupValues[1]) != module) {
                        problems += "$where: package ${match.groupValues[1]} is outside ${module.packageRoot}"
                    }
                }
                IMPORT.find(line)?.let { match ->
                    if (match.groupValues[2].isNotEmpty()) {
                        problems += "$where: wildcard import"
                    }
                    val owner = catalog.ownerOf(match.groupValues[1])
                    if (owner != null && owner !in importable) {
                        problems += "$where: imports ${match.groupValues[1]} from module '${owner.name}', " +
                            "which is not a declared dependency"
                    }
                }
                for ((pattern, label) in FORBIDDEN) {
                    if (pattern.containsMatchIn(line)) {
                        problems += "$where: $label"
                    }
                }
            }
        }
    }
}
