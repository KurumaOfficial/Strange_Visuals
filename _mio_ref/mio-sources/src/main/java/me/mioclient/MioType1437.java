package me.mioclient;

import io.netty.channel.ChannelHandlerContext;
import java.awt.Color;
import java.io.DataInputStream;
import java.util.Set;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.MinecraftClient;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.crash.CrashException;

public class MioType1437 implements MioContract0124 {
   private static IRCModule m$$5FS3sZeuZj06XUyLAkQl4IDXl3QmIgpNrTBwsa7ryjgUuGMY0v2edK8MKZeD0JJwB1vLuSAWmLPZglJ2HC09LWFAkAzQVB2S2;
   private String m$$g68LHQS9dXtCgNnldFAhgCOcDSHvFnr6KnvO64EbkxaxnLgFdnmjA6CgvOwiRECuiRSI1qsn1hcLZkpzMPCJ9QJdy1NXw8SgW;
   private String m$$br9kyv3vT1sxwYXzlfLmRyBuWiFHTby3qK5dlzSNhFC0A1y79p4oW5kuWepBbyAZCMHMCSWigZO0liCRIzcFpRvCubYD0BWhA;
   private int m$$eDgIC6VzLD3pbtwmWhrlSzVVSIVt5X0Yk24qUYHRfi6XKqPWOITgX1bzmVIhMsNB6UaTPCQDoVO4c8ydVMNiKxjDjg0wrcCqh;

   public MioType1437() {
   }

