package dev.kuruma.features.visuals;

import dev.kuruma.api.client.ClientEntities;
import dev.kuruma.api.client.Friends;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.client.PlayerOutlines;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.render.PlayerOutlineEffect;
import java.util.function.Consumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.world.entity.player.Player;

/** A silhouette glow for the visible parts of player models within 20 blocks. */
public final class PlayerOutlinesFeature extends Feature implements PlayerOutlines {

    private final ColorSetting color = settings().color("color", 0xFFFFFFFF);
    private final BooleanSetting showFriends = settings().bool("showfriends", true);
    private final FloatSetting radius = settings().steppedFloat("radius", 1.0f, 0.1f, 5.0f, 0.1f);
    private final FloatSetting strength = settings().steppedFloat("intensity", 2.2f, 0.0f, 10.0f, 0.1f);
    private final FloatSetting sharpness = settings().steppedFloat("sharpness", 1.1f, 0.0f, 5.0f, 0.1f);

    private Look current = settingsLook();
    private Friends friends;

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
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        services.require(Overrides.class).clear(OverrideSlots.PLAYER_OUTLINES);
        friends = null;
        Minecraft.getInstance().execute(PlayerOutlineEffect::release);
    }

    @Override
    public Look look() {
        return current;
    }

    @Override
    public boolean allows(AvatarRenderState avatar) {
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
