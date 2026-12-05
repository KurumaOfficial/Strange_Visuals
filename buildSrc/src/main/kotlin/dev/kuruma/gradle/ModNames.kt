package dev.kuruma.gradle

import com.google.gson.JsonParser

/**
 * The naming rule of ADR-0085: no name of another mod or client in the code. Styles are numbered in
 * the code; the player reads the project's own style names (ADR-0481). Names of the references stay
 * in `Docs/` only.
 *
 * The rules file lists the forbidden words and the allowed exceptions, each with its reason:
 * ```
 * forbid <word>
 * word <word> <reason>                         an ordinary word that contains a forbidden one (rainbow)
 * allow <identifier> <path glob> <reason>      an identifier that is an ordinary word or a foreign API
 * skip <path glob> <reason>                    a file whose text is not checked, only its path
 * shown <Word>                                 a name the player must not read in a lang value (ADR-0481)
 * keep <lang key glob> <Word> <reason>         a lang value where that word is an ordinary one
 * ```
 * A word is found anywhere inside an identifier (`[A-Za-z0-9_]+`, compared ignoring case), so
 * `style7Rain` and `rainmode` are caught alike; an ordinary [Rules.ordinary] word is taken out of
 * the identifier first, so `style4rainbow` passes. An allowed identifier matches exactly, letter case
 * included. Paths are checked as well: every part of a file's path inside the repository. A lang
 * file (`.../lang/<module>/<language>.json`) has its keys checked like identifiers; its values, what
 * the player reads, are checked for the [Rules.shown] names instead: letter case exact, at the start
 * of a word and not followed by a small letter (`SystemFriend` is found, `Flowers` is not), after the
 * ordinary words are taken out. A binary file is checked by its path only.
 */
object ModNames {

    data class Allow(val identifier: String, val glob: Regex, val reason: String)
    data class Skip(val glob: Regex, val reason: String)
    data class Keep(val key: String, val word: String, val reason: String) {
        val pattern = glob(key)
    }
    data class Rules(
        val forbidden: List<String>, val ordinary: List<String>, val allowed: List<Allow>, val skipped: List<Skip>,
        val shown: List<String> = emptyList(), val kept: List<Keep> = emptyList()
    )
    data class Finding(val path: String, val line: Int, val identifier: String) {
        override fun toString() = "$path:$line: '$identifier'"
    }

    private val identifier = Regex("[A-Za-z0-9_]+")
    private val langFile = Regex("""(^|/)lang/[^/]+/[^/]+\.json$""")

    fun parse(text: String): Rules {
        val forbidden = mutableListOf<String>()
        val ordinary = mutableListOf<String>()
        val allowed = mutableListOf<Allow>()
        val skipped = mutableListOf<Skip>()
        val shown = mutableListOf<String>()
        val kept = mutableListOf<Keep>()
        text.lines().forEachIndexed { index, raw ->
            val line = raw.trim()
            if (line.isEmpty() || line.startsWith("#")) {
                return@forEachIndexed
            }
            val parts = line.split(Regex("\\s+"), limit = 4)
            fun fail(): Nothing = throw IllegalArgumentException("mod-names rules line ${index + 1}: '$line'")
            when (parts[0]) {
                "forbid" -> if (parts.size == 2) forbidden += parts[1].lowercase() else fail()
                "word" -> if (parts.size >= 3) ordinary += parts[1].lowercase() else fail()
                "allow" -> if (parts.size == 4) allowed += Allow(parts[1], glob(parts[2]), parts[3]) else fail()
                "skip" -> if (parts.size >= 3) skipped += Skip(glob(parts[1]), parts.drop(2).joinToString(" ")) else fail()
                "shown" -> if (parts.size == 2) shown += parts[1] else fail()
                "keep" -> if (parts.size == 4 && parts[2] in shown) kept += Keep(parts[1], parts[2], parts[3]) else fail()
                else -> fail()
            }
        }
        require(forbidden.isNotEmpty()) { "mod-names rules forbid no word" }
        return Rules(forbidden, ordinary, allowed, skipped, shown, kept)
    }

    /** `**` crosses directories, `*` does not. */
    fun glob(pattern: String): Regex {
        val out = StringBuilder()
        var i = 0
        while (i < pattern.length) {
            val c = pattern[i]
            when {
                pattern.startsWith("**/", i) -> { out.append("(?:.*/)?"); i += 3; continue }
                pattern.startsWith("**", i) -> { out.append(".*"); i += 2; continue }
                c == '*' -> out.append("[^/]*")
                c == '?' -> out.append("[^/]")
                else -> out.append(Regex.escape(c.toString()))
            }
            i++
        }
        return Regex(out.toString())
    }

