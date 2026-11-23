package kotakbaz.rain.module.modules.hud;

import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.module.modules.player.ChangeHandModule;
import kotakbaz.rain.setting.impl.BooleanSetting;
import kotakbaz.rain.util.MinecraftAccess;

import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import net.minecraft.util.Identifier;

import org.jetbrains.annotations.NotNull;

public final class ArmorHUDModule extends ClientModule {
    private static final float DURABILITY_TEXT_SCALE = 0.75F;
    @NotNull private static final BooleanSetting showDamage;
    @NotNull public static final ArmorHUDModule INSTANCE;
    @NotNull private static final Identifier hotbarTexture;

    private ArmorHUDModule() {
        super(
                "ArmorHUD",
                ModuleCategories.getHUD(),
                "Отображение состояния брони",
                "ArmorHudModule");
    }

    private final void drawBackground(DrawContext var1, int var2, int var3) {
        var1.drawTexture(
                RenderPipelines.GUI_TEXTURED,
                hotbarTexture,
                var2,
                var3,
                0.0F,
                0.0F,
                61,
                22,
                182,
                22);
        var1.drawTexture(
                RenderPipelines.GUI_TEXTURED,
                hotbarTexture,
                var2 + 60,
                var3,
                160.0F,
                0.0F,
                22,
                22,
                182,
                22);
    }

    private final int durabilityColor(float var1) {
        return var1 > 0.55F ? -11141291 : (var1 > 0.25F ? -171 : -43691);
    }

    private final void drawArmorSlot(
            DrawContext var1, ItemStack var2, int var3, int var4, int var5) {
        if (!var2.isEmpty()) {
            int var6 = var4 + var3 * 20 + 3;
            int var7 = var5 + 3;
            if ((Boolean) showDamage.getValue()) {
                this.drawDurability(var1, var2, var6, var5 - 7);
            }

            var1.drawItem(var2, var6, var7);
            var1.drawStackOverlay(MinecraftAccess.getMc().textRenderer, var2, var6, var7, null);
        }
    }

    private final void drawDurability(DrawContext var1, ItemStack var2, int var3, int var4) {
        if (var2.isDamageable()) {
            int var5 = RangesKt.coerceAtLeast(var2.getMaxDamage(), 1);
            String var6 = String.valueOf(RangesKt.coerceAtLeast(var5 - var2.getDamage(), 0));
            int var7 = this.durabilityColor((float) (var5 - var2.getDamage()) / var5);
            float var10000 = (var3 + 8) / 0.75F;
            TextRenderer var10001 = MinecraftAccess.getMc().textRenderer;
            Intrinsics.checkNotNullExpressionValue(var10001, "font");
            TextRenderer var9 = var10001;
            String var10 = var6;
            boolean var11 = false;
            int var8 = MathKt.roundToInt(var10000 - var9.getWidth(var10) / 2.0F);
            int var12 = MathKt.roundToInt(var4 / 0.75F);
            var1.getMatrices().pushMatrix();
            var1.getMatrices().scale(0.75F, 0.75F);
            var1.drawTextWithShadow(MinecraftAccess.getMc().textRenderer, var6, var8, var12, var7);
            var1.getMatrices().popMatrix();
        }
    }

    public final void renderInGameHud(@NotNull DrawContext var1) {
        Intrinsics.checkNotNullParameter(var1, "context");
        if (this.isEnabled()) {
            ClientPlayerEntity var10000 = MinecraftAccess.getMc().player;
            if (var10000 != null) {
                ClientPlayerEntity var2 = var10000;
                int var3 = MinecraftAccess.getMc().getWindow().getScaledWidth();
                int var4 = MinecraftAccess.getMc().getWindow().getScaledHeight();
                int var5 = (var3 - 182) / 2;
                int var6 = var4 - 22;
                int var7 =
                        var2.getMainArm() == Arm.LEFT
                                        && !ChangeHandModule.INSTANCE
                                                .shouldKeepLeftOffhandSlotInHud()
                                ? 28
                                : 0;
                int var8 = var5 + 190 + var7;
                this.drawBackground(var1, var8, var6);
                ItemStack var10002 = var2.getEquippedStack(EquipmentSlot.HEAD);
                Intrinsics.checkNotNullExpressionValue(var10002, "getItemBySlot(...)");
                this.drawArmorSlot(var1, var10002, 0, var8, var6);
                var10002 = var2.getEquippedStack(EquipmentSlot.CHEST);
                Intrinsics.checkNotNullExpressionValue(var10002, "getItemBySlot(...)");
                this.drawArmorSlot(var1, var10002, 1, var8, var6);
                var10002 = var2.getEquippedStack(EquipmentSlot.LEGS);
                Intrinsics.checkNotNullExpressionValue(var10002, "getItemBySlot(...)");
                this.drawArmorSlot(var1, var10002, 2, var8, var6);
                var10002 = var2.getEquippedStack(EquipmentSlot.FEET);
                Intrinsics.checkNotNullExpressionValue(var10002, "getItemBySlot(...)");
                this.drawArmorSlot(var1, var10002, 3, var8, var6);
            }
        }
    }

    static {
        Identifier var10000 = Identifier.ofVanilla("textures/gui/sprites/hud/hotbar.png");
        Intrinsics.checkNotNullExpressionValue(var10000, "withDefaultNamespace(...)");
        INSTANCE = new ArmorHUDModule();
        showDamage =
                ArmorHUDModule.INSTANCE.booleanSetting("Отображать прочность", true, "showDamage");
        hotbarTexture = var10000;
    }
}
