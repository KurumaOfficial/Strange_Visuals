package dev.kuruma.core.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;

class ChatTranslatorTest {

    @Test
    void theTranslationIsReadWithEntitiesUndone() {
        assertEquals("Hi, how's it going? <3 & \"so\"", ChatTranslator.parse(
            "{\"responseData\":{\"translatedText\":\"Hi, how&#39;s it going? &lt;3 &amp; &quot;so&quot;\"},\"responseStatus\":200}"));
    }

    @Test
    void errorAnswersGiveNothing() {
        assertNull(ChatTranslator.parse("{\"responseData\":{\"translatedText\":\"x\"},\"responseStatus\":\"403\"}"));
        assertNull(ChatTranslator.parse(
            "{\"responseData\":{\"translatedText\":\"'XX' IS AN INVALID TARGET LANGUAGE\"},\"responseStatus\":200}"));
        assertNull(ChatTranslator.parse("{\"responseStatus\":200}"));
        assertNull(ChatTranslator.parse("[]"));
    }
}
