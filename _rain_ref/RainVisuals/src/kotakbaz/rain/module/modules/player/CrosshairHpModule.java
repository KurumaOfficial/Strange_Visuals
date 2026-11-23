package kotakbaz.rain.module.modules.player;

import kotakbaz.rain.event.Subscribe;
import kotakbaz.rain.event.impl.AttackEvent;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.util.MinecraftAccess;

import kotlin.jvm.internal.Intrinsics;

import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix3x2fStack;

public final class CrosshairHpModule extends ClientModule {
    private static long lastAttackAt;
    private static final int TEXT_Y_OFFSET = 7;
    @Nullable private static PlayerEntity target;
    @NotNull public static final CrosshairHpModule INSTANCE;

    private final boolean isUsableTarget(PlayerEntity var1) {
        return !var1.isRemoved() && var1.isAlive() && !var1.isInvisible();
    }

    public final void render(@NotNull DrawContext var1) {
        Intrinsics.checkNotNullParameter(var1, "context");
        if (this.isEnabled()) {
            if (this.timeSinceLastAttack() <= 10000L) {
                if (target != null) {
                    PlayerEntity var2 = target;
                    if (this.isUsableTarget(var2)) {
                        this.renderIndicator(var1, var2);
                    }
                }
            }
        }
    }

    private final void renderIndicator(DrawContext var1, PlayerEntity var2) {
        int var3 = (int) var2.getHealth();
        float var4 = 1.0F;
        String var5 = "" + this.healthFormatting(var3) + var3;
        TextRenderer var10000 = MinecraftAccess.getMc().textRenderer;
        Intrinsics.checkNotNullExpressionValue(var10000, "font");
        TextRenderer var7 = var10000;
        String var8 = var5;
        boolean var9 = false;
        int var6 = var7.getWidth(var8);
        int var10 = (int) (MinecraftAccess.getMc().getWindow().getScaledHeight() / (var4 * 2.0F));
        int var11 =
                (int)
                        (MinecraftAccess.getMc().getWindow().getScaledWidth() / (var4 * 2.0F)
                                - var6 / 2.0F);
        Matrix3x2fStack var13 = var1.getMatrices();
        Intrinsics.checkNotNullExpressionValue(var13, "pose(...)");
        Matrix3x2fStack var12 = var13;
        var12.pushMatrix();
        if (var4 > 1.0F) {
            var12.scale(var4, var4);
        }

        var1.drawText(
                MinecraftAccess.getMc().textRenderer,
                (Text) Text.literal(var5),
                var11,
                var10 + 7,
                -65536,
                true);
        var12.popMatrix();
    }

    public void onDisable() {
        lastAttackAt = 0L;
        target = null;
    }

    private final Formatting healthFormatting(float var1) {
        return var1 <= 5.0F
                ? Formatting.RED
                : (var1 <= 10.0F
                        ? Formatting.GOLD
                        : (var1 <= 15.0F
                                ? Formatting.YELLOW
                                : (var1 <= 20.0F ? Formatting.GREEN : Formatting.DARK_GREEN)));
    }

    @Subscribe
    public final void onAttack(@NotNull AttackEvent var1) {
        Intrinsics.checkNotNullParameter(var1, "event");
        Entity var3 = var1.getEntity();
        PlayerEntity var2 = var3 instanceof PlayerEntity ? (PlayerEntity) var3 : null;
        if (var2 != null && this.isUsableTarget(var2)) {
            lastAttackAt = System.currentTimeMillis();
            if (target != var2) {
                target = var2;
            }
        } else {
            lastAttackAt = 0L;
        }
    }

    private final long timeSinceLastAttack() {
        return System.currentTimeMillis() - lastAttackAt;
    }

    private CrosshairHpModule() {
        super(
                "CrosshairHP",
                ModuleCategories.getPLAYER(),
                "Displays target HP under the crosshair",
                "CrosshairHpModule");
    }

    static {
        INSTANCE = new CrosshairHpModule();
    }
}
