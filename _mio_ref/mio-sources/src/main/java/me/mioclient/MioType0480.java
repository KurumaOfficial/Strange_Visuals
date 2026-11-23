package me.mioclient;

import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;
import java.util.concurrent.CopyOnWriteArrayList;

public class MioType0480 extends SimpleChannelInboundHandler {
   private final CopyOnWriteArrayList m$$w1HEnoVgfYTB1ixiZcKPnW9Gh2GiIH8aPHK8lVGcIwllzmVIOmr8q2c9RxlZfSxacN3h79QbPhGQaVzvIXxIbPKJlzCBvH2xg = new CopyOnWriteArrayList();

   protected void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      ChannelHandlerContext var1, MioContract0124 var2
   ) {
      ChannelHandlerContext var4 = var1;
      MioContract0124 var3 = var2;
      var3.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var4);
      ChannelHandlerContext var5 = var1;
      var5.flush();
   }

   @Override
   public void exceptionCaught(ChannelHandlerContext var1, Throwable var2) {
      short var10000 = 27840;
      Throwable var3 = var2;
      var3.printStackTrace();
      long var10001 = 4885813805819932571L;
      ChannelHandlerContext var4 = var1;
      var4.close();
      int var5 = 1439274771;
      MioType1074.reset(var5);
      int var6 = 624848008;
      MioType0204.m$$n7eJQzT9Tjiv97G8HEqp7XcBFgWcHLhkVRcp5Dvj2LXon24cDvUO1qXi9ynfbfUXb2REr2VGi321Phg88SYx9FgMK2qR5DTdI(var6);
      int var8 = 294736302;
      MioType0494 var7 = MioClient.m$$og2aJH8e38hAp98Euowz5iZcLXa50VG2REBNSVu2LvgwBgOkYEZM0ndaFE37OdLj7AbZV9rXCMnYpZlKk5LvhxJy4a5q9wpJ3;
      var7.m$$HCgPUZBFI095QwCUgBZu709SEhq9GekdL5qJ3zfMexbvHMNbpY8Ysdgl8JpnLMmZiiBz4lyvGu94e3A2G0Ss3NBLfqcCTO0Cr(var8);
      int var11 = 1830568882;
      boolean var10 = true;
      MioType0494 var9 = MioClient.m$$og2aJH8e38hAp98Euowz5iZcLXa50VG2REBNSVu2LvgwBgOkYEZM0ndaFE37OdLj7AbZV9rXCMnYpZlKk5LvhxJy4a5q9wpJ3;
      var9.m$$CRmrd9yVBcYcYGwgLJvyjfcYbvaz3hKDOBBymOwAfcybntzn0iCfVh2GcfPYbW91Mw42zkCK9fN2BalysVjyYTDsWJL0Op5SK(var10, var11);
   }

   // $VF: synthetic method
   @Override
   protected void channelRead0(ChannelHandlerContext var1, Object var2) {
      MioContract0124 var5 = (MioContract0124)var2;
      ChannelHandlerContext var4 = var1;
      MioType0480 var3 = this;
      var3.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var4, var5);
   }
}