   public MioType1437(String var1, String var2, int var3) {
      this.m$$g68LHQS9dXtCgNnldFAhgCOcDSHvFnr6KnvO64EbkxaxnLgFdnmjA6CgvOwiRECuiRSI1qsn1hcLZkpzMPCJ9QJdy1NXw8SgW = var1;
      this.m$$br9kyv3vT1sxwYXzlfLmRyBuWiFHTby3qK5dlzSNhFC0A1y79p4oW5kuWepBbyAZCMHMCSWigZO0liCRIzcFpRvCubYD0BWhA = var2;
      this.m$$eDgIC6VzLD3pbtwmWhrlSzVVSIVt5X0Yk24qUYHRfi6XKqPWOITgX1bzmVIhMsNB6UaTPCQDoVO4c8ydVMNiKxjDjg0wrcCqh = var3;
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(ChannelHandlerContext var1) {
      MioType0042 var5 = ((IRCModule)NativeBridge.module(IRCModule.class)).m$$6iy82vaqka55oUkZ8bv6e8O3aZURLJkG95Rrh6SDOhcMy1bW676YpuYno9iOb6kEblyeb1SDyVJrUwThMwSWdRPhMgfFiv3Bt;
      Boolean var6 = (Boolean)var5.getValue();
      if (var6) {
         MioType0042 var7 = ((IRCModule)NativeBridge.module(IRCModule.class)).m$$sPF9FpSDBjt82EtcKyRxVnfoGZupb12nPepd47o788pxEQ8ywbEQCfiyWMqeh9ShnSWPqYsO8Guakgi4GUdnr9zSPPqR4oJOa;
         Boolean var8 = (Boolean)var7.getValue();
         if (var8) {
            if (MinecraftClient.getInstance().player != null && MinecraftClient.getInstance().world != null) {
               int var10 = 439699255;
               MioType0494 var9 = MioClient.m$$og2aJH8e38hAp98Euowz5iZcLXa50VG2REBNSVu2LvgwBgOkYEZM0ndaFE37OdLj7AbZV9rXCMnYpZlKk5LvhxJy4a5q9wpJ3;
               Set var10000 = var9.m$$7adEFfz1IooMAgGKODPgTgTI9V2LY3yngNHwSOk1I9dkZvTehK55OohLYfGvyg51jf3UtDsQRxKZCFi26BjpedXKinbx8jOwA(var10);
               String var11 = this.m$$br9kyv3vT1sxwYXzlfLmRyBuWiFHTby3qK5dlzSNhFC0A1y79p4oW5kuWepBbyAZCMHMCSWigZO0liCRIzcFpRvCubYD0BWhA;
               String var13 = var11.toLowerCase();
               Set var12 = var10000;
               if (!var12.contains(var13)) {
                  ((IRCModule)NativeBridge.module(IRCModule.class)).m$$VhlLyRijoXoCgS0y4EPG3En5p5OoY8S5HKHBjTn9K3qi1mqox8cOGe6loa00ztUwILIwYoNhP3oz8Bbz2sfOv610wK3QYlCz9++;
                  MutableText var2 = Text.empty();
                  Color var14 = MioType1030.m$$4XZ2ozYHCTKJWLcJeAkzdlAzcgCwmxEyPKFbrAfCQQ1oHrlHtgV7AYqW8rkR4Npxh62J1gPVs5m0Cj5vVxgOw510vF9iRqU1v();
                  int var3 = var14.hashCode();
                  String var15 = this.m$$g68LHQS9dXtCgNnldFAhgCOcDSHvFnr6KnvO64EbkxaxnLgFdnmjA6CgvOwiRECuiRSI1qsn1hcLZkpzMPCJ9QJdy1NXw8SgW;
                  MutableText var10001 = Text.literal(var15);
                  UnaryOperator<Style> lambdaLocal17 = var1x -> {
                     int var3x = var3;
                     Style var2x = var1x;
                     return var2x.withColor(var3x);
                  };
                  MutableText var16 = var10001;
                  MutableText var19 = var16.styled(lambdaLocal17);
                  MutableText var18 = var2;
                  var18.append((Text)var19);
                  String var21 = recoveredText$0();
                  MutableText var20 = var2;
                  var20.append(var21);
                  if (this.m$$eDgIC6VzLD3pbtwmWhrlSzVVSIVt5X0Yk24qUYHRfi6XKqPWOITgX1bzmVIhMsNB6UaTPCQDoVO4c8ydVMNiKxjDjg0wrcCqh == 100) {
                     MutableText var22 = var2;
                     m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var22);
                  } else if (this.m$$eDgIC6VzLD3pbtwmWhrlSzVVSIVt5X0Yk24qUYHRfi6XKqPWOITgX1bzmVIhMsNB6UaTPCQDoVO4c8ydVMNiKxjDjg0wrcCqh == 1) {
                     String var23 = "1";
                     var10001 = Text.literal(var23);
                     UnaryOperator<Style> lambdaLocal25 = var0 -> {
                        Formatting var2x = Formatting.DARK_RED;
                        Style var1x = var0;
                        return var1x.withFormatting(var2x);
                     };
                     MutableText var24 = var10001;
                     MutableText var27 = var24.styled(lambdaLocal25);
                     MutableText var26 = var2;
                     var26.append((Text)var27);
                  } else {
                     int var28 = this.m$$eDgIC6VzLD3pbtwmWhrlSzVVSIVt5X0Yk24qUYHRfi6XKqPWOITgX1bzmVIhMsNB6UaTPCQDoVO4c8ydVMNiKxjDjg0wrcCqh;
                     String var29 = String.valueOf(var28);
                     var10001 = Text.literal(var29);
                     UnaryOperator<Style> lambdaLocal31 = var1x -> {
                        int var3x = var3;
                        Style var2x = var1x;
                        return var2x.withColor(var3x);
                     };
                     MutableText var30 = var10001;
                     MutableText var33 = var30.styled(lambdaLocal31);
                     MutableText var32 = var2;
                     var32.append((Text)var33);
                  }

                  String var35 = recoveredText$1();
                  MutableText var34 = var2;
                  var34.append(var35);
                  int var41 = this.m$$eDgIC6VzLD3pbtwmWhrlSzVVSIVt5X0Yk24qUYHRfi6XKqPWOITgX1bzmVIhMsNB6UaTPCQDoVO4c8ydVMNiKxjDjg0wrcCqh;
                  String var45 = this.m$$g68LHQS9dXtCgNnldFAhgCOcDSHvFnr6KnvO64EbkxaxnLgFdnmjA6CgvOwiRECuiRSI1qsn1hcLZkpzMPCJ9QJdy1NXw8SgW;
                  int var10002 = ((IRCModule)NativeBridge.module(IRCModule.class)).m$$VhlLyRijoXoCgS0y4EPG3En5p5OoY8S5HKHBjTn9K3qi1mqox8cOGe6loa00ztUwILIwYoNhP3oz8Bbz2sfOv610wK3QYlCz9;
                  String var36 = new MioType1511()
                     .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10002)
                     .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var45)
                     .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var41)
                     .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$2());
                  int var42 = var36.hashCode();
                  int var38 = -627233106;
                  int var37 = var42;
                  MessageSignatureData var4 = MioType0941.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
                     var37, var38
                  );
                  MessageSignatureData var40 = var4;
                  MutableText var39 = var2;
                  MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var39, var40);
                  return;
               }
            }

            return;
         }
      }
   }

   @Override
   public MioContract0124 m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(byte[] var1) {
      try {

      byte[] var7 = var1;
      MioType1437 var6 = this;
      DataInputStream var2 = var6.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var7);
      DataInputStream var8 = var2;
      String var3 = var8.readUTF();
      DataInputStream var9 = var2;
      String var4 = var9.readUTF();
      DataInputStream var10 = var2;
      int var5 = var10.readInt();
      return new MioType1437(var3, var4, var5);
   
      } catch (Throwable $sourceException49) {
         throw me.mioclient.portable.SourceExceptions.<RuntimeException>propagate($sourceException49);
      }
}

   @Override
   public byte[] m$$Ln4J1aMxsEdgRZNR4vio6nw7XfMceEqOL35B8YE4NjxDY9OkFZ4sWHeaN4tQQOpCC07Ec33wXd9QYxWIRYPG7lG4kSzGXG4vz() {
      MioType1437 var1 = this;
      MioContract0124.MioType0125 var2 = var1.m$$m8RFBhCBNvndIs2yhqmniTckd2GTWwgp2a6eoMsIgeIu6wEyxNpQU6t0h9G3I9TLfpCkxrsZPM1j6oHl3SP59viLntDWOYNaI();
      return var2.m$$3vCpSJ0Z0jaAvC5h8u548Sr2CDZKKEtoSTqwuGmjZqmdFwHBrfrvpOi7arVnpyn9Pizuux1YowLFgx3tQBBw6CcTLQylhkSgi();
   }

   @Override
   public short m$$NbM8TVvBTpqA9oVQdQImBju5KGyZcNjlIGaiJF5O5WJwYXiEMTXvkqdAIvgWDs5tXDcPDwJwpzgt4JSVBFbJVHYJ6NblGzReg() {
      return 15;
   }

   private static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MutableText var0) {
      String var1 = "1";
      MutableText var10001 = Text.literal(var1);
      UnaryOperator<Style> lambdaLocal3 = var0x -> {
         byte var2x = 1;
         Style var1x = var0x;
         return m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1x, var2x);
      };
      MutableText var2 = var10001;
      MutableText var5 = var2.styled(lambdaLocal3);
      MutableText var4 = var0;
      var4.append((Text)var5);
      String var6 = "0";
      var10001 = Text.literal(var6);
      UnaryOperator<Style> lambdaLocal8 = var0x -> {
         byte var2x = 2;
         Style var1x = var0x;
         return m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1x, var2x);
      };
      MutableText var7 = var10001;
      MutableText var10 = var7.styled(lambdaLocal8);
      MutableText var9 = var0;
      var9.append((Text)var10);
      String var11 = "0";
      var10001 = Text.literal(var11);
      UnaryOperator<Style> lambdaLocal13 = var0x -> {
         byte var2x = 3;
         Style var1x = var0x;
         return m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1x, var2x);
      };
      MutableText var12 = var10001;
      MutableText var15 = var12.styled(lambdaLocal13);
      MutableText var14 = var0;
      var14.append((Text)var15);
   }

   private static Style m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Style var0, int var1) {
      Supplier<Integer> lambdaLocal3 = () -> {
         int var10000 = var1 * 300;
         int var1x = 1060320051;
         int var2x = 1065353216;
         Color var3x = MioType1030.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var10000, 0.7F, 1.0F, 255
         );
         int var4 = var3x.hashCode();
         return var4;
      };
      Style var2 = var0;
      return MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var2, lambdaLocal3);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return " rolled ";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return " (from 1 to 100)";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "\u0001\u0001\u0001";
   }
}
