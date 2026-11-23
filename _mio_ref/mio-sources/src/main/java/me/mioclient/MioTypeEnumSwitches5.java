package me.mioclient;

import net.minecraft.entity.EquipmentSlot;

class MioTypeEnumSwitches5 {
   static final int[] m$$9N13suhgufr7RODTgVEFrvMDnOrak2sg5owfeXMrc37KkcgPQLkldJKgCOtb2i6fk1f9GTKX0LR2FmASz6BXnToabi2qZbnKz;
   private static int protectionSeed;
   private static final Object[] a = new Object[9];
   private static final String[] b = new String[9];

   static {
recoveredInitializationExit: {

      a();
      long var9 = 7604941842429090014L;
      long[] var8 = new long[12];
      int var12 = 0;
      String var13 = "\u0013X\u00bd\u00fd\u001app\u00d8\u00b9\u0084\r\u0007\u0003\u00d7; \u00d7%\u000f\u00dd\u001f}z4O\u00ea\u00ce\u00b9\u001app\u00df\u00ba\u00ad\u008ce\u001f}z/\u0013\u00fb\u00ef\u00bf\u001f}\u0098\u00ce=\u00b5\u00f8\u00c0\u001f}g!\u00da]5\u00cc\u001app\u00dfPNS\u00e6\u001fz\u00a3\u00fb\u00d7\u00ce\u00f3%\u001f}\u0098\u00ce";
      int var14 = "\u0013X\u00bd\u00fd\u001app\u00d8\u00b9\u0084\r\u0007\u0003\u00d7; \u00d7%\u000f\u00dd\u001f}z4O\u00ea\u00ce\u00b9\u001app\u00df\u00ba\u00ad\u008ce\u001f}z/\u0013\u00fb\u00ef\u00bf\u001f}\u0098\u00ce=\u00b5\u00f8\u00c0\u001f}g!\u00da]5\u00cc\u001app\u00dfPNS\u00e6\u001fz\u00a3\u00fb\u00d7\u00ce\u00f3%\u001f}\u0098\u00ce"
         .length();
      int var11 = 0;

      label90:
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
            long var49 = var10002 ^ var9;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var49;
                  if (var11 >= var14) {
                     protectionSeed = (int)var8[8];
                     long var1 = 741325414229005958L;
                     long[] var0 = new long[5];
                     int var4 = 0;
                     String var5 = "6i\u0019\u00ef5\u00d2\u00ebp\nI\u00b7\u0089Z\u0016;\u008d\nI\u00b7\u0089Z\u0016;\u008d";
                     int var6 = "6i\u0019\u00ef5\u00d2\u00ebp\nI\u00b7\u0089Z\u0016;\u008d\nI\u00b7\u0089Z\u0016;\u008d".length();
                     int var3 = 0;

                     label80:
                     while (true) {
                        int var40 = var3;
                        var3 += 8;
                        byte[] var7 = var5.substring(var40, var3).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        var10000 = var0;
                        var40 = var4++;
                        var10002 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        var10003 = -1;

                        while (true) {
                           var49 = var10002 ^ var1;
                           switch (var10003) {
                              case 0:
                                 var10000[var40] = var49;
                                 if (var3 >= var6) {
                                    long var17 = var0[0];
                                    protectionSeed = NativeRuntime.ZLpYYicgk5R51vHWL7QQolsm05Hozy0QH2hASyVX5wQAEaculJ6b4FeFoGrDrQgUTPsWX9BLmH7jrzf4KoUXNf1YSHcBOx1HxhDH(
                                       var17
                                    );
                                    m$$9N13suhgufr7RODTgVEFrvMDnOrak2sg5owfeXMrc37KkcgPQLkldJKgCOtb2i6fk1f9GTKX0LR2FmASz6BXnToabi2qZbnKz = new int[EquipmentSlot.values().length];

                                    try {
                                       EquipmentSlot var19 = EquipmentSlot.MAINHAND;
                                       m$$9N13suhgufr7RODTgVEFrvMDnOrak2sg5owfeXMrc37KkcgPQLkldJKgCOtb2i6fk1f9GTKX0LR2FmASz6BXnToabi2qZbnKz[((Enum)var19)
                                          .ordinal()] = 1;
                                    } catch (NoSuchFieldError var34) {
                                    }

                                    try {
                                       EquipmentSlot var20 = EquipmentSlot.OFFHAND;
                                       m$$9N13suhgufr7RODTgVEFrvMDnOrak2sg5owfeXMrc37KkcgPQLkldJKgCOtb2i6fk1f9GTKX0LR2FmASz6BXnToabi2qZbnKz[((Enum)var20)
                                          .ordinal()] = ((int)var8[4] ^ protectionSeed & (int)var8[10]) - (protectionSeed >> (int)var8[5] & (int)var8[6]);
                                    } catch (NoSuchFieldError var33) {
                                    }

                                    try {
                                       EquipmentSlot var21 = EquipmentSlot.SADDLE;
                                       m$$9N13suhgufr7RODTgVEFrvMDnOrak2sg5owfeXMrc37KkcgPQLkldJKgCOtb2i6fk1f9GTKX0LR2FmASz6BXnToabi2qZbnKz[((Enum)var21)
                                          .ordinal()] = ((int)var8[3] >>> (int)var8[9] & (int)var8[6] ^ protectionSeed >>> (int)var8[9] & (int)var8[6])
                                             << (int)var8[9]
                                          | ((int)var8[7] & (int)var8[6]) - (protectionSeed & (int)var8[6]) & (int)var8[6];
                                    } catch (NoSuchFieldError var32) {
                                    }

                                    try {
                                       EquipmentSlot var22 = EquipmentSlot.BODY;
                                       m$$9N13suhgufr7RODTgVEFrvMDnOrak2sg5owfeXMrc37KkcgPQLkldJKgCOtb2i6fk1f9GTKX0LR2FmASz6BXnToabi2qZbnKz[((Enum)var22)
                                          .ordinal()] = (
                                                (int)(var0[1] - (protectionSeed & (int)var8[6]))
                                                   ^ protectionSeed >>> (int)var8[9] & (int)var8[6] & (int)var8[6]
                                             )
                                             << (int)var8[9]
                                          | (int)(var0[4] - (protectionSeed >>> (int)var8[9] & (int)var8[6])) ^ protectionSeed & (int)var8[6] & (int)var8[6];
                                    } catch (NoSuchFieldError var31) {
                                    }

                                    try {
                                       EquipmentSlot var23 = EquipmentSlot.FEET;
                                       m$$9N13suhgufr7RODTgVEFrvMDnOrak2sg5owfeXMrc37KkcgPQLkldJKgCOtb2i6fk1f9GTKX0LR2FmASz6BXnToabi2qZbnKz[((Enum)var23)
                                          .ordinal()] = (int)var8[1] ^ protectionSeed << 2 ^ protectionSeed >>> 1 ^ protectionSeed << 1;
                                    } catch (NoSuchFieldError var30) {
                                    }

                                    try {
                                       EquipmentSlot var24 = EquipmentSlot.LEGS;
                                       m$$9N13suhgufr7RODTgVEFrvMDnOrak2sg5owfeXMrc37KkcgPQLkldJKgCOtb2i6fk1f9GTKX0LR2FmASz6BXnToabi2qZbnKz[((Enum)var24)
                                          .ordinal()] = (
                                                (int)(var0[2] - (protectionSeed >>> (int)var8[9] & (int)var8[6]) - (protectionSeed & (int)var8[6]))
                                                   & (int)var8[6]
                                             )
                                             << (int)var8[9]
                                          | (int)(var0[3] - (protectionSeed >>> (int)var8[9] & (int)var8[6]) + (protectionSeed & (int)var8[6])) & (int)var8[6];
                                    } catch (NoSuchFieldError var29) {
                                    }

                                    try {
                                       EquipmentSlot var25 = EquipmentSlot.CHEST;
                                       m$$9N13suhgufr7RODTgVEFrvMDnOrak2sg5owfeXMrc37KkcgPQLkldJKgCOtb2i6fk1f9GTKX0LR2FmASz6BXnToabi2qZbnKz[((Enum)var25)
                                          .ordinal()] = ((int)var8[2] ^ protectionSeed & (int)var8[6]) - (protectionSeed >> (int)var8[9] & (int)var8[6]);
                                    } catch (NoSuchFieldError var28) {
                                    }

                                    try {
                                       EquipmentSlot var26 = EquipmentSlot.HEAD;
                                       m$$9N13suhgufr7RODTgVEFrvMDnOrak2sg5owfeXMrc37KkcgPQLkldJKgCOtb2i6fk1f9GTKX0LR2FmASz6BXnToabi2qZbnKz[((Enum)var26)
                                          .ordinal()] = ((int)var8[11] >>> (int)var8[9] & (int)var8[6] ^ protectionSeed >>> (int)var8[9] & (int)var8[6])
                                             << (int)var8[9]
                                          | ((int)var8[0] & (int)var8[6]) - (protectionSeed & (int)var8[6]) & (int)var8[6];
                                    } catch (NoSuchFieldError var27) {
                                    }

                                    break recoveredInitializationExit;
                                 }
                                 break;
                              default:
                                 var10000[var40] = var49;
                                 if (var3 < var6) {
                                    continue label80;
                                 }

                                 var5 = "\u00f5\u00b6Hv\u00a5\u00e9\u00cb\u0093\nI\u00b7\u0089Z\u0016;\u0081";
                                 var6 = "\u00f5\u00b6Hv\u00a5\u00e9\u00cb\u0093\nI\u00b7\u0089Z\u0016;\u0081".length();
                                 var3 = 0;
                           }

                           int var42 = var3;
                           var3 += 8;
                           var7 = var5.substring(var42, var3).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var10000 = var0;
                           var40 = var4++;
                           var10002 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var10003 = 0;
                        }
                     }
                  }
                  break;
               default:
                  var10000[var10001] = var49;
                  if (var11 < var14) {
                     continue label90;
                  }

                  var13 = "\u0086\u00b7{\u00e7\u001f}g!3\u00f3\u001f\u0012\u001app\u00d8";
                  var14 = "\u0086\u00b7{\u00e7\u001f}g!3\u00f3\u001f\u0012\u001app\u00d8".length();
                  var11 = 0;
            }

            int var39 = var11;
            var11 += 8;
            var15 = var13.substring(var39, var11).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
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
      a[0] = "\u0000[@\u0018@'\u0000[WDL(\u001a\u0010WZL=\u001da\u0005\u0005\u001dz";
      a[1] = int.class;
      b[1] = "java/lang/Integer";
      a[2] = "YZ]\u0003\u0002$WS\u001a\u000b\u0005?\u001aRWJ.\bCz\u0016\u0002 }{R6]\u0007\f[[\"\b%s\u0002x\u0017\u0005\u0012\u001aF\b\u0004\u001a^%VL\u001b8\"\u000ezY\u0015))\u0004v\b\u0006\u0004)\u0004l{\u0014\u0004\n\u0018G^')*\u001cqH\u001aV&\u0002e]\u0018/!|\u0006X\u001b8]\u0012@o9\u0002\f-\u0000jD#'.`\u00066#*";
      a[3] = long.class;
      b[3] = "java/lang/Long";
      a[4] = "7\u0002\r6%*\u0001'\r62v\r(\u0017}2h\r=\u0010\f`7\\zX";
      a[5] = "n`\u00027\u0007Teo\u0013xfZnd\u0017\"";
      a[6] = "Q\\^\u0006.K\u0015K\\g#P\u0001F\u0006\u000e *\u0012E\u0007\f>U\rD\u0002g";
      a[7] = "25#l\u001f!v\"!\r\u000b)j3pvuzq,-w\u0007/v5`\r";
      a[8] = "z*\u001cNEC%2C\u0010$h\u00075(yEQ,.Dr\u0019\u0003=\r&l\u001bc\u001a*\u001dSA\u0002~\r\u001eZU\u0002\u001a\rCHma2\u0013)\u0015[c\n\u0000\u0010CY^\u0001s\u0013\u0014jW\r*6Rh@\u001a\"$t|A\u001c\u001dHb`_\u0003r\u001bRVT\u007f\u000e\u001eut|-t(sdQ\t\n\t\u0011dJ#\u00019(\u001eZ)&\u0004QCG;2yWF](7\u0006HGXC";
   }
}
