package me.mioclient;

import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.ComponentHolder;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ItemEnchantmentsComponent;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;
import net.minecraft.world.World;

public final class MioType1060 implements MioContract1416 {
   private static int protectionSeed = 829520662;
   private static final String c = "Illegal constructor call";
   private static final long[] d;
   private static final Integer[] e;
   private static final long[] f;
   private static final Long[] g;
   private static final Object[] h;
   private static final String[] i;

   private MioType1060() {
      throw new IllegalArgumentException(c);
   }

   public static int m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(RegistryKey var0, ItemStack var1) {
      ItemStack var4 = var1;
      if (var4.isEmpty()) {
         return 0;
      }

      int var6 = 489257372;
      ItemStack var5 = var1;
      Set var7 = m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var5, var6);
      Iterator var2 = var7.iterator();

      Entry var3;
      RegistryEntry var11;
      RegistryKey var12;
      do {
         Iterator var8 = var2;
         if (!var8.hasNext()) {
            return 0;
         }

         Iterator var9 = var2;
         var3 = (Entry)var9.next();
         Entry var10 = var3;
         RegistryEntry var10000 = (RegistryEntry)var10.getKey();
         var12 = var0;
         var11 = var10000;
      } while (!var11.matchesKey(var12));

      Entry var13 = var3;
      return var13.getIntValue();
   }

   public static int m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      RegistryKey var0, EquipmentSlot var1, LivingEntity var2
   ) {
      EquipmentSlot var4 = var1;
      LivingEntity var3 = var2;
      ItemStack var6 = var3.getEquippedStack(var4);
      RegistryKey var5 = var0;
      return m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5, var6);
   }

   public static int m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(RegistryKey var0, EquipmentSlot var1) {
      ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      EquipmentSlot var3 = var1;
      RegistryKey var2 = var0;
      return m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var2, var3, (LivingEntity)var4);
   }

   public static boolean m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(RegistryKey var0, ItemStack var1) {
      ItemStack var3 = var1;
      RegistryKey var2 = var0;
      return m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var2, var3) > 0;
   }

   public static boolean m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
      RegistryKey var0, EquipmentSlot var1, LivingEntity var2
   ) {
      LivingEntity var5 = var2;
      EquipmentSlot var4 = var1;
      RegistryKey var3 = var0;
      return m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3, var4, var5) > 0;
   }

   public static boolean m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
      RegistryKey var0, EquipmentSlot var1
   ) {
      EquipmentSlot var3 = var1;
      RegistryKey var2 = var0;
      return m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var2, var3) > 0;
   }

   public static Map m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(ItemStack var0, int var1) {
      ItemStack var6 = var0;
      if (var6.isEmpty()) {
         return Collections.emptyMap();
      }

      HashMap var2 = new HashMap();
      int var8 = (1388620424 ^ var1 >>> 4) - 976884644 ^ protectionSeed & var1;
      ItemStack var7 = var0;
      Set var9 = m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var7, var8);
      Iterator var3 = var9.iterator();

      while (true) {
         Iterator var10 = var3;
         if (!var10.hasNext()) {
            return var2;
         }

         Iterator var11 = var3;
         Entry var4 = (Entry)var11.next();
         Entry var12 = var4;
         RegistryEntry var13 = (RegistryEntry)var12.getKey();
         Optional var5 = var13.getKey();
         Optional var14 = var5;
         if (!var14.isEmpty()) {
            Optional var15 = var5;
            RegistryKey var10001 = (RegistryKey)var15.get();
            Entry var16 = var4;
            int var17 = var16.getIntValue();
            Integer var20 = var17;
            RegistryKey var19 = var10001;
            HashMap var18 = var2;
            var18.put(var19, var20);
         }
      }
   }

   private static Set m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(ItemStack var0, int var1) {
      Item var3 = Items.ENCHANTED_BOOK;
      ItemStack var2 = var0;
      if (var2.isOf(var3)) {
         ComponentType var5 = DataComponentTypes.STORED_ENCHANTMENTS;
         ItemStack var4 = var0;
         if (((ComponentHolder)var4).contains(var5)) {
            ComponentType var7 = DataComponentTypes.STORED_ENCHANTMENTS;
            ItemStack var6 = var0;
            ItemEnchantmentsComponent var8 = (ItemEnchantmentsComponent)((ComponentHolder)var6).get(var7);
            return var8.getEnchantmentEntries();
         }
      }

      ItemStack var9 = var0;
      ItemEnchantmentsComponent var10 = var9.getEnchantments();
      return var10.getEnchantmentEntries();
   }

   public static RegistryEntry m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(RegistryKey var0) {
      ClientWorld var1 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      DynamicRegistryManager var10000 = ((World)var1).getRegistryManager();
      RegistryKey var3 = RegistryKeys.ENCHANTMENT;
      DynamicRegistryManager var2 = var10000;
      Registry var9 = var2.getOrThrow(var3);
      RegistryKey var4 = var0;
      Identifier var6 = var4.getValue();
      Registry var5 = var9;
      Optional var10 = var5.getEntry(var6);
      Object var8 = null;
      Optional var7 = var10;
      return (RegistryEntry)var7.orElse(var8);
   }

   public static RegistryEntry m$$wse7CHyQfkqi4pJVn1DQZnlc7asXhxvJH8K0GHtRFZcwdktfUACQQosUB68OCfSPHsyENMroOhnBkeSaGEG2RyOEyzhaFhafb(String var0, int var1) {
      int var3 = ((513435518 + var1 >>> 5 | 513435518 + var1 << 27) ^ var1 >>> 8) - protectionSeed;
      String var2 = var0;
      RegistryKey var4 = m$$zAvTj10yGsBx4fkSSTSvlspSHfukzFsLKh1usse5vbaFwNkGkLi9RCWToTOsGhuB8wPwGI1aVg2uTLXvnqdr8J0bYy488GBqZ(var2, var3);
      return m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var4);
   }

   public static RegistryKey m$$zAvTj10yGsBx4fkSSTSvlspSHfukzFsLKh1usse5vbaFwNkGkLi9RCWToTOsGhuB8wPwGI1aVg2uTLXvnqdr8J0bYy488GBqZ(String var0, int var1) {
      RegistryKey var10000 = RegistryKeys.ENCHANTMENT;
      String var2 = var0;
      Identifier var4 = Identifier.ofVanilla(var2);
      RegistryKey var3 = var10000;
      return RegistryKey.of(var3, var4);
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }

   static {
      long[] var0 = new long[]{
         -8796378538306167984L,
         -8942155492564059756L,
         -369108686318000998L,
         1128660046387239338L,
         -7126740673590023941L,
         -1453565634526201265L,
         -8615658951264286382L,
         -455057555139945142L,
         3279868773697694674L,
         4499810989245103631L
      };
      d = var0;
      Integer[] var1 = new Integer[10];
      e = var1;
      long[] var2 = new long[]{3665408936120617103L, 1120846446108036454L, 2163002234208859368L};
      f = var2;
      Long[] var3 = new Long[3];
      g = var3;
      Object[] var4 = new Object[]{
         "N\u0006x:F6N\u0006ofJ9TMoxJ,S<5'\u001bk",
         "|V*B\u001ayb^0\rgib",
         "\u0000\u0007U\r;8\u0000\u0007BQ77\u001aLBO7\"\u001d=\u0010\u0014oh",
         "\u007fq&=\u0015S\u007fq1a\u0019\\e:1\u007f\u0019IbKc$A\b",
         boolean.class,
         "Qfc\u0013OyQftOCvK-tQCcL\\.\u000e\u0011!",
         "\u001f\u0018\u0014S!\u0001\u0014\u0017\u0005\u001c@\u000f\u001f\u001c\u0001F",
         "A<}\u0014\nt_4g[kq_4d\u001bEm",
         "\u0000Avx7\u001b\u0000Aa$;\u0014\u001a\na:;\u0001\u001d{7ehC",
         "\u001dq4\u001d6F\u001dq#A:I\u0007:#_:\\\u0000Kr\nm\u001f",
         "N\u0001cc]\fN\u0001t?Q\u0003TJt!Q\u0016S;%~\u0007]",
         "Y2jwivY2}+eyCy}5elD\b+m1*",
         "r'2jx\u0001r'%6t\u000ehl%(t\u001bo\u001dpw-",
         "y{yY\u000bbwr>Q\fy:ss\u0010\u0000fN{\u0004v0lM[\u0001P oCO\u0001z)T`jd\u0005\u000b9$F1Q\u000f9F]\u0011\u00008TEp!\r\u000b\u007fF|%`6\u007f~Q\u000ev\u0015Z@i\"@\u00159\u007f&\u001dW&=P\\\u0011VVKyPbl\u000f[G-\u001dW ] G#l ]!P<{\u0010",
         int.class,
         ",-;\u0014}C'\"*[\u001aA2)*\u0010!",
         "z|c\u0004&\u001ddtyKA\u001cuot\u0011g\u001a",
         ")\u0002\u0016\u001b2T-\u001f\u0016\n/Tn\u0010Y\u001d(H4\u001fT@3_*\u0013[\u001a/\u0013\u000f\u0014R\u000b?Ir?V\u001a\u0011\\0R}\u0000(O9",
         "&f_Xfn8nE\u0017\u000bt kLZ<r#iZ",
         "@\u00117\u00024\u0019^\u0019-MW\rZ",
         "\u0001BX@*\u0016\u0001BO\u001c&\u0019\u001b\tO\u0002&\f\u001cx\u001aV\u007fO",
         "Yn\n\"M\u0015Yn\u001d~A\u001aC%\u001d`A\u000fDTO?\u0010E",
         "L%)I\u000f;L%>\u0015\u00034Vn>\u000b\u0003!Q\u001flTRf",
         "lV\u0018^\u007fugY\t\u0011\u0002mt^\u0000X",
         "\u0010qjS{Q\u001ex-[|JSy`\u001aW}\nQ!RY\b2y\u0001\r~y\u0012p\u0015X\\\u0006KS Uko\u000f#3J'P\u001fg,h[{3r\"yPq?#1TPq%P#Tsm\u000eu\u0010ySi8c-\u0006_w,v/\u007fX\tOs,h$g\tD\u000eRuXIAss^[)-\u0001sS",
         long.class,
         "+oJJFS<&\u001dI*\\(0\u000e\\mLAe\u0001P\u0014\u0018&/L@X\"+oJJFS<&\u001dI*",
         "3M@|;)0\u0010VuE74]Z\u001by6\"V\u0016w7n>G&",
         "KN\u0019zh\u001aKE[yX\u001a\rsA=5}KY^=h\u0011\u0005\u0001B,XA\u0010E^v4\u000fHYOF",
         "SSphX0]P{y!j\u0001AruMXU\u0005((\u001a\u000fRYx-G\u007f\u000bVs}!3\u001c\u0001.\"F3\u0017C-\u0012",
         "\u0010V-m)^\u0016\u0005\"v[p4\u001e\u0018]:I\u001f\u0005tVf\u001b\u000e&\u0016Hd{)\u0001-w>\u001aM&.~*\u001a)&sl\u0012y\u00018\u00191${9+ g&F2X#0\u0015O>\u0001\u0006v\u0017X)\t\u0014P\u0003Y/6xF\u001fG0Y+v)LL%.Q\u000bd\u001e_\u0018W\u001bI:!95\u001bR\u0010*\t\f;G\n\u0014-q`O\u001cYI=)CN\\.wdS\u0002f",
         "\u001eL:|p7\u000bPxa\nb\u0019@\u0000h{\rH[8~:a\u0006\u0003$o\n",
         "iR3+\u001cjmYp%fw=W('\nEm\u001bvqZ\u0012kQt-Z(n\u0014#\u007ff.7P3p\n`oL\"@",
         "a2k\u000e-Bb6l\u001eVVp3\u000bS1Uv\u007fg\u001diIgO7\b-U=#yP1D\rsl\u0014-\u001ea=4\b<.",
         "\u0001|)uAU\u0005wj{;HUy2yWz\u00074l&;\u0016U~0y@\u0012Yk(\u001e",
         "`]v&\u0015z8\u0016uz|o}H\u0013{7h\u00149\u0000D\u001cW29#e\u0007Mo8z_\u001fo0>:x;xh:\u0013WLD\u0011\u001a\u0017\u007f\u001f`\u00104\u0011yCc\u001c &P37\u001c^qw\u001aC5\u0015,`\u0019D\u001e#r+\u0017T5\u0003;\"@Z8\u001f\u000e#-K\u001d;\u0018\\#z\u000eY\u0013_FM\f\u0005z\u001bEs*\u000f0cAxi\u0001J*\u000eko^-`C{#d1y\u001fg(\u0019,'\u0000\n",
         "H\u0017>\tF^\u0010\\=U/KU\u0002p}Qr\u001b\u0017:E`U3^>ZLu\"rYJKU\u0001uBZRM\u000b`yplN@SyOB\u0013\u0007DkzPh\u001aaapN\u001f#e]hHr>UMTRdIQZK`o@G\\[\u0015S%jRJIW\u0015T2v\u0017D(_>\u0004\u001fa3WP4@\u001e\u0001Ql\rDL\u0010\u0015\u0002\u0005]OG\u0014eO\u0010_\u000b.?W_AE\u001f2XA\u001fy",
         "m!7\u0001Ut5j4]<ap4W|mo\u000e%m`Ze<{b\\]y\u0012IRYp~\u0000v7QA>\u0010SR@pb$qsCuO3]r\u0007]x!J3A\u0005{7J:cYA\u0017II\u0004gxcejcVi\u001bCzel]\u0006}MW_V']le@_2fp\u0003\u0003B\u0016yN<\u0001g,w7\r\fh2)\u000bQ\u0000\u007fl{iS]80\u0018",
         "s_e.\u0013\u0012-A\u007fO\u001b\u0016hS|#)F+\u000e ~~\u0000vPv6\u0003\u001d(O\u001b",
         "\u0013yj ae\u0017r).\u001bxG|q,wJ\u00170/v$\u001dMlo*vt\u0013ruK",
         "\\(r$NK\u0005'yt(^\u000f0x|Dl\\t&&\u0016;\r|`dF\u0002\t.q (\u0005\u0006&'}X\\\t-w\u001b",
         "\u000epN2\u0014J\u001a:Xeh@\u000ewRh\u0004r]2\u000b?hK\u00036[l\u0002_\u001cjU\u000fQ\\\u0018`HwUW[n2",
         "zS-G\u007f\u0013zXoDO\u0015=nt\u00033\u0005F\u0018|\u0000-\u0013=\u001cp\u00155t",
         ">ASdA'#\u001fL\tY&(YYu_ EIPo_$=J\ryVZ",
         "RI\u000ejNGRBLi~O\u0003E2j\u0019[\u0015\t^$AG\u00049",
         "~\u0012\u0006\"`\u001as\u001d\u0018|\\N.\r\u0016*0|y@Orc+}\u0015\u001cr:[$\u001a\u0017\"\\",
         "\u001bg]\u001bgn\u001fl\u001e\u0015\u001dsObF\u0017qA\u0019'\u001bO!\u0016\u0018{\u001c\u001dyw\u001bzD\u0017\u001d-OeD\u0017f)Cp\\p",
         "z|EKr$x!\u0002\u0017\u0011#z<^\u001c}\u0011+x\u0004A,F*#N\u0014-w',PJ\u0011}z;\\\u001cjyv.D{",
         "\u001blVAs5Ng\u0002EB`IbS\u0018.R\u001f&\u000eDz\u0005\u0019}C\u0010~4\u0014r]NB:J|I\u0006}4IwX\u007f",
         "\u0016'tCZz\u0004l,\u0006;k\u0018/kJ~o\u0005W{F[g\u0006;xB\\w}",
         "sw\u0017\u0016\u0003t~x\tH? #h\u0007\u001eS\u0012t%^F\u000eEsw\u0017\u0016\u0003t~x\tH?{*~X\u001fO\"%u\by\u0002&>{[H\u000f) %g",
         "R\b}O/4QUkFQ,Q\u0013]E!08SvS3+CWzF+L",
         "WtH\u0016?ES\u007f\u000b\u0018EX\u0003qS\u001a)jS2\u0003G{=Uw\u000f\u0010y\u0007P2XBE\u0006\u0003vQ\u001a>\u0002\u000fcI}",
         ">'iK^E+;+V$\u00109+QTX!=3m_$N&6.\bC\u0004k&b2",
         "M'cd{V\u0017\"zv\u0017\u000b\u00101{c{9Fu 8&nB?~:&^\u00174*>\u0017",
         "Rh\fV!M\n#\u000f\nHXO}l+\u0019V1lV7.\\\u00032Y\u000b)@-\u0000i\u000e\u0004G??\f\u00065\u0007/\u001ai\u0017\u0004[\u001b8H\u0014\u0001v\f\u0014IP)A\u001e\u0003\b\u0016qB\b\u0003\u00014-x(\u0000rS\u0013A\\,Q4\"P$\nA2\u0018d94v\u0000+o\u0018\u0014W24f\r/KTw{)0uku^\u0013>\fZxQ\r`0\u0005(\u0000\n2Z\u00117\\\u0004Q\u0001\u0019)\u0003Y6KT9Oc",
         "<\u0013<h@{dX?4)n!\u0006\\\u0015x`_\u0017f\tOjmIi5HvC{Y0eqQD<8T1AaY)emuCx*`@boynHwpx8(\u0010tfx1\nLNF{Bmrw2Wa\nCfJqq\fyRWOF>JYvog\fUPcT{j\u0016MGKEU\u0014h}E<d\u0019gc\u001b\u0000lPpfPxh[3h*1'H57M{jXy\r",
         "\u000b2\t~7SSy\n\"^F\u0016'i\u0003\u000fHh6S\u001f8BZh\\#?^tZl&\u0012Yfe\t.#\u0019v@l?\u0012EBbM<\u0017hUNLx?_GY\r>g\\QY\u0004\u001c;fqZw{\u0005_\u0005vT\u001c4N}PD\u001a\u000ez`ns(=qANR\u001a\"xTuN|aepjpCc@Jd\trnOT:5->\u001eSh_9!B]\u000bX8\"\u001eFdLr4I::G\"`\u0019]p\n2,#",
         "A\u0001\u000318 C\\Dm['AA\u0018f7\u0015\u0010\u0005B:cB\u0010MD=k%\u0010F\u0006>["
      };
      h = var4;
      String[] var5 = new String[59];
      var5[4] = "java/lang/Boolean";
      var5[14] = "java/lang/Integer";
      var5[25] = "java/lang/Long";
      i = var5;
   }
}
