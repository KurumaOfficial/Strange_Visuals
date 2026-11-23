package me.mioclient;

class BlockerModuleEnumSwitches {
   static final int[] m$$9IkHDHNNTouPzdbacrRHycrRDu46WM0zd5G4DLR9zNNqEeR38tnMHReA3Thq40RIgG45FuNhW8eSyPLfEELAWfVUQIH58OcoF;
   private static int protectionSeed;
   private static final Object[] a = new Object[9];
   private static final String[] b = new String[9];

   static {
recoveredInitializationExit: {

      a();
      long var5 = 646059581152650112L;
      long[] var4 = new long[15];
      int var8 = 0;
      String var9 = "\u0004E\u0083\u0093\u001eWc\u0088\u00ce\u00bf\u00c43_\u00a5\u001f\u00fb\b\u0010Jz\u001eWc\u0098\u00d5y\u00d8\u0006\u001eW\u009c\u007f0\u000e\u0091Z\u00ec\u0016\u001a\u00ff\r\u00e8\u009d?\u001eWc\u007fh\u0097k\u00df\u001eWc\u0090\u00a2E7\u00e3\u001eWc\u0098\u000b\u00da\u00b5\u00a5\u001eWc\u0090\u008d'\u00e0k\u00e1\u00a8\u00cb\u00cb\u00a6\u00a6.\u00c1_\u00a5\u001f\u00fb\u0091\u000b\u00dd\u00f0\u001eWc\u0088\u0082yH$\u001eW\u009c\u007f";
      int var10 = "\u0004E\u0083\u0093\u001eWc\u0088\u00ce\u00bf\u00c43_\u00a5\u001f\u00fb\b\u0010Jz\u001eWc\u0098\u00d5y\u00d8\u0006\u001eW\u009c\u007f0\u000e\u0091Z\u00ec\u0016\u001a\u00ff\r\u00e8\u009d?\u001eWc\u007fh\u0097k\u00df\u001eWc\u0090\u00a2E7\u00e3\u001eWc\u0098\u000b\u00da\u00b5\u00a5\u001eWc\u0090\u008d'\u00e0k\u00e1\u00a8\u00cb\u00cb\u00a6\u00a6.\u00c1_\u00a5\u001f\u00fb\u0091\u000b\u00dd\u00f0\u001eWc\u0088\u0082yH$\u001eW\u009c\u007f"
         .length();
      int var7 = 0;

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
                     protectionSeed = (int)var4[9];
                     long var2 = 1742579581334291350L;
                     long var24 = 2119203659665647302L;
                     byte var25 = -1;
                     long var0 = 380007048052712784L;
                     protectionSeed = 2038231617;
                     m$$9IkHDHNNTouPzdbacrRHycrRDu46WM0zd5G4DLR9zNNqEeR38tnMHReA3Thq40RIgG45FuNhW8eSyPLfEELAWfVUQIH58OcoF = new int[MioEnum0136.values().length];

                     try {
                        MioEnum0136 var15 = MioEnum0136.DAMAGE;
                        m$$9IkHDHNNTouPzdbacrRHycrRDu46WM0zd5G4DLR9zNNqEeR38tnMHReA3Thq40RIgG45FuNhW8eSyPLfEELAWfVUQIH58OcoF[var15.ordinal()] = 1;
                     } catch (NoSuchFieldError var20) {
                     }

                     try {
                        MioEnum0136 var16 = MioEnum0136.INSTANT;
                        m$$9IkHDHNNTouPzdbacrRHycrRDu46WM0zd5G4DLR9zNNqEeR38tnMHReA3Thq40RIgG45FuNhW8eSyPLfEELAWfVUQIH58OcoF[var16.ordinal()] = (
                                 (int)var4[1] >>> (int)var4[7] & (int)var4[5] ^ protectionSeed & (int)var4[13]
                              )
                              << (int)var4[2]
                           | ((int)var4[10] >>> (int)var4[6] & (int)var4[13] ^ protectionSeed >>> (int)var4[11] & (int)var4[13]) << (int)var4[8]
                           | ((int)var4[10] >>> (int)var4[0] & (int)var4[13] ^ protectionSeed >>> (int)var4[8] & (int)var4[13]) << (int)var4[0]
                           | (int)var4[10] & (int)var4[13] ^ protectionSeed >>> (int)var4[2] & (int)var4[13];
                     } catch (NoSuchFieldError var19) {
                     }

                     try {
                        MioEnum0136 var17 = MioEnum0136.DESTROY;
                        m$$9IkHDHNNTouPzdbacrRHycrRDu46WM0zd5G4DLR9zNNqEeR38tnMHReA3Thq40RIgG45FuNhW8eSyPLfEELAWfVUQIH58OcoF[var17.ordinal()] = (
                                 ~(((int)var4[14] >>> (int)var4[8] ^ protectionSeed & (int)var4[3]) & (int)var4[12]) + 1 & (int)var4[12]
                              )
                              << (int)var4[8]
                           | ((int)var4[4] & (int)var4[12] ^ protectionSeed >>> (int)var4[8] & (int)var4[12]) & (int)var4[12];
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

                  var9 = "\u0095XS-\u001eWc\u007f\u0098\u0016\u0091N\u00ec\u0016\u001a\u00ff";
                  var10 = "\u0095XS-\u001eWc\u007f\u0098\u0016\u0091N\u00ec\u0016\u001a\u00ff".length();
                  var7 = 0;
            }

            int var23 = var7;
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
      a[0] = "S\u0019I\u0017V\u0013]\u0010\u000e\u001fQ\b\u0010\u0011C^z?I9\u0002\u0016tJq\u0011\"IS;Q\u00186\u001cqD\b;\u0003\u0011F-LK\u0010\u000e\n\u0012\\\u000f\u000f,v9p\u001a\u0001=}3|K\u0012\u0010}3f8\u0000\u0010^/M\u001d3=~+{\u000b\u000eBr5o\u001e\f;uK\f\u001b\u000f,\t%J,-\u0016X\u001a\n)P7s\u0019jE\"7~";
      a[1] = long.class;
      b[1] = "java/lang/Long";
      a[2] = int.class;
      b[2] = "java/lang/Integer";
      a[3] = "zV\u007f*_\u0014t_8\"X\u000f9^uc\u0002?aw&5u#EG\u00055}\u0016{K?~uCe\u0006\u00020R\r`B8~X\u0015_W\u001e1c8V\u0005!\"e\f!Zc\u007f|*Qf+\u0016g9cb\u0016>p\nV@`=P\rg\u0005)\u0001T?c^\u001d\u001f\u0005\u0003Gw\u0015\u0012a\u001cbA\u0015/x!%V&=\u000f";
      a[4] = "\u0006QZC\u0003-4rTJD%3i\u0019K\tdiYAbZ2\u001eEeRy2\u0016p[^Cy\u001e%E\u0013~79k@WDy3s\u007fBb6\b^v\u0010]%\u000ej\u0001O\u001fx\u0017LqsW\u0011\f_Cwj9\u001blvU\u001c:;kG\u0010U\u0006?YCKa\u0018negbi\u0015\nzBTi(\u0013G\u0005CZ:d&";
      a[5] = "~\u0004Zd\rJu\u000bK+lD~\u0000Oq";
      a[6] = "NmutsN\u0004t/fH]\u001diks3#N\u007f}d-\u001bE|unH";
      a[7] = "4M\bA^Z~TRSePtA\nM\fS\u000e\u0014\u000bV\tQmQ\u0015F\u001f7";
      a[8] = "]u\u0003\u0003\u0010P\u0013)Alz(\u001a\u001bl\rC\u0003\u0001wgQ\u0011\u0012\"\u0015ySq5\u0005.F\t\u0010Q\"-O\u001d\u00105\"p]%s\u001d<\u001a\u0000\u0013q%/#V\u0011L.\\ \u0001\"E\"\u0005\u0005G R5\r\u0017a4S32{w(M,](G\u001eFP!-`<n\u0002[\u001bf,C&%:\u0004,X\f.\n=U\u0010\u0007\u0013r\r\nK\u0007\tJ\u0004\fU\u0000\u0004)A\u0012E\u0016b";
   }
}
