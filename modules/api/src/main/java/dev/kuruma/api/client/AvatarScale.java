package dev.kuruma.api.client;

/** An optional visual scale for the model of a visible remote player. */
public interface AvatarScale {

    /** The replacement for the model's local scale, or null when vanilla's applies. */
    Factors forPlayer(int entityId);

    record Factors(float x, float y, float z) {
    }
}
