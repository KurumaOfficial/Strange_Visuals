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
 * the volume of vanilla's normal, sweep, critical and knockback sounds. Style 2's hit sounds are
 * among the sounds: its five, one of them at random, or a WAV file of the player's own from
 * {@code config/kuruma/hitsounds}; played as style 2 plays them, at its volume in percent, and with
 * only-crits on a critical hit that landed.
 */
public final class HitSoundsFeature extends Feature implements Attacks.Listener {

    private enum Trigger { SWING, CONFIRMED }

    /** The hit sounds, in the reference's order, with their names in the client's sounds. */
    public enum HitSound {
        HIT("trinket_hit"), EIGHT_BIT("8bit"), GLASS("glass"), DRUM_BASS("drum_bass"), AIMBOOSTER("aimbooster_hit"),
        PLASTIC("plastic_ball"), BLIP("blip"), POP("pop"), BELL("bell"), BONK("bonk"), BUBBLE("bubble"), GET("get"),
        MAGIC_POK("magic_pok"), OFF("off"), ON("on"), SQUISH("squish"),
        // WAV, straight to the system's audio, unchanged: the two of the 2.0 snapshot, then style 2's.
        BONES("bones"), PUMPKIN("pumpkin"),
        STYLE2_RANDOM(null), STYLE2_FILE(null), STYLE2_HIT_1("hit1"), STYLE2_HIT_2("hit2"), STYLE2_HIT_3("hit3"),
        STYLE2_HIT_4("hit4"), STYLE2_HIT_5("hit5"),
        // The sixth style's own recordings, also WAV: its nine choices, "Moan" being one of four at random (ADR-0318).
        STYLE6_BELL("style6_bell"), STYLE6_UWU("style6_uwu"), STYLE6_BONK("style6_bonk"), STYLE6_BUBBLE("style6_bubble"),
        STYLE6_POP("style6_pop"), STYLE6_MOAN(null), STYLE6_HIT_1("style6_hit1"), STYLE6_HIT_2("style6_hit2"),
        STYLE6_HIT_3("style6_hit3"),
        // The seventh style's six: game sounds again (Ogg), after the WAV ones (ADR-0415).
        STYLE7_BELL("style7_bell"), STYLE7_BONK("style7_bonk"), STYLE7_BUBBLE("style7_bubble"), STYLE7_POP("style7_pop"),
        STYLE7_UWU("style7_uwu"), STYLE7_VK("style7_vk");

        final String sound;

        HitSound(String sound) {
            this.sound = sound;
        }

        /** Whether it is played as a WAV, at a volume in percent and without a pitch, not as a game sound. */
        boolean wav() {
            return ordinal() >= BONES.ordinal() && ordinal() < STYLE7_BELL.ordinal();
        }
    }

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/hitsounds");
    private static final String[] STYLE2_SOUNDS = {"hit1", "hit2", "hit3", "hit4", "hit5"};
    static final String[] STYLE6_MOANS = {"style6_moan1", "style6_moan2", "style6_moan3", "style6_moan4"};

    private final GroupSetting custom = settings().group("customsound");
    private final BooleanSetting enabled = settings().in(custom).bool("enablecustomsound", false);
    private final EnumSetting<Trigger> trigger = settings().in(custom).when(enabled::get)
        .enumValue("trigger", Trigger.class, Trigger.SWING);
    private final EnumSetting<HitSound> type =
        settings().in(custom).when(() -> enabled.get()).enumValue("soundtype", HitSound.class, HitSound.HIT);
    private final StringSetting file = settings().in(custom)
        .when(() -> enabled.get() && type.value() == HitSound.STYLE2_FILE).string("soundfile", "", 128);
    private final FloatSetting volume = settings().in(custom).when(() -> enabled.get() && !type.value().wav())
        .floating("volume", 1, 0.1f, 2);
    private final FloatSetting pitch = settings().in(custom).when(() -> enabled.get() && !type.value().wav())
        .floating("pitch", 1, 0.5f, 2);
    private final IntSetting wavVolume = settings().in(custom).when(() -> enabled.get() && type.value().wav())
        .integer("wavvolume", 35, 0, 100);
    private final BooleanSetting onlyCrits = settings().in(custom).when(() -> enabled.get()).bool("onlycrits", false);
    private final GroupSetting vanilla = settings().group("vanilla");
    private final FloatSetting hit = settings().in(vanilla).floating("hitvolume", 1, 0, 2);
    private final FloatSetting sweep = settings().in(vanilla).floating("sweepvolume", 1, 0, 2);
    private final FloatSetting crit = settings().in(vanilla).floating("critvolume", 1, 0, 2);
    private final FloatSetting knockback = settings().in(vanilla).floating("knockbackvolume", 1, 0, 2);
    private Overrides overrides;
    private Attacks attacks;
    private Sounds sounds;
    private boolean lastCrit;

    public HitSoundsFeature() {
        super("hitsounds", FeatureCategory.OTHER);
        hit.addListener(ignored -> applyVanillaVolumes());
        sweep.addListener(ignored -> applyVanillaVolumes());
        crit.addListener(ignored -> applyVanillaVolumes());
        knockback.addListener(ignored -> applyVanillaVolumes());
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        overrides = services.require(Overrides.class);
        sounds = services.require(Sounds.class);
        attacks = services.require(Attacks.class);
        attacks.addListener(this);
        applyVanillaVolumes();
    }

    private void applyVanillaVolumes() {
        if (overrides != null) {
            overrides.set(OverrideSlots.ATTACK_VOLUMES, new AttackVolumes(hit.get(), sweep.get(), crit.get(), knockback.get()));
        }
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
        lastCrit = player != null && critical(player);
    }

    @Override
    public void afterAttack(Entity target) {
        if (!enabled.get() || trigger.value() == Trigger.CONFIRMED || target == null) {
            return;
        }
        if (type.value().wav()) {
            // The reference plays on any attack on a living thing; only-crits waits for the hit.
            if (target instanceof LivingEntity && !onlyCrits.get()) {
                playStyle2();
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
        if (!enabled.get()) {
            return;
        }
        boolean criticalDamage = hit.critical() && hit.damaging();
        if (trigger.value() == Trigger.CONFIRMED && (!onlyCrits.get() || criticalDamage)) {
            if (type.value().wav()) {
                playStyle2();
            } else {
                sounds.play(type.value().sound, volume.get(), pitch.get());
            }
        } else if (trigger.value() == Trigger.SWING && type.value().wav() && onlyCrits.get() && criticalDamage) {
            playStyle2();
        }
    }

    private void playStyle2() {
        if (type.value() == HitSound.STYLE2_FILE) {
            String name = file.value().trim();
            Path folder = folder();
            Path chosen = folder.resolve(name).normalize();
            // Only files in the folder: a name cannot reach out of it.
            if (!name.isEmpty() && chosen.startsWith(folder)) {
                sounds.playWavFile(chosen, wavVolume.get());
            }
            return;
        }
        String sound = switch (type.value()) {
            case STYLE2_RANDOM -> STYLE2_SOUNDS[ThreadLocalRandom.current().nextInt(STYLE2_SOUNDS.length)];
            case STYLE6_MOAN -> STYLE6_MOANS[ThreadLocalRandom.current().nextInt(STYLE6_MOANS.length)];
            default -> type.value().sound;
        };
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
