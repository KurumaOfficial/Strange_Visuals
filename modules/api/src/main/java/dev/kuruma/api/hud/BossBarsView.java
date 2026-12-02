package dev.kuruma.api.hud;

import net.minecraft.network.chat.Component;
import net.minecraft.world.BossEvent;

/** The boss bars the server shows, top to bottom. */
public interface BossBarsView extends HudView {

    int size();

    Component name(int index);

    /** Health left, 0..1. */
    float progress(int index);

    BossEvent.BossBarColor color(int index);

    /** What colour the filled part takes: the theme's, the boss's, or the layout's own choice (ADR-0355). */
    BossBarColorMode colorMode();

    @Override
    default boolean hasContent() {
        return size() > 0;
    }
}
