package Holo.Project.themes.hud1.renderers;

import Holo.Project.api.core.HoloCoreAccessor;
import Holo.Project.api.feature.settings.PotionsHudEntry;
import Holo.Project.api.feature.settings.PotionsHudSettings;
import Holo.Project.api.feature.settings.PotionsHudState;
import Holo.Project.api.hud.HudElementRenderer;
import Holo.Project.api.hud.HudManagerService;
import Holo.Project.api.util.HoloLogger;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.entity.effect.StatusEffectInstance;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

public final class PotionsHudRenderer implements HudElementRenderer {

    private static final int ICON_SIZE = 8;
    private static final int EFFECT_HEIGHT = 11;
    private static final int PADDING_Y = 7;
    private static final int MIN_WIDTH = 80;
    private static final int HEADER_HEIGHT = 12;
    private static final int DEFAULT_HEIGHT = 23;
    private static final int ICON_OFFSET_X = 5;
    private static final int SEP_OFFSET_X = 14;
    private static final int TEXT_OFFSET_X = 18;
    private static final int HEADER_TEXT_X = 16;
    private static final int HEADER_TEXT_Y = 2;
    private static final int BLINK_TICKS_THRESHOLD = 120;
    private static final String TITLE = "Potions";

    private static final int COLOR_BENEFICIAL = 0xFF55FF55;
    private static final int COLOR_HARMFUL = 0xFFFF5555;
    private static final int COLOR_WHITE = 0xFFCCCCCC;
    private static final int COLOR_HEADER = 0xFFFFFFFF;
    private static final int COLOR_TIMER_NORMAL = 0xFFCCCCCC;
    private static final int COLOR_TIMER_CRIT = 0xFFFF5555;
    private static final int SEPARATOR_COLOR = 0x60FFFFFF;
    private static final int BG_COLOR = 0xB2000000;
    private static final int BG_COLOR_DARKER = 0xCC111111;

    private static final PotionsHudState DEFAULT_STATE = new PotionsHudState() {
        @Override
        public boolean showHeader() {
            return true;
        }

        @Override
        public boolean darkenHeader() {
            return true;
        }

        @Override
        public boolean romanNumerals() {
            return false;
        }

        @Override
        public boolean coloredEffects() {
            return true;
        }

        @Override
        @NotNull
        public List<PotionsHudEntry> entries() {
            return List.of();
        }
    };

    private static boolean missingStateWarned;
    private static boolean stateResolutionFailedLogged;

    @Override
    @NotNull
    public String elementId() {
        return "potions";
    }

    @Override
    @NotNull
    public String displayName() {
        return "Potions (Theme 1)";
    }

