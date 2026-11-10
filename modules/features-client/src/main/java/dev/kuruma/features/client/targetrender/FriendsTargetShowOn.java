package dev.kuruma.features.client.targetrender;

import dev.kuruma.api.localization.Translatable;

/**
 * Friend-target overlay visibility scope.
 */
enum FriendsTargetShowOn implements Translatable {
    SELF("self"),
    FRIENDS("friends");

    private final String id;

    FriendsTargetShowOn(String id) {
        this.id = id;
    }

    @Override
    public String translationKey() {
        return "setting.friendstargetrender.showon." + id + ".name";
    }
}