    /**
     * Findings for one file; [text] is null for a binary file. [path] is relative to the repository
     * root, with `/` separators.
     */
    fun check(rules: Rules, path: String, text: String?): List<Finding> {
        val findings = mutableListOf<Finding>()
        scan(rules, path, path, 0, findings)
        if (text == null || rules.skipped.any { it.glob.matches(path) }) {
            return findings
        }
        if (langFile.containsMatchIn(path)) {
            val lines = text.lines()
            for ((key, value) in JsonParser.parseString(text).asJsonObject.entrySet()) {
                val line = lines.indexOfFirst { it.contains("\"$key\"") } + 1
                scan(rules, path, key, line, findings)
                if (value.isJsonPrimitive) {
                    for (word in shownNames(rules, value.asString)) {
                        if (rules.kept.none { it.word == word && it.pattern.matches(key) }) {
                            findings += Finding(path, line, "$key: $word")
                        }
                    }
                }
            }
            return findings
        }
        text.lines().forEachIndexed { index, line -> scan(rules, path, line, index + 1, findings) }
        return findings
    }

    private fun scan(rules: Rules, path: String, text: String, line: Int, findings: MutableList<Finding>) {
        for (match in identifier.findAll(text)) {
            val word = match.value
            val lower = rules.ordinary.fold(word.lowercase()) { text, ordinary -> text.replace(ordinary, " ") }
            if (rules.forbidden.none { lower.contains(it) }) {
                continue
            }
            if (rules.allowed.any { it.identifier == word && it.glob.matches(path) }) {
                continue
            }
            findings += Finding(path, line, word)
        }
    }

    /** The [Rules.shown] names in a lang value, after its ordinary words are taken out. */
    fun shownNames(rules: Rules, value: String): List<String> {
        val plain = rules.ordinary.fold(value) { text, ordinary -> text.replace(ordinary, " ", ignoreCase = true) }
        return rules.shown.filter { Regex("(?<![A-Za-z])${Regex.escape(it)}(?![a-z])").containsMatchIn(plain) }
    }

    /** Keeps whose word is in no value of a matching key of any lang file: stale, like an unused allow. */
    fun unusedKeeps(rules: Rules, files: Map<String, String?>): List<Keep> {
        val values = files.filterKeys { langFile.containsMatchIn(it) }.values.filterNotNull()
            .flatMap { JsonParser.parseString(it).asJsonObject.entrySet() }
            .filter { it.value.isJsonPrimitive }.map { it.key to it.value.asString }
        return rules.kept.filter { keep ->
            values.none { (key, value) -> keep.pattern.matches(key) && keep.word in shownNames(rules, value) }
        }
    }

    /** Rules that no longer match anything are stale and fail the build like a finding. */
    fun unusedAllows(rules: Rules, files: Map<String, String?>): List<Allow> = rules.allowed.filter { allow ->
        files.none { (path, text) ->
            allow.glob.matches(path) && (path.contains(allow.identifier)
                || text != null && Regex("(?<![A-Za-z0-9_])${Regex.escape(allow.identifier)}(?![A-Za-z0-9_])")
                    .containsMatchIn(text))
        }
    }

    /**
     * Checks the config migration table (`legacy-ids.json` of `core`) against the lang keys of all
     * modules: every current setting id it names has its `setting.<feature>.<id>.name`, every current
     * enum value its `.option.<value>` (settings without option keys, such as dynamic choices, are not
     * checked), and no old id is still declared.
     */
    fun legacyProblems(table: String, langKeys: Set<String>): List<String> {
        val root = JsonParser.parseString(table).asJsonObject
        val problems = mutableListOf<String>()
        for ((feature, keys) in root.getAsJsonObject("settingKeys").entrySet()) {
            for ((old, current) in keys.asJsonObject.entrySet()) {
                if ("setting.$feature.${current.asString}.name" !in langKeys) {
                    problems += "legacy-ids.json: $feature.${current.asString} (was $old) is not a setting"
                }
                if ("setting.$feature.$old.name" in langKeys) {
                    problems += "legacy-ids.json: $feature.$old is still declared"
                }
            }
        }
        for ((feature, settings) in root.getAsJsonObject("settingValues").entrySet()) {
            for ((setting, values) in settings.asJsonObject.entrySet()) {
                val prefix = "setting.$feature.$setting.option."
                if (langKeys.none { it.startsWith(prefix) }) {
                    continue
                }
                for ((old, current) in values.asJsonObject.entrySet()) {
                    if (prefix + current.asString.lowercase() !in langKeys) {
                        problems += "legacy-ids.json: $feature.$setting value ${current.asString} (was $old) does not exist"
                    }
                    if (prefix + old.lowercase() in langKeys) {
                        problems += "legacy-ids.json: $feature.$setting value $old still exists"
                    }
                }
            }
        }
        return problems
    }
}
