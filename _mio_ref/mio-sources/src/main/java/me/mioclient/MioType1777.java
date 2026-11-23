package me.mioclient;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.minecraft.block.AbstractRailBlock;
import net.minecraft.block.AbstractSignBlock;
import net.minecraft.block.BannerBlock;
import net.minecraft.block.BedBlock;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.CarpetBlock;
import net.minecraft.block.ConcretePowderBlock;
import net.minecraft.block.DoorBlock;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.block.SlabBlock;
import net.minecraft.block.StainedGlassBlock;
import net.minecraft.block.StainedGlassPaneBlock;
import net.minecraft.block.TrapdoorBlock;
import net.minecraft.registry.DefaultedRegistry;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.entry.RegistryEntry.Reference;
import net.minecraft.util.Identifier;
import net.minecraft.util.crash.CrashException;

public class MioType1777 implements MioContract1524 {
   private static final Map m$$YAFqEmkdGEnFKXUjm8VQOMWS7WXRsO5EjtknJDdEbqA6L8054AtJq3J0bPwQccTozhTfn6mrCV6zn3BJoKCsXcJNGeXJoEylk = new HashMap();
   private static int protectionSeed = 660352645;
   private static final String[] a;
   private static final String[] b;
   private static final Object[] e;
   private static final String[] f;

   @Override
   public Collection m$$AP31BFhbR8NE0cnWyhn3u9tLWcLlbRdl5hK6zNnldx4TCobr56KoxdnkHMNRnu85qgJ5cK7P50qS7JCp8AoARsXtmCe47l8VX(String var1) {
      Map var10000 = m$$YAFqEmkdGEnFKXUjm8VQOMWS7WXRsO5EjtknJDdEbqA6L8054AtJq3J0bPwQccTozhTfn6mrCV6zn3BJoKCsXcJNGeXJoEylk;
      String var2 = var1;
      String var10001 = var2.toLowerCase();
      List var5 = Collections.emptyList();
      String var4 = var10001;
      Map var3 = var10000;
      return ((java.util.Collection) (java.lang.Object) (var3.getOrDefault(var4, var5)));
   }

   @Override
   public Collection m$$CmNr54TCRXvmRkTf0g2q1yNrR3tI4AkpqtkRYSpQiCZS7FSEpvG4OK84y1Y0CwZHP153WvvqbDNSnj5Y10Dk6X3kd8KP3dqcc() {
      Map var1 = m$$YAFqEmkdGEnFKXUjm8VQOMWS7WXRsO5EjtknJDdEbqA6L8054AtJq3J0bPwQccTozhTfn6mrCV6zn3BJoKCsXcJNGeXJoEylk;
      return var1.keySet();
   }

   @Override
   public Identifier m$$NaoznRS7xuAPytXTfBuYp2QGWk1labziLB1VPlEyYaVF5AI8z7YBFUy8MyY8aPt6uqEohb6E1bxGSCTZGAWZkxgn4xR3yHv3R() {
      RegistryKey var1 = RegistryKeys.BLOCK;
      return var1.getValue();
   }

