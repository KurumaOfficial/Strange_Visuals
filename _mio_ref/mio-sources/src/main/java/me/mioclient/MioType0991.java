package me.mioclient;

import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;
import java.util.function.BiFunction;
import java.util.function.Function;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public class MioType0991 implements MioContract1416 {
   private final Map m$$ggj2l2mb1BQIA4zr3KChstXmNbsnFkcFZY4pyaMP4w7TtvWyNpe3I3UlvpHB2DcoKTJTaEmsqO87JicsoNNEaYmqn0vZYbiDC;
   private final Box m$$AhJNL89WBLOF125G8k9wIssHRZE0argBgoaQIhMx6HwQPm0WuFFKZyMzi0X5hT8t3Y5dkX8gjZFcy2wFswhK6qK3K5jHefO4x;
   private Box m$$UxdUyaUsJYq3M48XZixygIvlSfut5VR56gNHMa8t2hbX63F5gsiG9axOp8wheshqlkvowkrLgg9zBcvFyhnlmnqSycrZyRdoH;
   private float m$$uqmBwF8QmYad0P29g0smf0iJzi3HmbxVmke9BB105uwbrbHXAwrXdjcg7YwWtCizWcMVlJSWnd4Jde6sZb7enrKCDCxo8v2BO;
   private static int protectionSeed;
   private static final String c;
   private static final long[] d;
   private static final Integer[] e;
   private static final long[] f;
   private static final Long[] g;
   private static final Object[] h = new Object[52];
   private static final String[] i = new String[52];

   public MioType0991(ItemEntity var1) {
      Function<Object, String> lambdaLocal3 = var0 -> (String)var0;
      Comparator var4 = Comparator.comparing(lambdaLocal3);
      this.m$$ggj2l2mb1BQIA4zr3KChstXmNbsnFkcFZY4pyaMP4w7TtvWyNpe3I3UlvpHB2DcoKTJTaEmsqO87JicsoNNEaYmqn0vZYbiDC = new TreeMap(var4.reversed());
      MinecraftClient var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
      RenderTickCounter var10000 = var5.getRenderTickCounter();
      boolean var7 = true;
      RenderTickCounter var6 = var10000;
      float var2 = var6.getTickProgress(var7);
      float var9 = var2;
      ItemEntity var8 = var1;
      Vec3d var10001 = ((Entity)var8).getLerpedPos(var9);
      long var10 = b(17266, 8906261250110090248L);
      double var10002 = Double.longBitsToDouble(var10);
      long var12 = b(29853, 2593482165537889252L);
      double var10003 = Double.longBitsToDouble(var12);
      long var14 = b(29853, 2593482165537889252L);
      double var21 = Double.longBitsToDouble(var14);
      double var19 = var10003;
      double var17 = var10002;
      Vec3d var16 = var10001;
      this.m$$AhJNL89WBLOF125G8k9wIssHRZE0argBgoaQIhMx6HwQPm0WuFFKZyMzi0X5hT8t3Y5dkX8gjZFcy2wFswhK6qK3K5jHefO4x = Box.of(var16, var17, var19, var21);
      float var24 = var2;
      ItemEntity var23 = var1;
      this.m$$UxdUyaUsJYq3M48XZixygIvlSfut5VR56gNHMa8t2hbX63F5gsiG9axOp8wheshqlkvowkrLgg9zBcvFyhnlmnqSycrZyRdoH = MioType0725.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         (Entity)var23, var24
      );
      ItemEntity var26 = var1;
      MioType0991 var25 = this;
      var25.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var26);
   }

   public Box m$$PCNPmoqMa8BcRkh1bg24pMgaUFIePQbHTEHfscwqkiJzUx1VB0dYlPIWI5Fbu0GcROBMoQ9AvOch08sSsmpvLJoN3Rs2d2lHB(int var1) {
      return this.m$$AhJNL89WBLOF125G8k9wIssHRZE0argBgoaQIhMx6HwQPm0WuFFKZyMzi0X5hT8t3Y5dkX8gjZFcy2wFswhK6qK3K5jHefO4x;
   }

   public Box m$$0ojlME1CGFntEbj52ZKjIGxm1QCQ9rSuSWDM9XKsJ1NbeW57R92erNjPdfPkXVlOT5NWeI33mu9eMNV8r8zvIsqCvGQjVbzxF(int var1) {
      return this.m$$UxdUyaUsJYq3M48XZixygIvlSfut5VR56gNHMa8t2hbX63F5gsiG9axOp8wheshqlkvowkrLgg9zBcvFyhnlmnqSycrZyRdoH;
   }

   public boolean m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(ItemEntity var1) {
      Box var10000 = this.m$$AhJNL89WBLOF125G8k9wIssHRZE0argBgoaQIhMx6HwQPm0WuFFKZyMzi0X5hT8t3Y5dkX8gjZFcy2wFswhK6qK3K5jHefO4x;
      ItemEntity var5 = var1;
      Box var7 = ((Entity)var5).getBoundingBox();
      Box var6 = var10000;
      if (var6.intersects(var7)) {
         MinecraftClient var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
         RenderTickCounter var38 = var8.getRenderTickCounter();
         boolean var10 = true;
         RenderTickCounter var9 = var38;
         float var2 = var9.getTickProgress(var10);
         ItemEntity var11 = var1;
         Text var12 = var11.getName();
         String var3 = var12.getString();
         Map var39 = this.m$$ggj2l2mb1BQIA4zr3KChstXmNbsnFkcFZY4pyaMP4w7TtvWyNpe3I3UlvpHB2DcoKTJTaEmsqO87JicsoNNEaYmqn0vZYbiDC;
         ItemEntity var13 = var1;
         ItemStack var14 = var13.getStack();
         int var15 = var14.getCount();
         Integer var10002 = var15;
         BiFunction<Integer, Integer, Integer> lambdaLocal19 = Integer::sum;
         Integer var18 = var10002;
         String var17 = var3;
         Map var16 = var39;
         var16.merge(var17, var18, lambdaLocal19);
         MioType0674 var10001 = MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td;
         String var21 = var3;
         Map var20 = this.m$$ggj2l2mb1BQIA4zr3KChstXmNbsnFkcFZY4pyaMP4w7TtvWyNpe3I3UlvpHB2DcoKTJTaEmsqO87JicsoNNEaYmqn0vZYbiDC;
         Integer var22 = (Integer)var20.get(var21);
         int var10003 = var22;
         int var25 = (
                  a(5884, 3192811851476701079L) >>> a(10786, 6236928336283874126L) & a(8950, 4021764163531914136L)
                     ^ protectionSeed & a(17406, 583261009703393951L)
               )
               << a(6207, 1066786060495061334L)
            | (
                  a(8839, 1921722527712852970L) >>> a(25514, 5727142766588295874L) & a(17406, 583261009703393951L)
                     ^ protectionSeed >>> a(20545, 2804787506088331563L) & a(17406, 583261009703393951L)
               )
               << a(23869, 6184310542831109214L)
            | (
                  a(8839, 1921722527712852970L) >>> a(31344, 2280174904812364575L) & a(17406, 583261009703393951L)
                     ^ protectionSeed >>> a(23869, 6184310542831109214L) & a(17406, 583261009703393951L)
               )
               << a(31344, 2280174904812364575L)
            | a(8839, 1921722527712852970L) & a(17406, 583261009703393951L) ^ protectionSeed >>> a(6207, 1066786060495061334L) & a(17406, 583261009703393951L);
         int var24 = var10003;
         String var23 = var3;
         float var41 = var10001.m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(
            m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var23, var24, var25)
         );
         float var27 = this.m$$uqmBwF8QmYad0P29g0smf0iJzi3HmbxVmke9BB105uwbrbHXAwrXdjcg7YwWtCizWcMVlJSWnd4Jde6sZb7enrKCDCxo8v2BO;
         float var26 = var41;
         this.m$$uqmBwF8QmYad0P29g0smf0iJzi3HmbxVmke9BB105uwbrbHXAwrXdjcg7YwWtCizWcMVlJSWnd4Jde6sZb7enrKCDCxo8v2BO = Math.max(var26, var27);
         ItemEntity var28 = var1;
         double var43 = ((Entity)var28).getX() - var1.lastX;
         ItemEntity var29 = var1;
         double var44 = ((Entity)var29).getY() - var1.lastY;
         ItemEntity var30 = var1;
         Vec3d var4 = new Vec3d(var43, var44, ((Entity)var30).getZ() - var1.lastZ);
         Vec3d var31 = var4;
         double var40 = var31.lengthSquared();
         long var32 = b(18261, 5132862077724157998L);
         if (var40 < Double.longBitsToDouble(var32)) {
            Box var42 = this.m$$UxdUyaUsJYq3M48XZixygIvlSfut5VR56gNHMa8t2hbX63F5gsiG9axOp8wheshqlkvowkrLgg9zBcvFyhnlmnqSycrZyRdoH;
            float var35 = var2;
            ItemEntity var34 = var1;
            Box var37 = MioType0725.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Entity)var34, var35);
            Box var36 = var42;
            this.m$$UxdUyaUsJYq3M48XZixygIvlSfut5VR56gNHMa8t2hbX63F5gsiG9axOp8wheshqlkvowkrLgg9zBcvFyhnlmnqSycrZyRdoH = var36.union(var37);
         }

         return true;
      } else {
         return false;
      }
   }

   public Map m$$oBn8p69wHXLwOmACH8DzcgcGrmOdy4JloQFYRIgjgwy9lAkzMrxhHSi94Q8xn5hKWBULolOnRglVMGI2MG18RMrhbyfbxBIq8(int var1) {
      return this.m$$ggj2l2mb1BQIA4zr3KChstXmNbsnFkcFZY4pyaMP4w7TtvWyNpe3I3UlvpHB2DcoKTJTaEmsqO87JicsoNNEaYmqn0vZYbiDC;
   }

   public float m$$afnHVKYeojhb9Z5afokJCCcs86hpV1N8Qh66fxNFLcUWew1j2hv7ExkwZLuJWL0jZKumzTOVZKsQH6r0GsjXF7bFSrNKnCSZS(int var1) {
      return this.m$$uqmBwF8QmYad0P29g0smf0iJzi3HmbxVmke9BB105uwbrbHXAwrXdjcg7YwWtCizWcMVlJSWnd4Jde6sZb7enrKCDCxo8v2BO;
   }

   public static String m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(String var0, int var1, int var2) {
      return var1 <= 1
         ? var0
         : new MioType1511()
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1)
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var0)
            .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(c);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
