package dev.kuruma.gradle

/**
 * The second half of the provenance law (Docs/009 §2, ADR-0111): no module source may be code of a
 * reference project the owner forbids copying, byte-identical or not.
 *
 * Java, Kotlin and GLSL sources are reduced to tokens without comments, whitespace, `package` and
 * `import` lines; numbers are written in one form. Two comparisons are made against every
 * reference file:
 *
 * - **structure** - the tokens with every identifier that is not a keyword or a GLSL built-in
 *   replaced by one placeholder, cut into runs of [Rules.gram] tokens. A copy that was renamed
 *   keeps its runs. Counted are the distinct runs of a module file that lie in stretches of at
 *   least [Rules.stretch] tokens found in one reference file - a line pattern repeated many times
 *   counts once, scattered coincidences not at all;
 * - **text** - each line's tokens with identifiers kept: the lines of a module file (of three
 *   tokens or more) that occur in one reference file.
 *
 * A run or line that occurs in [Rules.commonProjects] or more reference projects is boilerplate
 * (vanilla shader blocks, API idioms) and is not counted. A pair is a copy when its structure
 * count reaches [Rules.structure], or when its text lines reach [Rules.lines] and [Rules.lineShare]
 * of the file. Exceptions - each with its reason - are read with the thresholds from
 * `provenance.txt`.
 */
object CodeProvenance {

    val EXTENSIONS = setOf("java", "kt", "fsh", "vsh", "glsl", "frag", "vert")

    /** One token: as written ([text]), as compared for structure ([shape]), and its line. */
    data class Token(val text: String, val shape: String, val line: Int)

    /** A reference project: [location] is `dir:<path in the references tree>[,<path>…]` (snapshots of one project) or `git:<branch>`. */
    data class Reference(val name: String, val location: String, val forbidden: Boolean, val reason: String)

    /** An accepted match: [debt] ones are copies still to be rewritten and are reported on every build. */
    data class Exception(val debt: Boolean, val file: String, val reference: String, val reason: String)

    data class Rules(
        val references: List<Reference>,
        val gram: Int,
        val stretch: Int,
        val structure: Int,
        val lines: Int,
        val lineShare: Double,
        val commonProjects: Int,
        val exceptions: List<Exception>,
    )

    /** A module file and the reference file ([reference] is `project:path`) it matches. */
    data class Finding(val file: String, val reference: String, val structure: Int, val lines: Int, val fileLines: Int) {
        override fun toString(): String =
            "$file <- $reference: $structure runs in long stretches, $lines of $fileLines lines verbatim"
    }

    /** A reference source, its [project] one of the [Rules.references]. */
    data class Source(val project: String, val path: String, val text: String)

    private val KEYWORDS = (
        "abstract assert boolean break byte case catch char class const continue default do double else enum " +
            "extends final finally float for goto if implements import instanceof int interface long native new " +
            "package private protected public return short static strictfp super switch synchronized this throw " +
            "throws transient try void volatile while var record yield sealed permits true false null fun val " +
            "when object is in out override open data companion lateinit " +
            "attribute uniform varying layout centroid flat smooth noperspective inout uint bool invariant " +
            "discard mat2 mat3 mat4 vec2 vec3 vec4 ivec2 ivec3 ivec4 bvec2 bvec3 bvec4 uvec2 uvec3 uvec4 " +
            "sampler2D sampler3D samplerCube struct precision highp mediump lowp std140 version radians degrees " +
            "sin cos tan asin acos atan sinh cosh tanh pow exp log exp2 log2 sqrt inversesqrt abs sign floor " +
            "trunc round roundEven ceil fract mod modf min max clamp mix step smoothstep isnan isinf " +
            "floatBitsToInt floatBitsToUint intBitsToFloat uintBitsToFloat length distance dot cross normalize " +
            "reflect refract faceforward matrixCompMult transpose inverse lessThan greaterThan equal notEqual " +
            "any all not texture textureSize texelFetch textureLod dFdx dFdy fwidth gl_FragCoord gl_Position " +
            "gl_FragColor main"
        ).split(' ').toSet()

    private val OPERATORS = listOf(
        ">>>=", "<<=", ">>=", ">>>", "...", "->", "::", "++", "--", "&&", "||", "==", "!=", "<=", ">=", "+=", "-=",
        "*=", "/=", "%=", "&=", "|=", "^=", "<<", ">>",
    )

