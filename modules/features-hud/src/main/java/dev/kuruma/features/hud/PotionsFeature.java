package dev.kuruma.features.hud;

import dev.kuruma.api.client.VanillaHud;
import dev.kuruma.api.client.VanillaHudElement;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.Style6BlurSetting;
import dev.kuruma.api.hud.Hud;
import dev.kuruma.api.hud.HudElements;
import dev.kuruma.api.hud.HudIconStyle;
import dev.kuruma.api.hud.PotionsView;
import dev.kuruma.api.hud.TimeBarMode;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.GroupSetting;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.IntStream;
import net.minecraft.client.Minecraft;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;

/** The reference's Potions: the player's status effects with their level and remaining time. */
public final class PotionsFeature extends Feature implements PotionsView {

    private static final String[] ROMAN = {"I", "II", "III", "IV", "V", "VI", "VII", "VIII", "IX", "X"};
    private static final int ENDING_TICKS = 120;

    private final GroupSetting header = settings().when(() -> layout() != Arrangement.SEPARATE).group("header");
    private final Style6BlurSetting style6Blur = new Style6BlurSetting(settings());
    private final BooleanSetting showHeader = settings().in(header).bool("showheader", true);
    private final BooleanSetting darkenHeader = settings().in(header).when(() -> showHeader.get()).bool("darkenheader", true);
    private final BooleanSetting roman = settings().bool("romannumerals", false);
    private final EnumSetting<PotionsView.Arrangement> arrangement =
        settings().enumValue("arrangement", PotionsView.Arrangement.class, PotionsView.Arrangement.STYLE);
    private final BooleanSetting colored = settings().bool("coloredeffects", true);
    private final BooleanSetting names = settings().bool("effectnames", true);
    private final EnumSetting<TimeBarMode> timeBar = settings().enumValue("timebar", TimeBarMode.class, TimeBarMode.STYLE);
    private final Style6ScaleSetting style6Scale = new Style6ScaleSetting(settings());
    private final HudIconStyle icons;
    private final List<Entry> entries = new ArrayList<>();
    private final List<Slot> slots = IntStream.range(0, HudElements.POTION_SLOTS.size()).mapToObj(Slot::new).toList();
    private Hud hud;
    private boolean separateShown;
    private Arrangement groupedLayout = Arrangement.STYLE;

    private static final class Entry {
        final Holder<MobEffect> effect;
        final Appear appear;
        String label = "";
        String duration = "";
        boolean beneficial;
        boolean ending;
        int ticks;
        int fullDuration;

        Entry(Holder<MobEffect> effect, long now) {
            this.effect = effect;
            this.appear = new Appear(now);
        }
    }

