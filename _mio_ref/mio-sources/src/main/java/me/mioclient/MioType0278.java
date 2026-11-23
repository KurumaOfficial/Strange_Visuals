package me.mioclient;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import java.util.Collection;
import java.util.List;

public class MioType0278 implements ArgumentType {
   private static final List m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k = List.of(
      "words_with_underscores_any_language", "\u0441\u043b\u043e\u0432\u0430_\u043d\u0430_\u043b\u044e\u0431\u043e\u043c_\u044f\u0437\u044b\u043a\u0435"
   );
   private static int protectionSeed = -2121154070;
   private static final String[] a;
   private static final String[] b;
   private static final long[] c;
   private static final Integer[] d;
   private static final Object[] e;
   private static final String[] f;

   public String parse(StringReader var1, int var2) {
      int var4 = (-1139965885 + (var2 & 3) ^ 0) - (var2 & 65536) ^ 16777216;
      StringReader var3 = var1;
      return MioType1294.readString(var3, var4);
   }

   public String toString(int var1) {
      return recoveredText$0();
   }

   @Override
   public Collection getExamples() {
      return m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k;
   }

   public static MioType0278 fancyString(int var0) {
      return new MioType0278();
   }

   private static void a() {
      e[0] = "6*/gkY(\"5(\tE/?";
      e[1] = "1\u00004/7\u0014:\u000f%`V\u001a1\u0004!:";
      e[2] = "bE\b\u0018L\u007flLO\u0010Kd!M\u0002Q`SxeC\u0019n&@McFIW`Dw\u0013k(9gB\u001e\\A}\u0017Q\u0001\u0010~mSN#lUAF@2g_M\u0017S\u001fg_WdA\u001fDC|Ar2dGJWOMhY^BM4o'=GN#\u0013I{pl\u0019Bv;u\u00118iu[\u0019c8d";
      e[3] = long.class;
      f[3] = "java/lang/Long";
      e[4] = int.class;
      f[4] = "java/lang/Integer";
      e[5] = ".\u0014L<X\u0011 \u001d\u000b4_\nm\u001cFu\b\u0016\u0012\b+<_)u@\u00116w\b/7Q\u0004^0\u0007E\u000e)@G'\u001e5c]0$\u0007S4g\u0015:\u00176(E\u0014\u0019\u0017)\u001e\u0006,\u0006\u001a\u000b#f\u0014w\u0003\u0003\u0018S\u001a'G6+\u0000$*\u0005\u0014\u001eB\u0019\u0016'\u00143_I\u0004!Z4a+1(5;e\u000e\u0010\u0018$iZ";
      e[6] = "O$fH\u001dpF*e\u0001^}^\"l\u0007\u0014vI9%5\u0004mE%l4\u0015~H.y";
      e[7] = "\u0001uu7m\u0003\nzdx\u0010\u001b\u0019}m1";
      e[8] = "(<MS\u00144&5\n[\u0013/k4G\u001a\u0017.u\u0014!\u007f\u0011\u000b4\u0001&r*<\nn/L\n-u\u000e1ID<.iRx.j\u0003+\u0002D(l\u0016! h>\u0019\u0013\rPO\u001a:t\u000b i\u0007.-0\u0014iM\n\"h5r\u0013<\u000bo\u0002I\t>|\u000e2J\u00041*\u0000\u0005M\u000b\u001a\u001dm;M\u001b\u001f*o7O\u0013";
      e[9] = ":l\u0017'#\u0016e6\u0019\u00175\u0018\u0003h\\)7Kd0Wuhv:jYro\u0011ba\u0005-RO>!Wf2\u0010d/g";
      e[10] = "j )aEj)|`e(l9p4BTl5\u007f7\u0019\u0014u=~)iAy:)X\"\u0010(*\u007f1vSl(\u0019evA}$f9bU.T";
      e[11] = "\u001c5\r\u0014A=^\u007f\u0015E~^a?.}\u001fgJ$BvC5[\u0007 hAU| \u001bW\u001b4\u0018\u0007\u0018^\u000f4|\u0007EL7WT\u0019/\u0011\u0001Ul\n\u0016G\u0003hgy\u0015\u00100ak 0V2v|(\"p&wz\u0017Nf:iex\u001dV\fb\u0019\u0004\u0018q.JK~.w>go\u0000\u000f\u0015>|E\u000b?,Dc\u001dz\u0018A\u0007r\u001a(\u007f\u0017F2[!\u0016C\u0005vYG";
      e[12] = "J\u00178\u001b1\u0010J\u0018xF^\b\u0018\f|\u0016^L\u0012\u001f`\n.\u0019\u001e\u00187{eHO\ba\u00121\u000b\u000b\n\u0007F1\u0019\u001a\u0006x\u001a%\rIv";
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "fancyString()";
   }

