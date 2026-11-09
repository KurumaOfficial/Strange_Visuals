package dev.kuruma.features.client.targetrender;

import dev.kuruma.api.localization.Translatable;

/**
 * Ghost orbit trajectories.
 */
enum TargetGhostTrajectory implements Translatable {
    STANDARD("standard"),
    SPIRAL("spiral"),
    ATOMIC("atomic");

    private final String translationKey;

    TargetGhostTrajectory(String id) {
        this.translationKey = "setting.targetrender.ghoststrajectory." + id + ".name";
    }

    @Override
    public String translationKey() {
        return translationKey;
    }
}
