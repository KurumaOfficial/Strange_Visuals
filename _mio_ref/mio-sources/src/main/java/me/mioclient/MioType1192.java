package me.mioclient;

import java.awt.Color;
import net.minecraft.util.crash.CrashException;

public final class MioType1192 extends MioType1027 {
   private boolean m$$vb1IKosZEUzrrSpPLDSxG2YEcUEGTF80yUOFmbzXjHDwTMsZ4r14cSQLBgSWLzQlVWANEEBZnuitafIrXhDrPPThireyWnrXB;
   private float m$$QdKN6lc9cGhKFqSruD8acv2hiJYpYSn06hY8FUQmOspGYAZ1CdK7RbR70F8tVfHf6wX6nF9f3g4XO4WCUZy6zSjaoFR0ZmOik;
   private static int protectionSeed;
   private static final String a;
   private static final long[] b;
   private static final Integer[] c;
   private static final long[] d;
   private static final Long[] e;
   private static final Object[] h = new Object[16];
   private static final String[] i = new String[16];

   public MioType1192() {
      super(
         "",
         b(29291, 7642263778521697397L),
         new Color(
            (a(30205, 4339833661420095709L) ^ protectionSeed) >>> (protectionSeed & a(11894, 7467926714490819394L))
               | (a(23311, 1000602688573204031L) ^ protectionSeed) << a(27125, 2265683154373563602L) - (protectionSeed & a(11894, 7467926714490819394L)),
            a(30067, 2264376273575036997L)
                  - (protectionSeed & a(11545, 8293712465407086655L))
                  + (protectionSeed >>> a(10204, 3865149381618440945L) & a(14078, 724386049571064796L))
               ^ protectionSeed,
            (
                     a(13157, 1453690732755422790L) >>> a(14305, 3098072693646035667L) & a(14078, 724386049571064796L)
                        ^ protectionSeed >>> a(14305, 3098072693646035667L) & a(14078, 724386049571064796L)
                  )
                  << a(14305, 3098072693646035667L)
               | (a(1916, 5329698059332500053L) & a(14078, 724386049571064796L)) - (protectionSeed & a(14078, 724386049571064796L))
                  & a(14078, 724386049571064796L),
            (
                  ~(
                        (
                              (a(1791, 5195638529246313427L) & a(14078, 724386049571064796L)) << a(14305, 3098072693646035667L)
                                 | a(9263, 2669332593857108252L) >>> a(14305, 3098072693646035667L) & a(14078, 724386049571064796L)
                           )
                           - (~protectionSeed & a(14078, 724386049571064796L))
                     )
                     ^ protectionSeed >>> a(14305, 3098072693646035667L) & a(14078, 724386049571064796L)
               )
               - (protectionSeed & a(14078, 724386049571064796L))
         )
      );
   }