   static {
      String[] var23 = new String[]{
         "\f\u00f1j\u00d8\u0002\u00ac*H\u00a8%\u00b0\u00b4\u00cc)_\u00bfQ\u00a8Xh\u00ecB\u000b4\u00bb\u00b2\u008bl\u00a4\u0002\u00be\u0096=n\u008f",
         "\u0425\u0498\u04f3\u047d\u04b7\u0084\u04fd\u0414z\u048f\u04b5\u049c\u040f\u04b8G\u04e3\u046b\u0491\u0486\u0425",
         "\u008c\u001cU\u00adp\u00e9,v\u0016\u009c\u00e1\u0018\u009e"
      };
      a = var23;
      String[] var24 = new String[3];
      b = var24;
      long[] var25 = new long[]{
         -1611592088181538605L,
         7771163726269600683L,
         -3994127695061227056L,
         -8391158343404632778L,
         -6784257811086240012L,
         -7592863659471064450L,
         -5285489022346058216L,
         -3817251728127938271L,
         2668486849026151232L,
         -1044263243153117761L,
         -5069441644256930175L,
         8685243545611981229L,
         -6628306594626674235L,
         -2767298621993833365L,
         -9050964804176156617L,
         -2973527804198623762L,
         1006045981207859491L,
         -7564524650631547607L,
         2166536507486091942L,
         -1391019006565152931L
      };
      c = var25;
      Integer[] var26 = new Integer[20];
      d = var26;
      Object[] var27 = new Object[]{
         "6*/gkY(\"5(\tE/?",
         "1\u00004/7\u0014:\u000f%`V\u001a1\u0004!:",
         "bE\b\u0018L\u007flLO\u0010Kd!M\u0002Q`SxeC\u0019n&@McFIW`Dw\u0013k(9gB\u001e\\A}\u0017Q\u0001\u0010~mSN#lUAF@2g_M\u0017S\u001fg_WdA\u001fDC|Ar2dGJWOMhY^BM4o'=GN#\u0013I{pl\u0019Bv;u\u00118iu[\u0019c8d",
         long.class,
         int.class,
         ".\u0014L<X\u0011 \u001d\u000b4_\nm\u001cFu\b\u0016\u0012\b+<_)u@\u00116w\b/7Q\u0004^0\u0007E\u000e)@G'\u001e5c]0$\u0007S4g\u0015:\u00176(E\u0014\u0019\u0017)\u001e\u0006,\u0006\u001a\u000b#f\u0014w\u0003\u0003\u0018S\u001a'G6+\u0000$*\u0005\u0014\u001eB\u0019\u0016'\u00143_I\u0004!Z4a+1(5;e\u000e\u0010\u0018$iZ",
         "O$fH\u001dpF*e\u0001^}^\"l\u0007\u0014vI9%5\u0004mE%l4\u0015~H.y",
         "\u0001uu7m\u0003\nzdx\u0010\u001b\u0019}m1",
         "(<MS\u00144&5\n[\u0013/k4G\u001a\u0017.u\u0014!\u007f\u0011\u000b4\u0001&r*<\nn/L\n-u\u000e1ID<.iRx.j\u0003+\u0002D(l\u0016! h>\u0019\u0013\rPO\u001a:t\u000b i\u0007.-0\u0014iM\n\"h5r\u0013<\u000bo\u0002I\t>|\u000e2J\u00041*\u0000\u0005M\u000b\u001a\u001dm;M\u001b\u001f*o7O\u0013",
         ":l\u0017'#\u0016e6\u0019\u00175\u0018\u0003h\\)7Kd0Wuhv:jYro\u0011ba\u0005-RO>!Wf2\u0010d/g",
         "j )aEj)|`e(l9p4BTl5\u007f7\u0019\u0014u=~)iAy:)X\"\u0010(*\u007f1vSl(\u0019evA}$f9bU.T",
         "\u001c5\r\u0014A=^\u007f\u0015E~^a?.}\u001fgJ$BvC5[\u0007 hAU| \u001bW\u001b4\u0018\u0007\u0018^\u000f4|\u0007EL7WT\u0019/\u0011\u0001Ul\n\u0016G\u0003hgy\u0015\u00100ak 0V2v|(\"p&wz\u0017Nf:iex\u001dV\fb\u0019\u0004\u0018q.JK~.w>go\u0000\u000f\u0015>|E\u000b?,Dc\u001dz\u0018A\u0007r\u001a(\u007f\u0017F2[!\u0016C\u0005vYG",
         "J\u00178\u001b1\u0010J\u0018xF^\b\u0018\f|\u0016^L\u0012\u001f`\n.\u0019\u001e\u00187{eHO\ba\u00121\u000b\u000b\n\u0007F1\u0019\u001a\u0006x\u001a%\rIv"
      };
      e = var27;
      String[] var28 = new String[13];
      var28[3] = "java/lang/Long";
      var28[4] = "java/lang/Integer";
      f = var28;
   }

   // Recovered synthetic delegation, including its captured protection key.
   public java.lang.Object parse(com.mojang.brigadier.StringReader arg0) {
      return this.parse(arg0, 1756828120);
   }
}
