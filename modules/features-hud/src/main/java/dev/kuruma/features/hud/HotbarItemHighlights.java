package dev.kuruma.features.hud;

import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.api.setting.IntSetting;
import dev.kuruma.api.setting.Settings;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;

/** Explicit tints by vanilla item ID for the local hotbar and offhand. */
final class HotbarItemHighlights {

    private record Entry(BooleanSetting enabled, ColorSetting tint) {
    }

    private final GroupSetting custom;
    private final IntSetting opacity;
    private final BooleanSetting animate;
    private final FloatSetting speed;
    private final IntSetting minAlpha;
    private final Map<Identifier, Entry> entries = new HashMap<>();

    HotbarItemHighlights(Settings highlights) {
        custom = highlights.group("highlightindividual", true, false);
        Settings items = highlights.in(custom).when(custom::get);
        opacity = items.integer("highlightitemalpha", 170, 0, 255);
        animate = items.bool("highlightitemanimate", false);
        Settings animated = items.when(animate::get);
        speed = animated.steppedFloat("highlightitemanimatespeed", 2.0f, 0.1f, 8.0f, 0.1f);
        minAlpha = animated.integer("highlightitemanimateminimum", 30, 0, 100);

        add(items, "ender_eye", 0xFF64FF64);
        add(items, "fire_charge", 0xFFFF6400);
        add(items, "sugar", 0xFFFFFFFF);
        add(items, "totem_of_undying", 0xFFFFD700);
        add(items, "experience_bottle", 0xFF64FFC8);
        add(items, "netherite_scrap", 0xFF9696FF);
        add(items, "dried_kelp", 0xFFB4B4B4);
        add(items, "golden_apple", 0xFFFFD700);
        add(items, "enchanted_golden_apple", 0xFFFF64FF);
        add(items, "chorus_fruit", 0xFFC864FF);
        add(items, "ender_pearl", 0xFF00FF96);
        add(items, "snowball", 0xFFC8E6FF);
        add(items, "popped_chorus_fruit", 0xFFC8AA8C);
        add(items, "nether_star", 0xFFB48C64);
        add(items, "jack_o_lantern", 0xFFFF9600);
        add(items, "prismarine_shard", 0xFFFF3232);
        add(items, "splash_potion", 0xFF70AAFF);
    }

    private void add(Settings items, String path, int defaultTint) {
        String id = "highlightitem." + path;
        BooleanSetting enabled = items.bool(id, false);
        ColorSetting tint = items.when(enabled::get).color(id + ".color", defaultTint);
        entries.put(Identifier.withDefaultNamespace(path), new Entry(enabled, tint));
    }

    long color(ItemStack stack, long millis) {
        if (!custom.get() || stack.isEmpty()) {
            return -1L;
        }
        Entry entry = entries.get(BuiltInRegistries.ITEM.getKey(stack.getItem()));
        if (entry == null || !entry.enabled().get()) {
            return -1L;
        }
        int argb = entry.tint().get();
        float alpha = opacity.get() / 255.0f;
        if (animate.get()) {
            double wave = (1.0 + Math.sin(Math.TAU * millis * (speed.get() / 1000.0))) * 0.5;
            float minimum = minAlpha.get() / 100.0f;
            alpha *= minimum + (1.0f - minimum) * (float) wave;
        }
        return Integer.toUnsignedLong(Math.round((argb >>> 24) * alpha) << 24 | argb & 0xFFFFFF);
    }
}
