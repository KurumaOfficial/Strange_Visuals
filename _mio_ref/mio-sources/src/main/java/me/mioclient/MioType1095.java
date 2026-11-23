package me.mioclient;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import net.minecraft.block.Block;
import net.minecraft.registry.DefaultedRegistry;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.Identifier;
import net.minecraft.util.crash.CrashException;

public final class MioType1095 implements MioContract1450 {
   private static final MioType1429 m$$6VTEYM6lFjLkUJ55XXWyBUDGSm6NLXICoNwwuBKW9SyMl2TaKDMS78WNvG8tjHvDsxqjdsaYD6dkYaUZ3Rpf0tojMJZn3F7BZ = new MioType1429();
   private final Map m$$C1jgWJnAXdDlTTkuY97V20KI9mWb7TsSsC9hOtKYBhrtiVFric2EIYN8x5t4BfG8hRQk31hZMo3YSyvBq7hdRILqO8kVhNH6z = new HashMap();
   private static int protectionSeed = 1944933156;
   private static final String[] a;
   private static final String[] b;
   private static final long[] c;
   private static final Integer[] d;
   private static final Object[] e;
   private static final String[] f;

   public Color m$$tcry4FhbV8h8zdFUnfUB8pHVfK3rbo7DD7ZCGLysUSvquukE8ijXwsLwN8qay15ocSjJ5I8ciu86QfZ9fjjQjd2BXuQ4zBby5(Block var1, int var2) {
      Block var4 = var1;
      Map var3 = this.m$$C1jgWJnAXdDlTTkuY97V20KI9mWb7TsSsC9hOtKYBhrtiVFric2EIYN8x5t4BfG8hRQk31hZMo3YSyvBq7hdRILqO8kVhNH6z;
      return (Color)var3.get(var4);
   }

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Block var1, Color var2) {
      if (var2 == null) {
         Block var4 = var1;
         Map var3 = this.m$$C1jgWJnAXdDlTTkuY97V20KI9mWb7TsSsC9hOtKYBhrtiVFric2EIYN8x5t4BfG8hRQk31hZMo3YSyvBq7hdRILqO8kVhNH6z;
         var3.remove(var4);
      } else {
         Color var7 = var2;
         Block var6 = var1;
         Map var5 = this.m$$C1jgWJnAXdDlTTkuY97V20KI9mWb7TsSsC9hOtKYBhrtiVFric2EIYN8x5t4BfG8hRQk31hZMo3YSyvBq7hdRILqO8kVhNH6z;
         var5.put(var6, var7);
      }
   }

   public Map m$$CfylhCixqrLxzm2z7dR5fjioY36FJB35QCXqjdGOcDG3Mqx78NQc1AMVGd3GudAKQjzq5ufEayCAIyXsHXjddgS076wQ7lWf0(int var1) {
      return this.m$$C1jgWJnAXdDlTTkuY97V20KI9mWb7TsSsC9hOtKYBhrtiVFric2EIYN8x5t4BfG8hRQk31hZMo3YSyvBq7hdRILqO8kVhNH6z;
   }

   @Override
   public JsonElement toJson() {
      JsonObject var1 = new JsonObject();
      JsonObject var2 = new JsonObject();
      Map var10000 = this.m$$C1jgWJnAXdDlTTkuY97V20KI9mWb7TsSsC9hOtKYBhrtiVFric2EIYN8x5t4BfG8hRQk31hZMo3YSyvBq7hdRILqO8kVhNH6z;
      BiConsumer<Block, Color> lambdaLocal4 = (var1x, var2x) -> {
         Block var4x = var1x;
         DefaultedRegistry var3x = Registries.BLOCK;
         Optional var10000x = ((Registry)var3x).getKey(var4x);
         Consumer<RegistryKey> lambdaLocal6 = var2xx -> {
            RegistryKey var4xx = var2xx;
            Identifier var5xx = var4xx.getValue();
            String var3xx = var5xx.toString();
            int var8 = -520776854;
            Color var7x = var2x;
            MioType1429 var6x = m$$6VTEYM6lFjLkUJ55XXWyBUDGSm6NLXICoNwwuBKW9SyMl2TaKDMS78WNvG8tjHvDsxqjdsaYD6dkYaUZ3Rpf0tojMJZn3F7BZ;
            JsonElement var11 = var6x.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var7x, var8);
            String var10 = var3xx;
            JsonObject var9 = var2;
            var9.add(var10, var11);
         };
         Optional var5x = var10000x;
         var5x.ifPresent(lambdaLocal6);
      };
      Map var3 = var10000;
      var3.forEach(lambdaLocal4);
      String var10001 = recoveredText$0();
      JsonObject var7 = var2;
      String var6 = var10001;
      JsonObject var5 = var1;
      var5.add(var6, var7);
      return var1;
   }

   @Override
   public void fromJson(JsonElement var1) {
      if (var1 instanceof JsonObject var2) {
         String var5 = recoveredText$0();
         JsonObject var4 = var2;
         JsonObject var3 = var4.getAsJsonObject(var5);
         JsonObject var6 = var3;
         Map var10000 = var6.asMap();
         java.util.function.BiConsumer<java.lang.String, com.google.gson.JsonElement> lambdaLocal8 = (var1x, var2x) -> {
            try {
               JsonElement var6x = var2x;
               MioType1429 var5x = m$$6VTEYM6lFjLkUJ55XXWyBUDGSm6NLXICoNwwuBKW9SyMl2TaKDMS78WNvG8tjHvDsxqjdsaYD6dkYaUZ3Rpf0tojMJZn3F7BZ;
               Color var3x = var5x.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var6x);
               DefaultedRegistry var10000x = Registries.BLOCK;
               String var7x = var1x;
               Identifier var9 = Identifier.of(var7x);
               DefaultedRegistry var8x = var10000x;
               Block var4x = (Block)var8x.get(var9);
               Color var12 = var3x;
               Block var11 = var4x;
               Map var10 = this.m$$C1jgWJnAXdDlTTkuY97V20KI9mWb7TsSsC9hOtKYBhrtiVFric2EIYN8x5t4BfG8hRQk31hZMo3YSyvBq7hdRILqO8kVhNH6z;
               var10.put(var11, var12);
            } catch (Exception var14) {
               var14.printStackTrace();
            }
         };
         Map var7 = var10000;
         var7.forEach(lambdaLocal8);
      }
   }

   @Override
   public String getConfigName() {
      return recoveredText$1();
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private static void a() {
      e[0] = "RA\u0019`i{LI\u0003/\noH";
      e[1] = "\u001c\u000bHX{T\u0017\u0004Y\u0017\u001aZ\u001c\u000f]M";
      e[2] = "q\u00012\u001csr}\t3W:za\u00011\u001c^n}\u0000\u0010P~xq\u001a";
      e[3] = "-w>u\u001d\u007f&x/:`g5\u007f&s";
      e[4] = "\u001bfI>9O\u0005nSqqO\u001fdK6xT_EV\u001cxT\u0002rR:e";
      e[5] = void.class;
      f[5] = "java/lang/Void";
      e[6] = "g\u0014 o?eg\u0014733j}_7-3\u007fz.ar`=";
      e[7] = "])?\u0004<D])(X0KGb(F0^@\u0013y\u0013g\u001d";
      e[8] = "9\nTM4t5\u0002U\u0006}|)\nWM\u0019h5\u000b|\u000f6v?\u000bM";
      e[9] = "\u0002qS1vx\fx\u00149qcAyYxpg#~\u001c%-},[\u00174q^8$?\rpC\u0016uE\t~@\u001e^,\u0010H\\+^\u000flIr\u000eDN\u0014n|'@;/jN7m63I.\u001dU\u0004\rqQ]v\t3g}\\U\u001f3Z|,b+/vu\rL3\u001e'D&|\u0012\u001bt_\u001dyD4|";
      e[10] = "yoT\u0012=]dz\f0|P||";
      e[11] = int.class;
      f[11] = "java/lang/Integer";
      e[12] = ".w\u0002Nh6%x\u0013\u0001\u0003\"'s\u0004[/5*";
      e[13] = "]\u0016;\u0000+X]\u0016,\\'WG],B'B@,x\u0017t\u0003";
      e[14] = "\u0017\u0017f[w\u0000\u0019\u001e!Sp\u001bT\u001fl\u0012[,\r7-ZUY5\u001f\r\u0005r(\u0015\u0016\u0019PPWL5,]g>\bE?B+\u0001\u0018\u0001 `W*4\u0014.q\\ 8E=\\\\ \"6/\\\u007f<\t\u0013\u001cq_8?\u0005!\u000eS&+\u0010#wTXH\u0015 `(6\u000e\"\u0002Zy\tN'\u007f{R\n.K\r{_";
      e[15] = long.class;
      f[15] = "java/lang/Long";
      e[16] = "$vPR\u0005\t:~J\u001dd\f:~I]J\u0010";
      e[17] = "\u0018\u0003.\u001c6]\u0006\u000b4S~]\u001c\u0001,\u0014wF\\!7\u0013k]\u001f\u0007*";
      e[18] = "\nZ6f-9Y\u001dawF9\u000e>#f=5\u0006\u001aY`/<^\u0003\"{!b\u001ffb{:e\u001b\u0001%b*$`";
      e[19] = "8IFa:r5LBZn\")5\u0005e}+5UC 1wU\f\u0003&e/5JFj9O";
      e[20] = "31\u0017\u000eXg59T\r*kc}HSFY09\u0016\t\u0016\u000e4{EKD7p=TM*3>>\u0012FC56}\u00114";
      e[21] = "'vP\u001df!t#V\u0016\u0000|{nR\u001dlN,#\u000bC;\u0019/-N\u001e`yih\u0002B\u0000s*}_\u0011a m*Nz";
      e[22] = "{\u001e32\u0001\u0017:\u0018'ty\u001d*\u00048n\u0015/}Ia6FxzHg3\u000b\u0011|@$0y";
      e[23] = "[~S\u001f\u001ca\u0006`F\u0019sr\u000f|}Y1f\u0005fsH\u0011p\t|4\u0018\tp\u001dn\r\\Oa\u001b\u0000\r\\\u0014 \r|PB\u0001&b";
      e[24] = "\u001fQ^\u001eyMDEW\u001f\u0001`jTm4`YAO\u0001?<\u000bPlc!>kwKX\u001ed\n\u0013l[\u0017p\nwl\u0006\u0005Hi_rlX~kgaU\u000e|Vl\u0012VYO_`Ks\u001fMHwCa9YIq|\r/EWn\u0013^\u001fs\\\u0012o[8Qt@\u0015m>AYdkL\\ABN`|ehB\u001ePAT~\u000bNF<Zx\u0003\u0015HQ\u0015d\u000bK,";
      e[25] = "\u001b\u0001=x\t-F\u001f(~f8N\u0013Z\u007f\u001c<]\u0011c;Z-[\u007fg8\u0002#\u001b\u0015g7\u0000!\"D*9[*E\u00033)\u001aQ";
      e[26] = "5;5V7|u3&EE`'r(\t\u001cE7\u001acT#hzo!Y\u001cjW$:k\u0002tg\u001c\u001ew:F@\u0006\u001au*Xzn\u0000u\u0003EG&:\r\u0014A3\u0004gm4_j\"\u0015f,?Z'\u001dotGWehP}dn\"dJ?`1d\u0014P\u0002oW/iR\fYVg:O(9G\u0011#4z8nf1S?yvfX\u000b<40:5D <n^eI!w24eF#u\u000b";
      e[27] = "Pn\u0018]lz\u0010f\u000bN\u001efB')\u007fOh<6\u0013cxb\u000eh\u001c_\u007f~ Z,ZRy2eIRc9\"@,CRe\u0016b\r@WH\u0001N\f\u0004\u007f\u007f\u0013YMB'|\u0005YD`{F%Z7\u0007E\u007fQv\u0014`tn)P\u0004fNZ4n3T}Q\u0015N\u0012fbX\u0000u\u000e\u0000!E$j0?#~\nyLU#q\b{u\u0000#fVb\u0012Eb~V\u000b";
      e[28] = "9\u0010\f/\u000fB4\u0015\b\u0014Z\u0018.!\u001f\u007fT\u007foS\u001fvUF3R\u0015v4D$\u0010KoS\u0003=\u0000\n\u0014";
      e[29] = "\u001b#\f\u001d9<\u0016&\b&z|\n_O\u0019~e\u0016?\t\\29vfIZfa\u0016 \f\u0016:\u0001O`\nBba\t%F\u001e\u0002";
      e[30] = "#=\u0011HxBv,\u001d\u001f\u0017Hi \u000b[LLz*\u000e{mYx,m\u001cgL.:\n[~\\oA";
      e[31] = "{k\u00130[z&u\u000664o9P\u001du4k>oO6\tf;kt";
      e[32] = "j\u000e\u000e\u0013%/g\u000b\n(d\u007fb\u0015\nE\u001e+8\u000e\u0010H~m}BL('-{\u0016\u0014Hah7Jt";
      e[33] = "|ZXsN\u0004zR\u001bp<\u0011&1\u001b3]\u000b.j]3Q\u0012/S\u0019u@\u0014A";
      e[34] = "fx?^Z95-9U<d:`=^PVi'`\u0002\u0001\u0001j,b\u0003Nhl$!\u0000<8h`9Y\\~-,e9";
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "blocks";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "colors.json";
   }

   static {
      String[] var21 = new String[]{"X\u0091J\u00b0\u00a0j", "\u00a8\u0015T cx", "3\u0001\u0005\u00cd3Ht~\u0016\u0087\u00b1"};
      a = var21;
      String[] var22 = new String[3];
      b = var22;
      long[] var23 = new long[]{
         3304645781253720500L,
         7210446670668997983L,
         -7263634935166370892L,
         -2275130484118051541L,
         -5402364015516824571L,
         -4918922973789535545L,
         5425197128330755113L,
         -721795093347095003L,
         9043254486816481057L,
         6445943857498802676L,
         -2310734914975399053L
      };
      c = var23;
      Integer[] var24 = new Integer[11];
      d = var24;
      Object[] var25 = new Object[]{
         "RA\u0019`i{LI\u0003/\noH",
         "\u001c\u000bHX{T\u0017\u0004Y\u0017\u001aZ\u001c\u000f]M",
         "q\u00012\u001csr}\t3W:za\u00011\u001c^n}\u0000\u0010P~xq\u001a",
         "-w>u\u001d\u007f&x/:`g5\u007f&s",
         "\u001bfI>9O\u0005nSqqO\u001fdK6xT_EV\u001cxT\u0002rR:e",
         void.class,
         "g\u0014 o?eg\u0014733j}_7-3\u007fz.ar`=",
         "])?\u0004<D])(X0KGb(F0^@\u0013y\u0013g\u001d",
         "9\nTM4t5\u0002U\u0006}|)\nWM\u0019h5\u000b|\u000f6v?\u000bM",
         "\u0002qS1vx\fx\u00149qcAyYxpg#~\u001c%-},[\u00174q^8$?\rpC\u0016uE\t~@\u001e^,\u0010H\\+^\u000flIr\u000eDN\u0014n|'@;/jN7m63I.\u001dU\u0004\rqQ]v\t3g}\\U\u001f3Z|,b+/vu\rL3\u001e'D&|\u0012\u001bt_\u001dyD4|",
         "yoT\u0012=]dz\f0|P||",
         int.class,
         ".w\u0002Nh6%x\u0013\u0001\u0003\"'s\u0004[/5*",
         "]\u0016;\u0000+X]\u0016,\\'WG],B'B@,x\u0017t\u0003",
         "\u0017\u0017f[w\u0000\u0019\u001e!Sp\u001bT\u001fl\u0012[,\r7-ZUY5\u001f\r\u0005r(\u0015\u0016\u0019PPWL5,]g>\bE?B+\u0001\u0018\u0001 `W*4\u0014.q\\ 8E=\\\\ \"6/\\\u007f<\t\u0013\u001cq_8?\u0005!\u000eS&+\u0010#wTXH\u0015 `(6\u000e\"\u0002Zy\tN'\u007f{R\n.K\r{_",
         long.class,
         "$vPR\u0005\t:~J\u001dd\f:~I]J\u0010",
         "\u0018\u0003.\u001c6]\u0006\u000b4S~]\u001c\u0001,\u0014wF\\!7\u0013k]\u001f\u0007*",
         "\nZ6f-9Y\u001dawF9\u000e>#f=5\u0006\u001aY`/<^\u0003\"{!b\u001ffb{:e\u001b\u0001%b*$`",
         "8IFa:r5LBZn\")5\u0005e}+5UC 1wU\f\u0003&e/5JFj9O",
         "31\u0017\u000eXg59T\r*kc}HSFY09\u0016\t\u0016\u000e4{EKD7p=TM*3>>\u0012FC56}\u00114",
         "'vP\u001df!t#V\u0016\u0000|{nR\u001dlN,#\u000bC;\u0019/-N\u001e`yih\u0002B\u0000s*}_\u0011a m*Nz",
         "{\u001e32\u0001\u0017:\u0018'ty\u001d*\u00048n\u0015/}Ia6FxzHg3\u000b\u0011|@$0y",
         "[~S\u001f\u001ca\u0006`F\u0019sr\u000f|}Y1f\u0005fsH\u0011p\t|4\u0018\tp\u001dn\r\\Oa\u001b\u0000\r\\\u0014 \r|PB\u0001&b",
         "\u001fQ^\u001eyMDEW\u001f\u0001`jTm4`YAO\u0001?<\u000bPlc!>kwKX\u001ed\n\u0013l[\u0017p\nwl\u0006\u0005Hi_rlX~kgaU\u000e|Vl\u0012VYO_`Ks\u001fMHwCa9YIq|\r/EWn\u0013^\u001fs\\\u0012o[8Qt@\u0015m>AYdkL\\ABN`|ehB\u001ePAT~\u000bNF<Zx\u0003\u0015HQ\u0015d\u000bK,",
         "\u001b\u0001=x\t-F\u001f(~f8N\u0013Z\u007f\u001c<]\u0011c;Z-[\u007fg8\u0002#\u001b\u0015g7\u0000!\"D*9[*E\u00033)\u001aQ",
         "5;5V7|u3&EE`'r(\t\u001cE7\u001acT#hzo!Y\u001cjW$:k\u0002tg\u001c\u001ew:F@\u0006\u001au*Xzn\u0000u\u0003EG&:\r\u0014A3\u0004gm4_j\"\u0015f,?Z'\u001dotGWehP}dn\"dJ?`1d\u0014P\u0002oW/iR\fYVg:O(9G\u0011#4z8nf1S?yvfX\u000b<40:5D <n^eI!w24eF#u\u000b",
         "Pn\u0018]lz\u0010f\u000bN\u001efB')\u007fOh<6\u0013cxb\u000eh\u001c_\u007f~ Z,ZRy2eIRc9\"@,CRe\u0016b\r@WH\u0001N\f\u0004\u007f\u007f\u0013YMB'|\u0005YD`{F%Z7\u0007E\u007fQv\u0014`tn)P\u0004fNZ4n3T}Q\u0015N\u0012fbX\u0000u\u000e\u0000!E$j0?#~\nyLU#q\b{u\u0000#fVb\u0012Eb~V\u000b",
         "9\u0010\f/\u000fB4\u0015\b\u0014Z\u0018.!\u001f\u007fT\u007foS\u001fvUF3R\u0015v4D$\u0010KoS\u0003=\u0000\n\u0014",
         "\u001b#\f\u001d9<\u0016&\b&z|\n_O\u0019~e\u0016?\t\\29vfIZfa\u0016 \f\u0016:\u0001O`\nBba\t%F\u001e\u0002",
         "#=\u0011HxBv,\u001d\u001f\u0017Hi \u000b[LLz*\u000e{mYx,m\u001cgL.:\n[~\\oA",
         "{k\u00130[z&u\u000664o9P\u001du4k>oO6\tf;kt",
         "j\u000e\u000e\u0013%/g\u000b\n(d\u007fb\u0015\nE\u001e+8\u000e\u0010H~m}BL('-{\u0016\u0014Hah7Jt",
         "|ZXsN\u0004zR\u001bp<\u0011&1\u001b3]\u000b.j]3Q\u0012/S\u0019u@\u0014A",
         "fx?^Z95-9U<d:`=^PVi'`\u0002\u0001\u0001j,b\u0003Nhl$!\u0000<8h`9Y\\~-,e9"
      };
      e = var25;
      String[] var26 = new String[35];
      var26[5] = "java/lang/Void";
      var26[11] = "java/lang/Integer";
      var26[15] = "java/lang/Long";
      f = var26;
   }
}
