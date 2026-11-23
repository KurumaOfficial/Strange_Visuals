package me.mioclient;

import net.minecraft.entity.attribute.EntityAttributeModifier.Operation;

class MioTypeEnumSwitches14 {
   static final int[] m$$y51CWUTIXBao1QHPJsdnS6lLQb2ROvA1SOfCEXxWdvNCEPNDOQmPLNEZdwYwLBMvLUvhTMfo6kbgFGDrydB2gG816vpYmN2EQ;
   private static int protectionSeed;
   private static final Object[] a = new Object[9];
   private static final String[] b = new String[9];

   static {
recoveredInitializationExit: {

      a();
      long var5 = 2420627737314468860L;
      long[] var4 = new long[10];
      int var8 = 0;
      String var9 = "\u0003\u00c6\u001a\u00fe \u0016#\u00ec|\u00e6g\u001c \u0016\u00a8\u008a]\u00c0\u0002\u000b \u0016\u00dc\u0003\u0090C2%\u00df\u00e4\u0012\u00aa\u00dcd\u001ck \u0016#\u00e3\u00e1\u00cb\u0011W \u0016#\u00e3W\rm\u00c3 \u0016\u00dc\u0003\b<\u00a9\t\u0095$\u001d\u00af";
      int var10 = "\u0003\u00c6\u001a\u00fe \u0016#\u00ec|\u00e6g\u001c \u0016\u00a8\u008a]\u00c0\u0002\u000b \u0016\u00dc\u0003\u0090C2%\u00df\u00e4\u0012\u00aa\u00dcd\u001ck \u0016#\u00e3\u00e1\u00cb\u0011W \u0016#\u00e3W\rm\u00c3 \u0016\u00dc\u0003\b<\u00a9\t\u0095$\u001d\u00af"
         .length();
      byte var7 = 0;

      label45:
      while (true) {
         int var10001 = var7;
         var7 += 8;
         byte[] var11 = var9.substring(var10001, var7).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         long[] var10000 = var4;
         var10001 = var8++;
         long var10002 = (var11[0] & 255L) << 56
            | (var11[1] & 255L) << 48
            | (var11[2] & 255L) << 40
            | (var11[3] & 255L) << 32
            | (var11[4] & 255L) << 24
            | (var11[5] & 255L) << 16
            | (var11[6] & 255L) << 8
            | var11[7] & 255L;
         byte var10003 = -1;

         while (true) {
            long var28 = var10002 ^ var5;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var28;
                  if (var7 >= var10) {
                     protectionSeed = (int)var4[3];
                     long var2 = 2965903886615693692L;
                     long var24 = 3272722037705467760L;
                     byte var25 = -1;
                     long var0 = 306819288372293132L;
                     protectionSeed = -1256047021;
                     m$$y51CWUTIXBao1QHPJsdnS6lLQb2ROvA1SOfCEXxWdvNCEPNDOQmPLNEZdwYwLBMvLUvhTMfo6kbgFGDrydB2gG816vpYmN2EQ = new int[Operation.values().length];

                     try {
                        Operation var15 = Operation.ADD_VALUE;
                        m$$y51CWUTIXBao1QHPJsdnS6lLQb2ROvA1SOfCEXxWdvNCEPNDOQmPLNEZdwYwLBMvLUvhTMfo6kbgFGDrydB2gG816vpYmN2EQ[((Enum)var15).ordinal()] = 1;
                     } catch (NoSuchFieldError var20) {
                     }

                     try {
                        Operation var16 = Operation.ADD_MULTIPLIED_BASE;
                        m$$y51CWUTIXBao1QHPJsdnS6lLQb2ROvA1SOfCEXxWdvNCEPNDOQmPLNEZdwYwLBMvLUvhTMfo6kbgFGDrydB2gG816vpYmN2EQ[((Enum)var16).ordinal()] = (
                                 (int)var4[7] ^ protectionSeed
                              )
                              >>> (protectionSeed & (int)var4[4])
                           | ((int)var4[8] ^ protectionSeed) << (int)var4[9] - (protectionSeed & (int)var4[5]);
                     } catch (NoSuchFieldError var19) {
                     }

                     try {
                        Operation var17 = Operation.ADD_MULTIPLIED_TOTAL;
                        m$$y51CWUTIXBao1QHPJsdnS6lLQb2ROvA1SOfCEXxWdvNCEPNDOQmPLNEZdwYwLBMvLUvhTMfo6kbgFGDrydB2gG816vpYmN2EQ[((Enum)var17).ordinal()] = (
                              (int)var4[1] ^ protectionSeed & (int)var4[2]
                           )
                           - (protectionSeed >> (int)var4[0] & (int)var4[6]);
                     } catch (NoSuchFieldError var18) {
                     }

                     break recoveredInitializationExit;
                  }
                  break;
               default:
                  var10000[var10001] = var28;
                  if (var7 < var10) {
                     continue label45;
                  }

                  var9 = "\\E\u009e\u00f3\u0095$\u001d\u00af\u00f29\u00b8  \u0016#\u00dc";
                  var10 = "\\E\u009e\u00f3\u0095$\u001d\u00af\u00f29\u00b8  \u0016#\u00dc".length();
                  var7 = 0;
            }

            byte var23 = var7;
            var7 += 8;
            var11 = var9.substring(var23, var7).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var10000 = var4;
            var10001 = var8++;
            var10002 = (var11[0] & 255L) << 56
               | (var11[1] & 255L) << 48
               | (var11[2] & 255L) << 40
               | (var11[3] & 255L) << 32
               | (var11[4] & 255L) << 24
               | (var11[5] & 255L) << 16
               | (var11[6] & 255L) << 8
               | var11[7] & 255L;
            var10003 = 0;
         }
      }
   
}
}

   private static void a() {
      a[0] = "\u0019\u001bQ\u0014k;\u0017\u0012\u0016\u001cl Z\u0013[]G\u0017\u0003;\u001a\u0015Ib;\u0013:Jn\u0013\u001b\u001a.\u001fLlB9\u001b\u0012{\u0005\u0006I\b\r7:\u0016\r\u0017/K\u0011:\u0018\u0019>@\u001b6I\n\u0013@\u001b,:\u0018\u0013c\u0007\u0007\u001f+>C\u00031\t\u0016AO\u001d%\u001c\u00148HcF\u0019\u0017/4\r\u0000.5\u0015e2@+H4N1 G:4C";
      a[1] = long.class;
      b[1] = "java/lang/Long";
      a[2] = int.class;
      b[2] = "java/lang/Integer";
      a[3] = "wo\u0004{x\u000fwo\u0013't\u0000m$\u00139t\u0015jUAf'T=i\u001c4f\u0015F;Cg&";
      a[4] = "\u00123\tPOP$\u0016\tPX\f(\u0019\u0013\u001bX\u0012(\f\u0014j\nM{MCVW\u001f:\f8\u0004\bLzD";
      a[5] = "bV\u001eo1ZiY\u000f PTbR\u000bz";
      a[6] = "*TA\u0002#J~\u000e\u0017CAQjXJ\u001e(R\u0010\rT\u001d#Y+QO\u001b16";
      a[7] = "6\u0015\u0003DTBbOU\u00056@e\u0011\u0014SM>7H\u000fPRGv\u001f\u0014\u00066";
      a[8] = "1\u000e*SVVj\u001c-md(+6\u0012\f]\u00030Z\u0019P\u000f\u0012\u00138\u0007Ro54\u00038\b\u000eQ\u0013\u00001\u001c\u000e5\u0013]#$m\u001d\r7~\u0012o%\u001e\u000e(\u0010R.m\r\u007f#[\"4(9!L5<:\u001f5M3\u0003V\t)S,l\u00059\u001fXP\u0010\u0000\u001e=p\u0002j6\u0018-]&\u0014\u0017z-F\f\u001f'CT_\u001d!\u0005,\u0014WQogz\u0012S\u000e<\\&\tU\u001cS";
   }
}
