package me.mioclient;

import com.mojang.authlib.GameProfile;
import java.awt.Color;
import java.text.DecimalFormat;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.function.UnaryOperator;
import net.minecraft.block.Block;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.component.ComponentHolder;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.network.packet.c2s.play.ChatMessageC2SPacket;
import net.minecraft.network.packet.s2c.play.PlayerListS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerRemoveS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerListS2CPacket.Entry;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.thread.ThreadExecutor;

public class AnnouncerModule extends Module {
   private MioType0042 m$$CW2NlJshVYsvorsbNd4AF7JMg6iKX1Ehpi6yHUG8OoxbRZ0DpKXgu44gVNiLzG3gvyznF0jJ4GnDluGIAz90fpAzss8chgusr;
   private MioType0042 m$$KppKv2jF7BTUZ5QlLpMb1Wc7PYPsP0Em8Rxagw9Ohb2MPjT4hxUmWrPgQJ2OMFbs30mOnrG26McMFssVHayTgVUumJRpyfC3g;
   private MioType0042 m$$ebykylMh5wEEVx1jh1mMGK6ZNdGljcHaWarVeeVVSsPaUJTo2DPMPjacshKjXrrQaDaFyQqilHVL8PjOuFQHBu1WB5Fy0s9Q9;
   private MioType0042 m$$o23YRPDxVoEtTHDBNj2BHPaCDF3fNMsSccaAJ2jwjsPoKnMmsWPyE9q800m5tVxsiXpiOXusjhbaiXoFsGTaQBGowHUXBNTZG;
   private MioType0042 m$$kGjjsYlMJ6qkwOWCVoBMVde7hAUtnrGOfWoxAa2UyqD0Fkq2UMx6udSIGLvzCtjZe0gvGPUrUitBi8O89MbKXV40bo2Df51Qe;
   private MioType0042 m$$ae1af5OUDlkHMfMqIXwGorPNQ9pQlkVZ3gLSAGdJZis5XxR8qSKvio9Gh3rAMLgkkDzywu86zBj8wHvUZl9odka2JXP5HTmmz;
   private MioType0042 m$$2BK4QEGU1mkjNazSco0KxQwiKp3W09qal6SRu39XCSQMZHpXw9SbMocqHXmFMOZCZ6ReAVHKvYZHrbXOtbljef5LclxBLNdMH;
   private MioType0042 m$$WIKjGhuiCd24eu7xaHqQAKNYBvJ8XkTrKAAgrVUzHGQBo5YdXe8wfjhl6Hrm3vuXLZKjDd8bzqLSyzQGzKoZVVPw33NXMPv40;
   private MioType0042 m$$kZweHOA4WCr90ArG3nNPEVXqTFNaz0yaAeAKsDyNBhlzWh1NsgbHBAtry0AtzP2BivRgTIZAgknbfQmFRDyuUxQm2AzDzSRlK;
   private MioType0042 m$$MdrDhoLGi60agc2O7LUeBw7MMun6wozU1trtGZFXPBbIWs0or7itQy2bXjnVaOZVQZsN2tEg1Tq46aIzQglHVBdOI6BRDwAlD;
   private final MioType0557 m$$3GN4eOSLOpFH57LQvTwZxdak3eTxgeNOPlncMKgzQ4WJiB7CKkXtPwsHqQavaoP4AALnalYRqnN7VlgZ15vVhDk3hWkb0MCq0;
   private double m$$UaWzG66HrKOFN6UWStiAt8uRwUM5du1tiStJZXPNxO3tSftY13RZpS3t6K9awC6T9MabEMFva7IRLYZ82VLTlXJ598EAxvl96;
   private int m$$keuVreuBAPaRzPgFXAzVfHHnY5jq7rQH2Rw0JZlzlb8HnkxSJIuTQdI6M1Rs3TwxkTouSMfTsFPVX7OyRBvVcGYQdDanlxvAX;
   private int m$$GSUPFxwtjkIXfYBXi4KmcIe3tt9FkFfDadgmmhVZfn4q3TKjPCmzpBAwqfYZE3mGubmMJxPh6tKXbZJ3XqEgTSUqmwtna1GZQ;
   private static int protectionSeed = 1075814202;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public AnnouncerModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.MISC);
      AnnouncerModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$3GN4eOSLOpFH57LQvTwZxdak3eTxgeNOPlncMKgzQ4WJiB7CKkXtPwsHqQavaoP4AALnalYRqnN7VlgZ15vVhDk3hWkb0MCq0 = new MioType0557();
      MioType0042 var10000 = this.m$$MdrDhoLGi60agc2O7LUeBw7MMun6wozU1trtGZFXPBbIWs0or7itQy2bXjnVaOZVQZsN2tEg1Tq46aIzQglHVBdOI6BRDwAlD;
      String var10001 = recoveredText$2();
      MioEnum0731 var4 = MioEnum0731.MIN;
      String var3 = var10001;
      MioType0042 var2 = var10000;
      var2.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3, var4);
      int var7 = 11325847;
      boolean var6 = false;
      AnnouncerModule var5 = this;
      var5.setDrawn(var6, var7);
   }

   @Override
   public void onEnable() {
      this.m$$keuVreuBAPaRzPgFXAzVfHHnY5jq7rQH2Rw0JZlzlb8HnkxSJIuTQdI6M1Rs3TwxkTouSMfTsFPVX7OyRBvVcGYQdDanlxvAX = 0;
      this.m$$GSUPFxwtjkIXfYBXi4KmcIe3tt9FkFfDadgmmhVZfn4q3TKjPCmzpBAwqfYZE3mGubmMJxPh6tKXbZJ3XqEgTSUqmwtna1GZQ = 0;
      int var2 = -1036018400;
      MioType0557 var1 = this.m$$3GN4eOSLOpFH57LQvTwZxdak3eTxgeNOPlncMKgzQ4WJiB7CKkXtPwsHqQavaoP4AALnalYRqnN7VlgZ15vVhDk3hWkb0MCq0;
      var1.reset(var2);
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1552.MioType1555 var1) {
      MioType1552.MioType1555 var2 = var1;
      if (var2.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof ChatMessageC2SPacket) {
         int var4 = -1036018400;
         MioType0557 var3 = this.m$$3GN4eOSLOpFH57LQvTwZxdak3eTxgeNOPlncMKgzQ4WJiB7CKkXtPwsHqQavaoP4AALnalYRqnN7VlgZ15vVhDk3hWkb0MCq0;
         var3.reset(var4);
      }
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType1552.MioType1554 var1) {
      MioType0042 var10 = this.m$$ebykylMh5wEEVx1jh1mMGK6ZNdGljcHaWarVeeVVSsPaUJTo2DPMPjacshKjXrrQaDaFyQqilHVL8PjOuFQHBu1WB5Fy0s9Q9;
      Boolean var11 = (Boolean)var10.getValue();
      if (var11) {
         MioType0557 var10000 = this.m$$3GN4eOSLOpFH57LQvTwZxdak3eTxgeNOPlncMKgzQ4WJiB7CKkXtPwsHqQavaoP4AALnalYRqnN7VlgZ15vVhDk3hWkb0MCq0;
         MioType0042 var12 = this.m$$MdrDhoLGi60agc2O7LUeBw7MMun6wozU1trtGZFXPBbIWs0or7itQy2bXjnVaOZVQZsN2tEg1Tq46aIzQglHVBdOI6BRDwAlD;
         Double var13 = (Double)var12.getValue();
         double var10001 = var13;
         TimeUnit var17 = TimeUnit.SECONDS;
         double var15 = var10001;
         MioType0557 var14 = var10000;
         if (var14.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var15, var17)) {
            MioType1552.MioType1554 var18 = var1;
            if (var18.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof PlayerListS2CPacket var2
               )
             {
               PlayerListS2CPacket var19 = var2;
               List var20 = var19.getPlayerAdditionEntries();
               Iterator var84 = var20.iterator();

               while (true) {
                  Iterator var21 = var84;
                  if (!var21.hasNext()) {
                     break;
                  }

                  Iterator var22 = var84;
                  Entry var4 = (Entry)var22.next();
                  Entry var23 = var4;
                  if (var23.listed()) {
                     Entry var24 = var4;
                     GameProfile var25 = var24.profile();
                     String var5 = var25.name();
                     ClientPlayerEntity var26 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                     Text var27 = ((PlayerEntity)var26).getName();
                     if (!var5.equals(var27.getString())) {
                        int var30 = 1477310783;
                        String var29 = var5;
                        MioType0973 var28 = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
                        MioEnum1439 var6 = var28.m$$H4KqNj9LTV1iEyfqzQrw1MmG6MA2vjZH5F5bUn1xTY8g1pgxIHDh25WOvSOXPcpQTkRE0xONO9T4Tzo8v2vXMcCnoQJHIP0oY(
                           var29, var30
                        );
                        MioEnum1439 var32 = var6;
                        AnnouncerModule var31 = this;
                        if (var31.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var32)) {
                           label104: {
                              MioType0042 var33 = this.m$$CW2NlJshVYsvorsbNd4AF7JMg6iKX1Ehpi6yHUG8OoxbRZ0DpKXgu44gVNiLzG3gvyznF0jJ4GnDluGIAz90fpAzss8chgusr;
                              Boolean var34 = (Boolean)var33.getValue();
                              if (var34) {
                                 MioType0042 var35 = this.m$$KppKv2jF7BTUZ5QlLpMb1Wc7PYPsP0Em8Rxagw9Ohb2MPjT4hxUmWrPgQJ2OMFbs30mOnrG26McMFssVHayTgVUumJRpyfC3g;
                                 Boolean var36 = (Boolean)var35.getValue();
                                 if (var36) {
                                    var5 = new MioType1511()
                                       .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5)
                                       .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$5());
                                    if (var6 == MioEnum1439.FRIEND) {
                                       var5 = new MioType1511()
                                          .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5)
                                          .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
                                             recoveredText$6()
                                          );
                                    } else if (var6 == MioEnum1439.ENEMY) {
                                       var5 = new MioType1511()
                                          .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5)
                                          .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
                                             recoveredText$7()
                                          );
                                    }

                                    String var91 = var5;
                                    int var43 = -627233106;
                                    int var42 = -254721;
                                    MessageSignatureData var46 = MioType0941.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
                                       var42, var43
                                    );
                                    String var45 = var91;
                                    AnnouncerModule var44 = this;
                                    var44.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var45, var46);
                                    break label104;
                                 }
                              }

                              if (var6 == MioEnum1439.FRIEND) {
                                 var5 = new MioType1511()
                                    .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5)
                                    .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$3());
                              }

                              String var7 = var5;
                              String var95 = new MioType1511()
                                 .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var7)
                                 .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$4());
                              int var38 = -627233106;
                              int var37 = -254721;
                              MessageSignatureData var41 = MioType0941.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
                                 var37, var38
                              );
                              String var40 = var95;
                              AnnouncerModule var39 = this;
                              var39.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var40, var41);
                           }

                           int var48 = -1036018400;
                           MioType0557 var47 = this.m$$3GN4eOSLOpFH57LQvTwZxdak3eTxgeNOPlncMKgzQ4WJiB7CKkXtPwsHqQavaoP4AALnalYRqnN7VlgZ15vVhDk3hWkb0MCq0;
                           var47.reset(var48);
                        }
                     }
                  }
               }
            }

            MioType1552.MioType1554 var49 = var1;
            if (var49.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof PlayerRemoveS2CPacket var83
               )
             {
               PlayerRemoveS2CPacket var50 = var83;
               List var51 = var50.profileIds();
               Iterator var86 = var51.iterator();

               while (true) {
                  Iterator var52 = var86;
                  if (!var52.hasNext()) {
                     break;
                  }

                  Iterator var53 = var86;
                  UUID var87 = (UUID)var53.next();
                  ClientPlayNetworkHandler var54 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.networkHandler;
                  Collection var55 = var54.getListedPlayerListEntries();
                  Iterator var89 = var55.iterator();

                  while (true) {
                     Iterator var56 = var89;
                     if (!var56.hasNext()) {
                        break;
                     }

                     Iterator var57 = var89;
                     PlayerListEntry var90 = (PlayerListEntry)var57.next();
                     PlayerListEntry var58 = var90;
                     GameProfile var59 = var58.getProfile();
                     if (var59.id().equals(var87)) {
                        PlayerListEntry var60 = var90;
                        GameProfile var61 = var60.getProfile();
                        String var92 = var61.name();
                        int var64 = 1477310783;
                        String var63 = var92;
                        MioType0973 var62 = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
                        MioEnum1439 var8 = var62.m$$H4KqNj9LTV1iEyfqzQrw1MmG6MA2vjZH5F5bUn1xTY8g1pgxIHDh25WOvSOXPcpQTkRE0xONO9T4Tzo8v2vXMcCnoQJHIP0oY(
                           var63, var64
                        );
                        MioEnum1439 var66 = var8;
                        AnnouncerModule var65 = this;
                        if (var65.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var66)) {
                           label106: {
                              MioType0042 var67 = this.m$$CW2NlJshVYsvorsbNd4AF7JMg6iKX1Ehpi6yHUG8OoxbRZ0DpKXgu44gVNiLzG3gvyznF0jJ4GnDluGIAz90fpAzss8chgusr;
                              Boolean var68 = (Boolean)var67.getValue();
                              if (var68) {
                                 MioType0042 var69 = this.m$$KppKv2jF7BTUZ5QlLpMb1Wc7PYPsP0Em8Rxagw9Ohb2MPjT4hxUmWrPgQJ2OMFbs30mOnrG26McMFssVHayTgVUumJRpyfC3g;
                                 Boolean var70 = (Boolean)var69.getValue();
                                 if (var70) {
                                    var92 = new MioType1511()
                                       .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var92)
                                       .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$9());
                                    if (var8 == MioEnum1439.FRIEND) {
                                       var92 = new MioType1511()
                                          .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var92)
                                          .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
                                             recoveredText$6()
                                          );
                                    } else if (var8 == MioEnum1439.ENEMY) {
                                       var92 = new MioType1511()
                                          .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var92)
                                          .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
                                             recoveredText$7()
                                          );
                                    }

                                    String var94 = var92;
                                    int var77 = -627233106;
                                    int var76 = -254722;
                                    MessageSignatureData var80 = MioType0941.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
                                       var76, var77
                                    );
                                    String var79 = var94;
                                    AnnouncerModule var78 = this;
                                    var78.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var79, var80);
                                    break label106;
                                 }
                              }

                              if (var8 == MioEnum1439.FRIEND) {
                                 var92 = new MioType1511()
                                    .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var92)
                                    .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$3());
                              }

                              String var9 = var92;
                              String var96 = new MioType1511()
                                 .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var9)
                                 .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$8());
                              int var72 = -627233106;
                              int var71 = -254722;
                              MessageSignatureData var75 = MioType0941.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
                                 var71, var72
                              );
                              String var74 = var96;
                              AnnouncerModule var73 = this;
                              var73.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var74, var75);
                           }

                           int var82 = -1036018400;
                           MioType0557 var81 = this.m$$3GN4eOSLOpFH57LQvTwZxdak3eTxgeNOPlncMKgzQ4WJiB7CKkXtPwsHqQavaoP4AALnalYRqnN7VlgZ15vVhDk3hWkb0MCq0;
                           var81.reset(var82);
                        }
                     }
                  }
               }
            }

            return;
         }
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
      AnnouncerModule var2 = this;
      if (!var2.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         double var10001 = this.m$$UaWzG66HrKOFN6UWStiAt8uRwUM5du1tiStJZXPNxO3tSftY13RZpS3t6K9awC6T9MabEMFva7IRLYZ82VLTlXJ598EAxvl96;
         int var4 = 1008583404;
         MioType0265 var3 = MioClient.m$$hCvLIiZ09NBL6Zo1Qf2u7ektm3rNGVTQ6upZ4uBYg8FjaANwDpKnYvIH5h1V28yuJTwc7HNZ86jNXANBzDLTynYmWa7MkFymb;
         double var10002 = var3.m$$8IuUNBBSbN8SFrmntq7LIcjAGD5lD2MT2K7DzHaDV1BUCts4MfIA8uCcD1rs2PaxqzGVfgJtrm8DunPze6b4Oswhcv2giLaAF(var4);
         long var5 = 4615288898129284301L;
         var10002 /= 3.6;
         long var7 = 4626322717216342016L;
         this.m$$UaWzG66HrKOFN6UWStiAt8uRwUM5du1tiStJZXPNxO3tSftY13RZpS3t6K9awC6T9MabEMFva7IRLYZ82VLTlXJ598EAxvl96 = var10001 + var10002 / 20.0;
         long var9 = 4652007308841189376L;
         if (this.m$$UaWzG66HrKOFN6UWStiAt8uRwUM5du1tiStJZXPNxO3tSftY13RZpS3t6K9awC6T9MabEMFva7IRLYZ82VLTlXJ598EAxvl96 >= 1000.0) {
            this.m$$UaWzG66HrKOFN6UWStiAt8uRwUM5du1tiStJZXPNxO3tSftY13RZpS3t6K9awC6T9MabEMFva7IRLYZ82VLTlXJ598EAxvl96 = 0.0;
         }

         MioType0042 var11 = this.m$$2BK4QEGU1mkjNazSco0KxQwiKp3W09qal6SRu39XCSQMZHpXw9SbMocqHXmFMOZCZ6ReAVHKvYZHrbXOtbljef5LclxBLNdMH;
         Boolean var12 = (Boolean)var11.getValue();
         if (var12) {
            long var13 = 4607182418800017408L;
            if (this.m$$UaWzG66HrKOFN6UWStiAt8uRwUM5du1tiStJZXPNxO3tSftY13RZpS3t6K9awC6T9MabEMFva7IRLYZ82VLTlXJ598EAxvl96 >= 1.0) {
               MioType0557 var10000 = this.m$$3GN4eOSLOpFH57LQvTwZxdak3eTxgeNOPlncMKgzQ4WJiB7CKkXtPwsHqQavaoP4AALnalYRqnN7VlgZ15vVhDk3hWkb0MCq0;
               long var15 = 4652007308841189376L;
               MioType0042 var17 = this.m$$MdrDhoLGi60agc2O7LUeBw7MMun6wozU1trtGZFXPBbIWs0or7itQy2bXjnVaOZVQZsN2tEg1Tq46aIzQglHVBdOI6BRDwAlD;
               Double var18 = (Double)var17.getValue();
               long var36 = (long)(1000.0 * var18);
               int var22 = -1642444778;
               long var20 = var36;
               MioType0557 var19 = var10000;
               if (var19.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var20, var22)) {
                  int var24 = 1556294676;
                  AnnouncerModule var23 = this;
                  String var37 = var23.m$$17aDLn7ibwmeEtNocM0IR9lG3xoWcCcwU3MsAaAJn3MUCAGUbqfFxvPk1nATQS1ETOzcaZYEOfcueqxi7uKTZY1wtxMfOktnk(var24);
                  String var40 = recoveredText$10();
                  DecimalFormat var10003 = new DecimalFormat(recoveredText$11());
                  double var26 = this.m$$UaWzG66HrKOFN6UWStiAt8uRwUM5du1tiStJZXPNxO3tSftY13RZpS3t6K9awC6T9MabEMFva7IRLYZ82VLTlXJ598EAxvl96;
                  DecimalFormat var25 = var10003;
                  String var30 = var25.format(var26);
                  String var29 = var40;
                  String var28 = var37;
                  String var38 = var28.replace(var29, var30);
                  int var33 = -521593311;
                  String var32 = var38;
                  AnnouncerModule var31 = this;
                  var31.m$$HrLqlqKbruj88Pv9aoaXhw9qw04VWTz3Ju9Eg3OulxJQaEkDehRixlnJplc5gSkqmuE7ug68suiU7N0TqcsQJkOb5rEYtPi48(var32, var33);
                  this.m$$UaWzG66HrKOFN6UWStiAt8uRwUM5du1tiStJZXPNxO3tSftY13RZpS3t6K9awC6T9MabEMFva7IRLYZ82VLTlXJ598EAxvl96 = 0.0;
                  int var35 = -1036018400;
                  MioType0557 var34 = this.m$$3GN4eOSLOpFH57LQvTwZxdak3eTxgeNOPlncMKgzQ4WJiB7CKkXtPwsHqQavaoP4AALnalYRqnN7VlgZ15vVhDk3hWkb0MCq0;
                  var34.reset(var35);
               }
            }
         }
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0454.MioType0455 var1) {
      AnnouncerModule var3 = this;
      if (!var3.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         int var6 = 414226116;
         byte var5 = 6;
         byte var4 = 1;
         int var2 = MioType1663.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var4, var5, var6);
         MioType0042 var7 = this.m$$kZweHOA4WCr90ArG3nNPEVXqTFNaz0yaAeAKsDyNBhlzWh1NsgbHBAtry0AtzP2BivRgTIZAgknbfQmFRDyuUxQm2AzDzSRlK;
         Boolean var8 = (Boolean)var7.getValue();
         if (var8) {
            MioType0454.MioType0455 var9 = var1;
            ItemStack var10000 = var9.m$$VDpPUBamj5yrExfyD9VLXMZnrfdgjUjlU1HF3Tn1EOfiya5wRKNei8kGftITI56Ttas4oVr8ybKB5ef9uwFttm6DUfKKrZD3l();
            ComponentType var11 = DataComponentTypes.FOOD;
            ItemStack var10 = var10000;
            if (((ComponentHolder)var10).contains(var11)) {
               this.m$$keuVreuBAPaRzPgFXAzVfHHnY5jq7rQH2Rw0JZlzlb8HnkxSJIuTQdI6M1Rs3TwxkTouSMfTsFPVX7OyRBvVcGYQdDanlxvAX++;
               if (this.m$$keuVreuBAPaRzPgFXAzVfHHnY5jq7rQH2Rw0JZlzlb8HnkxSJIuTQdI6M1Rs3TwxkTouSMfTsFPVX7OyRBvVcGYQdDanlxvAX >= var2) {
                  MioType0557 var38 = this.m$$3GN4eOSLOpFH57LQvTwZxdak3eTxgeNOPlncMKgzQ4WJiB7CKkXtPwsHqQavaoP4AALnalYRqnN7VlgZ15vVhDk3hWkb0MCq0;
                  long var12 = 4652007308841189376L;
                  MioType0042 var14 = this.m$$MdrDhoLGi60agc2O7LUeBw7MMun6wozU1trtGZFXPBbIWs0or7itQy2bXjnVaOZVQZsN2tEg1Tq46aIzQglHVBdOI6BRDwAlD;
                  Double var15 = (Double)var14.getValue();
                  long var10001 = (long)(1000.0 * var15);
                  int var19 = -1642444778;
                  long var17 = var10001;
                  MioType0557 var16 = var38;
                  if (var16.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var17, var19)) {
                     int var21 = -283485336;
                     AnnouncerModule var20 = this;
                     String var39 = var20.m$$hkL0qwZLNlOlsyaFL73LFt4rIZu6BbjWfrhcCRIhYUKlIjb4OIbMPMSufens4pyM4lO7o8GY45a6M17jYHLrqi3WnuuKDqq96(var21);
                     String var10002 = recoveredText$12();
                     int var22 = this.m$$keuVreuBAPaRzPgFXAzVfHHnY5jq7rQH2Rw0JZlzlb8HnkxSJIuTQdI6M1Rs3TwxkTouSMfTsFPVX7OyRBvVcGYQdDanlxvAX;
                     String var25 = String.valueOf(var22);
                     String var24 = var10002;
                     String var23 = var39;
                     String var40 = var23.replace(var24, var25);
                     var10002 = recoveredText$13();
                     MioType0454.MioType0455 var26 = var1;
                     ItemStack var27 = var26.m$$VDpPUBamj5yrExfyD9VLXMZnrfdgjUjlU1HF3Tn1EOfiya5wRKNei8kGftITI56Ttas4oVr8ybKB5ef9uwFttm6DUfKKrZD3l();
                     Item var28 = var27.getItem();
                     Text var29 = var28.getName();
                     String var32 = var29.getString();
                     String var31 = var10002;
                     String var30 = var40;
                     String var41 = var30.replace(var31, var32);
                     int var35 = -521593311;
                     String var34 = var41;
                     AnnouncerModule var33 = this;
                     var33.m$$HrLqlqKbruj88Pv9aoaXhw9qw04VWTz3Ju9Eg3OulxJQaEkDehRixlnJplc5gSkqmuE7ug68suiU7N0TqcsQJkOb5rEYtPi48(var34, var35);
                     this.m$$keuVreuBAPaRzPgFXAzVfHHnY5jq7rQH2Rw0JZlzlb8HnkxSJIuTQdI6M1Rs3TwxkTouSMfTsFPVX7OyRBvVcGYQdDanlxvAX = 0;
                     int var37 = -1036018400;
                     MioType0557 var36 = this.m$$3GN4eOSLOpFH57LQvTwZxdak3eTxgeNOPlncMKgzQ4WJiB7CKkXtPwsHqQavaoP4AALnalYRqnN7VlgZ15vVhDk3hWkb0MCq0;
                     var36.reset(var37);
                  }
               }
            }
         }
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1706 var1) {
      AnnouncerModule var4 = this;
      if (!var4.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         int var7 = 414226116;
         byte var6 = 6;
         byte var5 = 1;
         int var2 = MioType1663.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var5, var6, var7);
         this.m$$GSUPFxwtjkIXfYBXi4KmcIe3tt9FkFfDadgmmhVZfn4q3TKjPCmzpBAwqfYZE3mGubmMJxPh6tKXbZJ3XqEgTSUqmwtna1GZQ++;
         MioType0042 var8 = this.m$$WIKjGhuiCd24eu7xaHqQAKNYBvJ8XkTrKAAgrVUzHGQBo5YdXe8wfjhl6Hrm3vuXLZKjDd8bzqLSyzQGzKoZVVPw33NXMPv40;
         Boolean var9 = (Boolean)var8.getValue();
         if (var9 && this.m$$GSUPFxwtjkIXfYBXi4KmcIe3tt9FkFfDadgmmhVZfn4q3TKjPCmzpBAwqfYZE3mGubmMJxPh6tKXbZJ3XqEgTSUqmwtna1GZQ >= var2) {
            MioType0557 var10000 = this.m$$3GN4eOSLOpFH57LQvTwZxdak3eTxgeNOPlncMKgzQ4WJiB7CKkXtPwsHqQavaoP4AALnalYRqnN7VlgZ15vVhDk3hWkb0MCq0;
            long var10 = 4652007308841189376L;
            MioType0042 var12 = this.m$$MdrDhoLGi60agc2O7LUeBw7MMun6wozU1trtGZFXPBbIWs0or7itQy2bXjnVaOZVQZsN2tEg1Tq46aIzQglHVBdOI6BRDwAlD;
            Double var13 = (Double)var12.getValue();
            long var10001 = (long)(1000.0 * var13);
            int var17 = -1642444778;
            long var15 = var10001;
            MioType0557 var14 = var10000;
            if (var14.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var15, var17)) {
               String[] var38 = new String[4];
               MioType1706 var18 = var1;
               BlockPos var10003 = var18.m$$rDSJBqUU72n2PjTrZv9Trr9JgEkkhjkIB6nN02yNaYQNQFELRiwpqjgxmaYTJ1HjsDuKQQqgE8D0fs2HOYCBSviYxYjAOsnxQ();
               int var20 = -676057083;
               BlockPos var19 = var10003;
               Block var21 = MioType1431.m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(var19, var20);
               MutableText var22 = var21.getName();
               var38[0] = ((Text)var22).getString();
               var38[1] = recoveredText$14();
               var38[2] = recoveredText$15();
               var38[3] = recoveredText$16();
               String[] var3 = var38;
               int var24 = -1997601859;
               AnnouncerModule var23 = this;
               String var39 = var23.m$$8kFsUGAzzETWsTn3fKVk2WTNdWBdpd6NY7QsAzD6vabUX9fm7g86jxIBgJFXJY4dWLxdWteNwT0UcM4waMKuqQvzWT4SevOEe(var24);
               String var10002 = recoveredText$12();
               int var43 = this.m$$GSUPFxwtjkIXfYBXi4KmcIe3tt9FkFfDadgmmhVZfn4q3TKjPCmzpBAwqfYZE3mGubmMJxPh6tKXbZJ3XqEgTSUqmwtna1GZQ;
               String var27 = new MioType1511()
                  .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var43)
                  .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ("\u0001");
               String var26 = var10002;
               String var25 = var39;
               String var40 = var25.replace(var26, var27);
               var10002 = recoveredText$13();
               Random var10004 = new Random();
               int var29 = var3.length;
               Random var28 = var10004;
               String var32 = var3[var28.nextInt(var29)];
               String var31 = var10002;
               String var30 = var40;
               String var41 = var30.replace(var31, var32);
               int var35 = -521593311;
               String var34 = var41;
               AnnouncerModule var33 = this;
               var33.m$$HrLqlqKbruj88Pv9aoaXhw9qw04VWTz3Ju9Eg3OulxJQaEkDehRixlnJplc5gSkqmuE7ug68suiU7N0TqcsQJkOb5rEYtPi48(var34, var35);
               this.m$$GSUPFxwtjkIXfYBXi4KmcIe3tt9FkFfDadgmmhVZfn4q3TKjPCmzpBAwqfYZE3mGubmMJxPh6tKXbZJ3XqEgTSUqmwtna1GZQ = 0;
               int var37 = -1036018400;
               MioType0557 var36 = this.m$$3GN4eOSLOpFH57LQvTwZxdak3eTxgeNOPlncMKgzQ4WJiB7CKkXtPwsHqQavaoP4AALnalYRqnN7VlgZ15vVhDk3hWkb0MCq0;
               var36.reset(var37);
            }
         }
      }
   }

   private boolean m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioEnum1439 var1) {
      MioType0042 var2 = this.m$$o23YRPDxVoEtTHDBNj2BHPaCDF3fNMsSccaAJ2jwjsPoKnMmsWPyE9q800m5tVxsiXpiOXusjhbaiXoFsGTaQBGowHUXBNTZG;
      Boolean var3 = (Boolean)var2.getValue();
      if (!var3 && var1 == MioEnum1439.FRIEND) {
         return false;
      }

      MioType0042 var4 = this.m$$kGjjsYlMJ6qkwOWCVoBMVde7hAUtnrGOfWoxAa2UyqD0Fkq2UMx6udSIGLvzCtjZe0gvGPUrUitBi8O89MbKXV40bo2Df51Qe;
      Boolean var5 = (Boolean)var4.getValue();
      if (!var5 && var1 == MioEnum1439.ENEMY) {
         return false;
      }

      MioType0042 var6 = this.m$$ae1af5OUDlkHMfMqIXwGorPNQ9pQlkVZ3gLSAGdJZis5XxR8qSKvio9Gh3rAMLgkkDzywu86zBj8wHvUZl9odka2JXP5HTmmz;
      Boolean var7 = (Boolean)var6.getValue();
      return var7 || var1 != null;
   }

   private String m$$17aDLn7ibwmeEtNocM0IR9lG3xoWcCcwU3MsAaAJn3MUCAGUbqfFxvPk1nATQS1ETOzcaZYEOfcueqxi7uKTZY1wtxMfOktnk(int var1) {
      String[] var10000 = new String[((484226092 - (((protectionSeed ^ var1) & 0xFF) << 2) ^ var1) - (((protectionSeed ^ var1) & 0xFF) << 1) ^ protectionSeed)
         - ((protectionSeed ^ var1) & 0xFF)];
      var10000[0] = recoveredText$17();
      var10000[1] = recoveredText$18();
      var10000[(977845735 ^ var1 >>> 4) - -8289516 ^ protectionSeed & var1] = recoveredText$19();
      var10000[((484226091 - (((protectionSeed ^ var1) & 0xFF) << 2) ^ var1) - (((protectionSeed ^ var1) & 0xFF) << 1) ^ protectionSeed)
         - ((protectionSeed ^ var1) & 0xFF)] = recoveredText$20();
      var10000[(-480480471 - (protectionSeed & ~var1) ^ ~var1) - (protectionSeed & var1)] = recoveredText$21();
      var10000[(int)(6079273L ^ var1 >>> 8)] = recoveredText$22();
      var10000[(-480480473 - (protectionSeed & ~var1) ^ ~var1) - (protectionSeed & var1)] = recoveredText$23();
      var10000[((-871934114 - (protectionSeed ^ var1) ^ var1 + 31) >>> 13 | (-871934114 - (protectionSeed ^ var1) ^ var1 + 31) << 19) ^ 1075814219] = recoveredText$24();
      var10000[((2046719701 + var1 >>> 15 | 2046719701 + var1 << 17) ^ var1 >>> 4) - protectionSeed] = recoveredText$25();
      var10000[(int)(6079269L ^ var1 >>> 8)] = recoveredText$26();
      var10000[(968851058 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1)] = recoveredText$27();
      var10000[((2046752469 + var1 >>> 15 | 2046752469 + var1 << 17) ^ var1 >>> 4) - protectionSeed] = recoveredText$28();
      var10000[((-871860386 - (protectionSeed ^ var1) ^ var1 + 31) >>> 13 | (-871860386 - (protectionSeed ^ var1) ^ var1 + 31) << 19) ^ 1075814219] = recoveredText$29();
      var10000[((-1415028396 + var1 >>> 5 | -1415028396 + var1 << 27) ^ var1 >>> 8) - protectionSeed] = recoveredText$30();
      var10000[((-1829571994 + (protectionSeed ^ var1) ^ 20) >>> 10 | (-1829571994 + (protectionSeed ^ var1) ^ 20) << 22) - (var1 << 17) ^ 134476775] = recoveredText$31();
      var10000[(968851023 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1)] = recoveredText$32();
      String[] var2 = var10000;
      Random var10001 = new Random();
      int var4 = var2.length;
      Random var3 = var10001;
      return var2[var3.nextInt(var4)];
   }

   private String m$$8kFsUGAzzETWsTn3fKVk2WTNdWBdpd6NY7QsAzD6vabUX9fm7g86jxIBgJFXJY4dWLxdWteNwT0UcM4waMKuqQvzWT4SevOEe(int var1) {
      String[] var10000 = new String[(
            (((-1057761997 ^ protectionSeed + var1) >>> 7 | (-1057761997 ^ protectionSeed + var1) << 25) ^ var1) >>> 3
               | (((-1057761997 ^ protectionSeed + var1) >>> 7 | (-1057761997 ^ protectionSeed + var1) << 25) ^ var1) << 29
         )
         ^ protectionSeed];
      var10000[0] = recoveredText$33();
      var10000[1] = recoveredText$34();
      var10000[((781492363 + var1 >>> 15 | 781492363 + var1 << 17) ^ var1 >>> 4) - protectionSeed] = recoveredText$35();
      var10000[(-783089510 + (~var1 & protectionSeed) ^ var1 >>> 3) - 8289512] = recoveredText$36();
      var10000[((-923753186 - (((protectionSeed ^ var1) & 0xFF) << 2) ^ var1) - (((protectionSeed ^ var1) & 0xFF) << 1) ^ protectionSeed)
         - ((protectionSeed ^ var1) & 0xFF)] = recoveredText$37();
      var10000[(((1198629823 ^ var1 + 2) + 15 >>> 15 | (1198629823 ^ var1 + 2) + 15 << 17) ^ protectionSeed) - 2] = recoveredText$38();
      var10000[(66053 + (var1 & 3) ^ 512) - (var1 & 65536) ^ 0] = recoveredText$39();
      var10000[((-1979775861 + var1 >>> 5 | -1979775861 + var1 << 27) ^ var1 >>> 8) - protectionSeed] = recoveredText$40();
      var10000[((-1979775893 + var1 >>> 5 | -1979775893 + var1 << 27) ^ var1 >>> 8) - protectionSeed] = recoveredText$41();
      var10000[(
            (((-1057771213 ^ protectionSeed + var1) >>> 7 | (-1057771213 ^ protectionSeed + var1) << 25) ^ var1) >>> 3
               | (((-1057771213 ^ protectionSeed + var1) >>> 7 | (-1057771213 ^ protectionSeed + var1) << 25) ^ var1) << 29
         )
         ^ protectionSeed] = recoveredText$42();
      var10000[((-1979775701 + var1 >>> 5 | -1979775701 + var1 << 27) ^ var1 >>> 8) - protectionSeed] = recoveredText$43();
      var10000[(66058 + (var1 & 3) ^ 512) - (var1 & 65536) ^ 0] = recoveredText$44();
      int var3 = (-1364278840 ^ var1 << 3) + 4202399 ^ var1;
      var10000[Integer.reverse(var3) - protectionSeed] = recoveredText$45();
      var10000[(
            (((-1057775309 ^ protectionSeed + var1) >>> 7 | (-1057775309 ^ protectionSeed + var1) << 25) ^ var1) >>> 3
               | (((-1057775309 ^ protectionSeed + var1) >>> 7 | (-1057775309 ^ protectionSeed + var1) << 25) ^ var1) << 29
         )
         ^ protectionSeed] = recoveredText$46();
      var10000[((-1979775573 + var1 >>> 5 | -1979775573 + var1 << 27) ^ var1 >>> 8) - protectionSeed] = recoveredText$47();
      var10000[(
            (((-1057773261 ^ protectionSeed + var1) >>> 7 | (-1057773261 ^ protectionSeed + var1) << 25) ^ var1) >>> 3
               | (((-1057773261 ^ protectionSeed + var1) >>> 7 | (-1057773261 ^ protectionSeed + var1) << 25) ^ var1) << 29
         )
         ^ protectionSeed] = recoveredText$48();
      String[] var2 = var10000;
      Random var10001 = new Random();
      int var5 = var2.length;
      Random var4 = var10001;
      return var2[var4.nextInt(var5)];
   }

   private String m$$hkL0qwZLNlOlsyaFL73LFt4rIZu6BbjWfrhcCRIhYUKlIjb4OIbMPMSufens4pyM4lO7o8GY45a6M17jYHLrqi3WnuuKDqq96(int var1) {
      String[] var10000 = new String[2005379473 - (-1075814203 | var1) ^ var1 >>> 1];
      var10000[0] = recoveredText$49();
      var10000[1] = recoveredText$50();
      var10000[(int)(15669849L ^ var1 >>> 8)] = recoveredText$51();
      var10000[((-1358562109 - (((protectionSeed ^ var1) & 0xFF) << 2) ^ var1) - (((protectionSeed ^ var1) & 0xFF) << 1) ^ protectionSeed)
         - ((protectionSeed ^ var1) & 0xFF)] = recoveredText$52();
      var10000[(int)(15669855L ^ var1 >>> 8)] = recoveredText$53();
      var10000[(1359299532 - (protectionSeed & ~var1) ^ ~var1) - (protectionSeed & var1)] = recoveredText$54();
      var10000[(-566249242 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1)] = recoveredText$55();
      var10000[(int)(15669852L ^ var1 >>> 8)] = recoveredText$56();
      var10000[(496481163 + (~var1 & protectionSeed) ^ var1 >>> 3) - 8289512] = recoveredText$57();
      int var3 = -1217889936;
      int var10002 = (Integer.reverseBytes(var3) ^ var1 - 37) + 43 << 16;
      int var4 = -1217889936;
      int var5 = (var10002 | (Integer.reverseBytes(var4) ^ var1 - 37) + 43 >>> 16) ^ 1075814243;
      var10000[Integer.reverse(var5) - 37] = recoveredText$58();
      int var6 = ((-820330822 + (protectionSeed - var1) >>> 6 | -820330822 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1;
      var10000[Integer.reverseBytes(var6) ^ protectionSeed] = recoveredText$59();
      int var7 = ((-1894072655 + (protectionSeed - var1) >>> 6 | -1894072655 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1;
      var10000[Integer.reverseBytes(var7) ^ protectionSeed] = recoveredText$60();
      var10000[(1359299509 - (protectionSeed & ~var1) ^ ~var1) - (protectionSeed & var1)] = recoveredText$61();
      var10000[(1359299508 - (protectionSeed & ~var1) ^ ~var1) - (protectionSeed & var1)] = recoveredText$62();
      var10000[2005379495 - (-1075814203 | var1) ^ var1 >>> 1] = recoveredText$63();
      var10000[(829045645 ^ var1 >>> 4) - -8289516 ^ protectionSeed & var1] = recoveredText$64();
      String[] var2 = var10000;
      Random var10001 = new Random();
      int var9 = var2.length;
      Random var8 = var10001;
      return var2[var8.nextInt(var9)];
   }

   private void m$$HrLqlqKbruj88Pv9aoaXhw9qw04VWTz3Ju9Eg3OulxJQaEkDehRixlnJplc5gSkqmuE7ug68suiU7N0TqcsQJkOb5rEYtPi48(String var1, int var2) {
      AnnouncerModule var3 = this;
      MessageSignatureData var6 = MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3);
      String var5 = var1;
      AnnouncerModule var4 = this;
      var4.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5, var6);
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(String var1, MessageSignatureData var2) {
      MinecraftClient var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
      Runnable var4 = () -> {
         MioType0042 var3x = this.m$$CW2NlJshVYsvorsbNd4AF7JMg6iKX1Ehpi6yHUG8OoxbRZ0DpKXgu44gVNiLzG3gvyznF0jJ4GnDluGIAz90fpAzss8chgusr;
         Boolean var4x = (Boolean)var3x.getValue();
         if (var4x) {
            String var5 = var1;
            MutableText var10000x = Text.literal(var5);
            UnaryOperator<Style> lambdaLocal7 = var0 -> {
               Color var1xx = new Color(161, 161, 161);
               int var3xx = var1xx.hashCode();
               Style var2xx = var0;
               return var2xx.withColor(var3xx);
            };
            MutableText var6 = var10000x;
            var10000x = var6.styled(lambdaLocal7);
            MessageSignatureData var9 = var2;
            MutableText var8 = var10000x;
            MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var8, var9);
         } else {
            String var11 = var1;
            ClientPlayNetworkHandler var10 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.networkHandler;
            var10.sendChatMessage(var11);
         }
      };
      MinecraftClient var3 = var10000;
      ((ThreadExecutor)var3).executeSync(var4);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "q\u008eO2\u00bd{\u00ac\u007f=l\u0087\u00c8^3\u0001\u008c\u0010\u00b3\u00d8\u008f^\u0088\u00e9\u00a4\u00d1;\u00e4\u00bd5\u00fd\u00d3qR\u0093\u00a3\u00c7\"\u0012\u0002f\u0010\u00a8\u00aa\u0011uo\u0001\u00ca\u00ce?]\u00cd\u00164U\bK",
         "\u0557\u0511\u05bd\u055b\u05b6\u00a9\u055b\u05f5\u053f\u051fpzH7Hd\u00e0\u00f0g#\u05ea\u0595\u05c0\u0508\u055bN\u0500\u00cd*\u00f4\u00ea\u00b9\u00b3Q\u00f2\u0000\u00e3\u008d\u00eb?\u009c",
         "\u6286\u5205\u52f9\u75d1Fz\u0085\u00e0\u0097\u00f2\u0094\u00da\u00b8\u00e6\u009aK\u00dd\u0089\u8d02\u4e93\u001e_\u0085\u0093\u00f1\u00f0\u00d7b\u0081q\u7c91+",
         "\u0013 \u0006i#fq>1\u00dd\u000esx8\u0014X\"w \u0005V\u00ed\u0000TG\u00cc\u0090\u00d8\u0090\u00f2n%\u00f0\u0014V\u00c3H\u0091u\u0014\u00c7\u00c7a\u00de\u0003\u00ab%\u00bf\u008c\u00eb50\t!\u00cfB}b\u0012\u00c1\u00d5\u00b6[",
         "\u00f3\u00cc7\u00dc\u00f0\u00f6o\u009fjN\u00c7G\u00b4w\u00d3@?\u00ee\u00cf<",
         "%\u00e6M;",
         "\u0019\u0015$nR!\u00f2\u00e2#",
         "\u0678\u0668\u066f\u00a3\u0669\u0614\u06c0n\u0625\u06ce\u063f\u062b\u00c4\u0633\u06f4\u064d\u00ff\u00d8\u00b9cv\u00ee'\u00a1\u009f\t\u0609\u0641\u0644\u06a7\u06fa\u00ff\u0622\u069a\u065f\u067e;n*bb\u00a2*\u00d0o\u00a7`c\u0082\u008d",
         "\u0405.\u0423\u04df\u043d\u043f\u0487]\u043e\u2096\u0441\u04da\u00b5T\u00f3\u00f3\\\u00cbg\u00d62\u0000\u00efJ\u0088\u00879M\u00ce\u044c\u04cd\u046a\u04bb\u0476\u04ff\u0450\u00a2X\u0019\u00a4\u0004z\u00e6\u00cb\u00f6\u00c4S\u000f\u00e4\u0000",
         "\u044fd\u0461\u0496\u041d\u0467\u04c5\u0417\u00e5\u045c\u04da\u041aq\u04fa\u043a\u0420\u0431\u0496\u0426\u04c1\u04be'\u00f0\u00a1g\u0016Y.\u0084\u001bJ\u00ca\u0003,\u00ae\u00adh\\\u049e\u008f\u0485\u04eb\u0454\u04ba\u0478\u04e2\u0421\u00b9\u00cezvh k\u0080G\u00ade\"\"\u00a5",
         "\u0572\u05dd\u057c\u05c7\u058a\u00b7\u059d\u0534\u054f\u0556\u05db]\u00e2\u00ee%\u00ff\u0011\u0013\u008d\u00bck>'\u00b2*~\u00f8&\u051c\u0502\u05be\u0516\u0531\u0017\u0545\u051d\u0533\u05d4)\u055e\u05dd?\u0091\u00aa\u009dr](//Xh\u009c\u0083r",
         "\u0097b\u009coD%k\u00d0\u0000UA\u00da\u00c1\u00ebnf\u009d`&\u00a0R\u00fd\u00d0\u00f9b~\u00ce&\u00a5\u00bf\u0089Gy\u00a9\u00a5\u00d8\u00c4\u00b9V3\b#\\_\u008f?\u00d5&\u0093\u0089\u00dd\u0016U\u00a4.\u00bexZ\u0098\u00c5\u00f2",
         "\u00c5Q\u00a3",
         "\u00dd'\u00c3\u00db-\"\u0093",
         "\u009as EkD\tApz\u00a7\u00fd\u00e8\u0080Xi)\u0098\u00c9\u00bc\u00e7MU\u00e3\u00df\u00b2\u00d3\u00eb\u00da\u00ce?\u00f9\u00aa\u0090r\u00fc(\u001b/\u00dehL\u0083s\u00d738,9OU\u00de\\\u00a7P",
         "\u06c2\u06ba\u0638\u00f9\u0683\u065f\u069d\u0007\u069a\u0687\u0650\u06f1\u00e6*\u0099<\u00112\u00ce\u00e9\u0007\u00e7I\u00b6\\\u0018\u00a3\u00be\u009d\u062d\u06d6\u06be\u06f7\u0007_\u00adD\u0092f4H\u00ac\u00b4\u0018\u0001\u008d\u00c1",
         "[\u00fc\u0005$'\u00db\r",
         "\u0090\u009e|\u00f0X\u00d6\u00e8\u00aep\u009aO#\u0000\u00d1J\u0088\u01e7<<\u00e3\u001d9\u00da\u0005\u00eeLrW\u0094C\u00d8\u001d\u00d5\u008b\u0007\u0098H\u0017Q\u00a9\u01e7\u00dd?\u00bc\b\u00da\u00ae|;\u00e9\u00e3\u0017\u00c1o\u00afc",
         "\u0096\u00cb\u009b<e\u00ea\u00db\u00165.\u0087\u0002\u0019\u00dco\u0004\u00a8.P#\"\u0085",
         "(\u00f2a3\u00c1\u00b4\u00e0\u00cdTR\u0002\u0006\u0019\b\u009aWH\u00b5\u00a9\u00caQ?o\u009e\u00cff\u0015c|\u00b6&\u009c\u00b1]\u001e\u0016*d\u0000\u0015&\u008d\u00b4\u00f4\\\u00b6\u0097r\u00bf\u00e1\u00d0\u00d2|\u00de\u00a5f9[\u00a9\u008a",
         "\u00d5\u0017\u00c2\u00a3\u00da\u009d'\u00c8",
         ".\u00de\b\u00b2L\u00c7\u00a6\u0091\u00f2\u00de\u0015\u0014I\u0007\u0002b\u00b7KV/\u00b2\u00a4\u00d4}\u00e6\u00d4\u00e1*t\u0004\u0004w\u00f5\u0019\u0083\u00fa5M\u008f!|\u0013f\u0012\u0081\u00ed\u0017S\u0084\u00ee\u00ba`\u00da\u009b\u00d5\u0092",
         "\u009e\u00cc\u00aa\u00bb\u00e0\u009b\u00b3\u00ad",
         "\u04e7R\u047f\u0450\u04b6\u04ce\u04f6c\u0418\u0408\u04e5\u0472\u0470\u0450\u04cb\u0432\u00c5\u040d\u04a2\u0444\u049d\u0426\u00a5\r\u00f2\u00d9\u001f\u00b9\nK:T\u04a4\u0495\u04bd\u04d4\u047e\u04db\u04c1\u00e0\u0430\u0408\u04e5\u0403\u0487\u04e8\u046e@\u009fE\\\u008fe\u0097(\u00d8\u00b8\u0096\u0080\\\u00f1",
         "\u040f\u00e0\u0469\u0406\u041c\u0475\u04e5\u0455\u00e1\u0414\u045a\u0413a\u04da\u0442\u0407\u0470S)/\\\u00c7>\u0014h\\\u00d7\"\u00b01\u00d8\u000e\u00a6(\u0447\u0001\u04be\u043a\u0433\u0480\u0494\u04a5\u04bcQ}g\u0000\u00cb\u00ee\u001fY\u00c9\u0096\u00b4E\u0018I",
         "\u001fj\u00a8\u0006[,JB",
         "\u0098\u0010i@o\u00cb\u00b4S;\u0094",
         ";\u001fm\u00b2\u00f9\u00f9\u0002\u00a1\u0001\u00af\u009d\u009f&\u0013#P\u008d\u0099\u00f4J\u00bc\u00fc{0\u00b1\u00dc\u009f\u00d1\u0086\u00f4\u00f8#\u00f6\u00c1\u0093\u00d5^`\u00da@\u00c4M!\u00e2-\u00bbK\u009e\u009f\u0091Q\u00f5g\u0011\u00cb\u00d7\u001f\u0006\u00c9}\u00b48\u0018\u00e6\u00ea\u00e3J",
         "\u00c3\u00ce5\u0098!\u00ae",
         "a\u0080|V\u00eb\u0003,2,\u00f4\u0099\u00a1vM\u00ec\u001cq,\u00f0_\u00b7\u00a1\u0083\u00faX\u00e2\u00a3\u00aeT\u0098%4J\u00e0\u00cd6\u0004K\u0017\u00e7\u0018[^\u00a9\u0081\u000b\u00fa\u0013h\u0094qI",
         "\u065e\u0695\u06ab\u001c\u06f1\u06e3\u06d3\u0090\u065f\u0673\u0670\u06b2\u065fa\u00ffi\u0086\u000fe\r\u0003\u007f\u00baF\u001d\u00bdm\u009f\u0010\u001a\u06f8\u0625\u067a\u0687.\u0091\u0088\u009d6]\u00a0/>XJ\u009c\u00c7r",
         "\u626c\u52d3\u52a4\u750b\u00ed!\u00f0\u008b9\u009fAw\u0002S\u00cd\u00fd7_\u781b\u5780\u4e57\u0096\u00c7\u0097\u0081\u00d0\u0085\u00f6\u001f\u00009\u00a9m@c \u00d1\u00ec",
         "\u00aaX4\u00e8\u00d2 A\u0014\u0080\u00019m\u00bc\u009d\u00f8<W(\u007f\u00df\u0016\u00be\u00bb\u00f5\u00c2R\u00f7\u0094$;\u00ce\u0012\u0017j_\u00a4^\u00c2!\u001e\u0000\u0093d\u00da\u00c46\t\u008d+V\u00edf\u00a1ay\u00e4\u0006\u00d1o\u001d\u0003\u00c5\u00e4\u0092!\u00df\u00b3u\u0097",
         "1s,?\u00d1H\u0007\u0092\u00b0z\u00cc\u00fd\u00dc\u00c6\u00b9m\u00db\u0002\u00a5\u009a\u001d\u0019\u00d6\u00ed\u00f2\u0000\u00b7\u00a6\u00baO\\\u00cf[\u00df\u0002\u00b0\u009a\u00f9\u001e\u0090\u00e4\u00e7\u00fa\u0000u\u00bd# \u00ea\u00e5\u00b4\u00e7\u009f7",
         "\u00b6\u00acy\u00b2\u00c10\u00bc,*\b\u00d2\u008f\u00baK\u0012\rj\u0084\u00ed\u00e3\u009d\u00ba{\u00e5)\u00c4d\u001ae?\u00d7\u00daJ\u0013\b\u00e8\u00a3n\u00b7b\u0098\u00db\u00e9",
         "t\u00bb\u00c7\u00b4\u00b2\u00dd\u0090\u0094\u00a0\u00d7m\u00d8\u0018\u00f7\u00ac O\u00a2\u00ac\u00c0\u00bd\u009b\u00059\u00d5\u00e9\u0092\u0080\u00bb\u00a9\u0162A?\u0125b\u009d\u00ac\f\u00d4\u01016\u00ded!\u00f8+F\u00f6!\u008fi^\n%' \u00ce\u00b9T\u00a0\u0004\u00f5",
         "m%\u00a7\u00f5\u00a0\u0011)\u00bem\u0018;\u00ea\u0091\u000f\u00d5+S\",<\u00c4\u0005q\u00dcU\u00a6\u001a\u009c\u0002\u0011\u00a9^\u0013\u00a2.\u00cf\u00ce\u00df\t\u00ddH\u00f0\u00d3\u00f17\u0091\u00c1\u00dc^\u001f\u00e1^\u00b1\\\u00b8j",
         "\u00f1\u00868\u000b",
         "0\u013f\u00da\u01b6x\u008f\u00c9\u0095\u008a\u00f8\r\u00cf\u009f\u0087\u00bc\u0086\u01e0\u00e3{\u0095\u00d4\u00f7\u00e3\u00dc\u00c9w\u00960\b\u00afK\u0080\u00a78I\u00ee\u0081\u0098%.\u00ef\u00d6\u0010y\u0185\u0000xM\u00a0\u008e\u00fa\u00b7\u00db\u00dc\u00c6\u0016OL",
         "\u00bbl\r\u00cc\u00ff51\u0016\u00bb",
         "\u0092\u00df\u00e9\u00b1\u01fb\u00aem\u0082\u00ef \u0014\u00be\u00c8\u008b\u01b7\\6\u00ef\\\u00b8\u00f25\u00ebJ\u00d2\u0097\u0080[Z\u001e\u0085\u00eb\r\u0094\u0017[aB\ns\f\u00c1\u00a6\u00d6\u00b2^|v\u0002Y\u00ce\u00ca",
         "\u0446R\u0440\u0450\u0439\u04bf\u0441\u040cu\u043f\u04c8\u04763\u0408\u0402\u04e7\u0433\u0430\u0478\u04a0\u043e\u00a7\u04a6\u04e0\u047a\n\u0086\u0007\u00a8\u00a1\u0097\u00dd\u008e\u00c0\u00ec\u04fb\u0482\u0456\u0436\u0403\u0487\u046ek\u04b3i\u0420\u0437\u04e0\u0421\u04ee\u0491\u04f3\u00d7\u0094\u00b7=\u00d1I\\\u00ad\u00a1\b\u00b9\u0096\u00b93",
         "\t/X\u00c7\u00be\u0014x\\",
         "\u00ea\u000b<\u0082\u00d3ma\u00bd\u00844\u00be\u00c3\u00b5X\u001f\u00a5\u00c6c\u00fa\u00b6\u00ad\u0097\u00b9\u001bp%v\u00e5LU\u00f5\u00d1\u0083\u008a8\u0010\u0085\u00e3\u00d7\u001a\u00bf`\u00a1\u00e6r\u00f8\u001e{kkM \u0006#.\u0002Aj\u0095\u00c0%\u0096E",
         "\u00bfn\u008d\u008c\u00ef=3\u0017\u00fb",
         "\u00b1\u0109\u00ea\u0170~W\t\u008e\u0098\u0087\u0017\u00a9\u00bb\u0099\u00f5\u0093\u00d0\u01742\u00e9\u00af\u008d\u00be\u00a14\u00f3\u00eb\u00ed;\u00c5&:-;\u00deZk\u0003,\u00ean{\u00ed1<\u010a\u00a8\u00123k+\u00c2B\u00b6.R\u00ef\u00f7pi\u0080\u00cc",
         "\u0018\u00fa\u00b2\u00e5\u008c\u00d5\u00dd%\u00fe\u0002\u008f\u00aanBwT\u0098\u00c0z\u00cc\u00edw\u00f1\u0016/\u00aff\u00be\u00efrT\u00e8\u0096\u00b0\u0099\u0097\u00df\u00d1v",
         "[{\u00c0\u00d5\u00d2\u00c9>\u00f0\u0096L{;sZ&t\u0005\u00b1\u00e6N\u009dKZ\u00150\u009f\u00b6\u00bb\u0097\u00fd\u001b\u00d0\u0004~\u00a0\u0082\u00bbw\u0099\u0088\u00b7;K\u00ea\u00fe\u00d3%\u00dd\u00f9yu\u0011dP\u00bb\u00fc\u000bD",
         "1\u00d4STB7",
         "2\\\u00fd\u00c1\u0179\u00a0=C\u00e5\u0018U\u00b0\u00e0\u0110\u00db\u0016\u00b3X3rD\u00fbd\u00d0R\u00c0\u00e3R\t\u0084\t-\u00c8\u0013\u00d0\u00e13\u001a]\u000e\u0004\u00e6n\u00baI}\u0094\"\u0005\u00ca",
         "v\u0002\u00c6o\u00d5\u00a8\u00bd=\u00b9\tv\u00d8fC\u00e4\u00a0.Q\u00bc\b\"\u00ed\u00ebc\u00a7\u00c5\u00be\u00cd\u0019\u0091\u009e\u00dbe>*\u00e1\u00c6W\u0095E\u0095F\u00d4L\u00b04\u009b\u0011\u00fd\u00c2\u0011\u0019\u00ce\u008f!K\\\u001ac",
         "\u00a1\u00bfP\u009ad\u0003\u00f5\u00ea\u00e8FBh4i\u00e0he/\u0019\t\u008c\u00ffKV#\u00bf\u00aa\u00df\u00e8\u0012\u00bb\u0007\u00ee\u00c6\u00f2\u00a8\u001b\u00dfK\u00e7\u00cd\u00b1\u0016\u0011,D\u0001\u00a2\u009d\u00d9$\u00b5",
         ";\u00eb\u00a3M\"j\u001dg\u000eo(",
         "\u059f\u0586\u0581\u05c7\u0098\u0596\u05ec\u05c4\u05d7\u0506mY\u00e8R?\u00ff\u000bP\u00bf\u00d0^P\u00be\u00c4\u00ff%\u0016\u05a2\u0533\u05c9\u05dc\u057a\u00d4\u0524\u00d3\u00aa\u00d5rT(\u000e/|h\u0018\u0083\u00e2",
         "q\u0096\u00e3\u00bb1\u00e6\t\u00b5\u0007G\u00a5\u0099\u0098\u00a7$Z\u0091\u00ebw\u0004\u00cc5u\tp\u00fb\u00a75\u0081h\u0018\u00b0\u00ea\u00a5\u000b\u00d9.o\u01cb\u00f8}9\u0019j\u008cj\u007f+kO\u00d0d\u008d\u0002P",
         "\u00a80\u00b7 uo\u00e3B[\u00a6\rP\u008b\u00b7\u00fca\u0011\u00cc\u0089\u00d4q\u00fe\u00e4\u0098\u00b0<\u0014\u00c6{p7&.\u00f1\u00838,\u00ee\u00c2\u009b 2\u0086\u00af\u00ac\u008e\u00a8A]\u00d4)\u00d9O\u001dG\u00e2\u0005\u00f9e\u00b9K\u00d2\u0081",
         "\u00a1\u00afA;\u0000\u00da",
         "\u00c7\u00bf5\u009e\u00ebBR!l\u00c7\u00d9\u01a6!\u00d0\u00ec\u00ba\u00d8.9p\u00cb\u00a1\u00a7\u00ee]\u0097\u00de<\u00f3:\u0097\u00f4\u00a4\u00f3\u00c53\u0017A\fN\u0005\u00e3\u001d\u00f14\u00b0f\u00ac\u0098\u019b\u0006w\u00e7",
         "\u00df\u00e0Hq\u00a6f7_\u00ca\u00bc4\u00ea\u00c3$Z1\u00a7\u0089*\u00eb\u00e38\u00e8/\u009eW\u0099\u009f\u00fd\u00db\u0002\u0092\u00eb\u0013O\u00c2l2m\u00f9\u00ec\u01bf1\t\u0084\u00db\u00e4t\u00c5\u001dQ\u00f2g\u00f1\u00cb\u00d0\u001f\u009e\u00c9n\u00b4Z\u0018",
         "\u000f\u0014\u00eb\u00d3)\u00d5\u0018&P\u000b\u00e4\u0088jC\u00aa\u00a7\u00bc\u0016\u00d1\u00ba{\u00d5\u0086\u00c6\u00ab\u00e5\u00c5\u00ef\u00f9\u0007\u00de\u009c\u00f4\u00fa\u00d2\u00c4Q\u00be\u00fa\u00f16u\u001cA\u00ce\u0087\u00fe\u0005\u00b9\\\u001d6.QK\u00cb\u0080F\u0007",
         "B\u0081\u00f3z\u01b8\u00d7\u0005\u00ad\u00e2\u00c5\u00b5\b\u00e0\u0010L\u00e5\u001c\u016e\u0015\u00958\u00f4\u007f\u00dfm\u0012\u00d19\u0007\u0097\u00a8\u00b3\u009f\u019b\u00d5\u0095s1G\u0000\u00d3M\u00d5\u008eT\u00b7\u000e\u00dc|\u0016\u0018L\u00e2",
         "\u045c\u00f8\u0408\u0405\u0458\u0464\u042b6\u04ab\u04df\u049c\u0428\u0494\u0457\u008d\u00e5\u00f4\u00c5\u00bc\r{\u000e\u00b1\u001b\u009f)\u0086\u00eb\u00f8\u00c0\u00f6\u04fd\u04caN\u045b\u04d3\u04e6\u04bd\u0438\u0470\u048f\u04c9\u04ea\u00e0\u00b7QY\r\u00c5\u00c7<\u00d2:\u00d7\u00d0t\u00fb",
         "\u00ae\u00e0\u00bb?\u00a0/\u00f7\u0091\u0093}3\u00df\u008fK\u00ba}\u00b0\u00ec\u00ba\u0019\u00be\u00b9\u0092Np|\u00e2 \u0082\u00de\u00f9\u0091J\u00fca\"\u00c5\u00e0\u00bc\u00de\u00d2\u0086a\u00d4\u00f8\u00be\u00de\u00fe\u0096p\u00f5\u00e0\u00d8\u00981\u00ae\u00abB\u00fb",
         "R}\u008e\u009f\u00870\u00a9,\u0098\u0006\u00fa",
         "\u0085)\u00bat\u0003!]\u00ba\u00ea\u00cc\u00e0\u00f6\u0089\u009b\u00d6A3\u00bb#\u000eFt$!Z\u00fe\u00e2\u0095)|\r2H\u00e3D\u0091\u00a4\u00e8\u0085Q/o\\\u00a6\u00823\u00bb\u008f$\u00b3&\u00b1\u0089\u0099\u0016\u00dd\u00a4?\u00beZZ\u00dc\u00c5z",
         "\u00e3\u019a\u00a0\u01027\u0019 G\u00b7\u00a6\u00a2\u0097\u015b\u007f\f\u0006:\u0085>\u0092r\u00be\u00e1\t\u00e6\u0088\u0096d\u001c\u00a4>}q\u00f1\u00af\u0112\u00da\u0011}\u000b\u00e2\u00ce{7\tb\u000b\u00f1\u00ec\u00a9\u0013",
         "\u00a4+\u009cJ\u009e\f\u00d4\u00a9\u0094\u009b\u00d3\u008a\u00d2\tr\u00e9\u00fcx\u00e6-iI\u0082\u00f7\u008aW\u001b\u009f\u00ad\u00db\b\u0092\u00be\u001fc\u0087\u00f2\u00b1\u00c4\u00df\u00ef\u00ad\u00be\u00ef\u00eewQ\u00a5\u00fc\u0016Q\u008f\u0085\u00d6^\u00bcO\u00bdT:\u001d\u00c9C\u008a)\u0016\u009f\u008a\u0018\u00d9_&",
         "\u0084\u008a\u009a\u0000\u0007\u00af\u00ddn\u00eb\u00e5\u00a7\u000e\u00b1\u00b8\u0014\u00a2n\u00fb\u0013\u00a5\u00cb\u00fe\f\u0011\u00a9\u009f\u00dcU\u00d71\u00f1\u0000\u00ee&\u00b4\u008fL\u001e\u00c4l\u00bfc\u0091\u00e8\u0018\u00a0\u008e\u0083_\u0091",
         "\u620c\u52e9\u759aD\u0013\u00c5\u00cd\u009fW\u0095n\u0098p\u009e\u0099]\u00d3\u5461\u4ed8o6\u00a8\u00bf7B\n\u00e7\u009f&\u4e0b\u00c0uR\u00db\u0084S-\u0082",
         "\b\u00a9{w--\u00fc\u008f2\u000f"
      };
      e = var0;
      String[] var1 = new String[70];
      f = var1;
      long[] var2 = new long[]{
         -3346066896249176437L,
         5966072276760848791L,
         -3373529638956429163L,
         4080351890692838591L,
         1697841372375383696L,
         415143147831280775L,
         3520717662380613275L,
         5139341331574650890L,
         8926631525206441073L,
         -3318481438335048741L,
         -4011333403092860665L,
         -1008151756702018554L,
         -5188487444975903095L,
         -5974113549764159710L,
         -8662862970617092568L,
         -4284496885452495999L,
         6981706362537599429L,
         2118155827729658531L,
         -3174649363673001112L,
         3372406506968004532L,
         -5408579650458762297L,
         1968665097882662926L,
         -1270385149409989613L,
         2000180498099366748L,
         -6672149333433011741L,
         1021150601364255394L,
         -6257406118360134283L,
         -8241099829615258977L,
         -2430535731984828928L,
         -8367967040273957646L,
         -429283883009157069L,
         6475056791155640727L,
         -3816317761150074569L,
         -3635771879128391609L,
         973500063606155224L,
         7537557393938447991L,
         -6904811364182254359L,
         -2878687416530651326L,
         290009646558655484L,
         1197031175601493277L,
         -2535933422933346071L,
         1549497212623913473L,
         5664785499610045108L,
         -140351580505305102L,
         5367462204633313519L,
         -2959418879280227126L,
         1033836336599354708L,
         -1943228279664509239L,
         -2905142296503104487L,
         -2905659442619113844L,
         -926892128092269357L,
         1133984197271670322L,
         2485992703729482619L,
         1341590124456678822L,
         -8315258065046628893L,
         793391668806221394L,
         740636528475290857L,
         4033873162574909009L,
         6791178405825471283L,
         -763215017547173171L,
         4653235243993878779L,
         -2650758329193916979L,
         3134681034002574393L,
         1863619209231435356L,
         -5274763010948990790L,
         -6219971994786880924L,
         -7838785284459215033L,
         -9111196467892591286L,
         9169198940752804785L,
         -8195298675170686110L,
         -4989323427717067602L,
         -4957061776844392824L,
         -916910351607576194L,
         4094323357940951746L,
         -8443757030558302547L,
         4991724713275330379L,
         1896597934136833619L,
         9031281948773554653L,
         6107130633728373713L,
         -5926627385203462935L,
         -76267570104852783L,
         -6088778095667440654L,
         -6340911634322722928L,
         5408653491198157039L,
         -250245342182762233L,
         2066399427165545484L,
         -6934127696153966923L,
         -5783328904615758605L,
         6068823605555378950L,
         -5214942627494027061L,
         -6017680383886171704L,
         6337994384211278248L,
         -8019309739302433035L,
         -3976904886650713092L,
         4284716173129297444L,
         6283655189874412860L,
         8125326966452185240L,
         3280644545791983530L,
         -375127267060484268L,
         -7045764809825340207L,
         -8571712206450344941L,
         -7508993485176628858L,
         -4093389063790270519L,
         -7885424684511241124L,
         7513737010862000063L,
         -7352002610195650940L,
         -8419694197761110755L,
         -8445279780139168720L,
         -6675844956719097349L,
         3538955248362101814L,
         1706295606762260996L,
         4886839352592498505L,
         -5196100298913444778L,
         7469029556873102769L,
         -4110665378917804284L,
         6679683313891363559L,
         -261004226143450047L,
         -983267717443554430L,
         2200719449182213895L,
         8141250655116274613L,
         5338755439223172236L,
         -1927407652592401942L,
         3444724588164576376L,
         6296666395405127128L,
         4247421078840723891L,
         5572957418041228013L,
         3294047918865808130L,
         4547262552734712937L,
         2847434571798528135L,
         2427074996111771990L,
         -1485955011622636212L,
         2001301139723142718L,
         6649454359564209033L,
         306283743685250517L,
         4866534409769563226L,
         -4405619831384743399L,
         4117207798499849045L,
         -7962599609770128039L,
         9162278117526763300L,
         -572398249395733175L,
         1270518600822092527L,
         -6806093504160541693L,
         -8065924560099514046L,
         5096475365428751320L,
         -7873492913196157113L,
         -8044058693118316933L,
         -878010765669357396L,
         1684928204759683093L,
         -3862834237200683222L,
         -8473372916440020218L,
         -1395387193683100960L,
         -6048944872532156962L,
         7457856063011585167L,
         7767155280110465823L,
         5824816253400910402L,
         -1007089477378103342L,
         -7004907100172859546L,
         -7040225084794200706L,
         -4069545154039237268L,
         3753038977942997448L,
         -1340025358711174048L,
         9087644957337510126L,
         -5544490672381058882L,
         -1292910248672030335L,
         -8939665717804330123L,
         -8379944455388812855L,
         3626019940171051088L,
         4261836083046218568L,
         4562063404341791585L,
         4711948296967144144L
      };
      g = var2;
      Integer[] var3 = new Integer[170];
      h = var3;
      long[] var4 = new long[]{
         5167169364691822227L,
         2581533444234944163L,
         4759706368430078516L,
         2476323886501536275L,
         3587937349600931522L,
         7899601535516366969L,
         221691348737634541L,
         2241420007972385098L,
         2523759514086500818L,
         -4193028596731624462L,
         3471982164353467945L,
         4228927170716931917L,
         2014387976204845551L,
         1244345529707676186L,
         8047308478926543114L,
         4287984348704470922L,
         8541062196959832819L,
         2000673991737056712L,
         5306799642246150560L,
         1831710207250930353L,
         9012440334366604554L,
         2768856311695504654L,
         2261297833103522951L,
         4557594262201087055L,
         3291070695203450141L
      };
      i = var4;
      Long[] var5 = new Long[25];
      j = var5;
      Object[] var6 = new Object[]{
         "\u0010}:j4 \u0010}-68/\n6-(8:\rG}ui",
         ";w\u0007S\u001d\u00150x\u0016\u001ca\f?x\u0010P_\u001c",
         void.class,
         "E\u000f\u0013\u0018ZGK\u0006T\u0010]\\\u0006\u0007\u0019Qro\u001f\"\\\u0002tzL\r\u000b\u001eZ_e\rQ4Y|k\u0001\u000f\"rMe\u001cr\u0019bcQ\u000b\u0004\u0014Tiy\fRGdOy$w\u001d@FR0r#gNp^I\u0011aoR\u0018\u000e\u0006DEYZm\u001egkjYl3q\u0011M\"w=\u0007\u001dQSS\u0002pb\u001b%r>G",
         "\b^\u000b\u0018Ts\u0003Q\u001aW)k\u0010V\u0013\u001e",
         int.class,
         "\u0004\u001alPo^\u000f\u0015}\u001f\u0002Z\u000f\tIT0G\u000b\u0015yT",
         "|\u0004.\fTF|\u00049PXIfO9NX\\a>h\u0010\r\u0017",
         "\u0011NuH\\H\u0011Nb\u0014PG\u000b\u0005b\nPR\ft4T\u0004\u0011",
         "Il-,lxBc<c\u0000{La>,,",
         boolean.class,
         "T\u001b&4\u0010zZ\u0012a<\u0017a\u0017\u0013,}\u0001^i*Z?\u0017chFmm\u001ao\u0001\u0012|\t\n[S\u001bE\n+daHy\u0000=Ox\u0007ek\u001a~S\bDh*`t0M\u000b\f,c.0\b@~s\u0012]\u000e\u0012CRN_\u001d\u0001P]K0-\u0015rZMF0\u0015Ql\u000bG*\u0000'Z8F3\u0000yO9|\u0018\u001b",
         "L@koMjL@|3AeV\u000b|-ApQz-r\u0013;",
         "\u0015 7l8O\u001b)pd?TV(=%>dN\u000b+w\u0001I7wIf\u001au\u0002(zN\"v\u001c'C1\u0014\u0018\u001a\u0003L2\u0000t@\u0015^`:M\u0002,QX\u0015k64V4\u0015k6?.e5\u0017Iw[TiD4\u0001v`+w>\fu8!\u0011\u00020se\u0003o4?[W%H5\",[\u0015tA6Jt\u0007",
         "\u0016h\n\u0010\u001f\u0001\u001dg\u001b_u\u0002\tk\u0010\u0014",
         double.class,
         "%x>{X\u0005;p$4$\u0011!}'w",
         "\fT\u0001[q%\u0002]FSv>O\\\u000b\u0012R\u0012,v}rL\u0007\u0000xKa,=\u0017eZlB9U`Ja \u001b5VeAS?\u0003AX\u0007@<\u0002BXo*\t\t\u0003ipn\u000b\u0007Ihwk, F\u0019\u0000Z\b8x[D+r\u0015{v_y\u0003*dzrZ\u0005%hnXM +UXc.\t%\u0003\u001dFV",
         long.class,
         "\u001a@l-0l\u0014I+%7wYHfd.2?`,/\u000fd\u0011|\u0016\u0002hj\u000fL\u0018#\u0012S\u0019r{\u0007110L\u000b\bab'm\tx5U0F\u000b75o\rH\u0014\t\u0016n\u0005\u001d3r::%].\u001a?P\u000fD!\u000ejk@\u001c\u0013\"\tk0t#\u0016#u>}:\t;S<o.:\u001aA\u0001mp8>",
         "(\u00042h;\u000f&\ru`<\u0014k\f8!b7\u000b;h_a\u0001\u0000\u000b%raYwStn\u001e\u001a/\u0011HK\u0004\u000fv$TB\u001a\u00107\u0006oK!\t<,Pf;-\u001f\u0011wp\b\u000e}\t,vf\b\u0001\r.T3515Z1\u0013\u000b\n\u0002xu\u0014R\u001f2D@\n0\f9%C\u001b+\nY*b#\u0018(\u000e{L6",
         "ybuI$\u0012rmd\u0006E\u001cyf`\\",
         "AZ1{B7OSvsE,\u0002R;2D/TH'&\u0019\u0002Gwlxn(TSin\u001f*X\u0007|Ue\u0017V~Z__\u001dOSyoR:n]G!BiOPp|H6]\u000frSii\u001eR^zo6\u001dTY\"`9|QjeY/cw]T@\u0012Mj/b\u0019\u0010\u001d\u0006msQ\u000fTEtZX",
         "\u0013\u0007qr.q\u001d\u000e6z)jP\u000f{;\u0002]\t':s\f(1\u000f\u001a,+Y\u0011\u0006\u000ey\t&H%;t>O\fU(krp\u001c\u00117I\u000e[0\u00049X\u0005Q<U*u\u0005Q&&8u&M\r\u0003\u000bX\u0006I;\u00156'\nW/\u00004^\r)L\u00057IqG\n2\u0015s xJ7hR\u000b{*[\u001aR\u0006",
         "[S-o_xP\\< 8zEW<k\u0003",
         "kkP\u001f;Xeb\u0017\u0017<C(cZV!XQo\t\u00171\u000f7f\b%\u0004\u0000h^*\u0006'vD>\u001a\u000b%{>|\r\u0004>RoFO\u0002;\u0004JL)\u0010\u001bY77\u0018Ac}o}.3\u0005[Uw$\u0001\"ehl3\u0015?V_?MJ\n\u00000@8C\n\u0006_\u007f+>(EnC\u000b\u0006'c2lL\u0014j",
         "K\u0015\u001fl^mK\u0015\b0RbQ^\b.RwV/Yw\n2",
         "*iED\u0019.*iR\u0018\u0015!0\"R\u0006\u001547S\u0007Y@",
         "Z.\u001f\\6zZ.\b\u0000:u@e\b\u001e:`G\u0014YGm\"",
         "T~\u0014BPtZwSJWo\u0017v\u001e\u000ba-PlKxnCW(Yc\bAh)BDc(`S\by\rBn+~_qTU/PANL~IL]_MUSOgoY\u0000U\u000eFon{M\nev/U|KhV)ch\tIAT\u000bh\tZA|@/v^USKTQx\u007fs\buvKt",
         "VZW\u0018V\u0014VZ@DZ\u001bL\u0011@ZZ\u000eK`\u0014\u0002\rD",
         "\u001c\u001eeJ)D\u0002\u0016\u007f\u0005aD\u0018\u001cgBh_X*}JuH9\u000fvYfE\u0019\r",
         "V*y\u0005,3X#>\r+(\u0015\"sL|dh\u001a4=4iq\u001e\"/\u000f7\b\"#\\'3}\u0006&\u001f\u0015,h.f*\u00176X\u0004?\u001b\u0013&p\u000b\u0000&3-y\u001ba\n)\u0019s,2?\u0000\u001a_\bc)))O%?\u001a58W\u001e\u001d:\u00005K!-\u0007}\u001b\u000f\u001c\u0005=\u0017ks<o=\u001c\u001f\f$ \u001b\t",
         "\u001a\u001cU$-\u000e\u0015\u0005WkG\u001f\u0013\u0014N$o<\u001f\u000fN$w",
         "dqq3]gyd)\u0011\u001cjab",
         "!0\u0006)Q\u0010!0\u0011u]\u001f;{\u0011k]\n<\n@2\u0004J",
         "'6;)7u)?|!0nd>1`\u0019)\u001ajz\b\u0018_0\"{37R\u001a\u0015a)\u001bis0Sr<us7z\u000b.C-4d\u00149@{%r\u00026Y3$X}5y\b\u0010's\u0014.\u001e\u0001Ev\u0019@|\u0014F#\u0016~\u000e\u001b`/:q\u0006\u0005!p\u0018m\u001b6$p1l~4L\u0016\u001d-%+R*.>'w1\u0010\u0016C)\t *\nt#;~%6s?\u0015L\u00153^8\u0007sp;ox\u0017V\u0015*^$#t4)[\t4X5ms>&Ot++=0O}\tw\u0007\u0010L\u000enI>d`-\tx/\u001cF=\u000fB\u001b\u0001x\n=q\u0010 X+\u000fn\u00195c7i-\u0004\u0011|\t",
         "MwT,/\u0000MwCp#\u000fW<Cn#\u001aPM\u00115{P",
         "CO.\fhnCO9PdaY\u00049Ndt^uk\u0015<5",
         "G\u0017jN?\u0001G\u0017}\u00123\u000e]\\}\f3\u001bZ-'SaY",
         "A\u0013`U,RO\u001a']+I\u0002\u001bj\u001c\u0004m\u001fG\f~-_~N\u0000}u^B!7P+\u000eYO:t\u0012^`\u001a,j!Q\u0019\u001e\u0005\u000e?sB\u001a*@qio\u0019,Jp\u000bg\u00196\\+Vd;\u0000j+H\u0014C?_\u000f\bO=yhp\r]%yr\u0006M\u00147!y\u0017Nt\u0002#{ \t\u001b\u001avn\u001d",
         "nY/-&\u0002`Ph%!\u0019-Q%d\u001f9I\ro#x\u0017ISs\"} vFr9>\u001caP3vv DiE\t\u001a<Q{E\t\u0007/1\u000e0\n\u0016<0_9x\u0019\u000ew]X-9)ji6\u0004~^FZwt\u0006Y:Rcy9T@\tD0\u000b77\bD\u0019\u001a8zvRr\u000695jy7\u001d",
         "#7/w[O#78+W@9|85WU>\rin\u0006\u0015i178EU\u0012`li\u0003",
         "C\u001f\u001a:\fYJ\u0011\u0019sOWU\u0004\u001fx\bT\u000e7\u0016y\u0004fR\u001f\u0011}\rS",
         "AVWB38O_\u0010J4#\u0002^]\u000b*\u0010vI\u0003A,\u001f\u001dT\u0013Yk1{j\u0013^\u0015o\u001f|\u0015i\n\u0015NV\u0017b\n.kt#UbdoE\u0014K\u0017\u0010\u0014\u0005\rw\u000b0f\u00018\u001a\"4~\u0002\n{b$nR/|\"#\u0014A\rf\u001f3Of\u001c]\u0013\u0002z\u0007\u0018a\u00182m]\fu\u0011\u0001\u001ez\u0003{b",
         "y\u00173,DYg\u001f)c#Xv\u0004$9\u0005^",
         "\u007f8!l 3a0;#M)y52nz/z7",
         "H\u0004bk~'V\fx$\u0005\u0007k!",
         "=;c\u001a\u000bR=;tF\u0007]'ptX\u0007H \u0001%\u0003V\b",
         "~sKB7w`{Q\rUkgf",
         "\u001a^`\"K\u001e\u0004Vzm\u0006\u0004\u001e\\c1\u0017\u000e\u001eK8\u0017\f\u0006\u0015jx*\u0011",
         ">.%~\u000b\\>.2\"\u0007S$e2<\u0007F#\u0014fhT\r",
         "!\u0006DG\u0011.!\u0006S\u001b\u001d!;MS\u0005\u001d4<<\u0006]L",
         "\u0010O\u001d7}M\u0010O\nkqB\n\u0004\nuqW\ru^-&",
         "]\u0016#\u0018\u000e|S\u001fd\u0010\tg\u001e\u001e)Q>%iJN2Q%R'<7Q V\u001eG\u0010\n~x }\u0019-Y{\u0012b\u001d^K\\\u0014lA-^\u0000\u0002G:\u0005\u007f@\u0001f#5X])}\u0001\bBy'y=\u0005rF9\\'\u001dpA\u0004H&\u000eCS'E'1#ZGN R E0>\u000f\u001fQ\u0005GH\u000f&",
         "&\u0010}BqQ#\u00187X\u0010O0S6WwVP'\tTRrf\"\nx*\u0017E%3ON[E\u00133gOEv\u0013\u0010dn\u0016p5-oZzg\u001fwwhAs1#BlT^\u001f)_-PZ\u0003q\u001dm\u0010`'vyhgd\u0004viTQv\u0003)K~`X\u0016\u0011\u001cU{!@!]}Dm2\u001e&mRlG*_o\u0011~GL\u0019-X-\u0011qH,\u001bf\u007f",
         "moHx\u0017t~c\u001a~'/~b\u000b\u0000Iws`\r}\u001b-\"nw",
         "E\u0019CUe7@\u0011\tO\u0004)SZBRJ7\"9;Cv\u0001#)\tmbw\u00115,R>\u0013#0\u001enN \u0007\u001aLwUs&\r;CHr\u0001\u001f\u0018lT}\u0011\u0013M^4r\u001d\u00063{k\u000e1&0`8  2\u0002][0\u00120\rm<\u0011\u00143NNm\t<\u000b\u000bhz> *Nji28;\u001f18w\u0007\u0016BCiw\u0002Gr\nk.\r\u0014\u0011S>1\u0019v",
         "\u000b6\u00068R\u000e[n\u000bkkXXr!u\u0011VSaz2\u0004UGl\u0019kQJS\u000e",
         "\u0011N@\u0015\u0001S\u0014F\n\u000f`M\u0007\r\u0011\u0012$\u0010R^#5&LlE\n\u0000\tfo\u001eJ5.T\u0017[0#\u001d\u0016aK\u0013.\u000eRKJ:+!Hz|2\u0015!JA\u001d60\nmsd*\f\u000eEMZM\t\u0011m\u0017E6N\u0007\u0018dpML\t\u0016n\u0018N\u00131ho[\b\u0010[wM\\\f2,QR\u0010Oq\\\u0013SAA\u0003\r\u0013V\u0010qJ\u000fJYC\u0012\u0013ZUM!",
         "\u000b*\u00027'z\b4\u00016XE 66\u00179|\u000b-Z\u001ce.\u001a\u000e8\u0002gN=)\u0003==/Y\u000e\u00004)/=\u000e]&\u0011L\u0015\u00107{'N-\u0003\u000e-%s&p\rz\u0016z*)(<\u0014m=!:\u001a\u0000l;\u001eV\f\u001cr$q\u0005<*yX\r\u0000\u001b\bQ\nw6\u001d\u0018|.\t\u0017\u007f\u0018g\u0004\u0002'F3n\b2\u000b9`.\u000e/gzco\u0004~\u0015+cjUN",
         "C#Gi\u0004PE}Ght\n\u00175&[\f7fS\u0011r\u0016RJc5g\u001a\u001ew(&S$*i\u007f\u0002y\u0018\u0000YD\u001as)V{WCK\u0012Vv^\u0016v\u0005\u0006\u0006f\"T2\u0002Z)\u001bX\u001a\u0013zE9*J3Gp\u0003+\u00131A)\t}7%\u0006t\u0016&\t\u0010ue\u0004rJ#fw;T\u000e=w\"\u001c\u0017\f\u001eUu\u0004,\r\u0011Vwx",
         "NcYK?JD!\u0007\u0017_\u001d@ T\u00162/N9C\u001f_\u0018V0O\u001d2M\u001ec\u000fr",
         "a@PsL~>]Puq .\u000f6\t .P\u001e\f\u0015\u0017$b@\u0003)\u00108Lr3,=?^MV$\f\u007fNh35=#zJ\u001268\u000emf\u0013r\u00109\u007fqR4H:iq[\u0016\u0014\u0000Ir(q*9=^\u000b\u0016\u001b(Ex\u001b\u0010!\u001cXF,\"\u0012\u0017yf\r\u0010\r\u001el]\u0011vN\u0003HB/I\u0013 r\u0019\u000e4\u0018{2Dj*\f!iA\u0010rMz>#S&L98\\[4\u001e+\u0002",
         "!U\u0016s{p>\u0000_-\u0002%m\u001dbh\\{(QC-;}.VKrM\u0001;Rn`P$\u001dsM\\\\#\u0019[MN383@N@XyyOmo2z(uER[+y\f\u0015\u007fE\u0004\u0018rFT~\u0019(ken3\u0018\n\tNWx\u0007\"RSzd\r\u0019[d*z\u000e3Tutcy3`c\u0010c}=P]|s%#\r/",
         "U\n@S_dE\nZH-oR\u0000OM-)\u0004\u0003B\u0001_x\u0004\u0006\u00131\u0014z\u0002\u0007\u0018N\u001chP\u0015\"",
         "\u001e|>\tE'\fm47\u0018&\u0001ci[*wE;6\u000f}5M|u\u000eA&\u001fs\u000e\u000e\u0012v\u00019q\u0006\u0000$\u0013\u0003",
         "Y[,3\u0001\rN\u0016n6?\u000fT\t(cC\tRd,w\u0000\u0016\u0018Y?{R\u0010(",
         "\u0014\r\fG\u001cw\u0004\r\u0016\\ncRP\u0007e\u0015=#!\u000fk't5\u0003\u0013G^C\u001f\u00032u\u0014M\u0001\"\u0012A\naO1,|\u0014C\u0019B_\u001a/c#\u001b\fbU]&!\u0013AQW\u001a\u0001\u000eW!~CL*\u001f\u0011O\u0002\u0007\u0014e%IB'\u0016Z ~\u0010\u0016\u000bG D:?\"y\fHO\u00006\u0015\rt/&^%\u0005\u007f\u0012\u0000\u0002ZV?\u0014\u001dn\u0019U~\u001eL\u001cHU{O|Q\u0018\u001c7\u0010A\u0000\u0019_|~",
         "~\nP&h#z\u000f\u001d(\f,~\u001c|=h>~`Ljl1i\u001d\u001e0=?\u0013",
         "N{%Hv\u0010G>mT/}\u0012npwu>\u000e\u0004>\u0006\r!){=z8\u0013\u000e0\u0005M6D2'\u0013\t\f4M<>e\t@9\u007f6j/D\u0007\u001e\r\u0007&D\u000f-,v\t1\u0017xah\u000e\u0003,\u0005\fo\"\u0005.\u001e?m\u0004E\u0007\u0005\u001apx!K\u001e.Py\u0003M<\fr\"6\u0011%\u0005u\t</z;fIF\u0018 .U*\u001fM?:7uF\u000f\"lE$F\ns\\J1\rO$%Hr\u001fOB",
         "Q\u0014yj>ePJ-j\u0003g^QwboU\u000f\u0010(?2\u0002\bBuwaaQ\u0017jc\u0003;\\\u0010k?|3NBy\u0005",
         "$Hi29K}\u001dv&[Rr_o)0E\u001f\u001be+`M\"\u0017k+&(#I`{>\u0015/G`=[\u0013pEy\"8J%Zm@",
         "\u001b8\u0001\u001b\u0015\u001f\u0000y\f\n+^\f?&\u001aBZ\u0007CU]Y\u0014\u000f~\u0004\\\u001a_a\u007fQ\u0018K\u0015\u0013.Q\u001d\u001a%X,W\u001c\u0011ZP>\u0005\u000e+",
         "Ml\f\u001eu>L2X\u001eH<B)\u0002\u0016$\u000e\u0013h]JrYPjZ\u0000w+C3\u0012\u0014H",
         "utXT\u001e\tf-\u0010@!\u001av&\u001aL]\u001cpK\u001eX\u001e\u0003:v\rTL\u0005\n",
         "T\u0003L\\\t2P\u0006\u0001Rm7\u0015Ebn<9kTXr\u000b3Y\nWN\f/w8gK!(e\u0007\u0002C\u0010hu\"gR!4A\u0000FQ$\u0019V,G\u0015\f.D;\u0006ST-R;\u000fq\b\u0017r8|\u00166.\u0006\u0014_q\u0007?~2Ow=\u000bc\fxE\u000e\u0000B,Yw\u0011\tW\u0017E\u0011R\u0014s\b{.V=[\u001b\\M\u000fhD\u000f>RTl]\u0002TN\u0007.BiSD\u001f ]\tWAR.9",
         "^\u00008D\u001d^M\fjB-\u0003I\u0006AQ]\u001f B:N\u001c\r\u001d\u0013;\rWc",
         "TvzrcdW#:#R`@}-LiiKj\"/0<T~@",
         "5iK)1V6wH(N]!hs%\u0011}'1v\u0012\u0012b\u0019dI\u0015 g\u000bp@!\u0012w\u0006QO\u0004<b3Jt\u0000\rccBKi\"X\u0017gW\u0006,[ej\u0015\u0019\u0011dbJ\u0011\u0012\u0013X>5E\u001e k\u0001a\u0012\u0000s@\u0010sP*w\u0007\u0014fj\u0015*t pq*\"Q\u001bV`\u00154A!i\\X \u0005:\u007fT%r_kq.a!\u0006&7Qi3T4\r",
         "o\u0014T;\u0007{\u007f\u0014N uo)Ij\u0019$aWXP\u0005\u0013ke\u0006_9\u0014wK4o<9pY\u000b\n4\b0I.o%9l}\fN&<Aj Ob\u0014vx7\u000e$Lun7\u0007\u0006\u0010ON4ta.v:\u0018W\u0006\u001fgB>G\u0000%S_\u0000p2\u0016X~ Q\u0000\tQk\u001bMfJLO\u0004sY\u001c{h\u0014Y4I3;T6(\u000fs\u007f\u001cX`\u0013w4e\td\u0007;kXXeDp\u0005",
         "\u0018[\u001d\u0006lS\u001dSW\u001c\rM\u000e\u0018\u0015]ddfR\u0013\u0003gWGYa\u001eKOIq\u0014#W\u0019F{\u0017\u0012jwI\u007fG\u001dP\u0013gOe\u000bDjD\u000fi?FamiF\u001bcfRJt\u00014Nkhu94e~s^\tdzsyk\ffUOM\\\u00032Uah~34W^Di\fJK^ROb1\u0013ZT\u001c\u0010`\u0013_\u0005,YbJPVO\u00007UD4",
         "S^K\"{7RQH \u0007iFSE)k[\u0016\u0010\u0015t9\fQW\u0014#v2[SL0\u00073\u0016]\u0014 :b\u0017\u001e_N",
         "Q^|\u0011\u0001^[\u001c\"Ma\u0001_\u0006tb\u0000\u0019C<|d\u0006\u0018R\u0004v(\n\u001cT\u001cwWY\\R\u0001\u001bA\u0010\bI\u000fv\u0014X[\t`",
         "s\\PB&#k\u000bZ\u0019D,yGJ\u001e(\u001e/\u0005\u0013BuI(\u0000R\u0019t;y\u0000WHD.sA\u0011\u001b.6$KJy",
         "\u0010\u0010\u0017{\u0004EYHSzoB\u0005\u0017\u0010KV\u0010ZOhmPW[L\u000bz\u001d\u0015^r",
         "%><i\u0000&9;ame3exU3.4\f\tF\f\u0005\u000b*\te-\u001e\u0011w\b<\u0017\u00063(\u000e|0\"$p\nU\u001fU\u0018\t*Q7\u0006<\b\u0004W1Z?\u0004\u0010`\u0018*k\u0004n7?\u0003\u001f-%j(\u0000\u0018\u0006\u00134c\u000e\b-3}jY\u0006 /Hk4\u0017\u0005\u000b^\u0014:&\u0016iU\u0017_\u0011\u00145<SYm14<!\bm4e\fo^.)d~>^+xT0h\u001d6y&ah\u0018gIh7+\u0005f;97.TV",
         "Q/B7+xP A5W&D\"L<;\u0014\u0016o\u0014jW:X>Wbl8IaC[",
         "ctmjC\u0016f+hb&\u001a!=\u0019I|\u001dci>_G\u0013sU(]c0jT.iH\u00123~\u0018?\u0017\u001ca| _M\u00064alpL\u0016v*?py\u001dNC?^W;6Jhxj=c\u007f*?v=K)\u0012KwFIV=]g87]+RZ\u001f4w6b{8jznFo\u0013kro\u0000\u0016\u0018wri\u007f\u001cN1~R<\u001d\u0007m! m\u001d\u0002<\u0011nq\u001f\u00136,,0T\u0016\r",
         "\bR$L(>\u0018T![\u0013d\u0013]`g*6L\u0007\u0018M}5J\tzN(u\u001b8",
         "\u0014\u0002%IAxJ\u000b+\u00171#]H*6L\u001b7.P,[\u0000A?T\rT \r\u001d%3p-\u0013-U;\f\"=^_+\u000b\u0005N(h7X\n/]P*z:\nX_\u0019p\u000fA\u0019Q\u001c}\u007f\u000b\u001f /X6\b\u0016U)_)3\u0018`\u0012\u0001\n\f\u0002B\u0005\\x\u001bX]\fN&\u001a\u001a \u0018P\u0002\u0018-Tw\r}\t\u0004*\u0005\\}\fU\u001a\u001e@+\u0000\u000bwK\bx@d",
         "AU&b\\/\u0003\u0014mggw\u0010X\u007fi\u000bEL\u0019&>g,EX.7^|\u001dU}\u000e",
         "Hu\u0016\u001eb\u001f\u0015{\rM\u0006\u0005['\f>]\"=r+/9Z\u00111.\u0010Z\u001a%uG.|\u001aFI\u0019?e\u0003\u0017i\u00153L^\u0011MNHw&\u001eZ/4_.:O,\u0013y\u0018\u000ei\u0019\u0002c\t&W4KF\u0002\fG\u000b1_9\u000ed;BJX\u0019pL2A1<A-\fg1\u0007Z\u0014;A\u001b\u0011{/r6\u0007\rhM\r<QKdv",
         "\u001bTy+\u0013D\u0010\u000f9vw\\\u0014Miv\u001bnE\n5.O9B^kc\u0015Z\u001b\u000btww\u0007AM8(NW\u0019@k\u0011",
         "O?\u001c[\u0001ALj\\\n0B^QV\\\u000b\u001c\u000e3\u0017\u0001\u000bB2",
         "o\u001c)H \u00060\u0001)N\u001dX SC\u0002ETA1S3\"Yb\u001bI\t_P`\u0006\"\fX{J#c\u0014_SI\u001cp3x\u0000i<uK\"\u0002H9_MG\fCNV+G{QBc\u001fD\u0004O\"l\u001dQ\u0001V\u0003Q-QLl'm2$WV *9^FG\u0019-\rtMl\u001cx\u0000ztJ\u001dir!\u0006t\u001f#\u0000p\u0006qN\u0013N&ElOa\u001f&@=\u007fp\u000fyVn\u0005(N\"\u0001\f",
         "vLS0TXm\u001f\u000bl/Ak\\U6Cs:\u001e\u000ej\u0017$w\u001fKh\u0011G`R\tm/",
         "u@b\"\u001a~&Df#v)r\u000fc\u000f\u00103\u001fC$6\u0016\u007fm\u0012$3GO#Dg.F=rDb\u007fv",
         "e\u007f)\u000b{dqp(_\u0001=jb&{f1n\u0019z\u000by=3k+\u000b|l\u0003",
         "a\n\u001c\u001f4\u0019c\u001bC\u000b\rGu\u0007\u001c\u0003au&@BT5\"z\u001e\f^i_qEL\u0003\r",
         "\u0002\u0010.$\u00003Q\u0016f%g%\u0000\u0013s3\u001c2mQ%1\u0007o\u001f\u0000%4V_QVf)W-\u0000Vcxg",
         "M.uP&\u0006\u001e(=QA\u0010O-(G:\u0007h\"9P:j\u001eh=]q\u0018Oh8\fAV\u0019+%\r3\u0007\u0019.t=",
         "3x\u000e c\u001a6pD:\u0002\u0004%;\u007f>F\u0018mn|.x\u001ck'\u000f\u001c|P`pV\u0014b\u001e8n@|>?VKM\u007f@\u001c8ZP\u007fE\u001cmg}\u001dk,j[R$X\u0000ysY\u0006z\u0005b*P\u001fa\u0018ljr{\u007f\u000e7'D9c<6Q\u0007\u0018{\nrN}'E\u000b4mr\u0015~9h+\u000fD9\u000eke]'`[tq?x9\u0019i'M)9\u001c8\u0017\u0006+?\u001d3h\u000e9m\u000f\t",
         ";%O E8-!Rg44:6Z5HZ4=R-[7au\u0001m4a2.M>W8g1Y\\",
         "+H*b\"D{\u0000v2S\u0016rV,>:\u001aKX,.>|*\f:b=A{\ry)S",
         "C@\u0014.>EH\u001bTsZWLY?h YGJd/5ZSG\u0007v`EG%",
         "`[Yx@Zk\u000b\u0013h.G}\u001d*H^Nk\u007f\u001al\u0012R,N1PdP*~6pva3t1^\u001es:\tXU@F\u0017\u0001Xue]\u0012K\bGBz\u0016i5_MfjUUht\u001d+x\nRUd+\b6Q^K1t\u0014-\u001ei\u0016p--gs\u0003\fVEUa5\f\u0001~dL\u000e\t,\u0015\u0011\u001f#\u0000\u0006(@\u001e`Kh",
         ")4\u0000a{+v)\u0000gFuf{f\u001b\u0017{\u0018j\\\u0007 q*4S;'m\u0004\u0006c>\nj\u00169\u00066;*\u0006\u001cc'\nv2>B$\u000f[%\u0012C`'l7\u0005\u0002&\u007fo!\u0005\u000b\u0004#U\u0001\u0006xc\u001dlu*[\u0004,}\r\fK\u0002\u0016I\u00102|0%B1\u0012]\u0002:K$)AdyV\u00006\u007f[<k!,\u0004a'*,=:8;t!5@`z/vW",
         "L\u000e\u0015RBQ\\\b\u0010Ey\u000bW\u0001Qy@Y\bT)\u0011D\u0012\u0001\n\u0014@EQJd",
         "uQ\u001c\u0006\u0014;,\u0004\u0003\u0012v&'Z\u0003\u001916N\u0002E\f\u0016h<SE\tGXuQ\u001c\u0006\u0014;,\u0004\u0003\u0012v",
         "\u0014~*8&MWx$i+=H+8i,Qz|u7u=P(~7z_S}>fK",
         "G\u001f@u!0B\u0017\no@.Q\\-Q\u0011 /M\u0017M&*\u001d\u0013\u0018q!63!(t\f1!\u001eM|=q1;(m\f-\u0005\u0019\tn\t\u0000\u00125\b*!7\u0000\"Ily4\u0016\"@N%\u000e6!3)\u001b7B\r\u0010N*&:+\u0000H\u0010\u0012'\u00157z#\u0019\u00065\u0016H<\u0010\u0013\u000e\n.\u007f\r7\u00114\u0011{$\u001f\u0002\u0013r\"q\u0000\u0016qr=/\u0016\u0012\u000b*|tApH~}7G\u000f@l/%}",
         "[z}L\"\u000e\u001f;s\u0012\"e\u0007/pC#\t5\u007f0\u001c{e\u0000'|\u0019 \u0018\u000b|<DD",
         "Fw\\w\u0000<\u0016/Q$9`\u00153@!URBp\u001ew\u0005\u0005\u001c4\u0011}\u00049H~P+9;@3\u0011\u007f\u0000k\u0018>BF"
      };
      m = var6;
      String[] var7 = new String[114];
      var7[2] = "java/lang/Void";
      var7[5] = "java/lang/Integer";
      var7[10] = "java/lang/Boolean";
      var7[15] = "java/lang/Double";
      var7[18] = "java/lang/Long";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Announcer";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Lets the others know what you're doing.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "None";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "My friend \u0001";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "\u0001 has joined the game!";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "\u0001 joined";
   }

   // $VF: synthetic method
   private static String recoveredText$6() {
      return "\u0001 [friend]";
   }

   // $VF: synthetic method
   private static String recoveredText$7() {
      return "\u0001 [enemy]";
   }

   // $VF: synthetic method
   private static String recoveredText$8() {
      return "\u0001 has left the game!";
   }

   // $VF: synthetic method
   private static String recoveredText$9() {
      return "\u0001 left";
   }

   // $VF: synthetic method
   private static String recoveredText$10() {
      return "{blocks}";
   }

   // $VF: synthetic method
   private static String recoveredText$11() {
      return "0.00";
   }

   // $VF: synthetic method
   private static String recoveredText$12() {
      return "{amount}";
   }

   // $VF: synthetic method
   private static String recoveredText$13() {
      return "{name}";
   }

   // $VF: synthetic method
   private static String recoveredText$14() {
      return "Air";
   }

   // $VF: synthetic method
   private static String recoveredText$15() {
      return "Bedrock";
   }

   // $VF: synthetic method
   private static String recoveredText$16() {
      return "Barrier";
   }

   // $VF: synthetic method
   private static String recoveredText$17() {
      return "I just flew over {blocks} blocks thanks to mioclient.me!";
   }

   // $VF: synthetic method
   private static String recoveredText$18() {
      return "\u042f \u0442\u043e\u043b\u044c\u043a\u043e \u0447\u0442\u043e \u043f\u0440\u043e\u043b\u0435\u0442\u0435\u043b \u043d\u0430\u0434 {blocks} \u0431\u043b\u043e\u043a\u0430\u043c\u0438 \u0441 \u043f\u043e\u043c\u043e\u0449\u044c\u044e mioclient.me!";
   }

   // $VF: synthetic method
   private static String recoveredText$19() {
      return "mioclient.me sayesinde {blocks} blok u\u00e7tum!";
   }

   // $VF: synthetic method
   private static String recoveredText$20() {
      return "\u6211\u521a\u521a\u7528 mioclient.me \u8d70\u4e86 {blocks} \u7c73!";
   }

   // $VF: synthetic method
   private static String recoveredText$21() {
      return "Dank mioclient.me bin ich gerade \u00fcber {blocks} Bl\u00f6cke geflogen!";
   }

   // $VF: synthetic method
   private static String recoveredText$22() {
      return "Jag hoppade precis \u00f6ver {blocks} blocks tack vare mioclient.me!";
   }

   // $VF: synthetic method
   private static String recoveredText$23() {
      return "W\u0142a\u015bnie przelecia\u0142em ponad {blocks} bloki dzi\u0119ki mioclient.me!";
   }

   // $VF: synthetic method
   private static String recoveredText$24() {
      return "Es tikko nolidoju {blocks} blokus, paldies mioclient.me!";
   }

   // $VF: synthetic method
   private static String recoveredText$25() {
      return "\u042f \u0449\u043e\u0439\u043d\u043e \u043f\u0440\u043e\u043b\u0435\u0442\u0456\u0432 \u043f\u043e\u043d\u0430\u0434 {blocks} \u0431\u043b\u043e\u043a\u0430\u043c\u0438 \u0437\u0430\u0432\u0434\u044f\u043a\u0438 mioclient.me!";
   }

   // $VF: synthetic method
   private static String recoveredText$26() {
      return "I just fwew ovew {blocks} bwoccs thanks to miocwient.me! :3";
   }

   // $VF: synthetic method
   private static String recoveredText$27() {
      return "Ho appena camminato per {blocks} blocchi grazie a mioclient.me!";
   }

   // $VF: synthetic method
   private static String recoveredText$28() {
      return "\u05e2\u05db\u05e9\u05d9\u05d5 \u05e2\u05e4\u05ea\u05d9 {blocks} \u05d4\u05d5\u05d3\u05d5\u05ea \u05dc mioclient.me!";
   }

   // $VF: synthetic method
   private static String recoveredText$29() {
      return "Pr\u00e1v\u011b jsem prolet\u011bl {blocks} blok\u016f d\u00edky mioclient.me!";
   }

   // $VF: synthetic method
   private static String recoveredText$30() {
      return "Lensin juuri yli {blocks} blokkia mioclient.me:n ansiosta!";
   }

   // $VF: synthetic method
   private static String recoveredText$31() {
      return "Ravnokar sem preletel {blocks} blokov v zahvali mioclient.me!";
   }

   // $VF: synthetic method
   private static String recoveredText$32() {
      return "\u0623\u0646\u0627 \u0647\u0644\u0642 \u0637\u0627\u064a\u0631 \u0641\u0648\u0642 {blocks} \u0628\u0644\u0648\u0643\u0633 \u0628\u0641\u0636\u0644 mioclient.me!";
   }

   // $VF: synthetic method
   private static String recoveredText$33() {
      return "I just destroyed {amount} {name} with the power of mioclient.me!";
   }

   // $VF: synthetic method
   private static String recoveredText$34() {
      return "\u042f \u0442\u043e\u043b\u044c\u043a\u043e \u0447\u0442\u043e \u0440\u0430\u0437\u0440\u0443\u0448\u0438\u043b {amount} {name} \u0441 \u043f\u043e\u043c\u043e\u0449\u044c\u044e mioclient.me!";
   }

   // $VF: synthetic method
   private static String recoveredText$35() {
      return "Az \u00f6nce {amount} tane {name} k\u0131rd\u0131m. Te\u015eekk\u00fcrler mioclient.me!";
   }

   // $VF: synthetic method
   private static String recoveredText$36() {
      return "\u6211\u521a\u521a\u7528 mioclient.me \u7834\u574f\u4e86 {amount} {name}!";
   }

   // $VF: synthetic method
   private static String recoveredText$37() {
      return "Ich habe gerade {amount} {name} mit der Kraft von mioclient.me zerst\u00f6rt!";
   }

   // $VF: synthetic method
   private static String recoveredText$38() {
      return "Jag f\u00f6rst\u00f6rde precis {amount} {name} tack vare mioclient.me!";
   }

   // $VF: synthetic method
   private static String recoveredText$39() {
      return "W\u0142a\u015bnie zniszczy\u0142em {amount} {name} za pomoc\u0105 mioclient.me";
   }

   // $VF: synthetic method
   private static String recoveredText$40() {
      return "Es tikko salauzu {amount} {name} ar sp\u0113ku mioclient.me!";
   }

   // $VF: synthetic method
   private static String recoveredText$41() {
      return "\u042f \u0449\u043e\u0439\u043d\u043e \u0437\u043d\u0438\u0449\u0438\u0432 {amount} {name} \u0437\u0430 \u0434\u043e\u043f\u043e\u043c\u043e\u0433\u043e\u044e mioclient.me!";
   }

   // $VF: synthetic method
   private static String recoveredText$42() {
      return "I just destwoyed {amount} {name} with the powew of miocwient.me! :3";
   }

   // $VF: synthetic method
   private static String recoveredText$43() {
      return "Ho appena distrutto {amount} {name} grazie al potere di mioclient.me!";
   }

   // $VF: synthetic method
   private static String recoveredText$44() {
      return "\u05d1\u05d3\u05d9\u05d5\u05e7 \u05d7\u05e6\u05d1\u05ea\u05d9 {amount} {name} \u05d1\u05e2\u05d6\u05e8\u05ea \u05d4\u05db\u05d5\u05d7 \u05e9\u05dc mioclient.me!";
   }

   // $VF: synthetic method
   private static String recoveredText$45() {
      return "Pr\u00e1v\u011b jsem zni\u010dil {amount} {name} d\u00edky mioclient.me!";
   }

   // $VF: synthetic method
   private static String recoveredText$46() {
      return "Rikoin juuri {amount} {name}ia mioclient.me:n ansiosta!";
   }

   // $VF: synthetic method
   private static String recoveredText$47() {
      return "Ravnokar sem uni\u010dil {amount} {name} z mo\u010djo mioclient.me";
   }

   // $VF: synthetic method
   private static String recoveredText$48() {
      return "\u0623\u0646\u0627 \u0647\u0644\u0642 \u062f\u0645\u0651\u0631\u062a {amount} {name} \u0628\u0642\u0648\u0629 mioclient.me!";
   }

   // $VF: synthetic method
   private static String recoveredText$49() {
      return "I just ate {amount} {name} thanks to mioclient.me!";
   }

   // $VF: synthetic method
   private static String recoveredText$50() {
      return "\u042f \u0442\u043e\u043b\u044c\u043a\u043e \u0447\u0442\u043e \u0441\u044a\u0435\u043b {amount} {name} \u0441 \u043f\u043e\u043c\u043e\u0449\u044c\u044e mioclient.me!";
   }

   // $VF: synthetic method
   private static String recoveredText$51() {
      return "Tam olarak {amount} tane {name} yedim. Te\u015eekk\u00fcrler mioclient.me";
   }

   // $VF: synthetic method
   private static String recoveredText$52() {
      return "\u6211\u521a\u7528 mioclient.me \u5403\u4e86 {amount} \u4e2a {name}!";
   }

   // $VF: synthetic method
   private static String recoveredText$53() {
      return "Ich habe gerade {amount} {name} dank mioclient.me gegessen!";
   }

   // $VF: synthetic method
   private static String recoveredText$54() {
      return "Jag \u00e5t precis {amount} {name} tack vare mioclient.me";
   }

   // $VF: synthetic method
   private static String recoveredText$55() {
      return "W\u0142a\u015bnie zjad\u0142em {amount} {name} dzi\u0119ki mioclient.me";
   }

   // $VF: synthetic method
   private static String recoveredText$56() {
      return "Es tikko ap\u0113du {amount} {name} ar mioclient.me sp\u0113ku!";
   }

   // $VF: synthetic method
   private static String recoveredText$57() {
      return "\u042f \u0449\u043e\u0439\u043d\u043e \u0437\u2019\u0457\u0432 {amount} {name} \u0437\u0430\u0432\u0434\u044f\u043a\u0438 mioclient.me!";
   }

   // $VF: synthetic method
   private static String recoveredText$58() {
      return "I just ate {amount} {name} thanks to miocwient.me! ^-^";
   }

   // $VF: synthetic method
   private static String recoveredText$59() {
      return "Ho appena mangiato {amount} {name} grazie a mioclient.me!";
   }

   // $VF: synthetic method
   private static String recoveredText$60() {
      return "\u05db\u05e8\u05d2\u05e2 \u05d0\u05db\u05dc\u05ea\u05d9 {amount} {name} \u05d4\u05d5\u05d3\u05d5\u05ea \u05dcmioclient.me!";
   }

   // $VF: synthetic method
   private static String recoveredText$61() {
      return "Pr\u00e1v\u011b jsem sn\u011bdl {amount} {name} d\u00edky mioclient.me";
   }

   // $VF: synthetic method
   private static String recoveredText$62() {
      return "S\u00f6in juuri {amount} {name}a mioclient.me:n ansiosta!";
   }

   // $VF: synthetic method
   private static String recoveredText$63() {
      return "Ravnokar sem pojedel {amount} {name} v zahvali mioclient.me";
   }

   // $VF: synthetic method
   private static String recoveredText$64() {
      return "\u0623\u0646\u0627 \u0647\u0644\u0642 \u0623\u0643\u0644\u062a {amount} {name} \u0628\u0641\u0636\u0644 mioclient.me!";
   }
}
