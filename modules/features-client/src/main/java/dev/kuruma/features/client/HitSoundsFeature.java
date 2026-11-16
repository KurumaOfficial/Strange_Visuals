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
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;

/**
 * The reference's HitSounds: a sound of the client's own on each hit (or each critical hit), and
 * the volume of vanilla's sweep, critical and knockback sounds.
 */
public final class HitSoundsFeature extends Feature implements Attacks.Listener {

    /** The hit sounds, in the reference's order, with their names in the client's sounds. */
    public enum HitSound {
        HIT("trinket_hit"), EIGHT_BIT("8bit"), GLASS("glass"), DRUM_BASS("drum_bass"), AIMBOOSTER("aimbooster_hit"),
        PLASTIC("plastic_ball"), BLIP("blip"), POP("pop"), BELL("bell"), BONK("bonk"), BUBBLE("bubble"), GET("get"),
        MAGIC_POK("magic_pok"), OFF("off"), ON("on"), SQUISH("squish");

        final String sound;

        HitSound(String sound) {
            this.sound = sound;
        }
    }

    private final GroupSetting custom = settings().group("customsound");
    private final BooleanSetting enabled = settings().in(custom).bool("enablecustomsound", false);
    private final EnumSetting<HitSound> type =
        settings().in(custom).when(() -> enabled.get()).enumValue("soundtype", HitSound.class, HitSound.HIT);
    private final FloatSetting volume = settings().in(custom).when(() -> enabled.get()).floating("volume", 1, 0.1f, 2);
    private final FloatSetting pitch = settings().in(custom).when(() -> enabled.get()).floating("pitch", 1, 0.5f, 2);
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
        if (!enabled.get() || target == null || onlyCrits.get() && !lastCrit) {
            return;
        }
        sounds.play(type.value().sound, volume.get(), pitch.get());
    }
}
