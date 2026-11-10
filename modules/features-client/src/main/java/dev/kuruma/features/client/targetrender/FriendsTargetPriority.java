package dev.kuruma.features.client.targetrender;

import dev.kuruma.api.localization.Translatable;

/**
 * Rendering priority between the local TargetRender target and friend targets.
 */
enum FriendsTargetPriority implements Translatable {
    SELF("self"),
    FRIEND("friend"),
    BOTH("both");

    private final String id;

    FriendsTargetPriority(String id) {
        this.id = id;
    }

    @Override
    public String translationKey() {
        return "setting.friendstargetrender.priority." + id + ".name";
    }
}
