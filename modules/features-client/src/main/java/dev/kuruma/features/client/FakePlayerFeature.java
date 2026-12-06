package dev.kuruma.features.client;

import com.mojang.authlib.GameProfile;
import dev.kuruma.api.client.Attacks;
import dev.kuruma.api.client.TotemPops;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.MultiSelectSetting;
import java.util.List;
import java.util.function.Consumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.player.RemotePlayer;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/**
 * The reference's FakePlayer: a copy of the player, seen by this client only, to try targeting,
 * hit effects and totem pops on. Hitting it hurts it by the held weapon's damage (half again on a
 * critical), it can wear netherite, regenerate, be invisible and pop a totem; it is gone once dead.
 *
 * <p>The damage is the player's own attack-damage attribute (weapon, Strength and Weakness), where
 * the reference kept a table of tools; the copy has an id no server hands out, and a UUID of its
 * own (1.21.11 does not draw a second entity with the player's) while wearing the player's skin.
 * The style 4 variant is a display-only snapshot of the player's pose and equipment.
 */
public final class FakePlayerFeature extends Feature implements Attacks.Listener {

    enum Variant { STYLE1, STYLE4 }

    public enum Armor {
        HELMET(EquipmentSlot.HEAD, Items.NETHERITE_HELMET), CHESTPLATE(EquipmentSlot.CHEST, Items.NETHERITE_CHESTPLATE),
        LEGGINGS(EquipmentSlot.LEGS, Items.NETHERITE_LEGGINGS), BOOTS(EquipmentSlot.FEET, Items.NETHERITE_BOOTS);

        final EquipmentSlot slot;
        final net.minecraft.world.item.Item item;

        Armor(EquipmentSlot slot, net.minecraft.world.item.Item item) {
            this.slot = slot;
            this.item = item;
        }
    }

    private static final int FAKE_ID = Integer.MIN_VALUE + 1;
    /** What a totem leaves above the last health point: the eight points of Absorption II. */
    static final float TOTEM_ABSORPTION_POINTS = 8.0f;
    private static final net.minecraft.world.entity.ai.attributes.AttributeModifier TOTEM_ABSORPTION =
        new net.minecraft.world.entity.ai.attributes.AttributeModifier(
            net.minecraft.resources.Identifier.fromNamespaceAndPath("kuruma", "fake_player_totem_absorption"),
            TOTEM_ABSORPTION_POINTS, net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation.ADD_VALUE);
    /** The name above the copy unless the player sets one. */
    static final String DEFAULT_NAME = "[Fake]";

    private final EnumSetting<Variant> variant = settings().enumValue("variant", Variant.class, Variant.STYLE1);
    private final java.util.function.BooleanSupplier training = () -> variant.value() == Variant.STYLE1;
    private final BooleanSetting autoTotem = settings().when(training).bool("autototem", false);
    private final BooleanSetting regen = settings().when(training).bool("regen", true);
    private final BooleanSetting invisibility = settings().when(training).bool("invisibility", false);
    private final MultiSelectSetting<Armor> armor =
        settings().when(training).multiSelect("armor", Armor.class, List.of(Armor.values()), List.of());
    private final dev.kuruma.api.setting.StringSetting nickname =
        settings().when(training).string("nickname", DEFAULT_NAME, 32);
    private final Consumer<Variant> changeVariant = value -> {
        destroy();
        regenTicks = 0;
        deadTicks = 0;
        pending = true;
    };
    private final Consumer<String> changeNickname = value -> {
        if (this.fake != null && variant.value() == Variant.STYLE1) {
            destroy();
            regenTicks = 0;
            deadTicks = 0;
            pending = true;
        }
    };

    private RemotePlayer fake;
    private boolean critical;
    private int regenTicks;
    private int deadTicks;
    private Attacks attacks;
    private TotemPops pops;
    private ServiceRegistry services;
    private boolean pending;

