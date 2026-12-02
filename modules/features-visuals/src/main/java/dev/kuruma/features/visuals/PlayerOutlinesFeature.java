package dev.kuruma.features.visuals;

import dev.kuruma.api.client.BodyGlow;
import dev.kuruma.api.client.ClientEntities;
import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.Friends;
import dev.kuruma.api.client.MarkRange;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.client.PlayerOutlines;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.client.WorldRender;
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
 * Glow for visible entities within 20 blocks: a player silhouette, a player aura, the sixth
 * style's glow along living entities' model parts or a mask glow around visible players
 * (ADR-0210).
 */
public final class PlayerOutlinesFeature extends Feature implements PlayerOutlines, WorldRender.Listener {

    /** How the glow is drawn. */
    public enum Mode { SILHOUETTE, AURA, STYLE6, GLOW }

    private final EnumSetting<Mode> mode = settings().enumValue("mode", Mode.class, Mode.SILHOUETTE);
    private final GroupSetting style6Group = settings().when(() -> mode.value() == Mode.STYLE6)
        .group("style6");
    private final FloatSetting style6Size = settings().in(style6Group).steppedFloat("style6size", 2.3f, 1.5f, 3.0f, 0.1f);
    private final FloatSetting style6Alpha = settings().in(style6Group).steppedFloat("style6alpha", 1.0f, 0.0f, 1.0f, 0.01f);
    private final BooleanSetting style6ClientColor = settings().in(style6Group).bool("style6clientcolor", true);
    private final ColorSetting style6Color = settings().in(style6Group).when(() -> !style6ClientColor.get())
        .color("style6color", 0xFFFFFFFF);
    private final BooleanSupplier silhouette = () -> mode.value() == Mode.SILHOUETTE;
    private final BooleanSupplier aura = () -> mode.value() == Mode.AURA;
    private final BooleanSupplier glow = () -> mode.value() == Mode.GLOW;
    private final BooleanSetting glowClientColor = settings().when(glow).bool("glowclientcolor", true);
    private final ColorSetting glowColor = settings().when(() -> glow.getAsBoolean() && !glowClientColor.get())
        .color("glowcolor", 0xFFFFFFFF);
    private final FloatSetting glowStrength = settings().when(glow).steppedFloat("glowstrength", 1.0f, 0.0f, 3.0f, 0.05f);
    private final ColorSetting color = settings().when(silhouette).color("color", 0xFFFFFFFF);
    private final ColorSetting auraColor = settings().when(aura).color("auracolor", 0xD2FFE860);
    private final BooleanSetting auraOthers = settings().when(aura).bool("auraothers", false);
    private final BooleanSetting showFriends = settings().when(() -> silhouette.getAsBoolean() || glow.getAsBoolean()
            || aura.getAsBoolean() && auraOthers.get())
        .bool("showfriends", true);
    private final FloatSetting radius = settings().when(silhouette).steppedFloat("radius", 1.0f, 0.1f, 5.0f, 0.1f);
    private final FloatSetting strength = settings().when(silhouette).steppedFloat("intensity", 2.2f, 0.0f, 10.0f, 0.1f);
    private final FloatSetting sharpness = settings().when(silhouette).steppedFloat("sharpness", 1.1f, 0.0f, 5.0f, 0.1f);

    private final PlayerAura auras = new PlayerAura();
    private Look current = settingsLook();
    private Friends friends;
    private WorldRender world;
    private ClientTheme theme;
    private final BodyGlow bodyGlow = new BodyGlow() {
        @Override
        public boolean allows(LivingEntity entity) {
            if (mode.value() != Mode.STYLE6 || !entity.isAlive() || entity.isSpectator()) {
                return false;
            }
            var game = Minecraft.getInstance();
            var player = game.player;
            return player != null && game.getCameraEntity() == player && entity.level() == player.level()
                && MarkRange.within(player.distanceToSqr(entity)) && !entity.isInvisibleTo(player)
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
        world = services.require(WorldRender.class);
        world.addListener(this);
        services.require(Overrides.class).set(OverrideSlots.BODY_GLOW, bodyGlow);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        services.require(Overrides.class).clear(OverrideSlots.PLAYER_OUTLINES);
        if (world != null) {
            world.removeListener(this);
        }
        world = null;
        services.require(Overrides.class).clear(OverrideSlots.BODY_GLOW);
        theme = null;
        friends = null;
        Minecraft.getInstance().execute(PlayerOutlineEffect::release);
    }

    @Override
    public Look look() {
        return mode.value() == Mode.GLOW ? glowLook() : current;
    }

    /** The mask glow's tint and strength; the client colour follows the theme as it changes. */
    private Look glowLook() {
        int tint = glowClientColor.get() && theme != null ? theme.accent() | 0xFF000000 : glowColor.get();
        return new Look(tint, 0f, glowStrength.get(), 0f, true);
    }

    @Override
    public void render(WorldRender.Context context) {
        if (mode.value() == Mode.AURA && friends != null) {
            auras.render(context, auraColor.get(), auraOthers.get(), showFriends.get(), friends);
        }
    }

    @Override
    public boolean allows(AvatarRenderState avatar) {
        if (mode.value() != Mode.SILHOUETTE && mode.value() != Mode.GLOW) {
            return false;
        }
        var mc = Minecraft.getInstance();
        var self = mc.player;
        if (self == null || mc.level == null || mc.getCameraEntity() != self
            || avatar.distanceToCameraSq > MarkRange.SQUARED || avatar.isInvisible || avatar.isInvisibleToPlayer || avatar.isSpectator) {
            return false;
        }
        if (!(mc.level.getEntity(avatar.id) instanceof Player player) || !player.isAlive()
            || ClientEntities.fakePlayer(player) || self.distanceToSqr(player) > MarkRange.SQUARED) {
            return false;
        }
        return (player != self || !mc.options.getCameraType().isFirstPerson()) && (showFriends.get() || !friends.isFriend(player));
    }
}
