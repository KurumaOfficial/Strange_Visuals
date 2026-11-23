package pulse.utils.render.backends.gl;

import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.lwjgl.opengl.GL11;
import org.lwjgl.system.MemoryStack;

@Environment(EnvType.CLIENT)
public final class GlState {
   private GlState() {
   }

   public static GlState.Snapshot a() {
      GlState.Snapshot var0 = new GlState.Snapshot();

      try (MemoryStack var1 = MemoryStack.stackPush()) {
         IntBuffer var2 = var1.mallocInt(4);
         IntBuffer var3 = var1.mallocInt(1);
         var0.a = GL11.glGetInteger(36006);
         GL11.glGetIntegerv(2978, var2);
         var0.b[0] = var2.get(0);
         var0.b[1] = var2.get(1);
         var0.b[2] = var2.get(2);
         var0.b[3] = var2.get(3);
         var0.c = GL11.glIsEnabled(3089);
         GL11.glGetIntegerv(3088, var2);
         var0.d[0] = var2.get(0);
         var0.d[1] = var2.get(1);
         var0.d[2] = var2.get(2);
         var0.d[3] = var2.get(3);
         var0.e = GL11.glIsEnabled(2929);
         var0.f = GL11.glIsEnabled(2884);
         var0.g = GL11.glIsEnabled(3042);
         var0.h = GL11.glIsEnabled(36281);
         GL11.glGetIntegerv(32969, var3);
         var0.i = var3.get(0);
         GL11.glGetIntegerv(32968, var3);
         var0.j = var3.get(0);
         GL11.glGetIntegerv(32971, var3);
         var0.k = var3.get(0);
         GL11.glGetIntegerv(32970, var3);
         var0.l = var3.get(0);
         var0.r = GL11.glGetInteger(35725);
         var0.s = GL11.glGetInteger(34229);
         var0.t = GL11.glGetInteger(34964);
         var0.u = GL11.glGetInteger(34965);
         var0.v = GL11.glGetInteger(34016);
         var0.w = GL11.glGetInteger(32873);
         var0.x = GL11.glGetInteger(3317);
         ByteBuffer var4 = var1.malloc(4);
         GL11.glGetBooleanv(3107, var4);
         var0.m = var4.get(0) != 0;
         var0.n = var4.get(1) != 0;
         var0.o = var4.get(2) != 0;
         var0.p = var4.get(3) != 0;
         ByteBuffer var5 = var1.malloc(1);
         GL11.glGetBooleanv(2930, var5);
         var0.q = var5.get(0) != 0;
      }

      return var0;
   }

   @Environment(EnvType.CLIENT)
   public static final class Snapshot {
      public int a;
      public final int[] b = new int[4];
      public boolean c;
      public final int[] d = new int[4];
      public boolean e;
      public boolean f;
      public boolean g;
      public boolean h;
      public int i;
      public int j;
      public int k;
      public int l;
      public boolean m;
      public boolean n;
      public boolean o;
      public boolean p;
      public boolean q;
      public int r;
      public int s;
      public int t;
      public int u;
      public int v;
      public int w;
      public int x;
   }
}
