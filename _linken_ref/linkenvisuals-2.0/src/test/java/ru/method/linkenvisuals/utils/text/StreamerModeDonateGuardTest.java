package ru.method.linkenvisuals.utils.text;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Инвариант стример-режима: донат разрешено ТОЛЬКО ЗАМЕНЯТЬ, но никогда не ПРИСВАИВАТЬ.
 * Строки взяты с реального сайдбара ArtyGrief.su, где мод вписывал «ВЛАДЕЛЕС» на пустое место.
 */
class StreamerModeDonateGuardTest {

    private static final String DONATE = "ВЛАДЕЛЕС";

    @Test
    void insertionIntoLineWithoutDonateIsCaught() {
        // сервер печатал «◆ bin», мод выдал «◆ ВЛАДЕЛЕС bin» — заменять было нечего
        assertTrue(StreamerModeUtils.donateOnlyInserted("◆ bin", "◆ ВЛАДЕЛЕС bin", DONATE));
    }

    @Test
    void insertionWithoutAnyDecorationIsCaught() {
        assertTrue(StreamerModeUtils.donateOnlyInserted("bin", "ВЛАДЕЛЕС bin", DONATE));
    }

    @Test
    void realReplacementIsAllowed() {
        // настоящий ранг сервера подменён на настроенный — исходный токен исчез, откатывать нельзя
        assertFalse(StreamerModeUtils.donateOnlyInserted("◆ ИГРОК bin", "◆ ВЛАДЕЛЕС bin", DONATE));
    }

    @Test
    void resourcePackGlyphReplacementIsAllowed() {
        // ранг нарисован глифом ресурс-пака и заменён текстом — тоже замена, а не вставка
        assertFalse(StreamerModeUtils.donateOnlyInserted(" bin", "◆ ВЛАДЕЛЕС bin", DONATE));
    }

    @Test
    void untouchedLineIsAllowed() {
        assertFalse(StreamerModeUtils.donateOnlyInserted("◆ bin", "◆ bin", DONATE));
    }

    @Test
    void donateAlreadyPresentInOriginalIsNotOurs() {
        assertFalse(StreamerModeUtils.donateOnlyInserted("◆ ВЛАДЕЛЕС bin", "◆ ВЛАДЕЛЕС bin2", DONATE));
    }

    @Test
    void otherChangesInSamePassSurvive() {
        // тем же проходом скрыта анархия: отличие уже не только в донате — результат уцелеет
        assertFalse(StreamerModeUtils.donateOnlyInserted("анархия777 bin", "анархия*** ВЛАДЕЛЕС bin", DONATE));
    }

    @Test
    void blankDonateIsNeverAnInsertion() {
        assertFalse(StreamerModeUtils.donateOnlyInserted("◆ bin", "◆ bin", ""));
    }
}
