package me.mioclient;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;
import java.util.stream.Stream;
import net.minecraft.component.ComponentHolder;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.TintedParticleEffect;
import net.minecraft.potion.Potion;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntry.Reference;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.ColorHelper;

public final class MioType0730 {
   private static final Map m$$YwhiJX2Iqmwa6o90Iqjrp3LXppqVR2lMFffZfg2HEYDQfRB1arbOLErlisPqgi28xpuLVlZyZIfavQT5mvAoBi2KNreNIZhWe = new HashMap();
   public static final Potion m$$i2kfzbtUr2QBaRPrIy6380WqYLQrC2WfqddInGzolwxgWS2PmQWkNAsQfraI4yDq4zVVndSxqQ780X7IJAWbPzAtgjT9EfzA5;
   private static int protectionSeed = -1235599759;
   private static final long[] a;
   private static final Integer[] b;
   private static final Object[] c;
   private static final String[] d;

   private MioType0730() {
   }

   public static Potion m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(ItemStack var0, int var1) {
      ComponentType var5 = DataComponentTypes.POTION_CONTENTS;
      ItemStack var4 = var0;
      PotionContentsComponent var2 = (PotionContentsComponent)((ComponentHolder)var4).get(var5);
      if (var2 == null) {
         return m$$i2kfzbtUr2QBaRPrIy6380WqYLQrC2WfqddInGzolwxgWS2PmQWkNAsQfraI4yDq4zVVndSxqQ780X7IJAWbPzAtgjT9EfzA5;
      }

      PotionContentsComponent var6 = var2;
      Optional var10000 = var6.potion();
      Object var8 = null;
      Optional var7 = var10000;
      RegistryEntry var3 = (RegistryEntry)var7.orElse(var8);
      if (var3 == null) {
         return m$$i2kfzbtUr2QBaRPrIy6380WqYLQrC2WfqddInGzolwxgWS2PmQWkNAsQfraI4yDq4zVVndSxqQ780X7IJAWbPzAtgjT9EfzA5;
      }

      RegistryEntry var9 = var3;
      return (Potion)var9.value();
   }

