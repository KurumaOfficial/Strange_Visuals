package dev.kuruma.features.client.handtweaks;

import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.Settings;

import java.util.List;

/**
 * Typed settings owned by the HandTweaks feature.
 *
 * <p>Mirrors Soup's {@code HandTweaks} module: optional swing replacement with six presets and a
 * full custom transform, independent main/off-hand position, rotation and scale.</p>
 */
final class HandTweaksSettings {
    private final Setting<Boolean> enableSwing;
    private final Setting<SwingType> swingType;
    private final Setting<Float> swingSpeed;
    private final Setting<Float> customTranslateX;
    private final Setting<Float> customTranslateY;
    private final Setting<Float> customTranslateZ;
    private final Setting<Float> customRotateX;
    private final Setting<Float> customRotateY;
    private final Setting<Float> customRotateZ;
    private final Setting<Float> customSwingRotateX;
    private final Setting<Float> customSwingRotateY;
    private final Setting<Float> customSwingRotateZ;
    private final Setting<Float> mainHandX;
    private final Setting<Float> mainHandY;
    private final Setting<Float> mainHandZ;
    private final Setting<Float> mainHandPitch;
    private final Setting<Float> mainHandYaw;
    private final Setting<Float> mainHandRoll;
    private final Setting<Float> mainHandScale;
    private final Setting<Float> offHandX;
    private final Setting<Float> offHandY;
    private final Setting<Float> offHandZ;
    private final Setting<Float> offHandPitch;
    private final Setting<Float> offHandYaw;
    private final Setting<Float> offHandRoll;
    private final Setting<Float> offHandScale;
    private final List<Setting<?>> all;

    HandTweaksSettings() {
        this.enableSwing = Settings.bool("enableswing", false);
        this.swingType = Settings.enumValue(
            "swingtype",
            SwingType.class,
            SwingType.VANILLA
        ).visibleWhen(() -> enableSwing.value());
        this.swingSpeed = Settings.floating("swingspeed", 1.0f, 0.5f, 2.0f);
        this.customTranslateX = custom("customtranslatex", 0.56f, -2.0f, 2.0f);
        this.customTranslateY = custom("customtranslatey", -0.32f, -2.0f, 2.0f);
        this.customTranslateZ = custom("customtranslatez", -0.72f, -2.0f, 2.0f);
        this.customRotateX = custom("customrotatex", 0.0f, -180.0f, 180.0f);
        this.customRotateY = custom("customrotatey", 0.0f, -180.0f, 180.0f);
        this.customRotateZ = custom("customrotatez", 0.0f, -180.0f, 180.0f);
        this.customSwingRotateX = custom("customswingrotatex", -60.0f, -180.0f, 180.0f);
        this.customSwingRotateY = custom("customswingrotatey", 0.0f, -180.0f, 180.0f);
        this.customSwingRotateZ = custom("customswingrotatez", 0.0f, -180.0f, 180.0f);
        this.mainHandX = Settings.floating("mainhandx", 0.0f, -1.0f, 1.0f);
        this.mainHandY = Settings.floating("mainhandy", 0.0f, -1.0f, 1.0f);
        this.mainHandZ = Settings.floating("mainhandz", 0.0f, -2.5f, 2.5f);
        this.mainHandPitch = Settings.floating("mainhandpitch", 0.0f, -180.0f, 180.0f);
        this.mainHandYaw = Settings.floating("mainhandyaw", 0.0f, -180.0f, 180.0f);
        this.mainHandRoll = Settings.floating("mainhandroll", 0.0f, -180.0f, 180.0f);
        this.mainHandScale = Settings.floating("mainhandscale", 1.0f, 0.1f, 2.0f);
        this.offHandX = Settings.floating("offhandx", 0.0f, -1.0f, 1.0f);
        this.offHandY = Settings.floating("offhandy", 0.0f, -1.0f, 1.0f);
        this.offHandZ = Settings.floating("offhandz", 0.0f, -2.5f, 2.5f);
        this.offHandPitch = Settings.floating("offhandpitch", 0.0f, -180.0f, 180.0f);
        this.offHandYaw = Settings.floating("offhandyaw", 0.0f, -180.0f, 180.0f);
        this.offHandRoll = Settings.floating("offhandroll", 0.0f, -180.0f, 180.0f);
        this.offHandScale = Settings.floating("offhandscale", 1.0f, 0.1f, 2.0f);
        this.all = List.of(
            enableSwing,
            swingType,
            swingSpeed,
            customTranslateX,
            customTranslateY,
            customTranslateZ,
            customRotateX,
            customRotateY,
            customRotateZ,
            customSwingRotateX,
            customSwingRotateY,
            customSwingRotateZ,
            mainHandX,
            mainHandY,
            mainHandZ,
            mainHandPitch,
            mainHandYaw,
            mainHandRoll,
            mainHandScale,
            offHandX,
            offHandY,
            offHandZ,
            offHandPitch,
            offHandYaw,
            offHandRoll,
            offHandScale
        );
    }

    private Setting<Float> custom(String id, float defaultValue, float minimum, float maximum) {
        return Settings.floating(id, defaultValue, minimum, maximum).visibleWhen(
            () -> enableSwing.value() && swingType.value() == SwingType.CUSTOM
        );
    }

    List<Setting<?>> all() {
        return all;
    }

    boolean enableSwing() {
        return enableSwing.value();
    }

    SwingType swingType() {
        return swingType.value();
    }

    float swingSpeed() {
        return swingSpeed.value();
    }

    float customTranslateX() {
        return customTranslateX.value();
    }

    float customTranslateY() {
        return customTranslateY.value();
    }

    float customTranslateZ() {
        return customTranslateZ.value();
    }

    float customRotateX() {
        return customRotateX.value();
    }

    float customRotateY() {
        return customRotateY.value();
    }

    float customRotateZ() {
        return customRotateZ.value();
    }

    float customSwingRotateX() {
        return customSwingRotateX.value();
    }

    float customSwingRotateY() {
        return customSwingRotateY.value();
    }

    float customSwingRotateZ() {
        return customSwingRotateZ.value();
    }

    float mainHandX() {
        return mainHandX.value();
    }

    float mainHandY() {
        return mainHandY.value();
    }

    float mainHandZ() {
        return mainHandZ.value();
    }

    float mainHandPitch() {
        return mainHandPitch.value();
    }

    float mainHandYaw() {
        return mainHandYaw.value();
    }

    float mainHandRoll() {
        return mainHandRoll.value();
    }

    float mainHandScale() {
        return mainHandScale.value();
    }

    float offHandX() {
        return offHandX.value();
    }

    float offHandY() {
        return offHandY.value();
    }

    float offHandZ() {
        return offHandZ.value();
    }

    float offHandPitch() {
        return offHandPitch.value();
    }

    float offHandYaw() {
        return offHandYaw.value();
    }

    float offHandRoll() {
        return offHandRoll.value();
    }

    float offHandScale() {
        return offHandScale.value();
    }
}
