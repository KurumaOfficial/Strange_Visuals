package me.mioclient;

import com.mojang.brigadier.LiteralMessage;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import java.awt.Color;

public class MioType0338 implements ArgumentType {
   private static final LiteralMessage m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5;
   private static int protectionSeed = 1300849572;
   private static final long[] a;
   private static final Integer[] b;
   private static final Object[] c;
   private static final String[] d;

   public Color parse(StringReader var1, int var2) {
      try {

      try {
         StringReader var4 = var1;
         if (var4.peek()
            == (((-1910726786 + (protectionSeed ^ var2) ^ 23) >>> 10 | (-1910726786 + (protectionSeed ^ var2) ^ 23) << 22) - (var2 << 20) ^ 162606196)) {
            StringReader var5 = var1;
            var5.skip();
         }

         StringReader var6 = var1;
         String var3 = var6.readString();
         String var7 = var3;
         return var7.isEmpty()
            ? Color.white
            : MioType1030.m$$lGuulQ6vEza3s83gVqtV7SGSP3ZUVakhu5bJzZV1MYjZUegL6HA8dsQ1X5IA6hLsYMF32lRku8AEHhwmDKzo15BLUdynLAONx(var3);
      } catch (Exception var9) {
         SimpleCommandExceptionType var8 = new SimpleCommandExceptionType(
            m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5
         );
         throw var8.create();
      }
   
      } catch (Throwable $sourceException19) {
         throw me.mioclient.portable.SourceExceptions.<RuntimeException>propagate($sourceException19);
      }
}

   private static Exception a(Exception var0) {
      return var0;
   }

   private static void a() {
      c[0] = "n\u0012\u0014sW\u001a`\u001bS{P\u0001-\u001a\u001e:{6t2_ruCL\u001a\u007f-R2l\u0013kxpM50^uG$q@Mj\u000b\u001ba\u0004RHw0M\u0011\\Y|:A@Ot|:[3]t_&p\u0016nY\u007f\"F\u0000S&s<R\u0015Q_tB1\u0010RH\b,w'prY\u00137\"\rSr\u0010WN\u007fS\u007f";
      c[1] = long.class;
      d[1] = "java/lang/Long";
      c[2] = int.class;
      d[2] = "java/lang/Integer";
      c[3] = "\u0011D\bc*J\u0018J\u000b*iG\u0000B\u0002,#L\u0017YK\u001e3W\u001bE\u0002\u001f\"D\u0016N\u0017";
      c[4] = void.class;
      d[4] = "java/lang/Void";
      c[5] = "y]e]'TrRt\u0012ZLaU}[";
      c[6] = char.class;
      d[6] = "java/lang/Character";
      c[7] = "\u001c\u0017h~1&\u0015\u0019k7r+\r\u0011b18 \u001a\n+5$*\u001a\bq93'\fVV919\u0013\u001dF?1$\u001e\u0016a\u0015$*\u001a\bq93'+\u0001u5";
      c[8] = "\u0015YQO? \u001cWR\u0006|-\u0004_[\u00006&\u0013D\u0012\u0004*,\u0013FH\b=!\u0005\u0018\u007f\u000e?\"\u0017XX2+!\u0002WD$*,\u0013FH\b=!";
      c[9] = boolean.class;
      d[9] = "java/lang/Boolean";
      c[10] = "[5J~4UU<\rv3N\u0018=@7\u001e{d:\u0002c9m_4\u0012_/o{\u0017\u000b^)[P5Rt\u001f\r\u000f;\u0000v'mU!UkkBT1\u0017 8Ba:/I8lO\u001cW@oJr\u001a\u0002u-\rn\u001a*#\u0015yoa(\\:o\u007f\u001fVW,`B8U}1Pc\u001f\u000bpitw4\nxh";
      c[11] = ")ot\u001aiF4z,8(K,|";
      c[12] = "\u0011\u0006\u001c(\u0010$\u001a\t\rgq*\u0011\u0002\t=";
      c[13] = "*\u000bPog\u0007`\nSz\u000e\u0011}VA\u001e2\u0004/\n\u001cql\rw_\"";
      c[14] = "{g>\u0004n4}<c\u001b_=-%{\u0012_\u007ft-q\u001615u.d\u007ff (!f\u0007e*/o\u0000Od.\".c\u0016$$(_";
      c[15] = "KDQH\u0005\t\u0007KEC~\u0005\fHRF\u0013nK@B\u0002E\u0017\n\\R^~";
      c[16] = "(\u000erg\u0007hb\u001c#za5h=yb\u001d%\u0013N}&\u0003%i\u0014u|\u000bT";
      c[17] = "\\\u0014\u001b9<j\u0016\u0015\u0018,U\u007f\u0005E\u0011HnmYE\u0013p15\tMi";
      c[18] = "8\u0019c8&\u0018r\u0018`-O\fo@}\u00123\fcO~It\blTwu>\u001a=I\u0011";
      c[19] = "\u0011\n>\u0005C\u0004\u0003\n]8j\u0003-9<\u0001A\u0018A2`SP;#,b3w\u001c\u0018\u00138R\u0013;\u001b\u001a,Rw;F\b\u00141_%,U\"3g6\u0015\u0003 \u000elE\u0016T\u0013\u0007`\u001c3\u0012\u0011\u0010w\u0014!4\u0005\u0011q+M\"\u0019\u000fnD\u001e\u0012/\u0004\u00128\u001b5\r,@B-3\u001d\u0001d<\fQ\u001d\u001aN7<h%\u0001K\u0014@\u0011/\u0003V{E\r1\u0014H\u0003F\u00076Z.";
   }

