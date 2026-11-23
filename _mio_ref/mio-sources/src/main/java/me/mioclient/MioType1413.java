package me.mioclient;

import com.mojang.serialization.Lifecycle;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.minecraft.item.Item;
import net.minecraft.registry.DefaultedRegistry;
import net.minecraft.registry.MutableRegistry;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.SimpleDefaultedRegistry;
import net.minecraft.registry.entry.RegistryEntryInfo;
import net.minecraft.registry.entry.RegistryEntry.Reference;
import net.minecraft.util.Identifier;

public final class MioType1413 {
   private static final List m$$G3P9oLFEzqnwiHPFtmEs9cF6bo9doOpYggqPgZ1vgFhCywM9kcBC27J4TRP2GZ6GSgHdDHukdkLV44FwQe14ov4gYRC7oxGnp = new ArrayList();
   public static final DefaultedRegistry m$$lNLeWxPpEQT00C6QWFxWHZ3sKrYZSx68m9XJJI3zBrJvbhAUXSMmMEeqHdTL1enaVropo9VkpEsYBMEUhRmg5ph1PgRhEQHms;
   public static final DefaultedRegistry m$$1BNwsAhJXRoxNPBBdDPgTMN3mTxgeuLfoszVxRhcdARPalYX70qG1jaZfsJ8e3VEV4pHEttH6GsXeBxuMgibd9aTVBlJ9YwSO;
   public static final DefaultedRegistry m$$RI9rRdTmwfyIOe6mkOQn1ytLCFutOioviFkA5OZYaeFoojcV1gI9rmmnOfIcHs5Y004w05HO8qYUiVDS03dHjuO1Qqb64pekd;
   private static int protectionSeed = -1920550398;
   private static final String[] a;
   private static final String[] b;
   private static final Object[] c;
   private static final String[] d;

   private MioType1413() {
   }

   public static void init() {
      List var10000 = m$$G3P9oLFEzqnwiHPFtmEs9cF6bo9doOpYggqPgZ1vgFhCywM9kcBC27J4TRP2GZ6GSgHdDHukdkLV44FwQe14ov4gYRC7oxGnp;
      Consumer<MioType1413.MioType1414> lambdaLocal1 = MioType1413.MioType1414::init;
      List var0 = var10000;
      var0.forEach(lambdaLocal1);
   }

