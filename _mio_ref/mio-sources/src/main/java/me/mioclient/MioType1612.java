package me.mioclient;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Optional;
import java.util.function.Supplier;
import me.mioclient.mixin.MioContract1961;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.SimpleOption;
import net.minecraft.client.util.math.MatrixStack;

public final class MioType1612 {
   private static Supplier<Boolean> m$$tGGoB7OpDsoVmWIau9LUHoXq7MTcHhDcv1yix250oEm223uLm9x39mpN7jLvOjzZTzrfyVb04a2fDqjXqkRmIMftSd55KwXEi = null;
   private static Supplier<Boolean> m$$K7McdqbeiybL7cg9ICdxciw23JwYYF3vQUFkhT2pxKIAVT8HSWCGVK2RoUYIspRM4oOmgfDvsKH3GveWoCvrdC9evNdvmEuLk = null;
   private static float m$$kNHZRjYFS8Jt8Ci72B3mTBY8XZYZYdC8vkmesxF8KOOqXa8ZLkSykgKhG5Qh8HQyqGN2X4XcCuxzClM7J2i2WdydXIGnIwNJu = 0.0F;
   private static MatrixStack m$$mIyrytgrQTfP6fESO6b3HupQoyqQFFqmLfwqQd64lHpvPjygI3nflq8FgnsWgqO3WhFEQaf2uIPuz30BOGlW9FbpE6BBgkz0V = null;
   private static int protectionSeed = 22610678;
   private static final String[] a;
   private static final String[] b;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] g;
   private static final String[] h;

   public static boolean m$$KbHhGGYsum8IWtejPk4T0epVn9sR4AX7O8uEXFAT8KZG6EFzi3Rzesvrn0tfDGHbxOAnjeOVfDGt3FxnNiM1forBEYpZyiN7C(int var0) {
      return m$$tGGoB7OpDsoVmWIau9LUHoXq7MTcHhDcv1yix250oEm223uLm9x39mpN7jLvOjzZTzrfyVb04a2fDqjXqkRmIMftSd55KwXEi != null;
   }

   public static boolean m$$NNzkUkgr2wEto1m1XoaHJ9PoI5bhFgXCwVmAJCAWOZuHjyQmxiSvHb5UpYHbJWRfxum0KEnjBbl7YUQmZj01Jz227Wg6LBltJ(int var0) {
      Supplier var1 = m$$tGGoB7OpDsoVmWIau9LUHoXq7MTcHhDcv1yix250oEm223uLm9x39mpN7jLvOjzZTzrfyVb04a2fDqjXqkRmIMftSd55KwXEi;
      Boolean var2 = (Boolean)var1.get();
      return var2;
   }

   public static boolean m$$uV2s3oKSL1DLj2KpGr2ObTDBAzUzCsuzZeEvXooH66O7lkWhLGuaeYZy40lNxqehm8ChVGr8rIKPHZSDWOjELYj4S8w7qNGeA(int var0) {
      Supplier var1 = m$$K7McdqbeiybL7cg9ICdxciw23JwYYF3vQUFkhT2pxKIAVT8HSWCGVK2RoUYIspRM4oOmgfDvsKH3GveWoCvrdC9evNdvmEuLk;
      Boolean var2 = (Boolean)var1.get();
      return var2;
   }

   static Object m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MethodHandle var0, Object var1, Object var2
   ) {
      try {
         return var1 == null ? (Object)var0.invoke() : (Object)var0.invoke((Object)var1);
      } catch (Throwable var4) {
         return var2;
      }
   }

   private static void m$$69vV8K0AbQ87WaA7EluEZCgMqWciPRnu0IzbRx7OwmOxTckreF429rAVi38UBH5cnoU121wy5FIGASUK7pmCLSQp640k0mbkh(int var0) {
      m$$UZsCltZowtKbmhj0iAf8KK4oE19qY4olBciuxpd1J2R5oDkJOUUkWcy546zjGdKmCUYMSjM9AC8GLzfaqCZpR3oqM1zio8q4N(var0);
   }

   private static void m$$UZsCltZowtKbmhj0iAf8KK4oE19qY4olBciuxpd1J2R5oDkJOUUkWcy546zjGdKmCUYMSjM9AC8GLzfaqCZpR3oqM1zio8q4N(int var0) {
      int var1 = (
            (((-1049703455 ^ protectionSeed + var0) >>> 7 | (-1049703455 ^ protectionSeed + var0) << 25) ^ var0) >>> 3
               | (((-1049703455 ^ protectionSeed + var0) >>> 7 | (-1049703455 ^ protectionSeed + var0) << 25) ^ var0) << 29
         )
         ^ protectionSeed;
      m$$HEHzTYfYAWC2HbNbWaLMkCpJbtXZLxuWJOD7QpE81jJAVVRQmAJ6Uj2iF8xBuNvGltubgnqEaE6aJiVAxJi39ohgtDVIVmdif(var1);
      int var2 = ((61864730 + var0 >>> 15 | 61864730 + var0 << 17) ^ var0 >>> 4) - protectionSeed;
      m$$BNP7G9EkmyB4zkprhplgwxEvFdVojn7z0J1FgK63nwUDVtqcZDnHZ7vKynG5Y45RnhtmaU2hcQ8g75lGyDgKoIAJO4whLnrXb(var2);
   }

   private static void m$$BNP7G9EkmyB4zkprhplgwxEvFdVojn7z0J1FgK63nwUDVtqcZDnHZ7vKynG5Y45RnhtmaU2hcQ8g75lGyDgKoIAJO4whLnrXb(int var0) {
      try {

      try {
         Object[] var10000 = b();
         Lookup recoveredLookupResult$0;
         MethodHandle recoveredHandleResult$0;
         Method var12 = d(2232873460604798L);
         Object[] var20 = var10000;
         String var16 = null;

         try {
            recoveredLookupResult$0 = (Lookup)var12.invoke(var16, var20);
         } catch (InvocationTargetException var10) {
            throw var10.getTargetException();
         }

         Lookup var1 = recoveredLookupResult$0;
         String var5 = recoveredText$0();
         Class var2 = Class.forName(var5);
         var16 = recoveredText$1();
         Class[] var8 = new Class[0];
         String var7 = var16;
         Class var6 = var2;
         Method var3 = var6.getDeclaredMethod(var7, var8);
         Object[] var18 = a(var3);
         Method var10003 = d(2389297410544663L);
         var20 = var18;
         Lookup var19 = var1;
         Method var14 = var10003;

         try {
            recoveredHandleResult$0 = (MethodHandle)var14.invoke(var19, var20);
         } catch (InvocationTargetException var9) {
            throw var9.getTargetException();
         }

         MethodHandle var4 = recoveredHandleResult$0;
         m$$K7McdqbeiybL7cg9ICdxciw23JwYYF3vQUFkhT2pxKIAVT8HSWCGVK2RoUYIspRM4oOmgfDvsKH3GveWoCvrdC9evNdvmEuLk = () -> {
            Optional var3x = Optional.empty();
            Object var2x = null;
            MethodHandle var1x = var4;
            Optional var4x = (Optional)m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1x, var2x, var3x);
            boolean var5x = var4x.isPresent();
            return var5x;
         };
      } catch (Exception var11) {
      }
   
      } catch (Throwable $sourceException56) {
         throw me.mioclient.portable.SourceExceptions.<RuntimeException>propagate($sourceException56);
      }
}

   private static void m$$HEHzTYfYAWC2HbNbWaLMkCpJbtXZLxuWJOD7QpE81jJAVVRQmAJ6Uj2iF8xBuNvGltubgnqEaE6aJiVAxJi39ohgtDVIVmdif(int var0) {
      try {

      try {
         Object[] var10000 = b();
         Lookup recoveredLookupResult$0;
         MethodHandle recoveredHandleResult$0;
         Method var20 = d(2232873460604798L);
         Object[] var28 = var10000;
         String var24 = null;

         try {
            recoveredLookupResult$0 = (Lookup)var20.invoke(var24, var28);
         } catch (InvocationTargetException var18) {
            throw var18.getTargetException();
         }

         Lookup var1 = recoveredLookupResult$0;
         String var7 = recoveredText$2();
         Class var2 = Class.forName(var7);
         var24 = recoveredText$3();
         Class[] var10 = new Class[0];
         String var9 = var24;
         Class var8 = var2;
         Method var3 = var8.getDeclaredMethod(var9, var10);
         String var12 = recoveredText$4();
         Class var11 = var2;
         Field var4 = var11.getDeclaredField(var12);
         Object var14 = null;
         Field var13 = var4;
         Object var5 = var13.get(var14);
         if (var5 == null) {
            throw new NullPointerException();
         }

         boolean var16 = true;
         Method var15 = var3;
         var15.setAccessible(var16);
         Object[] var26 = a(var3);
         Method var10003 = d(2389297410544663L);
         var28 = var26;
         Lookup var27 = var1;
         Method var22 = var10003;

         try {
            recoveredHandleResult$0 = (MethodHandle)var22.invoke(var27, var28);
         } catch (InvocationTargetException var17) {
            throw var17.getTargetException();
         }

         MethodHandle var6 = recoveredHandleResult$0;
         m$$tGGoB7OpDsoVmWIau9LUHoXq7MTcHhDcv1yix250oEm223uLm9x39mpN7jLvOjzZTzrfyVb04a2fDqjXqkRmIMftSd55KwXEi = () -> {
            boolean var2x = false;
            Boolean var5x = var2x;
            Object var4x = var5;
            MethodHandle var3x = var6;
            return (Boolean)m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3x, var4x, var5x);
         };
      } catch (Exception var19) {
      }
   
      } catch (Throwable $sourceException57) {
         throw me.mioclient.portable.SourceExceptions.<RuntimeException>propagate($sourceException57);
      }
}

   public static void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MatrixStack var0) {
      m$$mIyrytgrQTfP6fESO6b3HupQoyqQFFqmLfwqQd64lHpvPjygI3nflq8FgnsWgqO3WhFEQaf2uIPuz30BOGlW9FbpE6BBgkz0V = var0;
   }

   public static void m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(float var0) {
      m$$kNHZRjYFS8Jt8Ci72B3mTBY8XZYZYdC8vkmesxF8KOOqXa8ZLkSykgKhG5Qh8HQyqGN2X4XcCuxzClM7J2i2WdydXIGnIwNJu = var0;
   }

   public static void m$$g0LsaTTzOboPDSIvoFoPZp8GBaPWhZ0dd1b2YNVZIQczSimGuMlT6wXrTHeetDUXwUIDplaPdggjAWNxGW9ShtCpzUKf206nq(int var0) {
      m$$VA9Ckp0PUqpro5JWP5mZjyfISkssWxnYQAUUcgRqkX2PkhxwHajpmUoaCaPHk01JCzPY8ATtvQGqANM44QNKw2InH2cZrLviM(var0);
   }

   public static void m$$VA9Ckp0PUqpro5JWP5mZjyfISkssWxnYQAUUcgRqkX2PkhxwHajpmUoaCaPHk01JCzPY8ATtvQGqANM44QNKw2InH2cZrLviM(int var0) {
      int var2 = ((677501044 + (protectionSeed ^ var0) ^ 36) >>> 10 | (677501044 + (protectionSeed ^ var0) ^ 36) << 22) - (var0 << 18) ^ 86;
      if (m$$KbHhGGYsum8IWtejPk4T0epVn9sR4AX7O8uEXFAT8KZG6EFzi3Rzesvrn0tfDGHbxOAnjeOVfDGt3FxnNiM1forBEYpZyiN7C(var2)) {
         int var3 = (int)(357190245L ^ var0 >>> 8);
         if (m$$uV2s3oKSL1DLj2KpGr2ObTDBAzUzCsuzZeEvXooH66O7lkWhLGuaeYZy40lNxqehm8ChVGr8rIKPHZSDWOjELYj4S8w7qNGeA(var3)) {
            MinecraftClient var1 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
            ((MioContract1961)var1.gameRenderer)
               .mio$bobViewHurt(
                  m$$mIyrytgrQTfP6fESO6b3HupQoyqQFFqmLfwqQd64lHpvPjygI3nflq8FgnsWgqO3WhFEQaf2uIPuz30BOGlW9FbpE6BBgkz0V,
                  m$$kNHZRjYFS8Jt8Ci72B3mTBY8XZYZYdC8vkmesxF8KOOqXa8ZLkSykgKhG5Qh8HQyqGN2X4XcCuxzClM7J2i2WdydXIGnIwNJu
               );
            GameOptions var4 = var1.options;
            SimpleOption var5 = var4.getBobView();
            Boolean var6 = (Boolean)var5.getValue();
            if (var6) {
               ((MioContract1961)var1.gameRenderer)
                  .mio$bobView(
                     m$$mIyrytgrQTfP6fESO6b3HupQoyqQFFqmLfwqQd64lHpvPjygI3nflq8FgnsWgqO3WhFEQaf2uIPuz30BOGlW9FbpE6BBgkz0V,
                     m$$kNHZRjYFS8Jt8Ci72B3mTBY8XZYZYdC8vkmesxF8KOOqXa8ZLkSykgKhG5Qh8HQyqGN2X4XcCuxzClM7J2i2WdydXIGnIwNJu
                  );
            }
         }
      }
   }

   private static Throwable a(Throwable var0) {
      return var0;
   }

   private static int a(long var0) {
      int var2 = (int)(var0 >>> 46);
      if (h[var2] != null) {
         return var2;
      }

      Object var3 = g[var2];
      if (!(var3 instanceof String)) {
         return var2;
      }

      byte var4 = 0;

      var4 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 20;
         case 1 -> 60;
         case 2 -> 41;
         case 3 -> 21;
         case 4 -> 57;
         case 5 -> 4;
         case 6 -> 37;
         case 7 -> 54;
         case 8 -> 15;
         case 9 -> 2;
         case 10 -> 22;
         case 11 -> 40;
         case 12 -> 50;
         case 13 -> 53;
         case 14 -> 10;
         case 15 -> 29;
         case 16 -> 28;
         case 17 -> 7;
         case 18 -> 35;
         case 19 -> 45;
         case 20 -> 58;
         case 21 -> 18;
         case 22 -> 44;
         case 23 -> 30;
         case 24 -> 61;
         case 25 -> 55;
         case 26 -> 52;
         case 27 -> 47;
         case 28 -> 0;
         case 29 -> 6;
         case 30 -> 62;
         case 31 -> 42;
         case 32 -> 31;
         case 33 -> 25;
         case 34 -> 59;
         case 35 -> 56;
         case 36 -> 1;
         case 37 -> 33;
         case 38 -> 32;
         case 39 -> 63;
         case 40 -> 14;
         case 41 -> 19;
         case 42 -> 8;
         case 43 -> 26;
         case 44 -> 17;
         case 45 -> 39;
         case 46 -> 43;
         case 47 -> 48;
         case 48 -> 34;
         case 49 -> 36;
         case 50 -> 11;
         case 51 -> 38;
         case 52 -> 13;
         case 53 -> 5;
         case 54 -> 23;
         case 55 -> 24;
         case 56 -> 12;
         case 57 -> 9;
         case 58 -> 16;
         case 59 -> 27;
         case 60 -> 46;
         case 61 -> 3;
         case 62 -> 49;
         default -> 51;
      };
      int[] var5 = new int[6];

      for (int var6 = 0; var6 < 6; var6++) {
         int var7 = 7 * (5 - var6);
         int var8 = (int)(var0 >>> var7 & 127L);
         var8 -= var4;
         if (var8 < 0) {
            var8 += 128;
         }

         var5[var6] = var8;
      }

      char[] var10 = ((String)var3).toCharArray();

      for (int var11 = 0; var11 < var10.length; var11++) {
         int var13 = var5[var11 % var5.length];
         if (var13 == 0) {
            break;
         }

         var10[var11] = (char)(var10[var11] ^ var13);
      }

      h[var2] = new String(var10);
      return var2;
   }

   private static void a() {
      g[0] = "k]\nK\u001d\"eTMC\u001a9(U\u0000\u0002\u0001\u0001njLL\u001btqJfkD\u0014A]FW2;R`\u001cV&<@h}WB*1iS\u0011\u001eybHRh\u0003#j\u007fWn3/SaHMD S}jN?\u0004sONO\u0010;\u007frq\\\u0012\u0002H\t\u0010AE\u0015caho\u0005:Or\u0017tE9wl^W\u001a";
      g[1] = int.class;
      h[1] = "java/lang/Integer";
      g[2] = void.class;
      h[2] = "java/lang/Void";
      g[3] = "(\u0000kxGP&\t,p@Kk\ba1k|2  ye\t\n\b\u0000&Bx*\u0001\u0014s`\u0007s\"!~Wn7R2a\u001bQ'\u0016-Cgz\u000b\u0003#Rlp\u0007R0\u007flp\u001d!\"\u007fOl6\u0004\u0011Roh\u0000\u0012,-cv\u0014\u0007.Td\bw\u0002-C\u0018f15\u000fyIYq0rXbZ\u0011\\\u0000Xo";
      g[4] = long.class;
      h[4] = "java/lang/Long";
      g[5] = "F&%XP0M)4\u0017=0M4 ";
      g[6] = "\u0000\u000f.{&_\u000b\u0000?4[G\u0018\u00076}";
      g[7] = "P\u001dT\u001fs>%=_\u0010bqH=_\rvd";
      g[8] = "<\u0016k;\ff7\u0019ztPo0\u001bx9V$\u001b\u0012i2Mn";
      g[9] = "?){&dv4&ji#t#'f\"dW0<e(.R4&i+/i";
      g[10] = "aF:&D*jI+i\u0003(}H'\"D\u000bnS$(\u000e\u000ejI(+\u000f5/k#(\u00013{";
      g[11] = "c}$>\"Zhr5qeX\u007fs9:\"{lh:0h~hr63i";
      g[12] = ">\rp >/5\u0002aoY- \ta$b";
      g[13] = boolean.class;
      h[13] = "java/lang/Boolean";
      g[14] = "\u00196L\nDe\u00129]E\u0018l\u0015;_\b\u001e'5>_\u0007\u000e";
      g[15] = "_K\u0011 m'TD\u0000o\f)_O\u00045";
      g[16] = "&X\u0004>l]-W\u0015q\u0000^#U\u0017>,";
      g[17] = "=\u0003e] z#\u000b\u007f\u0012hz9\u0001gUaay1fL~c>\u0007a";
      g[18] = "3y\u0005DzI3y\u0012\u0018vF)2\u0012\u0006vS.CB[\"";
      g[19] = "4C{a\u001ap4Cl=\u0016\u007f.\bl#\u0016j)y8~@+";
      g[20] = "qCS6\u001e\toKIy\u007f\foKJ9Q\u0010";
      g[21] = "8zM\u001bHGhzI[.\u0016/SK\u000fU\u001a2w1SGG*kN\u000eEG6\u000b";
      g[22] = "UHp\f0kE@i\u0019KgVVw\u0019\fw?\u0003cD5y@^aD)\u0019UHp\f0kE@i\u0019K";
      g[23] = "/e\t1\u000fm\"kLC\u0012#m+B=)?\u0002-:).?~J\u001a\nHB%h>\u0011<`\u0004l,(\u0016W\u001bs\u000e{6}+O\u0003|0p$R\u0003\u001f\u001cl;x=\u007fM>;\\-\"L?\u001c_3~\u001ci&HJyNp0(=\u00028F\u001aH0|\u000fj\nQ(\u001a\u000f1}-\u0010{\u0012e\"uszNo?)O{\u001bk~\u0015J\"\u000em=x\rr\u0018rA";
      g[24] = "\u000bTK{\u0007d\u001b\\Rn||\u0006IUn\u0015p?GU~\u0011\u0016PG\u0001}\u001ci\rE\u0001a|";
      g[25] = "q(#F\t\u001b|&f4\u0014U3\u0004\u0019e\u001a+\">\u0005R\u0010\u0019|19U\f7N\u0001<x\u000b%qd4IK5T\u0001%x\u0017\u0001v &}:\u0016Z!bU\r\u0004M`$\r\u000e\u0012Mi\u0006Q42N\u001aao\rFb9\u0006^\u001c>D)\u0000d(#z\u001e2W#\u0002Z?\u0000H*\u0017a#f\u000b73~\u001dY\u0004O\u0002y8b]@\t\"X0EK\u0003$i)F\u000eH\u001f1(\u000e\u000bB.(+K@yv)cNJHo*&\u0005q";
      g[26] = "J\u001e(2L}\f\u0001~2}y\u001a\u001f\f;\u0016o\f\u0018$:\u0019owR,`\u0003b\b\u000f.`\u001f\u0002N\u0002<2\u0001o\tR*-}";
      g[27] = "MsY>$'C)\u0002?\u0015/L6Scy\u001d\u001dp\u000f8%JM(Unh$\u001a3Nh\u0015";
      g[28] = "@wweAg\u001538u&2\u0016s\nyM9\u0012u+xc0\u0007o!x&aFu:uL0\u001bix\u0014\u001b4\u00190w/@2\u001eiF)[0\u0019>9oDf\u0019\u000f";
      g[29] = "|qyr3\rv+r'L4\u00024O\u0018-\r)/#\u0013q_8\fA\rs?\u001f+z2)^{\fy;=^\u001f\f$)\u0005=7\u0012Nt3?\u000f\u0001w\"1\u0002\u0004rtu\u0002\u000b\b+Q3\u0000\u001c\u001f#C\u0015\u0014\u001d\u0019\u001c/\u0003\b\u0003\u0006s|3>\bz\u000fy\u0014\u001c (uO\u0012\f\r\f\u000bnp\f\u0016&\u0000^Iw_:7\u007f4+\\v-\u001epu\u00068p\"q \u0002yL";
      g[30] = "h:\\~f'=~\u0013n\u0001s48+fdpS~Pu}|9/\ri?\u001dh:\\~f'=~\u0013n\u0001";
      g[31] = "\b\u000e&FB[T\t \\+\u000fQ\u0015;ZSk\tK5UE\u000eD\u000b6\u001a+";
      g[32] = "t/u2\u001dngj<mrspk\f4\u0003&g,=-\u0000c,\u0017e,Hf&&|/\r-\u001d";
      g[33] = "@\u0001tx\u0018\u0000\rAw7v\u0018\u0019Btd\u0012\b\u0014D\u00197\u000b\b\u001d\tfq\u0014^\u001d8)4\r\u0003\u001f\u0003p;\u0006X\u007f";
      g[34] = "UH\u000ft=O\u0005H\u000b4[\u0012\\A\u000f|[\u0013HE\nkkCHAJ\r";
      g[35] = "\u0006LF\u0019?\u0014]X\u0016\r\u000eW[I\u0014\u000fu@6\u000e@\u0015p\u0011\n\u000f\u0015\u00111-\u000f\u000e\u0019\u000b2\u0011\u000e[\u001dJ\u000e";
      g[36] = "TtP\u0000\u0013xF8X\u0018z(R6`\u0014\u000b}EqQ\r\b8\u000eJ";
      g[37] = "Wb}\u0015>2Zl8g#|\u0015oY]=k^Q\\#\u007f\u001c}p=$>\u001fC(@\r\u001a\u001cs[u:4\u001bBou5+\u001dGB`\u0000\u0006n\u0007U8\u0003%\u000fYVH\u001a/=h@v[~4\u007fb~\n&5\tYg9\t*\thF$\u001e\u0010kIK8\u00012tVV\u0005z\u000b\tm8\u001e\u0000\u001fT[\u0007^\u007f0G.;_*4\u0006\u00126\u000ev.Ymk\fv29";
      g[38] = "z\b\u0019\t\u001dK/LV\u0019z\u001e,\fd\u0015\u0011\u0015(\nE\u00144\u0010,\u0014DxFL;\fI\u0012\u0017\u0011'N(\u0011B\b.\u001fZ\u0002\u0007Aqp";
      g[39] = "yHx~ZetF=\fG+;xOLP[FVSE}L-xhJHX~|Goi\u007fUR~\\pCgE]NeK(azA\u0012>uzKR|]N]KN\u001cZu\u0002cB\u0012w]EDrmckEhcD~ZQO2KEvfK|`f,\telM{[fCRGkvV\u00025\u001bgi\u0004>4Nc(8;m[ekU|=Mz\u0017";
      g[40] = "B/|I\u001avO!9;\u00078\u0000\u0015@c][\u001d\u0012e^\u0013^\u0010-eC\u0018tT;iD\u0012YR\u0011je\u0005vJ`t\u0003 -b0E\u0005YrS\u0002Je\u001emG\rJ]\"F\u0013!EJ\u0004[\u0011\u000e:\u00068rL#cR?.L4_\u000b\r+\u0011;IJ.{o8Gr S\u0010 f\u007f\u0004n|5\u0006\u0002[tRc:\u0003\u000ep\u0013_?Z\u001bvP2x\n\ri,";
      g[41] = "O|QDc\u0001\u0018gJB\u001e\nNbWIr8\u001f'\b\u0013%oJo\rT%^SlH\u001f\u001e";
      g[42] = "&.U,~>}:\u00058O}{+\u0007:4j\\$\u0016-4\u0007/l\n>s;.9\u000e\u007fO>/5\u0014|s?z1U@";
      g[43] = "a\u000e\u0006mdDl\u0000C\u001fy\n#=\u0016_|i@/\u0007by\u0016N!\u0000r~~lB 'q^Q\u0018MdF\u001aF.CX,[B.2V@\u0016L,3!Qh}\u001fGEnKt\u0000\u0006y$Za23_vVH7\u001a}qaQ\u00100P`\u001dA\u000e\u001aY}c6\u0010\u001beVk^\u0006.n}`05|&%FqB@'pB0~Mv,Xo\u0001\u0010t,D\u000f";
   }

   private static Class b(long var0) {
      Class var3 = null;
      int var2 = a(var0);
      Object var4 = g[var2];
      Object var10000 = var4;

      try {
         if (var10000 instanceof String) {
            var3 = Class.forName(h[var2]);
            g[var2] = var3;
            return var3;
         }
      } catch (Exception var6) {
         throw new RuntimeException(var6.toString());
      }

      return (Class)var4;
   }

   private static Method a(Class var0, String var1, Class var2, int var3, Class[] var4) {
      label33:
      for (Method var8 : var0.getDeclaredMethods()) {
         if (var8.getName().equals(var1) && var8.getReturnType() == var2) {
            Class[] var9 = var8.getParameterTypes();
            if (var9.length == var3) {
               for (int var10 = 0; var10 < var3; var10++) {
                  if (var9[var10] != var4[var10]) {
                     continue label33;
                  }
               }

               return var8;
            }
         }
      }

      return null;
   }

   private static Method b(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = a(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = b(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method d(long var0) {
      int var2 = a(var0);
      Object var3 = g[var2];
      if (!(var3 instanceof String)) {
         return (Method)var3;
      }

      String var4 = h[var2];
      int var5 = var4.indexOf(8);
      Class var6 = b(Long.parseLong(var4.substring(0, var5), 36));
      int var7 = var4.indexOf(8, ++var5);
      String var8 = var4.substring(var5, var7);
      int var9 = -1;
      int var10 = var7;

      do {
         var9++;
         var10++;
      } while ((var10 = var4.indexOf(8, var10)) > -1);

      int var11;
      Class[] var12 = new Class[var11 = var9 - 1];
      Class var13 = null;
      var10 = var7 + 1;

      for (int var14 = 0; var14 < var9; var14++) {
         int var15 = var4.indexOf(8, var10);
         var13 = b(Long.parseLong(var4.substring(var10, var15), 36));
         if (var14 < var11) {
            var12[var14] = var13;
         }

         var10 = var15 + 1;
      }

      Class var21 = var6;

      while (true) {
         Method var24 = a(var21, var8, var13, var11, var12);
         if (var24 != null) {
            g[var2] = var24;
            return var24;
         }

         if (var21.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var21 = var21.getSuperclass()) == null) {
            var21 = b(1111733003090169L);
            break;
         }
      }

      var21 = var6;

      while (true) {
         Class[] var25;
         if ((var25 = var21.getInterfaces()) != null) {
            for (int var16 = 0; var16 < var25.length; var16++) {
               Method var17 = b(var25[var16], var8, var13, var11, var12);
               if (var17 != null) {
                  g[var2] = var17;
                  return var17;
               }
            }
         }

         if (var21.getName().equals("java.lang.Object")) {
            StringBuffer var26 = new StringBuffer();
            var26.append("NoSuchMethodException in ").append(var6.getName()).append(' ').append(var13.getName()).append(' ').append(var8).append('(');
            int var27 = 0;

            while (var27 < var11) {
               var26.append(var12[var27].getName());
               if (++var27 < var11) {
                  var26.append(", ");
               }
            }

            var26.append(')');
            throw new RuntimeException(var26.toString());
         }

         if ((var21 = var21.getSuperclass()) == null) {
            var21 = b(1111733003090169L);
         }
      }
   }

   private static Object[] b() {
      return new Object[0];
   }

   private static Object[] a(Object var0) {
      return new Object[]{var0};
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "net.irisshaders.iris.Iris";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "getCurrentPack";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "net.irisshaders.iris.pathways.HandRenderer";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "isActive";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "INSTANCE";
   }

   static {
      String[] var26 = new String[]{
         "\u0098\u0095\u00c4U\u000b3L)\u00beP\u00ab\u000b]\u00fb\u0011mV4\u00e7\u00c9\u0096mK\u00a4&",
         "#\u0083W\u00a3\u0092\u00e4x^",
         "\u00cb\u00f1\u0086\u00b4_\u00cfB\u00a0\u001a\u00a9\u00b0\u00ae/\u00f3",
         "\u00a7\u00a0#\u00f3\u00f7\u00e7\u00d3\u00b3M\u0003\u00d5a\u0092\u00b6\u00e8\u00c4i\u0001\u0000oj\u0080\u00c7\u001a\u00dd\u00ce\u00bf9\u00c9_la\u00a2\u0005\u00a5-\u00c2\b\u009e\u009b\u007f=",
         "\u00d3\u00df\u007f\u0085\u00f2\u00d6\u00d2\u00fb"
      };
      a = var26;
      String[] var27 = new String[5];
      b = var27;
      long[] var28 = new long[]{
         3487064639425566243L,
         4671469794571909629L,
         -3862398548613512432L,
         6540098259650830318L,
         2351407469209806022L,
         -4462989750491841838L,
         -1065654721163235074L,
         -6511847350218761821L,
         7060726007665159717L,
         5423978557828217721L,
         5141905789710283344L,
         -2503404022066201L,
         -1526642886463524153L,
         2884380800335667301L,
         -6366134300886495844L,
         -998537533977675279L,
         9109190946097648471L,
         -453182781951269057L,
         -6155474437224316471L,
         173910524339680550L,
         8699803694237609593L,
         -7584975365368662035L,
         591156969576202677L,
         -1926048213529619886L,
         -4562790591936705599L,
         1881354940705428657L,
         6831312411311584008L,
         2416293156628038750L,
         -6605623109100542784L,
         -7110485645040505934L,
         508138143454046503L,
         -9024244118627400695L,
         -2394946791087513061L,
         -193044414617098324L,
         1381758129900901802L,
         3832013731346685164L,
         9203169153245149672L,
         -3993618966944114142L,
         2903495319774774496L,
         -6551495654535034444L,
         -7774716151757777293L,
         -161943570605162278L
      };
      c = var28;
      Integer[] var29 = new Integer[42];
      d = var29;
      long[] var30 = new long[]{826313870131092051L, 8993643485524633671L, 4684782110628665867L, -409712745199649369L, 7497046828240033734L};
      e = var30;
      Long[] var31 = new Long[5];
      f = var31;
      Object[] var32 = new Object[]{
         "k]\nK\u001d\"eTMC\u001a9(U\u0000\u0002\u0001\u0001njLL\u001btqJfkD\u0014A]FW2;R`\u001cV&<@h}WB*1iS\u0011\u001eybHRh\u0003#j\u007fWn3/SaHMD S}jN?\u0004sONO\u0010;\u007frq\\\u0012\u0002H\t\u0010AE\u0015caho\u0005:Or\u0017tE9wl^W\u001a",
         int.class,
         void.class,
         "(\u0000kxGP&\t,p@Kk\ba1k|2  ye\t\n\b\u0000&Bx*\u0001\u0014s`\u0007s\"!~Wn7R2a\u001bQ'\u0016-Cgz\u000b\u0003#Rlp\u0007R0\u007flp\u001d!\"\u007fOl6\u0004\u0011Roh\u0000\u0012,-cv\u0014\u0007.Td\bw\u0002-C\u0018f15\u000fyIYq0rXbZ\u0011\\\u0000Xo",
         long.class,
         "F&%XP0M)4\u0017=0M4 ",
         "\u0000\u000f.{&_\u000b\u0000?4[G\u0018\u00076}",
         "P\u001dT\u001fs>%=_\u0010bqH=_\rvd",
         "<\u0016k;\ff7\u0019ztPo0\u001bx9V$\u001b\u0012i2Mn",
         "?){&dv4&ji#t#'f\"dW0<e(.R4&i+/i",
         "aF:&D*jI+i\u0003(}H'\"D\u000bnS$(\u000e\u000ejI(+\u000f5/k#(\u00013{",
         "c}$>\"Zhr5qeX\u007fs9:\"{lh:0h~hr63i",
         ">\rp >/5\u0002aoY- \ta$b",
         boolean.class,
         "\u00196L\nDe\u00129]E\u0018l\u0015;_\b\u001e'5>_\u0007\u000e",
         "_K\u0011 m'TD\u0000o\f)_O\u00045",
         "&X\u0004>l]-W\u0015q\u0000^#U\u0017>,",
         "=\u0003e] z#\u000b\u007f\u0012hz9\u0001gUaay1fL~c>\u0007a",
         "3y\u0005DzI3y\u0012\u0018vF)2\u0012\u0006vS.CB[\"",
         "4C{a\u001ap4Cl=\u0016\u007f.\bl#\u0016j)y8~@+",
         "qCS6\u001e\toKIy\u007f\foKJ9Q\u0010",
         "8zM\u001bHGhzI[.\u0016/SK\u000fU\u001a2w1SGG*kN\u000eEG6\u000b",
         "UHp\f0kE@i\u0019KgVVw\u0019\fw?\u0003cD5y@^aD)\u0019UHp\f0kE@i\u0019K",
         "/e\t1\u000fm\"kLC\u0012#m+B=)?\u0002-:).?~J\u001a\nHB%h>\u0011<`\u0004l,(\u0016W\u001bs\u000e{6}+O\u0003|0p$R\u0003\u001f\u001cl;x=\u007fM>;\\-\"L?\u001c_3~\u001ci&HJyNp0(=\u00028F\u001aH0|\u000fj\nQ(\u001a\u000f1}-\u0010{\u0012e\"uszNo?)O{\u001bk~\u0015J\"\u000em=x\rr\u0018rA",
         "\u000bTK{\u0007d\u001b\\Rn||\u0006IUn\u0015p?GU~\u0011\u0016PG\u0001}\u001ci\rE\u0001a|",
         "q(#F\t\u001b|&f4\u0014U3\u0004\u0019e\u001a+\">\u0005R\u0010\u0019|19U\f7N\u0001<x\u000b%qd4IK5T\u0001%x\u0017\u0001v &}:\u0016Z!bU\r\u0004M`$\r\u000e\u0012Mi\u0006Q42N\u001aao\rFb9\u0006^\u001c>D)\u0000d(#z\u001e2W#\u0002Z?\u0000H*\u0017a#f\u000b73~\u001dY\u0004O\u0002y8b]@\t\"X0EK\u0003$i)F\u000eH\u001f1(\u000e\u000bB.(+K@yv)cNJHo*&\u0005q",
         "J\u001e(2L}\f\u0001~2}y\u001a\u001f\f;\u0016o\f\u0018$:\u0019owR,`\u0003b\b\u000f.`\u001f\u0002N\u0002<2\u0001o\tR*-}",
         "MsY>$'C)\u0002?\u0015/L6Scy\u001d\u001dp\u000f8%JM(Unh$\u001a3Nh\u0015",
         "@wweAg\u001538u&2\u0016s\nyM9\u0012u+xc0\u0007o!x&aFu:uL0\u001bix\u0014\u001b4\u00190w/@2\u001eiF)[0\u0019>9oDf\u0019\u000f",
         "|qyr3\rv+r'L4\u00024O\u0018-\r)/#\u0013q_8\fA\rs?\u001f+z2)^{\fy;=^\u001f\f$)\u0005=7\u0012Nt3?\u000f\u0001w\"1\u0002\u0004rtu\u0002\u000b\b+Q3\u0000\u001c\u001f#C\u0015\u0014\u001d\u0019\u001c/\u0003\b\u0003\u0006s|3>\bz\u000fy\u0014\u001c (uO\u0012\f\r\f\u000bnp\f\u0016&\u0000^Iw_:7\u007f4+\\v-\u001epu\u00068p\"q \u0002yL",
         "h:\\~f'=~\u0013n\u0001s48+fdpS~Pu}|9/\ri?\u001dh:\\~f'=~\u0013n\u0001",
         "\b\u000e&FB[T\t \\+\u000fQ\u0015;ZSk\tK5UE\u000eD\u000b6\u001a+",
         "t/u2\u001dngj<mrspk\f4\u0003&g,=-\u0000c,\u0017e,Hf&&|/\r-\u001d",
         "@\u0001tx\u0018\u0000\rAw7v\u0018\u0019Btd\u0012\b\u0014D\u00197\u000b\b\u001d\tfq\u0014^\u001d8)4\r\u0003\u001f\u0003p;\u0006X\u007f",
         "UH\u000ft=O\u0005H\u000b4[\u0012\\A\u000f|[\u0013HE\nkkCHAJ\r",
         "\u0006LF\u0019?\u0014]X\u0016\r\u000eW[I\u0014\u000fu@6\u000e@\u0015p\u0011\n\u000f\u0015\u00111-\u000f\u000e\u0019\u000b2\u0011\u000e[\u001dJ\u000e",
         "TtP\u0000\u0013xF8X\u0018z(R6`\u0014\u000b}EqQ\r\b8\u000eJ",
         "Wb}\u0015>2Zl8g#|\u0015oY]=k^Q\\#\u007f\u001c}p=$>\u001fC(@\r\u001a\u001cs[u:4\u001bBou5+\u001dGB`\u0000\u0006n\u0007U8\u0003%\u000fYVH\u001a/=h@v[~4\u007fb~\n&5\tYg9\t*\thF$\u001e\u0010kIK8\u00012tVV\u0005z\u000b\tm8\u001e\u0000\u001fT[\u0007^\u007f0G.;_*4\u0006\u00126\u000ev.Ymk\fv29",
         "z\b\u0019\t\u001dK/LV\u0019z\u001e,\fd\u0015\u0011\u0015(\nE\u00144\u0010,\u0014DxFL;\fI\u0012\u0017\u0011'N(\u0011B\b.\u001fZ\u0002\u0007Aqp",
         "yHx~ZetF=\fG+;xOLP[FVSE}L-xhJHX~|Goi\u007fUR~\\pCgE]NeK(azA\u0012>uzKR|]N]KN\u001cZu\u0002cB\u0012w]EDrmckEhcD~ZQO2KEvfK|`f,\telM{[fCRGkvV\u00025\u001bgi\u0004>4Nc(8;m[ekU|=Mz\u0017",
         "B/|I\u001avO!9;\u00078\u0000\u0015@c][\u001d\u0012e^\u0013^\u0010-eC\u0018tT;iD\u0012YR\u0011je\u0005vJ`t\u0003 -b0E\u0005YrS\u0002Je\u001emG\rJ]\"F\u0013!EJ\u0004[\u0011\u000e:\u00068rL#cR?.L4_\u000b\r+\u0011;IJ.{o8Gr S\u0010 f\u007f\u0004n|5\u0006\u0002[tRc:\u0003\u000ep\u0013_?Z\u001bvP2x\n\ri,",
         "O|QDc\u0001\u0018gJB\u001e\nNbWIr8\u001f'\b\u0013%oJo\rT%^SlH\u001f\u001e",
         "&.U,~>}:\u00058O}{+\u0007:4j\\$\u0016-4\u0007/l\n>s;.9\u000e\u007fO>/5\u0014|s?z1U@",
         "a\u000e\u0006mdDl\u0000C\u001fy\n#=\u0016_|i@/\u0007by\u0016N!\u0000r~~lB 'q^Q\u0018MdF\u001aF.CX,[B.2V@\u0016L,3!Qh}\u001fGEnKt\u0000\u0006y$Za23_vVH7\u001a}qaQ\u00100P`\u001dA\u000e\u001aY}c6\u0010\u001beVk^\u0006.n}`05|&%FqB@'pB0~Mv,Xo\u0001\u0010t,D\u000f"
      };
      g = var32;
      String[] var33 = new String[44];
      var33[1] = "java/lang/Integer";
      var33[2] = "java/lang/Void";
      var33[4] = "java/lang/Long";
      var33[13] = "java/lang/Boolean";
      h = var33;
      short var10000 = 30118;
      long var10001 = 826313870131121427L;
      int var25 = -1829636075;
      m$$69vV8K0AbQ87WaA7EluEZCgMqWciPRnu0IzbRx7OwmOxTckreF429rAVi38UBH5cnoU121wy5FIGASUK7pmCLSQp640k0mbkh(var25);
   }
}