   private static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(String var0, Stream var1) {
      Map var10000 = m$$YAFqEmkdGEnFKXUjm8VQOMWS7WXRsO5EjtknJDdEbqA6L8054AtJq3J0bPwQccTozhTfn6mrCV6zn3BJoKCsXcJNGeXJoEylk;
      Function<Block, MioType0458> lambdaLocal3 = var0x -> {
         Block var1x = var0x;
         return new MioType0458(m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var1x), var0x);
      };
      Stream var2 = var1;
      Stream var4 = var2.map(lambdaLocal3);
      List var7 = var4.toList();
      String var6 = var0;
      Map var5 = var10000;
      var5.put(var6, var7);
   }

   private static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(String var0, Predicate var1) {
      DefaultedRegistry var2 = Registries.BLOCK;
      Stream var10001 = ((RegistryWrapper)var2).streamEntries();
      Predicate<Reference> lambdaLocal4 = var1x -> {
         Predicate<RegistryKey> lambdaLocal3 = var1xx -> {
            RegistryKey var2xx = var1xx;
            Identifier var3x = var2xx.getValue();
            String var5x = var3x.toShortTranslationKey();
            Predicate var4x = var1;
            return var4x.test(var5x);
         };
         Reference var2x = var1x;
         return var2x.matches(lambdaLocal3);
      };
      Stream var3 = var10001;
      var10001 = var3.filter(lambdaLocal4);
      Function<Reference<Block>, Block> lambdaLocal6 = Reference::value;
      Stream var5 = var10001;
      Stream var8 = var5.map(lambdaLocal6);
      String var7 = var0;
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var7, var8);
   }

   private static String m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(Block var0) {
      Block var2 = var0;
      DefaultedRegistry var1 = Registries.BLOCK;
      Identifier var3 = var1.getId(var2);
      return var3.toShortTranslationKey();
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private static void b() {
      e[0] = "?\nQqtw4\u0005@>\to'\u0002Iw";
      e[1] = "XT\u0003BJ!S[\u0012\r'%SG&F\u00158W[\u0016F";
      e[2] = boolean.class;
      f[2] = "java/lang/Boolean";
      e[3] = "It=\u0016L\u0011W|'Y!\u000bOy.\u0014\u0016\rL{8";
      e[4] = "Tyux#CJqo7A_Ml";
      e[5] = "6#\n_^n(+\u0010\u0010=z,";
      e[6] = "]01%\b|V? jir]4$0";
      e[7] = "4\u001a/\u0015o>*\u00125Z'>0\u0018-\u001d.%p++\u0011%\"=\u001a-\u0011";
      e[8] = "BQN-n\bBQYqb\u0007X\u001aYob\u0012_k\u000f01P";
      e[9] = "JPlO^\fJP{\u0013R\u0003P\u001b{\rR\u0016Wj*X\u0005U";
      e[10] = "zr_\u001dp?dzER->bvH\u0011p\u0019daL\u001d3";
      e[11] = "J2_\u007f\u0001bT:E0IbN0]w@y\u000e\u0015\\pLcI<G";
      e[12] = "$EU\u000bT(*L\u0012\u0003S3gM_BG\r\u0003D=6\u007f7$iO0M\u001d\u000eX22l5\u001eE\u0018\u001fU\u001d:a9R\f\u000f}zC%Lt%b\u0013(Y\n}R\"7T5\u0011XO\u001cm&\u001dU?\u0011Z\u00168L\u0015\u000fS%\u0004I/QjwyE.*Zv~f\r\bx\t\u0000V9\tP qGM2\u007f";
      e[13] = "\n!1P\f\u001f\n!&\f\u0000\u0010\u0010j&\u0012\u0000\u0005\u0017\u001bwLUN";
      e[14] = void.class;
      f[14] = "java/lang/Void";
      e[15] = "Kv52H\u0018Kv\"nD\u0017Q=\"pD\u0002VLv%\u0017C";
      e[16] = "6$\u000e\b[J6$\u0019TWE,o\u0019JWP+\u001eL\u001e\u000e\u0013|\"\u0016GEP\u0007wB\u001e\u0005";
      e[17] = "c5\u0018#n\u0004m<_+i\u001f =\u0012jB(y\u0015S\"L]A=s}k,a4g(IS8\u0017R%~:|gA:2\u0005l#^\u0018N.@6P\tE$LgC$E$V\u0014Q$f8}1b\tF<K'_vJ\"_2]\u000fM\\<7^\u001812z\u0000|\"`\r:\u0005\u0001\u0003K\u000eZis\u0003F";
      e[18] = long.class;
      f[18] = "java/lang/Long";
      e[19] = int.class;
      f[19] = "java/lang/Integer";
      e[20] = "'\u001d]?Q\u00129\u0015Gp,\u00029";
      e[21] = "T\u001dUw\u0004/P@\u0017.vl\fiK4\n\u0010P\u0013Qp\u000ey\u0015\u0015\u0012\u007fv";
      e[22] = "&kk\u0002\u0005L*kbJd\u0011!|mT\b#p87\tXtq93Y\u0006E#<fTdM(9<\u0002\u0000\ftf43";
      e[23] = "bv\u0006\u000f\u001b7bvE`O1onV\u0001B-\t+\u0007\u0002\u001989vE\u0011]V0v\u0006Q\u00152q*YY$";
      e[24] = "Pf,\u0007\u0019o\u0017lkAur\u000fs+\u000f1~\u0011wWEKdUs>\u0000M'Z\u000b";
      e[25] = "R\u000fy@\u0014)\u0000\n,Mvd\u0002M;*J)\u000fM%F\u001ar\u000eLG\u0013\u0012!^\u0007#RN~V6";
      e[26] = "\u0003\u001e{c6BONt&\u0007\u0018P\\w~k*\u0007\u0011.&8}\u0003J,yk\u0011YDo#\u0007";
      e[27] = "\u00066'~d4\u0015a(w\u001c\u0014)uH]}-\u0002n$V!\u007f\u0013MFH#\u001f4j}wy~PM~~m~4M#lU\u001d\u001cSI1c\u001f$@pga\"/3s0R+#jVvP<4bDPD=2](FX#-2{vn(QN~QL\u0000\u00034HW\\-'Ji5\\6\rAY\fw7Rvbu}9\u00013\u0019`#!\u0004b)fn>\u0011\r";
      e[28] = "ZNd.\u000b\u001e\u0018\u000b rhH\u000b\b_k$J\b\u001deu\u0014'ZExj\nK\n\u001eykh\u001bW\u0014cs\u0004K\f\u0015b\u0011T\u0016\u0006\u000fz}\u0004M\u0007\u000e\u0018";
      e[29] = "\u0000<$J\u0006SZ2g\u0010jZS*\u007fM\u0006h\u0002m.\u0012Q?U2&EU^U2e*";
      e[30] = ",\u001fp\u0019/=!\n*\bCd0]j\u0012$}P)U\u0011\u0001Yf,V=y<E+o\n\u001dpE\u001do\"\u001cnv\u001dL!==p;q*\tQg\u0011+2;js?\u007f\u0007?\u007f^\u0011u\u001a~{Z\r-X>;`)*<;Ld\n*,\u0007zv\ru\u000e-KX\u0018MY\u0006P!N}\u0018.om<BcrnuNt\f/|x\u0001\u0010\b'8sNq\b'{\u001c";
      e[31] = "\t\u0006\u0001\u0011Q\u0016KCEM2WH@}\u0012\u0003ON^\u0011BXNO<A\u001fRTWP\u0011DSU5\u0000LNIMYP\u0017OH/";
      e[32] = ")G\u0006CWe&S\u001c\u0010'q-_\u0002MKCy\u001bX\u0010\u001e\u0014|\u0012\u0002QEx,I\u0003P'**\u0018\u0002FKp$[X*";
      e[33] = "%kp`)L(~*qE\u00159)LZ\u0014\u001bG8vF#\u0011ufyz$\r[TI\u007f\t\nIk,w8JYNIf\t\u0016mlhe\f;z@i!$\fhW(g|\u000f~W!E 5^TR\"\u001e\f*xqE/\u001dR^aC\u0015)O`Vq&\"n@wC9+{{k%z6_dU\u001a.\u0014,j/{.\u0014o\u0005/*:Hg:+wx\u0011\u0015l( 4Ovdtf%p";
      e[34] = "O-\u0010g3\u0019B8Jv_@So,]\u000eN-~\u0016A9D\u001f \u0019}>X1\u0012)x\u0013_#-Lp\"\u001f3\b)a\u0013C\u0007*\bb\u0016n\u0010\u0006\t&>Y\u0002\u0011H`fZ\u0014\u0011AB:`4\u00122%\u0004Y@>\u0011B5H8\u0018\u0001D\u000f|%&6v<w\u0004\u0006\u0017D#~\u0011=\u000b\"`c5\"5\u001d4AF,O|4A\u0005CM$aO\u001dr\u001f!4B\u007f*H'.\u001a\u001c\"\u0014a?%";
      e[35] = "t>8Xj2{*\"\u000b\u001a&p&<Vv\u0014!`d\b%C\"j#\th|&7aP\u001a";
      e[36] = "\u0001=\f\u0015G@\u0005`NL5\u0011_i\u000f@O\u007f\u00034MGWNQ1\u0018J5@\u000erK_\nDS0\u0012-";
      e[37] = "w1\u0002\u0005\u000eT5tFYm\u000e&z%W\u0011m'yE\u0007\u0014\u001d%u\u001c]m";
      e[38] = "RJ\u000esY^RJM\u001c\u001aX}IHq\u001ctPUZ\u001c\r[\u0000A\b}\r[C.";
      e[39] = ">h\"8J\b1|8k:\u001c:p&6V.n4|k\u0002yh<9iHFla{0:";
      e[40] = "\u007f})B8>{ k\u001bJd)5VE48=,?\u00010kzMiJ592rm\u0017w`@";
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "_concrete";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "candle";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "skull";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "head";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "brick";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "_log";
   }

   // $VF: synthetic method
   private static String recoveredText$6() {
      return "_plank";
   }

   // $VF: synthetic method
   private static String recoveredText$7() {
      return "_ore";
   }

   static {
      String[] var91 = new String[]{
         "\u0007\u0098\u009d.\u00ea\u00cf\u00e7",
         "\u0092\u00c6(\u00f2\u00fd",
         "\u00a0\u00c1u\u0011a\u00af",
         "\u0004>F ",
         "\u00e8\u00b0\u0019\u00bb\u001d",
         "a\u0010\u00c6\u0090\u00e6P\u00b1\u00df&\u00d3\u0014",
         "*\u0084A=",
         "\u009c_\u00d9Q",
         "c\u00a1\u00b4+\u0019C",
         "\u00dd\u00de\u00fc\u0084\u00b0",
         "#\u00e1#cK\u0010",
         "R\u0004\"\u00ea\u00f3",
         "i\u0090x38",
         "W\u00bc\u00aa\u00b4\u0093G\u00c8",
         " \u00a5\u00df\u00d5\u001ak)%\u0089",
         "\u0003\u00f8\u008a\u008do\u00c9\u0083",
         "\n\u0003 I\u00cb\u00a4\u00eb",
         "\u008a\u00e6\u00d6,+",
         "\u00f9>^&\u001a\u00ae\u000by",
         "\u0018\u0093k{\u00dd\u00eb\u00cf\u00c7",
         "\u0090\u008d\u00f5\u00fe",
         "\u00df\u0085}A",
         "\u00c3\u00fbg\u00f0\u00ca\u00ce",
         "\f\u00ca\u00e0\u00b8\u00cd}\u00f1\u0003\u009b\u00d9\u00a82\u00f3\u00ba\u00e4",
         "\u00dc\u007f\u0000\u00a3)e\u00a2\\\u00a5",
         "\u0014fYJ",
         "ez\u00d0\u00cc$"
      };
      a = var91;
      String[] var92 = new String[27];
      b = var92;
      Object[] var93 = new Object[]{
         "?\nQqtw4\u0005@>\to'\u0002Iw",
         "XT\u0003BJ!S[\u0012\r'%SG&F\u00158W[\u0016F",
         boolean.class,
         "It=\u0016L\u0011W|'Y!\u000bOy.\u0014\u0016\rL{8",
         "Tyux#CJqo7A_Ml",
         "6#\n_^n(+\u0010\u0010=z,",
         "]01%\b|V? jir]4$0",
         "4\u001a/\u0015o>*\u00125Z'>0\u0018-\u001d.%p++\u0011%\"=\u001a-\u0011",
         "BQN-n\bBQYqb\u0007X\u001aYob\u0012_k\u000f01P",
         "JPlO^\fJP{\u0013R\u0003P\u001b{\rR\u0016Wj*X\u0005U",
         "zr_\u001dp?dzER->bvH\u0011p\u0019daL\u001d3",
         "J2_\u007f\u0001bT:E0IbN0]w@y\u000e\u0015\\pLcI<G",
         "$EU\u000bT(*L\u0012\u0003S3gM_BG\r\u0003D=6\u007f7$iO0M\u001d\u000eX22l5\u001eE\u0018\u001fU\u001d:a9R\f\u000f}zC%Lt%b\u0013(Y\n}R\"7T5\u0011XO\u001cm&\u001dU?\u0011Z\u00168L\u0015\u000fS%\u0004I/QjwyE.*Zv~f\r\bx\t\u0000V9\tP qGM2\u007f",
         "\n!1P\f\u001f\n!&\f\u0000\u0010\u0010j&\u0012\u0000\u0005\u0017\u001bwLUN",
         void.class,
         "Kv52H\u0018Kv\"nD\u0017Q=\"pD\u0002VLv%\u0017C",
         "6$\u000e\b[J6$\u0019TWE,o\u0019JWP+\u001eL\u001e\u000e\u0013|\"\u0016GEP\u0007wB\u001e\u0005",
         "c5\u0018#n\u0004m<_+i\u001f =\u0012jB(y\u0015S\"L]A=s}k,a4g(IS8\u0017R%~:|gA:2\u0005l#^\u0018N.@6P\tE$LgC$E$V\u0014Q$f8}1b\tF<K'_vJ\"_2]\u000fM\\<7^\u001812z\u0000|\"`\r:\u0005\u0001\u0003K\u000eZis\u0003F",
         long.class,
         int.class,
         "'\u001d]?Q\u00129\u0015Gp,\u00029",
         "T\u001dUw\u0004/P@\u0017.vl\fiK4\n\u0010P\u0013Qp\u000ey\u0015\u0015\u0012\u007fv",
         "&kk\u0002\u0005L*kbJd\u0011!|mT\b#p87\tXtq93Y\u0006E#<fTdM(9<\u0002\u0000\ftf43",
         "bv\u0006\u000f\u001b7bvE`O1onV\u0001B-\t+\u0007\u0002\u001989vE\u0011]V0v\u0006Q\u00152q*YY$",
         "Pf,\u0007\u0019o\u0017lkAur\u000fs+\u000f1~\u0011wWEKdUs>\u0000M'Z\u000b",
         "R\u000fy@\u0014)\u0000\n,Mvd\u0002M;*J)\u000fM%F\u001ar\u000eLG\u0013\u0012!^\u0007#RN~V6",
         "\u0003\u001e{c6BONt&\u0007\u0018P\\w~k*\u0007\u0011.&8}\u0003J,yk\u0011YDo#\u0007",
         "\u00066'~d4\u0015a(w\u001c\u0014)uH]}-\u0002n$V!\u007f\u0013MFH#\u001f4j}wy~PM~~m~4M#lU\u001d\u001cSI1c\u001f$@pga\"/3s0R+#jVvP<4bDPD=2](FX#-2{vn(QN~QL\u0000\u00034HW\\-'Ji5\\6\rAY\fw7Rvbu}9\u00013\u0019`#!\u0004b)fn>\u0011\r",
         "ZNd.\u000b\u001e\u0018\u000b rhH\u000b\b_k$J\b\u001deu\u0014'ZExj\nK\n\u001eykh\u001bW\u0014cs\u0004K\f\u0015b\u0011T\u0016\u0006\u000fz}\u0004M\u0007\u000e\u0018",
         "\u0000<$J\u0006SZ2g\u0010jZS*\u007fM\u0006h\u0002m.\u0012Q?U2&EU^U2e*",
         ",\u001fp\u0019/=!\n*\bCd0]j\u0012$}P)U\u0011\u0001Yf,V=y<E+o\n\u001dpE\u001do\"\u001cnv\u001dL!==p;q*\tQg\u0011+2;js?\u007f\u0007?\u007f^\u0011u\u001a~{Z\r-X>;`)*<;Ld\n*,\u0007zv\ru\u000e-KX\u0018MY\u0006P!N}\u0018.om<BcrnuNt\f/|x\u0001\u0010\b'8sNq\b'{\u001c",
         "\t\u0006\u0001\u0011Q\u0016KCEM2WH@}\u0012\u0003ON^\u0011BXNO<A\u001fRTWP\u0011DSU5\u0000LNIMYP\u0017OH/",
         ")G\u0006CWe&S\u001c\u0010'q-_\u0002MKCy\u001bX\u0010\u001e\u0014|\u0012\u0002QEx,I\u0003P'**\u0018\u0002FKp$[X*",
         "%kp`)L(~*qE\u00159)LZ\u0014\u001bG8vF#\u0011ufyz$\r[TI\u007f\t\nIk,w8JYNIf\t\u0016mlhe\f;z@i!$\fhW(g|\u000f~W!E 5^TR\"\u001e\f*xqE/\u001dR^aC\u0015)O`Vq&\"n@wC9+{{k%z6_dU\u001a.\u0014,j/{.\u0014o\u0005/*:Hg:+wx\u0011\u0015l( 4Ovdtf%p",
         "O-\u0010g3\u0019B8Jv_@So,]\u000eN-~\u0016A9D\u001f \u0019}>X1\u0012)x\u0013_#-Lp\"\u001f3\b)a\u0013C\u0007*\bb\u0016n\u0010\u0006\t&>Y\u0002\u0011H`fZ\u0014\u0011AB:`4\u00122%\u0004Y@>\u0011B5H8\u0018\u0001D\u000f|%&6v<w\u0004\u0006\u0017D#~\u0011=\u000b\"`c5\"5\u001d4AF,O|4A\u0005CM$aO\u001dr\u001f!4B\u007f*H'.\u001a\u001c\"\u0014a?%",
         "t>8Xj2{*\"\u000b\u001a&p&<Vv\u0014!`d\b%C\"j#\th|&7aP\u001a",
         "\u0001=\f\u0015G@\u0005`NL5\u0011_i\u000f@O\u007f\u00034MGWNQ1\u0018J5@\u000erK_\nDS0\u0012-",
         "w1\u0002\u0005\u000eT5tFYm\u000e&z%W\u0011m'yE\u0007\u0014\u001d%u\u001c]m",
         "RJ\u000esY^RJM\u001c\u001aX}IHq\u001ctPUZ\u001c\r[\u0000A\b}\r[C.",
         ">h\"8J\b1|8k:\u001c:p&6V.n4|k\u0002yh<9iHFla{0:",
         "\u007f})B8>{ k\u001bJd)5VE48=,?\u00010kzMiJ592rm\u0017w`@"
      };
      e = var93;
      String[] var94 = new String[41];
      var94[2] = "java/lang/Boolean";
      var94[14] = "java/lang/Void";
      var94[18] = "java/lang/Long";
      var94[19] = "java/lang/Integer";
      f = var94;
      short var10000 = -10213;
      DefaultedRegistry var17 = Registries.BLOCK;
      Stream var10001 = ((Registry)var17).stream();
      Predicate<Block> lambdaLocal19 = var0 -> var0 instanceof BedBlock;
      Stream var18 = var10001;
      Stream var21 = var18.filter(lambdaLocal19);
      String var20 = "beds";
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var20, var21);
      DefaultedRegistry var22 = Registries.BLOCK;
      var10001 = ((Registry)var22).stream();
      Predicate<Block> lambdaLocal24 = var0 -> var0 instanceof BannerBlock;
      Stream var23 = var10001;
      Stream var26 = var23.filter(lambdaLocal24);
      String var25 = "banners";
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var25, var26);
      DefaultedRegistry var27 = Registries.BLOCK;
      var10001 = ((Registry)var27).stream();
      Predicate<Block> lambdaLocal29 = var0 -> var0 instanceof DoorBlock;
      Stream var28 = var10001;
      Stream var31 = var28.filter(lambdaLocal29);
      String var30 = "doors";
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var30, var31);
      DefaultedRegistry var32 = Registries.BLOCK;
      var10001 = ((Registry)var32).stream();
      Predicate<Block> lambdaLocal34 = var0 -> var0 instanceof TrapdoorBlock;
      Stream var33 = var10001;
      Stream var36 = var33.filter(lambdaLocal34);
      String var35 = "trapdoors";
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var35, var36);
      DefaultedRegistry var37 = Registries.BLOCK;
      var10001 = ((Registry)var37).stream();
      Predicate<Block> lambdaLocal39 = var0 -> var0 instanceof SlabBlock;
      Stream var38 = var10001;
      Stream var41 = var38.filter(lambdaLocal39);
      String var40 = "slabs";
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var40, var41);
      DefaultedRegistry var42 = Registries.BLOCK;
      var10001 = ((Registry)var42).stream();
      Predicate<Block> lambdaLocal44 = var0 -> var0 instanceof ShulkerBoxBlock;
      Stream var43 = var10001;
      Stream var46 = var43.filter(lambdaLocal44);
      String var45 = "shulkers";
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var45, var46);
      DefaultedRegistry var47 = Registries.BLOCK;
      var10001 = ((Registry)var47).stream();
      Predicate<Block> lambdaLocal49 = var0 -> var0 instanceof CarpetBlock;
      Stream var48 = var10001;
      Stream var51 = var48.filter(lambdaLocal49);
      String var50 = "carpets";
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var50, var51);
      DefaultedRegistry var52 = Registries.BLOCK;
      var10001 = ((Registry)var52).stream();
      Predicate<Block> lambdaLocal54 = var0 -> var0 instanceof StainedGlassBlock || var0 == Blocks.GLASS;
      Stream var53 = var10001;
      Stream var56 = var53.filter(lambdaLocal54);
      String var55 = "glasses";
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var55, var56);
      DefaultedRegistry var57 = Registries.BLOCK;
      var10001 = ((Registry)var57).stream();
      Predicate<Block> lambdaLocal59 = var0 -> var0 instanceof StainedGlassPaneBlock || var0 == Blocks.GLASS_PANE;
      Stream var58 = var10001;
      Stream var61 = var58.filter(lambdaLocal59);
      String var60 = "glass_panes";
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var60, var61);
      DefaultedRegistry var62 = Registries.BLOCK;
      var10001 = ((Registry)var62).stream();
      Predicate<Block> lambdaLocal64 = var0 -> var0 instanceof AbstractSignBlock;
      Stream var63 = var10001;
      Stream var66 = var63.filter(lambdaLocal64);
      String var65 = "signs";
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var65, var66);
      DefaultedRegistry var67 = Registries.BLOCK;
      var10001 = ((Registry)var67).stream();
      Predicate<Block> lambdaLocal69 = var0 -> var0 instanceof AbstractRailBlock;
      Stream var68 = var10001;
      Stream var71 = var68.filter(lambdaLocal69);
      String var70 = "rails";
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var70, var71);
      DefaultedRegistry var72 = Registries.BLOCK;
      var10001 = ((Registry)var72).stream();
      Predicate<Block> lambdaLocal74 = var0 -> var0 instanceof ConcretePowderBlock;
      Stream var73 = var10001;
      Stream var76 = var73.filter(lambdaLocal74);
      String var75 = "concrete_powder";
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var75, var76);
      Predicate<String> lambdaLocal78 = var0 -> {
         String var2 = recoveredText$7();
         String var1 = var0;
         return var1.contains(var2);
      };
      String var77 = "ores";
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var77, lambdaLocal78);
      Predicate<String> lambdaLocal80 = var0 -> {
         String var2 = recoveredText$6();
         String var1 = var0;
         return var1.contains(var2);
      };
      String var79 = "planks";
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var79, lambdaLocal80);
      Predicate<String> lambdaLocal82 = var0 -> {
         String var2 = recoveredText$5();
         String var1 = var0;
         return var1.contains(var2);
      };
      String var81 = "logs";
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var81, lambdaLocal82);
      Predicate<String> lambdaLocal84 = var0 -> {
         String var2 = recoveredText$4();
         String var1 = var0;
         return var1.contains(var2);
      };
      String var83 = "bricks";
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var83, lambdaLocal84);
      Predicate<String> lambdaLocal86 = var0 -> {
         String var2 = recoveredText$2();
         String var1 = var0;
         if (!var1.contains(var2)) {
            String var4 = recoveredText$3();
            String var3 = var0;
            if (!var3.contains(var4)) {
               return false;
            }
         }

         return true;
      };
      String var85 = "heads";
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var85, lambdaLocal86);
      Predicate<String> lambdaLocal88 = var0 -> {
         String var2 = recoveredText$1();
         String var1 = var0;
         return var1.contains(var2);
      };
      String var87 = "candles";
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var87, lambdaLocal88);
      Predicate<String> lambdaLocal90 = var0 -> {
         String var2 = recoveredText$0();
         String var1 = var0;
         return var1.contains(var2);
      };
      String var89 = "concrete";
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var89, lambdaLocal90);
   }
}
