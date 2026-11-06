package dev.kuruma.api.feature;

/**
 * Observable lifecycle state of a feature.
 */
public enum FeatureStatus {
    /** Registered, but not yet enabled or disabled. */
    REGISTERED,
    /** Enabled and eligible for ticking. */
    ENABLED,
    /** Disabled by the user or by the runtime. */
    DISABLED,
    /** A lifecycle operation failed; the feature is isolated and does not tick. */
    FAILED
}
