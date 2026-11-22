package dev.kuruma.api.client;

/** Visual styling of bone strokes on visible player models. */
public interface PlayerBones {

    /** ARGB colour, or zero when that player's model has no strokes. */
    int color(int entityId);

    float width();
}
