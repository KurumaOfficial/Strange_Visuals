package dev.kuruma.features.visuals;

import dev.kuruma.api.client.ClientEntities;
import dev.kuruma.api.client.Friends;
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
import dev.kuruma.render.PlayerOutlineEffect;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.world.entity.player.Player;

/**
 * A glow for players within 20 blocks: a silhouette glow for the visible parts of their models, or
 * a soft aura of light behind them ({@link PlayerAura}).
 */
public final class PlayerOutlinesFeature extends Feature implements PlayerOutlines, WorldRender.Listener {

    /** How the glow is drawn. */
    public enum Mode { SILHOUETTE, AURA }

    private final EnumSetting<Mode> mode = settings().enumValue("mode", Mode.class, Mode.SILHOUETTE);
    private final BooleanSupplier silhouette = () -> mode.value() == Mode.SILHOUETTE;
    private final BooleanSupplier aura = () -> mode.value() == Mode.AURA;
    private final ColorSetting color = settings().when(silhouette).color("color", 0xFFFFFFFF);
    private final ColorSetting auraColor = settings().when(aura).color("auracolor", 0xD2FFE860);
    private final BooleanSetting auraOthers = settings().when(aura).bool("auraothers", false);
    private final BooleanSetting showFriends = settings().when(() -> silhouette.getAsBoolean() || auraOthers.get())
        .bool("showfriends", true);
    private final FloatSetting radius = settings().when(silhouette).steppedFloat("radius", 1.0f, 0.1f, 5.0f, 0.1f);
    private final FloatSetting strength = settings().when(silhouette).steppedFloat("intensity", 2.2f, 0.0f, 10.0f, 0.1f);
    private final FloatSetting sharpness = settings().when(silhouette).steppedFloat("sharpness", 1.1f, 0.0f, 5.0f, 0.1f);

    private final PlayerAura auras = new PlayerAura();
    private Look current = settingsLook();
    private Friends friends;
    private WorldRender world;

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
        services.require(Overrides.class).set(OverrideSlots.PLAYER_OUTLINES, this);
        world = services.require(WorldRender.class);
        world.addListener(this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        services.require(Overrides.class).clear(OverrideSlots.PLAYER_OUTLINES);
        if (world != null) {
            world.removeListener(this);
        }
        world = null;
        friends = null;
        Minecraft.getInstance().execute(PlayerOutlineEffect::release);
    }

    @Override
    public Look look() {
        return current;
    }

    @Override
    public void render(WorldRender.Context context) {
        if (mode.value() == Mode.AURA && friends != null) {
            auras.render(context, auraColor.get(), auraOthers.get(), showFriends.get(), friends);
        }
    }

    @Override
    public boolean allows(AvatarRenderState avatar) {
        if (mode.value() != Mode.SILHOUETTE) {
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
