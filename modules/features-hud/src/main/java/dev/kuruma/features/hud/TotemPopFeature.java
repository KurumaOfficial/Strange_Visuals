package dev.kuruma.features.hud;

import dev.kuruma.api.client.KeyPresses;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.KeyBindSetting;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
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
 * ported. With it, Strange Visuals' Totem Pop Counter: a chat line for each pop with the count, or
 * the sixth style's Totem Tracker (ADR-0100): a line only for someone the player attacked in the last
 * five seconds, saying whether the totem was enchanted.
 */
public final class TotemPopFeature extends Feature {

    /** Which chat line a pop gets. */
    public enum MessageStyle { COUNTER, STYLE6 }

    /** How long after an attack a pop of its target is told, in milliseconds. */
    static final long TRACK_MILLIS = 5000L;

    private final FloatSetting size = settings().floating("size", 0.4f, 0.1f, 1);
    private final FloatSetting volume = settings().floating("volume", 1, 0, 1);
    private final KeyBindSetting fakeKey = settings().keyBind("fakekey", GLFW.GLFW_KEY_P);
    private final BooleanSetting showMessage = settings().bool("showmessage", true);
    private final BooleanSetting inChat = settings().when(showMessage::get).bool("inchat", true);
    private final dev.kuruma.api.setting.EnumSetting<MessageStyle> messageStyle = settings()
        .when(() -> showMessage.get() && inChat.get()).enumValue("messagestyle", MessageStyle.class, MessageStyle.COUNTER);
    private final Map<UUID, Long> attacked = new HashMap<>();
    private final dev.kuruma.api.client.Attacks.Listener attackListener = new dev.kuruma.api.client.Attacks.Listener() {
        @Override
        public void afterAttack(Entity target) {
            Minecraft minecraft = Minecraft.getInstance();
            if (target instanceof LivingEntity && target != minecraft.player) {
                attacked.put(target.getUUID(), System.currentTimeMillis());
            }
        }
    };
    private dev.kuruma.api.client.Attacks attacks;
    private int lastToldTick = -1;
    private final IntPredicate keyListener = this::keyPressed;
    private final dev.kuruma.api.client.TotemPops.Listener popListener = this::popped;
    private final Map<UUID, Integer> counts = new HashMap<>();
    private LocalizationService lang;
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
        lang = services.require(LocalizationService.class);
        keys.addListener(keyListener);
        pops.addListener(popListener);
        attacks = services.require(dev.kuruma.api.client.Attacks.class);
        attacks.addListener(attackListener);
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
        if (pops != null) {
            pops.removeListener(popListener);
        }
        if (attacks != null) {
            attacks.removeListener(attackListener);
        }
        attacks = null;
        keys = null;
        counts.clear();
        attacked.clear();
    }

    @Override
    public void onTick(ServiceRegistry services) {
        overrides.set(OverrideSlots.TOTEM_SIZE, size.get());
        overrides.set(OverrideSlots.TOTEM_VOLUME, volume.get());
    }

    /**
     * Strange Visuals' Totem Pop Counter: counts each living thing's pops while the feature is on and
     * says so in the chat, "Name lost a totem (N)" in red, yellow and gold. Vanilla's particles stay.
     */
    private boolean popped(Entity entity) {
        if (!(entity instanceof LivingEntity)) {
            return false;
        }
        int count = counts.merge(entity.getUUID(), 1, Integer::sum);
        LocalPlayer player = Minecraft.getInstance().player;
        if (messageStyle.value() == MessageStyle.STYLE6) {
            if (player != null && entity != player) {
                long now = System.currentTimeMillis();
                Long at = attacked.get(entity.getUUID());
                if (showMessage.get() && inChat.get() && tracked(at, now) && player.tickCount != lastToldTick) {
                    lastToldTick = player.tickCount;
                    tell(player, (LivingEntity) entity);
                }
                attacked.values().removeIf(time -> !tracked(time, now));
            }
            return false;
        }
        if (showMessage.get() && inChat.get() && player != null) {
            player.displayClientMessage(Component.literal(entity.getName().getString()).withStyle(ChatFormatting.RED)
                .append(Component.literal(" " + lang.get("feature.totempop.lost") + " ").withStyle(ChatFormatting.YELLOW))
                .append(Component.literal("(" + count + ")").withStyle(ChatFormatting.GOLD)), false);
        }
        return false;
    }

    /** Whether an attack at {@code at} still makes a pop at {@code now} worth telling. */
    static boolean tracked(Long at, long now) {
        return at != null && now - at <= TRACK_MILLIS;
    }

    /** The sixth style's line: "Name lost a totem. Talisman: yes/no", by the totem it held. */
    private void tell(LocalPlayer player, LivingEntity entity) {
        ItemStack totem = entity.getOffhandItem().is(Items.TOTEM_OF_UNDYING) ? entity.getOffhandItem() : entity.getMainHandItem();
        boolean enchanted = totem.is(Items.TOTEM_OF_UNDYING) && totem.hasFoil();
        player.displayClientMessage(Component.literal(entity.getName().getString()).withStyle(ChatFormatting.WHITE)
            .append(Component.literal(" " + lang.get("feature.totempop.style6lost") + " ").withStyle(ChatFormatting.GRAY))
            .append(Component.literal(lang.get("feature.totempop.style6talisman") + (enchanted ? " ✔" : " ❌"))
                .withStyle(enchanted ? ChatFormatting.GREEN : ChatFormatting.RED)), false);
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