recoveredInitializationExit: {

      a();
      char[] var10003 = "c=\u0011l".toCharArray();
      int var10004 = var10003.length;
      int var16 = 0;
      byte var36 = 82;
      char[] var10002 = var10003;
      int var22 = var10004;
      if (var10004 <= 1) {
         var10003[var16] = (char)(var10003[var16] ^ 82 ^ switch (var16 % 7) {
            case 0 -> 48;
            case 1 -> 79;
            case 2 -> 59;
            case 3 -> 63;
            case 4 -> 92;
            case 5 -> 46;
            default -> 41;
         });
         var16++;
         byte var43 = 82;
      }

      while (var22 > var16) {
         var10002[var16] = (char)(var10002[var16] ^ var36 ^ switch (var16 % 7) {
            case 0 -> 48;
            case 1 -> 79;
            case 2 -> 59;
            case 3 -> 63;
            case 4 -> 92;
            case 5 -> 46;
            default -> 41;
         });
         var16++;
      }

      String var38 = new String(var10002).intern();
      int var24 = -1;
      c = var38;
      long var8 = 1188071577183297983L;
      long[] var14 = new long[11];
      int var11 = 0;
      String var12 = "\u00b0i\u00aeh\u00bb\u00d6\u00b8Q\u0081TI\u00cd_f\u00e8\u009c\u00ee\u0012\u00b0v\u001e\u009a \u00f1B\u00ef\u00a79\u00a1\u00ce\u00dbm\u00c6!\u00c4\u0018\u00be\u00a6B\u00a84a|$\u00d4\b\u009a\u00d8\u008a\u00d0\u009d\u00db\u00c7\u000b\f,\u00e8N\u00fe\u008e\u00f0{\u0012\u00e9\u00a1\u001f\u00c0\u0006;\u0099e\u00f1";
      int var13 = "\u00b0i\u00aeh\u00bb\u00d6\u00b8Q\u0081TI\u00cd_f\u00e8\u009c\u00ee\u0012\u00b0v\u001e\u009a \u00f1B\u00ef\u00a79\u00a1\u00ce\u00dbm\u00c6!\u00c4\u0018\u00be\u00a6B\u00a84a|$\u00d4\b\u009a\u00d8\u008a\u00d0\u009d\u00db\u00c7\u000b\f,\u00e8N\u00fe\u008e\u00f0{\u0012\u00e9\u00a1\u001f\u00c0\u0006;\u0099e\u00f1"
         .length();
      int var10 = 0;

      label54:
      while (true) {
         var24 = var10;
         var10 += 8;
         byte[] var15 = var12.substring(var24, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         long[] var10000 = var14;
         var24 = var11++;
         long var32 = (var15[0] & 255L) << 56
            | (var15[1] & 255L) << 48
            | (var15[2] & 255L) << 40
            | (var15[3] & 255L) << 32
            | (var15[4] & 255L) << 24
            | (var15[5] & 255L) << 16
            | (var15[6] & 255L) << 8
            | var15[7] & 255L;
         byte var39 = -1;

         while (true) {
            long var47 = var32 ^ var8;
            switch (var39) {
               case 0:
                  var10000[var24] = var47;
                  if (var10 >= var13) {
                     d = var14;
                     e = new Integer[11];
                     protectionSeed = a(10070, 4342980572265430580L);
                     long var0 = 8996302538127212267L;
                     long[] var6 = new long[4];
                     int var3 = 0;
                     String var4 = "7_\u00bc 0#^x\u001f0\u00af7\u009d6%\u000f";
                     int var5 = "7_\u00bc 0#^x\u001f0\u00af7\u009d6%\u000f".length();
                     int var2 = 0;

                     label44:
                     while (true) {
                        int var28 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var28, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        var10000 = var6;
                        var28 = var3++;
                        long var34 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var41 = -1;

                        while (true) {
                           long var49 = var34 ^ var0;
                           switch (var41) {
                              case 0:
                                 var10000[var28] = var49;
                                 if (var2 >= var5) {
                                    f = var6;
                                    g = new Long[4];
                                    long var17 = b(18639, 2372395761784481719L);
                                    protectionSeed = NativeRuntime.ZLpYYicgk5R51vHWL7QQolsm05Hozy0QH2hASyVX5wQAEaculJ6b4FeFoGrDrQgUTPsWX9BLmH7jrzf4KoUXNf1YSHcBOx1HxhDH(
                                       var17
                                    );
                                    break recoveredInitializationExit;
                                 }
                                 break;
                              default:
                                 var10000[var28] = var49;
                                 if (var2 < var5) {
                                    continue label44;
                                 }

                                 var4 = "GT,\u0015\u001c\u00a7\u0012\u00e3\u0004\u00f8\u00e9A\u00c9\u00caU\u00e8";
                                 var5 = "GT,\u0015\u001c\u00a7\u0012\u00e3\u0004\u00f8\u00e9A\u00c9\u00caU\u00e8".length();
                                 var2 = 0;
                           }

                           int var30 = var2;
                           var2 += 8;
                           var7 = var4.substring(var30, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var10000 = var6;
                           var28 = var3++;
                           var34 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var41 = 0;
                        }
                     }
                  }
                  break;
               default:
                  var10000[var24] = var47;
                  if (var10 < var13) {
                     continue label54;
                  }

                  var12 = "\u0084D<U\u0001\u00fc\u0099:g\u00f1\u00c2\u00bbK\u000b{\u00df";
                  var13 = "\u0084D<U\u0001\u00fc\u0099:g\u00f1\u00c2\u00bbK\u000b{\u00df".length();
                  var10 = 0;
            }

            int var27 = var10;
            var10 += 8;
            var15 = var12.substring(var27, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var10000 = var14;
            var24 = var11++;
            var32 = (var15[0] & 255L) << 56
               | (var15[1] & 255L) << 48
               | (var15[2] & 255L) << 40
               | (var15[3] & 255L) << 32
               | (var15[4] & 255L) << 24
               | (var15[5] & 255L) << 16
               | (var15[6] & 255L) << 8
               | var15[7] & 255L;
            var39 = 0;
         }
      }
   
}
}

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 6507;
      if (e[var3] == null) {
         e[var3] = (int)(d[var3] ^ var1);
      }

      return e[var3];
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 12152) & 32767;
      if (g[var3] == null) {
         g[var3] = f[var3] ^ var1;
      }

      return g[var3];
   }

   private static void a() {
      h[0] = ">kaQe?0b&Yb$}ck\u0018I\u0013$K*PGf\u001cc\n\u000f`\u0017<j\u001eZBheI+Wu\u0001!98H9>1}'jE\u0015\u001dh){N\u001f\u00119:VN\u001f\u000bJ(Vm\u0003 o\u001b{M\u0007\u0016y&\u0004A\u0019\u0002l$}Fgai'j:\t'^\u0005Pk6g[xq@5\u00077\nqM";
      h[1] = long.class;
      i[1] = "java/lang/Long";
      h[2] = int.class;
      i[2] = "java/lang/Integer";
      h[3] = "[*8CS\fU#\u007fKT\u0017\u0018\"2\n`Ze\u001dF\u001a^7c\nBkwP\u0005$'\u0016\u000bTq}GakZ\u0001\"Ehl-u(lo\b\"a~&o\u000f\u0017g6'~hP_!\u007f\u001bJ\u001b}\fwLp5e\u0001/Kb;B\u001fu_\b\u0007`\u0017%VT&s)Q]\rR\u0004\bxvq5s,xVm";
      h[4] = "5\u000e(\u0016A\u0003>\u00019Y<\u001b-\u00060\u0010";
      h[5] = "\u001fDH\u0000\u001c\\\u001fD_\\\u0010S\u0005\u000f_B\u0010F\u0002~\r\u001bE\u0007";
      h[6] = double.class;
      i[6] = "java/lang/Double";
      h[7] = "]}<(\u001d_Vr-gz]Cy-,A";
      h[8] = "VdM\u0014?SVdZH3\\L/ZV3IK^\n\u000bb";
      h[9] = "Po\u0002\u0000\u000b9Po\u0015\\\u00076J$\u0015B\u0007#MUO\u0019Qi";
      h[10] = "_&\u0015x1\u000fT)\u00047R\u0002A/";
      h[11] = float.class;
      i[11] = "java/lang/Float";
      h[12] = "^Y&unN@Q<:\rZD";
      h[13] = "\u0014{~\"\u0010d\u001ftomqj\u0014\u007fk7";
      h[14] = "C\u0014\u000bl\u00102C\u0014\u001c0\u001c=Y_\u001c.\u001c(^.MwKj";
      h[15] = "Sk2}\nR]buu\rI\u0010c843y\tLMF,Oqf-}\u0016Txvv!\u0005lVC-d\u0016DV>~^0Eo9ec\u001biGBO|/\u000fdf/A/NJGWZ\u000eDxoY^;ONw/H\u0002yymLV){Fl)H\tjg?Iq\bY]YNC!sM9z]\r";
      h[16] = "\u001aj\\:kf\u001ajKfgi\u0000!Kxg|\u0007P\u0019&?8";
      h[17] = "D:<\"\u001d`D:+~\u0011o^q+`\u0011zY\u0000z?H";
      h[18] = "do0\u001byNzg*T1N`m2\u00138U L/<\"Umz/\u00159";
      h[19] = "\u0015\"A-d\u0012\u0015\"Vqh\u001d\u000fiVoh\b\b\u0018\u000440B";
      h[20] = boolean.class;
      i[20] = "java/lang/Boolean";
      h[21] = "\u001cA\u0010R\u0004l\u001cA\u0007\u000e\bc\u0006\n\u0007\u0010\bv\u0001{VHZ";
      h[22] = "Q\u000b_[\f\u0006Z\u0004N\u0014f\u0005N\bE_";
      h[23] = "<O\"^qX\"G8\u0011\u001cB;^5M>Y9\\";
      h[24] = "/4\u0004XsT1<\u001e\u0017;T+6\u0006P2Ok\u0013\u0007W>U,:\u001c";
      h[25] = "\u000b\u0005']\u0000@T\u0011=]>U\u001dO&\u0002gp\r'm_X]@R/Rg_m\u00194`yA]!\u0010|Asz;\u0014~Qm@S\u000e~xp}\u001b4\u0006ot\t9ifOjP\u001f\u001bmW\n`\u001a\u0013d\u000frmXf[\u0006QT\u001fjADU\u000bY\u001a[yZm\u0012gYwllZ4DS\f},-?\u0005_UZ(S\u000eY@\u001fV\u0006B@U\u001dgF\u000f\u000eScoCNTOR/\u000e\u0000R1X9[\u0007N]S?NB0";
      h[26] = "VxVc2v\u0016pOfSl\u0000`]:?^W'\u0006dl\tQ,Gc-r\u0015c]9S";
      h[27] = ")e\u0015'#`nc\u0000*\u0012ary&%v}y\u0005A0bdj4\u0001},b\u0014";
      h[28] = ":\u0005+5\u0002\u000b}\u0003>83\u0015n\u0001;3t\u0005\u0007\\:.W\u00156\u001cw`Qk:\u0005+5\u0002\u000b}\u0003>83";
      h[29] = "2Y1ixEr\u00123n\u0001Eb^(2mw1\u001byk? 1B&d}Ks\u0013p+\u0001";
      h[30] = "H\u001f\u001dK\u0007/\u0017\u000b\u0007K9:^U\u0016X^#>!)[{\u0007\b$*w\u0003b+#\u0013@g.+\u0015\u0013hf0\u0018\u00150kGc\u001e3\r`s\u000f\t\u0019WxA4\u001d7\u0003ME!0\u0019\tP\u0004%4\u0005Q\u0012De\u000e!VvA\u0012\n\u0002Vf}$\u0018\u0005\tDW\u00156\u00101\u0013|\u000eOF\u0001RT1\u00034>)\u0002;\u0019G\rVB3\u0000BlD\u0004dK\u0017\u000f[\u00009\u0010y";
      h[31] = "3\u0006KG\\xz\u001aY\u001c;{n\rM\u0013;/h\u0006D\u0006\\c{\u0013E~\nur\u0011Z\u0019Ffg\u0010\"\u0015\\$|\u0013XE]uaw\u0013\u0015Jx{\u0010_\u0006_y\u0003";
      h[32] = "/)Q::Wx:\u000biC@.6Zg/r|{\u0006?C\u001c?:^~r\\rtX\u0000";
      h[33] = "\u0007g\u0007\u001e\u000fTVv@\u0014v\f\u0000g_\u001d\u001a>\\*\u0006z\u001c\u0015U\u007fFGM\u0004\u0012u?\u0010\nQ\tb\u0002A\u001b\u0016\u0003\u001b";
      h[34] = "4\u0014J\u00070et\u001cS\u0002Q\u007fb\fA^=M5K\u001a\u0003h\u001a3@[\u0007/aw\u000fA]Q";
      h[35] = "<]\u0007gdO|U\u001eb\u0005UjE\f>ig<\u0001]d=07\u0000U)x^?D\u0007\"\u0005]v\t\u0010f5Hc\tWY";
      h[36] = "k=nYU\u0014}8j!{:z\f\u0002@B\u0011a`\t\u001c\u0010\u0000B\u0002\u0017\u001ep'e9(D\u0011CB:!P\u0011'Bg3hr\u000f\\\rn^p7O48\\M<<7ooD0e\u0012)mS'm\u0000\u000fyR!Rl\u0019eL>=?)SGBA:\u000eqo\u0010;\f\baB4E-jaY\u001eN\u001dS[L\u0015dm=NB\u0015\u0002d/QM\u00003$b\u001fK~";
      h[37] = "+dXgL\u0004zu\u001fm5\\,d\u0000dYnz X?\u00059,iP\u007f\n\t9|P85\u0005qb^}NA>x\u0004\u0003\t\t;&\u001exMF!|`?\u0005C\u007ff\u001b{JY%\u0018\n\u007f\r]8%[nJWA";
      h[38] = "B\u0000LW\u0004\u001d\u0002\bURe\u0007\u0014\u0018G\u000e\t5C_\u001cPUbET]W\u001b\u0019\u0001\u001bG\re";
      h[39] = "W\u0018\\30\u000f\u0015I\n|L\u0001\u0004\u0004Re 3W@\f9sd\u0004E\t;\"\u0007\u001bAT`LTPAB\u007f\"\\\u0014\u0013I\u0002";
      h[40] = "|\u0010kF.><\u0018rCO$*\b`\u001f#\u0016yE0CO-$\u001f:\u0001=z7Eix";
      h[41] = "\u000eEw])v\u000f[w\u0014Rc\rIpV)t\f7s^8h\u001bXr@8!`";
      h[42] = "\u001c\u0012P3\\:N\u0015\u0016|%:JYks\u001cfST\u0005{X4X)[z\u001c/^GS>N$#\u0019RzU\"M\u0011\u0016(^_";
      h[43] = "m\u0017-aY\u0001$\u000b?:>\b0\u001aDiU\u0016;\u001e#%F\u0003:fu3O\u0001%\u00019 Z\u0000]";
      h[44] = "\u001ab.\u000f:\fZj7\n[\u0016Lz%V7$\u001c:z\u000e[\u001a\u001e?5\\b\rLd<1";
      h[45] = "\u0007=hY\u0006f\u0002,s\u001et9BlD %7<}~<\u0012=\u000e#q\u0000\u0015! \u0011A\u00058&2.$\r\tf\"\u000bA\u001c8:\u0016)`\u001f=\u0017\u0001\u0005a[\u0015 \u0013\u0012 \u001dM#\u0005\u0012)?\u0011\u0019%\u0011ZX/ Q=y?\u001e1)\u001bi9$\u00054%^\u000b\u0017\u000e\u0015\u0005\u007f9\b\u0007\u0000>c_K\u001a$!]`\u001e>P\"s\u0012\u0017;\u0017:\u0018PMe\u001e=vX\t7\u0015@r\u001cL8\u0017}#\r\u000b2n";
      h[46] = "d1)\\p6scrU\u001d``rKPgnka\u0010\u0017rk4p|\u001ct~q\u000e";
      h[47] = "!j\r(~\f t\ra\u0005\b(}\u001f0\u007f\u0002)wg9=Y#u\u000ehc\u0018~\u0018\t+o\u00124w\b5o[O";
      h[48] = "FG\u0000\u0007\bI\u0017VG\rq\u0011AGX\u0004\u001d#\u001d\n\u0004c\u001b\b\u0014_A^J\u0019SU8\u000eLO\u0015U[\u0011H\u0012N;";
      h[49] = "\n'9+(\u0019\u001f29l\u0017L\n*i0{~^n3h\u0017\u0015W,7)lQ\u00186mW";
      h[50] = "{bqy,?qe<;\u0011brf\"\tpzn\\*\u000fv{\u007fd Ckc~f}-~m~\u0000qsk8k{5<qb\u0015";
      h[51] = "Nof\u0000DW\u000eg\u007f\u0005%M\u0018wmYI\u007fH;7\u000f%B\t3iG\u0018\u0013\u0018tc>";
   }
}
