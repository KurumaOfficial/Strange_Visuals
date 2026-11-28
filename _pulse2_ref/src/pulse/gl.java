package pulse;

import aethereal.NativeMethodLookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;

public final class gl {
   private static final String a = "skinlayers3d";
   private static boolean b;
   private static boolean c;
   private static boolean d;
   private static boolean e;
   private static Class<?> f;
   private static Class<?> g;
   private static Method h;
   private static Method i;
   private static Method j;
   private static Method k;
   private static Field l;
   private static Field m;
   private static Field n;
   private static Field o;
   private static Field p;
   private static Field q;
   private static Field r;

   private gl() {
   }

   public static native boolean a();

   public static native void a(AbstractClientPlayer var0, PlayerModel var1, boolean var2, boolean var3, boolean var4);

   private static native void a(ModelPart var0);

   private static native boolean b();

   private static native boolean a(boolean var0) throws IllegalAccessException;

   private static native Method a(Class<?> var0);

   static {
      NativeMethodLookup.lookup(gl.class, 812);
   }
}
