package me.mioclient;

import java.util.Comparator;
import java.util.List;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.IntPredicate;
import java.util.function.ToIntFunction;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.registry.RegistryWrapper.WrapperLookup;
import net.minecraft.resource.featuretoggle.FeatureSet;
import net.minecraft.text.Text;
import net.minecraft.util.crash.CrashException;
import net.minecraft.world.World;

public final class MioType1445 implements MioContract0775 {
   public static final MioContract0775 m$$viwE6gyMLtRv5AX0KqBWk4YqV4lGn4UXQWrbXNUCvbaLd40KOTGLdjjml0hJHAvDVPmU1LToD5sFU7s99W5cklEIHRrVxnwXF;
   public static final MioContract0775 m$$WL56hMA5eVtI9E79IgGdAXOhJzzXPakEwmYG4qFd8QVw4XdF34gq7aVcRV0rz9cRkiM5BX9tAPx1927fNbTcpP5gejKJiOKWp;
   private final Comparator m$$VYWDCcPTvhI8XrxUFPgWY1PTMUjT8IKjrSecKmC5FdrZZlukSRzIIulZyoJbOBxbsVw8ekMy9tQNoujfA8FbFQw3chJFa5VUp;
   private static int protectionSeed = -1010243382;
   private static final long[] a;
   private static final Integer[] b;
   private static final Object[] e;
   private static final String[] f;

   public MioType1445(Comparator var1) {
      this.m$$VYWDCcPTvhI8XrxUFPgWY1PTMUjT8IKjrSecKmC5FdrZZlukSRzIIulZyoJbOBxbsVw8ekMy9tQNoujfA8FbFQw3chJFa5VUp = var1;
   }

