package me.mioclient;

import net.minecraft.block.BlockState;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public record MioType0198(BlockState a, BlockPos b, long c) implements MioContract1416 {
   private static int protectionSeed = -942566;
   private static final long[] recordAuxiliary_c;
   private static final Long[] d;
   private static final Object[] e;
   private static final String[] f;

   public static MioType0198 m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(BlockPos var0, int var1) {
      BlockPos var3 = var0;
      ClientWorld var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      return new MioType0198(((World)var2).getBlockState(var3), var0, System.currentTimeMillis());
   }

   public boolean m$$goM53b4lwb4Ye8Kd0ejenOQ8idDvie6yGNwya7DOKBgCx99TLOpFO2r3Wds9uOH1dsBnkQV5VvouOF1ctPQc0LK8ZzPMoihaU(int var1) {
      return System.currentTimeMillis() - this.c >= a(22226, 6152437386401585441L);
   }

   public BlockState m$$9gyJ6nzEZPsviw4Y8Q9l9ZOwwV474rKWBWEe0WYZktrgh4LpOG1aV4FaYcNQDke0TD2qCobAtSorPEmtSKwOCnINWYj6e9N2C(int var1) {
      return this.a;
   }

   public BlockPos m$$Wtgcd8UMKPut6eOC1L8X0f20rWdYbV1hn8iUT6SwgojROcAvsmGRl1GorL7Jiki94C0qf7vkp9LFqY7TZ74ALYkdEX3eO1TLO(int var1) {
      return this.b;
   }

   public long m$$ARlPJSV27AKRtrHUi19W3mMVJ6MTqkUWFyNPsFszEsPd1W7v5enhes1ha0UlVEinhL0Fr1r6LId0kk7PhArhcqRYaeJjnB5nQ(int var1) {
      return this.c;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private static long a(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 20467) & 32767;
      if (d[var3] == null) {
         d[var3] = recordAuxiliary_c[var3] ^ var1;
      }

      return d[var3];
   }

   private static void recordAuxiliaryMethod_a() {
      e[0] = "\u0007L\u0019Yx]\tE^Q\u007fFDD\u0013\u0010Tq\u001dlRXZ\u0004%Dr\u0007}u\u0005MfR_\n\\nS_hc\u0018\u001e@@$\\\bZ_bXw$OQsS}(\u001eB^S}2mP^pa\u0019HcsPe/^^\f\\{;K\\u[\u0005XN_b'k\u001ey}XvT^|\u0000y]W>\u0010ryP";
      e[1] = long.class;
      f[1] = "java/lang/Long";
      e[2] = int.class;
      f[2] = "java/lang/Integer";
      e[3] = "!=\u0016\u007fGk*2\u00070:~8(\u0005s";
      e[4] = "\u0012R*J\u0012`\u0012R=\u0016\u001eo\b\u0019=\b\u001ez\u000fhhWG";
      e[5] = "\u0004@nYC\u0011\u0004@y\u0005O\u001e\u001e\u000by\u001bO\u000b\u0019z(D\u001d@";
      e[6] = "\u001f\u000e\b4 *\u001f\u000e\u001fh,%\u0005E\u001fv,0\u00024N,us";
      e[7] = "^y\u0007uJ:Uv\u0016:+4^}\u0012`";
      e[8] = "j,t\u0016\u0011\\;$(\u0015(R-=2\u001aNE\f&-\u001amX4#)\f(B`<5\u001eAG(9H";
      e[9] = "Or^3!Q\f<\u0012)\u0011S\u0019?\u0003)}aDxYv\u0011\nN?\u0012u-LK*\u000fN-P\u0018#\u0007$~DI8c";
      e[10] = "\u001c\rg-Me\u0010\u0012u\u0012bM\u0007?Hs[f\u001cSC/\tw?1]-iP\u0018\nbw\b4?\tkc\bP?Ty[kx!>$mi@2\u0007roTKA\u0004%\\]G\u0018!c^JP\u00103EJKV/_SVUI@\fc`^5<\tDBvgF?BR[C8\u001e R@i3.\u0019i\u0000r\u0002\u0007plHw\u007fWyt\u0001eE\u001cs)Y\t";
   }

   static {
      long[] var14 = new long[]{6152437386401585365L, 1780325593839444551L};
      recordAuxiliary_c = var14;
      Long[] var15 = new Long[2];
      d = var15;
      Object[] var16 = new Object[]{
         "\u0007L\u0019Yx]\tE^Q\u007fFDD\u0013\u0010Tq\u001dlRXZ\u0004%Dr\u0007}u\u0005MfR_\n\\nS_hc\u0018\u001e@@$\\\bZ_bXw$OQsS}(\u001eB^S}2mP^pa\u0019HcsPe/^^\f\\{;K\\u[\u0005XN_b'k\u001ey}XvT^|\u0000y]W>\u0010ryP",
         long.class,
         int.class,
         "!=\u0016\u007fGk*2\u00070:~8(\u0005s",
         "\u0012R*J\u0012`\u0012R=\u0016\u001eo\b\u0019=\b\u001ez\u000fhhWG",
         "\u0004@nYC\u0011\u0004@y\u0005O\u001e\u001e\u000by\u001bO\u000b\u0019z(D\u001d@",
         "\u001f\u000e\b4 *\u001f\u000e\u001fh,%\u0005E\u001fv,0\u00024N,us",
         "^y\u0007uJ:Uv\u0016:+4^}\u0012`",
         "j,t\u0016\u0011\\;$(\u0015(R-=2\u001aNE\f&-\u001amX4#)\f(B`<5\u001eAG(9H",
         "Or^3!Q\f<\u0012)\u0011S\u0019?\u0003)}aDxYv\u0011\nN?\u0012u-LK*\u000fN-P\u0018#\u0007$~DI8c",
         "\u001c\rg-Me\u0010\u0012u\u0012bM\u0007?Hs[f\u001cSC/\tw?1]-iP\u0018\nbw\b4?\tkc\bP?Ty[kx!>$mi@2\u0007roTKA\u0004%\\]G\u0018!c^JP\u00103EJKV/_SVUI@\fc`^5<\tDBvgF?BR[C8\u001e R@i3.\u0019i\u0000r\u0002\u0007plHw\u007fWyt\u0001eE\u001cs)Y\t"
      };
      e = var16;
      String[] var17 = new String[11];
      var17[1] = "java/lang/Long";
      var17[2] = "java/lang/Integer";
      f = var17;
      long var12 = a(620, 1671516774890524062L);
      protectionSeed = NativeRuntime.ZLpYYicgk5R51vHWL7QQolsm05Hozy0QH2hASyVX5wQAEaculJ6b4FeFoGrDrQgUTPsWX9BLmH7jrzf4KoUXNf1YSHcBOx1HxhDH(var12);
   }
}
