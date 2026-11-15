package dev.kuruma.gradle

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class MixinConfigCheckTest {

    private val config = """{"package": "dev.kuruma.hooks.mixin", "client": ["GuiMixin", "MissingMixin"]}"""

    @Test
    fun `a listed mixin without a source file is reported`() {
        val problems = MixinConfigCheck.check(
            listOf("kuruma_hooks.mixins.json" to config),
            setOf("src/main/java/dev/kuruma/hooks/mixin/GuiMixin.java"),
        )
        assertEquals(1, problems.size)
        assertTrue(problems[0].contains("MissingMixin"))
    }

    @Test
    fun `every listed mixin present passes`() {
        val problems = MixinConfigCheck.check(
            listOf("a.mixins.json" to """{"package": "p", "mixins": ["A"]}"""),
            setOf("src/main/java/p/A.java"),
        )
        assertTrue(problems.isEmpty())
    }
}
