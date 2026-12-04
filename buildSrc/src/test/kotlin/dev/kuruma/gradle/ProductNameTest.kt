package dev.kuruma.gradle

import org.gradle.api.GradleException
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.Test

class ProductNameTest {

    @Test
    fun `the bundle file base is the first word of the product name`() {
        assertEquals("Example", ProductName.jarBase("Example Visuals", null))
        assertEquals("Example", ProductName.jarBase("  Example   Visuals ", ""))
        assertEquals("Solo", ProductName.jarBase("Solo", null))
    }

    @Test
    fun `an explicit jar name wins and is made file safe`() {
        assertEquals("kuruma", ProductName.jarBase("Example Visuals", "kuruma"))
        assertEquals("ab-c", ProductName.jarBase("Example Visuals", "a/b-c"))
    }

    @Test
    fun `a name with no usable characters is refused`() {
        assertThrows(GradleException::class.java) { ProductName.jarBase("///", null) }
    }

    @Test
    fun `a module display name starts with the product name instead of the code name`() {
        assertEquals("Example Visuals Core", ProductName.moduleDisplayName("Example Visuals", "Kuruma Core"))
        assertEquals("Example Visuals GUI: Style 7", ProductName.moduleDisplayName("Example Visuals", "Kuruma GUI: Style 7"))
        assertEquals("Example Visuals", ProductName.moduleDisplayName("Example Visuals", "Kuruma"))
        assertEquals("Example Visuals Odd Name", ProductName.moduleDisplayName("Example Visuals", "Odd Name"))
    }
}
