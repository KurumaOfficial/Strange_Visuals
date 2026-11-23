package me.mioclient;

import io.netty.buffer.ByteBuf;
import io.netty.channel.Channel;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.session.Session;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

public class MioType1571 extends SimpleChannelInboundHandler {
   private static IRCModule m$$uLhRhjo9wrBM0YGebqFvTX8pRqFPYq6g7Qw7j4dpvNwnlGsHGbUYlk0mUENhKIuwjidvyJUzfON14g1XeYLIqwIJ3R1tqTzqn;

   @Override
   public void channelActive(ChannelHandlerContext var1) {
   }

   @Override
   public void channelInactive(ChannelHandlerContext var1) {
      int var2 = 1439274771;
      MioType1074.reset(var2);
      int var3 = 624848008;
      MioType0204.m$$n7eJQzT9Tjiv97G8HEqp7XcBFgWcHLhkVRcp5Dvj2LXon24cDvUO1qXi9ynfbfUXb2REr2VGi321Phg88SYx9FgMK2qR5DTdI(var3);
   }

   protected void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(ChannelHandlerContext var1, ByteBuf var2) {
      try {

      int var11 = 1115604351;
      if (!MioType1074.m$$AcykhH1Z6oaECx7ss6rM7O5uDmRPkne5gIQwRjolmdpjFxyoF3ki0DoYbCtlBNdvP8uGxpGUQrJDxxXfqUkra5oAvDVcyPk2z(var11)) {
         ByteBuf var12 = var2;
         byte[] var3 = new byte[var12.readableBytes()];
         short var10000 = 24804;
         byte[] var14 = var3;
         ByteBuf var13 = var2;
         var13.readBytes(var14);
         long var10001 = 6436064492928364096L;
         ByteArrayInputStream var4 = new ByteArrayInputStream(var3);
         DataInputStream var5 = new DataInputStream(var4);
         DataInputStream var15 = var5;
         int var6 = var15.readInt();
         byte[] var7 = new byte[var6];
         byte[] var17 = var7;
         DataInputStream var16 = var5;
         var16.readFully(var17);
         byte[] var8 = new byte[16];
         var10000 = 11447;
         byte[] var19 = var8;
         DataInputStream var18 = var5;
         var18.readFully(var19);
         var10001 = 7765713970888876585L;
         byte[] var21 = var8;
         byte[] var20 = var7;
         MioType1074.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var20, var21);
         int var22 = -1268531563;
         byte[] var9 = m$$4mne53XE4ldQIbUHAYJgLDiRBDf1a891hgL7G0XHIoTiyNZ2EYsRbxSayiGK2oVW3kMBBQMZm0WzHFxP0lCh2Haq8WwFbCuEw(var22);
         if (var9 == null) {
            MioType1771 var56 = new MioType1771();
            Object var24 = null;
            MioType1771 var23 = var56;
            var23.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((ChannelHandlerContext)var24);
         } else {
            MioType0152 var10 = new MioType0152();
            byte var26 = 3;
            MioType0152 var25 = var10;
            var25.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var26);
            int var28 = -601738308;
            MioType0956 var27 = MioClient.m$$LbrtKKDYiKU81wyRniIHzTFiJ5FEJFwPQ7dAxkF5GbdL2DTDJ9EdO7D2G5CApJAOmfpOdRS4HrYzV1wIenEmZzPyCcbLk10wg;
            int var58 = var27.m$$tvoZyXLqSszl5ZKFI4LaDbz5GR0JgZWF1J2lRlWWRuqI7hx7fyQdVaOFfu7rvhr05pYm4mKfa6TdQvXFC812R7gXNcU4DPIWH(var28);
            int var31 = -479726069;
            int var30 = var58;
            MioType0152 var29 = var10;
            var29.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var30, var31);
            MinecraftClient var32 = MinecraftClient.getInstance();
            Session var33 = var32.getSession();
            String var59 = var33.getUsername();
            int var36 = 1551363951;
            String var35 = var59;
            MioType0152 var34 = var10;
            var34.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(var35, var36);
            byte[] var38 = var9;
            MioType0152 var37 = var10;
            var37.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var38);
            IRCModule var60 = (IRCModule)NativeBridge.module(IRCModule.class);
            int var40 = 1045692644;
            IRCModule var39 = var60;
            String var61 = var39.m$$JmzmUBSec8C7whXU6sP4fvV43eDqeojUCHQaDGWC2PurCHXRjVYjyP96br9KCfRpQl1upX71JXIZVUnaGakVoBWJ0bf14l2OH(var40);
            int var43 = 146614400;
            String var42 = var61;
            MioType0152 var41 = var10;
            var41.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var42, var43);
            ChannelHandlerContext var44 = var1;
            Channel var54 = var44.channel();
            MioType0152 var46 = var10;
            Channel var45 = var54;
            var45.writeAndFlush(var46);
            MioType0530 var55 = MioClient.m$$wm2KtjPcY83WPUGuNUoJYQOpnn23PyHIASZXgc5ly5wGDki9NPoAVmXAra91PqfoIujYV9bQrWCNslHVZEnDgpfllCY9lKdCq;
            Runnable var62 = () -> {
               try {
                  Formatting var1x = Formatting.GREEN;
                  String var10000x = String.valueOf(var1x);
                  int var2x = -1547762605;
                  String var3x = new MioType1511()
                     .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                        MioType1681.m$$PozEFBiGKqTESvkodqjWWaDSjVcStkgq0OQ6ZpIio2RNoxx9bqJGmjaDmHNVslBwyoWOZCgzinLb50ygfG4sLdRvwn8I1zKHz(var2x)
                     )
                     .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10000x)
                     .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$2());
                  MutableText var9x = Text.literal(var3x);
                  int var5x = -627233106;
                  int var4x = -836156;
                  MessageSignatureData var7x = MioType0941.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
                     var4x, var5x
                  );
                  MutableText var6x = var9x;
                  MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var6x, var7x);
               } catch (Exception var8x) {
               }
            };
            byte var49 = 0;
            Runnable var48 = var62;
            MioType0530 var47 = var55;
            var47.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var48, var49);
         }
      } else {
         ByteBuf var50 = var2;
         ByteBuf var52 = var50.retain();
         ChannelHandlerContext var51 = var1;
         var51.fireChannelRead(var52);
      }
   
      } catch (Throwable $sourceException54) {
         throw me.mioclient.portable.SourceExceptions.<RuntimeException>propagate($sourceException54);
      }
}

   @Override
   public void exceptionCaught(ChannelHandlerContext var1, Throwable var2) {
      int var5 = 1830568882;
      boolean var4 = true;
      MioType0494 var3 = MioClient.m$$og2aJH8e38hAp98Euowz5iZcLXa50VG2REBNSVu2LvgwBgOkYEZM0ndaFE37OdLj7AbZV9rXCMnYpZlKk5LvhxJy4a5q9wpJ3;
      var3.m$$CRmrd9yVBcYcYGwgLJvyjfcYbvaz3hKDOBBymOwAfcybntzn0iCfVh2GcfPYbW91Mw42zkCK9fN2BalysVjyYTDsWJL0Op5SK(var4, var5);
   }

   private static byte[] m$$4mne53XE4ldQIbUHAYJgLDiRBDf1a891hgL7G0XHIoTiyNZ2EYsRbxSayiGK2oVW3kMBBQMZm0WzHFxP0lCh2Haq8WwFbCuEw(int var0) {
      FileInputStream var1 = null;

      try {
         String var7 = recoveredText$0();
         String var10002 = System.getProperty(var7);
         String var10003 = File.separator;
         String var10004 = File.separator;
         File var2 = new File(
            new MioType1511()
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10004)
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10003)
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10002)
               .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$1())
         );
         File var8 = var2;
         if (var8.exists()) {
            File var9 = var2;
            if (var9.length() > 3L) {
               var1 = new FileInputStream(var2);
               FileInputStream var11 = var1;
               return var11.readAllBytes();
            }
         }

         return null;
      } catch (Exception var22) {
      } finally {
         if (var1 != null) {
            try {
               FileInputStream var14 = var1;
               var14.close();
            } catch (Exception var21) {
            }
         }
      }

      return null;
   }

   // $VF: synthetic method
   @Override
   protected void channelRead0(ChannelHandlerContext var1, Object var2) {
      ByteBuf var5 = (ByteBuf)var2;
      ChannelHandlerContext var4 = var1;
      MioType1571 var3 = this;
      var3.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var4, var5);
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "user.home";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "\u0001\u0001Mio\u0001.authtoken";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "\u0001Connected to the chat server. Type \u0001irc help to view all commands.";
   }
}
