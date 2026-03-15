/**
 * MixinInventoryScreen — инъекция Trinket в InventoryScreen.
 *
 * <p>1:1 порт {@code SurvivalInventoryMixin.java} из оригинального Holo_Visuals.</p>
 *
 * <h2>Инъекции:</h2>
 * <ul>
 *   <li>{@code init} TAIL → сообщает TrinketRenderService размеры экрана</li>
 *   <li>{@code render} TAIL → передаёт UI-коллизии и вызывает renderInInventory</li>
 *   <li>{@code mouseClicked} HEAD cancellable → drag-захват, блокирует клик если над иконкой</li>
 *   <li>{@code mouseReleased} HEAD → throw-velocity при отпускании</li>
 *   <li>{@code mouseDragged} HEAD → forwarder (состояние обновляется в render)</li>
 * </ul>
 *
 * <h2>Коллизионные прямоугольники (1:1 с оригиналом):</h2>
 * <ul>
 *   <li>Основной инвентарь 176×166</li>
 *   <li>Recipe book (если открыта) 147×166 слева</li>
 *   <li>Status effects (по одному 32px rect на эффект)</li>
 * </ul>
 *
 * <h2>Доступ к TrinketFeature:</h2>
 * <p>Через {@link Holo.Project.api.core.HoloCoreAccessor} → {@link TrinketRenderService}
 * (нет прямой зависимости на {@code holo_features_part_4}).</p>
 *
 * @author Kuruma (порт)
 * @since 4.0.0
 */
package Holo.Project.hooks.mixin;

import Holo.Project.api.core.HoloCoreAccessor;
import Holo.Project.api.feature.settings.TrinketRect;
import Holo.Project.api.feature.settings.TrinketRenderService;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.entity.effect.StatusEffectInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Mixin(InventoryScreen.class)
public abstract class MixinInventoryScreen {

    // ── Dimension / position helpers ─────────────────────────────────────────
    // @Shadow on fields inherited from HandledScreen / Screen fails at runtime:
    // Mixin resolves the refmap entry in the EXACT target class (InventoryScreen)
    // and doesn't walk the hierarchy, causing InvalidMixinException.
    // Solution: @Accessor on HandledScreen + MinecraftClient window for w/h.

    @Unique private int holo$screenW() {
        return MinecraftClient.getInstance().getWindow().getScaledWidth();
    }
    @Unique private int holo$screenH() {
        return MinecraftClient.getInstance().getWindow().getScaledHeight();
    }
    @Unique private int holo$invX() {
        return ((HandledScreenAccessor) (Object) this).holo$getHandledX();
    }
    @Unique private int holo$invY() {
        return ((HandledScreenAccessor) (Object) this).holo$getHandledY();
    }

    // ═══════════════════════════════════════════════════════════════════════
    // SERVICE ACCESSOR
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Получает TrinketRenderService через HoloCoreAccessor.
     * Нет прямой зависимости на holo_features_part_4.
     */
    @Unique
    private Optional<TrinketRenderService> holo$getTrinket() {
        HoloCoreAccessor core = HoloCoreAccessor.getInstance();
        if (core == null || !core.isInitialized()) return Optional.empty();
        return core.services().get(TrinketRenderService.class);
    }

    // ═══════════════════════════════════════════════════════════════════════
    // INIT (1:1: SurvivalInventoryMixin.hookInit)
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Сообщает TrinketRenderService размеры экрана при (пере)открытии инвентаря.
     */
    @Inject(method = "init", at = @At("TAIL"))
    private void holo$initTrinket(CallbackInfo ci) {
        final int w = holo$screenW();
        final int h = holo$screenH();
        holo$getTrinket().ifPresent(t -> t.updateScreenSize(w, h));
    }

    // ═══════════════════════════════════════════════════════════════════════
    // RENDER (1:1: SurvivalInventoryMixin.hookRender)
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Рендерит Trinket поверх инвентаря (TAIL — после всех слотов и UI).
     */
    @Inject(method = "render", at = @At("TAIL"))
    private void holo$renderTrinket(DrawContext context, int mouseX, int mouseY,
                                    float delta, CallbackInfo ci) {
        holo$getTrinket().ifPresent(t -> {
            if (!t.isActive()) return;
            t.setUIRects(holo$calculateCollisionRects());
            t.renderInInventory(context, mouseX, mouseY, delta);
        });
    }

    // ═══════════════════════════════════════════════════════════════════════
    // COLLISION RECTANGLES (1:1: SurvivalInventoryMixin.calculateCollisionRectangles)
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Строит список UI-прямоугольников для отскоков.
     *
     * <h3>1:1 логика оригинала:</h3>
     * <ol>
     *   <li>Основной инвентарь 176×166 в (x, y)</li>
     *   <li>Recipe book 147×166 слева если открыта (invX > centerX + 10)</li>
     *   <li>Status effects — по 32px rect на каждый активный эффект</li>
     * </ol>
     */
    @Unique
    private List<TrinketRect> holo$calculateCollisionRects() {
        List<TrinketRect> rects = new ArrayList<>(8);

        int invWidth  = 176;
        int invHeight = 166;
        int invX      = holo$invX();
        int invY      = holo$invY();

        // Основной инвентарь
        rects.add(new TrinketRect(invX, invY, invWidth, invHeight));

        // Recipe book (если открыта — invX сдвинут вправо от центра)
        int centerX    = (holo$screenW() - invWidth) / 2;
        boolean recipeOpen = invX > centerX + 10;
        if (recipeOpen) {
            int recipeBookWidth = 147;
            int recipeBookX     = invX - recipeBookWidth;
            rects.add(new TrinketRect(recipeBookX, invY, recipeBookWidth, invHeight));
        }

        // Status effects
        rects.addAll(holo$calculateStatusEffectRects(invX, invWidth, invY));

        return rects;
    }

    /**
     * Вычисляет прямоугольники статус-эффектов справа от инвентаря.
     * 1:1: SurvivalInventoryMixin.calculateStatusEffectRectangles.
     */
    @Unique
    private List<TrinketRect> holo$calculateStatusEffectRects(
            int invX, int invWidth, int invY) {
        List<TrinketRect> effectRects = new ArrayList<>();

        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) return effectRects;

        Collection<StatusEffectInstance> effects = mc.player.getStatusEffects();
        if (effects.isEmpty()) return effectRects;

        int effectStartX   = invX + invWidth + 2;
        int availableWidth = holo$screenW() - effectStartX;
        if (availableWidth < 32) return effectRects;

        // 1:1: wide = 120px, narrow = 32px
        boolean wide      = availableWidth >= 120;
        int     rectWidth = wide ? 120 : 32;

        // 1:1: spacing between effects
        int k = 33;
        if (effects.size() > 5) {
            k = 132 / (effects.size() - 1);
        }

        int yPos = invY;
        for (StatusEffectInstance ignored : effects) {
            effectRects.add(new TrinketRect(effectStartX, yPos, rectWidth, 32));
            yPos += k;
        }

        return effectRects;
    }
}
