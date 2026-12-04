package dev.kuruma.features.client.presence;

import java.time.LocalDate;
import java.time.Month;

/** The four seasons of the presence animation. The key names the pictures and the lang entries. */
public enum Season {
    WINTER("winter"), SPRING("spring"), SUMMER("summer"), AUTUMN("autumn");

    private final String key;

    Season(String key) {
        this.key = key;
    }

    /** Lowercase machine name: {@code winter}, {@code spring}, {@code summer}, {@code autumn}. */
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

    public static Season of(LocalDate date) {
        return of(date.getMonth());
    }
}