   @Override
   public void m$$NwCasRiFSHiauOh6hDuYtai5Fid8IYB1VIh87MiqCDYdnJv9kMTXNtYkBgOuDOv6Pj3VgZHKgFOVzYXOSWCHWikBsIQfyw2WU() {
      long var10000 = System.currentTimeMillis();
      MioType0431 var10001 = MioClient.m$$i5MrzpqlNzjyKaoOoxk5d5Da0kJwUWpcfglBRpOpJX10E3WSU8OoG78xfxi0Xf8z5JZhPzogPsD9QQNZGZqAgAoFsj7IAsuOz;
      int var4 = (
            a(27255, 3261433732607924034L) >>> (a(22041, 3305117006751492919L) & a(18318, 6949095749183863481L))
               | a(8458, 8460184004294745122L) << a(13895, 1145888860915174262L) - (a(10978, 3408876837359359943L) & a(28353, 9053730654052996069L))
         )
         ^ protectionSeed;
      MioType0431 var3 = var10001;
      long var1 = var10000 - var3.m$$pRoeA7lZZzGM8VB7r6nwSfGdQEdR4Z48OBfChskt6774sp1VAinURoofHWlvHennG42eF9C5CvX23l7751fNSAe9QK44AeQZY(var4);
      if (var1 < b(21052, 6987531517647940640L) && !this.m$$vb1IKosZEUzrrSpPLDSxG2YEcUEGTF80yUOFmbzXjHDwTMsZ4r14cSQLBgSWLzQlVWANEEBZnuitafIrXhDrPPThireyWnrXB) {
         this.m$$F4pv7QbuihB4Z7LkXzBcY1SkK8fj4Qjuf70m5m89ALVe34QhaPKbwZaHQDn29nAw5T8OoSPOb1r62OvdFMldqZjLbOESuqztO = System.currentTimeMillis()
            + b(5836, 4626024610138138835L);
         this.m$$vb1IKosZEUzrrSpPLDSxG2YEcUEGTF80yUOFmbzXjHDwTMsZ4r14cSQLBgSWLzQlVWANEEBZnuitafIrXhDrPPThireyWnrXB = true;
      }

      if (!this.m$$vb1IKosZEUzrrSpPLDSxG2YEcUEGTF80yUOFmbzXjHDwTMsZ4r14cSQLBgSWLzQlVWANEEBZnuitafIrXhDrPPThireyWnrXB) {
         float var9 = (float)var1;
         int var5 = (a(18398, 5458629135634692863L) ^ protectionSeed) >>> (protectionSeed & a(6045, 8427965915436755634L))
            | (a(16852, 8960355534443969790L) ^ protectionSeed) << a(27125, 2265683154373563602L) - (protectionSeed & a(11894, 7467926714490819394L));
         this.m$$QdKN6lc9cGhKFqSruD8acv2hiJYpYSn06hY8FUQmOspGYAZ1CdK7RbR70F8tVfHf6wX6nF9f3g4XO4WCUZy6zSjaoFR0ZmOik = var9 / Float.intBitsToFloat(var5);
      }

      String var10 = a;
      Object[] var10002 = new Object[1];
      float var6 = this.m$$QdKN6lc9cGhKFqSruD8acv2hiJYpYSn06hY8FUQmOspGYAZ1CdK7RbR70F8tVfHf6wX6nF9f3g4XO4WCUZy6zSjaoFR0ZmOik;
      var10002[0] = var6;
      Object[] var8 = var10002;
      String var7 = var10;
      super.m$$qrFsGPZETwKKDm34isSO8ncWc0W0fVfQTAvOKePY4IzGk1t9KKo8SaBrvhm2C8qAAIUHkU9V1AJUiYtaosEmmSVKRfF71xTvf = var7.formatted(var8);
   }

