package dev.kuruma.render.menu;

import dev.kuruma.api.localization.LocalizationService;
import java.time.LocalDate;
import java.util.Locale;

/**
 * The texts of the activity calendar (ADR-0237), shared by every menu style: durations and dates in
 * the language's patterns, and the labels of months and weekdays. Everything comes from the lang
 * files under {@code activity.*}; these methods make strings, so they run on a change, not per frame.
 */
public final class ActivityFormat {

    private ActivityFormat() {
    }

    /** "2 h 05 min", "45 min", or "less than a minute" for under a minute but above zero; "-" for none. */
    public static String duration(LocalizationService lang, long seconds) {
        if (seconds <= 0) {
            return lang.get("activity.duration.none");
        }
        long minutes = seconds / 60;
        if (minutes == 0) {
            return lang.get("activity.duration.under_minute");
        }
        if (minutes < 60) {
            return String.format(Locale.ROOT, lang.get("activity.duration.minutes"), minutes);
        }
        return String.format(Locale.ROOT, lang.get("activity.duration.hours"), minutes / 60, minutes % 60);
    }

    /** A day as the language writes it, such as "Nov 28, 2026" or "28 ноя 2026". */
    public static String date(LocalizationService lang, LocalDate day) {
        return String.format(Locale.ROOT, lang.get("activity.date"), day.getDayOfMonth(),
            lang.get("activity.month." + day.getMonthValue()), day.getYear());
    }

    /** The short name of a month, 1 to 12. */
    public static String month(LocalizationService lang, int month) {
        return lang.get("activity.month." + month);
    }

    /** The short name of a weekday, 1 (Monday) to 7. */
    public static String weekday(LocalizationService lang, int weekday) {
        return lang.get("activity.weekday." + weekday);
    }

    /** A count of days, such as "5 d" or "5 дн.". */
    public static String days(LocalizationService lang, int days) {
        return String.format(Locale.ROOT, lang.get("activity.days"), days);
    }
}