    public FakePlayerFeature() {
        super("fakeplayer", FeatureCategory.CLIENT);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        this.services = services;
        attacks = services.require(Attacks.class);
        pops = services.require(TotemPops.class);
        attacks.addListener(this);
        variant.addListener(changeVariant);
        nickname.addListener(changeNickname);
        pending = true;
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (attacks != null) {
            attacks.removeListener(this);
        }
        variant.removeListener(changeVariant);
        nickname.removeListener(changeNickname);
        attacks = null;
        pending = false;
        destroy();
        regenTicks = 0;
        deadTicks = 0;
    }

    /** The nickname as set, trimmed; the default when it is left empty (the reference falls back the same way). */
    static String displayName(String set) {
        String trimmed = set == null ? "" : set.strip();
        return trimmed.isEmpty() ? DEFAULT_NAME : trimmed;
    }

    private void summon(Minecraft minecraft, LocalPlayer player) {
        destroy();
        // A UUID of its own: the level keeps one entity per UUID and would not draw a second one.
        // The skin and the shown skin layers are still the player's.
        boolean snapshot = variant.value() == Variant.STYLE4;
        String name = snapshot ? "System" : displayName(nickname.value());
        fake = new RemotePlayer(minecraft.level, new GameProfile(java.util.UUID.randomUUID(), name)) {
            @Override
            public net.minecraft.world.entity.player.PlayerSkin getSkin() {
                LocalPlayer self = Minecraft.getInstance().player;
                return self != null ? self.getSkin() : super.getSkin();
            }

            @Override
            public boolean isModelPartShown(net.minecraft.world.entity.player.PlayerModelPart part) {
                LocalPlayer self = Minecraft.getInstance().player;
                return self != null ? self.isModelPartShown(part) : super.isModelPartShown(part);
            }

            @Override
            public boolean isPickable() {
                return !snapshot && super.isPickable();
            }

            /** Uses vanilla's depth-tested nameplate for a non-interactive snapshot. */
            @Override
            public boolean isDiscrete() {
                return snapshot || super.isDiscrete();
            }

            @Override
            public boolean isPushable() {
                return false;
            }
        };
        fake.setId(FAKE_ID);
        fake.addTag(dev.kuruma.api.client.ClientEntities.FAKE_PLAYER_TAG);
        fake.snapTo(player.getX(), player.getY(), player.getZ(), player.getYRot(), player.getXRot());
        fake.setYHeadRot(player.getYHeadRot());
        fake.yBodyRot = player.yBodyRot;
        fake.setHealth(player.getHealth());
        fake.setShiftKeyDown(player.isShiftKeyDown());
        fake.setPose(player.getPose());
        minecraft.level.addEntity(fake);
        if (snapshot) {
            for (EquipmentSlot slot : EquipmentSlot.values()) {
                fake.setItemSlot(slot, player.getItemBySlot(slot).copy());
            }
        } else {
            dress();
        }
    }

    private void destroy() {
        if (fake != null) {
            fake.discard();
            fake = null;
        }
    }

    private void dress() {
        for (Armor piece : Armor.values()) {
            fake.setItemSlot(piece.slot, armor.contains(piece) ? new ItemStack(piece.item) : ItemStack.EMPTY);
        }
    }

    @Override
    public void beforeAttack(Entity target) {
        if (!training.getAsBoolean()) {
            return;
        }
        LocalPlayer player = Minecraft.getInstance().player;
        critical = player != null && player.fallDistance > 0 && !player.onGround() && !player.onClimbable()
            && !player.isInWater() && !player.hasEffect(MobEffects.BLINDNESS) && player.getDeltaMovement().y < 0
            && !player.isPassenger();
    }

    @Override
    public void afterAttack(Entity target) {
        if (training.getAsBoolean() && fake != null && target == fake && fake.hurtTime == 0) {
            hit(Minecraft.getInstance());
        }
    }