   public void m$$RIoc91iBv7FOwWF8ZpYesx8mjPRAJXA1q3AtJBmyTzNMDSz6QzYKuMsROpxadPOVMOEPn0mEzhTYGqUuCRvHmQuLtxUkUsdzI(int var1) {
      if (!this.m$$vb1IKosZEUzrrSpPLDSxG2YEcUEGTF80yUOFmbzXjHDwTMsZ4r14cSQLBgSWLzQlVWANEEBZnuitafIrXhDrPPThireyWnrXB) {
         this.m$$F4pv7QbuihB4Z7LkXzBcY1SkK8fj4Qjuf70m5m89ALVe34QhaPKbwZaHQDn29nAw5T8OoSPOb1r62OvdFMldqZjLbOESuqztO = System.currentTimeMillis()
            + b(28710, 4234980798160096827L);
         this.m$$vb1IKosZEUzrrSpPLDSxG2YEcUEGTF80yUOFmbzXjHDwTMsZ4r14cSQLBgSWLzQlVWANEEBZnuitafIrXhDrPPThireyWnrXB = true;
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
recoveredInitializationExit: {

      b();
      char[] var10003 = "D]\u0000Q\u0000ZjfP\u0017Q\u001aL8~Z\u0011Q\u0001Zk`Z\u000b\u0015\u001aQ\u007f0S\n\u0003S\u001a6!S\u0016".toCharArray();
      int var10004 = var10003.length;
      int var16 = 0;
      byte var36 = 18;
      char[] var10002 = var10003;
      int var22 = var10004;
      if (var10004 <= 1) {
         var10003[var16] = (char)(var10003[var16] ^ 18 ^ switch (var16 % 7) {
            case 0 -> 2;
            case 1 -> 39;
            case 2 -> 119;
            case 3 -> 99;
            case 4 -> 97;
            case 5 -> 45;
            default -> 10;
         });
         var16++;
         byte var43 = 18;
      }

      while (var22 > var16) {
         var10002[var16] = (char)(var10002[var16] ^ var36 ^ switch (var16 % 7) {
            case 0 -> 2;
            case 1 -> 39;
            case 2 -> 119;
            case 3 -> 99;
            case 4 -> 97;
            case 5 -> 45;
            default -> 10;
         });
         var16++;
      }

      String var38 = new String(var10002).intern();
      int var24 = -1;
      a = var38;
      long var8 = 677799762195815840L;
      long[] var14 = new long[24];
      int var11 = 0;
      String var12 = "o#?+\u00fb\u0016\u00d3\u00f1\u00f5\u00d2\u00f5p\u00cah\u00e9\u0083n\u00e7H,\u001e\u0004\u00e5\u00c8\u00e2\u00b4\u00d2\u0019\u00fd\u0006\u00ea\u00eaOawR\u00c0\u0083IR\u00b6\u00cb\u0000\u00ac\u007fW\u00f2`~\u00bbk\u00ff\u00cbZ\nl\u0014Q\u00ed\u0019@bNBv\u00a4\u00e9T)E\u00fe\u00bb`\u00a1\u00e7\u00a9s\u00a2c\u00c9\u000fm\u00e7\u0090\u00a2\u00a6\u00e7\u00e21\r\u008c\u007f`\u00d1\u0087z.\u00ac\u000e\u00c7.3\u00b7\r\u00f6\u0011\u00c7\u0010\u00ee\u0000\u00f6\u009cV\u00dbA\t\u00b1\u00b6\u0087AeT\u00ed\u00a2\t\u00b2\u00a6sB1`q\b\u0084\u0004\u00bc\u000btmo\u00bf\u009a\u0097cB6\u0012\u00f4\u00eck\u0096\u00f6\u00f8C,\u00a6E\u0088D\b@\u00d5|\u00f4\u00fe\u00c1g\u001e\u00c9\u00e2T\u0099@|B\u0011";
      int var13 = "o#?+\u00fb\u0016\u00d3\u00f1\u00f5\u00d2\u00f5p\u00cah\u00e9\u0083n\u00e7H,\u001e\u0004\u00e5\u00c8\u00e2\u00b4\u00d2\u0019\u00fd\u0006\u00ea\u00eaOawR\u00c0\u0083IR\u00b6\u00cb\u0000\u00ac\u007fW\u00f2`~\u00bbk\u00ff\u00cbZ\nl\u0014Q\u00ed\u0019@bNBv\u00a4\u00e9T)E\u00fe\u00bb`\u00a1\u00e7\u00a9s\u00a2c\u00c9\u000fm\u00e7\u0090\u00a2\u00a6\u00e7\u00e21\r\u008c\u007f`\u00d1\u0087z.\u00ac\u000e\u00c7.3\u00b7\r\u00f6\u0011\u00c7\u0010\u00ee\u0000\u00f6\u009cV\u00dbA\t\u00b1\u00b6\u0087AeT\u00ed\u00a2\t\u00b2\u00a6sB1`q\b\u0084\u0004\u00bc\u000btmo\u00bf\u009a\u0097cB6\u0012\u00f4\u00eck\u0096\u00f6\u00f8C,\u00a6E\u0088D\b@\u00d5|\u00f4\u00fe\u00c1g\u001e\u00c9\u00e2T\u0099@|B\u0011"
         .length();
      byte var10 = 0;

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
                     b = var14;
                     c = new Integer[24];
                     protectionSeed = a(3346, 5459513674244927545L);
                     long var0 = 2691588262266279565L;
                     long[] var6 = new long[5];
                     int var3 = 0;
                     String var4 = "OT\u00b7)\u000bV4xeh\u0081\u009c\u0004\u0081\u00bf\u00aaE\u00a2\u00c3\u00a7C\u00beyE";
                     int var5 = "OT\u00b7)\u000bV4xeh\u0081\u009c\u0004\u0081\u00bf\u00aaE\u00a2\u00c3\u00a7C\u00beyE".length();
                     byte var2 = 0;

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
                                    d = var6;
                                    e = new Long[5];
                                    long var17 = b(18651, 934006933151971009L);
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

                                 var4 = "\u001f\u009f\u00dd\u00da\u0095\u0010\u00d9B\u0007}[?\u00e4W\u00ddp";
                                 var5 = "\u001f\u009f\u00dd\u00da\u0095\u0010\u00d9B\u0007}[?\u00e4W\u00ddp".length();
                                 var2 = 0;
                           }

                           byte var30 = var2;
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

                  var12 = "\u008f\u00a4\u00a4\u000ft-\u00cc\u001a,2h,Wf\u008e\u00fd";
                  var13 = "\u008f\u00a4\u00a4\u000ft-\u00cc\u001a,2h,Wf\u008e\u00fd".length();
                  var10 = 0;
            }

            byte var27 = var10;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 15651;
      if (c[var3] == null) {
         c[var3] = (int)(b[var3] ^ var1);
      }

      return c[var3];
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 15902) & 32767;
      if (e[var3] == null) {
         e[var3] = d[var3] ^ var1;
      }