   static {
      long[] var16 = new long[]{
         -4470964200880161457L,
         -4432129256554434078L,
         1288842434806647185L,
         53673954162027454L,
         452400478887796915L,
         4207890801701889655L,
         4483357975368552666L,
         4958214386973951890L,
         8841843638623513159L,
         -2941040750230593411L,
         8655679422616445246L
      };
      a = var16;
      Integer[] var17 = new Integer[11];
      b = var17;
      Object[] var18 = new Object[]{
         "n\u0012\u0014sW\u001a`\u001bS{P\u0001-\u001a\u001e:{6t2_ruCL\u001a\u007f-R2l\u0013kxpM50^uG$q@Mj\u000b\u001ba\u0004RHw0M\u0011\\Y|:A@Ot|:[3]t_&p\u0016nY\u007f\"F\u0000S&s<R\u0015Q_tB1\u0010RH\b,w'prY\u00137\"\rSr\u0010WN\u007fS\u007f",
         long.class,
         int.class,
         "\u0011D\bc*J\u0018J\u000b*iG\u0000B\u0002,#L\u0017YK\u001e3W\u001bE\u0002\u001f\"D\u0016N\u0017",
         void.class,
         "y]e]'TrRt\u0012ZLaU}[",
         char.class,
         "\u001c\u0017h~1&\u0015\u0019k7r+\r\u0011b18 \u001a\n+5$*\u001a\bq93'\fVV919\u0013\u001dF?1$\u001e\u0016a\u0015$*\u001a\bq93'+\u0001u5",
         "\u0015YQO? \u001cWR\u0006|-\u0004_[\u00006&\u0013D\u0012\u0004*,\u0013FH\b=!\u0005\u0018\u007f\u000e?\"\u0017XX2+!\u0002WD$*,\u0013FH\b=!",
         boolean.class,
         "[5J~4UU<\rv3N\u0018=@7\u001e{d:\u0002c9m_4\u0012_/o{\u0017\u000b^)[P5Rt\u001f\r\u000f;\u0000v'mU!UkkBT1\u0017 8Ba:/I8lO\u001cW@oJr\u001a\u0002u-\rn\u001a*#\u0015yoa(\\:o\u007f\u001fVW,`B8U}1Pc\u001f\u000bpitw4\nxh",
         ")ot\u001aiF4z,8(K,|",
         "\u0011\u0006\u001c(\u0010$\u001a\t\rgq*\u0011\u0002\t=",
         "*\u000bPog\u0007`\nSz\u000e\u0011}VA\u001e2\u0004/\n\u001cql\rw_\"",
         "{g>\u0004n4}<c\u001b_=-%{\u0012_\u007ft-q\u001615u.d\u007ff (!f\u0007e*/o\u0000Od.\".c\u0016$$(_",
         "KDQH\u0005\t\u0007KEC~\u0005\fHRF\u0013nK@B\u0002E\u0017\n\\R^~",
         "(\u000erg\u0007hb\u001c#za5h=yb\u001d%\u0013N}&\u0003%i\u0014u|\u000bT",
         "\\\u0014\u001b9<j\u0016\u0015\u0018,U\u007f\u0005E\u0011HnmYE\u0013p15\tMi",
         "8\u0019c8&\u0018r\u0018`-O\fo@}\u00123\fcO~It\blTwu>\u001a=I\u0011",
         "\u0011\n>\u0005C\u0004\u0003\n]8j\u0003-9<\u0001A\u0018A2`SP;#,b3w\u001c\u0018\u00138R\u0013;\u001b\u001a,Rw;F\b\u00141_%,U\"3g6\u0015\u0003 \u000elE\u0016T\u0013\u0007`\u001c3\u0012\u0011\u0010w\u0014!4\u0005\u0011q+M\"\u0019\u000fnD\u001e\u0012/\u0004\u00128\u001b5\r,@B-3\u001d\u0001d<\fQ\u001d\u001aN7<h%\u0001K\u0014@\u0011/\u0003V{E\r1\u0014H\u0003F\u00076Z."
      };
      c = var18;
      String[] var19 = new String[20];
      var19[1] = "java/lang/Long";
      var19[2] = "java/lang/Integer";
      var19[4] = "java/lang/Void";
      var19[6] = "java/lang/Character";
      var19[9] = "java/lang/Boolean";
      d = var19;
      String var12 = "Invalid color provided.";
      m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5 = new LiteralMessage(var12);
   }

   // Recovered synthetic delegation, including its captured protection key.
   public java.lang.Object parse(com.mojang.brigadier.StringReader arg0) {
      return this.parse(arg0, -81929102);
   }
}