    /** The tokens of [source]: comments, whitespace, `package` and `import` statements dropped. */
    fun tokens(source: String): List<Token> {
        val out = ArrayList<Token>(source.length / 4)
        var i = 0
        var line = 1
        var skipping = false
        val n = source.length
        fun add(text: String, shape: String, at: Int) {
            if (skipping) {
                skipping = text != ";"
                return
            }
            if ((text == "import" || text == "package") && (out.isEmpty() || out.last().text == ";" || out.last().text == "}")) {
                skipping = true
                return
            }
            out += Token(text, shape, at)
        }
        while (i < n) {
            val c = source[i]
            when {
                c == '\n' -> { line++; i++ }
                c.isWhitespace() -> i++
                source.startsWith("/*", i) -> {
                    val end = source.indexOf("*/", i + 2).let { if (it < 0) n else it + 2 }
                    line += source.substring(i, end).count { it == '\n' }
                    i = end
                }
                source.startsWith("//", i) -> {
                    while (i < n && source[i] != '\n') i++
                }
                source.startsWith("\"\"\"", i) -> {
                    val end = source.indexOf("\"\"\"", i + 3).let { if (it < 0) n else it + 3 }
                    val text = source.substring(i, end)
                    add(text, "S", line)
                    line += text.count { it == '\n' }
                    i = end
                }
                c == '"' || c == '\'' -> {
                    var j = i + 1
                    while (j < n && source[j] != c && source[j] != '\n') j += if (source[j] == '\\') 2 else 1
                    val end = minOf(j + 1, n)
                    add(source.substring(i, end), "S", line)
                    i = end
                }
                c.isDigit() || (c == '.' && i + 1 < n && source[i + 1].isDigit()) -> {
                    var j = i
                    if (c == '0' && i + 1 < n && (source[i + 1] == 'x' || source[i + 1] == 'X')) {
                        j += 2
                        while (j < n && (source[j].isLetterOrDigit() || source[j] == '_')) j++
                    } else {
                        while (j < n && (source[j].isDigit() || source[j] == '_' || source[j] == '.')) j++
                        if (j < n && (source[j] == 'e' || source[j] == 'E')) {
                            var k = j + 1
                            if (k < n && (source[k] == '+' || source[k] == '-')) k++
                            if (k < n && source[k].isDigit()) {
                                j = k
                                while (j < n && source[j].isDigit()) j++
                            }
                        }
                        if (j < n && source[j] in "fFdDlLuU") j++
                    }
                    val value = number(source.substring(i, j))
                    add(value, value, line)
                    i = j
                }
                c.isLetter() || c == '_' || c == '$' -> {
                    var j = i + 1
                    while (j < n && (source[j].isLetterOrDigit() || source[j] == '_' || source[j] == '$')) j++
                    val word = source.substring(i, j)
                    add(word, if (word in KEYWORDS) word else "\$", line)
                    i = j
                }
                else -> {
                    val op = OPERATORS.firstOrNull { source.startsWith(it, i) } ?: c.toString()
                    add(op, op, line)
                    i += op.length
                }
            }
        }
        return out
    }

    /** One spelling per number: `1`, `1.0`, `1.f` and `1.0F` are all `1`. */
    fun number(literal: String): String {
        val plain = literal.replace("_", "")
        if (plain.startsWith("0x") || plain.startsWith("0X")) {
            val hex = plain.substring(2).trimEnd('l', 'L', 'u', 'U')
            return hex.toBigIntegerOrNull(16)?.toString() ?: plain
        }
        val digits = plain.trimEnd('f', 'F', 'd', 'D', 'l', 'L', 'u', 'U')
        val value = digits.toDoubleOrNull() ?: return digits
        return if (value == Math.floor(value) && !value.isInfinite() && !digits.contains('e', ignoreCase = true) &&
            Math.abs(value) < 1e15
        ) {
            value.toLong().toString()
        } else {
            value.toString()
        }
    }

    /** FNV-1a, 64 bits, over the UTF-8 bytes of [token]. */
    fun tokenHash(token: String): Long {
        var value = -0x340d631b7bdddcdbL
        for (byte in token.toByteArray(Charsets.UTF_8)) {
            value = (value xor (byte.toLong() and 0xFF)) * 0x100000001b3L
        }
        return value
    }

    /** The hash of every run of [k] consecutive shapes, in order. */
    fun grams(tokens: List<Token>, k: Int): LongArray {
        val count = tokens.size - k + 1
        if (count <= 0) return LongArray(0)
        val hashes = LongArray(tokens.size) { tokenHash(tokens[it].shape) }
        return LongArray(count) { start ->
            var acc = 0L
            for (j in start until start + k) acc = acc * 0x100000001b3L + hashes[j]
            acc
        }
    }

    /** The text of each line that has three tokens or more, by line number. */
    fun lines(tokens: List<Token>): Map<Int, String> =
        tokens.groupBy { it.line }.filterValues { it.size >= 3 }.mapValues { (_, t) -> t.joinToString(" ") { it.text } }

