package dev.kuruma.features.visuals;

import dev.kuruma.api.client.MarkRange;
import dev.kuruma.api.client.OverrideSlots.EffectLimits;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.api.setting.IntSetting;
import dev.kuruma.api.setting.Settings;
import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownEnderpearl;

/** A short depth-tested star trail emitted at visible positions of the local player's pearls. */
final class PearlTrail {

    static final double RANGE = MarkRange.BLOCKS;

    private final GroupSetting group;
    private final BooleanSetting rainbow;
    private final ColorSetting color;
    private final IntSetting spawnRate;
    private final FloatSetting size;
    private final FloatSetting lifetime;
    private final FloatSetting spread;
    private final FloatSetting gravity;
    private final FloatSetting fadeSpeed;

    private final Style4Particles stars = new Style4Particles(1000);
    private IntOpenHashSet seen = new IntOpenHashSet();
    private IntOpenHashSet current = new IntOpenHashSet();
    private LocalPlayer player;
    private ClientLevel level;

    PearlTrail(Settings settings) {
        group = settings.group("style4pearls", true, false);
        Settings options = settings.in(group);
        rainbow = options.bool("pearlrainbow", false);
        color = options.when(() -> !rainbow.get()).color("pearlcolor", 0xFF78B3FF);
        spawnRate = options.integer("pearlspawnrate", 10, 1, 10);
        size = options.steppedFloat("pearlsize", 0.3f, 0.05f, 0.5f, 0.01f);
        lifetime = options.steppedFloat("pearllifetime", 0.5f, 0.5f, 3.0f, 0.1f);
        spread = options.steppedFloat("pearlspread", 0.2f, 0.01f, 0.2f, 0.01f);
        gravity = options.steppedFloat("pearlgravity", 0.008f, 0.0f, 0.03f, 0.001f);
        fadeSpeed = options.steppedFloat("pearlfadespeed", 2.0f, 0.3f, 2.0f, 0.1f);
        group.addListener(enabled -> {
            if (!enabled) {
                clear();
            }
        });
    }

    void clear() {
        seen.clear();
        current.clear();
        stars.clear();
        level = null;
        player = null;
    }

    void tick(Minecraft minecraft, EffectLimits limits) {
        if (!group.get()) {
            return;
        }
        int count = limits.particles(spawnRate.get());
        LocalPlayer self = minecraft.player;
        ClientLevel world = minecraft.level;
        if (self == null || world == null || count == 0 || minecraft.getCameraEntity() != self) {
            clear();
            return;
        }
        if (player != self || level != world) {
            clear();
            player = self;
            level = world;
        }

        current.clear();
        for (ThrownEnderpearl pearl : world.getEntitiesOfClass(ThrownEnderpearl.class, self.getBoundingBox().inflate(RANGE))) {
            if (pearl.getOwner() != self || pearl.distanceToSqr(self) > RANGE * RANGE || pearl.isInvisible()
                || !self.hasLineOfSight(pearl)) {
                continue;
            }
            current.add(pearl.getId());
            if (seen.contains(pearl.getId())) {
                stars.leaveTrail(pearl.position(), count, spread.get(), gravity.get(), 0.0f);
            }
        }
        IntOpenHashSet spare = seen;
        seen = current;
        current = spare;
    }

    void render(Minecraft minecraft, WorldRender.Context context, EffectLimits limits) {
        if (group.get() && player != null && player == minecraft.player && level == minecraft.level
            && minecraft.getCameraEntity() == player && !limits.skipModuleParticles()) {
            stars.render(context, minecraft.gameRenderer.getMainCamera(), lifetime.get(), size.get(),
                fadeSpeed.get(), color.get(), rainbow.get(), !limits.skipTrailBloom());
        }
    }
}
