package kotakbaz.rain.ui.hud;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import kotakbaz.rain.config.DraggableConfigStore;
import kotakbaz.rain.input.KeybindDispatcher;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.ui.animation.LegacyEasing;
import kotakbaz.rain.ui.animation.ValueAnimation;

import kotlin.jvm.internal.Intrinsics;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.Window;

import org.jetbrains.annotations.NotNull;

import java.util.Collection;
import java.util.Iterator;

public final class DraggableElement {
    private boolean hasStoredPosition;
    private ClientModule module;
    private boolean isDragging;
    @NotNull private final ValueAnimation yAnimation;
    private float offsetX;
    private boolean horizontalCenterLocked;

    @Expose
    @SerializedName("name")
    private String name;

    @NotNull private final ValueAnimation xAnimation = new ValueAnimation();

    @Expose
    @SerializedName("y")
    private float y;

    private float width;

    @Expose
    @SerializedName("x")
    private float x;

    private float offsetY;
    private float targetY;
    private float targetX;
    private float height;

    private final boolean hovered(
            float var1, float var2, float var3, float var4, float var5, float var6) {
        return var1 >= var3 && var2 >= var4 && var1 <= var3 + var5 && var2 <= var4 + var6;
    }

    public final void setY(float var1) {
        this.y = var1;
    }

    public DraggableElement(
            @NotNull ClientModule var1, @NotNull String var2, float var3, float var4) {
        this(prepareConstructor1(var1, var2, var3, var4), var1, var2, var3, var4);
    }

    @NotNull
    public final DraggableElement lockHorizontalCenter() {
        this.horizontalCenterLocked = true;
        return this;
    }

    private final float roundToHalf(float var1) {
        return (float) Math.rint(var1 * 2.0F) / 2.0F;
    }

    public final int mouseY() {
        return KeybindDispatcher.INSTANCE.mouseY();
    }

    public final boolean isHovering() {
        return this.hovered(this.mouseX(), this.mouseY(), this.x, this.y, this.width, this.height);
    }

    public final int mouseX() {
        return KeybindDispatcher.INSTANCE.mouseX();
    }

    public final void setHeight(float var1) {
        this.height = var1;
    }

    public final void onClick(int var1, int var2) {
        if (var1 == 0 && this.isHovering() && var2 == 1) {
            Collection var10000 = DraggableConfigStore.INSTANCE.getDraggables().values();
            Intrinsics.checkNotNullExpressionValue(var10000, "<get-values>(...)");
            var var4 = (Iterable & Collection) var10000;
            boolean var5 = false;
            boolean var10;
            if (((Collection) var4).isEmpty()) {
                var10 = false;
            } else {
                Iterator var6 = var4.iterator();

                while (true) {
                    if (!var6.hasNext()) {
                        var10 = false;
                        break;
                    }

                    Object var7 = var6.next();
                    DraggableElement var8 = (DraggableElement) var7;
                    boolean var9 = false;
                    if (var8.isDragging) {
                        var10 = true;
                        break;
                    }
                }
            }

            boolean var3 = var10;
            if (!var3) {
                this.isDragging = true;
                this.offsetX = this.mouseX() - this.x;
                this.offsetY = this.mouseY() - this.y;
            }
        } else if (var1 == 0 && var2 == 0) {
            this.isDragging = false;
        }
    }

    @NotNull
    public final ClientModule getModule() {
        if (this.module != null) {
            return this.module;
        }

        Intrinsics.throwUninitializedPropertyAccessException("module");
        return null;
    }

    public final void restoreTo(float var1, float var2) {
        this.snapTo(var1, var2);
        this.hasStoredPosition = true;
    }

    public final float getY() {
        return this.y;
    }

    private final void clampTarget() {
        MinecraftClient var10000 = MinecraftClient.getInstance();
        if (var10000 != null) {
            MinecraftClient var1 = var10000;
            Window var6 = var1.getWindow();
            if (var6 != null) {
                Window var2 = var6;
                float var3 = 3.0F;
                float var4 = var2.getScaledWidth();
                float var5 = var2.getScaledHeight();
                if (this.targetX < var3) {
                    this.targetX = var3;
                }

                if (this.targetY < var3) {
                    this.targetY = var3;
                }

                if (this.targetX + this.width > var4 - var3) {
                    this.targetX = var4 - this.width - var3;
                }

                if (this.targetY + this.height > var5 - var3) {
                    this.targetY = var5 - this.height - var3;
                }
            }
        }
    }

    public final boolean getHasStoredPosition() {
        return this.hasStoredPosition;
    }

    public final float getWidth() {
        return this.width;
    }

    public final void setWidth(float var1) {
        this.width = var1;
    }

    private DraggableElement() {
        this.yAnimation = new ValueAnimation();
    }

    public final void setX(float var1) {
        this.x = var1;
    }

    public final boolean isDragging() {
        return this.isDragging;
    }

    private final float centeredX() {
        Window var10000 = MinecraftClient.getInstance().getWindow();
        Intrinsics.checkNotNullExpressionValue(var10000, "getWindow(...)");
        Window var1 = var10000;
        return this.roundToHalf((var1.getScaledWidth() - this.width) / 2.0F);
    }

    public final float getX() {
        return this.x;
    }

    public final void snapTo(float var1, float var2) {
        float var3 = this.roundToHalf(var1);
        float var4 = this.roundToHalf(var2);
        this.x = var3;
        this.y = var4;
        this.targetX = var3;
        this.targetY = var4;
        this.xAnimation.snap(var3);
        this.yAnimation.snap(var4);
    }

    public final void onDraw() {
        if (this.isDragging) {
            float var1 =
                    this.horizontalCenterLocked ? this.centeredX() : this.mouseX() - this.offsetX;
            HudAlignmentPos var2 =
                    HudAlignment.INSTANCE.snap(this, var1, this.mouseY() - this.offsetY);
            this.targetX = this.horizontalCenterLocked ? this.centeredX() : var2.getX();
            this.targetY = var2.getY();
            this.clampTarget();
        } else if (this.horizontalCenterLocked) {
            this.targetX = this.centeredX();
            this.clampTarget();
        }

        this.xAnimation.update();
        this.yAnimation.update();
        this.xAnimation.run(this.targetX, 70L, LegacyEasing.SINE_OUT);
        this.yAnimation.run(this.targetY, 70L, LegacyEasing.SINE_OUT);
        this.x = this.roundToHalf(this.xAnimation.get());
        this.y = this.roundToHalf(this.yAnimation.get());
    }

    @NotNull
    public final String getName() {
        if (this.name != null) {
            return this.name;
        }

        Intrinsics.throwUninitializedPropertyAccessException("name");
        return null;
    }

    public final float getHeight() {
        return this.height;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull ClientModule var1, @NotNull String var2, float var3, float var4) {

        Intrinsics.checkNotNullParameter(var1, "module");
        Intrinsics.checkNotNullParameter(var2, "name");

        return null;
    }

    private DraggableElement(
            ConstructorPrelude1 constructorPrelude,
            @NotNull ClientModule var1,
            @NotNull String var2,
            float var3,
            float var4) {
        this();
        this.module = var1;
        this.name = var2;
        this.snapTo(var3, var4);
    }
}
