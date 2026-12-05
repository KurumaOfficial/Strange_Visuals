package dev.kuruma.features.client.presence;

import java.time.LocalDate;
import java.time.Month;
import java.time.MonthDay;

/**
 * The seasons of the presence animation: the four of the year and the New Year holidays (ADR-0477), which take the
 * place of winter from 20 December to 14 January. The key names the pictures and the lang entries.
 */
public enum Season {
    WINTER("winter"), SPRING("spring"), SUMMER("summer"), AUTUMN("autumn"), NEW_YEAR("newyear");

    /** The first and the last day of the New Year holidays; the 14th of January is the old New Year. */
    static final MonthDay NEW_YEAR_FROM = MonthDay.of(Month.DECEMBER, 20);
    static final MonthDay NEW_YEAR_TO = MonthDay.of(Month.JANUARY, 14);

    private final String key;

    Season(String key) {
        this.key = key;
    }

    /** Lowercase machine name: {@code winter}, {@code spring}, {@code summer}, {@code autumn}, {@code newyear}. */
    public String key() {
        return key;
    }

    /** The meteorological season of the northern hemisphere: December to February is winter, and so on. */
    public static Season of(Month month) {
        return switch (month) {
            case DECEMBER, JANUARY, FEBRUARY -> WINTER;
            case MARCH, APRIL, MAY -> SPRING;
            case JUNE, JULY, AUGUST -> SUMMER;
            case SEPTEMBER, OCTOBER, NOVEMBER -> AUTUMN;
        };
    }

    /** The season of a day: the New Year holidays when the day falls in them, otherwise the season of its month. */
    public static Season of(LocalDate date) {
        MonthDay day = MonthDay.from(date);
        if (!day.isBefore(NEW_YEAR_FROM) || !day.isAfter(NEW_YEAR_TO)) {
            return NEW_YEAR;
        }
        return of(date.getMonth());
    }
}
