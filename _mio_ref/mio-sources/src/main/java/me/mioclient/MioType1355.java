package me.mioclient;

import io.netty.channel.Channel;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.FixedRecvByteBufAllocator;
import io.netty.channel.socket.SocketChannel;
import io.netty.channel.socket.SocketChannelConfig;
import io.netty.handler.codec.LengthFieldBasedFrameDecoder;
import io.netty.handler.codec.LengthFieldPrepender;

public class MioType1355 extends ChannelInitializer {
   protected void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(SocketChannel var1) {
      SocketChannel var3 = var1;
      ChannelPipeline var2 = var3.pipeline();
      SocketChannel var4 = var1;
      SocketChannelConfig var10000 = var4.config();
      FixedRecvByteBufAllocator var6 = new FixedRecvByteBufAllocator(65536);
      SocketChannelConfig var5 = var10000;
      var5.setRecvByteBufAllocator(var6);
      ChannelHandler[] var8 = new ChannelHandler[]{new LengthFieldBasedFrameDecoder(65536, 0, 4, 0, 4)};
      ChannelPipeline var7 = var2;
      var7.addLast(var8);
      ChannelHandler[] var10 = new ChannelHandler[]{new LengthFieldPrepender(4)};
      ChannelPipeline var9 = var2;
      var9.addLast(var10);
      ChannelHandler[] var12 = new ChannelHandler[]{new MioType1571()};
      ChannelPipeline var11 = var2;
      var11.addLast(var12);
      ChannelHandler[] var14 = new ChannelHandler[]{new MioType0746(), new MioType1716()};
      ChannelPipeline var13 = var2;
      var13.addLast(var14);
      ChannelHandler[] var16 = new ChannelHandler[]{new MioType0497()};
      ChannelPipeline var15 = var2;
      var15.addLast(var16);
      ChannelHandler[] var18 = new ChannelHandler[]{new MioType0480()};
      ChannelPipeline var17 = var2;
      var17.addLast(var18);
   }

   @Override
   public void exceptionCaught(ChannelHandlerContext var1, Throwable var2) {
      int var5 = 1830568882;
      boolean var4 = true;
      MioType0494 var3 = MioClient.m$$og2aJH8e38hAp98Euowz5iZcLXa50VG2REBNSVu2LvgwBgOkYEZM0ndaFE37OdLj7AbZV9rXCMnYpZlKk5LvhxJy4a5q9wpJ3;
      var3.m$$CRmrd9yVBcYcYGwgLJvyjfcYbvaz3hKDOBBymOwAfcybntzn0iCfVh2GcfPYbW91Mw42zkCK9fN2BalysVjyYTDsWJL0Op5SK(var4, var5);
   }

   // $VF: synthetic method
   @Override
   protected void initChannel(Channel var1) {
      SocketChannel var3 = (SocketChannel)var1;
      MioType1355 var2 = this;
      var2.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3);
   }
}
