package me.mioclient;

import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Predicate;
import net.minecraft.text.Text;
import net.minecraft.util.crash.CrashException;

public class CustomDeathTextModule extends Module {
   private MioType0042 m$$KkvKNwTziNmbvCQh9lkNxizl0m30to5uZUiO2NOd7vYOwJuQCpy9WziiKLRLJEMc4nkDFrIXVCJ3zBu5eWJlRxi3aezvA0ZJs;
   private MioType0042 m$$R59TzKADSM1D53mxnpNboeg9ZAI5JWWIXkKogdLl7wroZwS1aY08sLxvyIhZZ15WqHJ84bkcZGhkRmZzl0ounL1rYZgiPaJVd;
   private static final String[] m$$IT03a03WwzatEPmszBRwfr4i4S9ftVOdn5CUEsjcCP08Jf7RzuE6uBv8GghyG2WjYupldMpMiN0nKZrdptwMbwQKCwX7wlza4;
   private static int protectionSeed;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final Object[] i = new Object[21];
   private static final String[] j = new String[21];

   public CustomDeathTextModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.MISC);
      CustomDeathTextModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      int var4 = 11325847;
      boolean var3 = false;
      CustomDeathTextModule var2 = this;
      var2.setDrawn(var3, var4);
   }

   public Text m$$Fq7Opqy6dqvJ0m2grTzUerYYpfojhnSRBlsNzka7eWWJaAutSNTDAUD2OrcKMTHbE3kL5Ayghs55GkY1HwbfcD3q3zIx3qeKN(int var1) {
      MioType0042 var2 = this.m$$KkvKNwTziNmbvCQh9lkNxizl0m30to5uZUiO2NOd7vYOwJuQCpy9WziiKLRLJEMc4nkDFrIXVCJ3zBu5eWJlRxi3aezvA0ZJs;
      if (var2.getValue() == CustomDeathTextModule.MioEnum0932.CUSTOM) {
         MioType0042 var3 = this.m$$R59TzKADSM1D53mxnpNboeg9ZAI5JWWIXkKogdLl7wroZwS1aY08sLxvyIhZZ15WqHJ84bkcZGhkRmZzl0ounL1rYZgiPaJVd;
         String var4 = (String)var3.getValue();
         String var5 = var4.trim();
         return Text.of(var5);
      } else {
         String[] var10000 = m$$IT03a03WwzatEPmszBRwfr4i4S9ftVOdn5CUEsjcCP08Jf7RzuE6uBv8GghyG2WjYupldMpMiN0nKZrdptwMbwQKCwX7wlza4;
         ThreadLocalRandom var10001 = ThreadLocalRandom.current();
         int var7 = m$$IT03a03WwzatEPmszBRwfr4i4S9ftVOdn5CUEsjcCP08Jf7RzuE6uBv8GghyG2WjYupldMpMiN0nKZrdptwMbwQKCwX7wlza4.length;
         ThreadLocalRandom var6 = var10001;
         String var8 = var10000[var6.nextInt(var7)];
         return Text.literal(var8);
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
recoveredInitializationExit: {

      f();
      String[] var17 = new String[11];
      int var15 = 0;
      String var14 = "*\u00ed\u00a4YfB\u00af5\u00ccG\u00e4\f\u0016Qx\u0089\u0012m\u00c7\u0002\u00ea'\u00b23M\u001a\u00c2\u00a3\u0087\u0095D\"\u0095\u00cch\u0004\u00f8/\n\u00eb\u0099\u00a1\u00cd\u0086w\u00f8J\u0004\u00a5!H\u000e\u00b0a\u00e6f\u00fe :\u00a8\u00e9\b\u00fd%\u00b4\u00b8\"\u001fh(rS@=S}\u00a7\u00faON\u0090q,a\u00ed\u001b\u008a\u0017\u0011\u008c\u0016Q\u001d\u0018\u00bd\u0088\u0019\u00f5\u00eb\t\u00be\u001d\u00fcq\u00ee\u00fc\u00faD9\u0082\u00ac\u0012\u0014\u000ee<\u00ec\u00e9\u00a9\u00f1\u00e1\u0096,\u00ac\u00c6k\u00b8\u008f!\u00e1\u0012\u00b9\u0086|\u00df\u00ab\u000eik\u0090\u0089\u000f\u0089l\u00f0A\u00bbjnu\u00ab\u00b0*\u00a2\u00a1\u00de\u00e4a?1\u00bb\u00a3\u0015\u000f9\u00a1I\u0011\u00f3\u00ce\u001d\u00a3R\"\u00dc\u0083\u00a1\u0016\u00f3\u0096\u001c%\u00b9\u00d5\u0013\u0091\u000br\u000fx=\u0094\u0005\"\u00ab\u008b]!\u009c~\u00ed$x21\u00d4U\u00eb\u00c4\u000b^\u00db\"\u00c2\u00046\u00b6\u001aM\u00e1p,\u0092\u00d5\u00f6\u0087\u00d1\u00c68~\u00ad\u00f7\u0006\u00d0s->@\u00b5!\u00d1;\u00e9\u00ed\u00de7*\u001c\u00fb\u009d\u009fwj\u00be)\u00b2\u0013'\f\u0082@\u009d\u007f\u00c4\u00e9}\u0013\u00e7\u00b0\u009c\u00e8\u00ccA}\u00a2\u007f\u00eeV\u00a3\u00c6\u009e;\u00cc\u00fc;\u00b1\u0005\u00d5\u009a\u00fe\u0005s\u00a2d\u00f7\u00fa";
      int var16 = "*\u00ed\u00a4YfB\u00af5\u00ccG\u00e4\f\u0016Qx\u0089\u0012m\u00c7\u0002\u00ea'\u00b23M\u001a\u00c2\u00a3\u0087\u0095D\"\u0095\u00cch\u0004\u00f8/\n\u00eb\u0099\u00a1\u00cd\u0086w\u00f8J\u0004\u00a5!H\u000e\u00b0a\u00e6f\u00fe :\u00a8\u00e9\b\u00fd%\u00b4\u00b8\"\u001fh(rS@=S}\u00a7\u00faON\u0090q,a\u00ed\u001b\u008a\u0017\u0011\u008c\u0016Q\u001d\u0018\u00bd\u0088\u0019\u00f5\u00eb\t\u00be\u001d\u00fcq\u00ee\u00fc\u00faD9\u0082\u00ac\u0012\u0014\u000ee<\u00ec\u00e9\u00a9\u00f1\u00e1\u0096,\u00ac\u00c6k\u00b8\u008f!\u00e1\u0012\u00b9\u0086|\u00df\u00ab\u000eik\u0090\u0089\u000f\u0089l\u00f0A\u00bbjnu\u00ab\u00b0*\u00a2\u00a1\u00de\u00e4a?1\u00bb\u00a3\u0015\u000f9\u00a1I\u0011\u00f3\u00ce\u001d\u00a3R\"\u00dc\u0083\u00a1\u0016\u00f3\u0096\u001c%\u00b9\u00d5\u0013\u0091\u000br\u000fx=\u0094\u0005\"\u00ab\u008b]!\u009c~\u00ed$x21\u00d4U\u00eb\u00c4\u000b^\u00db\"\u00c2\u00046\u00b6\u001aM\u00e1p,\u0092\u00d5\u00f6\u0087\u00d1\u00c68~\u00ad\u00f7\u0006\u00d0s->@\u00b5!\u00d1;\u00e9\u00ed\u00de7*\u001c\u00fb\u009d\u009fwj\u00be)\u00b2\u0013'\f\u0082@\u009d\u007f\u00c4\u00e9}\u0013\u00e7\u00b0\u009c\u00e8\u00ccA}\u00a2\u007f\u00eeV\u00a3\u00c6\u009e;\u00cc\u00fc;\u00b1\u0005\u00d5\u009a\u00fe\u0005s\u00a2d\u00f7\u00fa"
         .length();
      char var13 = '%';
      int var23 = -1;

      label70:
      while (true) {
         byte var10000 = 114;
         String var10001 = var14.substring(++var23, var23 + var13);
         byte var10002 = -1;

         while (true) {
            char[] var41;
label65: {
               char[] var47 = var10001.toCharArray();
               int var10004 = var47.length;
               int var18 = 0;
               byte var50 = var10000;
               var41 = var47;
               int var30 = var10004;
               byte var57;
               char[] var63;
               int var10006;
               if (var10004 <= 1) {
                  var63 = var47;
                  var57 = var10000;
                  var10006 = var18;
               } else {
                  var50 = var10000;
                  var30 = var10004;
                  if (var10004 <= var18) {
                     break label65;
                  }

                  var63 = var47;
                  var57 = var10000;
                  var10006 = var18;
               }

               while (true) {
                  var63[var10006] = (char)(var63[var10006] ^ var57 ^ switch (var18 % 7) {
                     case 0 -> 104;
                     case 1 -> 70;
                     case 2 -> 86;
                     case 3 -> 28;
                     case 4 -> 121;
                     case 5 -> 18;
                     default -> 69;
                  });
                  var18++;
                  if (var50 == 0) {
                     var10006 = var50;
                     var63 = var41;
                     var57 = var50;
                  } else {
                     if (var30 <= var18) {
                        break;
                     }

                     var63 = var41;
                     var57 = var50;
                     var10006 = var18;
                  }
               }
            }

            String var52 = new String(var41).intern();
            switch (var10002) {
               case 0:
                  var17[var15++] = var52;
                  if ((var23 += var13) >= var16) {
                     e = var17;
                     f = new String[11];
                     long var4 = 4349928704735547539L;
                     long[] var10 = new long[28];
                     int var7 = 0;
                     String var8 = "\u0085x\u00b5i\u00f4\u00f46\u001b\u0018\u00b62O\u00f0\u008fq\u009eV6\u0003\u00c7\u00e3JJ\u00ed\u00f7\u008c4\u0095+\r\u0099:2\u00d41\u00cc\u00b3\u0000\u00b3\u0011=\u00fe\u008a c\u009aI\u001e\u00b6S\u00eec\u000e\u008eZ8|\ru\u00ad\u00fa)\u00db\u00d1o\u0087\u0006\u00a1\u00b6B\u00fc\u0010\u00a7\u00c3\u00cb\u008f\u00fdpDz\u0015V\u00c3\u0017\u00ee\u00af\u00b4\u0093#\u00d5{\u009f\u00ef\u00f3\u001b\u000b\u0011\u00cb\u00eb\u00c9U\u009aO\u0018d1\u0005a\u001c\u001c\u00e5`b\u00a1Ar\u00c8\u0099)O\u008c\u00d61&P\u00d7\u00c3q\u00ac*\u00fd\u007f\u0097\u00fa\u00a2\u00bbr\u007fc\u0080\u0087\u00bf\u00db\u0016\u00e8\u00a4\u0095\n\u00fdK\u00df\u00d2q;\u00a9\u00f5\u009cu\u00a7\u001d\u00fb\u00d5\u00a3\u0002\u00ef1\u00a7k\u00a4Lz \u0019\n\u00e1\u00f4+\u0091\u00be\u00f0\u00b0\u0012\u00a0 \u0081+\u0098\u00f9v\\O\"\u00b1\u009e\u00dd\u00f1\u00bde\u00cb\u00c4\u00c1l\u00c2\u00e0\u00e7\u001e\u00bb\u00ee";
                     int var9 = "\u0085x\u00b5i\u00f4\u00f46\u001b\u0018\u00b62O\u00f0\u008fq\u009eV6\u0003\u00c7\u00e3JJ\u00ed\u00f7\u008c4\u0095+\r\u0099:2\u00d41\u00cc\u00b3\u0000\u00b3\u0011=\u00fe\u008a c\u009aI\u001e\u00b6S\u00eec\u000e\u008eZ8|\ru\u00ad\u00fa)\u00db\u00d1o\u0087\u0006\u00a1\u00b6B\u00fc\u0010\u00a7\u00c3\u00cb\u008f\u00fdpDz\u0015V\u00c3\u0017\u00ee\u00af\u00b4\u0093#\u00d5{\u009f\u00ef\u00f3\u001b\u000b\u0011\u00cb\u00eb\u00c9U\u009aO\u0018d1\u0005a\u001c\u001c\u00e5`b\u00a1Ar\u00c8\u0099)O\u008c\u00d61&P\u00d7\u00c3q\u00ac*\u00fd\u007f\u0097\u00fa\u00a2\u00bbr\u007fc\u0080\u0087\u00bf\u00db\u0016\u00e8\u00a4\u0095\n\u00fdK\u00df\u00d2q;\u00a9\u00f5\u009cu\u00a7\u001d\u00fb\u00d5\u00a3\u0002\u00ef1\u00a7k\u00a4Lz \u0019\n\u00e1\u00f4+\u0091\u00be\u00f0\u00b0\u0012\u00a0 \u0081+\u0098\u00f9v\\O\"\u00b1\u009e\u00dd\u00f1\u00bde\u00cb\u00c4\u00c1l\u00c2\u00e0\u00e7\u001e\u00bb\u00ee"
                        .length();
                     int var6 = 0;

                     label44:
                     while (true) {
                        int var32 = var6;
                        var6 += 8;
                        byte[] var11 = var8.substring(var32, var6).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var25 = var10;
                        int var33 = var7++;
                        long var45 = (var11[0] & 255L) << 56
                           | (var11[1] & 255L) << 48
                           | (var11[2] & 255L) << 40
                           | (var11[3] & 255L) << 32
                           | (var11[4] & 255L) << 24
                           | (var11[5] & 255L) << 16
                           | (var11[6] & 255L) << 8
                           | var11[7] & 255L;
                        byte var53 = -1;

                        while (true) {
                           long var62 = var45 ^ var4;
                           switch (var53) {
                              case 0:
                                 var25[var33] = var62;
                                 if (var6 >= var9) {
                                    g = var10;
                                    h = new Integer[28];
                                    protectionSeed = 865730;
                                    long var2 = 4012405340063948152L;
                                    long var35 = 4774999112864008280L;
                                    byte var36 = -1;
                                    long var0 = 8496842245447931168L;
                                    protectionSeed = -1884014321;
                                    m$$IT03a03WwzatEPmszBRwfr4i4S9ftVOdn5CUEsjcCP08Jf7RzuE6uBv8GghyG2WjYupldMpMiN0nKZrdptwMbwQKCwX7wlza4 = new String[]{
                                       "YOU USELESS SHITSTAIN",
                                       "GAME OVER MOTHERFUCKER! YOU SUCK!",
                                       "HOW THE HELL ARE YOU SO BAD AT THIS GAME?",
                                       "HOW DO YOU FUCK UP SO BADLY JESUS FUCKING CHRIST?",
                                       "YOU DIED! CONGRATS FUCKFACE",
                                       "OH MY GOD YOU SUCK! AUTO-UNINSTALLING",
                                       "HOLY FUCKING SHIT SERIOUSLY",
                                       "YOU FUCKING RETARD!",
                                       "YOU DENSE FUCK"
                                    };
                                    break recoveredInitializationExit;
                                 }
                                 break;
                              default:
                                 var25[var33] = var62;
                                 if (var6 < var9) {
                                    continue label44;
                                 }

                                 var8 = "a\u0012\u00d6\u0085\u00cfvt\u00f8t\u0005\u000e]\u00f5\u0005}\u00dc";
                                 var9 = "a\u0012\u00d6\u0085\u00cfvt\u00f8t\u0005\u000e]\u00f5\u0005}\u00dc".length();
                                 var6 = 0;
                           }

                           int var34 = var6;
                           var6 += 8;
                           var11 = var8.substring(var34, var6).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var25 = var10;
                           var33 = var7++;
                           var45 = (var11[0] & 255L) << 56
                              | (var11[1] & 255L) << 48
                              | (var11[2] & 255L) << 40
                              | (var11[3] & 255L) << 32
                              | (var11[4] & 255L) << 24
                              | (var11[5] & 255L) << 16
                              | (var11[6] & 255L) << 8
                              | var11[7] & 255L;
                           var53 = 0;
                        }
                     }
                  }

                  var13 = var14.charAt(var23);
                  break;
               default:
                  var17[var15++] = var52;
                  if ((var23 += var13) < var16) {
                     var13 = var14.charAt(var23);
                     continue label70;
                  }

                  var14 = "\u0012:\"_\u00e6\u008e\u0013=B\"\u00da:\u00a9\u00e8\u00c1\u001bR}\u007f\u00e7\u00da:#\u00c3]\"p\u00b3[\u0083N\u008d\u00e4F\u00c1[Z\u0086\u0091\u00ddp\u00d8\u009c";
                  var16 = "\u0012:\"_\u00e6\u008e\u0013=B\"\u00da:\u00a9\u00e8\u00c1\u001bR}\u007f\u00e7\u00da:#\u00c3]\"p\u00b3[\u0083N\u008d\u00e4F\u00c1[Z\u0086\u0091\u00ddp\u00d8\u009c"
                     .length();
                  var13 = 15;
                  var23 = -1;
            }

            var10000 = 3;
            var10001 = var14.substring(++var23, var23 + var13);
            var10002 = 0;
         }
      }
   
}
}

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private static void f() {
      i[0] = "~aL\u0006\u0012\u0000ph\u000b\u000e\u0015\u001b=iFO>,dA\u0007\u00070Y\\i'X\u0017(|`3\r5W%C\u0006\u0000\u0002>a3\u0015\u001fN\u0001qw\n=2*]b\u0004,9 Q3\u0017\u00019 K@\u0005\u0001\u001a<`e6,:8Vs\u000bS6&Bf\t*1X!c\n=M6gT(\u0007\u001c\t'QU&7\nG='&:";
      i[1] = long.class;
      j[1] = "java/lang/Long";
      i[2] = int.class;
      j[2] = "java/lang/Integer";
      i[3] = "b0\u0019Y\u0015lb0\u000e\u0005\u0019cx{\u000e\u001b\u0019v\u007f\n_BN4";
      i[4] = "X\u001c_]qnS\u0013N\u0012\fv@\u0014G[";
      i[5] = "\f3b3\u007f*\f3uos%\u0016xuqs0\u0011\t#/'s";
      i[6] = "V(/cT\u001dH 5,\u0019\u0007R*,p\b\rR=wV\u0012\u001aY(=N\u0015\u000b]%\u000bc\u0014\fS$";
      i[7] = "\u001dQy\u0006K6\u0013X>\u000eL-^YsO\u0012\u000e>n#1\u001185^n\u001c\u0011`B\u0006?\u0000n#\u001aD\u0003%t6Cq\u001f,j)\u0002S$%Q0\ty\u001b\bK\u0014*D<\u001ex7H\\g\u0018\u001614Xe:C\f\u0004`\u0011_c2?W3\u001bdk*g\u000f.z\t9ln-k\u0012?\fa\fS!\u001d[0\"F";
      i[8] = "}irl4\u000evfc#U\u0000}mgy";
      i[9] = "_,\u001fu\u0010vQ%X}\u0017m\u001c$\u0015<8I\u0001xs^\u0011{`q\u007f]Iz\\\u001eHp\u0017*GpET.z~%SJ\u001du\u0007!z.\u0003W\\%U`MMq&SjL/y&I|\u0017rz\u0004\u007fJ\u0017l\n|@\u007f3,Q\u0002\u0006HL)C\u001a\u0006R:i\n\b^Y+jj=\\[\u001c-\u0005%\tN!";
      i[10] = boolean.class;
      j[10] = "java/lang/Boolean";
      i[11] = void.class;
      j[11] = "java/lang/Void";
      i[12] = "{\b4nX\u0010|\\&& E,J?{Lwz\u000ef\"\u001b z\u000f#\"[\u001e0\t { \u001a\u007f]-d\u0010\u001d+Oe\u001c";
      i[13] = "Nm/p\u0001)\u0004k,)zk\u000f56NA.\tj(p\u000b(\n3S";
      i[14] = "\u0011kipD\u001c\u00198-\u000f\u001dW\u001b](P=QBX\u001fS\"o\u0017g\u0018a'}\u0003n,S7p\"a\t}\"E9Z\rL#\u00151edc\u0018a\u0014y\u000bm\u001b\u0013\u0019;\u0014P$\u00149?\u001fR\u0018HFk\u0013a+w\u0012<\r2\u0000f\u0000~'6Gb\u0015D\u0018k4V\u0003_'c\u0011m%N\u0018u\u0001W\u001arU2\u001dF\u0002x'u\u0015\u0011\u0002\u0000jt\u0001\u0013\u001bq+7\u0005V~";
      i[15] = "\u0003O6\u00078\u0016\u0004\u001b$O@CT\r=\u0012,q\u0005JaJx&\u0002H!K;\u0018HN\"\u0012@\u001a\u0003A=\u00161VC\u001e;u";
      i[16] = "\u0001\\\u0018[j6\u000e@G\fS(R@j\u0010:,Y<\u0019\u0003j(M\r\u0018P99?\u0005^\u00152=AG\u0018\thS\u0000G\\U6\"A\u0004X\u0010S";
      i[17] = "}SNX\u0000\u000b?\u000eBHx\u0004<JIT\u001e\u0013A\fPD\u0019\u0017%N\rH\to";
      i[18] = "#\u007f,B1va\" RItrl-b/n\u001f%)\\(|ago@r\u0012&d.B'ld\"2\u0018I";
      i[19] = "m]\u0000Q\u0012Te\u000eD.\u007f zgmOF\u000ba\u000bf\u0013\u0014\u001aBix\u0011t=eRGK\u0015YBQN_\u0015=B\f\\gv\u0015\\f\u0001Qt-O_WSI&<\\\u0000`@*eyFbW=mk`vV;R\u0007vjH$=TF\\CXAQa~k\n;ggnF.EF\u0005n]\u0004Nv<\u0017\u001d\u001f`]\\IQ\u0004{6\u0005VR\u0005lHG\u0010N_\u0002";
      i[20] = ">M\u000e!\u000fg3]Ne>rn_kuZ`n#\bzTa{QOr\u0003a\u0003";
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "CustomDeathText";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Displays a custom message on your death screen.";
   }

   public enum MioEnum0932 implements MioContract1193 {
      CUSTOM("Custom"),
      RANDOM("Random");

      private final String m$$2ebJhN0E3jBlKrkObuXpUDbLUWsCmunK0OvcEI9MMpBEyWLLyjRweOOAeCntLBIy5ctyulqhtS5XdiVj64T0KOkkgqABKPhEf;

      MioEnum0932(String var3) {
         this.m$$2ebJhN0E3jBlKrkObuXpUDbLUWsCmunK0OvcEI9MMpBEyWLLyjRweOOAeCntLBIy5ctyulqhtS5XdiVj64T0KOkkgqABKPhEf = var3;
      }

      @Override
      public String getName() {
         return this.m$$2ebJhN0E3jBlKrkObuXpUDbLUWsCmunK0OvcEI9MMpBEyWLLyjRweOOAeCntLBIy5ctyulqhtS5XdiVj64T0KOkkgqABKPhEf;
      }

      // $VF: synthetic method
      private static CustomDeathTextModule.MioEnum0932[] m$$j2PLEkQVHCXa7h7xOZyJyuYqz5hSDOrdx9Oah3JTFXNnTBqpG0KfdGjZexnRtlGVaBeAGwNYxi2LDOlgMwip3Nmu1hxLCYwRh() {
         return new CustomDeathTextModule.MioEnum0932[]{CUSTOM, RANDOM};
      }
   }

   public static class VisibilityRule01 implements Predicate {
      private CustomDeathTextModule m$$MWlrsVGrgki6hoiJ6DgV2pkBDAjr8OeXVfjyPXTrcBKPL0wZRcAAhTyYiy5mQa1Uf4zC1n4vakFhwEK4FaMtOKNckXuqILVuq;

      public VisibilityRule01(CustomDeathTextModule var1) {
         this.m$$MWlrsVGrgki6hoiJ6DgV2pkBDAjr8OeXVfjyPXTrcBKPL0wZRcAAhTyYiy5mQa1Uf4zC1n4vakFhwEK4FaMtOKNckXuqILVuq = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$MWlrsVGrgki6hoiJ6DgV2pkBDAjr8OeXVfjyPXTrcBKPL0wZRcAAhTyYiy5mQa1Uf4zC1n4vakFhwEK4FaMtOKNckXuqILVuq.m$$KkvKNwTziNmbvCQh9lkNxizl0m30to5uZUiO2NOd7vYOwJuQCpy9WziiKLRLJEMc4nkDFrIXVCJ3zBu5eWJlRxi3aezvA0ZJs;
         return var2.getValue() == CustomDeathTextModule.MioEnum0932.CUSTOM;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }
}
