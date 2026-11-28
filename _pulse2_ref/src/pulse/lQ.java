package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.alchemy.PotionContents;

public final class lQ {
   private static List<lP> a;

   private lQ() {
   }

   public static native List<lP> a();

   private static native List<lP> b();

   private static native List<lP> c();

   private static native List<lP> d();

   private static native List<lP> e();

   private static native List<lP> f();

   private static native List<lP> g();

   private static native lP a(String var0, Item var1);

   private static native lP a(String var0, Item var1, List<Component> var2);

   private static native lP a(String var0, String var1, Item var2, List<Component> var3);

   private static native PotionContents a(int var0, List<MobEffectInstance> var1);

   private static native CompoundTag a(lQ.a... var0);

   private static native CompoundTag a(String var0, lQ.a... var1);

   private static native ListTag b(lQ.a... var0);

   static {
      NativeMethodLookup.lookup(lQ.class, 1322);
   }

   private static final class a {
      final String a;
      final double b;
      final int c;
      final String d;

      a(String var1, double var2, int var4, String var5) {
         this.compiled$init$68f5d998$1408(var1, var2, var4, var5);
      }

      static {
         NativeMethodLookup.lookup(lQ.a.class, 1321);
      }
   }
}
