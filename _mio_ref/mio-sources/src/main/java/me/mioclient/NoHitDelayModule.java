package me.mioclient;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.component.ComponentHolder;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.PotionItem;
import net.minecraft.util.Formatting;
import net.minecraft.util.crash.CrashException;

public class NoHitDelayModule extends Module {
   private final MioType0557 m$$1HiWOK6AxYP5sTY05PXtq9l5sf7qG4YQarZnQtQ33NIxmnldHAZ7mhxQeQbkUeIFz7bsFuPExlkauT3HIuifNAzdLhtxzox11 = new MioType0557();
   private boolean m$$gHokPJXiomuU6mIy6twDRJshCZ0STTnl6vVxIrUDDHRj4CfATMQBQbbgLXL3UzetZAn1eZe2RvRv5mbyYkSIrLWIyXzJINbTz;
   private static int protectionSeed = -670018294;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public NoHitDelayModule() {
      super(
         recoveredText$0(),
         new MioType1511()
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(String.valueOf(Formatting.RED))
            .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$1()),
         MioEnum1311.COMBAT
      );
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType0510 var1) {
      KeyBinding var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options.useKey;
      boolean var2 = var3.isPressed();
      if (var2 && !this.m$$gHokPJXiomuU6mIy6twDRJshCZ0STTnl6vVxIrUDDHRj4CfATMQBQbbgLXL3UzetZAn1eZe2RvRv5mbyYkSIrLWIyXzJINbTz) {
         int var5 = -1036018400;
         MioType0557 var4 = this.m$$1HiWOK6AxYP5sTY05PXtq9l5sf7qG4YQarZnQtQ33NIxmnldHAZ7mhxQeQbkUeIFz7bsFuPExlkauT3HIuifNAzdLhtxzox11;
         var4.reset(var5);
      }

      this.m$$gHokPJXiomuU6mIy6twDRJshCZ0STTnl6vVxIrUDDHRj4CfATMQBQbbgLXL3UzetZAn1eZe2RvRv5mbyYkSIrLWIyXzJINbTz = var2;
   }

   public boolean m$$LDsOpDgwttLV8GIZsJOF0zpXA7sEPP3ohQfgm6EWxnUdULXiIqRclWqKvctxyw34mg4b93vDwuvIK3qStbnh6SUfXGdcq5C3O(int var1) {
      ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      ItemStack var2 = ((LivingEntity)var4).getOffHandStack();
      KeyBinding var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options.useKey;
      if (!var5.isPressed()) {
         return false;
      }

      Item var7 = Items.CROSSBOW;
      ItemStack var6 = var2;
      if (var6.isOf(var7)) {
         return false;
      }

      int var3;
      label17: {
         var3 = ((583307413 - (protectionSeed ^ var1) ^ var1 + 31) >>> 13 | (583307413 - (protectionSeed ^ var1) ^ var1 + 31) << 19) ^ -670018277;
         ComponentType var9 = DataComponentTypes.FOOD;
         ItemStack var8 = var2;
         if (!((ComponentHolder)var8).contains(var9)) {
            ItemStack var10 = var2;
            if (!(var10.getItem() instanceof PotionItem)) {
               break label17;
            }
         }

         var3 = ((1032965222 + var1 >>> 5 | 1032965222 + var1 << 27) ^ var1 >>> 8) - protectionSeed;
      }

      long var10001 = var3;
      int var14 = (1501562086 - (protectionSeed & ~var1) ^ ~var1) - (protectionSeed & var1);
      long var12 = var10001;
      MioType0557 var11 = this.m$$1HiWOK6AxYP5sTY05PXtq9l5sf7qG4YQarZnQtQ33NIxmnldHAZ7mhxQeQbkUeIFz7bsFuPExlkauT3HIuifNAzdLhtxzox11;
      return var11.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var12, var14);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "_\u00e7$\u0017\u00b1\u00e2\u00a9\u00fc\u009d\u0007",
         "3\f\u0013'\u00d4\u0003Q\u0089C}\u00f7\u00ea@\u001c\u00f0:<W%(\u00f4<\u0005\u001e\u0086\u00ec\u00b2\u00dc\u00d23\u00c2\u0005.A\u00e0,SO\u00b0(7N\r \u00ee\"\u00af\u000eW\u0012\u00bcY\u008b\u00d3{T\u00a4\u00e7\u00d5\u0093\u0005+j\u00df_"
      };
      e = var0;
      String[] var1 = new String[2];
      f = var1;
      long[] var2 = new long[]{
         -1406182393315595418L,
         5638456688060720236L,
         6428420686015408073L,
         1769636089188647103L,
         5560727965570861329L,
         8188885080487101137L,
         6472001001382203543L,
         -1987530947922143831L,
         -5062418028294548633L,
         6863764773167788344L,
         -5598160057792635357L,
         322956599081748243L,
         7270432433731415228L,
         1896324886307885583L,
         3819368370555720067L,
         -2843201673715341653L,
         6882036131023890409L,
         -7787324460739096612L,
         8611806606229407715L
      };
      g = var2;
      Integer[] var3 = new Integer[19];
      h = var3;
      long[] var4 = new long[]{2588849028252009006L, 2061419521709633937L, 5387955127300361680L};
      i = var4;
      Long[] var5 = new Long[3];
      j = var5;
      Object[] var6 = new Object[]{
         "ix\u0006s\u001eVgqA{\u0019M*p\f:2zsXMr<\u000fKpm-\u001b~kyyx9\u00012ZLu\u000ehv*_jBWfn@H>|J{NY5vF*]t5v\\YOt\u0016jw||Y6nAjA&:pU\u007fC_=\u000e6z@HA`pMbr\u0010_0H\u001fS;\\P$mS6",
         long.class,
         int.class,
         "c\u0006@4V\u0017c\u0006WhZ\u0018yMWvZ\r~<\u0007*\u000f",
         boolean.class,
         "p\u0010s\u0012^M~\u00194\u001aYV3\u0018y[}zP2\u000f;co|<9(\u0003Uk!(%mQ)$8(\u000fsI\u0012\u0017\b|W\u007f\u0005*NoT~\u0006*&\u0005auG\u001b9Ac{\r\u001a>DD\\\u0002kIu`D<)\r\u0004\u001ai?\u0004\u0016VkV \b;umY,\u001c\u0011bHW\u0011**\u0001aYGo\u000fy",
         void.class,
         "jr)\u001f\u001eqjr>C\u0012~p9>]\u0012kwHl\u0006J!",
         "u\u0015\u001d/p\bu\u0015\ns|\u0007o^\nm|\u0012h/X6$S",
         "\u001f\u0013U#\t_\u001f\u0013B\u007f\u0005P\u0005XBa\u0005E\u0002)\u0018>W\u0007",
         "Y\u0011Wf-%Y\u0011@:!*CZ@$!?D+\u0014|v",
         "x^TVghsQE\u0019\u0006fxZAC",
         "\u0011\u001dyw\u000fvS\u001d8\u007f7oG\u0003/b7,I\u0000 &GiE\u0002;\u001e\u000bu\u0012\t:u\b$A\u0001B",
         "GI_8\u001cQ\u0011G\u0018)eJ\u0017\u0004\u0005!\txGGU|[/DI\u0015)\u0005\u0011\u0018@\u0002?e\u0015\u0001\b\u0019+\u000f\u0011\u0011\u0017\u0007F",
         "\u0004\u0012Q|%cF\u0012\u0010t\u001de\u0013[\u0003Uf;b*\u000b[Trt\b\u0017w-E^\b6EgK@)\u0016qyg\u000e:(LgEXI[*\\eb\u0010\bR&[g*\u0017q\"Q[\n\ngRx\u0002G./bIC\f\u0010UVO\u0003,\u0012jSxQ\u001d\u000fwSB{4&I\u007fN\u000e\u000b2%~rn-Z\u0015mz[\u0013\u000exx}GwSveb\u0007\u0007\u0016zgy?M\u0011eamUI\u0001z\u007f\u0000",
         "V|iR+\"W;=\u001aY=\u0004<mG5\u000fWx2\u0011YeXzsY'3V=b ",
         "pjB.S\u0000v:MCb|kQ|\"[Wp=w~\tFS_i|iatdV&\b\u0005Sg_2\baS:M\nkIMP\u0010<iq^iF>Tz-j\u0011\r]vtOW\u000fJa|]q\u001bKgC1g\u0007Ux,bW1^\u0004Pgp\u0013vV*Qv\u0003[rTp\u0014\u0003@X_@-3J\\wd@&M@\u00139N;R\u0000c|B9I8",
         "iBT\u0010/\u0019?L\u0013\u0001V\u00029\u000f\u000e\t:0kBV_VZ7\u001d\u0000\u0017?\u0018>\u0015\u001fn",
         "\u000e\u001b%h8sJ\u001e.h\u0000qY\f!}lC\rLz&\u0000.O\u0000=wj*_\u001f#\u001a",
         "}PS\u001ft*+^\u0014\u000e\r1-\u001d\t\u0006a\u0003{XT^1T}\u0002\u0007\u000ft=?\u000b\u000f\u0010\rn;\u0011\u0015\fgj+\u000e\u000ba"
      };
      m = var6;
      String[] var7 = new String[20];
      var7[1] = "java/lang/Long";
      var7[2] = "java/lang/Integer";
      var7[4] = "java/lang/Boolean";
      var7[6] = "java/lang/Void";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "NoHitDelay";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Removes the weapon attack delay. \n\u0001Only works on pre 1.9 servers.";
   }
}
