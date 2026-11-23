package me.mioclient;

import net.minecraft.entity.attribute.EntityAttributeModifier.Operation;

class MioTypeEnumSwitches3 {
   static final int[] m$$woDIb0GNpI7rIq3N0StpX866FrMDkc5TF9zoMVRZzp75mRBmWz3Cr1vceTQ3A14Hdcs2Ss9z3Tv5k4toUrtVe1Fg4KeZFjuDh;
   private static int protectionSeed;
   private static final Object[] a = new Object[9];
   private static final String[] b = new String[9];

   static {
recoveredInitializationExit: {

      a();
      long var9 = 4367147348709723322L;
      long[] var8 = new long[10];
      int var12 = 0;
      String var13 = "\u00cd\u009a6J!\u00a1\u00cc\u00aa\u00f1pqq!\u00a13EVR\u00b7\f!\u00a1\u00cc\u00aa\u0081\u0080\u001dD!\u00a1\u00cc\u00a5\u00f2\u00ef]x-\u0016\u001a\u00eb\u00fbb\u009d;!\u00afL3w\u00a5{\u001b-\u0016\u001a\u00eb`\u00aeT9!\u00a1\u00cc\u009a";
      int var14 = "\u00cd\u009a6J!\u00a1\u00cc\u00aa\u00f1pqq!\u00a13EVR\u00b7\f!\u00a1\u00cc\u00aa\u0081\u0080\u001dD!\u00a1\u00cc\u00a5\u00f2\u00ef]x-\u0016\u001a\u00eb\u00fbb\u009d;!\u00afL3w\u00a5{\u001b-\u0016\u001a\u00eb`\u00aeT9!\u00a1\u00cc\u009a"
         .length();
      int var11 = 0;

      label52:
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
            long var33 = var10002 ^ var9;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var33;
                  if (var11 >= var14) {
                     protectionSeed = (int)var8[5];
                     long var1 = 2620334152422621081L;
                     long[] var0 = new long[3];
                     int var4 = 0;
                     String var5 = "s\u00b8\f\u00ec\u0096\u0099\u00ea\u00c0$]L\u0007K\u00f9s6$]L\u0007K\u00f9\u00a9\u00c8";
                     int var6 = "s\u00b8\f\u00ec\u0096\u0099\u00ea\u00c0$]L\u0007K\u00f9s6$]L\u0007K\u00f9\u00a9\u00c8".length();
                     int var3 = 0;

                     do {
                        int var28 = var3;
                        var3 += 8;
                        byte[] var7 = var5.substring(var28, var3).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        var28 = var4++;
                        var33 = (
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
                        var0[var28] = var33;
                     } while (var3 < var6);

                     long var17 = var0[0];
                     protectionSeed = NativeRuntime.ZLpYYicgk5R51vHWL7QQolsm05Hozy0QH2hASyVX5wQAEaculJ6b4FeFoGrDrQgUTPsWX9BLmH7jrzf4KoUXNf1YSHcBOx1HxhDH(var17);
                     m$$woDIb0GNpI7rIq3N0StpX866FrMDkc5TF9zoMVRZzp75mRBmWz3Cr1vceTQ3A14Hdcs2Ss9z3Tv5k4toUrtVe1Fg4KeZFjuDh = new int[Operation.values().length];

                     try {
                        Operation var19 = Operation.ADD_VALUE;
                        m$$woDIb0GNpI7rIq3N0StpX866FrMDkc5TF9zoMVRZzp75mRBmWz3Cr1vceTQ3A14Hdcs2Ss9z3Tv5k4toUrtVe1Fg4KeZFjuDh[((Enum)var19).ordinal()] = 1;
                     } catch (NoSuchFieldError var24) {
                     }

                     try {
                        Operation var20 = Operation.ADD_MULTIPLIED_BASE;
                        m$$woDIb0GNpI7rIq3N0StpX866FrMDkc5TF9zoMVRZzp75mRBmWz3Cr1vceTQ3A14Hdcs2Ss9z3Tv5k4toUrtVe1Fg4KeZFjuDh[((Enum)var20).ordinal()] = (
                                 (int)(var0[2] - (protectionSeed & (int)var8[9])) & (int)var8[1]
                              )
                              << (int)var8[0]
                           | (int)((protectionSeed >>> (int)var8[2] & (int)var8[1]) - var0[1]) & (int)var8[1];
                     } catch (NoSuchFieldError var23) {
                     }

                     try {
                        Operation var21 = Operation.ADD_MULTIPLIED_TOTAL;
                        m$$woDIb0GNpI7rIq3N0StpX866FrMDkc5TF9zoMVRZzp75mRBmWz3Cr1vceTQ3A14Hdcs2Ss9z3Tv5k4toUrtVe1Fg4KeZFjuDh[((Enum)var21).ordinal()] = (
                                 (int)var8[6] ^ protectionSeed
                              )
                              >>> (protectionSeed & (int)var8[3])
                           | ((int)var8[4] ^ protectionSeed) << (int)var8[7] - (protectionSeed & (int)var8[8]);
                     } catch (NoSuchFieldError var22) {
                     }

                     break recoveredInitializationExit;
                  }
                  break;
               default:
                  var10000[var10001] = var33;
                  if (var11 < var14) {
                     continue label52;
                  }

                  var13 = "\u00a6}}\u0018!\u00a1\u00cc\u00a5\"q\u0086\u001b!\u00a13E";
                  var14 = "\u00a6}}\u0018!\u00a1\u00cc\u00a5\"q\u0086\u001b!\u00a13E".length();
                  var11 = 0;
            }

            int var27 = var11;
            var11 += 8;
            var15 = var13.substring(var27, var11).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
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
      a[0] = "jg\u001aLLYdn]DKB)o\u0010\u0005`upGQMn\u0000Hoq\u0012IqhfeGk\u000e1EPJ\\gu5CU\u0010Xeq\\wlsIdRfgyE5AKgy_FSKDetc`fdaBu]\u0019h\u007fV`_`o\u00015e\\w\u0013osR~MBP3W\u0003liSS;qld";
      a[1] = long.class;
      b[1] = "java/lang/Long";
      a[2] = int.class;
      b[2] = "java/lang/Integer";
      a[3] = "-}E\u0011/\u0003-}RM#\f76RS#\u00190G\u0000\fpXg{]^1\u0019\u001c)\u0002\rq";
      a[4] = ">6\u00019fc\b\u0013\u00019q?\u0004\u001c\u001brq!\u0004\t\u001c\u0003#~WHK?~,\u0016\t0m!\u007fVA";
      a[5] = "\u0019g\u0004$_ \u0012h\u0015k>.\u0019c\u00111";
      a[6] = "VPm}6oT\\o-Dz\u0016[3'-yl\u000e1!x-\u001cN #!\u001d";
      a[7] = "Er\u0005\u0012/\u000bG~\u0007B]\u0007\u0016qGC&yD.HH-\u001a\u001fo\u000bP]";
      a[8] = "$Vz(pK\u007f[:QPn<g\u001a0iE'\u000b\u0011l;T\u0004i\u000fn[s#R04:\u0017\u0004Q9 :s\u0004\f+\u0018Y[\u001afv.[c\t_ ,fhz\\w\u001fod#y1\u001dxs+k\u0017\tyu\u0014\u0007\u0001\u0015gj{T1#l\u0016\u0007Q\u0016\u0001DD}g\u0010\u0011i`\u0003Fr\u0011rJ\bvKh>S#\u000e!:=\u001056r2b\u0016tF2#`OD";
   }
}
