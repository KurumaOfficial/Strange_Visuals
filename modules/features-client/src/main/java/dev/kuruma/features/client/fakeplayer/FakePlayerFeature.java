package dev.kuruma.features.client.fakeplayer;

import com.mojang.authlib.GameProfile;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.features.client.combat.CriticalHit;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Soup-compatible FakePlayer feature.
 *
 * <p>Disabled by default. Spawns a client-side training dummy at the local player's position.
 * Attacks are intercepted by the Fabric attack callback (returning {@code FAIL} cancels the
 * packet), damage is simulated locally, and the four Soup settings control armor, regeneration,
 * invisibility and the offhand totem.</p>
 */
public final class FakePlayerFeature implements Feature {
    /** Stable feature identifier. */
    public static final String ID = "fakeplayer";

    private final FakePlayerSettings settings;
    private final FeatureCatalog catalog;
    private static int nextClientEntityId = -1;
    private FakePlayerEntity fakePlayer;
    private ItemStack helmet;
    private ItemStack chestplate;
    private ItemStack leggings;
    private ItemStack boots;
    private int regenTicks;
    private int deathTicks;
    private boolean active;

    /**
     * Creates the FakePlayer feature.
     *
     * @param catalog live feature catalog used to disable the module after a dummy death, matching
     *                Soup's {@code setState(false)}
     */
    public FakePlayerFeature(FeatureCatalog catalog) {
        this.settings = new FakePlayerSettings();
        this.catalog = Objects.requireNonNull(catalog, "catalog");
    }

    @Override
    public String id() {
        return ID;
    }

    @Override
    public FeatureCategory category() {
        return FeatureCategory.CLIENT;
    }

    @Override
    public List<Setting<?>> settings() {
        return settings.all();
    }

    @Override
    public void onRegister() {
        AttackEntityCallback.EVENT.register((player, world, hand, entity, hitResult) -> {
            Minecraft minecraft = Minecraft.getInstance();
            if (!active
                || fakePlayer == null
                || entity != fakePlayer
                || player != minecraft.player) {
                return InteractionResult.PASS;
            }
            hit(player, CriticalHit.isCritical(player));
            return InteractionResult.FAIL;
        });
    }

    @Override
    public void onEnable() {
        active = true;
        spawn();
    }

    @Override
    public void onDisable() {
        active = false;
        remove();
        regenTicks = 0;
        deathTicks = 0;
    }

    @Override
    public void onTick() {
        if (!active) {
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.level == null || minecraft.player == null) {
            remove();
            return;
        }
        if (fakePlayer != null
            && (fakePlayer.isRemoved() || fakePlayer.level() != minecraft.level)) {
            fakePlayer = null;
        }
        if (fakePlayer == null) {
            return;
        }
        if (fakePlayer.isDeadOrDying()) {
            deathTicks++;
            if (deathTicks > 10) {
                handleDeath();
            }
            return;
        }
        applySettings();
        if (settings.regeneration()) {
            regenTicks++;
            if (regenTicks >= 10) {
                regenTicks = 0;
                fakePlayer.setHealth(Math.min(fakePlayer.getHealth() + 10.0f, 20.0f));
            }
        }
    }

    /**
     * Disables the feature after the dummy's death animation, matching Soup's
     * {@code setState(false)} path. The normal lifecycle removes the entity and resets counters.
     */
    void handleDeath() {
        catalog.setEnabled(ID, false);
    }

    private static UUID fakeUuid(UUID owner) {
        return UUID.nameUUIDFromBytes(
            ("kuruma:fakeplayer:" + owner).getBytes(StandardCharsets.UTF_8)
        );
    }

    static int allocateClientEntityId() {
        return nextClientEntityId--;
    }

    private void spawn() {
        Minecraft minecraft = Minecraft.getInstance();
        ClientLevel level = minecraft.level;
        LocalPlayer player = minecraft.player;
        if (level == null || player == null) {
            return;
        }
        FakePlayerEntity fake = new FakePlayerEntity(
            level,
            new GameProfile(fakeUuid(player.getUUID()), "[Fake]")
        );
        // Client-only entities must not share the server's positive entity-ID space. Otherwise a
        // later ClientboundSetEntityDataPacket for a server entity with the same numeric ID is
        // applied to this entity and can fail with an incompatible data-item type. Vanilla never
        // sends negative IDs, so a descending client-side counter is collision-free.
        fake.setId(allocateClientEntityId());
        fake.setPos(player.getX(), player.getY(), player.getZ());
        fake.setYRot(player.getYRot());
        fake.setXRot(player.getXRot());
        fake.setYHeadRot(player.getYHeadRot());
        fake.setYBodyRot(player.yBodyRot);
        fake.setOldPosAndRot();
        fake.setNoGravity(true);
        fake.noPhysics = true;
        fake.setHealth(Math.min(player.getHealth(), 20.0f));
        fake.setRemainingFireTicks(player.getRemainingFireTicks());
        fake.setShiftKeyDown(player.isShiftKeyDown());
        fake.setPose(player.getPose());
        this.helmet = new ItemStack(Items.NETHERITE_HELMET);
        this.chestplate = new ItemStack(Items.NETHERITE_CHESTPLATE);
        this.leggings = new ItemStack(Items.NETHERITE_LEGGINGS);
        this.boots = new ItemStack(Items.NETHERITE_BOOTS);
        this.fakePlayer = fake;
        this.regenTicks = 0;
        this.deathTicks = 0;
        applySettings();
        level.addEntity(fake);
    }

    private void remove() {
        if (fakePlayer != null) {
            fakePlayer.discard();
            fakePlayer = null;
        }
    }

