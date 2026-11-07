package dev.kuruma.features.hud.hotbar;

import net.minecraft.world.entity.player.Player;

/**
 * Mutable HotBar state shared by the feature and renderer.
 *
 * <p>Selection is interpolated per frame; status values are interpolated on the client tick. The
 * experience-level string is rebuilt only when the level changes.</p>
 */
final class HotBarState {
    private static final float SELECTION_SMOOTHING = 0.25f;
    private static final float STATUS_SMOOTHING = 0.2f;

    private float selectionX;
    private float displayedHealth = 20.0f;
    private float displayedArmor;
    private float displayedFood = 20.0f;
    private float displayedAir = 300.0f;
    private float displayedAbsorption;
    private int lastExperienceLevel = Integer.MIN_VALUE;
    private String experienceText = "0";

    void updateSelection(int selectedSlot) {
        float target = selectedSlot * (float) HotBarGeometry.SLOT_STEP;
        selectionX += (target - selectionX) * SELECTION_SMOOTHING;
    }

    void tick(Player player) {
        displayedHealth += (player.getHealth() - displayedHealth) * STATUS_SMOOTHING;
        displayedArmor += (player.getArmorValue() - displayedArmor) * STATUS_SMOOTHING;
        displayedFood += (player.getFoodData().getFoodLevel() - displayedFood) * STATUS_SMOOTHING;
        displayedAir += (player.getAirSupply() - displayedAir) * STATUS_SMOOTHING;
        displayedAbsorption += (player.getAbsorptionAmount() - displayedAbsorption) * STATUS_SMOOTHING;
        if (player.experienceLevel != lastExperienceLevel) {
            lastExperienceLevel = player.experienceLevel;
            experienceText = Integer.toString(lastExperienceLevel);
        }
    }

    float selectionX() {
        return selectionX;
    }

    float displayedHealth() {
        return displayedHealth;
    }

    float displayedArmor() {
        return displayedArmor;
    }

    float displayedFood() {
        return displayedFood;
    }

    float displayedAir() {
        return displayedAir;
    }

    float displayedAbsorption() {
        return displayedAbsorption;
    }

    String experienceText() {
        return experienceText;
    }
}
