package dev.kuruma.features.hud;

import dev.kuruma.api.client.KeyPresses;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.KeyBindSetting;
import net.minecraft.client.Minecraft;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import java.util.function.IntPredicate;
import org.lwjgl.glfw.GLFW;

/**
 * The reference's TotemPop: a smaller pop-up totem, a quieter totem sound, and a key that plays a
 * pretend totem pop on the player to preview them (the press is not passed on to vanilla). The reference also faded the pop-up totem;
 * 1.21.11 submits it through the item renderer, which has no opacity, so that setting is not
 * ported.
 */
public final class TotemPopFeature extends Feature {

    private final FloatSetting size = settings().floating("size", 0.4f, 0.1f, 1);
    private final FloatSetting volume = settings().floating("volume", 1, 0, 1);
    private final KeyBindSetting fakeKey = settings().keyBind("fakekey", GLFW.GLFW_KEY_P);
    private final IntPredicate keyListener = this::keyPressed;
    private Overrides overrides;
    private KeyPresses keys;
    private dev.kuruma.api.client.TotemPops pops;

    public TotemPopFeature() {
        super("totempop", FeatureCategory.HUD);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        overrides = services.require(Overrides.class);
        keys = services.require(KeyPresses.class);
        pops = services.require(dev.kuruma.api.client.TotemPops.class);
        keys.addListener(keyListener);
    }

    private boolean keyPressed(int code) {
        if (code != fakeKey.get() || code == GLFW.GLFW_KEY_UNKNOWN) {
            return false;
        }
        fakePop(Minecraft.getInstance(), pops);
        return true;
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (overrides != null) {
            overrides.clear(OverrideSlots.TOTEM_SIZE);
            overrides.clear(OverrideSlots.TOTEM_VOLUME);
        }
        overrides = null;
        if (keys != null) {
            keys.removeListener(keyListener);
        }
        keys = null;
    }

    @Override
    public void onTick(ServiceRegistry services) {
        overrides.set(OverrideSlots.TOTEM_SIZE, size.get());
        overrides.set(OverrideSlots.TOTEM_VOLUME, volume.get());
    }

    /** A pop on the player as the game shows one; a particles feature may draw in vanilla's place. */
    private static void fakePop(Minecraft minecraft, dev.kuruma.api.client.TotemPops pops) {
        var player = minecraft.player;
        if (player == null || minecraft.level == null) {
            return;
        }
        if (!pops.pop(player)) {
            minecraft.particleEngine.createTrackingEmitter(player, ParticleTypes.TOTEM_OF_UNDYING, 30);
        }
        minecraft.level.playLocalSound(player.getX(), player.getY(), player.getZ(), SoundEvents.TOTEM_USE,
            player.getSoundSource(), 1.0f, 1.0f, false);
        minecraft.gameRenderer.displayItemActivation(new ItemStack(Items.TOTEM_OF_UNDYING));
    }
}
