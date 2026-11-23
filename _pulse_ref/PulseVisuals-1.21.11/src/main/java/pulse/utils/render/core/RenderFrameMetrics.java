package pulse.utils.render.core;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public final class RenderFrameMetrics {
   private static final RenderFrameMetrics a = new RenderFrameMetrics();
   private long b = 0L;
   private int c = 0;
   private int d = 0;
   private volatile RenderFrameMetrics.FrameMetricsSnapshot e = new RenderFrameMetrics.FrameMetricsSnapshot(0L, 0, 0);

   private RenderFrameMetrics() {
   }

   public static RenderFrameMetrics a() {
      return a;
   }

   public void a(int var1, int var2) {
      if (var1 > 0 && var2 > 0) {
         this.b = System.nanoTime();
         this.c = 0;
         this.d = 0;
      }
   }

   public void a(int var1) {
      if (var1 < 0) {
         var1 = 0;
      }

      this.c++;
      this.d += var1;
   }

   public void b() {
      long var1 = System.nanoTime();
      long var3;
      if (this.b <= 0L) {
         var3 = 0L;
      } else {
         var3 = Math.max(0L, var1 - this.b);
      }

      this.e = new RenderFrameMetrics.FrameMetricsSnapshot(var3, this.c, this.d);
      this.b = var1;
      this.c = 0;
      this.d = 0;
   }

   public RenderFrameMetrics.FrameMetricsSnapshot c() {
      return this.e;
   }

   @Environment(EnvType.CLIENT)
   public record FrameMetricsSnapshot(long frameDurationNanos, int drawCalls, int triangles) {
      public FrameMetricsSnapshot(long frameDurationNanos, int drawCalls, int triangles) {
         frameDurationNanos = Math.max(0L, frameDurationNanos);
         drawCalls = Math.max(0, drawCalls);
         triangles = Math.max(0, triangles);
         this.frameDurationNanos = frameDurationNanos;
         this.drawCalls = drawCalls;
         this.triangles = triangles;
      }

      public double a() {
         return this.frameDurationNanos / 1000000.0;
      }

      public double b() {
         return this.frameDurationNanos > 0L ? 1.0E9 / this.frameDurationNanos : 0.0;
      }
   }
}
