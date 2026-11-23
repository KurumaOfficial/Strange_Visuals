package me.mioclient;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.bytes.ByteArrayDecoder;
import java.util.List;
import net.minecraft.util.crash.CrashException;

public class MioType1716 extends ByteArrayDecoder {
   @Override
   protected void decode(ChannelHandlerContext var1, ByteBuf var2, List var3) {
      ByteBuf var7 = var2;
      int var4 = var7.readableBytes();
      if (var4 > 0) {
         byte[] var5 = new byte[var4];
         byte[] var9 = var5;
         ByteBuf var8 = var2;
         var8.readBytes(var9);
         int var11 = 1197958136;
         byte[] var10 = var5;
         byte[] var6 = MioType0761.m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(var10, var11);
         byte[] var12 = var6;
         ByteBuf var14 = Unpooled.copiedBuffer(var12);
         List var13 = var3;
         var13.add(var14);
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
