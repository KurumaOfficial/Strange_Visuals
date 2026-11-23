package kotakbaz.rain.render.ui;

import kotakbaz.rain.render.font.FontRegistry;
import kotakbaz.rain.render.font.MsdfFont;
import kotakbaz.rain.render.pipeline.ClientRenderPipeline;

import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;

import java.awt.Color;
import java.util.Collection;
import java.util.concurrent.ConcurrentLinkedQueue;

public final class GuiRenderQueue {
    @NotNull public static final GuiRenderQueue INSTANCE;
    @NotNull private static final ConcurrentLinkedQueue<GuiRenderQueueRequest> pending;
    private static final float LOGO_SMOOTHNESS = -0.65F;

    @JvmStatic
    public static final void enqueueA(
            float var0, float var1, float var2, int var3, @NotNull ClientRenderPipeline var4) {
        Intrinsics.checkNotNullParameter(var4, "pipeline");
        if (!(var2 <= 0.0F) && var3 >>> 24 != 0) {
            pending.add(new GuiRenderQueueRequest(var0, var1, var2, var3, var4));
        }
    }

    private GuiRenderQueue() {}

    public final void renderQueuedFrom(@NotNull ClientRenderPipeline[] var1) {
        Intrinsics.checkNotNullParameter(var1, "pipelines");
        int var2 = pending.size();

        for (int var3 = 0; var3 < var2; var3++) {
            boolean var5 = false;
            GuiRenderQueueRequest var10000 = (GuiRenderQueueRequest) pending.poll();
            if (var10000 != null) {
                GuiRenderQueueRequest var6 = var10000;
                if (!ArraysKt.contains(var1, var6.getPipeline())) {
                    pending.add(var6);
                } else {
                    MsdfFont.drawCenteredText$default(
                            FontRegistry.INSTANCE
                                    .getLOGO()
                                    .priority(var6.getPipeline())
                                    .smoothness(-0.65F)
                                    .spacing(0.0F)
                                    .resetFade(),
                            "a",
                            var6.getX(),
                            var6.getY(),
                            var6.getSize(),
                            new Color(var6.getArgb(), true),
                            0.0F,
                            32,
                            null);
                }
            }
        }
    }

    @JvmStatic
    public static final boolean hasPending() {
        return !((Collection) pending).isEmpty();
    }

    public final void renderQueued(@NotNull ClientRenderPipeline... var1) {
        Intrinsics.checkNotNullParameter(var1, "pipelines");
        this.renderQueuedFrom(var1);
    }

    @JvmStatic
    public static final void enqueueA(float var0, float var1, float var2, int var3) {
        enqueueA(var0, var1, var2, var3, ClientRenderPipeline.GUI_SPECIAL);
    }

    static {
        INSTANCE = new GuiRenderQueue();
        pending = new ConcurrentLinkedQueue();
    }
}