    /**
     * @param files module sources by repository path
     * @param sources every reference source, read once, in any order
     * @return every module file and reference file of a forbidden project that match beyond the thresholds
     */
    fun scan(files: Map<String, String>, sources: Sequence<Source>, rules: Rules): List<Finding> {
        val forbidden = rules.references.filter { it.forbidden }.map { it.name }.toSet()
        class Module(val path: String, val tokens: List<Token>, val grams: LongArray, val lines: Map<Int, String>)
        val modules = files.map { (path, text) ->
            val tokens = tokens(text)
            Module(path, tokens, grams(tokens, rules.gram), lines(tokens))
        }
        val wanted = HashSet<Long>()
        modules.forEach { m -> m.grams.forEach { wanted += it } }
        val wantedLines = HashSet<String>()
        modules.forEach { wantedLines += it.lines.values }

        // Reference files that hold each wanted run or line, and the projects they belong to.
        val names = ArrayList<String>()
        val projectOf = ArrayList<String>()
        val gramFiles = HashMap<Long, MutableSet<Int>>()
        val lineFiles = HashMap<String, MutableSet<Int>>()
        for (source in sources) {
            val id = names.size
            names += "${source.project}:${source.path}"
            projectOf += source.project
            val tokens = tokens(source.text)
            grams(tokens, rules.gram).forEach { if (it in wanted) gramFiles.getOrPut(it) { HashSet() } += id }
            lines(tokens).values.forEach { if (it in wantedLines) lineFiles.getOrPut(it) { HashSet() } += id }
        }
        fun common(ids: Set<Int>): Boolean = ids.mapTo(HashSet()) { projectOf[it] }.size >= rules.commonProjects

        val findings = ArrayList<Finding>()
        for (m in modules) {
            val hits = HashMap<Int, BooleanArray>()
            m.grams.forEachIndexed { i, gram ->
                val ids = gramFiles[gram] ?: return@forEachIndexed
                if (common(ids)) return@forEachIndexed
                for (id in ids) {
                    if (projectOf[id] in forbidden) hits.getOrPut(id) { BooleanArray(m.grams.size) }[i] = true
                }
            }
            val lineHits = HashMap<Int, Int>()
            for (text in m.lines.values) {
                val ids = lineFiles[text] ?: continue
                if (common(ids)) continue
                for (id in ids) if (projectOf[id] in forbidden) lineHits.merge(id, 1, Int::plus)
            }
            for (id in hits.keys + lineHits.keys) {
                val structure = hits[id]?.let { longStretchRuns(m.grams, it, rules) } ?: 0
                val lines = lineHits[id] ?: 0
                val byLines = lines >= rules.lines && lines >= rules.lineShare * m.lines.size
                if (structure >= rules.structure || byLines) {
                    findings += Finding(m.path, names[id], structure, lines, m.lines.size)
                }
            }
        }
        return findings.sortedWith(compareBy({ it.file }, { it.reference }))
    }

    /** The distinct runs found in stretches of at least [Rules.stretch] tokens. */
    private fun longStretchRuns(grams: LongArray, hit: BooleanArray, rules: Rules): Int {
        val counted = HashSet<Long>()
        var start = -1
        for (i in 0..hit.size) {
            val on = i < hit.size && hit[i]
            if (on && start < 0) start = i
            if (!on && start >= 0) {
                if (i - start + rules.gram - 1 >= rules.stretch) {
                    for (j in start until i) counted += grams[j]
                }
                start = -1
            }
        }
        return counted.size
    }

    /** Reads `provenance.txt`: `reference`, `threshold`, `allow` and `debt` lines; `#` starts a comment. */
    fun rules(text: String): Rules {
        val references = ArrayList<Reference>()
        val exceptions = ArrayList<Exception>()
        val thresholds = HashMap<String, String>()
        text.lineSequence().map { it.substringBefore('#').trim() }.filter { it.isNotEmpty() }.forEach { line ->
            val parts = line.split(Regex("\\s+"), limit = 5)
            when (parts[0]) {
                "reference" -> {
                    require(parts.size == 5 && parts[3] in setOf("forbid", "allow")) {
                        "provenance.txt: expected 'reference <name> <dir:path|git:branch> <forbid|allow> <reason>': $line"
                    }
                    references += Reference(parts[1], parts[2], parts[3] == "forbid", parts[4])
                }
                "threshold" -> {
                    require(parts.size == 3) { "provenance.txt: expected 'threshold <name> <value>': $line" }
                    thresholds[parts[1]] = parts[2]
                }
                "allow", "debt" -> {
                    val rest = line.split(Regex("\\s+"), limit = 4)
                    require(rest.size == 4) { "provenance.txt: expected '${parts[0]} <file> <project:path> <reason>': $line" }
                    exceptions += Exception(parts[0] == "debt", rest[1], rest[2], rest[3])
                }
                else -> throw IllegalArgumentException("provenance.txt: unknown line: $line")
            }
        }
        fun value(name: String): String = thresholds[name] ?: throw IllegalArgumentException("provenance.txt: no threshold $name")
        return Rules(
            references, value("gram").toInt(), value("stretch").toInt(), value("structure").toInt(),
            value("lines").toInt(), value("lineshare").toDouble(), value("commonprojects").toInt(), exceptions,
        )
    }

    /** What the findings mean under the exceptions. */
    data class Verdict(val copies: List<Finding>, val debts: List<Finding>, val stale: List<Exception>)

    fun judge(findings: List<Finding>, exceptions: List<Exception>): Verdict {
        fun exceptionOf(f: Finding) = exceptions.firstOrNull { it.file == f.file && it.reference == f.reference }
        val used = findings.mapNotNull { exceptionOf(it) }.toSet()
        return Verdict(
            copies = findings.filter { exceptionOf(it) == null },
            debts = findings.filter { exceptionOf(it)?.debt == true },
            stale = exceptions.filter { it !in used },
        )
    }
}
