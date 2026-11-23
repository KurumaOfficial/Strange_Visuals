package me.mioclient;

class ChamsModuleEnumSwitches {
   static final int[] m$$EfsilA1KxeRMz5DvK5O03YhBXQb19yGs0pDit5kGIl5XcB1ZI8iaVxBSYtJRvQwFWxlHVWqEv5jQrF86C6b87FTGEW5Ohm6Cj;
   private static int protectionSeed;
   private static final Object[] a = new Object[7];
   private static final String[] b = new String[7];

   static {
recoveredInitializationExit: {

      a();
      long var5 = 2389924790784401816L;
      long[] var4 = new long[14];
      int var8 = 0;
      String var9 = "\u0095\u00cb\u00ee\u0018R\u009b\u00e9wu \u00ec\u009e\u0084j\u00e6\u00c6N\u0013\b]R\u009a^gH\u008fgCR\u009a\u00a1\u0095\u0018\"2@R\u009a\u0086\u00f9\u00b6\u0087,\u00c6R\u009a^g\u00e9a\u00cf\u00a8R\u009a\u00a1\u0088\u00c3]\u00deBR\u009a\u00a1\u009f\u008f\u00e8/o\u0084j\u00e6\u00c6\u0094\u00cdW\u00c6R\u009a\u00a1\u0081\u00c4\u0001\b\u000eR\u009a\u00a1\u0090\u00a2I\u00fd\u00a2R\u009a\u00a1\u009f";
      int var10 = "\u0095\u00cb\u00ee\u0018R\u009b\u00e9wu \u00ec\u009e\u0084j\u00e6\u00c6N\u0013\b]R\u009a^gH\u008fgCR\u009a\u00a1\u0095\u0018\"2@R\u009a\u0086\u00f9\u00b6\u0087,\u00c6R\u009a^g\u00e9a\u00cf\u00a8R\u009a\u00a1\u0088\u00c3]\u00deBR\u009a\u00a1\u009f\u008f\u00e8/o\u0084j\u00e6\u00c6\u0094\u00cdW\u00c6R\u009a\u00a1\u0081\u00c4\u0001\b\u000eR\u009a\u00a1\u0090\u00a2I\u00fd\u00a2R\u009a\u00a1\u009f"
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
                     protectionSeed = (int)var4[0];
                     long var2 = 3984482739718895555L;
                     long var24 = 3898117481560349832L;
                     byte var25 = -1;
                     long var0 = 95522008346635083L;
                     protectionSeed = -242297104;
                     m$$EfsilA1KxeRMz5DvK5O03YhBXQb19yGs0pDit5kGIl5XcB1ZI8iaVxBSYtJRvQwFWxlHVWqEv5jQrF86C6b87FTGEW5Ohm6Cj = new int[MioEnum1618.values().length];

                     try {
                        MioEnum1618 var15 = MioEnum1618.DEFAULT;
                        m$$EfsilA1KxeRMz5DvK5O03YhBXQb19yGs0pDit5kGIl5XcB1ZI8iaVxBSYtJRvQwFWxlHVWqEv5jQrF86C6b87FTGEW5Ohm6Cj[var15.ordinal()] = 1;
                     } catch (NoSuchFieldError var20) {
                     }

                     try {
                        MioEnum1618 var16 = MioEnum1618.FRIEND;
                        m$$EfsilA1KxeRMz5DvK5O03YhBXQb19yGs0pDit5kGIl5XcB1ZI8iaVxBSYtJRvQwFWxlHVWqEv5jQrF86C6b87FTGEW5Ohm6Cj[var16.ordinal()] = (
                              (((int)var4[8] >>> (int)var4[11] | (int)var4[1] << (int)var4[13]) ^ -1938376832) - (protectionSeed & (int)var4[2])
                                    >>> (int)var4[3]
                                 | (((int)var4[1] >>> (int)var4[7] | (int)var4[1] << (int)var4[9]) ^ -1938376832) - (protectionSeed & (int)var4[5])
                                    << (int)var4[12]
                           )
                           ^ protectionSeed >>> (int)var4[10];
                     } catch (NoSuchFieldError var19) {
                     }

                     try {
                        MioEnum1618 var17 = MioEnum1618.ENEMY;
                        m$$EfsilA1KxeRMz5DvK5O03YhBXQb19yGs0pDit5kGIl5XcB1ZI8iaVxBSYtJRvQwFWxlHVWqEv5jQrF86C6b87FTGEW5Ohm6Cj[var17.ordinal()] = (
                              (int)var4[4] ^ protectionSeed & (int)var4[5]
                           )
                           - (protectionSeed >> (int)var4[6] & (int)var4[5]);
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

                  var9 = "\u0017\u0004\u00df\u00e3R\u009a\u00a1\u008b\u00cf\u0081}\u00bbR\u009a\u00a1\u0081";
                  var10 = "\u0017\u0004\u00df\u00e3R\u009a\u00a1\u008b\u00cf\u0081}\u00bbR\u009a\u00a1\u0081".length();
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
      a[0] = "vD\\HcixM\u001b@dr5LV\u0001\u007fP)RAJAUW\u00106i`4PQ5W8Iyu6gK|N[1V\u007f|AD7SRitiD\u0013E1wJ%MFAn@\u0017|P\u007f/\u0011\u001ekrw~I\u001f\u001dInMf\u0000\u001dxOPq:\u007fYBLn\u0018`F_q\u0015!\u001d}1jo5@K";
      a[1] = int.class;
      b[1] = "java/lang/Integer";
      a[2] = "kPck$(eY$c#3(Xi\"\b\u0004qp(j\u0006qIX\b5!\u0000iQ\u001c`\u0003\u007f0r)m4\u0016t\u0002:rx)dF%P\u0004\u0002HS+A\u000f\bD\u00028l\u000f\b^q*l,\u0014uT\u0019A\f\u0010CB$>\u0000\u000eWW&G\u0007p4R%P{\u001ere\u0007j*!2`zK\u0001\"R\f\bK\f";
      a[3] = long.class;
      b[3] = "java/lang/Long";
      a[4] = "\u000f$m#kx\u0004+|l\nv\u000f x6";
      a[5] = "&j.JO}<>l3Qu+1rZR\u000f~l{P\u000fl{nj\f6";
      a[6] = "f\u0004\u0004Y=1=\u0007\u0015\u000eM\u0018\u001b\u001990,!0\u0002U;ps!!7%r\u0013\u0006\u0006\f\u001a(rb!\u000f\u0013<r\u0006!R\u0001\u0004\u0011.?8\\2\u0013\u0016,\u0001\n0.\u001d_\u0002]\u0003'\u0011\u0006'\u001b\u00010\u0006\u000e5=\u00151\u00001Y+\t/\u001f^\n\u001b?$c\"\u000f<\u001d\f1X9:\r!\u0015&\u0018X\r:?-(awq%\u000b\u000e[}$e\u0013hXq%<X\u000b]s4`a";
   }
}
