package dev.kuruma.api.client;

import java.util.Optional;

/**
 * One feature's state as text, for the clipboard: copied from one card and pasted back, into this
 * client or another player's. The text carries the feature's id, whether it is on, its key and its
 * settings, as the config file stores them. Client thread.
 */
public interface FeatureTransfer {

    /** The feature's state as text. */
    String copy(String featureId);

    /**
     * Applies text made by {@link #copy} to the feature it names, whichever that is. Turning the
     * feature on or off this way is quiet, as the reference: no notice and no sound. Values this
     * build does not know are skipped.
     *
     * @return the feature's id, or empty when the text is not a copied feature of this client
     */
    Optional<String> paste(String text);
}
