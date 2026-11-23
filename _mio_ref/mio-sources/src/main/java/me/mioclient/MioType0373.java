package me.mioclient;

import java.util.Iterator;
import java.util.List;
import java.util.Set;
import net.minecraft.block.BedBlock;
import net.minecraft.block.Blocks;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.block.StainedGlassBlock;
import net.minecraft.block.StainedGlassPaneBlock;
import net.minecraft.component.ComponentHolder;
import net.minecraft.component.ComponentMap;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.SmithingTemplateItem;
import net.minecraft.potion.Potion;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.crash.CrashException;

public final class MioType0373 {
   private static final Text m$$G1CwcLNx8YqSziincbC0Y3RO7pCMVWWWpmCk3g8YvwesJ6U87X9ehJuqPkVTd4IlyyHmemr04oyYdy0PHiMK4a8AD0asKK06t = m$$IAD5RLJVaWKIvQ9TtMQpINmfEndsj9qgC4zZ3vaG8pkcxVGpKh4cNJjskh7bu8Bp63RaEZLrBqIzKejSg5zmn8A2s8H1XpkTj(
      "1.21 Mace", 1301490677
   );
   private static final Set m$$xn0SmaUjctWJDpVyzUlMkFZ4LLuYudIMo1hfpIzAxsxXXe2gdnZ7NT6gbUF7vmmG2B7SxV0QJ52Fp33hAbFz5DOyKeLBnjNyM;
   private static int protectionSeed = -53538909;
   private static final long[] a;
   private static final Integer[] b;
   private static final long[] c;
   private static final Long[] d;
   private static final Object[] e;
   private static final String[] f;

   private MioType0373() {
      throw new AssertionError();
   }

   public static boolean m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(Item var0, int var1) {
      if (var0 instanceof BlockItem var2) {
         BlockItem var3 = var2;
         if (var3.getBlock() instanceof ShulkerBoxBlock) {
            return true;
         }
      }

      return false;
   }

   public static boolean m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(Item var0) {
      if (var0 instanceof BlockItem var1) {
         BlockItem var2 = var1;
         if (var2.getBlock() instanceof BedBlock) {
            return true;
         }
      }

      return false;
   }