   private static DefaultedRegistry m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      String var0, String var1, Consumer var2
   ) {
      String var10000 = recoveredText$0();
      String var6 = var0;
      String var5 = var10000;
      Identifier var7 = Identifier.of(var5, var6);
      RegistryKey var3 = RegistryKey.ofRegistry(var7);
      SimpleDefaultedRegistry var4 = new SimpleDefaultedRegistry(var1, var3, Lifecycle.stable(), false);
      List var10 = m$$G3P9oLFEzqnwiHPFtmEs9cF6bo9doOpYggqPgZ1vgFhCywM9kcBC27J4TRP2GZ6GSgHdDHukdkLV44FwQe14ov4gYRC7oxGnp;
      MioType1413.MioType1414 var9 = new MioType1413.MioType1414(var4, var2);
      List var8 = var10;
      var8.add(var9);
      return var4;
   }

   private static DefaultedRegistry m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
      String var0, Predicate var1
   ) {
      String var10001 = recoveredText$1();
      Consumer<MutableRegistry> lambdaLocal4 = var1x -> {
         DefaultedRegistry var2x = Registries.ITEM;
         Stream var10000 = ((RegistryWrapper)var2x).streamEntries();
         Predicate<Reference> lambdaLocal4x = var1xx -> {
            Reference var2xx = var1xx;
            Item var4x = (Item)var2xx.value();
            Predicate var3xx = var1;
            return var3xx.test(var4x);
         };
         Stream var3x = var10000;
         var10000 = var3x.filter(lambdaLocal4x);
         Consumer<Reference> lambdaLocal6 = var1xx -> {
            Reference var2xx = var1xx;
            RegistryKey var10001x = var2xx.registryKey();
            Reference var3xx = var1xx;
            Item var10002 = (Item)var3xx.value();
            RegistryEntryInfo var7x = RegistryEntryInfo.DEFAULT;
            Item var6x = var10002;
            RegistryKey var5x = var10001x;
            MutableRegistry var4x = var1x;
            var4x.add(var5x, var6x, var7x);
         };
         Stream var5 = var10000;
         var5.forEach(lambdaLocal6);
      };
      String var3 = var10001;
      String var2 = var0;
      return m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var2, var3, lambdaLocal4);
   }

   private static void a() {
      c[0] = "AEQ\u0018B6_MKW\n6EGS\u0010\u0003-\u0005tU\u001c\b*HES\u001c";
      c[1] = "xY\u001c&2\u0010sV\riS\u001ex]\t3";
      c[2] = boolean.class;
      d[2] = "java/lang/Boolean";
      c[3] = "U.Oh8:U.X445OeX*4 H\u0014\r~mc\u001f(W'& d}\u0003~f";
      c[4] = "\u0001\u0019r+C\r\u001f\u0011hd\u001e\f\u0019\u001de'C+\u001f\na+\u0000";
      c[5] = "\u001c`TFL\u0000\u0002hN\t\u0004\u0000\u0018bVN\r\u001bXBMI\u0011\u0000\u001bdP";
      c[6] = void.class;
      d[6] = "java/lang/Void";
      c[7] = "\nU\n%\u000bo\nU\u001dy\u0007`\u0010\u001e\u001dg\u0007u\u0017oI2T4";
      c[8] = ";\u0010\tNJ/%\u0018\u0013\u0001(3\"\u0005";
      c[9] = "J*qe,\\J*f9 SPaf' FW\u00100xs\u0004";
      c[10] = "\u000b:\u000e\u001a8\u000e\u000b:\u0019F4\u0001\u0011q\u0019X4\u0014\u0016\u0000H\rcW";
      c[11] = "\u0004:Ub k\u000f5D-]s\u001c2Md";
      c[12] = "jK\f]l\u000bcE\u000f\u0014/\u0017lV\b\u0012m\rsE\u0015\u001an\n'h\b\u0015d\u0007pG\r\u0016";
      c[13] = "7~zg\u001e;9w=o\u0019 tvp.2\u0017-^1f<b\u0015v\u00119\u001b\u00135\u007f\u0005l9ll\\0a\u000e\u0005(,#~B:8h<\\>\u0011\u0014}2M5\u001b\u0018,!`5\u001b\u0002_3`\u0016\u0007)z\u0000M6\u0003\u001fl=2:\u001d\u000by?K=ch|<\\A\r.K\u001ef\u00102nNcG;1\u000e\"\u0011G6";
      c[14] = long.class;
      d[14] = "java/lang/Long";
      c[15] = int.class;
      d[15] = "java/lang/Integer";
      c[16] = ")~v)t\u0006'w1!s\u001djv|`rQ\no\u001e!L-\u0013A\u0010\u0001G\u0011\u0001s\u0002<P\u0013\u001exl(- (\"\u0015)X\r.\"-)kQ\u0013\u007f2%g\u0005\rYa\u0015l?\u001c);={Z\u0012|\u001b0i'\u0006o64i%\u0003\"\u0015\ni\u0018\rM\u001c\u0000n.)A6|.,.Z1/R\"\u0010|6)u";
      c[17] = "GdCrW\u000bGdT.[\u0004]/T0[\u0011Z^\u0005o\u0002W";
      c[18] = "\u0019FJNxl\u0019F]\u0012tc\u0003\r]\ftv\u0004|\u0007R!=";
      c[19] = "\u000b-p#|RWy1#\u0015\u0004W<\u0000+~\n0}4|q\u001bU*wr%j\f,=(h\u0001\f\"qy\u0015";
      c[20] = "'\b\u001eh)rvL\u001db\u0010qv\u0019skj&k\fLzi~\u001aL\u0011!n(\u007f\u0005\rfa\u0018";
      c[21] = "mc;rU4c6!'%3>v:~I\u0001i;c)\u001dVl`!`Lk+p#$%h:k1iGfoqd\u0019";
      c[22] = "@\u0004Rw4-\u0017FXG,'\u0006\u0007 6*t\f\u0002\u001f'),}BB|.z\u0018\u000b^;!J";
      c[23] = "\u0005ot\u0014\u0017lB\u007fvP~4Wyo\n\u0012\u0006\u0004=1PCQ\u0005}q\u000eO`T=}\u0006~nB{l\\O?\u0002wdmA;A|fP\u0006+C8\u000f";
      c[24] = "xUJP;.\"Q]\u0005J\u0005\rMp:+<&V\u001c1wn7u~/u\u000e\u0010RE\u0010/otuF\u0019;o\u0010u\u001b\u000b\u0003\f8kqV5\u000e\u0000xH\u000073\u000b\u000bKW\u0004:\u0007Rn\u0011\u0006-\u0010Z|7\u0012,\u0016e\u0010!\u000e2\t\nC\u001189uvF6\u001a\u0011'\fp0\n<\u0003rQR\n')yak{'7Q\u0018\u001b650P!\u000203(S\u001a\u0014../5";
      c[25] = "(\u0011<\u000e\u0015\u001f#V:E{\u0016u\u000e&+@A#k/\u0006E\fkT>\u0005\u001d}";
      c[26] = "\b$)Qa~\u00010o\u0012\n&Ng\tn[(0v3rl\"\u0002(<Nk>,\u001a\fKF9>%iCwy.\u0000\fRF%\u001a\"-QC\b\r\u000e,\u0015k?\u001f\u0019mS3<\t\u0019dqo\u0006)\u001a\u0017\u0016Q?]64q`.%\u0010$wZ\u001a8.\u0013Ei\u0011\u0019\u000e2wv\u0018\f5.\u00115\u0005(*\u0010.5;\u001c(d\u001fd{\u0010 U\u0011r=\u0001zd@21\tKnW4'\u0013.9\u0014:sbvoMdy\u0000$3S5C";
      c[27] = "\njpDeD[.sN\\@PmP_7N7,d\b8_R{'\u0006l.\u000b}m\\!E\u000bs!\r\\";
      c[28] = "P\u0016OZ^)Y\u0002\t\u00195q\u0016UITRhv!vWwL@$u{\u000f)c#LLkec\u0015Ldj{P\u0015ogK(V3Rl\u007fDA\u0019\btM\u007fU7\\AIjx\u0019V\\\bn|\u0005\u000e\u001eH.F!\tzMYB\u0002\tjqoP\u0005VH[^~\u0010n\u001fpE\u0007F^^XzK4a%\nlD\u001a\u0002\u0014[,H\u00123\u0018Jf\n\u001dTO\bl:D\tF[.X\u0016UX\n\u0014";
      c[29] = "\u0018\u0005t4\u0018\u0012\u0013Br\u007fv\u0015O\u0003v!\u001a'\u001eG,}Ip\u001c\u0016w-\u0006\u0012\u0012Cmxv";
      c[30] = "(*\u001b'\u0003o$)\u001f#z\u007fd&\u001c(\u0017\u0004(*\u001b'\u0003o$)\u001f#z";
      c[31] = "\u000bvfWm%Y*x\u0006W\"[0e^;\u0010\nv=\u0000hG\r'8X>\u007fQsyXW";
      c[32] = "a2NUfZ=f\u000fU\u000f\f;=\u000fYubg&\u0001\u0004k\u00050d\u000b44\tg8\u001a\fh]&8s";
      c[33] = "8\u0014r\u001dF{:I\u007f\\<q>VuFPCj\u0012/\u001e\u0006\u0014mCtJLvc\u0016n\u001f<e)\u0014dX\u0003t*L\u0015JBw6Ji\u001a\u0004yh*/[^f=H$\u001cX-S";
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "mio";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "air";
   }

   static {
      String[] var23 = new String[]{
         "\u00c8\u00b3\u008a'JI\u009c\u009d\u00bb;\u00d7:\u00d2y", "\u0011\u00eb\u00e7\u009b", "@\u0087\u009fI_6~\u00eeF", "[\n\u00c4", "]\u009e\u0094"
      };
      a = var23;
      String[] var24 = new String[5];
      b = var24;
      Object[] var25 = new Object[]{
         "AEQ\u0018B6_MKW\n6EGS\u0010\u0003-\u0005tU\u001c\b*HES\u001c",
         "xY\u001c&2\u0010sV\riS\u001ex]\t3",
         boolean.class,
         "U.Oh8:U.X445OeX*4 H\u0014\r~mc\u001f(W'& d}\u0003~f",
         "\u0001\u0019r+C\r\u001f\u0011hd\u001e\f\u0019\u001de'C+\u001f\na+\u0000",
         "\u001c`TFL\u0000\u0002hN\t\u0004\u0000\u0018bVN\r\u001bXBMI\u0011\u0000\u001bdP",
         void.class,
         "\nU\n%\u000bo\nU\u001dy\u0007`\u0010\u001e\u001dg\u0007u\u0017oI2T4",
         ";\u0010\tNJ/%\u0018\u0013\u0001(3\"\u0005",
         "J*qe,\\J*f9 SPaf' FW\u00100xs\u0004",
         "\u000b:\u000e\u001a8\u000e\u000b:\u0019F4\u0001\u0011q\u0019X4\u0014\u0016\u0000H\rcW",
         "\u0004:Ub k\u000f5D-]s\u001c2Md",
         "jK\f]l\u000bcE\u000f\u0014/\u0017lV\b\u0012m\rsE\u0015\u001an\n'h\b\u0015d\u0007pG\r\u0016",
         "7~zg\u001e;9w=o\u0019 tvp.2\u0017-^1f<b\u0015v\u00119\u001b\u00135\u007f\u0005l9ll\\0a\u000e\u0005(,#~B:8h<\\>\u0011\u0014}2M5\u001b\u0018,!`5\u001b\u0002_3`\u0016\u0007)z\u0000M6\u0003\u001fl=2:\u001d\u000by?K=ch|<\\A\r.K\u001ef\u00102nNcG;1\u000e\"\u0011G6",
         long.class,
         int.class,
         ")~v)t\u0006'w1!s\u001djv|`rQ\no\u001e!L-\u0013A\u0010\u0001G\u0011\u0001s\u0002<P\u0013\u001exl(- (\"\u0015)X\r.\"-)kQ\u0013\u007f2%g\u0005\rYa\u0015l?\u001c);={Z\u0012|\u001b0i'\u0006o64i%\u0003\"\u0015\ni\u0018\rM\u001c\u0000n.)A6|.,.Z1/R\"\u0010|6)u",
         "GdCrW\u000bGdT.[\u0004]/T0[\u0011Z^\u0005o\u0002W",
         "\u0019FJNxl\u0019F]\u0012tc\u0003\r]\ftv\u0004|\u0007R!=",
         "\u000b-p#|RWy1#\u0015\u0004W<\u0000+~\n0}4|q\u001bU*wr%j\f,=(h\u0001\f\"qy\u0015",
         "'\b\u001eh)rvL\u001db\u0010qv\u0019skj&k\fLzi~\u001aL\u0011!n(\u007f\u0005\rfa\u0018",
         "mc;rU4c6!'%3>v:~I\u0001i;c)\u001dVl`!`Lk+p#$%h:k1iGfoqd\u0019",
         "@\u0004Rw4-\u0017FXG,'\u0006\u0007 6*t\f\u0002\u001f'),}BB|.z\u0018\u000b^;!J",
         "\u0005ot\u0014\u0017lB\u007fvP~4Wyo\n\u0012\u0006\u0004=1PCQ\u0005}q\u000eO`T=}\u0006~nB{l\\O?\u0002wdmA;A|fP\u0006+C8\u000f",
         "xUJP;.\"Q]\u0005J\u0005\rMp:+<&V\u001c1wn7u~/u\u000e\u0010RE\u0010/otuF\u0019;o\u0010u\u001b\u000b\u0003\f8kqV5\u000e\u0000xH\u000073\u000b\u000bKW\u0004:\u0007Rn\u0011\u0006-\u0010Z|7\u0012,\u0016e\u0010!\u000e2\t\nC\u001189uvF6\u001a\u0011'\fp0\n<\u0003rQR\n')yak{'7Q\u0018\u001b650P!\u000203(S\u001a\u0014../5",
         "(\u0011<\u000e\u0015\u001f#V:E{\u0016u\u000e&+@A#k/\u0006E\fkT>\u0005\u001d}",
         "\b$)Qa~\u00010o\u0012\n&Ng\tn[(0v3rl\"\u0002(<Nk>,\u001a\fKF9>%iCwy.\u0000\fRF%\u001a\"-QC\b\r\u000e,\u0015k?\u001f\u0019mS3<\t\u0019dqo\u0006)\u001a\u0017\u0016Q?]64q`.%\u0010$wZ\u001a8.\u0013Ei\u0011\u0019\u000e2wv\u0018\f5.\u00115\u0005(*\u0010.5;\u001c(d\u001fd{\u0010 U\u0011r=\u0001zd@21\tKnW4'\u0013.9\u0014:sbvoMdy\u0000$3S5C",
         "\njpDeD[.sN\\@PmP_7N7,d\b8_R{'\u0006l.\u000b}m\\!E\u000bs!\r\\",
         "P\u0016OZ^)Y\u0002\t\u00195q\u0016UITRhv!vWwL@$u{\u000f)c#LLkec\u0015Ldj{P\u0015ogK(V3Rl\u007fDA\u0019\btM\u007fU7\\AIjx\u0019V\\\bn|\u0005\u000e\u001eH.F!\tzMYB\u0002\tjqoP\u0005VH[^~\u0010n\u001fpE\u0007F^^XzK4a%\nlD\u001a\u0002\u0014[,H\u00123\u0018Jf\n\u001dTO\bl:D\tF[.X\u0016UX\n\u0014",
         "\u0018\u0005t4\u0018\u0012\u0013Br\u007fv\u0015O\u0003v!\u001a'\u001eG,}Ip\u001c\u0016w-\u0006\u0012\u0012Cmxv",
         "(*\u001b'\u0003o$)\u001f#z\u007fd&\u001c(\u0017\u0004(*\u001b'\u0003o$)\u001f#z",
         "\u000bvfWm%Y*x\u0006W\"[0e^;\u0010\nv=\u0000hG\r'8X>\u007fQsyXW",
         "a2NUfZ=f\u000fU\u000f\f;=\u000fYubg&\u0001\u0004k\u00050d\u000b44\tg8\u001a\fh]&8s",
         "8\u0014r\u001dF{:I\u007f\\<q>VuFPCj\u0012/\u001e\u0006\u0014mCtJLvc\u0016n\u001f<e)\u0014dX\u0003t*L\u0015JBw6Ji\u001a\u0004yh*/[^f=H$\u001cX-S"
      };
      c = var25;
      String[] var26 = new String[34];
      var26[2] = "java/lang/Boolean";
      var26[6] = "java/lang/Void";
      var26[14] = "java/lang/Long";
      var26[15] = "java/lang/Integer";
      d = var26;
      short var10000 = -2757;
      Predicate<Item> lambdaLocal18 = MioType0373::m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT;
      String var17 = "food";
      m$$lNLeWxPpEQT00C6QWFxWHZ3sKrYZSx68m9XJJI3zBrJvbhAUXSMmMEeqHdTL1enaVropo9VkpEsYBMEUhRmg5ph1PgRhEQHms = m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         var17, lambdaLocal18
      );
      Predicate<Item> lambdaLocal20 = MioType0373::m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr;
      String var19 = "templates";
      m$$1BNwsAhJXRoxNPBBdDPgTMN3mTxgeuLfoszVxRhcdARPalYX70qG1jaZfsJ8e3VEV4pHEttH6GsXeBxuMgibd9aTVBlJ9YwSO = m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         var19, lambdaLocal20
      );
      Predicate<Item> lambdaLocal22 = MioType0373::m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5;
      String var21 = "trim_materials";
      m$$RI9rRdTmwfyIOe6mkOQn1ytLCFutOioviFkA5OZYaeFoojcV1gI9rmmnOfIcHs5Y004w05HO8qYUiVDS03dHjuO1Qqb64pekd = m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         var21, lambdaLocal22
      );
   }

   record MioType1414(MutableRegistry a, Consumer b) {
      public void init() {
         MutableRegistry var2 = this.a;
         Consumer var1 = this.b;
         var1.accept(var2);
      }
   }
}
