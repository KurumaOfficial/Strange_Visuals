package dev.kuruma.api.config;

/**
 * One saved Kuruma configuration profile.
 *
 * @param name       display name shown in the menu
 * @param modifiedAt last modification time in epoch milliseconds
 * @param active     whether this profile is the active one
 */
public record ConfigProfile(String name, long modifiedAt, boolean active) {
}
