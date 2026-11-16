package dev.kuruma.features.client;

import dev.kuruma.api.client.Attacks;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.OverrideSlots.AttackVolumes;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.client.Sounds;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.api.setting.IntSetting;
import dev.kuruma.api.setting.StringSetting;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The reference's HitSounds: a sound of the client's own on each hit (or each critical hit), and
 * the volume of vanilla's sweep, critical and knockback sounds. Strange Visuals' hit sounds are
 * among the sounds: its five, one of them at random, or a WAV file of the player's own from
 * {@code config/kuruma/hitsounds}; played as Strange plays them, at its volume in percent, and with
 * only-crits on a critical hit that landed.
 */
public final class HitSoundsFeature extends Feature implements Attacks.Listener {

    /** The hit sounds, in the reference's order, with their names in the client's sounds. */
    public enum HitSound {
        HIT("trinket_hit"), EIGHT_BIT("8bit"), GLASS("glass"), DRUM_BASS("drum_bass"), AIMBOOSTER("aimbooster_hit"),
        PLASTIC("plastic_ball"), BLIP("blip"), POP("pop"), BELL("bell"), BONK("bonk"), BUBBLE("bubble"), GET("get"),
        MAGIC_POK("magic_pok"), OFF("off"), ON("on"), SQUISH("squish"),
        // Strange Visuals' sounds: WAV, straight to the system's audio.
        STRANGE_RANDOM(null), STRANGE_FILE(null), STRANGE_HIT_1("hit1"), STRANGE_HIT_2("hit2"), STRANGE_HIT_3("hit3"),
        STRANGE_HIT_4("hit4"), STRANGE_HIT_5("hit5");

        final String sound;

        HitSound(String sound) {
            this.sound = sound;
        }

        boolean strange() {
            return ordinal() >= STRANGE_RANDOM.ordinal();
        }
    }

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/hitsounds");
    private static final String[] STRANGE_SOUNDS = {"hit1", "hit2", "hit3", "hit4", "hit5"};

    private final GroupSetting custom = settings().group("customsound");
    private final BooleanSetting enabled = settings().in(custom).bool("enablecustomsound", false);
    private final EnumSetting<HitSound> type =
        settings().in(custom).when(() -> enabled.get()).enumValue("soundtype", HitSound.class, HitSound.HIT);
    private final StringSetting file = settings().in(custom)
        .when(() -> enabled.get() && type.value() == HitSound.STRANGE_FILE).string("soundfile", "", 128);
    private final FloatSetting volume = settings().in(custom).when(() -> enabled.get() && !type.value().strange())
        .floating("volume", 1, 0.1f, 2);
    private final FloatSetting pitch = settings().in(custom).when(() -> enabled.get() && !type.value().strange())
        .floating("pitch", 1, 0.5f, 2);
    private final IntSetting wavVolume = settings().in(custom).when(() -> enabled.get() && type.value().strange())
        .integer("wavvolume", 35, 0, 100);
    private final BooleanSetting onlyCrits = settings().in(custom).when(() -> enabled.get()).bool("onlycrits", false);
    private final GroupSetting vanilla = settings().group("vanilla");
    private final FloatSetting sweep = settings().in(vanilla).floating("sweepvolume", 1, 0, 2);
    private final FloatSetting crit = settings().in(vanilla).floating("critvolume", 1, 0, 2);
    private final FloatSetting knockback = settings().in(vanilla).floating("knockbackvolume", 1, 0, 2);
    private Overrides overrides;
    private Attacks attacks;
    private Sounds sounds;
    private boolean lastCrit;

    public HitSoundsFeature() {
        super("hitsounds", FeatureCategory.OTHER);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        overrides = services.require(Overrides.class);
        sounds = services.require(Sounds.class);
        attacks = services.require(Attacks.class);
        attacks.addListener(this);
    }

    @Override
    public void onTick(ServiceRegistry services) {
        overrides.set(OverrideSlots.ATTACK_VOLUMES, new AttackVolumes(sweep.get(), crit.get(), knockback.get()));
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (attacks != null) {
            attacks.removeListener(this);
        }
        if (overrides != null) {
            overrides.clear(OverrideSlots.ATTACK_VOLUMES);
        }
        attacks = null;
        overrides = null;
    }

    /** Vanilla's critical-hit test as the client can see it. */
    private static boolean critical(LocalPlayer player) {
        return player.getAttackStrengthScale(0.5f) > 0.9f && player.fallDistance > 0 && !player.onGround()
            && !player.onClimbable() && !player.isInWater() && !player.hasEffect(MobEffects.BLINDNESS)
            && !player.isPassenger() && !player.isSprinting();
    }

    @Override
    public void beforeAttack(Entity target) {
        LocalPlayer player = Minecraft.getInstance().player;
        if (player != null && player.getAttackStrengthScale(0.5f) > 0.9f) {
            lastCrit = critical(player);
        }
    }

    @Override
    public void afterAttack(Entity target) {
        if (!enabled.get() || target == null) {
            return;
        }
        if (type.value().strange()) {
            // The reference plays on any attack on a living thing; only-crits waits for the hit.
            if (target instanceof LivingEntity && !onlyCrits.get()) {
                playStrange();
            }
            return;
        }
        if (onlyCrits.get() && !lastCrit) {
            return;
        }
        sounds.play(type.value().sound, volume.get(), pitch.get());
    }

    @Override
    public void landed(Attacks.Hit hit) {
        if (enabled.get() && type.value().strange() && onlyCrits.get() && hit.critical() && hit.damaging()) {
            playStrange();
        }
    }

    private void playStrange() {
        if (type.value() == HitSound.STRANGE_FILE) {
            String name = file.value().trim();
            Path folder = folder();
            Path chosen = folder.resolve(name).normalize();
            // Only files in the folder: a name cannot reach out of it.
            if (!name.isEmpty() && chosen.startsWith(folder)) {
                sounds.playWavFile(chosen, wavVolume.get());
            }
            return;
        }
        String sound = type.value() == HitSound.STRANGE_RANDOM
            ? STRANGE_SOUNDS[ThreadLocalRandom.current().nextInt(STRANGE_SOUNDS.length)] : type.value().sound;
        sounds.playWav(sound, wavVolume.get());
    }

    /** Where the player's own WAV hit sounds are kept, made when first needed. */
    static Path folder() {
        Path folder = Minecraft.getInstance().gameDirectory.toPath().resolve("config").resolve("kuruma").resolve("hitsounds")
            .toAbsolutePath().normalize();
        try {
            Files.createDirectories(folder);
        } catch (IOException e) {
            // Playing then finds no file, as with a wrong name.
            LOGGER.warn("Failed to make the hit sounds folder {}", folder, e);
        }
        return folder;
    }
}
