package me.mioclient;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;

public class MioType0746 extends MessageToByteEncoder {
   protected void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      ChannelHandlerContext var1, MioContract0124 var2, ByteBuf var3
   ) {
      MioContract0124 var5 = var2;
      byte[] var10000 = var5.m$$Ln4J1aMxsEdgRZNR4vio6nw7XfMceEqOL35B8YE4NjxDY9OkFZ4sWHeaN4tQQOpCC07Ec33wXd9QYxWIRYPG7lG4kSzGXG4vz();
      int var7 = 1273545367;
      byte[] var6 = var10000;
      byte[] var4 = MioType0761.m$$8SFx6eTlsEukZTDsiKLSylWQyXq8Fr6cZKEMr6hL17zh8cMvK2Mj3Sfr0cx8zcEiD2jR8DZ9ov8gryqaPkqWD8LpW9Awm3Y4e(var6, var7);
      byte[] var8 = var4;
      ByteBuf var10 = Unpooled.copiedBuffer(var8);
      ChannelHandlerContext var9 = var1;
      var9.writeAndFlush(var10);
   }

   // $VF: synthetic method
   @Override
   protected void encode(ChannelHandlerContext var1, Object var2, ByteBuf var3) {
      MioContract0124 var10002 = (MioContract0124)var2;
      ByteBuf var7 = var3;
      MioContract0124 var6 = var10002;
      ChannelHandlerContext var5 = var1;
      MioType0746 var4 = this;
      var4.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5, var6, var7);
   }
}
