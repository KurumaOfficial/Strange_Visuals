package me.mioclient;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.util.List;

public class MioType0497 extends ByteToMessageDecoder {
   private static final String a = "Couldn't find incoming packet with ID \u0001";

   @Override
   protected void decode(ChannelHandlerContext var1, ByteBuf var2, List var3) {
      try {

      ByteBuf var9 = var2;
      byte[] var4 = new byte[var9.readableBytes()];
      byte[] var11 = var4;
      ByteBuf var10 = var2;
      var10.readBytes(var11);
      ByteArrayInputStream var5 = new ByteArrayInputStream(var4);
      DataInputStream var6 = new DataInputStream(var5);
      DataInputStream var12 = var6;
      short var7 = var12.readShort();
      int var14 = -1158958917;
      short var13 = var7;
      MioContract0124 var8 = MioType1149.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var13, var14);
      if (var8 == null) {
         throw new NullPointerException(
            new MioType1511()
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var7)
               .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(a)
         );
      }

      byte[] var16 = var4;
      MioContract0124 var15 = var8;
      MioContract0124 var18 = var15.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var16);
      List var17 = var3;
      var17.add(var18);
   
      } catch (Throwable $sourceException23) {
         throw me.mioclient.portable.SourceExceptions.<RuntimeException>propagate($sourceException23);
      }
}

   private static NullPointerException a(NullPointerException var0) {
      return var0;
   }
}
