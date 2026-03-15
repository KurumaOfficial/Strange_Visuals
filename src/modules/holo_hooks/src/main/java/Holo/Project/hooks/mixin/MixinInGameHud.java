/**
 * Mixin для InGameHud.
 *
 * <h2>Функции:</h2>
 * <ol>
 *   <li>Публикация {@code RenderHudEvent} в EventBus (HudManager → рендер HUD-элементов)</li>
 *   <li>F010 HotBar — отмена ванильного хотбара + кастомные статус-бары</li>
 * </ol>
 *
 * <h2>F010 HotBar injections (1:1 с InGameHudMixin оригинала):</h2>
 * <ul>
 *   <li>{@code renderMainHud} HEAD+cancel — если HotBar включён:
 *       подавляет ванильный хотбар, рендерит Default/Bars статус-бары,
 *       сохраняет renderMountHealth.</li>
 *   <li>{@code renderExperienceLevel} HEAD+cancel — если HotBar включён:
 *       рендерит кастомный XP level number вместо ванильного.</li>
 * </ul>
 *
 * <h2>Известные расхождения (GAP):</h2>
 * <ul>
 *   <li>Статус-бары (Bars mode): blurShape/rectangle -&gt; ctx.fill() (плоский)</li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.hooks.mixin;

import Holo.Project.api.core.HoloCoreAccessor;
import Holo.Project.api.event.events.RenderHudEvent;
import Holo.Project.api.feature.FeatureManagerService;
import Holo.Project.api.hud.HotBarHudSettings;
import Holo.Project.rendering.font.Fonts;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.RenderTickCounter;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameHud.class)
public abstract class MixinInGameHud {

    // =========================================================================
    // Shadows
    // =========================================================================

    @Final
    @Shadow
    private MinecraftClient client;

    /** Ванильные статус-бары (HP/голод/воздух) — вызываем в Default-режиме. */
    @Shadow
    protected abstract void renderStatusBars(DrawContext context);

    /** Ванильное здоровье маунта — всегда вызываем при включённом HotBar. */
    @Shadow
    protected abstract void renderMountHealth(DrawContext context);

    // =========================================================================
    // Unique state — сглаженные значения для Bars mode (1:1 с оригиналом)
    // =========================================================================

    @Unique private float holo$displayedHealth     = 20.0f;
    @Unique private float holo$displayedAbsorption = 0.0f;
    @Unique private float holo$displayedArmor      = 0.0f;
    @Unique private float holo$displayedFood       = 20.0f;
    @Unique private float holo$displayedAir        = 300.0f;

    // =========================================================================
    // Inject 1: RenderHudEvent (существующий inject)
    // =========================================================================

    @Inject(method = "render", at = @At("TAIL"))
    private void holo$onRenderHud(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
        HoloCoreAccessor core = HoloCoreAccessor.getInstance();
        if (core == null || !core.isInitialized()) return;
        core.events().publish(new RenderHudEvent(context, tickCounter.getTickDelta(true)));
    }

    // =========================================================================
    // Inject 2: renderMainHud (F010 HotBar)
    // 1:1 с InGameHudMixin.renderMainHud() оригинала
    // =========================================================================

    @Inject(method = "renderMainHud", at = @At("HEAD"), cancellable = true)
    private void holo$renderMainHud(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
        if (!holo$isHotBarEnabled()) return;

        // Note: attack indicator suppression removed — HEAD cancel already prevents renderMainHud body.
        // (InGameHud.HOTBAR_ATTACK_INDICATOR_BACKGROUND_TEXTURE is private in MC 1.21.4)

        // 1:1: status bars
        if (client.interactionManager != null && client.interactionManager.hasStatusBars()) {
            HotBarHudSettings settings = holo$getSettings();
            if (settings != null && "Bars".equals(settings.statusBarsMode())) {
                holo$renderCustomStatusBars(context, settings);
            } else {
                renderStatusBars(context); // Default mode: vanilla bars
            }
        }

        // 1:1: mount health always
        renderMountHealth(context);

        ci.cancel();
    }

    // =========================================================================
    // Inject 3: renderExperienceLevel (F010 HotBar)
    // 1:1: cancel vanilla + render custom XP level number above hotbar
    // =========================================================================

    @Inject(method = "renderExperienceLevel", at = @At("HEAD"), cancellable = true)
    private void holo$renderExperienceLevel(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
        if (!holo$isHotBarEnabled()) return;

        ClientPlayerEntity player = client.player;
        if (player != null && !player.isSpectator()) {
            int centerX = context.getScaledWindowWidth() / 2;
            int hotbarY = context.getScaledWindowHeight() - 27;
            // 1:1: Fonts.getSize(16).drawCenteredString(matrix, level+"", centerX, hotbarY-9.5, GREEN)
            Fonts.getSize(16, Fonts.Type.INTER_DEFAULT)
                .drawCenteredString(context.getMatrices(), String.valueOf(player.experienceLevel),
                    centerX, hotbarY - 9.5, 0xFF55FF55);
        }

        ci.cancel();
    }

    // =========================================================================
    // Inject 4: renderStatusEffectOverlay (F016 Potions HUD)
    // Подавляет ванильный оверлей зелий (правый верхний угол) когда Potions HUD включён.
    // В MC 1.21.4 метод переименован: renderStatusEffects → renderStatusEffectOverlay.
    // 1:1 с оригиналом: InGameHudMixin отменял renderStatusEffects при включённом Potions.
    // =========================================================================

    @Inject(method = "renderStatusEffectOverlay", at = @At("HEAD"), cancellable = true)
    private void holo$suppressVanillaPotions(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
        if (!holo$isPotionsEnabled()) return;
        ci.cancel();
    }

    @Unique
    private boolean holo$isPotionsEnabled() {
        HoloCoreAccessor core = HoloCoreAccessor.getInstance();
        if (core == null || !core.isInitialized()) return false;
        return core.services().get(FeatureManagerService.class)
            .map(fm -> fm.isEnabled("potions"))
            .orElse(false);
    }

    // =========================================================================
    // Inject 5: renderCrosshair (F020 CrossHair)
    // Подавляет ванильный прицел когда CrossHair включён.
    // Сам рендер выполняется в CrossHairFeature.onRender() через RenderHudEvent.
    // 1:1 с InGameHudMixin.renderCrosshair() оригинала.
    // =========================================================================

    @Inject(method = "renderCrosshair", at = @At("HEAD"), cancellable = true)
    private void holo$suppressVanillaCrosshair(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
        if (!holo$isCrosshairEnabled()) return;
        ci.cancel();
    }

    @Unique
    private boolean holo$isCrosshairEnabled() {
        HoloCoreAccessor core = HoloCoreAccessor.getInstance();
        if (core == null || !core.isInitialized()) return false;
        return core.services().get(FeatureManagerService.class)
            .map(fm -> fm.isEnabled("crosshair"))
            .orElse(false);
    }

    // =========================================================================
    // Helpers
    // =========================================================================

    @Unique
    private boolean holo$isHotBarEnabled() {
        HoloCoreAccessor core = HoloCoreAccessor.getInstance();
        if (core == null || !core.isInitialized()) return false;
        return core.services().get(FeatureManagerService.class)
            .map(fm -> fm.isEnabled("hot_bar"))
            .orElse(false);
    }

    @Unique
    @Nullable
    private HotBarHudSettings holo$getSettings() {
        HoloCoreAccessor core = HoloCoreAccessor.getInstance();
        if (core == null || !core.isInitialized()) return null;
        return core.services().get(HotBarHudSettings.class).orElse(null);
    }

    // =========================================================================
    // Custom status bars — Bars mode
    // 1:1 с renderCustomStatusBars() + HotBarStatusRenderer оригинала
    // =========================================================================

    @Unique
    private void holo$renderCustomStatusBars(DrawContext context, HotBarHudSettings settings) {
        if (client.player == null) return;
        ClientPlayerEntity player = client.player;

        int screenWidth  = context.getScaledWindowWidth();
        int screenHeight = context.getScaledWindowHeight();
        int offsetT = 12;

        float maxHealth  = player.getMaxHealth();
        float health     = player.getHealth();
        float absorption = player.getAbsorptionAmount();
        float armor      = player.getArmor();
        float food       = player.getHungerManager().getFoodLevel();
        float saturation = player.getHungerManager().getSaturationLevel();
        int   maxAir     = player.getMaxAir();
        int   air        = player.getAir();

        // 1:1: lerp 0.2f/frame
        holo$displayedHealth     += (health     - holo$displayedHealth)     * 0.2f;
        holo$displayedAbsorption += (absorption - holo$displayedAbsorption) * 0.2f;
        holo$displayedArmor      += (armor      - holo$displayedArmor)      * 0.2f;
        holo$displayedFood       += (food       - holo$displayedFood)       * 0.2f;
        holo$displayedAir        += (air        - holo$displayedAir)        * 0.2f;

        int barWidth  = 81;
        int barHeight = 9;
        int centerX   = screenWidth / 2;
        int offset    = 91;

        // HP bar (left side)
        int healthX = centerX - offset;
        int healthY = screenHeight - 55 + offsetT;
        holo$renderHealthBar(context, healthX, healthY, barWidth, barHeight, maxHealth, settings);

        // Armor bar (above HP, only if armor > 0)
        if (armor > 0f) {
            holo$renderArmorBar(context, healthX, healthY - 15, barWidth, barHeight, settings);
        }

        // Hunger bar (right side)
        int hungerX = centerX + offset - barWidth;
        int hungerY = screenHeight - 55 + offsetT;
        holo$renderHungerBar(context, hungerX, hungerY, barWidth, barHeight, saturation, settings);

        // Air bar (above hunger, only underwater)
        if (air < maxAir) {
            holo$renderAirBar(context, hungerX, hungerY - 15, barWidth, barHeight, maxAir, settings);
        }

        // XP progress bar
        if (settings.experienceBar()) {
            int expX = centerX - 182 / 2;
            int expY = screenHeight - 33;
            holo$renderExperienceBar(context, expX, expY, 182, 4, settings);
        }
    }

    /**
     * HP bar + absorption overlay.
     * 1:1 с HotBarStatusRenderer.renderHealthBar().
     * GAP: оригинал = blurShape+round+outline. Здесь: ctx.fill().
     */
    @Unique
    private void holo$renderHealthBar(DrawContext ctx, int x, int y, int w, int h,
                                      float maxHealth, HotBarHudSettings s) {
        ctx.fill(x, y, x + w, y + h, 0xCC000000);

        int filled = maxHealth > 0f ? (int) (w * Math.min(holo$displayedHealth / maxHealth, 1f)) : 0;
        if (filled > 0) {
            // colorStart = ColorUtil.multDark(-52429, 0.6F), colorEnd = -43691 (0xFFFF5555)
            if (s.barsGlow()) ctx.fill(x, y, x + filled, y + h, 0x33FF5555);
            ctx.fill(x + 1, y + 1, Math.max(x + 1, x + filled - 1), y + h - 1, 0xFF991E1E);
            if (filled > 2) ctx.fill(x + filled / 2, y + 1, x + filled - 1, y + h - 1, 0xFFFF5555);
        }

        if (holo$displayedAbsorption > 0f) {
            float maxAbs = client.player != null ? client.player.getMaxAbsorption() : 20f;
            int absFilled = maxAbs > 0f ? (int) (w * Math.min(holo$displayedAbsorption / maxAbs, 1f)) : 0;
            if (absFilled > 0) {
                // colorStart = ColorUtil.multDark(-22016, 0.6F), colorEnd = -8909
                if (s.barsGlow()) ctx.fill(x, y, x + absFilled, y + h, 0x33FFAA00);
                ctx.fill(x + 1, y + 1, Math.max(x + 1, x + absFilled - 1), y + h - 1, 0xFF886600);
                if (absFilled > 2) ctx.fill(x + absFilled / 2, y + 1, x + absFilled - 1, y + h - 1, 0xFFFFAA00);
            }
        }

        if (s.barsText()) {
            String text = String.format("%.1f", holo$displayedHealth + holo$displayedAbsorption);
            Fonts.getSize(12, Fonts.Type.INTER_BOLD)
                .drawCenteredString(ctx.getMatrices(), text,
                    x + w / 2.0, y + (h - 12.0) / 2.0 + 5.0, 0xFFFFFFFF);
        }
    }

    /**
     * Armor bar.
     * 1:1 с HotBarStatusRenderer.renderArmorBar().
     */
    @Unique
    private void holo$renderArmorBar(DrawContext ctx, int x, int y, int w, int h, HotBarHudSettings s) {
        ctx.fill(x, y, x + w, y + h, 0xCC000000);
        int filled = (int) (w * Math.min(holo$displayedArmor / 20f, 1f));
        if (filled > 0) {
            // colorStart = ColorUtil.multDark(-12285697, 0.6F), colorEnd = -10048769 (0xFF6266FF)
            if (s.barsGlow()) ctx.fill(x, y, x + filled, y + h, 0x336266FF);
            ctx.fill(x + 1, y + 1, Math.max(x + 1, x + filled - 1), y + h - 1, 0xFF28307A);
            if (filled > 2) ctx.fill(x + filled / 2, y + 1, x + filled - 1, y + h - 1, 0xFF6266FF);
        }
        if (s.barsText()) {
            Fonts.getSize(12, Fonts.Type.INTER_BOLD)
                .drawCenteredString(ctx.getMatrices(), String.format("%.0f", holo$displayedArmor),
                    x + w / 2.0, y + (h - 12.0) / 2.0 + 4.5, 0xFFFFFFFF);
        }
    }

    /**
     * Hunger bar.
     * 1:1 с HotBarStatusRenderer.renderHungerBar() — заполняется справа налево.
     */
    @Unique
    private void holo$renderHungerBar(DrawContext ctx, int x, int y, int w, int h,
                                      float saturation, HotBarHudSettings s) {
        ctx.fill(x, y, x + w, y + h, 0xCC000000);
        float total = holo$displayedFood + saturation;
        int filled  = (int) (w * Math.min(total / 40f, 1f));
        if (filled > 0) {
            // Right-to-left (1:1 с оригиналом: barX = x + width - filledWidth)
            int barX = x + w - filled;
            // colorStart = ColorUtil.multDark(-30720, 0.6F), colorEnd = -21965 (0xFFAAC800)
            if (s.barsGlow()) ctx.fill(barX, y, barX + filled, y + h, 0x33AAC800);
            ctx.fill(barX + 1, y + 1, Math.max(barX + 1, barX + filled - 1), y + h - 1, 0xFF996600);
            if (filled > 2) ctx.fill(barX + filled / 2, y + 1, barX + filled - 1, y + h - 1, 0xFFAAC800);
        }
        if (s.barsText()) {
            Fonts.getSize(12, Fonts.Type.INTER_BOLD)
                .drawCenteredString(ctx.getMatrices(), String.format("%.0f", total),
                    x + w / 2.0, y + (h - 12.0) / 2.0 + 5.0, 0xFFFFFFFF);
        }
    }

    /**
     * Air bar.
     * 1:1 с HotBarStatusRenderer.renderAirBar() — заполняется справа налево.
     */
    @Unique
    private void holo$renderAirBar(DrawContext ctx, int x, int y, int w, int h,
                                   int maxAir, HotBarHudSettings s) {
        ctx.fill(x, y, x + w, y + h, 0xCC000000);
        int filled = maxAir > 0 ? (int) (w * Math.min(holo$displayedAir / maxAir, 1f)) : 0;
        if (filled > 0) {
            int barX = x + w - filled;
            // colorStart = ColorUtil.multDark(-16733441, 0.6F), colorEnd = -13382401 (0xFF334CFF)
            if (s.barsGlow()) ctx.fill(barX, y, barX + filled, y + h, 0x33334CFF);
            ctx.fill(barX + 1, y + 1, Math.max(barX + 1, barX + filled - 1), y + h - 1, 0xFF005A99);
            if (filled > 2) ctx.fill(barX + filled / 2, y + 1, barX + filled - 1, y + h - 1, 0xFF334CFF);
        }
        if (s.barsText()) {
            Fonts.getSize(12, Fonts.Type.INTER_BOLD)
                .drawCenteredString(ctx.getMatrices(), String.format("%.0f", holo$displayedAir),
                    x + w / 2.0, y + (h - 12.0) / 2.0 + 4.5, 0xFFFFFFFF);
        }
    }

    /**
     * XP progress bar.
     * 1:1 с HotBarStatusRenderer.renderExperienceBar().
     */
    @Unique
    private void holo$renderExperienceBar(DrawContext ctx, int x, int y, int w, int h, HotBarHudSettings s) {
        if (client.player == null) return;
        int filled = (int) (w * Math.min(client.player.experienceProgress, 1f));
        if (filled > 0) {
            // colorStart = ColorUtil.multDark(-16711936, 0.6F) = 0xFF009900, colorEnd = 0xFF55FF55
            if (s.barsGlow()) ctx.fill(x, y, x + filled, y + h, 0x2255FF55);
            ctx.fill(x + 1, y + 1, Math.max(x + 1, x + filled - 1), y + h - 1, 0xFF009900);
            if (filled > 2) ctx.fill(x + filled / 2, y + 1, x + filled - 1, y + h - 1, 0xFF55FF55);
        }
    }
}
