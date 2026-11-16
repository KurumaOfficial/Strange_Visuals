package dev.kuruma.features.visuals;

import dev.kuruma.render.WorldTexture;

/** The reference's ring textures, shared by JumpCircles and HitBubbles. */
public enum RingTexture {
    DEFAULT("circle"), BOLD("circle_bold"), PORTAL("portal"), SOUP("soup");

    final WorldTexture texture;

    RingTexture(String file) {
        texture = WorldTexture.classpath("/assets/kuruma/textures/circles/" + file + ".png");
    }
}
