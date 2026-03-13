/**
 * CoolDowns HUD feature.
 *
 * <p>Tracks item cooldowns and exposes a render snapshot for the active HUD theme.
 * The feature is integrated and registered; visual 1:1 still depends on the blur-backed
 * container used by the original renderer.</p>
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
import Holo.Project.api.feature.settings.CoolDownsEntry;
import Holo.Project.api.feature.settings.CoolDownsHudSettings;
import Holo.Project.api.hud.HudElement;
import Holo.Project.api.hud.HudManagerService;
import Holo.Project.api.system.font.FontRenderer;
import Holo.Project.api.system.font.Fonts;
import Holo.Project.api.util.HoloLogger;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class CoolDownsFeature implements Feature, HudElement, CoolDownsHudSettings {

    private static final int DEFAULT_X = 120;
    private static final int DEFAULT_Y = 10;
    private static final float MIN_WIDTH = 80f;
    private static final float MIN_HEIGHT = 23f;
    private static final float HEADER_HEIGHT = 16f;
    private static final float BODY_START_Y = 7f;
    private static final float ROW_STEP_Y = 11f;
    private static final float ENTRY_EXTRA_W = 30f;
    private static final int FONT_ENTRY_SIZE = 13;
    private static final int ANIMATION_MS = 150;

    private final CoolDownsSettings settings = new CoolDownsSettings();
    private final Map<Item, TrackedCoolDown> tracked = new LinkedHashMap<>();

    private volatile List<CoolDownsEntry> renderEntries = List.of();
    private volatile float cachedWidth = MIN_WIDTH;
    private volatile float cachedHeight = MIN_HEIGHT;

    private @Nullable MinecraftClient client;
    private @Nullable AnimationFactory animationFactory;
    private @Nullable FontRenderer bodyFont;
    private boolean hudManagerAvailable;

    @Override
    @NotNull
    public String id() {
        return "cool_downs";
    }

    @Override
    @NotNull
    public String displayName() {
        return "CoolDowns";
    }

    @Override
    @NotNull
    public String description() {
        return "Item cooldowns";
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

        ctx.services().register(CoolDownsHudSettings.class, this);

        HudManagerService hudManager = ctx.services().get(HudManagerService.class).orElse(null);
        if (hudManager == null) {
            hudManagerAvailable = false;
            HoloLogger.error("CoolDownsFeature: HudManagerService not found - HUD element will not render");
            return;
        }

        hudManager.register(this);
        hudManagerAvailable = true;
    }

    @Override
    public void onEnable(@NotNull FeatureContext ctx) {
        tracked.clear();
        renderEntries = List.of();
        cachedWidth = MIN_WIDTH;
        cachedHeight = baseHeight();
    }

    @Override
    public void onDisable(@NotNull FeatureContext ctx) {
        tracked.clear();
        renderEntries = List.of();
        cachedWidth = MIN_WIDTH;
        cachedHeight = baseHeight();
    }

    @Override
    public void onTick(@NotNull FeatureContext ctx) {
        if (client == null || client.player == null) {
            return;
        }
        tickCoolDowns();
    }

    @Override
    public void onRender(@NotNull RenderContext ctx) {
        // Rendering is delegated to the active HUD theme.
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
        return "cool_downs";
    }

    @Override
    @NotNull
    public String elementDisplayName() {
        return "CoolDowns";
    }

    @Override
    @NotNull
    public String hudStyleId() {
        return HudElement.styleDisplayToId(settings.hudStyle.value());
    }

    @Override
    public boolean isVisible() {
        return client != null
            && settings.enabled().isEnabled()
            && (!renderEntries.isEmpty() || client.currentScreen instanceof ChatScreen);
    }

    @Override
    public int defaultX() {
        return DEFAULT_X;
    }

    @Override
    public int defaultY() {
        return DEFAULT_Y;
    }

    @Override
    public int getWidth(@NotNull DrawContext ctx) {
        return (int) Math.ceil(cachedWidth);
    }

    @Override
    public int getHeight(@NotNull DrawContext ctx) {
        return (int) Math.ceil(cachedHeight);
    }

    @Override
    public void render(@NotNull DrawContext ctx, int x, int y, float delta) {
        // Vanilla fallback - active HUD theme provides CoolDownsHudRenderer.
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
    @NotNull
    public List<CoolDownsEntry> entries() {
        return renderEntries;
    }

    @Override
    public void onCooldownSet(@NotNull ItemStack stack, int durationTicks) {
        if (durationTicks <= 0 || animationFactory == null) {
            return;
        }

        ItemStack displayStack = findItemStack(stack.getItem());
        Animation animation = animationFactory.decelerate(ANIMATION_MS);
        animation.setDirection(Direction.FORWARDS);
        tracked.put(stack.getItem(), new TrackedCoolDown(displayStack, durationTicks, animation));
    }

    private void tickCoolDowns() {
        if (client == null || client.player == null) {
            return;
        }

        var manager = client.player.getItemCooldownManager();
        Iterator<Map.Entry<Item, TrackedCoolDown>> iter = tracked.entrySet().iterator();
        while (iter.hasNext()) {
            TrackedCoolDown trackedCoolDown = iter.next().getValue();

            if (!trackedCoolDown.fadingOut) {
                long elapsed = System.currentTimeMillis() - trackedCoolDown.startMs;
                boolean expired = elapsed >= trackedCoolDown.durationMs
                    || !manager.isCoolingDown(trackedCoolDown.stack);
                if (expired) {
                    trackedCoolDown.fadingOut = true;
                    trackedCoolDown.animation.setDirection(Direction.BACKWARDS);
                }
            }

            if (trackedCoolDown.fadingOut
                && trackedCoolDown.animation.isFinished(Direction.BACKWARDS)) {
                iter.remove();
            }
        }

        List<CoolDownsEntry> next = new ArrayList<>(tracked.size());
        for (TrackedCoolDown trackedCoolDown : tracked.values()) {
            next.add(new CoolDownsEntry(
                trackedCoolDown.stack,
                trackedCoolDown.durationMs,
                trackedCoolDown.startMs,
                trackedCoolDown.animation.getOutputFloat()
            ));
        }

        renderEntries = next.isEmpty() ? List.of() : List.copyOf(next);

        FontRenderer font = getBodyFont();
        float maxWidth = MIN_WIDTH;
        float totalHeight = baseHeight();

        for (CoolDownsEntry entry : next) {
            float progress = clamp01(entry.animationProgress());
            if (font != null) {
                String name = entry.stack().getName().getString();
                String duration = formatDuration(entry.remainingSeconds());
                float entryWidth = font.getStringWidth(name) + font.getStringWidth(duration) + ENTRY_EXTRA_W;
                maxWidth = Math.max(maxWidth, entryWidth);
            }
            totalHeight += progress * ROW_STEP_Y;
        }

        cachedWidth = maxWidth;
        cachedHeight = totalHeight;
    }

    private float baseHeight() {
        return settings.showHeader.isEnabled() ? HEADER_HEIGHT + BODY_START_Y : BODY_START_Y;
    }

    @Nullable
    private FontRenderer getBodyFont() {
        FontRenderer font = bodyFont;
        if (font == null) {
            try {
                font = Fonts.getSize(FONT_ENTRY_SIZE, Fonts.Type.INTER_DEFAULT);
                bodyFont = font;
            } catch (Exception e) {
                HoloLogger.debug("CoolDownsFeature: font not ready - {}", e.getMessage());
            }
        }
        return font;
    }

    private static String formatDuration(int seconds) {
        int clamped = Math.max(0, seconds);
        int minutes = clamped / 60;
        int secs = clamped % 60;
        return minutes + ":" + String.format("%02d", secs);
    }

    private static float clamp01(float value) {
        return Math.max(0f, Math.min(1f, value));
    }

    private ItemStack findItemStack(@NotNull Item item) {
        if (client == null || client.player == null) {
            return item.getDefaultStack();
        }

        var player = client.player;
        if (player.getMainHandStack().getItem().equals(item)) {
            return player.getMainHandStack();
        }
        if (player.getOffHandStack().getItem().equals(item)) {
            return player.getOffHandStack();
        }
        for (ItemStack stack : player.getInventory().main) {
            if (stack.getItem().equals(item)) {
                return stack;
            }
        }
        return item.getDefaultStack();
    }

    private static final class TrackedCoolDown {
        final ItemStack stack;
        final long durationMs;
        final long startMs;
        final Animation animation;
        boolean fadingOut;

        TrackedCoolDown(@NotNull ItemStack stack, int durationTicks, @NotNull Animation animation) {
            this.stack = stack;
            this.durationMs = durationTicks * 50L;
            this.startMs = System.currentTimeMillis();
            this.animation = animation;
        }
    }

    private static final class CoolDownsSettings extends AbstractFeatureSettings {

        final BooleanSetting showHeader = register(
            new BooleanSettingImpl(
                "show_header",
                "Show Header",
                "Display the CoolDowns title above the list",
                true
            )
        );

        final BooleanSetting darkenHeader = register(createDarkenHeaderSetting());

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
                "Use a darker background strip for the header area",
                true
            );
            setting.visibleWhen(() -> showHeader.isEnabled());
            return setting;
        }
    }
}