    @Override
    public void render(@NotNull DrawContext ctx, int x, int y, float delta) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null || client.textRenderer == null || client.player == null) {
            return;
        }

        ResolvedPotionsData resolved = resolveState(client);
        List<PotionsHudEntry> entries = resolved.entries();

        // Показываем плейсхолдер в layout mode (chat/GUI открыты) когда зелий нет.
        // 1:1 с оригиналом: ChatScreenMixin рендерил ALL элементы в чате.
        // Вместо прямой проверки ChatScreen используем HudManagerService.isLayoutMode()
        // — это покрывает И ChatScreen, И HoloGuiHostScreen единообразно.
        boolean inLayoutMode = false;
        HoloCoreAccessor coreForLayout = HoloCoreAccessor.getInstance();
        if (coreForLayout != null && coreForLayout.isInitialized()) {
            inLayoutMode = coreForLayout.services()
                .get(HudManagerService.class)
                .map(HudManagerService::isLayoutMode)
                .orElse(false);
        }
        boolean showPlaceholder = inLayoutMode && entries.isEmpty();
        if (entries.isEmpty() && !showPlaceholder) {
            return;
        }

        PotionsHudSettings settings = resolved.settings();
        int bgWidth = computeWidth(client, settings, entries);
        int bgHeight = computeHeight(settings, entries, showPlaceholder);

        ctx.fill(x, y, x + bgWidth, y + bgHeight, BG_COLOR);
        if (settings.showHeader()) {
            renderHeader(ctx, client, x, y, bgWidth, entries, settings);
        }
        if (entries.isEmpty()) {
            return;
        }

        int offset = settings.showHeader() ? HEADER_HEIGHT + PADDING_Y : PADDING_Y;
        for (PotionsHudEntry entry : entries) {
            float visibility = entry.visibility();
            if (visibility <= 0.0f) {
                continue;
            }
            renderEffect(ctx, client, x, y + offset, entry, bgWidth, settings);
            offset += Math.round(EFFECT_HEIGHT * visibility);
        }
    }

    private static void renderHeader(
        @NotNull DrawContext ctx,
        @NotNull MinecraftClient client,
        int x,
        int y,
        int bgWidth,
        @NotNull List<PotionsHudEntry> entries,
        @NotNull PotionsHudSettings settings
    ) {
        int headerColor = settings.darkenHeader() ? BG_COLOR_DARKER : BG_COLOR;
        ctx.fill(x, y, x + bgWidth, y + HEADER_HEIGHT, headerColor);

        if (!entries.isEmpty()) {
            drawEffectSprite(ctx, client, x + ICON_OFFSET_X, y + 2, entries.get(0).effect(), 1.0f);
        }

        ctx.drawText(client.textRenderer, TITLE, x + HEADER_TEXT_X, y + HEADER_TEXT_Y, COLOR_HEADER, false);
    }

    private static void renderEffect(
        @NotNull DrawContext ctx,
        @NotNull MinecraftClient client,
        int x,
        int rowY,
        @NotNull PotionsHudEntry entry,
        int bgWidth,
        @NotNull PotionsHudSettings settings
    ) {
        float visibility = entry.visibility();
        StatusEffectInstance effect = entry.effect();

        drawEffectSprite(ctx, client, x + ICON_OFFSET_X, rowY - 2, effect, visibility);
        ctx.fill(
            x + SEP_OFFSET_X,
            rowY - 1,
            x + SEP_OFFSET_X + 1,
            rowY + 6,
            applyAlpha(SEPARATOR_COLOR, visibility)
        );

        int nameColor = applyAlpha(resolveNameColor(effect, settings), visibility);
        ctx.drawText(client.textRenderer, entry.label(), x + TEXT_OFFSET_X, rowY + 1, nameColor, false);

        int timerColor = applyAlpha(getDurationColor(entry.durationTicks()), visibility);
        int timerX = x + bgWidth - 5 - client.textRenderer.getWidth(entry.durationText());
        ctx.drawText(client.textRenderer, entry.durationText(), timerX, rowY + 1, timerColor, false);
    }

    private static int computeWidth(
        @NotNull MinecraftClient client,
        @NotNull PotionsHudSettings settings,
        @NotNull List<PotionsHudEntry> entries
    ) {
        int bgWidth = MIN_WIDTH;
        for (PotionsHudEntry entry : entries) {
            int contentWidth = client.textRenderer.getWidth(entry.label() + entry.durationText()) + 30;
            if (contentWidth > bgWidth) {
                bgWidth = contentWidth;
            }
        }
        if (settings.showHeader()) {
            bgWidth = Math.max(bgWidth, client.textRenderer.getWidth(TITLE) + 22);
        }
        return bgWidth;
    }

    private static int computeHeight(
        @NotNull PotionsHudSettings settings,
        @NotNull List<PotionsHudEntry> entries,
        boolean showPlaceholder
    ) {
        if (entries.isEmpty()) {
            return showPlaceholder ? DEFAULT_HEIGHT : 0;
        }

        int bodyHeight = PADDING_Y;
        for (PotionsHudEntry entry : entries) {
            bodyHeight += Math.round(EFFECT_HEIGHT * entry.visibility());
        }
        return (settings.showHeader() ? HEADER_HEIGHT : 0) + bodyHeight;
    }

    private static int resolveNameColor(@NotNull StatusEffectInstance effect, @NotNull PotionsHudSettings settings) {
        if (!settings.coloredEffects()) {
            return COLOR_WHITE;
        }
        return effect.getEffectType().value().isBeneficial() ? COLOR_BENEFICIAL : COLOR_HARMFUL;
    }

    private static void drawEffectSprite(
        @NotNull DrawContext ctx,
        @NotNull MinecraftClient client,
        int x,
        int y,
        @NotNull StatusEffectInstance effect,
        float alpha
    ) {
        var sprite = client.getStatusEffectSpriteManager().getSprite(effect.getEffectType());
        if (sprite == null) {
            return;
        }

        RenderSystem.setShaderColor(1.0f, 1.0f, 1.0f, clamp(alpha));
        ctx.drawSpriteStretched(RenderLayer::getGuiTextured, sprite, x, y, ICON_SIZE, ICON_SIZE);
        RenderSystem.setShaderColor(1.0f, 1.0f, 1.0f, 1.0f);
    }

    @NotNull
    private static ResolvedPotionsData resolveState(@NotNull MinecraftClient client) {
        HoloCoreAccessor core = HoloCoreAccessor.getInstance();
        if (core == null || !core.isInitialized()) {
            return fallbackState(client, DEFAULT_STATE);
        }

        try {
            PotionsHudState state = core.services().get(PotionsHudState.class).orElse(null);
            if (state != null) {
                return new ResolvedPotionsData(state, state.entries());
            }

            warnMissingState();
            PotionsHudSettings settings = core.services().get(PotionsHudSettings.class).orElse(DEFAULT_STATE);
            return fallbackState(client, settings);
        } catch (IllegalStateException e) {
            if (!stateResolutionFailedLogged) {
                stateResolutionFailedLogged = true;
                HoloLogger.error("PotionsHudRenderer: failed to resolve potion HUD services; using fallback state", e);
            }
            return fallbackState(client, DEFAULT_STATE);
        }
    }

    @NotNull
    private static ResolvedPotionsData fallbackState(
        @NotNull MinecraftClient client,
        @NotNull PotionsHudSettings settings
    ) {
        if (client.player == null) {
            return new ResolvedPotionsData(settings, List.of());
        }

        ArrayList<PotionsHudEntry> entries = new ArrayList<>(client.player.getStatusEffects().size());
        for (StatusEffectInstance effect : client.player.getStatusEffects()) {
            entries.add(PotionsHudEntry.from(effect, settings.romanNumerals(), 1.0f));
        }
        return new ResolvedPotionsData(settings, entries.isEmpty() ? List.of() : List.copyOf(entries));
    }

    private static void warnMissingState() {
        if (missingStateWarned) {
            return;
        }
        missingStateWarned = true;
        HoloLogger.warn(
            "PotionsHudRenderer: PotionsHudState service is missing, falling back to live player effects"
        );
    }

    private static int getDurationColor(int ticks) {
        if (ticks == -1 || ticks > BLINK_TICKS_THRESHOLD) {
            return COLOR_TIMER_NORMAL;
        }
        boolean blink = (System.currentTimeMillis() / 500L) % 2L == 0L;
        return blink ? COLOR_TIMER_NORMAL : COLOR_TIMER_CRIT;
    }

    private static int applyAlpha(int color, float alphaFactor) {
        int alpha = Math.round(((color >>> 24) & 0xFF) * clamp(alphaFactor));
        return (alpha << 24) | (color & 0x00FFFFFF);
    }

    private static float clamp(float value) {
        return Math.max(0.0f, Math.min(1.0f, value));
    }

    private record ResolvedPotionsData(
        @NotNull PotionsHudSettings settings,
        @NotNull List<PotionsHudEntry> entries
    ) {
    }
}
