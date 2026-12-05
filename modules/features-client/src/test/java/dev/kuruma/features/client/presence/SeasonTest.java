package dev.kuruma.features.client.presence;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;
import java.time.Month;
import org.junit.jupiter.api.Test;

class SeasonTest {

    @Test
    void everyMonthBelongsToItsMeteorologicalSeason() {
        Season[] expected = {Season.WINTER, Season.WINTER, Season.SPRING, Season.SPRING, Season.SPRING,
            Season.SUMMER, Season.SUMMER, Season.SUMMER, Season.AUTUMN, Season.AUTUMN, Season.AUTUMN, Season.WINTER};
        for (Month month : Month.values()) {
            assertEquals(expected[month.ordinal()], Season.of(month), month.name());
        }
        assertEquals(Season.WINTER, Season.of(LocalDate.of(2026, 12, 4)));
        assertEquals(Season.AUTUMN, Season.of(LocalDate.of(2026, 11, 30)));
    }

    @Test
    void theNewYearHolidaysRunFromTheTwentiethOfDecemberToTheOldNewYear() {
        assertEquals(Season.WINTER, Season.of(LocalDate.of(2026, 12, 19)));
        assertEquals(Season.NEW_YEAR, Season.of(LocalDate.of(2026, 12, 20)));
        assertEquals(Season.NEW_YEAR, Season.of(LocalDate.of(2026, 12, 31)));
        assertEquals(Season.NEW_YEAR, Season.of(LocalDate.of(2027, 1, 1)));
        assertEquals(Season.NEW_YEAR, Season.of(LocalDate.of(2027, 1, 14)));
        assertEquals(Season.WINTER, Season.of(LocalDate.of(2027, 1, 15)));
        assertEquals(Season.NEW_YEAR, SeasonChoice.NEW_YEAR.resolve(Season.SUMMER));
        assertEquals(Season.SUMMER, SeasonChoice.AUTO.resolve(Season.of(LocalDate.of(2027, 7, 1))));
    }

    @Test
    void autoFollowsTheDateAndAFixedChoiceIgnoresIt() {
        assertEquals(Season.SUMMER, SeasonChoice.AUTO.resolve(Season.SUMMER));
        assertEquals(Season.AUTUMN, SeasonChoice.AUTUMN.resolve(Season.SUMMER));
        assertEquals(Season.WINTER, SeasonChoice.WINTER.resolve(Season.WINTER));
        assertEquals(Season.SPRING, SeasonChoice.SPRING.resolve(Season.AUTUMN));
        assertEquals(Season.SUMMER, SeasonChoice.SUMMER.resolve(Season.AUTUMN));
    }
}
