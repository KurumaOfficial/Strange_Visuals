package dev.kuruma.core.feature;

import dev.kuruma.api.feature.Feature;

/**
 * What the client does when code a feature handed it fails (ADR-0146). A dispatcher records the
 * owner of a listener when it is added - the feature whose code runs at that moment - and reports
 * the owner when the listener throws. The feature is then turned off on the next tick, visibly, and
 * what is stored stays the user's choice. Client thread only.
 */
public interface FeatureFailures {

    /** Nobody owns anything and failures are only the dispatcher's to log; for tests. */
    FeatureFailures NONE = new FeatureFailures() {
        @Override
        public Feature running() {
            return null;
        }

        @Override
        public void failed(Feature owner, String where, RuntimeException failure) {
        }
    };

    /** The feature whose code is running now, or {@code null} outside feature code. */
    Feature running();

    /**
     * Reports that code of {@code owner} failed in {@code where}, for example "world drawing". With an
     * owner the feature is turned off on the next tick; the dispatcher has already stopped calling the
     * failed listener and logs the failure itself.
     */
    void failed(Feature owner, String where, RuntimeException failure);
}
