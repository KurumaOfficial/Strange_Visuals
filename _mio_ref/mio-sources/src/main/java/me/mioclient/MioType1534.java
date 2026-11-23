package me.mioclient;

import net.minecraft.client.MinecraftClient;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerInputC2SPacket;
import net.minecraft.util.PlayerInput;

public class MioType1534 implements MioContract0183 {
   @Override
   public void m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(boolean var1) {
      PlayerInput var2 = MinecraftClient.getInstance().player.input.playerInput;
      PlayerInput var3 = var2;
      boolean var10002 = var3.forward();
      PlayerInput var4 = var2;
      boolean var10003 = var4.backward();
      PlayerInput var5 = var2;
      boolean var10004 = var5.left();
      PlayerInput var6 = var2;
      boolean var10005 = var6.right();
      PlayerInput var7 = var2;
      boolean var10006 = var7.jump();
      PlayerInput var8 = var2;
      var2 = new PlayerInput(var10002, var10003, var10004, var10005, var10006, var1, var8.sprint());
      PlayerInputC2SPacket var9 = new PlayerInputC2SPacket(var2);
      MioType1000.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ((Packet)var9);
   }
}
