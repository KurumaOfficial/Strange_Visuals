package dev.kuruma.features.visuals;

import dev.kuruma.api.client.BodyGlow;
import dev.kuruma.api.client.ClientEntities;
import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.Friends;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.client.PlayerOutlines;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.render.PlayerOutlineEffect;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

/**
 * A silhouette glow for the visible parts of player models within 20 blocks; or the sixth style's
 * Body Glow (ADR-0122): a soft glow on every part of every visible living entity's model within 20
 * blocks, drawn before the models so only its edge shows round the body.
 */
public final class PlayerOutlinesFeature extends Feature implements PlayerOutlines {

    public enum Variant { STANDARD, STYLE6 }

    private final EnumSetting<Variant> variant = settings().enumValue("variant", Variant.class, Variant.STANDARD);
    private final BooleanSupplier standard = () -> variant.value() == Variant.STANDARD;
    private final GroupSetting style6Group = settings().when(() -> variant.value() == Variant.STYLE6)
        .group("style6");
    private final FloatSetting style6Size = settings().in(style6Group).steppedFloat("style6size", 2.3f, 1.5f, 3.0f, 0.1f);
    private final FloatSetting style6Alpha = settings().in(style6Group).steppedFloat("style6alpha", 1.0f, 0.0f, 1.0f, 0.01f);
    private final BooleanSetting style6ClientColor = settings().in(style6Group).bool("style6clientcolor", true);
    private final ColorSetting style6Color = settings().in(style6Group).when(() -> !style6ClientColor.get())
        .color("style6color", 0xFFFFFFFF);
    private final ColorSetting color = settings().when(standard).color("color", 0xFFFFFFFF);
    private final BooleanSetting showFriends = settings().when(standard).bool("showfriends", true);
    private final FloatSetting radius = settings().when(standard).steppedFloat("radius", 1.0f, 0.1f, 5.0f, 0.1f);
    private final FloatSetting strength = settings().when(standard).steppedFloat("intensity", 2.2f, 0.0f, 10.0f, 0.1f);
    private final FloatSetting sharpness = settings().when(standard).steppedFloat("sharpness", 1.1f, 0.0f, 5.0f, 0.1f);

    private Look current = settingsLook();
    private Friends friends;
    private ClientTheme theme;
    private final BodyGlow bodyGlow = new BodyGlow() {
        @Override
        public boolean allows(LivingEntity entity) {
            if (variant.value() != Variant.STYLE6 || !entity.isAlive() || entity.isSpectator()) {
                return false;
            }
            var game = Minecraft.getInstance();
            var player = game.player;
            return player != null && game.getCameraEntity() == player && entity.level() == player.level()
                && player.distanceToSqr(entity) <= 20 * 20 && !entity.isInvisibleTo(player)
                && (entity != player ? player.hasLineOfSight(entity) : !game.options.getCameraType().isFirstPerson());
        }

        @Override
        public int color() {
            int base = style6ClientColor.get() && theme != null ? theme.accent() : style6Color.get();
            int alpha = Math.round((base >>> 24) * style6Alpha.get());
            return alpha << 24 | base & 0xFFFFFF;
        }

        @Override
        public float size() {
            return style6Size.get();
        }
    };

    public PlayerOutlinesFeature() {
        super("playeroutlines", FeatureCategory.VISUALS);
        Consumer<Object> update = ignored -> current = settingsLook();
        color.addListener(update);
        radius.addListener(update);
        strength.addListener(update);
        sharpness.addListener(update);
    }

    private Look settingsLook() {
        return new Look(color.get(), radius.get(), strength.get(), sharpness.get());
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        friends = services.require(Friends.class);
        theme = services.require(ClientTheme.class);
        services.require(Overrides.class).set(OverrideSlots.PLAYER_OUTLINES, this);
        services.require(Overrides.class).set(OverrideSlots.BODY_GLOW, bodyGlow);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        services.require(Overrides.class).clear(OverrideSlots.PLAYER_OUTLINES);
        services.require(Overrides.class).clear(OverrideSlots.BODY_GLOW);
        theme = null;
        friends = null;
        Minecraft.getInstance().execute(PlayerOutlineEffect::release);
    }

    @Override
    public Look look() {
        return current;
    }

    @Override
    public boolean allows(AvatarRenderState avatar) {
        if (variant.value() != Variant.STANDARD) {
            return false;
        }
        var mc = Minecraft.getInstance();
        var self = mc.player;
        if (self == null || mc.level == null || mc.getCameraEntity() != self || avatar.distanceToCameraSq > 400
            || avatar.isInvisible || avatar.isInvisibleToPlayer || avatar.isSpectator) {
            return false;
        }
        if (!(mc.level.getEntity(avatar.id) instanceof Player player) || !player.isAlive()
            || ClientEntities.fakePlayer(player) || self.distanceToSqr(player) > 400) {
            return false;
        }
        return (player != self || !mc.options.getCameraType().isFirstPerson()) && (showFriends.get() || !friends.isFriend(player));
    }
}