   @Override
   public Integer[] m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioEnum0952 var1) {
      MioEnum0952 var2 = var1;
      int var10000 = var2.m$$nKQdEsoEo5JOKmmJW1OREGGK7IBX6SeasJu8KINBx2xaXTLGBBYI94EDwwOJNw47y2vBl7gW82AYAFWIJsE2fbA9RLZCkTdzM();
      MioEnum0952 var3 = var1;
      int var5 = var3.m$$bDsZ1L2IOIXQf17uUwc9CyQgSG6OXcDQN79wkLwIVuyCPFWb2Hs7mZiriw8PdcWb8gydtR2jpuU9K1CKrzxLKYqeRvujKdjrt();
      int var4 = var10000;
      IntStream var15 = IntStream.range(var4, var5);
      IntPredicate var7 = var0 -> {
         int var1x = var0;
         ItemStack var2x = MioContract0775.m$$4mne53XE4ldQIbUHAYJgLDiRBDf1a891hgL7G0XHIoTiyNZ2EYsRbxSayiGK2oVW3kMBBQMZm0WzHFxP0lCh2Haq8WwFbCuEw(var1x);
         return !var2x.isEmpty();
      };
      IntStream var6 = var15;
      IntStream var8 = var6.filter(var7);
      Stream var16 = var8.boxed();
      int var10 = -276742505;
      MioType1445 var9 = this;
      Comparator var12 = var9.m$$oKnhVVEWRMckma3HNo674v3zI652hTMR00SvnQoLviSsDSurEAJLDRG3Mh6UR8KVzq3KNlfMa34qRlVraousYvpT4VoKNMOKB(var10);
      Stream var11 = var16;
      Stream var17 = var11.sorted(var12);
      IntFunction<Integer[]> lambdaLocal14 = Integer[]::new;
      Stream var13 = var17;
      return ((java.lang.Integer[]) (java.lang.Object) (var13.toArray(lambdaLocal14)));
   }

   private Comparator m$$oKnhVVEWRMckma3HNo674v3zI652hTMR00SvnQoLviSsDSurEAJLDRG3Mh6UR8KVzq3KNlfMa34qRlVraousYvpT4VoKNMOKB(int var1) {
      Comparator var10000 = this.m$$VYWDCcPTvhI8XrxUFPgWY1PTMUjT8IKjrSecKmC5FdrZZlukSRzIIulZyoJbOBxbsVw8ekMy9tQNoujfA8FbFQw3chJFa5VUp;
      ToIntFunction<Integer> lambdaLocal3 = var0 -> {
         Integer var1x = var0;
         int var2x = var1x;
         ItemStack var3x = MioContract0775.m$$4mne53XE4ldQIbUHAYJgLDiRBDf1a891hgL7G0XHIoTiyNZ2EYsRbxSayiGK2oVW3kMBBQMZm0WzHFxP0lCh2Haq8WwFbCuEw(var2x);
         return var3x.getDamage();
      };
      Comparator var2 = var10000;
      var10000 = var2.thenComparingInt(lambdaLocal3);
      ToIntFunction<Integer> lambdaLocal5 = var0 -> {
         Integer var1x = var0;
         int var2x = var1x;
         ItemStack var3x = MioContract0775.m$$4mne53XE4ldQIbUHAYJgLDiRBDf1a891hgL7G0XHIoTiyNZ2EYsRbxSayiGK2oVW3kMBBQMZm0WzHFxP0lCh2Haq8WwFbCuEw(var2x);
         return -var3x.getCount();
      };
      Comparator var4 = var10000;
      return var4.thenComparingInt(lambdaLocal5);
   }

   private static MioContract0775 m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(Function var0) {
      Function<Integer, Comparable> lambdaLocal2 = var1x -> {
         Integer var2x = var1x;
         int var3 = var2x;
         ItemStack var5 = MioContract0775.m$$4mne53XE4ldQIbUHAYJgLDiRBDf1a891hgL7G0XHIoTiyNZ2EYsRbxSayiGK2oVW3kMBBQMZm0WzHFxP0lCh2Haq8WwFbCuEw(var3);
         Function var4 = var0;
         return (Comparable)var4.apply(var5);
      };
      Comparator var1 = Comparator.comparing(lambdaLocal2);
      return new MioType1445(var1);
   }

   private static int m$$yKKu9FKqCeJjAyraGzakFTRgRlKZD1UrW3IqDcX2whQOJ7Embwoi9iFqdQqGRCWa4xanTBDADTDvvSyGQLLmgrZFCbQ63V2WZ(ItemStack var0) {
      List var1 = ItemGroups.getGroups();
      List var4 = var1;
      ItemGroup var5 = (ItemGroup)var4.getFirst();
      if (!var5.hasStacks()) {
         ClientPlayNetworkHandler var6 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh
            .player
            .networkHandler;
         FeatureSet var10000 = var6.getEnabledFeatures();
         ClientWorld var7 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         DynamicRegistryManager var10 = ((World)var7).getRegistryManager();
         boolean var9 = true;
         FeatureSet var8 = var10000;
         ItemGroups.updateDisplayContext(var8, var9, (WrapperLookup)var10);
      }

      int var2 = 0;

      while (true) {
         List var11 = var1;
         if (var2 >= var11.size()) {
            return 999;
         }

         int var13 = var2;
         List var12 = var1;
         ItemGroup var3 = (ItemGroup)var12.get(var13);
         ItemStack var14 = var0;
         Item var15 = var14.getItem();
         ItemStack var17 = var15.getDefaultStack();
         ItemGroup var16 = var3;
         if (var16.contains(var17)) {
            return var2;
         }

         var2++;
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private static void b() {
      e[0] = "\u0018G%U\r~\u0013H4\u001aj|\u0006C4QQ";
      e[1] = int.class;
      f[1] = "java/lang/Integer";
      e[2] = "BFs,39\\Nic{9FDq$r\"\u0006ap#~8AHk";
      e[3] = "kth*#w`{yeBykp}?";
      e[4] = "/\u000bWtG|!\u0002\u0010|@gl\u0003]=|Q16\u000f\\Me\t\b*WEj:!\u000b*\u001d&+\u001e\u001e[hI\u001a46sef\u0016=\u0003hZ@\u0010\u001a:.x\"+\u00050QKyu'J[\u0018@6\u0014\u000fCz%(\rHh_&-W\f\\hJ-W\u000fZXu\u000f_HLFp1\\AI{\u007f.\u0000\u001emc";
      e[5] = ",d\u0019\u001d?\u0002,d\u000eA3\r6/\u000e_3\u00181^\\\u0004kR";
      e[6] = "Jp*Dc_DymLdD\tx \rOsPPaEA\u0006hxA\u001afwHqUOD\b\u0011R`BsaU\"s]?^Efl\u007fCuisbnH\u007fe\"qCH\u007f\u007fQcCkcTtPnKgbbm\u0011Gyvwoh@\u0007\u0015rl\u007f<iSENEmV\u0013@3dFUs,AdK";
      e[7] = long.class;
      f[7] = "java/lang/Long";
      e[8] = "_\u000b\u0017\u0010c\u0019Q\u0002P\u0018d\u0002\u001c\u0003\u001dYz'{\\~\u0010S\"|\u0018m\u0007s%XZ|<l\u0000\u000b,\r\u001bp\u0002\u0007\u0006j*>Ev_]\u0005e:S w\nS\u0000x'M6L\u0007B\na3I\u0001p\u0003L\n`2P\u001a|+kC\u000b\u001bMDl2Q,L537W*C1[;b)@\tS\u0005G4]8s";
      e[9] = "<zs\u0017~\u001a<zdKr\u0015&1dUr\u0000!@1\n'";
      e[10] = "h8Q_FPh8F\u0003J_rsF\u001dJJu\u0002\u0012G\u0012\u0000";
      e[11] = "\"[\u0006frS\"[\u0011:~\\8\u0010\u0011$~I?aE\u007f/\f";
      e[12] = "~G<~0T`O&1RHgR";
      e[13] = "xD\u007foN\bxDh3B\u0007b\u000fh-B\u0012e~:v\u0015P";
      e[14] = boolean.class;
      f[14] = "java/lang/Boolean";
      e[15] = "h}w*0]h}`v<Rr6`h<GuG23d\u0006";
      e[16] = "<{*!dx<{=}hw&0=chb!Ai=;$v}2nzb\r)f8=";
      e[17] = "Q \n[\u001fGQ \u001d\u0007\u0013HKk\u001d\u0019\u0013]L\u001aHFJ";
      e[18] = "L\u0013,cU\u0005L\u0013;?Y\nVX;!Y\u001fQ)my\rY";
      e[19] = "\u001au\u0005_#1\u0004}\u001f\u0010~0\u0002q\u0012S#\u0017\u0004f\u0016_`";
      e[20] = "<\u0004]\tx/\"\fGF0/8\u0006_\u000194x,E\u001c\u0010/8\u0006_\u000194";
      e[21] = "\\cr\u0017\n\u0015)Cy\u0018\u001bZHMr\u0013\u001f\u0000<";
      e[22] = "z\u000b\u0004\u001eS\u001at\u0002C\u0016T\u00019\u0003\u000eWb?q\u000b\u0012\t[\u0006G\u001coF\b\"R |\u0003j0\">SBc\u0018`%I\u0004S>X\u0001\u001dDk\u0004#\n\u0012\u001bM<x]a\u0002\u000f3S/\u001f\u001dB\u0019'<@%p\u0005o)k\tsC~^\u001a*\u007fCM>R+@/c\\@@K%X%~8y\"\\\u0017z7\\";
      e[23] = "R\u0016:>\u0012\u001eL\u001e qO\u001fJ\u0012-2\u0012\"V\u0003\u001f+N\u000eY\u001a";
      e[24] = "@\u0005|3P]^\rf|\u0018]D\u0007~;\u0011F\u0004-d&.ZO\u0000c1\u001f\\O";
      e[25] = "v\"P\u001f\u0003Wh*JPnMq3G\fLVs1";
      e[26] = "wj\"V4\\wj5\n8Sm!5\u00148FjPdMo\u0004";
      e[27] = "\n\"=%\u0012k\u0001-,jos\u0012*%#";
      e[28] = "\b\ne_Ip\u0016\u0002\u007f\u0010\u0001p\f\bgW\bkL?|w\tq$\u001e}]\u0013l\r\u0005";
      e[29] = "y/\u000f%u.5i\u001a3\u0018u*-\u0003;tG{l\\g%\u0010x:\n5ra?1\u001f=\u0018";
      e[30] = "Vg\nU\u001a\u0004\u0002aP.\u0014]\u0011@YJ\bVmdRPE\u000b]._Vu";
      e[31] = "FmK\u001fBlL>\tJ-6\u001b.RDA\u0004Jm\t\u001f\u0014SF4\u000bJP+\u001f;K\u001d-";
      e[32] = "\r\u0011aA=\u0003Q\n I\r\u001d[\u0013xTa/\t^&\u000f\r\u0019W\u0005jWvC\n\u0015%3";
      e[33] = "\u0002,xt\u00078[#8#z;S8,\u001d\u0000\"Lzq-J/JJ";
      e[34] = "=\u0006(\u0012:\u001f+\u0016 \u001e\u0006\u00136$=\u000fo\u001eQ\u0000z\t`\u0014)].\u000f|o?UvD<^0\u0017#\u0018\u0006";
      e[35] = "YMc&vnVO>,\tl\u0005V39e^T\u0017og3\tST*,9r\u000fOk$\t`\u0002O-1w{\u000fXo^";
      e[36] = "\u0011\u0015\u0001}NfM\u000e@u~xG\u0017\u0018h\u0012J\u0015ZD0~gH\u0015H?N-E\u0013x";
      e[37] = "\re>\n!2\fcl\u0014]+O\"6<&\u001cZJf1\u001a\u000f3W2Ib3>q7A\u0016?:a\u0007?c\t3e\u0010)\u001bqRq?4\"\u000f=s-;\u0005\u0000<df0&q\u0006\\=\n<1SV0\u001b\u0002$Sa-\u001c!\u0014Yl$\r\u0000\u007f 7\u00173'<\u0013J\u001f!$#9p!\u0012\u001e\"\u0001t p',\u001d>l@m!\u001b\u000e";
      e[38] = " /\u0006\u0017f:%f\u0000L\u0017\u0006X/oyv?s4\u0003r*mb\u0017al(\rE0ZSrl!\u0017YZflE\u0017\u0004H^\u000fm\tn\u0015h\rU\u001aWCj0^iT\u0014Y9R0qR[.E8ctO/C\u0007\u000fbS1\\h\\Re: \u0014YuG\u0012rnosW?V\u0010N\u0011W$|\u001b~(*jx8YV.nr%>Ru*,g\u000e\u0018x,\u001c";
      e[39] = ",\"xr\u001e\"<>lsb?($rn\u000e\rzh/5ba;!`9\u0019= `h\t";
      e[40] = "\u000b/Sw?#\u000e.M/\u0007+J:L`\u0007xK/W\u007f8([;Y\u0011=;_=F.m+K3(";
      e[41] = "yw\u001euJ\u0005s$\\ %_$4\u0007.Imuw\\r\u001d:v#\u000e OK1(\u001b(%S#-\u0019&[H.:[IOAq&\u0018q\u001d\n\"#g O_7'\u0019;BHuH";
      e[42] = "4aR-\\7hz\u0013%l)bcK8\u0000\u001b0.\u0012nl6ma\u001bo\\|`g+";
      e[43] = "Y\u007f\u000ba\t\\\u0005dJi9B\u000f}\u0012tUp]0L+9N\bd\f|GU\u0005sN\u0013";
      e[44] = "r\u0019f\u0007A\u0019s\u001f4\u0019=\u00000^b>d\tQ\tc0ZX^5G\u0018X'CKC'p*S1;<w5\")i\u0014F'aBG<{/lHt\u0014m9X=N7l$-NI1B\u001a[0B\u0002\u0001ZmHz7YZs-4Gt4U<[<\u007f\u001eQHj\u0017tTF6V6^9p\u0000A}G\u0007bB4M\r\ndr";
      e[45] = "L\u0011;\u000bZRF\t=\u000f4\u0007D\u0000-\u001d4\u0001H\u001f'MD\u0017X\u0017+q";
      e[46] = "NT\u0005C\u001c\u001b\u001e\u0016F[\"E\\D\u0002JE\\<0=I`x\n5>e\u0018\u001d)2\u0007R|Q)\u0004\u0007z}O\u001a\u0004$y\\\u001c\u001c\"\u0019rhp\u000b\bCjZK\u001f&\u0017_^^2\b\u001dB\u001fZ6\u0014E\u0000_\u001a\f0BdZm\b\u0013Btf[\u001a\u0014\u001dVLj4\u0001%\u0001gqMW\u0015@ON\u0001%*;\u001bM\u000b\u000e@Z\u001eL\u0015Vx\u0000M@\u0014\u001a\u0016\u0001M]Nh";
      e[47] = "@\u001b^{W\u0005\u001e\\Qc)\u001f@\tRKN\u0006X\rNaO\fa\u0002H\u0000K\u001b\u0010_N=N\u000e\u0019\u00014`V\t[\u001aR>\u0011\u0006Cd";
      e[48] = "HFONK@\u0012\u001b_\u0001/TD[~@UZOH%]QGM\u001cB\u0001\u0015J\u0016'";
      e[49] = "\u0012|%\u0014r?KseC\u000f(OfR\u001cu<^\u001a&\u0004b8L%v\u0014v6\"";
      e[50] = "FY\u0001\u0011\u0016kLA\u0007\u0015x:H\\\u0006\u0006\u0002TIR@\u000bAiB]\u0013\u0001x;HC\u0000\u0005G1PE\u0004k";
      e[51] = "\u0012\u000bWO\u00120LLXWl=\u0015\u0011E]\u00167\u0014\u001b=\r\u0001-\u0014L\\\b\u00003Lt]K\u0006-\f\u0012\u0003\f\t5r";
      e[52] = ",(=hvL#*`b\tNp3mwe|!p6)1+t%hnfUo(\u007f,\t";
      e[53] = "\u001f|\u001d6b.\tl\u0015:^%\u0014m\u000e<2^\u0013h\u0018* 8M/\u00172^2\u0018x\u0015m.$\bp\u0019Q";
      e[54] = "w1!,HT.>a{5C*+\u0018?WRwg(uZTGma(JBx=q<D,";
      e[55] = "*4/>x\u0016+42d\n\u001d=ws?l\u0015,`\u001f\u00176\u001c}\u0002\u000e0W8X\n\r5N4p\u0001\u0005\u0016dAxk~cj\u0017Ud\u0000bZ8P<\u0013;{>Ca\u0002\u000bq\"{+\u00143{\u0019^\u0018u=T'*8\n\u0010@!T\t*bU\nQ\u0015?\u00022\u001cZ;u\u001ac\u0001!\u00040\u0014`3l\u00160Zp\u001aok\u007fj:\u0017i[t$s\n! (?2\u0002\u0011";
      e[56] = " ,e#6c*4c'X&&+q4X&-3.ihl 5\u001e#:\"\u007f}.i7$O\"\u007f\"\"2p(g$&\\";
      e[57] = "\u000b\u0013\u0012]D\u0000[QQEz^\u0019\u0003\bf\u001c[kq\"z ~^L\nLA{sHQ\u001aFE\u000e].\u001bG\u0001Us*\u007fB\u0003nQ\t|\u001d\u007fKN4^6`HU\"l8\u007fyu \u001e?[\u000br5\u00159eGVTf<_[j\u0006\u001eFBoK1_\u0013\\HT>[\u0002g\tq\bf<~rl%%\u0000YK\u001f_\u0015JTM/\u000fZ\u0010@KIQ\u001d\u001fX5";
      e[58] = "|VHp;n'[\u0012$DvzF\u0017{(D,\u0002L u\u0013|Y\be#-tY\r$D";
      e[59] = "D;=7\u007f1\u0018 |?O/\u00129$\"#\u001d@t|tO#\u0005/?973\u0019;>E";
   }

   static {
      long[] var16 = new long[]{
         -2460489774698468339L,
         2162250157495587022L,
         499517076588121452L,
         -2002918932107215978L,
         4951010918780294372L,
         -5462584123065016967L,
         2040057834166047399L,
         4941856305842549044L,
         8651340888852263916L,
         3323318121477519725L,
         -6436423290784327652L,
         4493007438800106709L,
         -4600497668883154361L,
         4889576523873016175L,
         692580491424875031L,
         -6334844357116569544L,
         3652015963446637197L
      };
      a = var16;
      Integer[] var17 = new Integer[17];
      b = var17;
      Object[] var18 = new Object[]{
         "\u0018G%U\r~\u0013H4\u001aj|\u0006C4QQ",
         int.class,
         "BFs,39\\Nic{9FDq$r\"\u0006ap#~8AHk",
         "kth*#w`{yeBykp}?",
         "/\u000bWtG|!\u0002\u0010|@gl\u0003]=|Q16\u000f\\Me\t\b*WEj:!\u000b*\u001d&+\u001e\u001e[hI\u001a46sef\u0016=\u0003hZ@\u0010\u001a:.x\"+\u00050QKyu'J[\u0018@6\u0014\u000fCz%(\rHh_&-W\f\\hJ-W\u000fZXu\u000f_HLFp1\\AI{\u007f.\u0000\u001emc",
         ",d\u0019\u001d?\u0002,d\u000eA3\r6/\u000e_3\u00181^\\\u0004kR",
         "Jp*Dc_DymLdD\tx \rOsPPaEA\u0006hxA\u001afwHqUOD\b\u0011R`BsaU\"s]?^Efl\u007fCuisbnH\u007fe\"qCH\u007f\u007fQcCkcTtPnKgbbm\u0011Gyvwoh@\u0007\u0015rl\u007f<iSENEmV\u0013@3dFUs,AdK",
         long.class,
         "_\u000b\u0017\u0010c\u0019Q\u0002P\u0018d\u0002\u001c\u0003\u001dYz'{\\~\u0010S\"|\u0018m\u0007s%XZ|<l\u0000\u000b,\r\u001bp\u0002\u0007\u0006j*>Ev_]\u0005e:S w\nS\u0000x'M6L\u0007B\na3I\u0001p\u0003L\n`2P\u001a|+kC\u000b\u001bMDl2Q,L537W*C1[;b)@\tS\u0005G4]8s",
         "<zs\u0017~\u001a<zdKr\u0015&1dUr\u0000!@1\n'",
         "h8Q_FPh8F\u0003J_rsF\u001dJJu\u0002\u0012G\u0012\u0000",
         "\"[\u0006frS\"[\u0011:~\\8\u0010\u0011$~I?aE\u007f/\f",
         "~G<~0T`O&1RHgR",
         "xD\u007foN\bxDh3B\u0007b\u000fh-B\u0012e~:v\u0015P",
         boolean.class,
         "h}w*0]h}`v<Rr6`h<GuG23d\u0006",
         "<{*!dx<{=}hw&0=chb!Ai=;$v}2nzb\r)f8=",
         "Q \n[\u001fGQ \u001d\u0007\u0013HKk\u001d\u0019\u0013]L\u001aHFJ",
         "L\u0013,cU\u0005L\u0013;?Y\nVX;!Y\u001fQ)my\rY",
         "\u001au\u0005_#1\u0004}\u001f\u0010~0\u0002q\u0012S#\u0017\u0004f\u0016_`",
         "<\u0004]\tx/\"\fGF0/8\u0006_\u000194x,E\u001c\u0010/8\u0006_\u000194",
         "\\cr\u0017\n\u0015)Cy\u0018\u001bZHMr\u0013\u001f\u0000<",
         "z\u000b\u0004\u001eS\u001at\u0002C\u0016T\u00019\u0003\u000eWb?q\u000b\u0012\t[\u0006G\u001coF\b\"R |\u0003j0\">SBc\u0018`%I\u0004S>X\u0001\u001dDk\u0004#\n\u0012\u001bM<x]a\u0002\u000f3S/\u001f\u001dB\u0019'<@%p\u0005o)k\tsC~^\u001a*\u007fCM>R+@/c\\@@K%X%~8y\"\\\u0017z7\\",
         "R\u0016:>\u0012\u001eL\u001e qO\u001fJ\u0012-2\u0012\"V\u0003\u001f+N\u000eY\u001a",
         "@\u0005|3P]^\rf|\u0018]D\u0007~;\u0011F\u0004-d&.ZO\u0000c1\u001f\\O",
         "v\"P\u001f\u0003Wh*JPnMq3G\fLVs1",
         "wj\"V4\\wj5\n8Sm!5\u00148FjPdMo\u0004",
         "\n\"=%\u0012k\u0001-,jos\u0012*%#",
         "\b\ne_Ip\u0016\u0002\u007f\u0010\u0001p\f\bgW\bkL?|w\tq$\u001e}]\u0013l\r\u0005",
         "y/\u000f%u.5i\u001a3\u0018u*-\u0003;tG{l\\g%\u0010x:\n5ra?1\u001f=\u0018",
         "Vg\nU\u001a\u0004\u0002aP.\u0014]\u0011@YJ\bVmdRPE\u000b]._Vu",
         "FmK\u001fBlL>\tJ-6\u001b.RDA\u0004Jm\t\u001f\u0014SF4\u000bJP+\u001f;K\u001d-",
         "\r\u0011aA=\u0003Q\n I\r\u001d[\u0013xTa/\t^&\u000f\r\u0019W\u0005jWvC\n\u0015%3",
         "\u0002,xt\u00078[#8#z;S8,\u001d\u0000\"Lzq-J/JJ",
         "=\u0006(\u0012:\u001f+\u0016 \u001e\u0006\u00136$=\u000fo\u001eQ\u0000z\t`\u0014)].\u000f|o?UvD<^0\u0017#\u0018\u0006",
         "YMc&vnVO>,\tl\u0005V39e^T\u0017og3\tST*,9r\u000fOk$\t`\u0002O-1w{\u000fXo^",
         "\u0011\u0015\u0001}NfM\u000e@u~xG\u0017\u0018h\u0012J\u0015ZD0~gH\u0015H?N-E\u0013x",
         "\re>\n!2\fcl\u0014]+O\"6<&\u001cZJf1\u001a\u000f3W2Ib3>q7A\u0016?:a\u0007?c\t3e\u0010)\u001bqRq?4\"\u000f=s-;\u0005\u0000<df0&q\u0006\\=\n<1SV0\u001b\u0002$Sa-\u001c!\u0014Yl$\r\u0000\u007f 7\u00173'<\u0013J\u001f!$#9p!\u0012\u001e\"\u0001t p',\u001d>l@m!\u001b\u000e",
         " /\u0006\u0017f:%f\u0000L\u0017\u0006X/oyv?s4\u0003r*mb\u0017al(\rE0ZSrl!\u0017YZflE\u0017\u0004H^\u000fm\tn\u0015h\rU\u001aWCj0^iT\u0014Y9R0qR[.E8ctO/C\u0007\u000fbS1\\h\\Re: \u0014YuG\u0012rnosW?V\u0010N\u0011W$|\u001b~(*jx8YV.nr%>Ru*,g\u000e\u0018x,\u001c",
         ",\"xr\u001e\"<>lsb?($rn\u000e\rzh/5ba;!`9\u0019= `h\t",
         "\u000b/Sw?#\u000e.M/\u0007+J:L`\u0007xK/W\u007f8([;Y\u0011=;_=F.m+K3(",
         "yw\u001euJ\u0005s$\\ %_$4\u0007.Imuw\\r\u001d:v#\u000e OK1(\u001b(%S#-\u0019&[H.:[IOAq&\u0018q\u001d\n\"#g O_7'\u0019;BHuH",
         "4aR-\\7hz\u0013%l)bcK8\u0000\u001b0.\u0012nl6ma\u001bo\\|`g+",
         "Y\u007f\u000ba\t\\\u0005dJi9B\u000f}\u0012tUp]0L+9N\bd\f|GU\u0005sN\u0013",
         "r\u0019f\u0007A\u0019s\u001f4\u0019=\u00000^b>d\tQ\tc0ZX^5G\u0018X'CKC'p*S1;<w5\")i\u0014F'aBG<{/lHt\u0014m9X=N7l$-NI1B\u001a[0B\u0002\u0001ZmHz7YZs-4Gt4U<[<\u007f\u001eQHj\u0017tTF6V6^9p\u0000A}G\u0007bB4M\r\ndr",
         "L\u0011;\u000bZRF\t=\u000f4\u0007D\u0000-\u001d4\u0001H\u001f'MD\u0017X\u0017+q",
         "NT\u0005C\u001c\u001b\u001e\u0016F[\"E\\D\u0002JE\\<0=I`x\n5>e\u0018\u001d)2\u0007R|Q)\u0004\u0007z}O\u001a\u0004$y\\\u001c\u001c\"\u0019rhp\u000b\bCjZK\u001f&\u0017_^^2\b\u001dB\u001fZ6\u0014E\u0000_\u001a\f0BdZm\b\u0013Btf[\u001a\u0014\u001dVLj4\u0001%\u0001gqMW\u0015@ON\u0001%*;\u001bM\u000b\u000e@Z\u001eL\u0015Vx\u0000M@\u0014\u001a\u0016\u0001M]Nh",
         "@\u001b^{W\u0005\u001e\\Qc)\u001f@\tRKN\u0006X\rNaO\fa\u0002H\u0000K\u001b\u0010_N=N\u000e\u0019\u00014`V\t[\u001aR>\u0011\u0006Cd",
         "HFONK@\u0012\u001b_\u0001/TD[~@UZOH%]QGM\u001cB\u0001\u0015J\u0016'",
         "\u0012|%\u0014r?KseC\u000f(OfR\u001cu<^\u001a&\u0004b8L%v\u0014v6\"",
         "FY\u0001\u0011\u0016kLA\u0007\u0015x:H\\\u0006\u0006\u0002TIR@\u000bAiB]\u0013\u0001x;HC\u0000\u0005G1PE\u0004k",
         "\u0012\u000bWO\u00120LLXWl=\u0015\u0011E]\u00167\u0014\u001b=\r\u0001-\u0014L\\\b\u00003Lt]K\u0006-\f\u0012\u0003\f\t5r",
         ",(=hvL#*`b\tNp3mwe|!p6)1+t%hnfUo(\u007f,\t",
         "\u001f|\u001d6b.\tl\u0015:^%\u0014m\u000e<2^\u0013h\u0018* 8M/\u00172^2\u0018x\u0015m.$\bp\u0019Q",
         "w1!,HT.>a{5C*+\u0018?WRwg(uZTGma(JBx=q<D,",
         "*4/>x\u0016+42d\n\u001d=ws?l\u0015,`\u001f\u00176\u001c}\u0002\u000e0W8X\n\r5N4p\u0001\u0005\u0016dAxk~cj\u0017Ud\u0000bZ8P<\u0013;{>Ca\u0002\u000bq\"{+\u00143{\u0019^\u0018u=T'*8\n\u0010@!T\t*bU\nQ\u0015?\u00022\u001cZ;u\u001ac\u0001!\u00040\u0014`3l\u00160Zp\u001aok\u007fj:\u0017i[t$s\n! (?2\u0002\u0011",
         " ,e#6c*4c'X&&+q4X&-3.ihl 5\u001e#:\"\u007f}.i7$O\"\u007f\"\"2p(g$&\\",
         "\u000b\u0013\u0012]D\u0000[QQEz^\u0019\u0003\bf\u001c[kq\"z ~^L\nLA{sHQ\u001aFE\u000e].\u001bG\u0001Us*\u007fB\u0003nQ\t|\u001d\u007fKN4^6`HU\"l8\u007fyu \u001e?[\u000br5\u00159eGVTf<_[j\u0006\u001eFBoK1_\u0013\\HT>[\u0002g\tq\bf<~rl%%\u0000YK\u001f_\u0015JTM/\u000fZ\u0010@KIQ\u001d\u001fX5",
         "|VHp;n'[\u0012$DvzF\u0017{(D,\u0002L u\u0013|Y\be#-tY\r$D",
         "D;=7\u007f1\u0018 |?O/\u00129$\"#\u001d@t|tO#\u0005/?973\u0019;>E"
      };
      e = var18;
      String[] var19 = new String[60];
      var19[1] = "java/lang/Integer";
      var19[7] = "java/lang/Long";
      var19[14] = "java/lang/Boolean";
      f = var19;
      Function<ItemStack, Integer> lambdaLocal14 = MioType1445::m$$yKKu9FKqCeJjAyraGzakFTRgRlKZD1UrW3IqDcX2whQOJ7Embwoi9iFqdQqGRCWa4xanTBDADTDvvSyGQLLmgrZFCbQ63V2WZ;
      m$$viwE6gyMLtRv5AX0KqBWk4YqV4lGn4UXQWrbXNUCvbaLd40KOTGLdjjml0hJHAvDVPmU1LToD5sFU7s99W5cklEIHRrVxnwXF = m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         lambdaLocal14
      );
      Function<ItemStack, String> lambdaLocal15 = var0 -> {
         ItemStack var1 = var0;
         Text var2 = var1.getName();
         return var2.getString();
      };
      m$$WL56hMA5eVtI9E79IgGdAXOhJzzXPakEwmYG4qFd8QVw4XdF34gq7aVcRV0rz9cRkiM5BX9tAPx1927fNbTcpP5gejKJiOKWp = m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         lambdaLocal15
      );
   }
}
