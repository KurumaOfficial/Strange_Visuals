package me.mioclient;

import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public record MioType0926(BlockPos a, Direction b, MioType0637 c) {
   private static int protectionSeed = -332802;
   private static final long[] recordAuxiliary_a;
   private static final Integer[] recordAuxiliary_b;
   private static final long[] recordAuxiliary_c;
   private static final Long[] d;
   private static final Object[] e;
   private static final String[] f;

   public MioType0926 m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0926 var1) {
      if (var1 == null) {
         return this;
      }

      MioType0637 var10000 = var1.c;
      int var7 = ((int)(b(9262, 3812888633804436033L) - (protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535 & 65535) << 16
         | (int)(b(8581, 2055369620669282281L) - (protectionSeed >>> 16 & 65535)) ^ protectionSeed & 65535 & 65535;
      MioType0637 var6 = var10000;
      double var2 = var6.m$$MMAvog5pcG2Sl7C3LwueicZGrlA9XvNyAh9XVZEmJrGKrDvPd7PVRjdCMrriRDY5MZza3mPSLAqcJKm6lPuCQLddWJobZTQ1J(var7);
      var10000 = this.c;
      int var9 = ((int)(b(14469, 4302904310876450541L) - (protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535 & 65535) << 16
         | (int)(b(13760, 1782138883125420973L) - (protectionSeed >>> 16 & 65535)) ^ protectionSeed & 65535 & 65535;
      MioType0637 var8 = var10000;
      double var4 = var8.m$$MMAvog5pcG2Sl7C3LwueicZGrlA9XvNyAh9XVZEmJrGKrDvPd7PVRjdCMrriRDY5MZza3mPSLAqcJKm6lPuCQLddWJobZTQ1J(var9);
      return var2 > var4 ? var1 : this;
   }

   public BlockPos m$$Wtgcd8UMKPut6eOC1L8X0f20rWdYbV1hn8iUT6SwgojROcAvsmGRl1GorL7Jiki94C0qf7vkp9LFqY7TZ74ALYkdEX3eO1TLO(int var1) {
      return this.a;
   }

   public Direction m$$N7KnZY2fWg238w03wd7WNbXaa4s9OO9qPTnU6cfPi23QMLdWjrLArWvxlQRvVTihfRpdh8UZPWnioWN70af4zkQ29YsG8vw2I(int var1) {
      return this.b;
   }

   public MioType0637 m$$bVp2riCymoI0kWvBtHFWvW4sd6fplsbVkm8XBiJFGKOQcRBsJUtbWiJQE2KbyMtQcbKXmUByYlRPgytRoZJGpuefBrxJPhufC(int var1) {
      return this.c;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 5740) & 32767;
      if (d[var3] == null) {
         d[var3] = recordAuxiliary_c[var3] ^ var1;
      }

      return d[var3];
   }

   private static void recordAuxiliaryMethod_a() {
      e[0] = "0\u0010\u0007i\u00172>\u0019@a\u0010)s\u0018\r 3\u000e\u0017>ZiN(d4Q6\u001dol\"F^$(\n\u0005K6=\u0010m\u001cAj+9\u0016\u0010G<7\u000b:#\u001e]K$92Hk(\rj @<4\r\u0004:KJF7;\fn2\u0010m:2Gj2\u001e6\u001dYV*\u001c$#M5\u0015l5\u0017CL\u0004-8!|^\b";
      e[1] = int.class;
      f[1] = "java/lang/Integer";
      e[2] = double.class;
      f[2] = "java/lang/Double";
      e[3] = "}YLNA\u0014sP\u000bFF\u000f>QF\u0007m8gy\u0007OcM_Q'\u0010D<\u007fX3EfC&{\u0006HQ*b\u000b\u0015W\u001d\u0015rO\nua>^Z\u0004dj4R\u000b\u0017Ij4Hx\u0005II(c]6di,UK\u000b\u001be2A^\tbbL\"[\nu\u001e\"dl(OO\u001d$iUnd\u001eD\u0005'ni";
      e[4] = long.class;
      f[4] = "java/lang/Long";
      e[5] = " R(>\u001d\u001f+]9q|\u0011 V=+";
      e[6] = "\b5Ma{PX*\n\u0004%GE\u0016sM>\f\u0006nNo\u000fQ27\tO{/\u0016.[e+9&)RMq;\u0017\u0015GM Z9\rdI%)\u0013\u001cu~\f\u00151?\t\\\u001e1\u000b?}A:\u0011\b\tzU}.;!_?%32\u0017\u007f}+)*6\b`\u0018\u0016\"\nrh,4+4\\V\u001c2P\u00116~0\u000e\u000f?D|9\u000bijIbx\b\u0000(\u000e<pk";
      e[7] = "H\u000e\u0007 uk\u0014U\\#\u001f\\6H6\u001b~e\u001dSZ\u0010\"7\fp8\u000e W+W\u00031z6Op\u00008n6+p]*VU\u0003n7w`W;}\u000e!bj0\u000e\rvQc<W(0St+_:\u0016Gu-`V\u0000[k2\u000f\u00050m`Ns\u0000\u0017OH\u001c\t6\u0011_e8w\u0017s_~\u0012|'J$`\u001d\bZpau\u0002@g0ok\u0014\\\u00152fnr";
   }

   static {
      long[] var18 = new long[]{4162651392395225192L, -1986159336575260076L, 473786087251335700L, 1267057667042152797L, -1360147012096890448L};
      recordAuxiliary_a = var18;
      Integer[] var19 = new Integer[5];
      recordAuxiliary_b = var19;
      long[] var20 = new long[]{2055369620669213697L, 1782138883125491781L, 8546014154030576256L, 3812888633804386184L, 4302904310876402468L};
      recordAuxiliary_c = var20;
      Long[] var21 = new Long[5];
      d = var21;
      Object[] var22 = new Object[]{
         "0\u0010\u0007i\u00172>\u0019@a\u0010)s\u0018\r 3\u000e\u0017>ZiN(d4Q6\u001dol\"F^$(\n\u0005K6=\u0010m\u001cAj+9\u0016\u0010G<7\u000b:#\u001e]K$92Hk(\rj @<4\r\u0004:KJF7;\fn2\u0010m:2Gj2\u001e6\u001dYV*\u001c$#M5\u0015l5\u0017CL\u0004-8!|^\b",
         int.class,
         double.class,
         "}YLNA\u0014sP\u000bFF\u000f>QF\u0007m8gy\u0007OcM_Q'\u0010D<\u007fX3EfC&{\u0006HQ*b\u000b\u0015W\u001d\u0015rO\nua>^Z\u0004dj4R\u000b\u0017Ij4Hx\u0005II(c]6di,UK\u000b\u001be2A^\tbbL\"[\nu\u001e\"dl(OO\u001d$iUnd\u001eD\u0005'ni",
         long.class,
         " R(>\u001d\u001f+]9q|\u0011 V=+",
         "\b5Ma{PX*\n\u0004%GE\u0016sM>\f\u0006nNo\u000fQ27\tO{/\u0016.[e+9&)RMq;\u0017\u0015GM Z9\rdI%)\u0013\u001cu~\f\u00151?\t\\\u001e1\u000b?}A:\u0011\b\tzU}.;!_?%32\u0017\u007f}+)*6\b`\u0018\u0016\"\nrh,4+4\\V\u001c2P\u00116~0\u000e\u000f?D|9\u000bijIbx\b\u0000(\u000e<pk",
         "H\u000e\u0007 uk\u0014U\\#\u001f\\6H6\u001b~e\u001dSZ\u0010\"7\fp8\u000e W+W\u00031z6Op\u00008n6+p]*VU\u0003n7w`W;}\u000e!bj0\u000e\rvQc<W(0St+_:\u0016Gu-`V\u0000[k2\u000f\u00050m`Ns\u0000\u0017OH\u001c\t6\u0011_e8w\u0017s_~\u0012|'J$`\u001d\bZpau\u0002@g0ok\u0014\\\u00152fnr"
      };
      e = var22;
      String[] var23 = new String[8];
      var23[1] = "java/lang/Integer";
      var23[2] = "java/lang/Double";
      var23[4] = "java/lang/Long";
      f = var23;
      long var16 = b(9355, 2106764473531642597L);
      protectionSeed = NativeRuntime.ZLpYYicgk5R51vHWL7QQolsm05Hozy0QH2hASyVX5wQAEaculJ6b4FeFoGrDrQgUTPsWX9BLmH7jrzf4KoUXNf1YSHcBOx1HxhDH(var16);
   }
}