      return e[var3];
   }

   private static void b() {
      h[0] = "2c)\u0004\u0013+<jn\f\u00140qk#M?\u0007(Cb\u00051r\u0010kBZ\u0016\u00030bV\u000f4|iAc\u0002\u0003\u0015-1p\u001dO*=uo?3\u0001\u0011`a.8\u000b\u001d1r\u00038\u000b\u0007B`\u0003\u001b\u0017,gS.;\u0013\u001aqnQ7\r\u000edl(0smao?L\u001d+VM\u0005\u001d\"kS0$6!\u000b?B$;";
      h[1] = long.class;
      i[1] = "java/lang/Long";
      h[2] = int.class;
      i[2] = "java/lang/Integer";
      h[3] = "p.Y\r\u0002\u0002{!HB\u007f\u0017i;J\u0001";
      h[4] = "\"\u0003\u001f(\f2)\f\u000egd2'\u0003\u001d";
      h[5] = float.class;
      i[5] = "java/lang/Float";
      h[6] = "WYo\u00063\u007fYP(\u000e4d\u0014QeO\u001cx\u007fK\r\r\u0013]W_$Y7%R\n\u0013\u001b\f_L\u0004p\";\\Rw#\u0001\u001e_[Es[cR_\u000b\u0010)\rSU\u000e5S\fdTo\"=\u0017{Oo\u000b&)HTj*\u001f*^kR\u0019&\"h\ny\u0013\u001aiR\u0002F*-\u000f!\u007fku\u0013\u0010 \tE6\u001c-";
      h[7] = "\u001c\\mL(s\u0017S|\u0003Uk\u0004TuJ";
      h[8] = "\u001bI.I#Uni%F2\u001a\u000fg.M6@{";
      h[9] = ">}-)Z\t5r<f;\u0007>y8<";
      h[10] = "\u0003-\u0006*OX@x^((SD=D:NDe&[:mY]#_,(\u0001\u0002$U<WS_yZW";
      h[11] = "9Wp6`\u0013cE}&\u0004\u000fb\\%2x\u001dhJ@fa\u0004uO$>a\u0019i&|*4\faT&89\u001c\u0005";
      h[12] = "kl\u0016,\\\n3g\u0018,g\u000f6*;0\u001b\u0015\f1?5\u0000\u0007,VH)\b^)o\u001bk_\u0005Pm\u0003+\b\u0002:(\b>[n";
      h[13] = "R802te\n3>2O\u007f\u0000f*\"\boi9%5 m\u0003|. s\u0001R802te\n3>2O";
      h[14] = "E\u0006*0;$EFqU\u0013_]o\u001e4*tF\u0003\u0015hxeea\u000bj\u0018BBZ40y&eY=$yBe\u0004/\u001c\u001aj{nr*\u0018RhW$(%Y\u001bTs\u001b,UBq5\u0019;BJc\u0013\r:Du\u000f\u0005\u0011$[\u001a\\5'/'fY\u0012\u0005\u0007u\u001co\u0014\u0015*QbNv\u00151{i~OlzxNU0>'%A>v-.+\\\u0007%oyp%";
      h[15] = "\b\u0011kSj[N\u0015wY\u0011^\u0018^udvV}MilCI{7=`[\u0004NLkAJU{\u001eTs}a\b 1\u000eVqZ9mErG\nM2\u0002jC\r,D_wfn\u0015jPQdP\fMSw]{N7S_\n\u007fOF@A\u0001\u000f\u00162\u0001,\u0002Z4Vw|\nm11\u0002XVm \\>(C[Bt\u0007{\u0001\f\u0019\r\u0007*X_\u0019rUw\u0005Pr";
   }
}
