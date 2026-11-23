package me.mioclient;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public final class MioType1100 {
   private final MioType0557 m$$lBvOnNy4PVEa7P6XaiO1uVvJH61QM8CTVHuNtzVachSmqP4zKV0tqcgiwnYmUaEuxVJXDtKGiMoMyIgqzmG4ooDayPLZOjpYE = new MioType0557();
   private final MioType0557 m$$BkbDvJDlE3OGU4EaSW4m29cc3Ro9p4lErCXuPZUjTHxY6d64JouqyV3EPSD6b1JpaV41iT01pB94uCLj8yfGvCRTVKInoxoRr = new MioType0557();
   private final int m$$9A9qZHwvra5sEDYxRI4s3Vm4Qd5FsUJMMcLWD6jo845TRcFlT54oZdmFsWmSgixOz6JU72yD8rkfMitrFVddF6aXltqMx0Vuj;
   private final BlockPos m$$mBn5MDPdHuT2vr9GcqjQoY9bzQVmMcYgQWnyXwlLgTI7cXLHoQLa8dFxuo02zo4q6Llze6N5jDSbhNpGSsJgUBTFAh701LlFr;
   private boolean m$$xPzlFYK82WJYHZYhVRu9qt3J9OkDqjr2QSuIKsy6vwWCueN3hIN7oWIrvHM3usMW6wLFECNgL31iKkRYPhXrx3MlPB5tKciEj;
   private boolean m$$N4Y6l9hz8m7soNb37X0HLT2VL7GqidmF0xXxSNBA8pCXcfW15Bnl4t7AUXf0dkJCmvUO2FdtKmzLnBh3Mk2dNJOGqrZOfIldB;
   private float m$$eVEM3sIXRSgIzhdkkPDMWgL3bWjCyvT4LyKwSSMHBNlxKxlkiknlSoNleXCeNTBZIRmnH4QXtRDU4zNbECTYR1G5qYxl9EzD4;
   private float m$$dFBltYtahsUr35imtXb8G2qES1cOvCGal26ALQOtQxDcWnPaZOcfKdNMyqaZV19T6vEM4EpiGkobzT61sZVE7TyyvcMPomNGt;
   private int m$$XYUYMcMt79GoSN39iI0RZhW5JAuSW75VDmnNPvx3nyVFxcSoxEYHQzuXpcK0WEeKI0jUsxpIz0Y5J6aEpcMUj9NGOjC9PmibK;
   private static int protectionSeed = 683437;
   private static final long[] a;
   private static final Integer[] b;
   private static final long[] c;
   private static final Long[] d;
   private static final Object[] e;
   private static final String[] f;

   public MioType1100(int var1, BlockPos var2, boolean var3) {
      this.m$$9A9qZHwvra5sEDYxRI4s3Vm4Qd5FsUJMMcLWD6jo845TRcFlT54oZdmFsWmSgixOz6JU72yD8rkfMitrFVddF6aXltqMx0Vuj = var1;
      this.m$$mBn5MDPdHuT2vr9GcqjQoY9bzQVmMcYgQWnyXwlLgTI7cXLHoQLa8dFxuo02zo4q6Llze6N5jDSbhNpGSsJgUBTFAh701LlFr = var2;
      this.m$$xPzlFYK82WJYHZYhVRu9qt3J9OkDqjr2QSuIKsy6vwWCueN3hIN7oWIrvHM3usMW6wLFECNgL31iKkRYPhXrx3MlPB5tKciEj = var3;
   }

   public int getEntityId(int var1) {
      return this.m$$9A9qZHwvra5sEDYxRI4s3Vm4Qd5FsUJMMcLWD6jo845TRcFlT54oZdmFsWmSgixOz6JU72yD8rkfMitrFVddF6aXltqMx0Vuj;
   }

   public Entity m$$Z4zBeTtFFvIV9Rn0nFcWlyONqgmYiX2NTelEjlENQCL617BASzMzUQC5ClD9YToXaW38hMKpIiCRfozDvfOx3dAhuPFEni9tl(int var1) {
      int var3 = this.m$$9A9qZHwvra5sEDYxRI4s3Vm4Qd5FsUJMMcLWD6jo845TRcFlT54oZdmFsWmSgixOz6JU72yD8rkfMitrFVddF6aXltqMx0Vuj;
      ClientWorld var2 = MinecraftClient.getInstance().world;
      return var2.getEntityById(var3);
   }

   public BlockPos m$$rDSJBqUU72n2PjTrZv9Trr9JgEkkhjkIB6nN02yNaYQNQFELRiwpqjgxmaYTJ1HjsDuKQQqgE8D0fs2HOYCBSviYxYjAOsnxQ(int var1) {
      return this.m$$mBn5MDPdHuT2vr9GcqjQoY9bzQVmMcYgQWnyXwlLgTI7cXLHoQLa8dFxuo02zo4q6Llze6N5jDSbhNpGSsJgUBTFAh701LlFr;
   }

   public float m$$sYrWZGkNLs1JUgSaY24hhpaeOrOwtSp5HIZVoO7EtKGTUj3bwmw0lV5wlw5gKjSgWnEdoFEwXOB2wzD1BUQLMmOY4ig4z7Lsf() {
      return this.m$$eVEM3sIXRSgIzhdkkPDMWgL3bWjCyvT4LyKwSSMHBNlxKxlkiknlSoNleXCeNTBZIRmnH4QXtRDU4zNbECTYR1G5qYxl9EzD4;
   }

   public float m$$lGuulQ6vEza3s83gVqtV7SGSP3ZUVakhu5bJzZV1MYjZUegL6HA8dsQ1X5IA6hLsYMF32lRku8AEHhwmDKzo15BLUdynLAONx(float var1, int var2) {
      float var5 = this.m$$eVEM3sIXRSgIzhdkkPDMWgL3bWjCyvT4LyKwSSMHBNlxKxlkiknlSoNleXCeNTBZIRmnH4QXtRDU4zNbECTYR1G5qYxl9EzD4;
      float var4 = this.m$$dFBltYtahsUr35imtXb8G2qES1cOvCGal26ALQOtQxDcWnPaZOcfKdNMyqaZV19T6vEM4EpiGkobzT61sZVE7TyyvcMPomNGt;
      float var3 = var1;
      return MathHelper.lerp(var3, var4, var5);
   }

   public void m$$kvnhnDhhXPKHipQ2WIa8FW8terZl7HvBGIwKTTODQbeotMYQfX9sXLEMBNlASpOHUJiJi7rhWP19iTNJazvWQBKNj1F7Yq8Tt(float var1, int var2) {
      if (this.m$$eVEM3sIXRSgIzhdkkPDMWgL3bWjCyvT4LyKwSSMHBNlxKxlkiknlSoNleXCeNTBZIRmnH4QXtRDU4zNbECTYR1G5qYxl9EzD4 != var1) {
         if (var1 == 0.0F) {
            this.m$$dFBltYtahsUr35imtXb8G2qES1cOvCGal26ALQOtQxDcWnPaZOcfKdNMyqaZV19T6vEM4EpiGkobzT61sZVE7TyyvcMPomNGt = 0.0F;
         } else {
            this.m$$dFBltYtahsUr35imtXb8G2qES1cOvCGal26ALQOtQxDcWnPaZOcfKdNMyqaZV19T6vEM4EpiGkobzT61sZVE7TyyvcMPomNGt = this.m$$eVEM3sIXRSgIzhdkkPDMWgL3bWjCyvT4LyKwSSMHBNlxKxlkiknlSoNleXCeNTBZIRmnH4QXtRDU4zNbECTYR1G5qYxl9EzD4;
         }

         int var4 = (((938932037 ^ protectionSeed << 4) + var2 >>> 5 | (938932037 ^ protectionSeed << 4) + var2 << 27) ^ var2 >>> 8) - protectionSeed;
         MioType1100 var3 = this;
         var3.m$$Dds228I1nTkGwLcDIA3IigdP3dj3RBXphFe6KpbMfwECL4G0IPuD3yx74Zu5XZ5Czj4scT3eVgxr74bQjmbIi7xzXIZ3lIGKf(var4);
         int var5 = (-345202961 + (~var2 & protectionSeed) ^ var2 >>> 3) - (protectionSeed << 2);
         float var8 = Float.intBitsToFloat(var5);
         float var7 = 0.0F;
         float var6 = var1;
         this.m$$eVEM3sIXRSgIzhdkkPDMWgL3bWjCyvT4LyKwSSMHBNlxKxlkiknlSoNleXCeNTBZIRmnH4QXtRDU4zNbECTYR1G5qYxl9EzD4 = MathHelper.clamp(var6, var7, var8);
      }
   }

   public int m$$gIQxzYnCyl2GBsGPB4NS7YtvHgdFH9ex8aEluumZXgYpf0nCTe4qllCmB1xHr1V8EcD9WfN1xacIfOIbWKEIZUujoQvbsDudA(int var1) {
      return this.m$$XYUYMcMt79GoSN39iI0RZhW5JAuSW75VDmnNPvx3nyVFxcSoxEYHQzuXpcK0WEeKI0jUsxpIz0Y5J6aEpcMUj9NGOjC9PmibK;
   }

   public void m$$uQVXs8br23FlfWBdKBcbvwlHmZ8gzOwrTUETvyoeL8V5TVHCk4ZAZgmLzYTjr77v9rl7s0HalgfR7H8hZddzfRn1SDUFpwnuC(int var1, int var2) {
      this.m$$XYUYMcMt79GoSN39iI0RZhW5JAuSW75VDmnNPvx3nyVFxcSoxEYHQzuXpcK0WEeKI0jUsxpIz0Y5J6aEpcMUj9NGOjC9PmibK = var1;
   }

   public void m$$Dds228I1nTkGwLcDIA3IigdP3dj3RBXphFe6KpbMfwECL4G0IPuD3yx74Zu5XZ5Czj4scT3eVgxr74bQjmbIi7xzXIZ3lIGKf(int var1) {
      int var3 = (-1445926178 - (protectionSeed & ~var1) ^ ~var1) - (protectionSeed & var1);
      MioType0557 var2 = this.m$$lBvOnNy4PVEa7P6XaiO1uVvJH61QM8CTVHuNtzVachSmqP4zKV0tqcgiwnYmUaEuxVJXDtKGiMoMyIgqzmG4ooDayPLZOjpYE;
      var2.reset(var3);
   }

   public boolean m$$gMk9vgyCp2qMiEdGAUxVMuvXINsxxdThVVjZNv80NzQQRQUIX4K370jBZnRsaccgNcArXvZlUaveiwyvZKGjmbjinpNitgj0Z() {
      int var2 = (~(-1065347909 - (~protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535) - (protectionSeed & 65535);
      if (this.m$$eVEM3sIXRSgIzhdkkPDMWgL3bWjCyvT4LyKwSSMHBNlxKxlkiknlSoNleXCeNTBZIRmnH4QXtRDU4zNbECTYR1G5qYxl9EzD4 == Float.intBitsToFloat(var2)) {
         MioType0557 var10000 = this.m$$lBvOnNy4PVEa7P6XaiO1uVvJH61QM8CTVHuNtzVachSmqP4zKV0tqcgiwnYmUaEuxVJXDtKGiMoMyIgqzmG4ooDayPLZOjpYE;
         long var10001 = b(31650, 1870756226991051245L);
         int var6 = (
               (-1886570183 ^ protectionSeed << 7) - (protectionSeed & 65535) >>> 11 | (-1886570183 ^ protectionSeed << 7) - (protectionSeed & 65535) << 21
            )
            ^ protectionSeed >>> 16;
         long var4 = var10001;
         MioType0557 var3 = var10000;
         if (var3.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var4, var6)) {
            return true;
         }

         int var8 = ((int)(b(5724, 6977309528945572880L) - (protectionSeed & 65535)) & 65535) << 16
            | (int)((protectionSeed >>> 16 & 65535) - b(6624, 1244687588040553389L)) & 65535;
         MioType1100 var7 = this;
         if (var7.m$$9PMjC6Vumi0JrfOi1qcjsES34oWCVClXilscDzFoLuVwOgQM9oUgAEpc7c2eIYMAM2x5KIsapkexJgKFOcc3mitKXHrN26uXF(var8)) {
            return true;
         }
      }

      int var10 = (-76563313 ^ protectionSeed) >>> (protectionSeed & 31) | (-76563313 ^ protectionSeed) << 32 - (protectionSeed & 31);
      MioType1100 var9 = this;
      if (var9.m$$9PMjC6Vumi0JrfOi1qcjsES34oWCVClXilscDzFoLuVwOgQM9oUgAEpc7c2eIYMAM2x5KIsapkexJgKFOcc3mitKXHrN26uXF(var10)) {
         int var12 = (-1809555926 ^ protectionSeed & 65535) - (protectionSeed >> 16 & 65535);
         MioType1100 var11 = this;
         if (var11.m$$sYTHBq1O48Rlc29UgZSpy6bkeJQ5BC32tpMqMww4nqVMLGbzsUkwsbCFleiIHj0CGjUGdzmabKb4go2ZYfZbThCpHSyGIvNBL(var12)) {
            return true;
         }
      }

      int var14 = (1771852832 ^ protectionSeed & 65535) - (protectionSeed >> 16 & 65535);
      MioType1100 var13 = this;
      Entity var1 = var13.m$$Z4zBeTtFFvIV9Rn0nFcWlyONqgmYiX2NTelEjlENQCL617BASzMzUQC5ClD9YToXaW38hMKpIiCRfozDvfOx3dAhuPFEni9tl(var14);
      if (var1 == null) {
         return true;
      }

      Entity var15 = var1;
      Vec3d var21 = var15.getEyePos();
      BlockPos var16 = this.m$$mBn5MDPdHuT2vr9GcqjQoY9bzQVmMcYgQWnyXwlLgTI7cXLHoQLa8dFxuo02zo4q6Llze6N5jDSbhNpGSsJgUBTFAh701LlFr;
      Vec3d var18 = var16.toCenterPos();
      Vec3d var17 = var21;
      double var22 = var17.squaredDistanceTo(var18);
      long var19 = b(5007, 7336255421172070849L);
      return var22 >= Double.longBitsToDouble(var19);
   }

   public boolean m$$sYTHBq1O48Rlc29UgZSpy6bkeJQ5BC32tpMqMww4nqVMLGbzsUkwsbCFleiIHj0CGjUGdzmabKb4go2ZYfZbThCpHSyGIvNBL(int var1) {
      return this.m$$N4Y6l9hz8m7soNb37X0HLT2VL7GqidmF0xXxSNBA8pCXcfW15Bnl4t7AUXf0dkJCmvUO2FdtKmzLnBh3Mk2dNJOGqrZOfIldB;
   }

   public void m$$MmnYF5FUHUW4pYQxiOVicjP6m5DwMoMzceg0cO1GZpLYFBs4YWMqy3aYIBmebg0wuv3v3M7Gkm9X01wlMT3hBt1hgw9TTaS7Q(int var1) {
      this.m$$N4Y6l9hz8m7soNb37X0HLT2VL7GqidmF0xXxSNBA8pCXcfW15Bnl4t7AUXf0dkJCmvUO2FdtKmzLnBh3Mk2dNJOGqrZOfIldB = true;
   }

   public boolean m$$9PMjC6Vumi0JrfOi1qcjsES34oWCVClXilscDzFoLuVwOgQM9oUgAEpc7c2eIYMAM2x5KIsapkexJgKFOcc3mitKXHrN26uXF(int var1) {
      return this.m$$xPzlFYK82WJYHZYhVRu9qt3J9OkDqjr2QSuIKsy6vwWCueN3hIN7oWIrvHM3usMW6wLFECNgL31iKkRYPhXrx3MlPB5tKciEj;
   }

   public MioType0557 m$$wQKXl78xAULYcyfWdgbCoeh0HmH9s2MhJltXW6mcQ9qApjr6sIzAZmHQeRt7Lc4Fhr2hpgquV3LyJMFoMp3fTFhssYrv71QV5(int var1) {
      return this.m$$BkbDvJDlE3OGU4EaSW4m29cc3Ro9p4lErCXuPZUjTHxY6d64JouqyV3EPSD6b1JpaV41iT01pB94uCLj8yfGvCRTVKInoxoRr;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 10831) & 32767;
      if (d[var3] == null) {
         d[var3] = c[var3] ^ var1;
      }

      return d[var3];
   }

   private static void a() {
      e[0] = "\u0002!\u0015n \u001b\f(Rf'\u0000A)\u001f'\u0003,\"\u0003iG\u001d9\u000e\r_T}\u0003\u0019\u0010NY\u0013\u0007[\u0015^Tq%;#qt\u0002\u0001\r4L2\u0011\u0002\f7LZ{7\u0007v}E?5\t<|B:\u0012.3\r5\u000b66\rOqzL\u001b\u000ebj(=$\u0011nG\u000b;+\u001dzm\u001c\u001e% LV\u007f7+v\ts\u0007";
      e[1] = int.class;
      f[1] = "java/lang/Integer";
      e[2] = void.class;
      f[2] = "java/lang/Void";
      e[3] = "+\t\r{y_+\t\u001a'uP1B\u001a9uE63Jd$";
      e[4] = "6pM\u0014 \u00196pZH,\u0016,;ZV,\u0003+J\u000f\tu";
      e[5] = "\u0015Z\u001aer&\u0015Z\r9~)\u000f\u0011\r'~<\b`_y&x";
      e[6] = "Jv7KqrAy&\u0004\u0019rOv5";
      e[7] = float.class;
      f[7] = "java/lang/Float";
      e[8] = "s\u001c@u\u001a\u007fs\u001cW)\u0016piWW7\u0016en&\u0007nD$";
      e[9] = "1##rhW?*dzoLr+);e{\u0012!tf5\t\b j-eO*-eef~\u001e\u0001B}tq\u0019\u000f\u007fFTL\u00137_Uw_msjFP|.v:P{y%~t[m[&\u0007uh4U\u001a0DOhQ\u0013,}id|.$t*NL.\u0000iR9K\n-kni[\b\u0014^FL";
      e[10] = boolean.class;
      f[10] = "java/lang/Boolean";
      e[11] = "\u0019\"naTa\u0019\"y=Xn\u0003iy#X{\u0004\u0018(|\n0";
      e[12] = "Y\u0007w4&cY\u0007`h*lCL`v*yD=1.x";
      e[13] = "\u0013{8uG'\u0018t):-$\fx\"q";
      e[14] = long.class;
      f[14] = "java/lang/Long";
      e[15] = double.class;
      f[15] = "java/lang/Double";
      e[16] = "gd\u0002qJ8imEyM#$l\b8f\u0014}DIphaEli/O\u0010ee}zmo<FHwZ\u0006x6[h\u00169hrDJj\u0012DgJ[a\u0018H6Yva\u0018REKvB\u0004y`x[b\u0000OvE$n\u001e[cG]i`8fDJ\u0015\u000e~QfpD1>T\u001bQo2^8iQb";
      e[17] = "\u0003rnX_\n\b}\u007f\u0017>\u0004\u0003v{M";
      e[18] = "2ZL\\\u0019_7BNKy] \u001c\u0018\u007f<ZG\u000ewZ\u001cY4rSI>Y5IBE\u0002uW\u000b\u0015@&sR{Mw\u0018\\w[eU7_HMwX>WUu\u0018@$WE}QLFS6]hv<qI\nY\u001a:ywYQD\u0014HN_ji>Sg\u000bLF\u0005{\\pSaC\u0006q`g'\u0003G4S\u0016\u001f\u0012G<0\u0016D\u001a]4LV^\u0012U\f";
      e[19] = "\u007f.\b\\=R~}HS\u0007Z,h\u0015Pkhx*I\f6?|+\u0007\u0006>U!p\u0013I\u0007\u0002~fD\u000em_%r\u000b7:\u00003%L]g['ju\n8Mp-\u001fWcY?\u0014";
      e[20] = "m>Z\u0014m\u001b/3L\u001f\u0003\u00147,`\u0012\u007f\u000e\r7d\u0017d\u001c-PP\f;\u0016nhA\f3uloXB:\u001f14L\r\u0003";
      e[21] = "\fg8m\u0014t\n>%;zc[r;2\u0016Q\u000f3flz<_mc;\b:\u0006p5U";
      e[22] = "X{N\"t?OwW\u007fO\u0000vitJ.9]r\u0018ArkLQz_p\u000bkvA`*j\u000fQBi>jkQ\u001f{\u0006\tCOu&0\u000b{\\Lp26p/O'\u0001?|vja\u0003(k~xG\u0017)mA\u0014Q\u000b7r.Ga=<\u000eRBF\u001f\u0014\\(t@\u000f9xVU\"\u000f\"R]e\u001b&iTs^{\u007fbVr%a0jQ.\u001dp0b2";
      e[23] = "U?\u0001/\u001fE\tnB/a\u001e\b|Zp\r,Y>\u0007*Q{Uf\u0001*\u000e\u0005\u00140\u0006'a";
      e[24] = "m?Q[\u0011`.\u007f^Zq\u007f;;\u000f\u0000\u001dMm|RXH\u001af!TZ\u001ed'wSWq";
      e[25] = "9k,0{@88l?AHj-1<-z>ljez-:n#jxGg57%A\u00108#`b+Mc7/[|\u0012u`h1!Ia/Qf~_6h;;%KyQ";
      e[26] = "M)B`.>H1@wN<_o\\J\u0012\u00199:\u001e\\ri)'L!\u007f\u0004\u001c\u0011|c?g\u0019 JY\u0017d9\b\u001c!2!6:bd1e\u0015:y^\n\u0016\u00191\\F-&\b)lU*4\u0012\u0002gyv\u0012<!zT\"+\u0016*MX$e\u001c$\u001dI\u001f7!){{\u0005!3\u0018VT\u000f'5\tc\u001b4&K \u0018#%&CC\u0018x-<K?Xb%4s";
      e[27] = "eYyWGHc\u000f;hS\u0018}\u0005zhS\n>\u000b9PB\n6h<RB\u000bo\u0001?\u0003U\t\u0006";
      e[28] = "R(`*\u001bi\bxb3jh\u00049z&\u0006ZYy$pjw\u0016}y~Rf\u0016u\u001az\u00123U%`9R<TE";
      e[29] = "\u00044\u007f\u001cpA\u000f\"}F\u0000LR?klaTN\u0005cjgU_=i&i\u0013S;\u007fF0\u0018Q:\u0004OgJDa>M0OYY";
      e[30] = "\u0019\u0013\u0018Ur\u000bXE\u001fX\u001d\u0010D\tC\u000fq\"\u0010M\u0019U\u001dEON\u001e\u0007c\u0004\u0019I\u0013ht\u0012K\u0004\u001bRvEN\u0019#";
      e[31] = "\u0007\u001c'z\u0016j\u0002\u0004%mvh\u0015Z\u0010=\u0004GT*>O8sx(s[\u00105_8)^\u0012|~0;n\u0013\\X&xG*`]; e;K`=\u0006?O2s?\u0019s3\u007fd/\t<=iuG\u0013]\u0011]P)y1\u0016Hz\u000e\u0003`=WW\u00110M\bc~\u0006ym?mD.\fL\u0010l\b\n&\u0001\fr\u0001\u0015}9\u001dr\tvyyH1Y\f:9G09";
      e[32] = "O\u000f\u0017\u0013}\u0007IYU,v\u0016\u0000W(W(gq_&eaqSC\n\u001cV[Sb8VXErB\fHt\u000ba|1VV]\u0012\u000fWmvgK\\/\u0017HbqC\f\u0013B^Q^\u001ack\u0007\u001czRSZFWD(g\\\u0006wF\u0017bkTF[\nbQ~or4N]\u000bPfXOakv\u000ehE(\\NE\b\u001c#^O>\u0012S+Y\u0013\u0006\u0003S#:\u0013]\u000bI+FSG\u0003A\u0013";
      e[33] = "\u001f[\rx\nr\u001aC\u000fojp\r\u001d$o\u0011/\u001b\u0001):\fIB~\u0017G\u0001Y`xSB\u000bzMiSo\b.{{8{\n[L\u000f+{\u0000PON%H.)n\t)[\u0017Y\u001a@\u0018<VG\\\f8QW^SSTx\u0001I\u001a\\6l\u001ao\u001e\r\u0002Z\bpKp\t<\u001agqp:8\u000eTnr\u0006\u0003\u0010j\u0019RW;\u0001j\u00111R9\u0001kHXQh\u0016i!";
   }

   static {
      long[] var18 = new long[]{
         305158750869422589L,
         6503543208073991738L,
         -5626359464077790024L,
         394027057474317138L,
         5146769336797684745L,
         5833836918746113756L,
         7013598758593450692L,
         -9130603544830216775L,
         -5280973193419752240L,
         -5440936702729749247L,
         -6660923750493356584L,
         395061327619629120L,
         -8370186217020256386L,
         2333106831737012884L,
         -6659488147679383661L,
         -701461662049383388L,
         3523380989637683720L,
         2880601558332292895L,
         -2617729642848763554L,
         -187135084041730322L,
         4507782424404037005L,
         5016083054682342491L,
         -3672700977920756925L,
         -6685226573896448679L,
         230625345975130784L,
         -7705254477193015364L,
         -4835334104276404254L
      };
      a = var18;
      Integer[] var19 = new Integer[27];
      b = var19;
      long[] var20 = new long[]{1870756226991052349L, 2711058603862571457L, -1244687588040560704L, 6977309528945584145L, 6950609317489838506L};
      c = var20;
      Long[] var21 = new Long[5];
      d = var21;
      Object[] var22 = new Object[]{
         "\u0002!\u0015n \u001b\f(Rf'\u0000A)\u001f'\u0003,\"\u0003iG\u001d9\u000e\r_T}\u0003\u0019\u0010NY\u0013\u0007[\u0015^Tq%;#qt\u0002\u0001\r4L2\u0011\u0002\f7LZ{7\u0007v}E?5\t<|B:\u0012.3\r5\u000b66\rOqzL\u001b\u000ebj(=$\u0011nG\u000b;+\u001dzm\u001c\u001e% LV\u007f7+v\ts\u0007",
         int.class,
         void.class,
         "+\t\r{y_+\t\u001a'uP1B\u001a9uE63Jd$",
         "6pM\u0014 \u00196pZH,\u0016,;ZV,\u0003+J\u000f\tu",
         "\u0015Z\u001aer&\u0015Z\r9~)\u000f\u0011\r'~<\b`_y&x",
         "Jv7KqrAy&\u0004\u0019rOv5",
         float.class,
         "s\u001c@u\u001a\u007fs\u001cW)\u0016piWW7\u0016en&\u0007nD$",
         "1##rhW?*dzoLr+);e{\u0012!tf5\t\b j-eO*-eef~\u001e\u0001B}tq\u0019\u000f\u007fFTL\u00137_Uw_msjFP|.v:P{y%~t[m[&\u0007uh4U\u001a0DOhQ\u0013,}id|.$t*NL.\u0000iR9K\n-kni[\b\u0014^FL",
         boolean.class,
         "\u0019\"naTa\u0019\"y=Xn\u0003iy#X{\u0004\u0018(|\n0",
         "Y\u0007w4&cY\u0007`h*lCL`v*yD=1.x",
         "\u0013{8uG'\u0018t):-$\fx\"q",
         long.class,
         double.class,
         "gd\u0002qJ8imEyM#$l\b8f\u0014}DIphaEli/O\u0010ee}zmo<FHwZ\u0006x6[h\u00169hrDJj\u0012DgJ[a\u0018H6Yva\u0018REKvB\u0004y`x[b\u0000OvE$n\u001e[cG]i`8fDJ\u0015\u000e~QfpD1>T\u001bQo2^8iQb",
         "\u0003rnX_\n\b}\u007f\u0017>\u0004\u0003v{M",
         "2ZL\\\u0019_7BNKy] \u001c\u0018\u007f<ZG\u000ewZ\u001cY4rSI>Y5IBE\u0002uW\u000b\u0015@&sR{Mw\u0018\\w[eU7_HMwX>WUu\u0018@$WE}QLFS6]hv<qI\nY\u001a:ywYQD\u0014HN_ji>Sg\u000bLF\u0005{\\pSaC\u0006q`g'\u0003G4S\u0016\u001f\u0012G<0\u0016D\u001a]4LV^\u0012U\f",
         "\u007f.\b\\=R~}HS\u0007Z,h\u0015Pkhx*I\f6?|+\u0007\u0006>U!p\u0013I\u0007\u0002~fD\u000em_%r\u000b7:\u00003%L]g['ju\n8Mp-\u001fWcY?\u0014",
         "m>Z\u0014m\u001b/3L\u001f\u0003\u00147,`\u0012\u007f\u000e\r7d\u0017d\u001c-PP\f;\u0016nhA\f3uloXB:\u001f14L\r\u0003",
         "\fg8m\u0014t\n>%;zc[r;2\u0016Q\u000f3flz<_mc;\b:\u0006p5U",
         "X{N\"t?OwW\u007fO\u0000vitJ.9]r\u0018ArkLQz_p\u000bkvA`*j\u000fQBi>jkQ\u001f{\u0006\tCOu&0\u000b{\\Lp26p/O'\u0001?|vja\u0003(k~xG\u0017)mA\u0014Q\u000b7r.Ga=<\u000eRBF\u001f\u0014\\(t@\u000f9xVU\"\u000f\"R]e\u001b&iTs^{\u007fbVr%a0jQ.\u001dp0b2",
         "U?\u0001/\u001fE\tnB/a\u001e\b|Zp\r,Y>\u0007*Q{Uf\u0001*\u000e\u0005\u00140\u0006'a",
         "m?Q[\u0011`.\u007f^Zq\u007f;;\u000f\u0000\u001dMm|RXH\u001af!TZ\u001ed'wSWq",
         "9k,0{@88l?AHj-1<-z>ljez-:n#jxGg57%A\u00108#`b+Mc7/[|\u0012u`h1!Ia/Qf~_6h;;%KyQ",
         "M)B`.>H1@wN<_o\\J\u0012\u00199:\u001e\\ri)'L!\u007f\u0004\u001c\u0011|c?g\u0019 JY\u0017d9\b\u001c!2!6:bd1e\u0015:y^\n\u0016\u00191\\F-&\b)lU*4\u0012\u0002gyv\u0012<!zT\"+\u0016*MX$e\u001c$\u001dI\u001f7!){{\u0005!3\u0018VT\u000f'5\tc\u001b4&K \u0018#%&CC\u0018x-<K?Xb%4s",
         "eYyWGHc\u000f;hS\u0018}\u0005zhS\n>\u000b9PB\n6h<RB\u000bo\u0001?\u0003U\t\u0006",
         "R(`*\u001bi\bxb3jh\u00049z&\u0006ZYy$pjw\u0016}y~Rf\u0016u\u001az\u00123U%`9R<TE",
         "\u00044\u007f\u001cpA\u000f\"}F\u0000LR?klaTN\u0005cjgU_=i&i\u0013S;\u007fF0\u0018Q:\u0004OgJDa>M0OYY",
         "\u0019\u0013\u0018Ur\u000bXE\u001fX\u001d\u0010D\tC\u000fq\"\u0010M\u0019U\u001dEON\u001e\u0007c\u0004\u0019I\u0013ht\u0012K\u0004\u001bRvEN\u0019#",
         "\u0007\u001c'z\u0016j\u0002\u0004%mvh\u0015Z\u0010=\u0004GT*>O8sx(s[\u00105_8)^\u0012|~0;n\u0013\\X&xG*`]; e;K`=\u0006?O2s?\u0019s3\u007fd/\t<=iuG\u0013]\u0011]P)y1\u0016Hz\u000e\u0003`=WW\u00110M\bc~\u0006ym?mD.\fL\u0010l\b\n&\u0001\fr\u0001\u0015}9\u001dr\tvyyH1Y\f:9G09",
         "O\u000f\u0017\u0013}\u0007IYU,v\u0016\u0000W(W(gq_&eaqSC\n\u001cV[Sb8VXErB\fHt\u000ba|1VV]\u0012\u000fWmvgK\\/\u0017HbqC\f\u0013B^Q^\u001ack\u0007\u001czRSZFWD(g\\\u0006wF\u0017bkTF[\nbQ~or4N]\u000bPfXOakv\u000ehE(\\NE\b\u001c#^O>\u0012S+Y\u0013\u0006\u0003S#:\u0013]\u000bI+FSG\u0003A\u0013",
         "\u001f[\rx\nr\u001aC\u000fojp\r\u001d$o\u0011/\u001b\u0001):\fIB~\u0017G\u0001Y`xSB\u000bzMiSo\b.{{8{\n[L\u000f+{\u0000PON%H.)n\t)[\u0017Y\u001a@\u0018<VG\\\f8QW^SSTx\u0001I\u001a\\6l\u001ao\u001e\r\u0002Z\bpKp\t<\u001agqp:8\u000eTnr\u0006\u0003\u0010j\u0019RW;\u0001j\u00111R9\u0001kHXQh\u0016i!"
      };
      e = var22;
      String[] var23 = new String[34];
      var23[1] = "java/lang/Integer";
      var23[2] = "java/lang/Void";
      var23[7] = "java/lang/Float";
      var23[10] = "java/lang/Boolean";
      var23[14] = "java/lang/Long";
      var23[15] = "java/lang/Double";
      f = var23;
      long var16 = b(21880, 2527212458952621875L);
      protectionSeed = NativeRuntime.ZLpYYicgk5R51vHWL7QQolsm05Hozy0QH2hASyVX5wQAEaculJ6b4FeFoGrDrQgUTPsWX9BLmH7jrzf4KoUXNf1YSHcBOx1HxhDH(var16);
   }
}