    public PotionsFeature(HudIconStyle icons) {
        super("potions", FeatureCategory.HUD);
        this.icons = icons;
        arrangement.addListener(mode -> {
            if (mode != Arrangement.SEPARATE) {
                groupedLayout = mode;
            }
            if (hud != null && separateShown != (mode == Arrangement.SEPARATE)) {
                hideLayout();
                showLayout();
            }
        });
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
    public boolean style6Blur() {
        return style6Blur.get();
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        entries.clear();
        hud = services.require(Hud.class);
        showLayout();
        services.require(VanillaHud.class).hide(VanillaHudElement.STATUS_EFFECTS);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (hud != null) {
            hideLayout();
            hud = null;
        }
        services.require(VanillaHud.class).show(VanillaHudElement.STATUS_EFFECTS);
        entries.clear();
    }

    private void showLayout() {
        separateShown = layout() == Arrangement.SEPARATE;
        if (separateShown) {
            for (int i = 0; i < slots.size(); i++) {
                hud.show(HudElements.POTION_SLOTS.get(i), slots.get(i));
            }
        } else {
            hud.show(HudElements.POTIONS, this);
        }
    }

    private void hideLayout() {
        if (separateShown) {
            HudElements.POTION_SLOTS.forEach(hud::hide);
        } else {
            hud.hide(HudElements.POTIONS);
        }
    }

    @Override
    public void onTick(ServiceRegistry services) {
        long now = System.currentTimeMillis();
        var player = Minecraft.getInstance().player;
        entries.removeIf(entry -> entry.appear.gone(now));
        for (Entry entry : entries) {
            MobEffectInstance active = player == null ? null : player.getEffect(entry.effect);
            if (active == null) {
                entry.appear.leave(now);
            } else {
                describe(entry, active);
            }
        }
        if (player == null) {
            return;
        }
        for (MobEffectInstance active : player.getActiveEffects()) {
            if (find(active.getEffect()) == null) {
                Entry entry = new Entry(active.getEffect(), now);
                describe(entry, active);
                entries.add(entry);
            }
        }
    }

    private Entry find(Holder<MobEffect> effect) {
        for (Entry entry : entries) {
            if (entry.effect.equals(effect)) {
                return entry;
            }
        }
        return null;
    }

    private void describe(Entry entry, MobEffectInstance active) {
        int amplifier = active.getAmplifier();
        String name = entry.effect.value().getDisplayName().getString();
        String level = amplifier <= 0 ? "" : " " + (roman.get() ? roman(amplifier + 1) : Integer.toString(amplifier + 1));
        entry.label = name + level;
        int ticks = active.getDuration();
        if (entry.fullDuration <= 0 || ticks > entry.ticks) {
            entry.fullDuration = ticks;
        }
        entry.ticks = active.isInfiniteDuration() ? -1 : ticks;
        int minutes = ticks / 1200;
        entry.duration = active.isInfiniteDuration() || minutes > 60
            ? "**:**" : minutes + ":" + String.format("%02d", ticks % 1200 / 20);
        entry.beneficial = entry.effect.value().isBeneficial();
        entry.ending = !active.isInfiniteDuration() && ticks <= ENDING_TICKS;
    }

    static String roman(int number) {
        if (number <= 0) {
            return "";
        }
        return number >= 10 ? "X" : ROMAN[number - 1];
    }

    @Override
    public boolean showHeader() {
        return showHeader.get();
    }

    @Override
    public boolean darkenHeader() {
        return darkenHeader.get();
    }

    @Override
    public boolean coloredEffects() {
        return colored.get();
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
    public HudIconStyle icons() {
        return icons;
    }

    @Override
    public int size() {
        return entries.size();
    }

    @Override
    public Holder<MobEffect> effect(int index) {
        return entries.get(index).effect;
    }

    @Override
    public String label(int index) {
        return entries.get(index).label;
    }

    @Override
    public String duration(int index) {
        return entries.get(index).duration;
    }

    @Override
    public int ticksLeft(int index) {
        return entries.get(index).ticks;
    }

    @Override
    public float durationProgress(int index) {
        return progress(entries.get(index));
    }

    private static float progress(Entry entry) {
        return entry.ticks < 0 ? 1 : Math.clamp((float) entry.ticks / Math.max(1, entry.fullDuration), 0, 1);
    }

    @Override
    public PotionsView.Arrangement arrangement() {
        return groupedLayout;
    }

    private Arrangement layout() {
        return arrangement.value();
    }

    @Override
    public boolean beneficial(int index) {
        return entries.get(index).beneficial;
    }

    @Override
    public boolean ending(int index) {
        return entries.get(index).ending;
    }

    @Override
    public float appear(int index, long nowMillis) {
        return entries.get(index).appear.value(nowMillis);
    }

    /** One independently placed view of an effect from the shared, ordered list. */
    private final class Slot implements PotionsView {

        private final int position;

        Slot(int position) {
            this.position = position;
        }

        @Override
        public Arrangement arrangement() {
            return Arrangement.SEPARATE;
        }

        @Override
        public float style6Scale() {
            return PotionsFeature.this.style6Scale();
        }

        @Override
        public boolean style6Blur() {
            return PotionsFeature.this.style6Blur();
        }

        @Override
        public boolean showHeader() {
            return false;
        }

        @Override
        public boolean darkenHeader() {
            return false;
        }

        @Override
        public boolean coloredEffects() {
            return PotionsFeature.this.coloredEffects();
        }

        @Override
        public boolean showNames() {
            return PotionsFeature.this.showNames();
        }

        @Override
        public TimeBarMode timeBar() {
            return PotionsFeature.this.timeBar();
        }

        @Override
        public HudIconStyle icons() {
            return PotionsFeature.this.icons();
        }

        @Override
        public int size() {
            return entries.size() > position ? 1 : 0;
        }

        @Override
        public Holder<MobEffect> effect(int index) {
            return entry(index).effect;
        }

        @Override
        public String label(int index) {
            return entry(index).label;
        }

        @Override
        public String duration(int index) {
            return entry(index).duration;
        }

        @Override
        public int ticksLeft(int index) {
            return entry(index).ticks;
        }

        @Override
        public float durationProgress(int index) {
            return progress(entry(index));
        }

        @Override
        public boolean beneficial(int index) {
            return entry(index).beneficial;
        }

        @Override
        public boolean ending(int index) {
            return entry(index).ending;
        }

        @Override
        public float appear(int index, long nowMillis) {
            return entry(index).appear.value(nowMillis);
        }

        private Entry entry(int index) {
            Objects.checkIndex(index, size());
            return entries.get(position);
        }
    }
}