   public static Set m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(LivingEntity var0) {
      HashSet var1 = new HashSet();
      LivingEntity var7 = var0;
      DataTracker var10000 = ((Entity)var7).getDataTracker();
      TrackedData var9 = LivingEntity.POTION_SWIRLS;
      DataTracker var8 = var10000;
      List var10 = (List)var8.get(var9);
      Iterator var2 = var10.iterator();

      while (true) {
         Iterator var11 = var2;
         if (!var11.hasNext()) {
            return var1;
         }

         Iterator var12 = var2;
         ParticleEffect var3 = (ParticleEffect)var12.next();
         if (var3 instanceof TintedParticleEffect var4) {
            int var13 = 1065353216;
            TintedParticleEffect var14 = var4;
            float var10001 = var14.getRed();
            TintedParticleEffect var15 = var4;
            float var10002 = var15.getGreen();
            TintedParticleEffect var16 = var4;
            float var20 = var16.getBlue();
            float var19 = var10002;
            float var18 = var10001;
            float var17 = 1.0F;
            int var5 = ColorHelper.fromFloats(var17, var18, var19, var20);
            Map var26 = m$$YwhiJX2Iqmwa6o90Iqjrp3LXppqVR2lMFffZfg2HEYDQfRB1arbOLErlisPqgi28xpuLVlZyZIfavQT5mvAoBi2KNreNIZhWe;
            int var21 = var5;
            Integer var23 = var21;
            Map var22 = var26;
            RegistryEntry var6 = (RegistryEntry)var22.get(var23);
            if (var6 != null) {
               RegistryEntry var25 = var6;
               HashSet var24 = var1;
               var24.add(var25);
            }
         }
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private static void a() {
      c[0] = ":\u00005t[a1\u000f$;<c$\u0004$p\u0007";
      c[1] = int.class;
      d[1] = "java/lang/Integer";
      c[2] = "'\"rT\u0016`9*h\u001bqa(1eAWg";
      c[3] = "GT?\u0003\u0016LL[.LwBGP*\u0016";
      c[4] = "W\u000f7\f/vI\u0007-CLbM";
      c[5] = "\bVJ\u000b\u001d\u001d\u0003Y[Du\u001d\rVH";
      c[6] = float.class;
      d[6] = "java/lang/Float";
      c[7] = "X2i`tfX2~<xiBy~\"x|E\b/w-:";
      c[8] = "3\f$xZg3\f3$Vh)G3:V}.6bo\u0003>";
      c[9] = boolean.class;
      d[9] = "java/lang/Boolean";
      c[10] = "b;\u000e~A\u0012b;\u0019\"M\u001dxp\u0019<M\b\u007f\u0001Cc\u0014J";
      c[11] = "[&\n4L\u0003[&\u001dh@\fAm\u001dv@\u0019F\u001cG\"\u0015R";
      c[12] = "(=\u0017J1\n(=\u0000\u0016=\u00052v\u0000\b=\u00105\u0007RWlZ";
      c[13] = "rwK2(Ll\u007fQ}JPkb";
      c[14] = "\u000e3xir'\u0010;b&\u000f7\u0010";
      c[15] = "\u0004d*\u0011\u0011\u000f\u001al0^L\u000e\u001c`=\u001d\u0011)\u001aw9\u0011R";
      c[16] = "o\rIm\u0004)q\u0005S\"L)k\u000fKeE2+/PbY)h\tM";
      c[17] = void.class;
      d[17] = "java/lang/Void";
      c[18] = "g9\u0012\u001f\u0010hg9\u0005C\u001cg}r\u0005]\u001crz\u0003T\u0002J9";
      c[19] = "V!Ik\u0007`X(\u000ec\u0000{\u0015)C\"+LL\u0001\u0002j%9t)\"5\u0002HT 6` 7\r\u0003\u0003m\u0017^Is\u0010r[aY7\u000fP'Ju\"\u0001A,@ys\u0012l,@c\u0000\u0000l\u000f\\H%3A/X~3\u000e>#Fj&\fG$8\t#\u000fPXVO\u0014-j\ti\u000f\u0011PK\"jo}\"K/";
      c[20] = long.class;
      d[20] = "java/lang/Long";
      c[21] = ">W#m4=>W4182$\u001c4/8'#mfq`e";
      c[22] = "~>\b\u000b?\u0011~>\u001fW3\u001edu\u001fI3\u000bc\u0004J\u001djH48\u0010D!\u000bOmD\u001da";
      c[23] = "\u0000X\u0018Jn^\u001eP\u0002\u0005\u000f[\u001eP\u0001E!G";
      c[24] = "Cp;=s*Cp,a\u007f%Y;,\u007f\u007f0^Jy+&s";
      c[25] = "c\u0000=%\u0007\u000fc\u0000*y\u000b\u0000yK*g\u000b\u0015~:x<S_";
      c[26] = "94\u0002H\u0006l94\u0015\u0014\nc#\u007f\u0015\n\nv$\u000eOUX4";
      c[27] = "GyD\u000eQVGySR]Y]2SL]LZC\u0001\u0018\b\u000b";
      c[28] = "\u0016T~\u0014\u007fW\u0003Tf/sS\u0019\u0015thc:\u0000\r\"\u0016fE\u001cV(/f\u0006\u001aSkBs\u0006\u0002h";
      c[29] = "A}\u0015!*7\u001esV0K \u0015nR@q}\u0007bP{u8B|.";
      c[30] = "\u0017X=f`|DV>\"\fx@T\\\"7hQVg&r-O(f#skS\u0013bf6u-";
      c[31] = "\n\u007f|:~xE>!s\u001d$W=q-q\u0016\u0004x*q%AG$*sv>[\u007f J`$\u0001xz5|\u007f\u000bAl/&xQ>pt,A";
      c[32] = "?J\u001b\u001fB\u0005h\r\u0007F;\u00131I3\u0013P\u001dVY\u001c\u0015\u0001\fiJ\u0000\u001fW}<C\u001a\u0006C\u001c-^\f\u0016;";
      c[33] = "6%;\u001c3\u000bn31\u000bW\bk&\u001b\u0001+\u0012Q=\u001f\u00040\u0000qZ,\u0005lPf%0^fi1#l\rg\u0000f\"nPW";
      c[34] = "5\u007f\u0010 8\fg+S#W\t \b\nd:n`~\u0011c)Ud;T}WTa:\u0012alP$\u007f\f\u001f";
      c[35] = "k\u0011%xym<\u001asj\u0001tm\b.amF<Nv?>\u0011i\r+cxi>J7:\u0001";
      c[36] = "\u0006#\t/]\r\u0002|\r(?\u0016V1\u000f3S$\u0002wPd\u000es\u0006/\n;X\u0017G$\t.?I\u00002\u0013*\u0004MEw\rT";
      c[37] = "9\u0015|#48>I9.D&9\u000e\" (\u0014iO\u007fyD>1I{,;\"jCB";
      c[38] = "!z!\u0005^{/|j\u0017f\u0014\t{I?\u0007-\"`%4[\u007f3CG*Y\u001f\u0014d|\u0015\u0003~pC\u007f\u001c\u0017~\u0014C\"\u000e/\u001d<]HS\u0019\u001f\u0004Nq\u0005\u001b\"\u000f=rR(+\u0003dW\u0014*<\u0014lE2>=\u0012S)$\"#\r<z\u0014\u0014(q@\u007f36\u0000#:I5&-\u0007DhW&6-OXn\u000b\u007f-~q^\u000b;+`\u0018\u0013\u0003}thg\u000fXwM";
      c[39] = "T3\t\u0007Y+\u0000&]Vi9].J<Rn\u000bK\bP\u0016.Dp\f\u0015S0:";
      c[40] = "[U$zsP\nXs \u0013^\\\f0F(\t\nir*lIERvo)W;";
      c[41] = "\u007f!ZZ!Xg&\u001eVO\u0000r1F^#2\"}\u0018\bse~\"\u0018_1\u001cn(IXO_$2ZGt[awD9";
      c[42] = "v\u000fYB=M)\u0001\u001aS\\\\&\u0017$N,@OR\u001b\u001f3\f(P\u001fR%<";
      c[43] = "dP[a3\u00067^X%_\u0015#\\:%d\u0012\"^\u0001!!W< \u0000$ \u0011 \u001b\u0004ae\u000f^\u001a\u0001`#\u0013e\u001eD%=m";
      c[44] = "2M$#R{rDwt \"`Uu-L\u00100\u0019/w\u0011G1P('\u0010.fQ*z ";
      c[45] = "lv^j,q,\u007f\r=^(>n\u000fd2\u001an\"U=bMokRnn$8jP3^";
      c[46] = "{E\u0005,aj4\u0004Xe\u00026&\u0007\b;n\u0004uBSe2Sw\u0002U12: \u0003Wl\u0002o2F\u0005lk83DX\\>*v\u0016X5i+tKh`{n&K\u00017zl{{\u001599j \u0004\tb3S";
      c[47] = "g.4l8\bg\"vd\u0006\u0006:2jzj4j~6$\u0006^9(q\u007fxZf,v\u001d";
      c[48] = "vm)\u0001_9'% \u0000::;:6\u0017F<=Wu\u001d\u0001:&&*\u0013B+G";
      c[49] = "\u0011PrYa~\u0003\u0015q\u001a\u001bm\u0014\u0001J\u001b {\u0004\u0013q\u001fe>\u001amtX'kH\nv\\j}x";
      c[50] = "n\u0015E{\u007fUoSAc\u001d\u0001h\t\\E'Q0\\$}'\u00140\u0003F/sW3l";
      c[51] = "TVe57\u000f\u0014_6bEV\u0006N4;)dV\u0002nb~3WKi1uZ\u0000JklE";
   }

   static {
      long[] var19 = new long[]{
         -7617012466326299397L,
         5741427298446829376L,
         -5118530534107138657L,
         3434910855600106747L,
         912161278273463835L,
         971253153284826234L,
         6598179342670881878L,
         2427369380131134908L,
         6272898566802853284L,
         7892845561977954267L,
         -3694260665809985844L,
         23757667034948635L,
         2737201225466679385L,
         -1620722198317440590L,
         5474625967880830817L,
         6997983492872551874L
      };
      a = var19;
      Integer[] var20 = new Integer[16];
      b = var20;
      Object[] var21 = new Object[]{
         ":\u00005t[a1\u000f$;<c$\u0004$p\u0007",
         int.class,
         "'\"rT\u0016`9*h\u001bqa(1eAWg",
         "GT?\u0003\u0016LL[.LwBGP*\u0016",
         "W\u000f7\f/vI\u0007-CLbM",
         "\bVJ\u000b\u001d\u001d\u0003Y[Du\u001d\rVH",
         float.class,
         "X2i`tfX2~<xiBy~\"x|E\b/w-:",
         "3\f$xZg3\f3$Vh)G3:V}.6bo\u0003>",
         boolean.class,
         "b;\u000e~A\u0012b;\u0019\"M\u001dxp\u0019<M\b\u007f\u0001Cc\u0014J",
         "[&\n4L\u0003[&\u001dh@\fAm\u001dv@\u0019F\u001cG\"\u0015R",
         "(=\u0017J1\n(=\u0000\u0016=\u00052v\u0000\b=\u00105\u0007RWlZ",
         "rwK2(Ll\u007fQ}JPkb",
         "\u000e3xir'\u0010;b&\u000f7\u0010",
         "\u0004d*\u0011\u0011\u000f\u001al0^L\u000e\u001c`=\u001d\u0011)\u001aw9\u0011R",
         "o\rIm\u0004)q\u0005S\"L)k\u000fKeE2+/PbY)h\tM",
         void.class,
         "g9\u0012\u001f\u0010hg9\u0005C\u001cg}r\u0005]\u001crz\u0003T\u0002J9",
         "V!Ik\u0007`X(\u000ec\u0000{\u0015)C\"+LL\u0001\u0002j%9t)\"5\u0002HT 6` 7\r\u0003\u0003m\u0017^Is\u0010r[aY7\u000fP'Ju\"\u0001A,@ys\u0012l,@c\u0000\u0000l\u000f\\H%3A/X~3\u000e>#Fj&\fG$8\t#\u000fPXVO\u0014-j\ti\u000f\u0011PK\"jo}\"K/",
         long.class,
         ">W#m4=>W4182$\u001c4/8'#mfq`e",
         "~>\b\u000b?\u0011~>\u001fW3\u001edu\u001fI3\u000bc\u0004J\u001djH48\u0010D!\u000bOmD\u001da",
         "\u0000X\u0018Jn^\u001eP\u0002\u0005\u000f[\u001eP\u0001E!G",
         "Cp;=s*Cp,a\u007f%Y;,\u007f\u007f0^Jy+&s",
         "c\u0000=%\u0007\u000fc\u0000*y\u000b\u0000yK*g\u000b\u0015~:x<S_",
         "94\u0002H\u0006l94\u0015\u0014\nc#\u007f\u0015\n\nv$\u000eOUX4",
         "GyD\u000eQVGySR]Y]2SL]LZC\u0001\u0018\b\u000b",
         "\u0016T~\u0014\u007fW\u0003Tf/sS\u0019\u0015thc:\u0000\r\"\u0016fE\u001cV(/f\u0006\u001aSkBs\u0006\u0002h",
         "A}\u0015!*7\u001esV0K \u0015nR@q}\u0007bP{u8B|.",
         "\u0017X=f`|DV>\"\fx@T\\\"7hQVg&r-O(f#skS\u0013bf6u-",
         "\n\u007f|:~xE>!s\u001d$W=q-q\u0016\u0004x*q%AG$*sv>[\u007f J`$\u0001xz5|\u007f\u000bAl/&xQ>pt,A",
         "?J\u001b\u001fB\u0005h\r\u0007F;\u00131I3\u0013P\u001dVY\u001c\u0015\u0001\fiJ\u0000\u001fW}<C\u001a\u0006C\u001c-^\f\u0016;",
         "6%;\u001c3\u000bn31\u000bW\bk&\u001b\u0001+\u0012Q=\u001f\u00040\u0000qZ,\u0005lPf%0^fi1#l\rg\u0000f\"nPW",
         "5\u007f\u0010 8\fg+S#W\t \b\nd:n`~\u0011c)Ud;T}WTa:\u0012alP$\u007f\f\u001f",
         "k\u0011%xym<\u001asj\u0001tm\b.amF<Nv?>\u0011i\r+cxi>J7:\u0001",
         "\u0006#\t/]\r\u0002|\r(?\u0016V1\u000f3S$\u0002wPd\u000es\u0006/\n;X\u0017G$\t.?I\u00002\u0013*\u0004MEw\rT",
         "9\u0015|#48>I9.D&9\u000e\" (\u0014iO\u007fyD>1I{,;\"jCB",
         "!z!\u0005^{/|j\u0017f\u0014\t{I?\u0007-\"`%4[\u007f3CG*Y\u001f\u0014d|\u0015\u0003~pC\u007f\u001c\u0017~\u0014C\"\u000e/\u001d<]HS\u0019\u001f\u0004Nq\u0005\u001b\"\u000f=rR(+\u0003dW\u0014*<\u0014lE2>=\u0012S)$\"#\r<z\u0014\u0014(q@\u007f36\u0000#:I5&-\u0007DhW&6-OXn\u000b\u007f-~q^\u000b;+`\u0018\u0013\u0003}thg\u000fXwM",
         "T3\t\u0007Y+\u0000&]Vi9].J<Rn\u000bK\bP\u0016.Dp\f\u0015S0:",
         "[U$zsP\nXs \u0013^\\\f0F(\t\nir*lIERvo)W;",
         "\u007f!ZZ!Xg&\u001eVO\u0000r1F^#2\"}\u0018\bse~\"\u0018_1\u001cn(IXO_$2ZGt[awD9",
         "v\u000fYB=M)\u0001\u001aS\\\\&\u0017$N,@OR\u001b\u001f3\f(P\u001fR%<",
         "dP[a3\u00067^X%_\u0015#\\:%d\u0012\"^\u0001!!W< \u0000$ \u0011 \u001b\u0004ae\u000f^\u001a\u0001`#\u0013e\u001eD%=m",
         "2M$#R{rDwt \"`Uu-L\u00100\u0019/w\u0011G1P('\u0010.fQ*z ",
         "lv^j,q,\u007f\r=^(>n\u000fd2\u001an\"U=bMokRnn$8jP3^",
         "{E\u0005,aj4\u0004Xe\u00026&\u0007\b;n\u0004uBSe2Sw\u0002U12: \u0003Wl\u0002o2F\u0005lk83DX\\>*v\u0016X5i+tKh`{n&K\u00017zl{{\u001599j \u0004\tb3S",
         "g.4l8\bg\"vd\u0006\u0006:2jzj4j~6$\u0006^9(q\u007fxZf,v\u001d",
         "vm)\u0001_9'% \u0000::;:6\u0017F<=Wu\u001d\u0001:&&*\u0013B+G",
         "\u0011PrYa~\u0003\u0015q\u001a\u001bm\u0014\u0001J\u001b {\u0004\u0013q\u001fe>\u001amtX'kH\nv\\j}x",
         "n\u0015E{\u007fUoSAc\u001d\u0001h\t\\E'Q0\\$}'\u00140\u0003F/sW3l",
         "TVe57\u000f\u0014_6bEV\u0006N4;)dV\u0002nb~3WKi1uZ\u0000JklE"
      };
      c = var21;
      String[] var22 = new String[52];
      var22[1] = "java/lang/Integer";
      var22[6] = "java/lang/Float";
      var22[9] = "java/lang/Boolean";
      var22[17] = "java/lang/Void";
      var22[20] = "java/lang/Long";
      d = var22;
      String var12 = "empty";
      m$$i2kfzbtUr2QBaRPrIy6380WqYLQrC2WfqddInGzolwxgWS2PmQWkNAsQfraI4yDq4zVVndSxqQ780X7IJAWbPzAtgjT9EfzA5 = new Potion(var12, new StatusEffectInstance[0]);
      Registry var16 = Registries.STATUS_EFFECT;
      Stream var10000 = ((RegistryWrapper)var16).streamEntries();
      Consumer<Reference> lambdaLocal18 = var0 -> {
         Map var10000x = m$$YwhiJX2Iqmwa6o90Iqjrp3LXppqVR2lMFffZfg2HEYDQfRB1arbOLErlisPqgi28xpuLVlZyZIfavQT5mvAoBi2KNreNIZhWe;
         Reference var1 = var0;
         StatusEffect var2 = (StatusEffect)var1.value();
         int var4 = var2.getColor();
         short var3 = 255;
         int var5 = ColorHelper.withAlpha(var3, var4);
         Integer var10001 = var5;
         Reference var8 = var0;
         Integer var7 = var10001;
         Map var6 = var10000x;
         var6.put(var7, var8);
      };
      Stream var17 = var10000;
      var17.forEach(lambdaLocal18);
   }
}
