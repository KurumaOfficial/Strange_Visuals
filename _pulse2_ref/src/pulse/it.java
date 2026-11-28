package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import lombok.Generated;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.item.Item;

@io(
   a = true
)
public class it extends in {
   private static final Minecraft a;
   private final List<it.b> b;
   private List<it.a> c;
   private it.a d;
   private long e;
   private int f;
   private static final long g = 1000L;
   private boolean h;
   private boolean i;
   private boolean j;

   public it() {
      this.compiled$init$5e8b4f61$1142();
   }

   @EventHandler
   public native void a(cr var1);

   public native boolean d();

   public native boolean e();

   private native boolean a(it.b var1);

   @Generated
   public native List<it.a> f();

   @Generated
   public native it.a g();

   @Generated
   public native boolean h();

   @Generated
   public native boolean i();

   static {
      NativeMethodLookup.lookup(it.class, 1055);
      compiled$clinit$5e8b4f61();
   }

   public static class a {
      private final String a;
      private final Item b;
      private final Holder<MobEffect> c;
      private final boolean d;
      private final int e;
      private final String f;
      private final String g;
      private final boolean h;

      public a(String var1, Item var2, int var3, boolean var4) {
         this.compiled$init$68f4ffde$1138(var1, var2, var3, var4);
      }

      public a(String var1, Holder<MobEffect> var2, int var3, boolean var4) {
         this.compiled$init$68f4ffde$1139(var1, var2, var3, var4);
      }

      private static native String a(int var0);

      @Generated
      public native String a();

      @Generated
      public native Item b();

      @Generated
      public native Holder<MobEffect> c();

      @Generated
      public native boolean d();

      @Generated
      public native int e();

      @Generated
      public native String f();

      @Generated
      public native String g();

      @Generated
      public native boolean h();

      static {
         NativeMethodLookup.lookup(it.a.class, 1052);
      }
   }

   private static class b {
      final String a;
      final List<it.c> b;
      final Holder<MobEffect> c;
      final boolean d;
      boolean e;

      b(String var1, List<it.c> var2, Holder<MobEffect> var3, boolean var4) {
         this.compiled$init$68f4ffdf$1140(var1, var2, var3, var4);
      }

      static {
         NativeMethodLookup.lookup(it.b.class, 1053);
      }
   }

   private static class c {
      final Holder<MobEffect> a;
      final int b;

      c(Holder<MobEffect> var1, int var2) {
         this.compiled$init$68f4ffe0$1141(var1, var2);
      }

      static {
         NativeMethodLookup.lookup(it.c.class, 1054);
      }
   }
}
