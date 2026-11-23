package pulse.utils.render;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class LayerManager {
   private static final LayerManager a = new LayerManager();
   private final Map<LayerManager.Layer, List<LayerManager.HitArea>> b = new EnumMap<>(LayerManager.Layer.class);
   private LayerManager.Layer c = null;
   private boolean d = false;
   private int e = 0;
   private int f = 0;

   private LayerManager() {
      for (LayerManager.Layer var4 : LayerManager.Layer.values()) {
         this.b.put(var4, new ArrayList<>());
      }
   }

   public static LayerManager a() {
      return a;
   }

   public void b() {
      for (List var2 : this.b.values()) {
         var2.clear();
      }

      this.c = null;
      this.d = false;
   }

   public void a(int var1, int var2) {
      this.e = var1;
      this.f = var2;
      this.d = true;
   }

   public void a(LayerManager.Layer var1, float var2, float var3, float var4, float var5) {
      this.a(var1, var2, var3, var4, var5, 0.0F);
   }

   public void a(LayerManager.Layer var1, float var2, float var3, float var4, float var5, float var6) {
      this.b.get(var1).add(new LayerManager.HitArea(var2, var3, var4, var5, var6));
      this.d = true;
   }

   public void a(LayerManager.Layer var1) {
      this.b.get(var1).clear();
      this.d = true;
   }

   private void d() {
      if (this.d) {
         this.e();
         this.d = false;
      }
   }

   private void e() {
      this.c = null;
      int var1 = -1;

      for (LayerManager.Layer var5 : LayerManager.Layer.values()) {
         for (LayerManager.HitArea var8 : this.b.get(var5)) {
            if (var8.a(this.e, this.f) && var5.a() > var1) {
               var1 = var5.a();
               this.c = var5;
            }
         }
      }
   }

   public boolean b(LayerManager.Layer var1) {
      this.d();
      return this.c == null ? true : var1.a() >= this.c.a();
   }

   public boolean a(LayerManager.Layer var1, double var2, double var4) {
      LayerManager.Layer var6 = this.a(var2, var4);
      return var6 == null ? true : var1.a() >= var6.a();
   }

   public LayerManager.Layer a(double var1, double var3) {
      LayerManager.Layer var5 = null;
      int var6 = -1;

      for (LayerManager.Layer var10 : LayerManager.Layer.values()) {
         for (LayerManager.HitArea var13 : this.b.get(var10)) {
            if (var13.a(var1, var3) && var10.a() > var6) {
               var6 = var10.a();
               var5 = var10;
            }
         }
      }

      return var5;
   }

   public LayerManager.Layer c() {
      this.d();
      return this.c;
   }

   public boolean c(LayerManager.Layer var1) {
      return !this.b.get(var1).isEmpty();
   }

   public boolean d(LayerManager.Layer var1) {
      for (LayerManager.Layer var5 : LayerManager.Layer.values()) {
         if (var5.a() > var1.a() && !this.b.get(var5).isEmpty()) {
            return true;
         }
      }

      return false;
   }

   public boolean b(LayerManager.Layer var1, double var2, double var4) {
      for (LayerManager.HitArea var8 : this.b.get(var1)) {
         if (var8.a(var2, var4)) {
            return true;
         }
      }

      return false;
   }

   public boolean c(LayerManager.Layer var1, double var2, double var4) {
      for (LayerManager.Layer var9 : LayerManager.Layer.values()) {
         if (var9.a() >= var1.a() && this.b(var9, var2, var4)) {
            return true;
         }
      }

      return false;
   }

   public boolean d(LayerManager.Layer var1, double var2, double var4) {
      LayerManager.Layer var6 = this.a(var2, var4);
      return var6 == null ? false : var6.a() > var1.a();
   }

   @Environment(EnvType.CLIENT)
   private static class HitArea {
      final float a;
      final float b;
      final float c;
      final float d;
      final float e;

      HitArea(float var1, float var2, float var3, float var4, float var5) {
         this.a = var1;
         this.b = var2;
         this.c = var3;
         this.d = var4;
         this.e = var5;
      }

      boolean a(double var1, double var3) {
         return var1 >= this.a && var1 <= this.a + this.c && var3 >= this.b && var3 <= this.b + this.d;
      }
   }

   @Environment(EnvType.CLIENT)
   public static enum Layer {
      a(0),
      b(1),
      c(2),
      d(3),
      e(4),
      f(5),
      g(6),
      h(7),
      i(8);

      private final int j;

      private Layer(int var3) {
         this.j = var3;
      }

      public int a() {
         return this.j;
      }

      private static LayerManager.Layer[] b() {
         return new LayerManager.Layer[]{a, b, c, d, e, f, g, h, i};
      }
   }
}