   public static boolean m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(Item var0, int var1) {
      if (var0 instanceof BlockItem var2) {
         BlockItem var3 = var2;
         if (m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3)) {
            return true;
         }

         BlockItem var4 = var2;
         if (m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var4)) {
            return true;
         }
      }

      return false;
   }

   public static boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(BlockItem var0) {
      BlockItem var1 = var0;
      if (!(var1.getBlock() instanceof StainedGlassBlock)) {
         BlockItem var2 = var0;
         if (var2.getBlock() != Blocks.TINTED_GLASS) {
            BlockItem var3 = var0;
            if (var3.getBlock() != Blocks.GLASS) {
               return false;
            }
         }
      }

      return true;
   }

   public static boolean m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(BlockItem var0) {
      BlockItem var1 = var0;
      if (!(var1.getBlock() instanceof StainedGlassPaneBlock)) {
         BlockItem var2 = var0;
         if (var2.getBlock() != Blocks.GLASS_PANE) {
            return false;
         }
      }

      return true;
   }

   public static boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      ItemStack var0, RegistryEntry var1
   ) {
      int var5 = -1968154896;
      ItemStack var4 = var0;
      Potion var6 = MioType0730.m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(var4, var5);
      List var7 = var6.getEffects();
      Iterator var2 = var7.iterator();

      StatusEffectInstance var10;
      do {
         Iterator var8 = var2;
         if (!var8.hasNext()) {
            return false;
         }

         Iterator var9 = var2;
         StatusEffectInstance var3 = (StatusEffectInstance)var9.next();
         var10 = var3;
      } while (var10.getEffectType() != var1);

      return true;
   }

   public static boolean m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(ItemStack var0, int var1) {
      ItemStack var2 = var0;
      Item var3 = var2.getItem();
      return m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var3);
   }

   public static boolean m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(Item var0) {
      Item var1 = var0;
      ComponentMap var10000 = var1.getComponents();
      ComponentType var3 = DataComponentTypes.FOOD;
      ComponentMap var2 = var10000;
      if (var2.contains(var3)) {
         Item var4 = var0;
         var10000 = var4.getComponents();
         ComponentType var6 = DataComponentTypes.CONSUMABLE;
         ComponentMap var5 = var10000;
         if (var5.contains(var6)) {
            return true;
         }
      }

      return false;
   }

   public static boolean m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(Item var0) {
      return var0 instanceof SmithingTemplateItem;
   }

   public static boolean m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(Item var0) {
      Item var1 = var0;
      ComponentMap var10000 = var1.getComponents();
      ComponentType var3 = DataComponentTypes.PROVIDES_TRIM_MATERIAL;
      ComponentMap var2 = var10000;
      return var2.contains(var3);
   }

   public static boolean m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(ItemStack var0, int var1) {
      TagKey var3 = ItemTags.PICKAXES;
      ItemStack var2 = var0;
      return var2.isIn(var3);
   }

   public static boolean m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(ItemStack var0, int var1) {
      TagKey var3 = ItemTags.AXES;
      ItemStack var2 = var0;
      return var2.isIn(var3);
   }

   public static boolean m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(ItemStack var0, int var1) {
      TagKey var3 = ItemTags.SWORDS;
      ItemStack var2 = var0;
      return var2.isIn(var3);
   }

   public static boolean m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(ItemStack var0, int var1) {
      ComponentType var4 = DataComponentTypes.CUSTOM_NAME;
      ItemStack var3 = var0;
      Text var2 = (Text)((ComponentHolder)var3).get(var4);
      if (var2 != null) {
         Text var6 = var2;
         Set var5 = m$$xn0SmaUjctWJDpVyzUlMkFZ4LLuYudIMo1hfpIzAxsxXXe2gdnZ7NT6gbUF7vmmG2B7SxV0QJ52Fp33hAbFz5DOyKeLBnjNyM;
         if (var5.contains(var6)) {
            return true;
         }
      }

      TagKey var8 = ItemTags.SPEARS;
      ItemStack var7 = var0;
      return var7.isIn(var8);
   }

   public static boolean m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW(ItemStack var0) {
      ComponentType var3 = DataComponentTypes.CUSTOM_NAME;
      ItemStack var2 = var0;
      Text var1 = (Text)((ComponentHolder)var2).get(var3);
      if (m$$G1CwcLNx8YqSziincbC0Y3RO7pCMVWWWpmCk3g8YvwesJ6U87X9ehJuqPkVTd4IlyyHmemr04oyYdy0PHiMK4a8AD0asKK06t.equals(var1)) {
         return true;
      }

      Item var5 = Items.MACE;
      ItemStack var4 = var0;
      return var4.isOf(var5);
   }

   public static int m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(ItemStack var0) {
      ComponentType var3 = DataComponentTypes.FIREWORKS;
      ItemStack var2 = var0;
      net.minecraft.component.type.FireworksComponent var1 = (net.minecraft.component.type.FireworksComponent)((ComponentHolder)var2).get(var3);
      if (var1 != null) {
         net.minecraft.component.type.FireworksComponent var4 = var1;
         return (1 + var4.flightDuration()) * 10 + 1;
      } else {
         return 1;
      }
   }

   private static Text m$$IAD5RLJVaWKIvQ9TtMQpINmfEndsj9qgC4zZ3vaG8pkcxVGpKh4cNJjskh7bu8Bp63RaEZLrBqIzKejSg5zmn8A2s8H1XpkTj(String var0, int var1) {
      String var2 = var0;
      MutableText var10000 = Text.literal(var2);
      Style var10001 = Style.EMPTY;
      boolean var3 = false;
      Boolean var5 = var3;
      Style var4 = var10001;
      var10001 = var4.withItalic(var5);
      Formatting var7 = Formatting.WHITE;
      Style var6 = var10001;
      Style var9 = var6.withColor(var7);
      MutableText var8 = var10000;
      return var8.setStyle(var9);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private static void a() {
      e[0] = "\u0016.F\bZV\u0016.QTVY\feQJVL\u000b\u0014\u0003\u001e\u0003\r";
      e[1] = ":2 \nG($::E%4#'";
      e[2] = "H-|J&?V%f\u0005A>G>k_g8";
      e[3] = "\u0013\f\u0005\u0002\u0018\u0010\u0018\u0003\u0014My\u001e\u0013\b\u0010\u0017";
      e[4] = "X5I\u0018UqX5^DY~B~^ZYkE\u000f\f\u0004\u0001+";
      e[5] = "4\u0013xQ6z4\u0013o\r:u.Xo\u0013:`)):Gc#";
      e[6] = "\u0014\u000f@Tz\u0003\u001a\u0006\u0007\\}\u0018W\u0007J\u001dC?\u0010\u001c9t*\"MS\t{\"\u000e0\u0002 CX\\;.#lf\u001a0\u000f\u000fI 9<=\u0017Pd\u000e\u001d\u001e\u001fH[\u0018\u0011\t$\u007fG\u001c5\t\u001diV\u0015#\r9N_5=\f!|q-3\\\"{|6-:8\bf<N)\rIb\t2\u0010[s\\%@\u0010]jV";
      e[7] = "\u001cD=[5T\u001cD*\u00079[\u0006\u000f*\u00199N\u0001~xBa\u0004";
      e[8] = int.class;
      f[8] = "java/lang/Integer";
      e[9] = boolean.class;
      f[9] = "java/lang/Boolean";
      e[10] = "@\f%0\r\u007f@\f2l\u0001pZG2r\u0001e]6`)Y$";
      e[11] = ">oQR6,>oF\u000e:#$$F\u0010:6#U\u001cOiv";
      e[12] = "Y<re\u0010\u0016Y<e9\u001c\u0019Cwe'\u001c\fD\u0006?xNN";
      e[13] = "@Z}P\ne@Zj\f\u0006jZ\u0011j\u0012\u0006\u007f]`?FQ>";
      e[14] = "3\u001ba^2K-\u0013{\u0011O[-";
      e[15] = "\u0014\u0012$5-C\u001a\u001bc=*XW\u001a.|\u0000~\r0f\u0010&B\u001688\u001e\u0011\u0019\f1_l7n(\u0014<\u001f}\u001e-\u000fIk!K\rFe\u0011|~+'G>\"\u0019\u0003\u001aF\u001f(\u0019\u001e\u0019m;=X7:L\u0019\u001dY\u0015<o<![?/@4)v\u0010\u001co\u001frz\u0013\u0000|<,d/&C\"\u0016CK\u00149\u000fr";
      e[16] = "-Ca5bW-CvinX7\bvwnM0y$,;\t";
      e[17] = "L\u0007M\u000f\r[L\u0007ZS\u0001TVLZM\u0001AQ=\u000b\u0013T\n";
      e[18] = "_m*MC-_m=\u0011O\"E&=\u000fO7BWlV\u0016w";
      e[19] = "t+O*\u0006It+Xv\nFn`Xh\nSi\u0011\n6_";
      e[20] = "R\u000e\u0004Qd~Y\u0001\u0015\u001e\b}W\u0003\u0017Q$";
      e[21] = "d\u007fpU\u0007!d\u007fg\t\u000b.~4g\u0017\u000b;yE6N\\y";
      e[22] = "\u0002=Aq\u0005t\t2P>xl\u001a5Yw";
      e[23] = "\"\u0011\u000egD/\"\u0011\u0019;H 8Z\u0019%H5?+O{\u001cv";
      e[24] = "_PMB;PQY\nJ<K\u001cXG\u000b\u0017|Ep\u0006C\u0019\t}X&\u001c>x]Q2I\u001c\u0007\u0004r\u0007D+n@\u0002\u0014[gQPF\u000by\u001bz|S\u0005h\u0010pp\u0002\u0016E\u0010pjq\u0004E3lAT7h\u0013hwB\n\u0017\u001fvcW\bn\u0018\b\u0000R\u000bydfFe)C5Y\u0006`Tb\u001eZf\f&b\u0013";
      e[25] = long.class;
      f[25] = "java/lang/Long";
      e[26] = ":\u000e5pW\u0019:\u000e\",[\u0016 E\"2[\u0003'4xl\u0002D";
      e[27] = "4<\u0004bC$ehX<*z3\u0002RgLo=p\u00104\u0012%]8W>X}/z\u0004`\u0012\u001dg=\u000e*Jo%nP`*'bd\u001a8Xe1:PX\u0010\";p\b*Rqe:hb\u0015{/b\u001a F%e\u0002\u0001fF'4;P2\u001ay]";
      e[28] = "X+SnI:S U635_fZ4_\u0007\r%\u0003j3;[$D4Y;\nuKS";
      e[29] = "\bp%t\u001ch^-1ug5\t6/\u007f\u000b\u0007]r~'XP\b(ts\u00167].3ag<^ #c_j\u00034\"\u0018";
      e[30] = "\u0015m!T(SL*u^DA\u00132fm~\u0011En\u001e\u0004zZ\n's\u0006&QHW";
      e[31] = "UE\u0000\u0000l5\u001eH^]\u00171\u0001Z\u001d?-h\nX\u0001Mo;T\u0012a";
      e[32] = "13jD\u0004\r53bM8Sc!oNTa3b4\u0015\u000761$h[BKd$qS8";
      e[33] = "\u007f\u001frkUdc\to7<=\u007f\u0019klP\u000f.^74\u0004X|Uwi\u0004$,Tst<7|\u0017k`U$#^q\u000b";
      e[34] = "H\u0013D\u000e\\wMDQX$i\u000e\u0007wtugp\u0016MhBmBHBTEqlzrQhv~E\u0017YY6n`rHhjZBSKmGMnR\u000fEp_y\u0013I\u001dsIy\u001akAIizi\f\u007fp\u001dVJkNaepZmtUxNm_G^YnLmXWLUP\u000b\u001bJhJn4N=K\u0016Q^E6MN+\nN<Y\u0013@\rB4\\+";
      e[35] = "g;\u0019u,\u0016bl\f#T\b!/\f>3\u0011A[3=\u00165w^0\u0011nPTY\t&\n\u001cTo\t\u000e\u000b\u0002go*\r*QaI\u0017\u0006\u001e=vcM\u001e,\u0006bM\u0019+(\u0013Oc\u00136i\u0017K\u007fKt)Wq[L\u0010, uxL\u0000\u0010\u0016g\u007f\u0013\":'Ij+u\u0011<0<\u001b49\u0003|N$O>\\d>\f%5Wbfvq>]v;\u001dv2Us\u0003";
      e[36] = "'<\u007f9\u000br*ch<7I\u0003{_\bVp(`3\u0003\n\"9CQ\u001d\bB\u001edj\"R#zCi+F#\u001eC49~@6]^dHB\u000eNg2J\u007f\u0005=deyv\tdA#{a\u001elS\u0005o`\u0018S?\u0013s~\u0007<l#Eu{@i\u0004g]):_\u0002wp\rD~`wk'ONYWg `q6S'za\u000eg\tk9sceU`{\u0003";
      e[37] = "3p\u001c'n}v F+\u0014hc`\u0018}xZ3,F+(\r>n\u001b!i=o$\nj\u001471z\nzfub$@\u001a";
      e[38] = "[y@cV`\fsPc=nK4b9d6\u0000`UsaT(cWbok\n~\u0013<BM\biu:Y2]xn=B27]R9pz*#UIL2;}\u0011d[q\"'lG~`>%b9]i5\"\u0010c}O#xIB`T\\js[}lWy\u0012?\u0001ZV\u007f\u00129zM\u000b}f\u0003\u0000g\u0003%WsE7Y)-=\u0003{\u0019h@?_p[\u0018H;[3\nrB{\\\u000b";
      e[39] = "L+\u001eY:(\u0019+\u0007Q@0\u001e.\u0019L,\u0002NmI\u0010zUC \u001a\u0010=e\u0012j\u000b[@k\u0019b\u0002\u0013+l\u0015j\u0007+";
      e[40] = "U\n\u000fC$>O\u0012O|;$H\b\u0017\u0000=\"%K\u0011\u001de#G\u0000\u001cC8X";
      e[41] = "U$UROu_dRjGrL|T\u0006u/\b \u0002jRgA#M\fH\u007f\u0001\u001c";
      e[42] = "s&\u0018:\u001e\u001eu5J'`_w/\u000b4'O\u001eu\u001ci\u001b\u0019ur\u0010a\u001e!s&\u0018:\u001e\u001eu5J'`";
      e[43] = "ck\u000fX^J5`H\u0014,F5~S\u0001@te?\fW,\u0018(pJ[\u001dI*a\bf";
      e[44] = "\u007f\t/(]{:Yu$'n/\u0019+rK\\y\\v*\u001b\u000b}\u000b.x\u001b0y\u000b&q'5(U0-L2$]5\u0015";
      e[45] = "]V\u0000BgJN\tIX\fF_D\u0012E`t\u000b\u0000B\u001c6#^\u0002\u0018Nw\u001b\b_\fO\fL\\J\u0012Ie_\u0003\u0003\b\"";
      e[46] = "da\u0006\u0018Rx/lXE)z4u!JYf]0\r\u0017R\"67\u0001\u001fW\u001a";
      e[47] = "TMk\n\\WQ\u001a~\\$I\u0012YjuhT\u0000K`@Uub\u0019CnB\\p%~S]h\u0005\u0004TReug\u001cGW@\u0013{\u0016HY\u0018a\u0001)9\tKpf(>{xex\u0010IIE\u0011])?~o]\u00001K]ej\\\u0005;\bFa{\u000e~[zpw;8\tc^\u0006My\u000fmjr\u0012X0\u001bB[\u00188\u000b\u001fBS\u0011\u0004\u000eN\u001cEMo\tB\u0014@u";
      e[48] = "v\u0002w\u007fB\u00143R-s8\u0001&\u0012s%T3pW.}\u0003dz\u000fp!_\u0016%\u0004u-8Z!^hzS]-VmB";
      e[49] = "{Rvuo\\*\u0006*+\u0006\u000eu\nf&g\u0003il p`\u0017r\u001eb#>]\u0012Rp\u007f}]yU|wxe";
      e[50] = "\b\u0012i\n&\\^O}\u000b]\u0001\tTc\u000113]\u00102Ymd\tEm\u0005#[\u000fV?\u0018]\b^Bo\u001de^\u0003Vnf";
      e[51] = "`C%g\u00124e\u001401j*&W\u000b\u0014&rP?\b\u0003\u0003\u0010I:4\u0004[\u0013v>\u0013%+\to\u0015\u0007;\u00064hJ32!sx)q#\u0003\u0000:\u0003)6\u001a\u0011E\u0003\t=V$L9(&\t/5\u00117m 74@\u00104'\u001dN\u0001\u0000$+=I\u0016(\u0006\u0005rx\u001e,m#uqK\nd:7i'(]\u0004\u007fv\u0019r!T~r\u0004JcT?t\u000b'a\b46{''\u0013/cG;1\u000es\n";
      e[52] = "|*A#7R9z\u001b/MG,:Ey!u~w\u001d/M\u001d/#H\"v\u0019/+A\u001e";
   }

   static {
      long[] var45 = new long[]{
         3564245822546361740L,
         5382562180931557529L,
         2348589637999556778L,
         4157913184360675276L,
         -126967157921976444L,
         7722879248308656700L,
         1971076866503211892L,
         5394385633029908914L,
         -1246450474207937724L,
         -3040643217392572382L,
         2991517317725465561L,
         7964048906187592170L,
         5708120075912387899L,
         3903718228591756319L,
         4218198318365987369L,
         2027403776409188111L,
         -3839191789422317714L,
         -1931469562733721879L,
         8547925712200430636L,
         -5143136706416997364L,
         345295436792161284L,
         -5224073605630374762L,
         6568838916577581916L,
         3280930134460528726L,
         -3252508766850740404L,
         -6958049273701380350L,
         -2110122701408594753L,
         7031053745327608349L,
         3506089867155479100L,
         7509911300330276191L,
         -4474342517115952913L,
         -8268528694757220770L,
         -6988448165051065545L,
         -5107466209306157658L,
         4901850541229776624L,
         8417916770815468740L,
         1537358840440188938L,
         447699446153308358L,
         -3102683603396011724L,
         -8257508583392112719L
      };
      a = var45;
      Integer[] var46 = new Integer[40];
      b = var46;
      long[] var47 = new long[]{5813813824232666711L, 713447075648617234L, 5418075086842981414L};
      c = var47;
      Long[] var48 = new Long[3];
      d = var48;
      Object[] var49 = new Object[]{
         "\u0016.F\bZV\u0016.QTVY\feQJVL\u000b\u0014\u0003\u001e\u0003\r",
         ":2 \nG($::E%4#'",
         "H-|J&?V%f\u0005A>G>k_g8",
         "\u0013\f\u0005\u0002\u0018\u0010\u0018\u0003\u0014My\u001e\u0013\b\u0010\u0017",
         "X5I\u0018UqX5^DY~B~^ZYkE\u000f\f\u0004\u0001+",
         "4\u0013xQ6z4\u0013o\r:u.Xo\u0013:`)):Gc#",
         "\u0014\u000f@Tz\u0003\u001a\u0006\u0007\\}\u0018W\u0007J\u001dC?\u0010\u001c9t*\"MS\t{\"\u000e0\u0002 CX\\;.#lf\u001a0\u000f\u000fI 9<=\u0017Pd\u000e\u001d\u001e\u001fH[\u0018\u0011\t$\u007fG\u001c5\t\u001diV\u0015#\r9N_5=\f!|q-3\\\"{|6-:8\bf<N)\rIb\t2\u0010[s\\%@\u0010]jV",
         "\u001cD=[5T\u001cD*\u00079[\u0006\u000f*\u00199N\u0001~xBa\u0004",
         int.class,
         boolean.class,
         "@\f%0\r\u007f@\f2l\u0001pZG2r\u0001e]6`)Y$",
         ">oQR6,>oF\u000e:#$$F\u0010:6#U\u001cOiv",
         "Y<re\u0010\u0016Y<e9\u001c\u0019Cwe'\u001c\fD\u0006?xNN",
         "@Z}P\ne@Zj\f\u0006jZ\u0011j\u0012\u0006\u007f]`?FQ>",
         "3\u001ba^2K-\u0013{\u0011O[-",
         "\u0014\u0012$5-C\u001a\u001bc=*XW\u001a.|\u0000~\r0f\u0010&B\u001688\u001e\u0011\u0019\f1_l7n(\u0014<\u001f}\u001e-\u000fIk!K\rFe\u0011|~+'G>\"\u0019\u0003\u001aF\u001f(\u0019\u001e\u0019m;=X7:L\u0019\u001dY\u0015<o<![?/@4)v\u0010\u001co\u001frz\u0013\u0000|<,d/&C\"\u0016CK\u00149\u000fr",
         "-Ca5bW-CvinX7\bvwnM0y$,;\t",
         "L\u0007M\u000f\r[L\u0007ZS\u0001TVLZM\u0001AQ=\u000b\u0013T\n",
         "_m*MC-_m=\u0011O\"E&=\u000fO7BWlV\u0016w",
         "t+O*\u0006It+Xv\nFn`Xh\nSi\u0011\n6_",
         "R\u000e\u0004Qd~Y\u0001\u0015\u001e\b}W\u0003\u0017Q$",
         "d\u007fpU\u0007!d\u007fg\t\u000b.~4g\u0017\u000b;yE6N\\y",
         "\u0002=Aq\u0005t\t2P>xl\u001a5Yw",
         "\"\u0011\u000egD/\"\u0011\u0019;H 8Z\u0019%H5?+O{\u001cv",
         "_PMB;PQY\nJ<K\u001cXG\u000b\u0017|Ep\u0006C\u0019\t}X&\u001c>x]Q2I\u001c\u0007\u0004r\u0007D+n@\u0002\u0014[gQPF\u000by\u001bz|S\u0005h\u0010pp\u0002\u0016E\u0010pjq\u0004E3lAT7h\u0013hwB\n\u0017\u001fvcW\bn\u0018\b\u0000R\u000bydfFe)C5Y\u0006`Tb\u001eZf\f&b\u0013",
         long.class,
         ":\u000e5pW\u0019:\u000e\",[\u0016 E\"2[\u0003'4xl\u0002D",
         "4<\u0004bC$ehX<*z3\u0002RgLo=p\u00104\u0012%]8W>X}/z\u0004`\u0012\u001dg=\u000e*Jo%nP`*'bd\u001a8Xe1:PX\u0010\";p\b*Rqe:hb\u0015{/b\u001a F%e\u0002\u0001fF'4;P2\u001ay]",
         "X+SnI:S U635_fZ4_\u0007\r%\u0003j3;[$D4Y;\nuKS",
         "\bp%t\u001ch^-1ug5\t6/\u007f\u000b\u0007]r~'XP\b(ts\u00167].3ag<^ #c_j\u00034\"\u0018",
         "\u0015m!T(SL*u^DA\u00132fm~\u0011En\u001e\u0004zZ\n's\u0006&QHW",
         "UE\u0000\u0000l5\u001eH^]\u00171\u0001Z\u001d?-h\nX\u0001Mo;T\u0012a",
         "13jD\u0004\r53bM8Sc!oNTa3b4\u0015\u000761$h[BKd$qS8",
         "\u007f\u001frkUdc\to7<=\u007f\u0019klP\u000f.^74\u0004X|Uwi\u0004$,Tst<7|\u0017k`U$#^q\u000b",
         "H\u0013D\u000e\\wMDQX$i\u000e\u0007wtugp\u0016MhBmBHBTEqlzrQhv~E\u0017YY6n`rHhjZBSKmGMnR\u000fEp_y\u0013I\u001dsIy\u001akAIizi\f\u007fp\u001dVJkNaepZmtUxNm_G^YnLmXWLUP\u000b\u001bJhJn4N=K\u0016Q^E6MN+\nN<Y\u0013@\rB4\\+",
         "g;\u0019u,\u0016bl\f#T\b!/\f>3\u0011A[3=\u00165w^0\u0011nPTY\t&\n\u001cTo\t\u000e\u000b\u0002go*\r*QaI\u0017\u0006\u001e=vcM\u001e,\u0006bM\u0019+(\u0013Oc\u00136i\u0017K\u007fKt)Wq[L\u0010, uxL\u0000\u0010\u0016g\u007f\u0013\":'Ij+u\u0011<0<\u001b49\u0003|N$O>\\d>\f%5Wbfvq>]v;\u001dv2Us\u0003",
         "'<\u007f9\u000br*ch<7I\u0003{_\bVp(`3\u0003\n\"9CQ\u001d\bB\u001edj\"R#zCi+F#\u001eC49~@6]^dHB\u000eNg2J\u007f\u0005=deyv\tdA#{a\u001elS\u0005o`\u0018S?\u0013s~\u0007<l#Eu{@i\u0004g]):_\u0002wp\rD~`wk'ONYWg `q6S'za\u000eg\tk9sceU`{\u0003",
         "3p\u001c'n}v F+\u0014hc`\u0018}xZ3,F+(\r>n\u001b!i=o$\nj\u001471z\nzfub$@\u001a",
         "[y@cV`\fsPc=nK4b9d6\u0000`UsaT(cWbok\n~\u0013<BM\biu:Y2]xn=B27]R9pz*#UIL2;}\u0011d[q\"'lG~`>%b9]i5\"\u0010c}O#xIB`T\\js[}lWy\u0012?\u0001ZV\u007f\u00129zM\u000b}f\u0003\u0000g\u0003%WsE7Y)-=\u0003{\u0019h@?_p[\u0018H;[3\nrB{\\\u000b",
         "L+\u001eY:(\u0019+\u0007Q@0\u001e.\u0019L,\u0002NmI\u0010zUC \u001a\u0010=e\u0012j\u000b[@k\u0019b\u0002\u0013+l\u0015j\u0007+",
         "U\n\u000fC$>O\u0012O|;$H\b\u0017\u0000=\"%K\u0011\u001de#G\u0000\u001cC8X",
         "U$UROu_dRjGrL|T\u0006u/\b \u0002jRgA#M\fH\u007f\u0001\u001c",
         "s&\u0018:\u001e\u001eu5J'`_w/\u000b4'O\u001eu\u001ci\u001b\u0019ur\u0010a\u001e!s&\u0018:\u001e\u001eu5J'`",
         "ck\u000fX^J5`H\u0014,F5~S\u0001@te?\fW,\u0018(pJ[\u001dI*a\bf",
         "\u007f\t/(]{:Yu$'n/\u0019+rK\\y\\v*\u001b\u000b}\u000b.x\u001b0y\u000b&q'5(U0-L2$]5\u0015",
         "]V\u0000BgJN\tIX\fF_D\u0012E`t\u000b\u0000B\u001c6#^\u0002\u0018Nw\u001b\b_\fO\fL\\J\u0012Ie_\u0003\u0003\b\"",
         "da\u0006\u0018Rx/lXE)z4u!JYf]0\r\u0017R\"67\u0001\u001fW\u001a",
         "TMk\n\\WQ\u001a~\\$I\u0012YjuhT\u0000K`@Uub\u0019CnB\\p%~S]h\u0005\u0004TReug\u001cGW@\u0013{\u0016HY\u0018a\u0001)9\tKpf(>{xex\u0010IIE\u0011])?~o]\u00001K]ej\\\u0005;\bFa{\u000e~[zpw;8\tc^\u0006My\u000fmjr\u0012X0\u001bB[\u00188\u000b\u001fBS\u0011\u0004\u000eN\u001cEMo\tB\u0014@u",
         "v\u0002w\u007fB\u00143R-s8\u0001&\u0012s%T3pW.}\u0003dz\u000fp!_\u0016%\u0004u-8Z!^hzS]-VmB",
         "{Rvuo\\*\u0006*+\u0006\u000eu\nf&g\u0003il p`\u0017r\u001eb#>]\u0012Rp\u007f}]yU|wxe",
         "\b\u0012i\n&\\^O}\u000b]\u0001\tTc\u000113]\u00102Ymd\tEm\u0005#[\u000fV?\u0018]\b^Bo\u001de^\u0003Vnf",
         "`C%g\u00124e\u001401j*&W\u000b\u0014&rP?\b\u0003\u0003\u0010I:4\u0004[\u0013v>\u0013%+\to\u0015\u0007;\u00064hJ32!sx)q#\u0003\u0000:\u0003)6\u001a\u0011E\u0003\t=V$L9(&\t/5\u00117m 74@\u00104'\u001dN\u0001\u0000$+=I\u0016(\u0006\u0005rx\u001e,m#uqK\nd:7i'(]\u0004\u007fv\u0019r!T~r\u0004JcT?t\u000b'a\b46{''\u0013/cG;1\u000es\n",
         "|*A#7R9z\u001b/MG,:Ey!u~w\u001d/M\u001d/#H\"v\u0019/+A\u001e"
      };
      e = var49;
      String[] var50 = new String[53];
      var50[8] = "java/lang/Integer";
      var50[9] = "java/lang/Boolean";
      var50[25] = "java/lang/Long";
      f = var50;
      String[] var51 = new String[]{
         "1.21.11 Stone Spear",
         "1.21 Mace",
         "1.21.11 Wooden Spear",
         "1.21.11 Diamond Spear",
         "1.21.11 Copper Spear",
         "1.21.11 Netherite Spear",
         "1.21.11 Golden Spear"
      };
      String[] var16 = var51;
      String var10000 = var16[2];
      int var28 = 1301490677;
      String var27 = var10000;
      Text var52 = m$$IAD5RLJVaWKIvQ9TtMQpINmfEndsj9qgC4zZ3vaG8pkcxVGpKh4cNJjskh7bu8Bp63RaEZLrBqIzKejSg5zmn8A2s8H1XpkTj(var27, var28);
      String var10001 = var16[0];
      int var30 = 1301490677;
      String var29 = var10001;
      Text var53 = m$$IAD5RLJVaWKIvQ9TtMQpINmfEndsj9qgC4zZ3vaG8pkcxVGpKh4cNJjskh7bu8Bp63RaEZLrBqIzKejSg5zmn8A2s8H1XpkTj(var29, var30);
      String var10002 = var16[6];
      int var32 = 1301490677;
      String var31 = var10002;
      Text var54 = m$$IAD5RLJVaWKIvQ9TtMQpINmfEndsj9qgC4zZ3vaG8pkcxVGpKh4cNJjskh7bu8Bp63RaEZLrBqIzKejSg5zmn8A2s8H1XpkTj(var31, var32);
      String var10003 = var16[4];
      int var34 = 1301490677;
      String var33 = var10003;
      Text var55 = m$$IAD5RLJVaWKIvQ9TtMQpINmfEndsj9qgC4zZ3vaG8pkcxVGpKh4cNJjskh7bu8Bp63RaEZLrBqIzKejSg5zmn8A2s8H1XpkTj(var33, var34);
      String var10004 = var16[3];
      int var36 = 1301490677;
      String var35 = var10004;
      Text var56 = m$$IAD5RLJVaWKIvQ9TtMQpINmfEndsj9qgC4zZ3vaG8pkcxVGpKh4cNJjskh7bu8Bp63RaEZLrBqIzKejSg5zmn8A2s8H1XpkTj(var35, var36);
      String var10005 = var16[5];
      int var38 = 1301490677;
      String var37 = var10005;
      Text var44 = m$$IAD5RLJVaWKIvQ9TtMQpINmfEndsj9qgC4zZ3vaG8pkcxVGpKh4cNJjskh7bu8Bp63RaEZLrBqIzKejSg5zmn8A2s8H1XpkTj(var37, var38);
      Text var43 = var56;
      Text var42 = var55;
      Text var41 = var54;
      Text var40 = var53;
      Text var39 = var52;
      m$$xn0SmaUjctWJDpVyzUlMkFZ4LLuYudIMo1hfpIzAxsxXXe2gdnZ7NT6gbUF7vmmG2B7SxV0QJ52Fp33hAbFz5DOyKeLBnjNyM = Set.of(var39, var40, var41, var42, var43, var44);
   }
}
