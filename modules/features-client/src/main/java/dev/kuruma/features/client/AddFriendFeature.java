package dev.kuruma.features.client;

import dev.kuruma.api.client.Friends;
import dev.kuruma.api.client.KeyPresses;
import dev.kuruma.api.client.Sounds;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.KeyBindSetting;
import java.util.function.IntPredicate;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.EntityHitResult;
import org.lwjgl.glfw.GLFW;

/**
 * Strange Visuals' "Добавить друга": a press of its key (the middle mouse button by default) with
 * the crosshair on a player makes them a friend, or no longer one, says so in the chat ("Friend -
 * name added :)", the name green, or "removed :(", the name red) and plays the reference's sound at
 * half volume. Presses closer than 200 ms to the last one that acted are ignored, as there.
 *
 * <p>A press that does not land on a player is left to vanilla and to the other listeners.
 */
public final class AddFriendFeature extends Feature {

    private static final long COOLDOWN_MS = 200;
    private static final float VOLUME_PERCENT = 50;

    private final KeyBindSetting key = settings().keyBind("key", GLFW.GLFW_MOUSE_BUTTON_MIDDLE);
    private final IntPredicate listener = this::pressed;
    private KeyPresses keys;
    private Friends friends;
    private Sounds sounds;
    private LocalizationService lang;
    private long last = Long.MIN_VALUE / 2;

    public AddFriendFeature() {
        super("addfriend", FeatureCategory.CLIENT);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        keys = services.require(KeyPresses.class);
        friends = services.require(Friends.class);
        sounds = services.require(Sounds.class);
        lang = services.require(LocalizationService.class);
        keys.addListener(listener);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (keys != null) {
            keys.removeListener(listener);
        }
        keys = null;
        friends = null;
        sounds = null;
        lang = null;
    }

    private boolean pressed(int code) {
        if (code != key.get() || code == KeyBindSetting.UNBOUND) {
            return false;
        }
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player == null || minecraft.level == null || minecraft.screen != null) {
            return false;
        }
        long now = System.currentTimeMillis();
        if (now - last < COOLDOWN_MS) {
            return false;
        }
        if (!(minecraft.hitResult instanceof EntityHitResult hit) || !(hit.getEntity() instanceof Player player)) {
            return false;
        }
        String name = player.getName().getString();
        if (name.isBlank()) {
            return false;
        }
        boolean adding = !friends.isFriend(name);
        if (adding ? !friends.add(name) : !friends.remove(name)) {
            return false;
        }
        minecraft.player.displayClientMessage(Component.literal(lang.get("feature.addfriend.prefix")).withStyle(ChatFormatting.WHITE)
            .append(Component.literal(name).withStyle(adding ? ChatFormatting.GREEN : ChatFormatting.RED))
            .append(Component.literal(lang.get(adding ? "feature.addfriend.added" : "feature.addfriend.removed"))
                .withStyle(ChatFormatting.GRAY)), false);
        if (!sounds.interfaceProfileActive()) {
            sounds.playWav(adding ? "friend_add" : "friend_remove", VOLUME_PERCENT);
        }
        last = now;
        return true;
    }
}
