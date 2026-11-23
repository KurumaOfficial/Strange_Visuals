package kotakbaz.rain.render.matrix;

import com.mojang.blaze3d.systems.ProjectionType;
import com.mojang.blaze3d.systems.RenderSystem;

import kotakbaz.rain.client.ClientConstants;
import kotakbaz.rain.util.MinecraftAccess;

import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

import net.minecraft.client.render.ProjectionMatrix2;

import org.jetbrains.annotations.NotNull;
import org.joml.Matrix4fStack;
import org.joml.Vector3f;

public final class RenderMatrices {
    @NotNull private static final ProjectionMatrix2 matrix;
    @JvmField @NotNull public static final Matrix4fStack matrix4fStack;
    @NotNull public static final RenderMatrices INSTANCE;

    private RenderMatrices() {}

    public final void startScale(float var1, float var2, float var3) {
        matrix4fStack.translate(var1, var2, 0.0F);
        matrix4fStack.scale(var3, var3, 1.0F);
        matrix4fStack.translate(-var1, -var2, 0.0F);
    }

    public final void scaledProjection() {
        float var1 = (float) MinecraftAccess.getMc().getWindow().getScaledWidth() / 2;
        float var2 = (float) MinecraftAccess.getMc().getWindow().getScaledHeight() / 2;
        RenderSystem.setProjectionMatrix(matrix.set(var1, var2), ProjectionType.PERSPECTIVE);
    }

    public final void transformPosition(@NotNull Vector3f var1) {
        Intrinsics.checkNotNullParameter(var1, "position");
        if ((matrix4fStack.properties() & 4) == 0) {
            matrix4fStack.transformPosition(var1);
        }
    }

    public final void unscaledProjection() {
        float var1 = MinecraftAccess.getMc().getWindow().getScaledWidth();
        float var2 = MinecraftAccess.getMc().getWindow().getScaledHeight();
        RenderSystem.setProjectionMatrix(matrix.set(var1, var2), ProjectionType.ORTHOGRAPHIC);
    }

    public final void popMatrix() {
        matrix4fStack.popMatrix();
    }

    public final void pushMatrix() {
        matrix4fStack.pushMatrix();
    }

    public final void reset() {
        matrix4fStack.identity();
    }

    static {
        Matrix4fStack var0 = new Matrix4fStack(16);
        Matrix4fStack var1 = var0;
        boolean var2 = false;
        var1.identity();
        INSTANCE = new RenderMatrices();
        matrix =
                new ProjectionMatrix2(ClientConstants.getCLIENT_ID() + "", -1000.0F, 1000.0F, true);
        matrix4fStack = var0;
    }
}