    private void hit(Minecraft minecraft) {
        LocalPlayer player = minecraft.player;
        if (player == null || minecraft.level == null) {
            return;
        }
        minecraft.level.playSound(player, fake.getX(), fake.getY(), fake.getZ(), SoundEvents.PLAYER_HURT, SoundSource.PLAYERS, 1, 1);
        fake.handleDamageEvent(minecraft.level.damageSources().generic());
        float damage = player.getMainHandItem().isEmpty() ? 1 : (float) Math.max(0, player.getAttributeValue(Attributes.ATTACK_DAMAGE));
        if (critical) {
            damage *= 1.5f;
            minecraft.level.playSound(player, fake.getX(), fake.getY(), fake.getZ(), SoundEvents.PLAYER_ATTACK_CRIT,
                SoundSource.PLAYERS, 1, 1);
            for (int i = 0; i < 5; i++) {
                double dx = fake.getRandom().nextGaussian() * 0.02;
                double dy = fake.getRandom().nextGaussian() * 0.02;
                double dz = fake.getRandom().nextGaussian() * 0.02;
                minecraft.level.addParticle(ParticleTypes.CRIT, fake.getX() + dx, fake.getY() + fake.getBbHeight() * 0.5 + dy,
                    fake.getZ() + dz, dx, dy, dz);
            }
        }
        if (autoTotem.get() && fake.getOffhandItem().is(Items.TOTEM_OF_UNDYING) && fake.getHealth() + fake.getAbsorptionAmount() <= damage) {
            fake.setHealth(1);
            // The totem's Absorption II: eight points. A client-only copy gets no effect's attribute from a server, so its
            // ceiling on absorption is raised here; at the default ceiling of nothing the eight points were cut to none
            // and the very next hit popped another totem (ADR-0494).
            var ceiling = fake.getAttribute(Attributes.MAX_ABSORPTION);
            if (ceiling != null) {
                ceiling.addOrUpdateTransientModifier(TOTEM_ABSORPTION);
            }
            fake.setAbsorptionAmount(TOTEM_ABSORPTION_POINTS);
            fake.getOffhandItem().shrink(1);
            minecraft.level.playSound(player, fake.getX(), fake.getY(), fake.getZ(), SoundEvents.TOTEM_USE, SoundSource.PLAYERS, 1, 1);
            if (!pops.pop(fake)) {
                minecraft.particleEngine.createTrackingEmitter(fake, ParticleTypes.TOTEM_OF_UNDYING, 30);
            }
            return;
        }
        float absorbed = Math.min(damage, fake.getAbsorptionAmount());
        fake.setAbsorptionAmount(fake.getAbsorptionAmount() - absorbed);
        fake.setHealth(Math.max(0, fake.getHealth() - (damage - absorbed)));
    }

    @Override
    public void onTick(ServiceRegistry services) {
        Minecraft minecraft = Minecraft.getInstance();
        if (!training.getAsBoolean() && fake != null && fake.level() != minecraft.level) {
            services.require(dev.kuruma.api.feature.FeatureCatalog.class).setEnabled(id(), false);
            return;
        }
        if (minecraft.level == null || minecraft.player == null) {
            return;
        }
        if (pending && minecraft.player.isAlive()) {
            pending = false;
            summon(minecraft, minecraft.player);
        }
        if (fake == null || !training.getAsBoolean()) {
            return;
        }
        if (fake.level() != minecraft.level) {
            fake = null;
            return;
        }
        boolean totem = fake.getOffhandItem().is(Items.TOTEM_OF_UNDYING);
        if (autoTotem.get() && !totem) {
            fake.setItemInHand(InteractionHand.OFF_HAND, new ItemStack(Items.TOTEM_OF_UNDYING));
        } else if (!autoTotem.get() && totem) {
            fake.setItemInHand(InteractionHand.OFF_HAND, ItemStack.EMPTY);
        }
        if (regen.get() && ++regenTicks >= 10) {
            regenTicks = 0;
            if (fake.isAlive()) {
                fake.setHealth(Math.min(fake.getHealth() + 10, 20));
            }
        }
        fake.setInvisible(invisibility.get());
        dress();
        if (fake.isDeadOrDying() && ++deadTicks > 10) {
            deadTicks = 0;
            services.require(dev.kuruma.api.feature.FeatureCatalog.class).setEnabled(id(), false);
        }
    }
}