    private void applySettings() {
        if (fakePlayer == null) {
            return;
        }
        fakePlayer.setInvisible(settings.invisibility());
        fakePlayer.setItemSlot(
            EquipmentSlot.HEAD,
            settings.armorPiece(FakeArmorPiece.HELMET) ? helmet : ItemStack.EMPTY
        );
        fakePlayer.setItemSlot(
            EquipmentSlot.CHEST,
            settings.armorPiece(FakeArmorPiece.CHESTPLATE) ? chestplate : ItemStack.EMPTY
        );
        fakePlayer.setItemSlot(
            EquipmentSlot.LEGS,
            settings.armorPiece(FakeArmorPiece.LEGGINGS) ? leggings : ItemStack.EMPTY
        );
        fakePlayer.setItemSlot(
            EquipmentSlot.FEET,
            settings.armorPiece(FakeArmorPiece.BOOTS) ? boots : ItemStack.EMPTY
        );
        ItemStack offhand = fakePlayer.getOffhandItem();
        if (settings.autoTotem()) {
            if (!offhand.is(Items.TOTEM_OF_UNDYING)) {
                fakePlayer.setItemSlot(
                    EquipmentSlot.OFFHAND,
                    new ItemStack(Items.TOTEM_OF_UNDYING)
                );
            }
        } else if (offhand.is(Items.TOTEM_OF_UNDYING)) {
            fakePlayer.setItemSlot(EquipmentSlot.OFFHAND, ItemStack.EMPTY);
        }
    }

    private void hit(Player attacker, boolean crit) {
        if (fakePlayer == null || fakePlayer.isDeadOrDying()) {
            return;
        }
        float damage = damageFor(attacker, crit);
        ClientLevel level = (ClientLevel) fakePlayer.level();
        level.playSound(
            attacker,
            fakePlayer.getX(),
            fakePlayer.getY(),
            fakePlayer.getZ(),
            SoundEvents.PLAYER_ATTACK_STRONG,
            SoundSource.PLAYERS,
            1.0f,
            1.0f
        );
        if (crit) {
            level.playSound(
                attacker,
                fakePlayer.getX(),
                fakePlayer.getY(),
                fakePlayer.getZ(),
                SoundEvents.PLAYER_ATTACK_CRIT,
                SoundSource.PLAYERS,
                1.0f,
                1.0f
            );
            spawnCritParticles(level);
        }
        fakePlayer.hurtTime = 10;
        fakePlayer.hurtDuration = 10;
        if (settings.autoTotem()
            && fakePlayer.getOffhandItem().is(Items.TOTEM_OF_UNDYING)
            && fakePlayer.getHealth() + fakePlayer.getAbsorptionAmount() <= damage) {
            fakePlayer.setHealth(1.0f);
            fakePlayer.setAbsorptionAmount(8.0f);
            fakePlayer.getOffhandItem().shrink(1);
            level.playSound(
                attacker,
                fakePlayer.getX(),
                fakePlayer.getY(),
                fakePlayer.getZ(),
                SoundEvents.TOTEM_USE,
                SoundSource.PLAYERS,
                1.0f,
                1.0f
            );
            spawnTotemParticles(level);
            return;
        }
        float remaining = damage;
        float absorption = fakePlayer.getAbsorptionAmount();
        if (absorption > 0.0f) {
            float absorbed = Math.min(remaining, absorption);
            fakePlayer.setAbsorptionAmount(absorption - absorbed);
            remaining -= absorbed;
        }
        fakePlayer.setHealth(Math.max(0.0f, fakePlayer.getHealth() - remaining));
    }

    private static float damageFor(Player player, boolean crit) {
        ItemStack weapon = player.getMainHandItem();
        float base = weapon.isEmpty() ? 1.0f : FakePlayerDamage.forItem(weapon.getItem());
        MobEffectInstance strength = player.getEffect(MobEffects.STRENGTH);
        MobEffectInstance weakness = player.getEffect(MobEffects.WEAKNESS);
        return FakePlayerDamage.applyBonuses(
            base,
            strength == null ? -1 : strength.getAmplifier(),
            weakness == null ? -1 : weakness.getAmplifier(),
            crit
        );
    }

    private void spawnCritParticles(ClientLevel level) {
        ThreadLocalRandom random = ThreadLocalRandom.current();
        double centerY = fakePlayer.getY() + fakePlayer.getBbHeight() * 0.5;
        for (int i = 0; i < 5; i++) {
            double dx = random.nextGaussian() * 0.02;
            double dy = random.nextGaussian() * 0.02;
            double dz = random.nextGaussian() * 0.02;
            level.addParticle(
                ParticleTypes.CRIT,
                fakePlayer.getX() + dx,
                centerY + dy,
                fakePlayer.getZ() + dz,
                dx,
                dy,
                dz
            );
        }
    }

    private void spawnTotemParticles(ClientLevel level) {
        ThreadLocalRandom random = ThreadLocalRandom.current();
        double centerY = fakePlayer.getY() + fakePlayer.getBbHeight() * 0.5;
        for (int i = 0; i < 30; i++) {
            double dx = (random.nextDouble() - 0.5) * 0.8;
            double dy = (random.nextDouble() - 0.5) * 1.2;
            double dz = (random.nextDouble() - 0.5) * 0.8;
            level.addParticle(
                ParticleTypes.TOTEM_OF_UNDYING,
                fakePlayer.getX() + dx,
                centerY + dy,
                fakePlayer.getZ() + dz,
                dx * 0.4,
                dy * 0.4,
                dz * 0.4
            );
        }
    }
}
