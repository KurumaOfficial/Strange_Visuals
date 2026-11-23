package me.mioclient;

import java.util.Comparator;
import java.util.function.Function;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public enum MioEnum1335 implements MioContract1193, MioContract1416 {
   DISTANCE("Distance", java.util.Comparator.comparing((java.util.function.Function<me.mioclient.MioType0045, java.lang.Float>) (var0 -> {
         int var2 = 1152675546;
         MioType0045 var1 = var0;
         BlockPos var3 = var1.m$$Wtgcd8UMKPut6eOC1L8X0f20rWdYbV1hn8iUT6SwgojROcAvsmGRl1GorL7Jiki94C0qf7vkp9LFqY7TZ74ALYkdEX3eO1TLO(var2);
         Vec3d var10000 = var3.toCenterPos();
         ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         Vec3d var10001 = ((Entity)var4).getEntityPos();
         int var7 = -701744804;
         Vec3d var6 = var10001;
         Vec3d var5 = var10000;
         float var8 = MioType0527.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var5, var6, var7);
         return var8;
      }))),
   CROSSHAIR("Crosshair", java.util.Comparator.comparing((java.util.function.Function<me.mioclient.MioType0045, java.lang.Float>) (var0 -> {
         GameRenderer var1 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.gameRenderer;
         Camera var2 = var1.getCamera();
         float var10000 = var2.getCameraYaw();
         int var4 = 1152675546;
         MioType0045 var3 = var0;
         BlockPos var5 = var3.m$$Wtgcd8UMKPut6eOC1L8X0f20rWdYbV1hn8iUT6SwgojROcAvsmGRl1GorL7Jiki94C0qf7vkp9LFqY7TZ74ALYkdEX3eO1TLO(var4);
         Vec3d var10001 = var5.toCenterPos();
         int var7 = 628622988;
         Vec3d var6 = var10001;
         float var9 = MioType0626.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var6, var7)[0];
         float var8 = var10000;
         float var10 = MathHelper.angleBetween(var8, var9);
         return var10;
      })));

   private final String m$$YPcHX7zvLT09lYC3AUxBPcu6YLcgw55KLDahET7NIfhAKGqkIKHJHYtqf9AuYFCXTsg4nFcHp1rg9aANl3yNkUN5xYPNkBzrB;
   private final Comparator m$$RxLcUBU1Cs4Zev5XNgBKLx3sDbZddkbb8quKthpQccaYfQUpADalU7Dx7h0eTBJMwcpQTGMw9heZxFaqrnTnXHnzADorvDhCS;

   MioEnum1335(String var3, Comparator var4) {
      this.m$$YPcHX7zvLT09lYC3AUxBPcu6YLcgw55KLDahET7NIfhAKGqkIKHJHYtqf9AuYFCXTsg4nFcHp1rg9aANl3yNkUN5xYPNkBzrB = var3;
      this.m$$RxLcUBU1Cs4Zev5XNgBKLx3sDbZddkbb8quKthpQccaYfQUpADalU7Dx7h0eTBJMwcpQTGMw9heZxFaqrnTnXHnzADorvDhCS = var4;
   }

   @Override
   public String getName() {
      return this.m$$YPcHX7zvLT09lYC3AUxBPcu6YLcgw55KLDahET7NIfhAKGqkIKHJHYtqf9AuYFCXTsg4nFcHp1rg9aANl3yNkUN5xYPNkBzrB;
   }

   public Comparator m$$E3FJPmntuPH4HAbmtV3N98zrR7PpaE5WTaT8nNuSNUve7TccQ2ASeNfpBSy2DXakSnE441eV45VtHQxqJ4zBJE4IzxWaUcPxS() {
      return this.m$$RxLcUBU1Cs4Zev5XNgBKLx3sDbZddkbb8quKthpQccaYfQUpADalU7Dx7h0eTBJMwcpQTGMw9heZxFaqrnTnXHnzADorvDhCS;
   }

   // $VF: synthetic method
   private static MioEnum1335[] m$$TXy8j4A4QjYfPLOaASiICQt7iWvBvwzMMTjGLDnj01YVmbHFjJKWar0D3cW02F4AiIZfWs4bbFoYUq38AUX88NEVd7xxRQ5Ty() {
      return new MioEnum1335[]{DISTANCE, CROSSHAIR};
   }

   
}
