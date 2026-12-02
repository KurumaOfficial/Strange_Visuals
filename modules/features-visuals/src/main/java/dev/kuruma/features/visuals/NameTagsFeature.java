package dev.kuruma.features.visuals;

import dev.kuruma.api.client.ClientEntities;
import dev.kuruma.api.client.Friends;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.client.PlayerNameplates;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.GroupSetting;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import java.util.function.Consumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.player.RemotePlayer;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemDisplayContext;

/** Style 4's nameplate appearance, using visible players and equipment already in the render state. */
public final class NameTagsFeature extends Feature implements PlayerNameplates {

    private static final double MAX_DISTANCE_SQ = 64.0 * 64.0;
    private static final EquipmentSlot[] ARMOR = {EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
    private static final EquipmentSlot[] HANDS = {EquipmentSlot.MAINHAND, EquipmentSlot.OFFHAND};

    private final FloatSetting size = settings().steppedFloat("size", 0.35f, 0.01f, 1.0f, 0.01f);
    private final FloatSetting background = settings().steppedFloat("alpha", 1.0f, 0.0f, 1.0f, 0.01f);
    private final BooleanSetting armor = settings().bool("showarmor", true);
    private final BooleanSetting hands = settings().bool("showhands", true);
    private final GroupSetting display = settings().group("display");
    private final BooleanSetting fixed = settings().in(display).bool("fixedsize", false);
    private final BooleanSetting shadow = settings().in(display).bool("textshadow", true);
    private final BooleanSetting showFriends = settings().in(display).bool("showfriends", true);
    private final BooleanSetting prefix = settings().in(display).bool("serverprefix", false);
    private final BooleanSetting self = settings().in(display).bool("showself", false);
    private final Int2ObjectOpenHashMap<Tag> tags = new Int2ObjectOpenHashMap<>();
    private Format current = readFormat();
    private Friends friends;
    private ClientLevel level;
    private LocalPlayer observer;

    public NameTagsFeature() {
        super("nametags", FeatureCategory.VISUALS);
        Consumer<Object> update = ignored -> current = readFormat();
        size.addListener(update);
        background.addListener(update);
        fixed.addListener(update);
        prefix.addListener(update);
        shadow.addListener(update);
    }

    private Format readFormat() {
        return new Format(size.get(), background.get(), fixed.get(), prefix.get(), shadow.get());
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        friends = services.require(Friends.class);
        services.require(Overrides.class).set(OverrideSlots.PLAYER_NAMEPLATES, this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        services.require(Overrides.class).clear(OverrideSlots.PLAYER_NAMEPLATES);
        friends = null;
        level = null;
        observer = null;
        tags.clear();
    }

    @Override
    public void onTick(ServiceRegistry services) {
        Minecraft mc = Minecraft.getInstance();
        if (level != mc.level || observer != mc.player) {
            tags.clear();
            level = mc.level;
            observer = mc.player;
        }
        if (level == null || observer == null || mc.getCameraEntity() != observer) {
            tags.clear();
            return;
        }

        for (Tag tag : tags.values()) {
            tag.seen = false;
        }
        var players = level.players();
        for (int index = 0; index < players.size(); index++) {
            if (!(players.get(index) instanceof RemotePlayer player) || player.isSpectator() || player.isInvisible()
                || player.isInvisibleTo(observer) || ClientEntities.fakePlayer(player)
                || observer.distanceToSqr(player) > MAX_DISTANCE_SQ || !observer.hasLineOfSight(player)) {
                continue;
            }
            boolean friend = friends.isFriend(player);
            if (friend && !showFriends.get()) {
                continue;
            }
            Tag tag = tags.computeIfAbsent(player.getId(), id -> new Tag());
            tag.update(mc.getItemModelResolver(), player, friend, armor.get(), hands.get());
        }
        tags.values().removeIf(tag -> !tag.seen);
    }

    @Override
    public Format format() {
        return current;
    }

    @Override
    public boolean showSelf() {
        return self.get();
    }

    @Override
    public PlayerTag visibleTag(int playerId) {
        Minecraft mc = Minecraft.getInstance();
        return level == mc.level && observer == mc.player && mc.getCameraEntity() == observer ? tags.get(playerId) : null;
    }

    private static final class Tag implements PlayerTag {
        private final ItemStackRenderState[] icons = new ItemStackRenderState[ARMOR.length + HANDS.length];
        private int count;
        private boolean seen;
        private boolean friend;
        private Component name;

        private Tag() {
            for (int i = 0; i < icons.length; i++) {
                icons[i] = new ItemStackRenderState();
            }
        }

        private void update(ItemModelResolver models, RemotePlayer player, boolean friend, boolean armor, boolean hands) {
            name = player.getName();
            this.friend = friend;
            seen = true;
            int previousCount = count;
            count = 0;
            if (armor) {
                collect(models, player, ARMOR);
            }
            if (hands) {
                collect(models, player, HANDS);
            }
            for (int i = count; i < previousCount; i++) {
                icons[i].clear();
            }
        }

        private void collect(ItemModelResolver models, RemotePlayer player, EquipmentSlot[] slots) {
            for (EquipmentSlot slot : slots) {
                var stack = player.getItemBySlot(slot);
                if (!stack.isEmpty()) {
                    models.updateForLiving(icons[count++], stack, ItemDisplayContext.GUI, player);
                }
            }
        }

        @Override public Component name() {
            return name;
        }

        @Override public boolean friend() {
            return friend;
        }

        @Override public int iconCount() {
            return count;
        }

        @Override public ItemStackRenderState icon(int index) {
            return icons[index];
        }
    }
}
