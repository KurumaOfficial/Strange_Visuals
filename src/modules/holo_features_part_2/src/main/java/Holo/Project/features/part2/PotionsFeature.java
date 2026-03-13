/**
 * Potions HUD feature.
 *
 * <p>The feature owns potion row animation state and exposes an immutable render snapshot
 * through {@code PotionsHudState}. HUD themes consume that snapshot instead of reading live
 * player effects directly.</p>
 */
package Holo.Project.features.part2;

import Holo.Project.api.animation.Animation;
import Holo.Project.api.animation.AnimationFactory;
import Holo.Project.api.animation.Direction;
import Holo.Project.api.feature.Feature;
import Holo.Project.api.feature.FeatureCategory;
import Holo.Project.api.feature.context.FeatureContext;
import Holo.Project.api.feature.context.RenderContext;
import Holo.Project.api.feature.health.HealthStatus;
import Holo.Project.api.feature.setting.BooleanSetting;
import Holo.Project.api.feature.setting.FeatureSettings;
import Holo.Project.api.feature.setting.impl.AbstractFeatureSettings;
import Holo.Project.api.feature.setting.impl.BooleanSettingImpl;
import Holo.Project.api.feature.setting.impl.SelectSettingImpl;
import Holo.Project.api.feature.settings.PotionsHudEntry;
import Holo.Project.api.feature.settings.PotionsHudSettings;
import Holo.Project.api.feature.settings.PotionsHudState;
import Holo.Project.api.hud.HudElement;
import Holo.Project.api.hud.HudManagerService;
import Holo.Project.api.util.HoloLogger;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.registry.Registries;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class PotionsFeature implements Feature, HudElement, PotionsHudState {

    private static final int MIN_WIDTH = 80;
    private static final int DEFAULT_HEIGHT = 23;
    private static final int HEADER_HEIGHT = 12;
    private static final int PADDING_Y = 7;
    private static final int EFFECT_HEIGHT = 11;
    private static final int ANIMATION_DURATION_MS = 200;
    private static final String TITLE = "Potions";

    private final PotionsSettings settings = new PotionsSettings();
    private final Map<String, TrackedPotion> trackedPotions = new LinkedHashMap<>();

    private MinecraftClient client;
    private AnimationFactory animationFactory;
    private List<PotionsHudEntry> renderEntries = List.of();
    private boolean hudManagerAvailable;

    @Override
    @NotNull
    public String id() {
        return "potions";
    }

    @Override
    @NotNull
    public String displayName() {
        return "Potions";
    }

    @Override
    @NotNull
    public String description() {
        return "Active potion effects";
    }

    @Override
    @NotNull
    public FeatureCategory category() {
        return FeatureCategory.CLIENT;
    }

    @Override
    @NotNull
    public FeatureSettings settings() {
        return settings;
    }

    @Override
    public void onRegister(@NotNull FeatureContext ctx) {
        client = ctx.client();
        animationFactory = ctx.services().require(AnimationFactory.class);
        ctx.services().register(PotionsHudSettings.class, this);
        ctx.services().register(PotionsHudState.class, this);

        HudManagerService hudManager = ctx.services().get(HudManagerService.class).orElse(null);
        if (hudManager == null) {
            hudManagerAvailable = false;
            HoloLogger.error("PotionsFeature: HudManagerService not found; HUD element will not render");
            return;
        }

        hudManager.register(this);
        hudManagerAvailable = true;
    }

    @Override
    public void onEnable(@NotNull FeatureContext ctx) {
        syncState(ctx.player());
    }

    @Override
    public void onDisable(@NotNull FeatureContext ctx) {
        clearState();
    }

    @Override
    public void onTick(@NotNull FeatureContext ctx) {
        syncState(ctx.player());
    }

    @Override
    public void onRender(@NotNull RenderContext ctx) {
        // Rendering is delegated to the active HUD theme.
    }

    @Override
    public void onWorldChange(@NotNull FeatureContext ctx) {
        clearState();
    }

    @Override
    @NotNull
    public HealthStatus healthCheck() {
        if (!hudManagerAvailable) {
            return HealthStatus.failed("HudManagerService not available");
        }
        if (animationFactory == null) {
            return HealthStatus.failed("AnimationFactory not available");
        }
        return HealthStatus.ok();
    }

    @Override
    @NotNull
    public String elementId() {
        return "potions";
    }

    @Override
    @NotNull
    public String elementDisplayName() {
        return "Potions";
    }

    @Override
    @NotNull
    public String hudStyleId() {
        return HudElement.styleDisplayToId(settings.hudStyle.value());
    }

    @Override
    public boolean isVisible() {
        // Показываем только когда есть активные зелья.
        // Layout mode (chat/GUI open) обрабатывается HudManager.onRenderHud() централизованно:
        // при isLayoutMode()==true все canDrag()-элементы рендерятся вне зависимости от isVisible().
        return client != null && !renderEntries.isEmpty();
    }

    @Override
    public int defaultX() {
        return 210;
    }

    @Override
    public int defaultY() {
        return 10;
    }

    @Override
    public int getWidth(@NotNull DrawContext ctx) {
        if (client == null || client.textRenderer == null) {
            return MIN_WIDTH;
        }

        int width = MIN_WIDTH;
        List<PotionsHudEntry> entries = renderEntries;
        for (PotionsHudEntry entry : entries) {
            int contentWidth = client.textRenderer.getWidth(entry.label() + entry.durationText()) + 30;
            if (contentWidth > width) {
                width = contentWidth;
            }
        }

        if (showHeader()) {
            width = Math.max(width, client.textRenderer.getWidth(TITLE) + 22);
        }

        return width;
    }

    @Override
    public int getHeight(@NotNull DrawContext ctx) {
        List<PotionsHudEntry> entries = renderEntries;
        if (entries.isEmpty()) {
            return DEFAULT_HEIGHT;
        }

        int bodyHeight = PADDING_Y;
        for (PotionsHudEntry entry : entries) {
            bodyHeight += Math.round(EFFECT_HEIGHT * entry.visibility());
        }
        return (showHeader() ? HEADER_HEIGHT : 0) + bodyHeight;
    }

    @Override
    public void render(@NotNull DrawContext ctx, int x, int y, float delta) {
        // Intentionally empty. Active HUD theme provides the renderer.
    }

    @Override
    public boolean showHeader() {
        return settings.showHeader.isEnabled();
    }

    @Override
    public boolean darkenHeader() {
        return settings.darkenHeader.isEnabled();
    }

    @Override
    public boolean romanNumerals() {
        return settings.romanNumerals.isEnabled();
    }

    @Override
    public boolean coloredEffects() {
        return settings.coloredEffects.isEnabled();
    }

    @Override
    @NotNull
    public List<PotionsHudEntry> entries() {
        return renderEntries;
    }

    private void syncState(@Nullable ClientPlayerEntity player) {
        if (player == null || animationFactory == null) {
            clearState();
            return;
        }

        Map<String, StatusEffectInstance> liveEffects = new LinkedHashMap<>();
        for (StatusEffectInstance effect : player.getStatusEffects()) {
            liveEffects.put(effectKey(effect), effect);
        }

        LinkedHashMap<String, TrackedPotion> nextState = new LinkedHashMap<>();
        for (Map.Entry<String, StatusEffectInstance> entry : liveEffects.entrySet()) {
            TrackedPotion tracked = trackedPotions.get(entry.getKey());
            if (tracked == null) {
                tracked = new TrackedPotion(copyEffect(entry.getValue()), createPotionAnimation());
            } else {
                tracked.update(copyEffect(entry.getValue()));
            }
            tracked.visibilityAnimation.setDirection(Direction.FORWARDS);
            nextState.put(entry.getKey(), tracked);
        }

        for (Map.Entry<String, TrackedPotion> entry : trackedPotions.entrySet()) {
            if (nextState.containsKey(entry.getKey())) {
                continue;
            }
            TrackedPotion tracked = entry.getValue();
            tracked.visibilityAnimation.setDirection(Direction.BACKWARDS);
            nextState.put(entry.getKey(), tracked);
        }

        trackedPotions.clear();
        trackedPotions.putAll(nextState);
        rebuildEntries();
    }

    private void rebuildEntries() {
        if (trackedPotions.isEmpty()) {
            renderEntries = List.of();
            return;
        }

        List<PotionsHudEntry> nextEntries = new ArrayList<>(trackedPotions.size());
        Iterator<Map.Entry<String, TrackedPotion>> iterator = trackedPotions.entrySet().iterator();
        while (iterator.hasNext()) {
            TrackedPotion tracked = iterator.next().getValue();
            float visibility = tracked.visibilityAnimation.getOutputFloat();
            if (tracked.visibilityAnimation.isFinished(Direction.BACKWARDS) && visibility <= 0.0f) {
                iterator.remove();
                continue;
            }
            if (visibility <= 0.0f) {
                continue;
            }
            nextEntries.add(PotionsHudEntry.from(tracked.effect, romanNumerals(), visibility));
        }

        renderEntries = nextEntries.isEmpty() ? List.of() : List.copyOf(nextEntries);
    }

    @NotNull
    private Animation createPotionAnimation() {
        Animation animation = animationFactory.decelerate(ANIMATION_DURATION_MS);
        animation.setDirection(Direction.FORWARDS);
        return animation;
    }

    private void clearState() {
        trackedPotions.clear();
        renderEntries = List.of();
    }

    @NotNull
    private static String effectKey(@NotNull StatusEffectInstance effect) {
        return String.valueOf(Registries.STATUS_EFFECT.getId(effect.getEffectType().value()));
    }

    @NotNull
    private static StatusEffectInstance copyEffect(@NotNull StatusEffectInstance effect) {
        return new StatusEffectInstance(effect);
    }

    private static final class TrackedPotion {
        private StatusEffectInstance effect;
        private final Animation visibilityAnimation;

        private TrackedPotion(@NotNull StatusEffectInstance effect, @NotNull Animation visibilityAnimation) {
            this.effect = effect;
            this.visibilityAnimation = visibilityAnimation;
        }

        private void update(@NotNull StatusEffectInstance nextEffect) {
            this.effect = nextEffect;
        }
    }

    static final class PotionsSettings extends AbstractFeatureSettings {

        final BooleanSetting showHeader = register(
            new BooleanSettingImpl(
                "show_header",
                "Show Header",
                "Display the Potions title above the active effects list",
                true
            )
        );

        final BooleanSetting darkenHeader = register(createDarkenHeaderSetting());

        final BooleanSetting romanNumerals = register(
            new BooleanSettingImpl(
                "roman_numerals",
                "Roman Numerals",
                "Render potion amplifier levels as Roman numerals",
                false
            )
        );

        final BooleanSetting coloredEffects = register(
            new BooleanSettingImpl(
                "colored_effects",
                "Colored Effects",
                "Color beneficial and harmful potion names differently",
                true
            )
        );

        final SelectSettingImpl<String> hudStyle = register(new SelectSettingImpl<>(
            "hud_style",
            "HUD Style",
            "Default",
            List.of("Default", "Theme 1", "Theme 2", "Theme 3", "None")
        ));

        private BooleanSettingImpl createDarkenHeaderSetting() {
            BooleanSettingImpl setting = new BooleanSettingImpl(
                "darken_header",
                "Darken Header",
                "Use a darker background strip for the header",
                true
            );
            setting.visibleWhen(() -> showHeader.isEnabled());
            return setting;
        }
    }
}
