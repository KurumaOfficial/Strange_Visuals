package dev.kuruma.features.visuals;

import dev.kuruma.api.client.AvatarScale;
import dev.kuruma.api.client.ClientEntities;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.Settings;
import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import java.util.function.Consumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.player.RemotePlayer;

/** Style 4's display-only scale for remote player models. */
public final class PlayerScalerFeature extends Feature implements AvatarScale {

    private final BooleanSetting proportional = settings().bool("proportional", true);
    private final FloatSetting size = size(settings().when(proportional::get), "size");
    private final Settings axes = settings().when(() -> !proportional.get());
    private final FloatSetting x = size(axes, "sizex");
    private final FloatSetting y = size(axes, "sizey");
    private final FloatSetting z = size(axes, "sizez");

    private final IntOpenHashSet visible = new IntOpenHashSet();
    private ClientLevel level;
    private LocalPlayer observer;
    private Factors factors = selectedFactors();

    public PlayerScalerFeature() {
        super("playerscaler", FeatureCategory.VISUALS);
        Consumer<Object> update = ignored -> factors = selectedFactors();
        proportional.addListener(update);
        size.addListener(update);
        x.addListener(update);
        y.addListener(update);
        z.addListener(update);
    }

    private static FloatSetting size(Settings settings, String id) {
        return settings.steppedFloat(id, 0.5f, 0.1f, 3.0f, 0.05f);
    }

    Factors selectedFactors() {
        if (proportional.get()) {
            float uniform = size.get();
            return new Factors(uniform, uniform, uniform);
        }
        return new Factors(x.get(), y.get(), z.get());
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        services.require(Overrides.class).set(OverrideSlots.AVATAR_SCALE, this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        services.require(Overrides.class).clear(OverrideSlots.AVATAR_SCALE);
        visible.clear();
        level = null;
        observer = null;
    }

    @Override
    public void onTick(ServiceRegistry services) {
        Minecraft minecraft = Minecraft.getInstance();
        level = minecraft.level;
        observer = minecraft.player;
        visible.clear();
        if (level == null || observer == null || minecraft.getCameraEntity() != observer) {
            return;
        }
        var players = level.players();
        for (int i = 0; i < players.size(); i++) {
            var player = players.get(i);
            if (player instanceof RemotePlayer && !ClientEntities.fakePlayer(player)
                && !player.isSpectator() && !player.isInvisible() && !player.isInvisibleTo(observer)
                && observer.hasLineOfSight(player)) {
                visible.add(player.getId());
            }
        }
    }

    @Override
    public Factors forPlayer(int entityId) {
        Minecraft minecraft = Minecraft.getInstance();
        return minecraft.level == level && minecraft.player == observer && minecraft.getCameraEntity() == observer
            && visible.contains(entityId) ? factors : null;
    }
}
