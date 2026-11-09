package dev.kuruma.features.client.totempop;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.input.KeyInputListener;
import dev.kuruma.api.input.KeyInputService;
import dev.kuruma.api.render.TotemParticleService;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.Settings;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.lwjgl.glfw.GLFW;

import java.util.List;
import java.util.Objects;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Soup-compatible TotemPop feature.
 *
 * <p>Pressing the fake-key plays the vanilla totem burst at the local player: 30 totem particles,
 * the totem sound at the configured volume and the floating totem item. The size and alpha settings
 * are retained for the not-yet-ported TotemParticles module.</p>
 */
public final class TotemPopFeature implements Feature {
    /** Stable feature identifier. */
    public static final String ID = "totempop";
    /** Default fake-key GLFW code ({@code P}). */
    public static final int DEFAULT_FAKE_KEY = GLFW.GLFW_KEY_P;

    private final Setting<Float> totemSize;
    private final Setting<Float> totemAlpha;
    private final Setting<Float> totemVolume;
    private final Setting<Integer> fakeTotemKey;
    private final List<Setting<?>> settings;
    private final KeyInputService keyInput;
    private final TotemParticleService totemParticles;
    private final KeyInputListener listener = this::onKey;
    private boolean active;

    /**
     * Creates the TotemPop feature.
     *
     * @param keyInput key dispatcher
     */
    public TotemPopFeature(KeyInputService keyInput, TotemParticleService totemParticles) {
        this.totemSize = Settings.floating("size", 0.4f, 0.1f, 1.0f);
        this.totemAlpha = Settings.floating("alpha", 0.9f, 0.1f, 1.0f);
        this.totemVolume = Settings.floating("volume", 1.0f, 0.0f, 1.0f);
        this.fakeTotemKey = Settings.keyBind("fakekey", DEFAULT_FAKE_KEY);
        this.settings = List.of(totemSize, totemAlpha, totemVolume, fakeTotemKey);
        this.keyInput = Objects.requireNonNull(keyInput, "keyInput");
        this.totemParticles = totemParticles;
    }

    @Override
    public String id() {
        return ID;
    }

    @Override
    public FeatureCategory category() {
        return FeatureCategory.HUD;
    }

    @Override
    public List<Setting<?>> settings() {
        return settings;
    }

    @Override
    public void onRegister() {
        keyInput.addListener(listener);
    }

    @Override
    public void onEnable() {
        active = true;
    }

    @Override
    public void onDisable() {
        active = false;
    }

    private boolean onKey(int key, int action) {
        if (!active || action != GLFW.GLFW_PRESS || key != fakeTotemKey.value()) {
            return false;
        }
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        ClientLevel level = minecraft.level;
        if (minecraft.screen != null || player == null || level == null) {
            return false;
        }
        playTotemEffect(level, player);
        return true;
    }

    private void playTotemEffect(ClientLevel level, LivingEntity entity) {
        if (totemParticles != null && totemParticles.active()) {
            totemParticles.onTotem(entity);
        } else {
            ThreadLocalRandom random = ThreadLocalRandom.current();
            for (int index = 0; index < 30; index++) {
                double x = entity.getX() + (random.nextDouble() - 0.5) * entity.getBbWidth() * 2.0;
                double y = entity.getY() + random.nextDouble() * entity.getBbHeight();
                double z = entity.getZ() + (random.nextDouble() - 0.5) * entity.getBbWidth() * 2.0;
                level.addParticle(
                    ParticleTypes.TOTEM_OF_UNDYING,
                    x,
                    y,
                    z,
                    (random.nextDouble() - 0.5) * 0.4,
                    random.nextDouble() * 0.5,
                    (random.nextDouble() - 0.5) * 0.4
                );
            }
        }
        level.playLocalSound(
            entity.getX(),
            entity.getY(),
            entity.getZ(),
            SoundEvents.TOTEM_USE,
            entity.getSoundSource(),
            totemVolume.value(),
            1.0f,
            false
        );
        if (entity == Minecraft.getInstance().player) {
            Minecraft.getInstance().gameRenderer.displayItemActivation(
                new ItemStack(Items.TOTEM_OF_UNDYING)
            );
        }
    }

    /**
     * Returns the configured fake-key code.
     *
     * @return GLFW key code
     */
    public int fakeKey() {
        return fakeTotemKey.value();
    }
}
