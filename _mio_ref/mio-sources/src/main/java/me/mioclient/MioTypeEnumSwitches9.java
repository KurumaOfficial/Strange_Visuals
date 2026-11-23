package me.mioclient;

import net.minecraft.util.math.Direction;

class MioTypeEnumSwitches9 {
   static final int[] m$$5t8QqKuDRwG8eS9s4ksqX1rYO6AfJMuVLL7qgYKWnWvP2ThFtVKauyrrvcBP6lY6tDdSC0f4JLVrlAWPY8hWRg19n0nB23EdZ;
   private static int protectionSeed;
   private static final Object[] a = new Object[9];
   private static final String[] b = new String[9];

   static {
recoveredInitializationExit: {

      a();
      long var9 = 5559878066436321136L;
      long[] var8 = new long[10];
      int var12 = 0;
      String var13 = "H\u00985\u00105x\u00d0\u008fHw\u00060'\u009a\u009dz\u00e35\u000f\u00e5\u00fb\u0097\u00f59&\u00f5f:\u00d8l/`\u00ac\u00fe\u00cfB\u00d8l/`-\u00e5D\u00b25x\u00d0\u008f\u00fd\u008d\u00cc\u008e\u00fb\u0097\u00f59\u00c6\u00c2&\u009f\u00d8l/m";
      int var14 = "H\u00985\u00105x\u00d0\u008fHw\u00060'\u009a\u009dz\u00e35\u000f\u00e5\u00fb\u0097\u00f59&\u00f5f:\u00d8l/`\u00ac\u00fe\u00cfB\u00d8l/`-\u00e5D\u00b25x\u00d0\u008f\u00fd\u008d\u00cc\u008e\u00fb\u0097\u00f59\u00c6\u00c2&\u009f\u00d8l/m"
         .length();
      int var11 = 0;

      label58:
      while (true) {
         int var10001 = var11;
         var11 += 8;
         byte[] var15 = var13.substring(var10001, var11).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         long[] var10000 = var8;
         var10001 = var12++;
         long var10002 = (var15[0] & 255L) << 56
            | (var15[1] & 255L) << 48
            | (var15[2] & 255L) << 40
            | (var15[3] & 255L) << 32
            | (var15[4] & 255L) << 24
            | (var15[5] & 255L) << 16
            | (var15[6] & 255L) << 8
            | var15[7] & 255L;
         byte var10003 = -1;

         while (true) {
            long var35 = var10002 ^ var9;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var35;
                  if (var11 >= var14) {
                     protectionSeed = (int)var8[1];
                     long var1 = 984362497229613349L;
                     long[] var0 = new long[3];
                     int var4 = 0;
                     String var5 = "#>;T\u00ba\u00c2\u00c6w\r\u00a9(y\u00d1\u0096\u0086\u00b7\r\u00a9(y\u00d1\u0096\u00cfh";
                     int var6 = "#>;T\u00ba\u00c2\u00c6w\r\u00a9(y\u00d1\u0096\u0086\u00b7\r\u00a9(y\u00d1\u0096\u00cfh".length();
                     int var3 = 0;

                     do {
                        int var30 = var3;
                        var3 += 8;
                        byte[] var7 = var5.substring(var30, var3).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        var30 = var4++;
                        var35 = (
                              (var7[0] & 255L) << 56
                                 | (var7[1] & 255L) << 48
                                 | (var7[2] & 255L) << 40
                                 | (var7[3] & 255L) << 32
                                 | (var7[4] & 255L) << 24
                                 | (var7[5] & 255L) << 16
                                 | (var7[6] & 255L) << 8
                                 | var7[7] & 255L
                           )
                           ^ var1;
                        var10003 = -1;
                        var0[var30] = var35;
                     } while (var3 < var6);

                     long var17 = var0[0];
                     protectionSeed = NativeRuntime.ZLpYYicgk5R51vHWL7QQolsm05Hozy0QH2hASyVX5wQAEaculJ6b4FeFoGrDrQgUTPsWX9BLmH7jrzf4KoUXNf1YSHcBOx1HxhDH(var17);
                     m$$5t8QqKuDRwG8eS9s4ksqX1rYO6AfJMuVLL7qgYKWnWvP2ThFtVKauyrrvcBP6lY6tDdSC0f4JLVrlAWPY8hWRg19n0nB23EdZ = new int[Direction.values().length];

                     try {
                        Direction var19 = Direction.NORTH;
                        m$$5t8QqKuDRwG8eS9s4ksqX1rYO6AfJMuVLL7qgYKWnWvP2ThFtVKauyrrvcBP6lY6tDdSC0f4JLVrlAWPY8hWRg19n0nB23EdZ[((Enum)var19).ordinal()] = 1;
                     } catch (NoSuchFieldError var26) {
                     }

                     try {
                        Direction var20 = Direction.SOUTH;
                        m$$5t8QqKuDRwG8eS9s4ksqX1rYO6AfJMuVLL7qgYKWnWvP2ThFtVKauyrrvcBP6lY6tDdSC0f4JLVrlAWPY8hWRg19n0nB23EdZ[((Enum)var20).ordinal()] = (
                              ((int)var8[2] ^ protectionSeed ^ protectionSeed << 1) >>> 3
                                 | ((int)var8[6] ^ protectionSeed ^ protectionSeed << 1) << (int)var8[7]
                           )
                           ^ protectionSeed
                           ^ protectionSeed >>> 1;
                     } catch (NoSuchFieldError var25) {
                     }

                     try {
                        Direction var21 = Direction.EAST;
                        m$$5t8QqKuDRwG8eS9s4ksqX1rYO6AfJMuVLL7qgYKWnWvP2ThFtVKauyrrvcBP6lY6tDdSC0f4JLVrlAWPY8hWRg19n0nB23EdZ[((Enum)var21).ordinal()] = (
                                 (int)(var0[1] - (protectionSeed >>> (int)var8[3] & (int)var8[8]) - (protectionSeed & (int)var8[9])) & (int)var8[9]
                              )
                              << (int)var8[4]
                           | (int)(var0[2] - (protectionSeed >>> (int)var8[4] & (int)var8[9]) + (protectionSeed & (int)var8[9])) & (int)var8[9];
                     } catch (NoSuchFieldError var24) {
                     }

                     try {
                        Direction var22 = Direction.WEST;
                        m$$5t8QqKuDRwG8eS9s4ksqX1rYO6AfJMuVLL7qgYKWnWvP2ThFtVKauyrrvcBP6lY6tDdSC0f4JLVrlAWPY8hWRg19n0nB23EdZ[((Enum)var22).ordinal()] = (
                              ~(
                                    (((int)var8[0] & (int)var8[9]) << (int)var8[4] | (int)var8[5] >>> (int)var8[4] & (int)var8[9])
                                       - (~protectionSeed & (int)var8[9])
                                 )
                                 ^ protectionSeed >>> (int)var8[4] & (int)var8[9]
                           )
                           - (protectionSeed & (int)var8[9]);
                     } catch (NoSuchFieldError var23) {
                     }

                     break recoveredInitializationExit;
                  }
                  break;
               default:
                  var10000[var10001] = var35;
                  if (var11 < var14) {
                     continue label58;
                  }

                  var13 = "\u00d6\u00b4o\u0006\u00d8l\u00d0\u008f=\u00a9\u00da.\u00d8l\u00d0\u008f";
                  var14 = "\u00d6\u00b4o\u0006\u00d8l\u00d0\u008f=\u00a9\u00da.\u00d8l\u00d0\u008f".length();
                  var11 = 0;
            }

            int var29 = var11;
            var11 += 8;
            var15 = var13.substring(var29, var11).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var10000 = var8;
            var10001 = var12++;
            var10002 = (var15[0] & 255L) << 56
               | (var15[1] & 255L) << 48
               | (var15[2] & 255L) << 40
               | (var15[3] & 255L) << 32
               | (var15[4] & 255L) << 24
               | (var15[5] & 255L) << 16
               | (var15[6] & 255L) << 8
               | var15[7] & 255L;
            var10003 = 0;
         }
      }
   
}
}

   private static void a() {
      a[0] = "?\u001dTbT]?\u001dC>XR%VC XG\"'\u0012\u007f\f\u0004";
      a[1] = int.class;
      b[1] = "java/lang/Integer";
      a[2] = "\u0013\u0001\u001a\u0019Z\f\u001d\b]\u0011]\u0017P\t\u0010Pv \t!Q\u0018xU1\tqG_$\u0011\u0000e\u0012}[H#P\u001fJ2\fSC\u0000\u0006\r\u001c\u0017\\\"z&0\u0002R3q,<SA\u001eq,& S\u001eR0\r\u0005`3r4;\u0013]L~*/\u0006_5yTL\u0003\\\"\u0005:\n4~\u0018T\u0005J1\u00039\u007f\u0006*]q9r";
      a[3] = long.class;
      b[3] = "java/lang/Long";
      a[4] = "^*\"VL(h\u000f\"V[td\u00008\u001d[jd\u0015?l\n50Vw";
      a[5] = "ds|t}*o|m;\u001c$dwia";
      a[6] = "m4\u001f_\u0001Cf{AcO\u00112v\u0012\u00181C<5\u0011\u0012M\u0015,4\u0012c";
      a[7] = " =z\u000e\u000eW+r$2Y\u0016wc|[Zl\"nxKD\u0014ane]>";
      a[8] = " s\u001422 k-\t>T\u000f]j!\u000156vqM\nidgR/\u0014k\u0004@u\u0014+1e$R\u0017\"%e@RJ0\u001d\u0006hL m+\u0004P_\u0019;)9[,\u001al\u001a0Wu?*\u0018'@}-\f\f&FBA\u001a\u00108Y-\u0012*&3%Q\u0017\r\u0004\u001bw+!\u000b\u00146SU\u0000i\u0014-y^0Pn'uu\u0013.jm~#pi8?`h\b*8\"v\u0012";
   }
}
