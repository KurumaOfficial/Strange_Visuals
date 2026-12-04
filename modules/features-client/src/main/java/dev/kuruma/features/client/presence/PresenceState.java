package dev.kuruma.features.client.presence;

/** What the player is doing. The key names the small picture. */
public enum PresenceState {
    MENU("state_menu"), SINGLEPLAYER("state_single"), SERVER("state_server");

    private final String imageKey;

    PresenceState(String imageKey) {
        this.imageKey = imageKey;
    }

    /** The key of the small picture uploaded to the application's art assets. */
    public String imageKey() {
        return imageKey;
    }
}
