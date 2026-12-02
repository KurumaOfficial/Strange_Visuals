package dev.kuruma.features.hud;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.Style6BlurSetting;
import dev.kuruma.api.hud.CooldownsView;
import dev.kuruma.api.hud.Hud;
import dev.kuruma.api.hud.HudElements;
import dev.kuruma.api.hud.HudIconStyle;
import dev.kuruma.api.hud.TimeBarMode;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.service.ServiceRegistry;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemCooldowns;
import net.minecraft.world.item.ItemStack;

/**
 * The reference's CoolDowns: items on cooldown with the seconds left. The reference fed it from
 * packets it no longer handles; here it reads the player's cooldowns every tick.
 */
public final class CooldownsFeature extends Feature implements CooldownsView {

    private final HeaderSettings header = new HeaderSettings(settings());
    private final Style6BlurSetting style6Blur = new Style6BlurSetting(settings());
    private final BooleanSetting names = settings().bool("itemnames", true);
    private final EnumSetting<TimeBarMode> timeBar = settings().enumValue("timebar", TimeBarMode.class, TimeBarMode.STYLE);
    private final Style6ScaleSetting style6Scale = new Style6ScaleSetting(settings());
    private final HudIconStyle icons;
    private final List<Entry> entries = new ArrayList<>();

    private static final class Entry {
        final Identifier group;
        final Appear appear;
        ItemStack stack = ItemStack.EMPTY;
        int seconds;
        float progress;
        int ticks;

        Entry(Identifier group, long now) {
            this.group = group;
            this.appear = new Appear(now);
        }
    }

    public CooldownsFeature(HudIconStyle icons) {
        super("cooldowns", FeatureCategory.HUD);
        this.icons = icons;
    }

    @Override
    public void onInstalled(ServiceRegistry services) {
        style6Blur.install(services);
        style6Scale.install(services);
    }

    @Override
    public float style6Scale() {
        return style6Scale.get();
    }

    @Override
    public boolean showNames() {
        return names.get();
    }

    @Override
    public TimeBarMode timeBar() {
        return timeBar.value();
    }

    @Override
    public boolean style6Blur() {
        return style6Blur.get();
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        services.require(Hud.class).show(HudElements.COOLDOWNS, this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        services.require(Hud.class).hide(HudElements.COOLDOWNS);
        entries.clear();
    }

    @Override
    public void onTick(ServiceRegistry services) {
        long now = System.currentTimeMillis();
        entries.removeIf(entry -> entry.appear.gone(now));
        Player player = Minecraft.getInstance().player;
        if (player == null) {
            entries.forEach(entry -> entry.appear.leave(now));
            return;
        }
        ItemCooldowns cooldowns = player.getCooldowns();
        Map<Identifier, ItemCooldowns.CooldownInstance> active = cooldowns.cooldowns;
        for (Entry entry : entries) {
            ItemCooldowns.CooldownInstance instance = active.get(entry.group);
            if (instance == null) {
                entry.appear.leave(now);
            } else {
                entry.seconds = Math.max(0, (instance.endTime() - cooldowns.tickCount) / 20);
                entry.progress = progress(instance, cooldowns.tickCount);
                entry.ticks = Math.max(0, instance.endTime() - cooldowns.tickCount);
            }
        }
        for (Map.Entry<Identifier, ItemCooldowns.CooldownInstance> cooldown : active.entrySet()) {
            if (find(cooldown.getKey()) == null) {
                Entry entry = new Entry(cooldown.getKey(), now);
                entry.stack = stackOf(player, cooldowns, cooldown.getKey());
                entry.seconds = Math.max(0, (cooldown.getValue().endTime() - cooldowns.tickCount) / 20);
                entry.progress = progress(cooldown.getValue(), cooldowns.tickCount);
                entry.ticks = Math.max(0, cooldown.getValue().endTime() - cooldowns.tickCount);
                entries.add(entry);
            }
        }
    }

    private static float progress(ItemCooldowns.CooldownInstance instance, int tick) {
        int total = instance.endTime() - instance.startTime();
        return total <= 0 ? 1.0f : Math.min(1.0f, Math.max(0.0f, (tick - instance.startTime()) / (float) total));
    }

    private Entry find(Identifier group) {
        for (Entry entry : entries) {
            if (entry.group.equals(group) && !entry.appear.gone(System.currentTimeMillis())) {
                return entry;
            }
        }
        return null;
    }

    /** The held or carried stack of the group, as the reference looks it up, else the item itself. */
    private static ItemStack stackOf(Player player, ItemCooldowns cooldowns, Identifier group) {
        if (group.equals(cooldowns.getCooldownGroup(player.getMainHandItem()))) {
            return player.getMainHandItem();
        }
        if (group.equals(cooldowns.getCooldownGroup(player.getOffhandItem()))) {
            return player.getOffhandItem();
        }
        for (ItemStack stack : player.getInventory().getNonEquipmentItems()) {
            if (!stack.isEmpty() && group.equals(cooldowns.getCooldownGroup(stack))) {
                return stack;
            }
        }
        return BuiltInRegistries.ITEM.getValue(group).getDefaultInstance();
    }

    @Override
    public boolean showHeader() {
        return header.show.get();
    }

    @Override
    public boolean darkenHeader() {
        return header.darken.get();
    }

    @Override
    public HudIconStyle icons() {
        return icons;
    }

    @Override
    public int size() {
        return entries.size();
    }

    @Override
    public ItemStack stack(int index) {
        return entries.get(index).stack;
    }

    @Override
    public Component name(int index) {
        return entries.get(index).stack.getHoverName();
    }

    @Override
    public int secondsLeft(int index) {
        return entries.get(index).seconds;
    }

    @Override
    public int ticksLeft(int index) {
        return entries.get(index).ticks;
    }

    @Override
    public float progress(int index) {
        return entries.get(index).progress;
    }

    @Override
    public float appear(int index, long nowMillis) {
        return entries.get(index).appear.value(nowMillis);
    }
}
