package me.mioclient;

import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Field;
import java.util.Properties;
import net.fabricmc.loader.api.FabricLoader;

public class MioType0208 {
   private static boolean m$$oppCw9G7ZZlV1Vc5iJWePrCcLKvZ6ROjPTM8YC5LdzQ6X4oaAf9FBA8mWOPMRAMrrh2ZOiNnLMsHiegEllaKsgLyBDK7HegoQ = false;
   private static int protectionSeed = -695288768;
   private static final long[] a;
   private static final Integer[] b;
   private static final long[] c;
   private static final Long[] d;
   private static final Object[] e;
   private static final String[] f;

   public static void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(Module var0) {
      Class var6 = var0.getClass();

      for (Field var4 : var6.getDeclaredFields()) {
         Field var7 = var4;
         if (m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var7)) {
            boolean var9 = true;
            Field var8 = var4;
            var8.setAccessible(var9);

            try {
               Module var11 = var0;
               Field var10 = var4;
               MioType0042 var10001 = (MioType0042)var10.get(var11);
               int var14 = -450665252;
               MioType0042 var13 = var10001;
               Module var12 = var0;
               var12.unregister(var13, var14);
            } catch (IllegalAccessException var16) {
               var16.printStackTrace();
            }
         }
      }
   }

   public static boolean m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(Class var0) {
      int var1 = 2114919889;
      if (m$$UY0aeVhlEXJpKgnlDHObMLDNPeY2IuAJDQFCqbzn6xDb95Z8iuSmv9rgihE7VJQ4K23NenvDVXFwpBk59JzE8Cbi6e0cjO2lJ(var1)) {
         Class var2 = var0;
         if (m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((AnnotatedElement)var2)) {
            return true;
         }
      }

      return false;
   }

   public static boolean m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(Enum var0, int var1) {
      try {
         int var3 = (int)(2120069286L ^ var1 >>> 8);
         if (m$$UY0aeVhlEXJpKgnlDHObMLDNPeY2IuAJDQFCqbzn6xDb95Z8iuSmv9rgihE7VJQ4K23NenvDVXFwpBk59JzE8Cbi6e0cjO2lJ(var3)) {
            Enum var4 = var0;
            Class var10000 = var4.getDeclaringClass();
            Enum var5 = var0;
            String var7 = var5.name();
            Class var6 = var10000;
            Field var8 = var6.getDeclaredField(var7);
            if (m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((AnnotatedElement)var8)) {
               return true;
            }
         }

         return false;
      } catch (NoSuchFieldException var9) {
         return false;
      }
   }

   public static boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Field var0) {
      int var1 = 2114919889;
      if (m$$UY0aeVhlEXJpKgnlDHObMLDNPeY2IuAJDQFCqbzn6xDb95Z8iuSmv9rgihE7VJQ4K23NenvDVXFwpBk59JzE8Cbi6e0cjO2lJ(var1)) {
         Field var2 = var0;
         if (m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((AnnotatedElement)var2)) {
            return true;
         }
      }

      return false;
   }

   public static boolean m$$UY0aeVhlEXJpKgnlDHObMLDNPeY2IuAJDQFCqbzn6xDb95Z8iuSmv9rgihE7VJQ4K23NenvDVXFwpBk59JzE8Cbi6e0cjO2lJ(int var0) {
      return !m$$oppCw9G7ZZlV1Vc5iJWePrCcLKvZ6ROjPTM8YC5LdzQ6X4oaAf9FBA8mWOPMRAMrrh2ZOiNnLMsHiegEllaKsgLyBDK7HegoQ;
   }

   private static boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(AnnotatedElement var0) {
      Class<MioContract0521> var2 = MioContract0521.class;
      AnnotatedElement var1 = var0;
      return var1.isAnnotationPresent(var2);
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   private static void a() {
      e[0] = "W\u0001\u0019\faOY\b^\u0004fT\u0014\t\u0013E>N@\u0005].KQ},\u0002\u0016GDt\u000ea78\u0016\\\fT$DSp\nb-FJM\u0011\u0001(]Zr]fTycv \u0007\u0011{jM4|2Kf\rRv\u0016\u007f\u0018t+d%NyKTU\u001bog\u007fT^7;al\f^4YDv>c\u001bEI}Qf\u0000l";
      e[1] = int.class;
      f[1] = "java/lang/Integer";
      e[2] = boolean.class;
      f[2] = "java/lang/Boolean";
      e[3] = "X>\u0018eO3S1\t*\u0013:T3\u000bg\u0015qs1\u0000k\u0015>F:\nA\r:_:\u0000p";
      e[4] = "x^V.cosQGa\u000eosLS";
      e[5] = "0\u0001\nPI\n;\u000e\u001b\u001f\"\b/\r";
      e[6] = "\u007f\u001a\u0011d7Mt\u0015\u0000+JUg\u0012\tb";
      e[7] = "E\nuID\u001fN\u0005d\u0006\u0018\u0016I\u0007fK\u001e]i\u0002fD\u000e";
      e[8] = "9\u0017i}\u000e47\u001e.u\t/z\u001fc4\"\u0018#7\"|,m\u001b\u001f\u0002#\u000b\u001c;\u0016\u0016v)cb5#{\u001e\n&E0dR56\u0001/F.\u001e\u001a\u0014!W%\u0014\u0016E2z%\u0014\f6 z\u0006\b'\u0013\u0013W&\f\u0011\u0005.(*\u0012\u0005\u0010,Q-lf\u0015/FQ\u0002 \"\r|\u0000=`'p]+>\u0000K\u0002]&";
      e[9] = long.class;
      f[9] = "java/lang/Long";
      e[10] = "\u0002\u001eib%P\u000e\tt/.RB\u0017r-'T\u001eU|<*\u001f*\u001a\u007f>*R \u0014|(&C";
      e[11] = "PAzx0w%aqw!8Xybp(q0";
      e[12] = "5WV[\u000e\u0013>XG\u0014s\u0006,BEW";
      e[13] = "~[P<XP`SJs&W{JC/\u0002LqI";
      e[14] = "pu\u001aN\u0005\u0012{z\u000b\u0001d\u001cpq\u000f[";
      e[15] = "r WY\u0016!\u0007\u0000\\V\u0007n[\t[T\u0005#]B{Q\u0005,MW";
      e[16] = "S\u001c#)6;]\u0015d!1 \u0010\u0014)`\u001e\u0004\rHO\u000276lAC\u0001o7P.t,1gK@y\b\b7r\u0015o\u0016;8\u000b\u0011Fr%\u001aP\u0015i<k\u0000}\u0016o6jbu\u0016u 1?v4C\u00161!\u0006L|#\u0015a]2:\u0014jdO*:\u000e\u001c$\u00068b\u0005\r'f\r`\u0007:`\t\u00155\u0012\u0007";
      e[17] = "\u0000WT,47\u000e^\u0013$3,C_^em\u000f#h\u000e\u001bn9(XC6na_\u0000\u0012*\u0011\"\u0007B.\u000f\u000b7^w2\u0006\u0015(\u001fU\t\u000f.1\u0014\u007f6\"4\u00157B\u00114\u00076UZJ2i0)^H\u0010<\r\u0019f<u\u001c3\"Q\u001e1\u001bj7a\"\u0004\u0005\b$jC\u0007\u0014\u0013\"\nL&, \u0000]\u001d\b9";
      e[18] = void.class;
      f[18] = "java/lang/Void";
      e[19] = "1S$!\u001f\f:\\5nx\f7W5!]!8Q73B%#Q70E\t4\\";
      e[20] = "Wy7FM\rW'0L'\u0001\u0001>\u001dGL\n\u00058<Fi\u000f\u0001&=Q'\u0004V+lQ\u0017P\\?**";
      e[21] = "\u0005'XWymR+I_\t,\tmHJh*\u0013z_%b?\fx\u0014^km\u000b-%_8(\u000ff\u0015Ifmo.X\u0019p?\u0012mY\u00199Q";
      e[22] = "\u0007s>'t@P1z<\u0014[F@b<sFTue=rbGd\u007f7rF=2?<xP^2a;r:\u0004t8#zGGu8j\u0014";
      e[23] = "0\u0013DgIiq\u0000Xe.:u\u000f_<U\u0016c\u0014Q\"C\u001ce\t[X\u00126~MQfS%bO6aSku\u001cK\"Rk<r";
      e[24] = "|C=9t\txD>\"\u00178\u0006\u0004W\u0017v\u0001-\u001f;\u001c*S<<Y\u0002(3\u001b\u001bb=rR\u007f<a4fR\u001b<<&^13\"V{h3\u000b1o-j\u000e\u0000BlzY\u0007\f\u001bI<[\u0010\u001b\u0013[\u001aO\u0011\u001d,7\fS\u000f\u0002Cd<e\u0004~?a\u001bG,,EW\u001dW\u0001\b;v\u007fW\u001a\"0FF)\u0004&\u0003}*s\u00178\u0002\u0006<&\u0013\"\r6*xVB";
      e[25] = "\u00060:\u0010\u001c\u000bB.>^b\u0005T \u001c\u000b\u001f\fR<\u0011\u0018\r\u0017\\1>\u001e\u0019j\u0000!d\u001b\f\u0017C dRbUG,8\u001d\u0006\u0003A$gb";
      e[26] = "Kq\u0004Hxm\u000e#\u0007\u0016Bu\u001b42B)c\r3\u001aC&cvq\u0006\u0015;`\u000b2\u0007\u0015r\u000e\u001d,\u0011\u0014 6F+\tPB";
      e[27] = "\u00065FZdQ\u00025D\u0004\t\u0006T4D55\u0001OnN\u000bt\u0012Sl)";
      e[28] = "%6\u001bKR|`d\u0018\u0015hpusdCVm s[A\u0015fu\u000f\r\u0014\u001a'd0\u000fW\u0011r\u0018";
      e[29] = "Lc@~7/HcB Zq\u001a{c|1z\u001e}Nw5U\u0013nTjZ%LaC{9%\u0012fI\u0011";
      e[30] = "\u0011j\u001c^Oj\u001f3\u00110Q7TW?\b]v&j\n}dY\u0000I\u0001VPW8M\u0004upW>R\u0003a\u000eZ\u0005C,|mU3s\u0004BR%\bF\u0004\u0001\tIHk\u0013kQeIp\u0001QTVGT,i\bXB1(]Re4T>~Kc2iS\u0001vi5:%ZU%\u00152\u0005Rs!\u001cHnJ\u0005b\u0018{^\\['x3\u0013\fMu\u0005p\u0012\f\u0004\u001b";
      e[31] = "{/\u0006Z$%uv\u000b4:x>\u00134e4\u0006/)(R>4q&\u0014U\"\u001aC\u0016\u0011x%\b|s\u0019Ie\u0018Y\u0016\bx9,{7\u000b}\u0014;W6OU#)@w\t\r ?@~+Q\u001a\u001fC\rLo#ko.+^2\u0013I>-d\u0006\u000ew\t\u001fW\r/W(-H\u0004:l4K\u000b\u0019\u001es\nt\u000e%no/\u000eYg*tOMIc-|2\u000eHcd\u0012";
      e[32] = "V\\y#o,V\u0002~)\u0005 \u0000\u001bS\"n+\u0004\u001dr#K.\u0000\u0003sO9.\u001fXxqx=\u0003Z\u001fr<0\f]|7n3Rg";
      e[33] = " l7QH^.5:?V\u0003eP\u0005nX}tj\u0019YRO*e%^Na\u0018U sIs'0(B\tc\u0002U9sUW t:vx@\fu~^OR\u001b48\u0006LD\u001b=\u001aZvd\u0018N}dO\u00104m\u001aU^h\u0012}\u001coju,J.\\aT\fk\u001cChA7wz\u0000ue(IE\u0002\nP(6&GXSv\f|B\u000fV'q?C\u000f\u001fI";
      e[34] = "\u0011\u000b\u0011t!\u0017N\u0010Oe\u001f\u0014L\u0010tdx\u0003L\u0016P\u007fr\u0000!]Inn\u000b\u0019\u0017\u0012~~{";
      e[35] = "\u0006AW\u0011iZL\u001aG\u0001\u0019\rZX'\t'\u0010\u000fX\u0018\u000bd\u001bZ$N^kZK\u001bL\u001d`\u000f7";
      e[36] = "x\u0004\f\u0007\u0004z~AW\u0001:an\u001cV\u0003ae}\u0016S#@p\u007f\u00100\u0014^s)\u001f\bOYkm}";
      e[37] = "-x#g7Wif')IY\u007fh\u0000s2J{r*xI\t~v3k(M`r}\u0015";
   }

   static {
      long[] var37 = new long[]{
         8951062969522970791L,
         -3444068709946993851L,
         4615191233574223855L,
         -3211254917646333151L,
         -5608440029656396515L,
         -3049880288556649251L,
         7391427085065558424L,
         929473165515279999L,
         8356558208559310486L,
         -4949583574839864865L,
         -8696738537416530139L,
         1117750261373423690L,
         -4829473306686019378L,
         2309013668442123406L,
         -161397604124643609L,
         3360954013329427739L,
         -7195459878225086119L,
         827637661560482604L,
         7199236384078420323L,
         -8933245039513825998L,
         -327701640032190552L,
         -7391698799772438883L,
         -1205092271594941133L,
         -2972765634870902617L
      };
      a = var37;
      Integer[] var38 = new Integer[24];
      b = var38;
      long[] var39 = new long[]{-3437170139657133561L, 4591666842328970438L};
      c = var39;
      Long[] var40 = new Long[2];
      d = var40;
      Object[] var41 = new Object[]{
         "W\u0001\u0019\faOY\b^\u0004fT\u0014\t\u0013E>N@\u0005].KQ},\u0002\u0016GDt\u000ea78\u0016\\\fT$DSp\nb-FJM\u0011\u0001(]Zr]fTycv \u0007\u0011{jM4|2Kf\rRv\u0016\u007f\u0018t+d%NyKTU\u001bog\u007fT^7;al\f^4YDv>c\u001bEI}Qf\u0000l",
         int.class,
         boolean.class,
         "X>\u0018eO3S1\t*\u0013:T3\u000bg\u0015qs1\u0000k\u0015>F:\nA\r:_:\u0000p",
         "x^V.cosQGa\u000eosLS",
         "0\u0001\nPI\n;\u000e\u001b\u001f\"\b/\r",
         "\u007f\u001a\u0011d7Mt\u0015\u0000+JUg\u0012\tb",
         "E\nuID\u001fN\u0005d\u0006\u0018\u0016I\u0007fK\u001e]i\u0002fD\u000e",
         "9\u0017i}\u000e47\u001e.u\t/z\u001fc4\"\u0018#7\"|,m\u001b\u001f\u0002#\u000b\u001c;\u0016\u0016v)cb5#{\u001e\n&E0dR56\u0001/F.\u001e\u001a\u0014!W%\u0014\u0016E2z%\u0014\f6 z\u0006\b'\u0013\u0013W&\f\u0011\u0005.(*\u0012\u0005\u0010,Q-lf\u0015/FQ\u0002 \"\r|\u0000=`'p]+>\u0000K\u0002]&",
         long.class,
         "\u0002\u001eib%P\u000e\tt/.RB\u0017r-'T\u001eU|<*\u001f*\u001a\u007f>*R \u0014|(&C",
         "PAzx0w%aqw!8Xybp(q0",
         "5WV[\u000e\u0013>XG\u0014s\u0006,BEW",
         "~[P<XP`SJs&W{JC/\u0002LqI",
         "pu\u001aN\u0005\u0012{z\u000b\u0001d\u001cpq\u000f[",
         "r WY\u0016!\u0007\u0000\\V\u0007n[\t[T\u0005#]B{Q\u0005,MW",
         "S\u001c#)6;]\u0015d!1 \u0010\u0014)`\u001e\u0004\rHO\u000276lAC\u0001o7P.t,1gK@y\b\b7r\u0015o\u0016;8\u000b\u0011Fr%\u001aP\u0015i<k\u0000}\u0016o6jbu\u0016u 1?v4C\u00161!\u0006L|#\u0015a]2:\u0014jdO*:\u000e\u001c$\u00068b\u0005\r'f\r`\u0007:`\t\u00155\u0012\u0007",
         "\u0000WT,47\u000e^\u0013$3,C_^em\u000f#h\u000e\u001bn9(XC6na_\u0000\u0012*\u0011\"\u0007B.\u000f\u000b7^w2\u0006\u0015(\u001fU\t\u000f.1\u0014\u007f6\"4\u00157B\u00114\u00076UZJ2i0)^H\u0010<\r\u0019f<u\u001c3\"Q\u001e1\u001bj7a\"\u0004\u0005\b$jC\u0007\u0014\u0013\"\nL&, \u0000]\u001d\b9",
         void.class,
         "1S$!\u001f\f:\\5nx\f7W5!]!8Q73B%#Q70E\t4\\",
         "Wy7FM\rW'0L'\u0001\u0001>\u001dGL\n\u00058<Fi\u000f\u0001&=Q'\u0004V+lQ\u0017P\\?**",
         "\u0005'XWymR+I_\t,\tmHJh*\u0013z_%b?\fx\u0014^km\u000b-%_8(\u000ff\u0015Ifmo.X\u0019p?\u0012mY\u00199Q",
         "\u0007s>'t@P1z<\u0014[F@b<sFTue=rbGd\u007f7rF=2?<xP^2a;r:\u0004t8#zGGu8j\u0014",
         "0\u0013DgIiq\u0000Xe.:u\u000f_<U\u0016c\u0014Q\"C\u001ce\t[X\u00126~MQfS%bO6aSku\u001cK\"Rk<r",
         "|C=9t\txD>\"\u00178\u0006\u0004W\u0017v\u0001-\u001f;\u001c*S<<Y\u0002(3\u001b\u001bb=rR\u007f<a4fR\u001b<<&^13\"V{h3\u000b1o-j\u000e\u0000BlzY\u0007\f\u001bI<[\u0010\u001b\u0013[\u001aO\u0011\u001d,7\fS\u000f\u0002Cd<e\u0004~?a\u001bG,,EW\u001dW\u0001\b;v\u007fW\u001a\"0FF)\u0004&\u0003}*s\u00178\u0002\u0006<&\u0013\"\r6*xVB",
         "\u00060:\u0010\u001c\u000bB.>^b\u0005T \u001c\u000b\u001f\fR<\u0011\u0018\r\u0017\\1>\u001e\u0019j\u0000!d\u001b\f\u0017C dRbUG,8\u001d\u0006\u0003A$gb",
         "Kq\u0004Hxm\u000e#\u0007\u0016Bu\u001b42B)c\r3\u001aC&cvq\u0006\u0015;`\u000b2\u0007\u0015r\u000e\u001d,\u0011\u0014 6F+\tPB",
         "\u00065FZdQ\u00025D\u0004\t\u0006T4D55\u0001OnN\u000bt\u0012Sl)",
         "%6\u001bKR|`d\u0018\u0015hpusdCVm s[A\u0015fu\u000f\r\u0014\u001a'd0\u000fW\u0011r\u0018",
         "Lc@~7/HcB Zq\u001a{c|1z\u001e}Nw5U\u0013nTjZ%LaC{9%\u0012fI\u0011",
         "\u0011j\u001c^Oj\u001f3\u00110Q7TW?\b]v&j\n}dY\u0000I\u0001VPW8M\u0004upW>R\u0003a\u000eZ\u0005C,|mU3s\u0004BR%\bF\u0004\u0001\tIHk\u0013kQeIp\u0001QTVGT,i\bXB1(]Re4T>~Kc2iS\u0001vi5:%ZU%\u00152\u0005Rs!\u001cHnJ\u0005b\u0018{^\\['x3\u0013\fMu\u0005p\u0012\f\u0004\u001b",
         "{/\u0006Z$%uv\u000b4:x>\u00134e4\u0006/)(R>4q&\u0014U\"\u001aC\u0016\u0011x%\b|s\u0019Ie\u0018Y\u0016\bx9,{7\u000b}\u0014;W6OU#)@w\t\r ?@~+Q\u001a\u001fC\rLo#ko.+^2\u0013I>-d\u0006\u000ew\t\u001fW\r/W(-H\u0004:l4K\u000b\u0019\u001es\nt\u000e%no/\u000eYg*tOMIc-|2\u000eHcd\u0012",
         "V\\y#o,V\u0002~)\u0005 \u0000\u001bS\"n+\u0004\u001dr#K.\u0000\u0003sO9.\u001fXxqx=\u0003Z\u001fr<0\f]|7n3Rg",
         " l7QH^.5:?V\u0003eP\u0005nX}tj\u0019YRO*e%^Na\u0018U sIs'0(B\tc\u0002U9sUW t:vx@\fu~^OR\u001b48\u0006LD\u001b=\u001aZvd\u0018N}dO\u00104m\u001aU^h\u0012}\u001coju,J.\\aT\fk\u001cChA7wz\u0000ue(IE\u0002\nP(6&GXSv\f|B\u000fV'q?C\u000f\u001fI",
         "\u0011\u000b\u0011t!\u0017N\u0010Oe\u001f\u0014L\u0010tdx\u0003L\u0016P\u007fr\u0000!]Inn\u000b\u0019\u0017\u0012~~{",
         "\u0006AW\u0011iZL\u001aG\u0001\u0019\rZX'\t'\u0010\u000fX\u0018\u000bd\u001bZ$N^kZK\u001bL\u001d`\u000f7",
         "x\u0004\f\u0007\u0004z~AW\u0001:an\u001cV\u0003ae}\u0016S#@p\u007f\u00100\u0014^s)\u001f\bOYkm}",
         "-x#g7Wif')IY\u007fh\u0000s2J{r*xI\t~v3k(M`r}\u0015"
      };
      e = var41;
      String[] var42 = new String[38];
      var42[1] = "java/lang/Integer";
      var42[2] = "java/lang/Boolean";
      var42[9] = "java/lang/Long";
      var42[18] = "java/lang/Void";
      f = var42;
      String[] var43 = new String[]{"mio.allowExperimental", "--mio-allow-experimental", "true", "mio.allowExperimental"};
      String[] var16 = var43;
      FabricLoader var10000 = FabricLoader.getInstance();
      boolean var30 = true;
      FabricLoader var29 = var10000;

      for (String var26 : var29.getLaunchArguments(var30)) {
         if (var16[1].equals(var26)) {
            m$$oppCw9G7ZZlV1Vc5iJWePrCcLKvZ6ROjPTM8YC5LdzQ6X4oaAf9FBA8mWOPMRAMrrh2ZOiNnLMsHiegEllaKsgLyBDK7HegoQ = true;
            break;
         }
      }

      Properties var44 = System.getProperties();
      String var32 = var16[0];
      Properties var31 = var44;
      if (var31.get(var32) != null) {
         String var45 = var16[2];
         Properties var10001 = System.getProperties();
         String var34 = var16[3];
         Properties var33 = var10001;
         String var36 = (String)var33.get(var34);
         String var35 = var45;
         if (var35.equalsIgnoreCase(var36)) {
            m$$oppCw9G7ZZlV1Vc5iJWePrCcLKvZ6ROjPTM8YC5LdzQ6X4oaAf9FBA8mWOPMRAMrrh2ZOiNnLMsHiegEllaKsgLyBDK7HegoQ = true;
         }
      }
   }
}
