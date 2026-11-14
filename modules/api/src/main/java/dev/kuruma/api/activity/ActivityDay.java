package dev.kuruma.api.activity;

import java.time.LocalDate;

/**
 * Play time accumulated on one calendar day.
 *
 * @param date     local calendar date
 * @param millis   accumulated play time in milliseconds
 * @param sessions number of client sessions that contributed time
 */
public record ActivityDay(LocalDate date, long millis, int sessions) {
}
