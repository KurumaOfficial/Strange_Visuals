/**
 * Mixin for DrawContext — перехват рендеринга overlay-элементов предметов.
 *
 * <h2>F022 ItemOverlay integration:</h2>
 * <ul>
 *   <li>drawItem (scale) — масштабирование предмета через MatrixStack (ThreadLocal guard)</li>
 *   <li>drawItemBar      — кастомный прогрессбар прочности (отменяет vanilla)</li>
 *   <li>drawStackCount   — кастомный счётчик стопок (отменяет vanilla)</li>
 *   <li>drawCooldownProgress — кастомный кулдаун Bar/Ring (отменяет vanilla)</li>
 * </ul>
 *
 * <h2>1:1 с оригиналом (DrawContextMixin.java):</h2>
 * <p>Scale-inject использует ThreadLocal guard для предотвращения рекурсии
 * при вызове drawItem внутри самого drawItem (e.g. рендер зачарованного предмета).</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.hooks.mixin;

import Holo.Project.api.core.HoloCoreAccessor;
import Holo.Project.api.feature.settings.ItemOverlaySettings;
import Holo.Project.hooks.render.ItemOverlayRenderer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(DrawContext.class)
public abstract class MixinDrawContext {

    @Unique
    private static final ThreadLocal<Boolean> IS_SCALING = ThreadLocal.withInitial(() -> false);

    @Shadow
    public abstract MatrixStack getMatrices();

    // ═══════════════════════════════════════════════════════════════════════════════
    // INJECT 1 & 2: drawItem scale (HEAD → start, RETURN → end)
    // 1:1 с оригиналом — ThreadLocal guard предотвращает рекурсию
    // ═══════════════════════════════════════════════════════════════════════════════

    @Inject(
        method = "drawItem(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/world/World;Lnet/minecraft/item/ItemStack;IIII)V",
        at = @At("HEAD")
    )
    private void holo$onDrawItemScaleStart(
            LivingEntity entity, World world, ItemStack stack,
            int x, int y, int seed, int z, CallbackInfo ci) {
        if (IS_SCALING.get()) return;

        ItemOverlaySettings s = holo$getSettings();
        if (s == null || !s.isEnabled() || !s.isEnableItemScale()) return;

        float scale = s.getItemScale();
        if (scale == 1.0F) return;

        IS_SCALING.set(true);
        MatrixStack matrices = this.getMatrices();
        matrices.push();
        float centerX = x + 8.0F;
        float centerY = y + 8.0F;
        matrices.translate(centerX, centerY, 0.0F);
        matrices.scale(scale, scale, 1.0F);
        matrices.translate(-centerX, -centerY, 0.0F);
    }

    @Inject(
        method = "drawItem(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/world/World;Lnet/minecraft/item/ItemStack;IIII)V",
        at = @At("RETURN")
    )
    private void holo$onDrawItemScaleEnd(
            LivingEntity entity, World world, ItemStack stack,
            int x, int y, int seed, int z, CallbackInfo ci) {
        if (IS_SCALING.get()) {
            this.getMatrices().pop();
            IS_SCALING.set(false);
        }
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // INJECT 3: drawItemBar — кастомный прогрессбар прочности
    // ═══════════════════════════════════════════════════════════════════════════════

    @Inject(method = "drawItemBar", at = @At("HEAD"), cancellable = true)
    private void holo$onDrawItemBar(ItemStack stack, int x, int y, CallbackInfo ci) {
        if (ItemOverlayRenderer.renderItemBar((DrawContext)(Object)this, stack, x, y)) {
            ci.cancel();
        }
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // INJECT 4: drawStackCount — кастомный счётчик стопок
    // ═══════════════════════════════════════════════════════════════════════════════

    @Inject(method = "drawStackCount", at = @At("HEAD"), cancellable = true)
    private void holo$onDrawStackCount(
            TextRenderer textRenderer, ItemStack stack,
            int x, int y, @Nullable String stackCountText, CallbackInfo ci) {
        if (ItemOverlayRenderer.renderStackCount(
                (DrawContext)(Object)this, textRenderer, stack, x, y, stackCountText)) {
            ci.cancel();
        }
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // INJECT 5: drawCooldownProgress — кастомный кулдаун Bar/Ring
    // ═══════════════════════════════════════════════════════════════════════════════

    @Inject(method = "drawCooldownProgress", at = @At("HEAD"), cancellable = true)
    private void holo$onDrawCooldownProgress(ItemStack stack, int x, int y, CallbackInfo ci) {
        MinecraftClient mc = MinecraftClient.getInstance();
        // 1:1: getCooldownProgress(stack, tickDelta)
        float cooldownProgress = mc.player == null ? 0.0F
                : mc.player.getItemCooldownManager()
                      .getCooldownProgress(stack, mc.getRenderTickCounter().getTickDelta(true));
        if (ItemOverlayRenderer.renderCooldownProgress((DrawContext)(Object)this, x, y, cooldownProgress)) {
            ci.cancel();
        }
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // UTIL — ServiceRegistry access
    // ═══════════════════════════════════════════════════════════════════════════════

    @Unique
    @Nullable
    private static ItemOverlaySettings holo$getSettings() {
        HoloCoreAccessor core = HoloCoreAccessor.getInstance();
        if (core == null || !core.isInitialized()) return null;
        return core.services().get(ItemOverlaySettings.class).orElse(null);
    }
}
