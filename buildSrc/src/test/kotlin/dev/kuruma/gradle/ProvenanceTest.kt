package dev.kuruma.gradle

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class ProvenanceTest {

    @Test
    fun `blob ids match git`() {
        // `printf 'hello\n' | git hash-object --stdin`
        assertEquals("ce013625030ba8dba906f756967f9e9ca394464a", Provenance.blobId("hello\n".toByteArray()))
    }

    @Test
    fun `copied code is reported and transferred assets are not`() {
        val code = "class A {}".toByteArray()
        val icon = byteArrayOf(1, 2, 3)
        val files = mapOf(
            "modules/x/src/main/java/A.java" to code,
            "modules/x/src/main/resources/assets/kuruma/textures/a.png" to icon,
            "modules/x/src/main/java/B.java" to "class B {}".toByteArray(),
        )
        val forbidden = setOf(Provenance.blobId(code), Provenance.blobId(icon))
        assertEquals(listOf("modules/x/src/main/java/A.java"), Provenance.copies(files, forbidden))
    }

    @Test
    fun `shaders are code, not assets`() {
        assertTrue(!Provenance.isTransferredAsset("modules/render/src/main/resources/assets/kuruma/shaders/core/shape.fsh"))
    }
}
