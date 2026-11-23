package me.mioclient;

import java.util.function.Predicate;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ArrowItem;
import net.minecraft.item.CrossbowItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.crash.CrashException;

public class AutoBowReleaseModule extends Module {
   private MioType0042 m$$qlGLVsIAvU85NMPhdX6bqNSgejVDCMaF3aVxbrRNwAJ1jxmGPVP7y7PH87GzCmEjRTjxL6897HocMghIlLBoDXgJ7iLTJK0Pw;
   private MioType0042 m$$tFDl6ZbYe6nZuVGiKSUtnlPtwNNRG1SGzhQG03riBwwRN56g9Uy27Gh0Gdyl2zgcvcySEasxr4nXvrHw6sDl2xBjz0AUwiMUs;
   private boolean m$$n7F1kpL3GaD6jyzif00NU5g9fHUFoMjIhOASmNRNCykupqDbtQ1zVlO0azNozdaTHDVfIei3PchLUc87cewZWveyPGNIlOViU;
   private static int protectionSeed = 2110995760;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public AutoBowReleaseModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.COMBAT, recoveredText$2());
      AutoBowReleaseModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1257 var1) {
      AutoBowReleaseModule var2 = this;
      if (!var2.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         int var4 = -89108186;
         AutoBowReleaseModule var3 = this;
         if (var3.m$$tj2kCotmAdXegFtooUDbf0EuduuV32sWMu9luczIfPgcW6VC1U4oG4u5QjSt28RSsfKzHxaWEh8uJJeu094hf6avIdnvK2nYt(var4)
            && m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen == null) {
            MioType0042 var5 = this.m$$tFDl6ZbYe6nZuVGiKSUtnlPtwNNRG1SGzhQG03riBwwRN56g9Uy27Gh0Gdyl2zgcvcySEasxr4nXvrHw6sDl2xBjz0AUwiMUs;
            Boolean var6 = (Boolean)var5.getValue();
            if (var6) {
               int var8 = -1112470191;
               AutoBowReleaseModule var7 = this;
               if (var7.m$$ErnL4quso3T2V1yLYRA2ozaSMV94fGTkn2XYJT0nwq9SwtPLC8VV17noJpc5w461FmxXV81OGaHnyZ1EIBhMtcJ53sGHs6aob(var8)) {
                  return;
               }
            }

            int var10 = -1358932937;
            AutoBowReleaseModule var9 = this;
            var9.m$$WRejyGPm5pILDgkzcz68gtQ1miLBoRpezvEgBiJY1NXvANrotcLwz4M81MbM6eTyiIoehQErk4fobR7Xa9jdV9hbT3iIHLT1B(var10);
            return;
         }
      }
   }

   private boolean m$$ErnL4quso3T2V1yLYRA2ozaSMV94fGTkn2XYJT0nwq9SwtPLC8VV17noJpc5w461FmxXV81OGaHnyZ1EIBhMtcJ53sGHs6aob(int var1) {
      for (Hand var5 : Hand.values()) {
         Hand var8 = var5;
         ClientPlayerEntity var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         ItemStack var6 = ((LivingEntity)var7).getStackInHand(var8);
         Item var10 = Items.CROSSBOW;
         ItemStack var9 = var6;
         if (var9.isOf(var10)) {
            ItemStack var11 = var6;
            if (CrossbowItem.isCharged(var11)) {
               Hand var12 = var5;
               MioType1000.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var12);
               int var14 = (-714433827 + (~var1 & protectionSeed) ^ var1 >>> 3) - -145951552;
               Hand var13 = Hand.MAIN_HAND;
               MioType1000.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var13, var14);
               return true;
            }
         }
      }

      return false;
   }

   private void m$$WRejyGPm5pILDgkzcz68gtQ1miLBoRpezvEgBiJY1NXvANrotcLwz4M81MbM6eTyiIoehQErk4fobR7Xa9jdV9hbT3iIHLT1B(int var1) {
      ClientPlayerEntity var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (!var2.isUsingItem()) {
         KeyBinding var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options.useKey;
         if (!var3.isPressed()) {
            this.m$$n7F1kpL3GaD6jyzif00NU5g9fHUFoMjIhOASmNRNCykupqDbtQ1zVlO0azNozdaTHDVfIei3PchLUc87cewZWveyPGNIlOViU = false;
         }
      }

      int var5 = (-1823857056 + (~var1 & protectionSeed) ^ var1 >>> 3) - -145951552;
      AutoBowReleaseModule var4 = this;
      if (var4.m$$tj2kCotmAdXegFtooUDbf0EuduuV32sWMu9luczIfPgcW6VC1U4oG4u5QjSt28RSsfKzHxaWEh8uJJeu094hf6avIdnvK2nYt(var5)) {
         int var6 = ((-1073695294 + (protectionSeed - var1) >>> 6 | -1073695294 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1;
         int var8 = Integer.reverseBytes(var6) ^ protectionSeed;
         AutoBowReleaseModule var7 = this;
         if (var7.m$$ieGRbQSaEAdBsNmw3w7A4ALxX5w9a2JvEvCRlvkpamfN2X03QKNgfT48RFX7lUPDeoldobdQHrXMiX2SKG2Vn7NvdluEJeIbN(var8)) {
            ClientPlayerEntity var10 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            ClientPlayerInteractionManager var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.interactionManager;
            var9.stopUsingItem((PlayerEntity)var10);
            KeyBinding var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options.useKey;
            if (var11.isPressed()) {
               ClientPlayerEntity var12 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               Hand var13 = var12.getActiveHand();
               MioType1000.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var13);
               Hand var10000 = Hand.MAIN_HAND;
               int var14 = ((-1218049691 + (protectionSeed - var1) >>> 6 | -1218049691 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1;
               int var16 = Integer.reverseBytes(var14) ^ protectionSeed;
               Hand var15 = var10000;
               MioType1000.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var15, var16);
            }

            this.m$$n7F1kpL3GaD6jyzif00NU5g9fHUFoMjIhOASmNRNCykupqDbtQ1zVlO0azNozdaTHDVfIei3PchLUc87cewZWveyPGNIlOViU = true;
            return;
         }
      }
   }

   private boolean m$$tj2kCotmAdXegFtooUDbf0EuduuV32sWMu9luczIfPgcW6VC1U4oG4u5QjSt28RSsfKzHxaWEh8uJJeu094hf6avIdnvK2nYt(int var1) {
      ClientPlayerEntity var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (((PlayerEntity)var2).isCreative()) {
         return true;
      }

      Predicate<ItemStack> var10000 = var0 -> {
         ItemStack var1x = var0;
         return var1x.getItem() instanceof ArrowItem;
      };
      int var4 = ((240907308 - (protectionSeed ^ var1) ^ var1 + 31) >>> 13 | (240907308 - (protectionSeed ^ var1) ^ var1 + 31) << 19) ^ 2110995777;
      Predicate<ItemStack> lambdaLocal3 = var10000;
      return MioType1253.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(lambdaLocal3, var4) > 0;
   }

   private boolean m$$ieGRbQSaEAdBsNmw3w7A4ALxX5w9a2JvEvCRlvkpamfN2X03QKNgfT48RFX7lUPDeoldobdQHrXMiX2SKG2Vn7NvdluEJeIbN(int var1) {
      MioType0042 var3 = this.m$$qlGLVsIAvU85NMPhdX6bqNSgejVDCMaF3aVxbrRNwAJ1jxmGPVP7y7PH87GzCmEjRTjxL6897HocMghIlLBoDXgJ7iLTJK0Pw;
      Integer var4 = (Integer)var3.getValue();
      int var2 = var4 + (this.m$$n7F1kpL3GaD6jyzif00NU5g9fHUFoMjIhOASmNRNCykupqDbtQ1zVlO0azNozdaTHDVfIei3PchLUc87cewZWveyPGNIlOViU ? 0 : 1);
      ClientPlayerEntity var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (var5.isUsingItem()) {
         ClientPlayerEntity var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (((LivingEntity)var6).getItemUseTime() >= var2) {
            ClientPlayerEntity var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            ItemStack var10000 = ((LivingEntity)var7).getActiveItem();
            Item var9 = Items.BOW;
            ItemStack var8 = var10000;
            return var8.isOf(var9);
         }
      }

      return false;
   }

   public int m$$jGwXBdHl4gLNXMUb90RBTous4z7OlksYscG5OL7cbsED5Y0CuAC67xqyJSAmVW5kWR0SarvvriQE8w5fw2s70TRSk8i7N30zf(int var1) {
      MioType0042 var2 = this.m$$qlGLVsIAvU85NMPhdX6bqNSgejVDCMaF3aVxbrRNwAJ1jxmGPVP7y7PH87GzCmEjRTjxL6897HocMghIlLBoDXgJ7iLTJK0Pw;
      Integer var3 = (Integer)var2.getValue();
      return var3 + 1;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         " \u008a]\u00a0Bh[",
         "\u00d5\t\u00a7\u0095L_\u00f4;b\u0013\u00e0\u00e2\u00a6t",
         "\u0003/6\u00ef0\f\u00dc\u00e5\u00d0\u009f\u00ea\b\u0003J9\u00eb\u00df,\u00c21\u00cf\u00c5M\u009c0\u00b6e\u00f741"
      };
      e = var0;
      String[] var1 = new String[3];
      f = var1;
      long[] var2 = new long[]{
         -1850037915790720681L,
         3444882526219269098L,
         -7465596782431459694L,
         3844845299820622096L,
         -3274082256145369238L,
         8356707775177783004L,
         -1455859309485715290L,
         7976675210140032948L,
         2322989898302312107L,
         1248668998612397488L,
         938492359411186527L,
         3349161534715100000L,
         -7265715668094605481L,
         2052192944630012904L,
         8839546067803224742L,
         -87919954215744173L,
         -5349568159185551988L,
         1437671764241106116L,
         4362416431252758112L,
         689158888757262672L,
         4632924544232427336L,
         -777306084098158405L,
         7425087133131482470L,
         3825109812884668327L,
         -5547804523276896092L,
         -5847198004593789421L,
         -6421276468082276436L,
         2145023435469798318L,
         -8351016730107942179L,
         5004785663962160529L
      };
      g = var2;
      Integer[] var3 = new Integer[30];
      h = var3;
      long[] var4 = new long[]{5922180450556232433L, 107793805704050271L, 4848097192137281212L};
      i = var4;
      Long[] var5 = new Long[3];
      j = var5;
      Object[] var6 = new Object[]{
         "\u001aji|\u001a{\u0014c.t\u001d`Ybc56W\u0000J\"}8\"8b\u0002\"\u001fS\u0018k\u0016w=,AH#z\nE\u000580eFz\u0015|/G:Q9i!V1[582{1[/K {\u0012G\u0004n\u0013V2C2x.)>]&m,P9#Eh/GEM\u0003_\r}\u0014rCZp\\?q#6\u0002\\2",
         long.class,
         int.class,
         "\u001bz\r\u000f\u001fQ\u0015sJ\u0007\u0018JXr\u0007F,f>Lv\u0011\u0004\u000b:SQT,R'MMU#z,^UQ\u0000V,fb\u0011Fy<+g\u001b1]\u0010hd\u001b\u0012n\u0003S\u001b8'd,Q\u001b$EhNVsQE|\fi\u001a\t5f1Kr\u0001Dd\u0004Q{\u000b\u0015N\u000fEd\u0006\u0012I;oB\u0013\u001cN8YO\u000f/",
         "\\VT\u00047l\\VCX;cF\u001dCF;vAl\u0011\u0018l=",
         void.class,
         "\n\u0007$\u0017zk\n\u00073Kvd\u0010L3Uvq\u0017=a\u000e!6",
         "\"F@\tB\u000b\"FWUN\u00048\rWKN\u0011?|\u0005\u0010\u0016[",
         boolean.class,
         "6>\bM\u0011u6>\u001f\u0011\u001dz,u\u001f\u000f\u001do+\u0004MTE.",
         "V\\sl@V`yslW\nlvi'W\u0014lcnV\u0005J;(&",
         "E(1<{8E(&`w7_c&~w\"X\u0012r& ",
         "LZ@m \u0013GUQ\"G\u0011R^Qi|",
         "^GZSk?PN\u001d[l$\u001dOP\u001a2\u0007}x\u0000d11vHMI1i\u0001\u0010\u001cUN*YR pT?\u0000g<yJ AE\u0007pq9Jo8]k\u001diR\u001fKX>\u000bJDM68wNFoc\u0005Gv2\nC;|A\u0010NDbiq,{Z\u0000zzMxK\u001b|\u001aBYs(^M\u0013wf",
         "\u00068\u0011\u000e\"E\r7\u0000ACK\u0006<\u0004\u001b",
         ":\tjS'\u00144\u0000-[ \u000fy\u0001`\u001a'1d\u0007!w\u0004+\u0011!\u0017I\u001f\"d\u0002\fP*\u001e\u0002\u0002\"U<9g\u0000=p\u007f\u0003<=\u0007D\bId\u000f\u0000Q<L\u0000:%D,\u001e3\u0014\u0011Z\u001eI1\\\u000e}\u0000=-Z\u0006W;-2>\u0002t4I\u0012!\u0015k\u007fK\u001a\t\u0017M}:\u0006\u001a6V\u001aL?\\6K\u0016",
         "\u0006]\u0001\u0004\f0\u0018U\u001bKD0\u0002_\u0003\fM+Bl\u0005\u0000F,\u000f]\u0003\u0000",
         "\u0016\u0017;z\u00069\u0016\u0017,&\n6\f\\,8\n#\u000b-|d_",
         "C s=\u0007UM)45\u0000N\u0000(yt!HM1;:\u0014[d}j\u00068r\u0016vl\u0006_I^-\u00145(]\u007f!0\n\u0006c|,n\u001c\nKe7\u00147\u0001`M/2\u0019=\u000fv?+a[bf$\u0007#\u0002V_\b\u001c=6T[\u0007'4\u0018mJ)k\u001b\u0014\u000f\u001ev\u0011>\u0007oB\u0000d\u0006\\Ix\r\u0013\u001e\u000b",
         "M&!\tIDM&6UEKWm6KE^P\u001cc\u0014\u0012",
         "V\u0017/\u0002@\u001eV\u00178^L\u0011L\\8@L\u0004K-j\u001a\u0018@",
         "\\\u0015g#|1W\u001avl\u00102Y\u0018t#<",
         "\u00179\u0014\u0017f^\u00190S\u001faET1\u001e^`uL\u0012\b\f_X5nj\u001dDd\u00001Y5|g\u001e>`JJ\t\u0018\u001aoI^eB\f}\u001bd\\\u00005r#Kz4-uOKz4&\r\u001ek\u0006Knx/7U6\u0018U\u001buf<\u0015VC\u007f\u0000\u0000)P\u001e]~6&x,{Y7;\u000f KeC/i\u000fY",
         "doS8\rn0?\u000ep=a2x1iY}9\u0004V\u007fW~nt\u000ef]qT",
         "r~aOZ\u00170-8\u0014:\td8-\u0019c,tPfD\\\u00019%$Ic\u0003\u0014n?{}\u001d$V\u001bgE/\u0003L\u001feU19$\u0005e|,\u0004l?\u001dk(pNb}K6)h\u0010vSV\u0019m\u0018\u007f\u000b.\u0014/m@\u0002\r-haZ@\tr.\u0011@}\u0006\u0014elBs0\u0015-?_WP\u0004[&$\u0000\u001e$j2\\J\u000e9~]\u001dE\u00066.-E\\\f9\u0014a\u0018AQ*h$\u001d\u0007\u0011H",
         "R\u0014-\fju\u000b\u0017>\u000f\u000f/\u0017F\u001e\u0012D(~7\r-o\u0017X7.\ft\r\u00056w6l/Z07\u0011H8\u00024\u001e>?\u0004{\u0014\u001a\u0016l z:\u001c\u00100#v.+9@wvP|\u001ei\u0003_\u001b!\tj\u0004t-\u007fBd\u0014_\r6K3\u001aR\u0011\u0003J^\u000bw5\u00155P:dW\u001e65\rf\u000bwrew\u0005S:\u000bc$\u0001\u0003GKp EP7\u0013i*Jj~\re4\u0001\u001a&\u0014o;;",
         "\u000eF\u0015\u0001.1\\[O\u0012@=\\D\u001f\u0007,\u000f\u000f\u0000BP@bCT\u0001\u000f8(SI\u0015`",
         "m6<\t^ +&>Og%<#bV\u000b\u0017n`2\bg}ncoI\u001b$/3f1Yx6=n_\u0002{*f\u0002",
         "\t9iL\u00136[$3_}:[;cJ\u0011\b\b\u007f?\u001d}fI-}\u0017\r>P'r-",
         "y5=yI[z0&\u001cyuh\u0019\u0005}@^su\u000e!\u0012OP\u0017\u0010#rhw,/y\u0013\fP/&m\u0013hPr4Up@N\u0018icrx]!?aOs.\"hRF\u007fw\u0007.PQh\u007f\u0015\bDPn@y\u001eXNq/*.nE\rS/\tLm_)\u0019\u000f\\@{W8m\\[Q\\\bTgM\bb)&{\u0010T\u0010q+vU\u000b`)2|Z1",
         "m:\u001d=v\t>\"\u001az\r\r*jzY`\nw\t}f0\u0010G\u0002iln\u001am4\u001b3b\u0014_\u007f@bI\"a\u001c]n\u007f\u0016K)obO9?\u0000u}D.|!YhI\u0017tz`34-l\u0003\u001bnQ\u0019g\u0007Bnm1K<F?c\u000fl\u001c\u001aSdYd*{2m\u0002Z}DBM,Z\u007fo\u00034\u0017l8\u001fsl\u000ef7%?1\u0013;$Yz4U{F",
         "XpTMyR\u000bhS\n\u0002V\u001f \u0010\u00118Pxk\u0010\u0016K_ca\u0003=~TTQ \u0019l\u000b~q\u0000\u000e\u007fm\b6\u0017,GN\u0002h\u0011\u0018pr]T\u0003\u0018]\rmGU.>T|0\u0011N[QhpVCXhHb/\u0001BCZS!\u00132NqN\u0001\u000e:\u0002\u000fl\u0002MkMr`\n\rA\tU]\u0010s;LYrV\u0003cUS}lM:TQ`\u0002\u00169H\n\f",
         "#f\"VM\u0011q{xE#\u001dqd(PO/!)y\u0007#Bnt6X[\b~i\"7\u001eG u0KG\u0006p|H",
         "\rA\u0001\u0006\u007f~^H\u000f\u0005\u000exQR!\u0010jjQ.N\u0001g)WL\u0002\u0010dr<",
         "M@CX\\\u000f\u001f]\u0019K2\u0003\u001fBI^^1L\u0006\u0012\u00012[M\u0002DAN\u0002\fRM9",
         "[\u0007*\u0019\u007fQ\u000fWwQOE\u0006\u0012{[4R!\u001djL4?R\u0013|_uO\n\nvPO\u0006\u0014\u0006h\u001b?^\r\fg!",
         "\"\u0012\nq\u0002%`AS*b;4TLk\u0005\"T sh \u0006b%pDXcA\"Is</A\u0014I[=1r\u0014jX\u001cbt2WS(\u000ec\u0018\rK\u001a5w6Y~\u001e Z\u0018Sc_$^\u0004\u000b!\u001fdd \fE\u001a\u0013`\u0003\fU&%r\u0004Sw\f\u0014\\\u0011k '\u000f%G[a\u000f0i5d\u001aX,t\u0006Yb\u0012<i\u00126&^%%\u001aJc[cex",
         "\u0011\u001bJ\u000e+\u0007B\u0003MIP\u0003VK?J6\"F\u001e\u000fK7]&],\t!\"+=;\n7\u0014\u0013<7naZ\u0014(.S6\\*60lh\u0000\u0005\u001eCk/\u001a\"#9\u0000\u000e8CX\u0014W\u0012\u001e\u0011Z\r\fn_4\u0002\u0002`\u000eVC =Y\u0010\u0000\u000b5K}\u0011,\u001a\"\u000e[\u0012[A\u001c=p+X\u0013\u0000\u00180i\u0019\u0010\u0019H@1\u0000\u001a\u0016r\u000eh\u0001\u0018\u000b\u001cUk\u001dCg",
         "\u0007w\u001eF\u001dp\u0011eS^ck\r`GJ\ng4nGZ\u000e\u0001T?DE\u000fo\u000f<X\u001ec",
         "{R\r`\u0003s)CC=cf}A\u001f?\u000fT)\u0001Ddc=(Z\u001d4\rf+FFX",
         "w1*\u0004M\u0002`2+\u000ew\n5t\u00195\u0007\u0003#\u0016)\u0011K\u001fd'\u0002-=\u001db\u0017\u0005\r/,{\u001d\u0002#G>r`k(\u0019\u000b_hk\b<\u0010Z\";:\u001b7^\u0000\u0006\"\u0014+\"<f\u0015-Pc\u00119/\f)ca\u0005,\u0007\u0006y\u001d'PG$^\u0019\u001eP>>Kee8\f,}e2\u0003=\u0001F`\u001fhIW~:7\u0006\u0012Tba[",
         "%N\u0012\f\f||\u000fB\u0005teu\rN\u0006\u0018W#H\u0013^H\u0000&\nC\u0003Irv\u0000A_t> \u0016L\r\u001ae#\n\u0017a",
         "\u001byAk\u0018\u0003\u0018|Z\u000e\u001c\u0012\u0017YUQ<\u0014N\\bR#*\u001bce`&8\u000fjQR65.et|#\u00005^pM\"P=a\u0019b\u0019$\u0018}vl\u001aV\u0015?iQ%Q5;bS\u0019\rJon`*2\u001e8p3\u0001#\fzZ7F'\u0019@ej5\u0013\u000f[Zb\u0010()Jet\u0000\u0012\u0016v(?\u0002\u0000LoJs\u0013\u0003\u0017\u0004\u00142\u0001T\u0010xQ7G\u0014r",
         "RslL^\t\u0000n6_0\u0005\u0000qfJ\\7S=6\u0012\u0000`S5aO\\\u000e\b6}\u00140",
         "*[%o\u0006``K8{ifyM4|\u0012\u0018/Gp\u007f\u0002vqE9ji",
         "Q\u0007%!xBM\u0018b)E\u001cP\u00029>).\u0007NhfE\u0014V\u0003:( \u0003Q\u00198YyEFC;%<@\u0000\u0003Y",
         "\u0011\"\u001eC:\u0006HcNJB\u001fAaBI.-\u0013,\u001a\u001fBDWp@\u00130\u0014]r\u001c.",
         "\u0019zv=O|Kg,.!pKx|;MB\u0018=%a!+\u001ec~0Op\u001d\u007f%\\",
         ">\u001dZeg\u001am\u0005]\"\u001c\u001eyM\u00036S!?892Q29+\u0019\u001dy\u0004n\u001e]\u0012 2\u0011\u00112fcJ<[ %Q\u0005\u001e;\u0006%\u007f\u0003<\u0004\f\u001d&+mZ;\u0018Z\u0014;=^kF5\u0005^\u0006\u0006D78\u0006\u00067{\u001198\"!L>41X\u0000_4o?\u0004dZ\u00059\u0005\u001f\u0016^\u0016\u0014\u000b$[%\u0004?\u001fX+}\u001d5\u0010be$\u001c7\r\f>'\u0000la"
      };
      m = var6;
      String[] var7 = new String[49];
      var7[1] = "java/lang/Long";
      var7[2] = "java/lang/Integer";
      var7[5] = "java/lang/Void";
      var7[8] = "java/lang/Boolean";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "AutoBowRelease";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Shoots your bow automatically.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "bowspam";
   }
}
