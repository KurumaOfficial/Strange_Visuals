package dev.kuruma.features.client;

import dev.kuruma.api.client.Notifications;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.style.StyleService;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.function.Consumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffectUtil;

/** Reports changes to the local player's active potion effects. */
public final class PotionTrackerFeature extends Feature {

    private static final String NOTIFICATIONS = "notifications";
    private static final long END_NOTICE_MILLIS = 2000;

    private final BooleanSetting gained = settings().bool("gained", true);
    private final BooleanSetting ended = settings().bool("ended", true);
    private final EffectTracker<Holder<MobEffect>> tracker = new EffectTracker<>();

    public PotionTrackerFeature() {
        super("potiontracker", FeatureCategory.OTHER);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        tracker.reset();
    }

    @Override
    public void onTick(ServiceRegistry services) {
        Minecraft minecraft = Minecraft.getInstance();
        var level = minecraft.level;
        LocalPlayer player = minecraft.player;
        if (level == null || player == null || !player.isAlive()) {
            tracker.reset();
            return;
        }

        var effects = player.getActiveEffectsMap();
        var active = effects.keySet();
        if (!tracker.hasChanges(level, player, active)) {
            return;
        }
        var lang = services.require(LocalizationService.class);
        tracker.apply(active,
            gained.get() ? key -> announceGained(player, lang, effects.get(key), level.tickRateManager().tickrate()) : null,
            ended.get() ? key -> announceEnded(player, services, lang, key.value()) : null);
    }

    private static void announceGained(LocalPlayer player, LocalizationService lang, MobEffectInstance effect, float tickRate) {
        int level = effect.getAmplifier() + 1;
        String strength = Component.translatableWithFallback("enchantment.level." + level, Integer.toString(level)).getString();
        String duration = MobEffectUtil.formatDuration(effect, 1.0f, tickRate).getString();
        Component message = Component.literal(String.format(Locale.ROOT, lang.get("message.potiontracker.gained"),
            effect.getEffect().value().getDisplayName().getString(), strength, duration));
        player.displayClientMessage(message, false);
    }

    private static void announceEnded(LocalPlayer player, ServiceRegistry services, LocalizationService lang, MobEffect effect) {
        if (!effect.isBeneficial()) {
            return;
        }
        Component message = Component.literal(String.format(Locale.ROOT, lang.get("message.potiontracker.ended"),
            effect.getDisplayName().getString()));
        var catalog = services.require(FeatureCatalog.class);
        if (!services.require(StyleService.class).activeHudTheme().isEmpty()
            && catalog.find(NOTIFICATIONS).isPresent() && catalog.isEnabled(NOTIFICATIONS)) {
            var presentation = new Notifications.Presentation(Notifications.Kind.EFFECT,
                "effect." + effect.getDescriptionId(), Component.literal(lang.get("feature.potiontracker.name")), message);
            services.require(Notifications.class).push(message, END_NOTICE_MILLIS, presentation);
        } else {
            player.displayClientMessage(message, false);
        }
    }

    static final class EffectTracker<T> {
        private final Set<T> previous = new HashSet<>();
        private Object level;
        private Object player;

        boolean hasChanges(Object level, Object player, Set<T> active) {
            if (this.level != level || this.player != player) {
                reset();
                this.level = level;
                this.player = player;
                previous.addAll(active);
                return false;
            }
            return active.isEmpty() ? !previous.isEmpty() : !previous.equals(active);
        }

        void apply(Set<T> active, Consumer<T> gained, Consumer<T> ended) {
            for (var effects = previous.iterator(); effects.hasNext();) {
                T effect = effects.next();
                if (!active.contains(effect)) {
                    effects.remove();
                    if (ended != null) {
                        ended.accept(effect);
                    }
                }
            }
            for (T effect : active) {
                if (previous.add(effect) && gained != null) {
                    gained.accept(effect);
                }
            }
        }

        void reset() {
            previous.clear();
            level = null;
            player = null;
        }
    }
}
