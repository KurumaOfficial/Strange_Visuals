package dev.kuruma.features.hud;

import dev.kuruma.api.anim.Tween;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.CachedFormat;
import dev.kuruma.api.hud.Style6BlurSetting;
import dev.kuruma.api.hud.Hud;
import dev.kuruma.api.hud.HudElements;
import dev.kuruma.api.hud.InfoCardView;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.FloatSetting;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.core.HolderLookup;

/**
 * Fall Damage of style 6's 2.0 reference: while the player falls, a card with the height fallen so far
 * and what the landing would cost - in health points, or "lethal" when it would take all the health and
 * absorption there is. The damage is the game's own: the fall past the safe distance, the fall damage
 * attribute, then Resistance and the protection of the worn armour (Feather Falling counts three a
 * level, Protection one), which armour points do not reduce because a fall bypasses armour.
 *
 * <p>The card is drawn from what the player already knows - how far they have fallen - and does not look
 * at the ground below, so it reveals nothing hidden.
 */
public final class FallDamageFeature extends Feature implements InfoCardView {
    /** The fall and the damage texts, rebuilt only when their numbers change (P-16). */
    private final CachedFormat distanceText = new CachedFormat(Locale.ROOT, "%.1f");
    private float shownDamage = Float.NaN;
    private String damageText = "";


    /** The card shows from this much fall: the first point of damage is not far off. */
    static final double SHOW_FROM = 1.5;
    /** Seconds to fade in and out. */
    static final double SHOW = 0.15;
    static final double HIDE = 0.3;

    private final FloatSetting scale = settings().steppedFloat("scale", 1.0f, 0.8f, 2.0f, 0.1f);
    private final Style6BlurSetting style6Blur = new Style6BlurSetting(settings());
    private final Tween shown = new Tween(0);
    private LocalizationService lang;
    private boolean falling;
    private String value = "0.0";
    private String detail = "";
    private float danger;
    private float appear;

    public FallDamageFeature() {
        super("falldamage", FeatureCategory.HUD);
    }

    @Override
    public void onInstalled(ServiceRegistry services) {
        style6Blur.install(services);
    }

    @Override
    public boolean style6Blur() {
        return style6Blur.get();
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        lang = services.require(LocalizationService.class);
        reset();
        services.require(Hud.class).show(HudElements.FALL_DAMAGE, this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        services.require(Hud.class).hide(HudElements.FALL_DAMAGE);
        reset();
    }

    private void reset() {
        falling = false;
        value = "0.0";
        detail = "";
        danger = 0;
        appear = 0;
        shown.set(0);
    }

    /**
     * The damage of a fall of {@code distance} past {@code safe} with the attribute {@code multiplier}: the
     * game's {@code calculateFallDamage} for a multiplier argument of 1.
     */
    static int rawDamage(double distance, double safe, double multiplier) {
        return Mth.floor((distance + 1.0E-6 - safe) * multiplier);
    }

    /**
     * What a hit of {@code damage} leaves after Resistance and enchantment protection, as the game
     * applies them one after the other.
     *
     * @param resistance the Resistance amplifier, -1 without the effect
     * @param protection the points of enchantment protection of the armour, capped at 20 as the game caps them
     */
    static float reduced(float damage, int resistance, float protection) {
        float left = damage;
        if (resistance >= 0) {
            left = Math.max(left * (25 - (resistance + 1) * 5) / 25f, 0);
        }
        return left * (1 - Math.clamp(protection, 0, 20) / 25f);
    }

    /** The damage as the card writes it: whole points without a tail, otherwise one decimal. */
    static String points(float damage) {
        return damage == Math.rint(damage) ? Integer.toString((int) damage)
            : String.format(Locale.ROOT, "%.1f", damage);
    }

    @Override
    public void onTick(ServiceRegistry services) {
        LocalPlayer player = Minecraft.getInstance().player;
        falling = player != null && !player.onGround() && !player.getAbilities().flying && !player.isFallFlying()
            && !player.isPassenger() && !player.isInWater() && !player.onClimbable()
            && player.fallDistance > SHOW_FROM;
        if (!falling) {
            return;
        }
        double distance = player.fallDistance;
        int raw = rawDamage(distance, player.getAttributeValue(Attributes.SAFE_FALL_DISTANCE),
            player.getAttributeValue(Attributes.FALL_DAMAGE_MULTIPLIER));
        var resistance = player.getEffect(MobEffects.RESISTANCE);
        float left = reduced(Math.max(raw, 0), resistance == null ? -1 : resistance.getAmplifier(), protection(player));
        float life = player.getHealth() + player.getAbsorptionAmount();
        value = distanceText.of(distance);
        boolean lethal = left >= life && left > 0;
        if (Float.compare(left, shownDamage) != 0) {
            shownDamage = left;
            damageText = "-" + points(left) + " HP";
        }
        detail = left <= 0 ? "" : lethal ? lang.get("feature.falldamage.lethal") : damageText;
        danger = left <= 0 ? 0 : Math.clamp(left / Math.max(life, 1), 0, 1);
    }

    /** The enchantment protection the worn armour gives against a fall. */
    private static float protection(LocalPlayer player) {
        HolderLookup.RegistryLookup<Enchantment> enchantments =
            player.level().registryAccess().lookupOrThrow(Registries.ENCHANTMENT);
        Holder<Enchantment> featherFalling = enchantments.getOrThrow(Enchantments.FEATHER_FALLING);
        Holder<Enchantment> general = enchantments.getOrThrow(Enchantments.PROTECTION);
        float total = 0;
        for (EquipmentSlot slot : new EquipmentSlot[] {EquipmentSlot.FEET, EquipmentSlot.LEGS, EquipmentSlot.CHEST,
            EquipmentSlot.HEAD}) {
            ItemStack stack = player.getItemBySlot(slot);
            total += 3 * EnchantmentHelper.getItemEnchantmentLevel(featherFalling, stack)
                + EnchantmentHelper.getItemEnchantmentLevel(general, stack);
        }
        return total;
    }

    @Override
    public void frame(long nowMillis) {
        double target = falling ? 1 : 0;
        if (shown.target() != target) {
            shown.to(target, falling ? SHOW : HIDE, Tween.OUT_QUART, nowMillis);
        }
        appear = shown.value(nowMillis);
    }

    /** Drawn while the player falls and while the card fades out; {@link #frame} keeps the fade. */
    @Override
    public boolean hasContent() {
        return falling || appear > 0;
    }

    @Override
    public float appear() {
        return appear;
    }

    @Override
    public ItemStack icon() {
        return ICON;
    }

    private static final ItemStack ICON = new ItemStack(Items.IRON_BOOTS);

    @Override
    public String value() {
        return value;
    }

    @Override
    public String detail() {
        return detail;
    }

    @Override
    public float danger() {
        return danger;
    }

    @Override
    public float scale() {
        return scale.get();
    }
}
