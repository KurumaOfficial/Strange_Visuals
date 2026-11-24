package dev.kuruma.gradle

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class CodeProvenanceTest {

    private val reference = """
        package their.code;
        import java.util.List;
        /** Their firefly. */
        public final class Fly {
            double x; double y; double z; double vx; double vy; double vz;
            void step(double dt, long now, double seed, double range) {
                double wander = now * 0.0022 + seed * 12.3;
                vx += Math.cos(wander) * 0.0022 * dt;
                vz += Math.sin(wander * 1.2) * 0.0022 * dt;
                vy += Math.sin(wander * 0.8) * 0.0012 * dt;
                double orbit = wander * 0.42 + seed * 9.0;
                double radius = Math.max(4.0, range * 0.72);
                vx *= 0.985; vy *= 0.984; vz *= 0.985;
                x += vx * (dt * 60.0); y += vy * (dt * 60.0); z += vz * (dt * 60.0);
                if (y < 0.5) { y = 0.5; vy = Math.abs(vy) * 0.7; }
                if (y > 9.5) { y = 9.5; vy = -Math.abs(vy) * 0.7; }
            }
        }
    """.trimIndent()

    // The same code renamed, reformatted and commented, with 1.0f-style numbers.
    private val renamed = """
        package dev.kuruma.x;

        // Ours?
        final class Glow {
            double px; double py; double pz; double sx; double sy; double sz;
            void advance(double t, long clock, double s, double reach) {
                double w = clock * 0.0022 + s * 12.3;
                sx += Math.cos(w) * 0.0022 * t;
                sz += Math.sin(w * 1.2) * 0.0022 * t;
                sy += Math.sin(w * 0.8) * 0.0012 * t;
                double o = w * 0.42 + s * 9.0;
                double r = Math.max(4.0, reach * 0.72);
                sx *= 0.985; sy *= 0.984; sz *= 0.985;
                px += sx * (t * 60.0); py += sy * (t * 60.0); pz += sz * (t * 60.0);
                if (py < 0.5) { py = 0.5; sy = Math.abs(sy) * 0.7; }
                if (py > 9.5) { py = 9.5; sy = -Math.abs(sy) * 0.7; }
            }
        }
    """.trimIndent()

    private val own = """
        package dev.kuruma.x;
        final class Spark {
            private final float[] state = new float[6];
            float energy(float mass, float speed) { return 0.5f * mass * speed * speed; }
            boolean alive(long now, long born, long span) { return now - born < span; }
        }
    """.trimIndent()

    private fun rules(vararg exceptions: CodeProvenance.Exception) = CodeProvenance.Rules(
        references = listOf(
            CodeProvenance.Reference("theirs", "dir:theirs", forbidden = true, reason = "test"),
            CodeProvenance.Reference("free", "dir:free", forbidden = false, reason = "test"),
        ),
        gram = 24, stretch = 60, structure = 40, lines = 15, lineShare = 0.25, commonProjects = 3,
        exceptions = exceptions.toList(),
    )

    @Test
    fun `numbers have one spelling`() {
        assertEquals("1", CodeProvenance.number("1.0f"))
        assertEquals("1", CodeProvenance.number("1."))
        assertEquals("0.333", CodeProvenance.number("0.333"))
        assertEquals("255", CodeProvenance.number("0xFF"))
    }

    @Test
    fun `comments, imports and layout do not change the tokens`() {
        val a = CodeProvenance.tokens("import a.B;\nint x = 1; // one\n")
        val b = CodeProvenance.tokens("/* the x */ int   x =\n 1.0;")
        assertEquals(a.map { it.text }, b.map { it.text })
    }

    @Test
    fun `a renamed copy is found and own code is not`() {
        val findings = CodeProvenance.scan(
            mapOf("modules/x/Glow.java" to renamed, "modules/x/Spark.java" to own),
            sequenceOf(CodeProvenance.Source("theirs", "Fly.java", reference)),
            rules(),
        )
        assertEquals(listOf("modules/x/Glow.java"), findings.map { it.file })
        assertTrue(findings.single().structure >= 40)
    }

    @Test
    fun `an allowed project is never a violation`() {
        val findings = CodeProvenance.scan(
            mapOf("modules/x/Glow.java" to renamed),
            sequenceOf(CodeProvenance.Source("free", "Fly.java", reference)),
            rules(),
        )
        assertTrue(findings.isEmpty())
    }

    @Test
    fun `code in three projects is boilerplate`() {
        val findings = CodeProvenance.scan(
            mapOf("modules/x/Glow.java" to renamed),
            sequenceOf(
                CodeProvenance.Source("theirs", "Fly.java", reference),
                CodeProvenance.Source("free", "Fly.java", reference),
                CodeProvenance.Source("third", "Fly.java", reference),
            ),
            rules(),
        )
        assertTrue(findings.isEmpty())
    }

    @Test
    fun `exceptions excuse their pair only and go stale`() {
        val excuse = CodeProvenance.Exception(debt = true, file = "modules/x/Glow.java", reference = "theirs:Fly.java", reason = "r")
        val stale = CodeProvenance.Exception(debt = false, file = "modules/x/Spark.java", reference = "theirs:Fly.java", reason = "r")
        val findings = CodeProvenance.scan(
            mapOf("modules/x/Glow.java" to renamed),
            sequenceOf(CodeProvenance.Source("theirs", "Fly.java", reference)),
            rules(excuse, stale),
        )
        val verdict = CodeProvenance.judge(findings, listOf(excuse, stale))
        assertTrue(verdict.copies.isEmpty())
        assertEquals(1, verdict.debts.size)
        assertEquals(listOf(stale), verdict.stale)
    }

    @Test
    fun `the rules file is read`() {
        val rules = CodeProvenance.rules(
            """
            # comment
            reference soup dir:_soup_ref forbid view only
            reference rain dir:_rain_ref allow CC0
            threshold gram 24
            threshold stretch 60
            threshold structure 100
            threshold lines 15
            threshold lineshare 0.25
            threshold commonprojects 3
            allow modules/a.fsh soup:x/y.fsh a published algorithm
            """.trimIndent()
        )
        assertEquals(listOf(true, false), rules.references.map { it.forbidden })
        assertEquals("a published algorithm", rules.exceptions.single().reason)
        assertEquals(0.25, rules.lineShare)
    }
}
