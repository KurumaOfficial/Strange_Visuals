package me.mioclient;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;

public final class MioType1784 implements MioContract1416 {
   private final AutoMineModule m$$Ioff8HkgqKwB66hdPTOzCiTeJlj6mFW2eIEd4jKEFxnXCXmB6cMaYUZIKGIpQTYiccBFJfRC0trTDbwYTeysmlnniZO0lR8Cf;

   MioType1784(AutoMineModule var1) {
      this.m$$Ioff8HkgqKwB66hdPTOzCiTeJlj6mFW2eIEd4jKEFxnXCXmB6cMaYUZIKGIpQTYiccBFJfRC0trTDbwYTeysmlnniZO0lR8Cf = var1;
   }

   public PlayerEntity m$$sYqkAAA3qeIRZyJNr1Bv4m1BJkSuXSpUY4f7ufYpVMcz3MAR0FLyRoW4tD1XOdNuMSoL6rScle5gf7kZBLWrPeKjighsCgXVr(int var1) {
      ClientWorld var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      List var3 = var2.getPlayers();
      Stream var10000 = var3.stream();
      Predicate<AbstractClientPlayerEntity> lambdaLocal5 = var1x -> {
         AbstractClientPlayerEntity var2x = var1x;
         if (((LivingEntity)var2x).isAlive()
            && var1x != m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player) {
            AbstractClientPlayerEntity var4x = var1x;
            ClientPlayerEntity var3x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            float var10000x = ((Entity)var3x).distanceTo((Entity)var4x);
            int var6x = -1532732969;
            AutoMineModule var5x = this.m$$Ioff8HkgqKwB66hdPTOzCiTeJlj6mFW2eIEd4jKEFxnXCXmB6cMaYUZIKGIpQTYiccBFJfRC0trTDbwYTeysmlnniZO0lR8Cf;
            float var10001 = var5x.m$$qWNXyvKdlQkfUm6Z0jA7Skg0TN8o7Y4VEXXTW4K8awVDUSMRefXxcKc6FN6gtfYnu9vFN3B76u6zulQrABREO9OLNLfJ2MooC(var6x);
            int var7x = 1073741824;
            if (var10000x <= var10001 + 2.0F) {
               AbstractClientPlayerEntity var9x = var1x;
               MioType0973 var8x = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
               if (!var8x.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA((PlayerEntity)var9x)) {
                  return true;
               }
            }
         }

         return false;
      };
      Stream var4 = var10000;
      var10000 = var4.filter(lambdaLocal5);
      Predicate<AbstractClientPlayerEntity> lambdaLocal7 = var1x -> {
         MioType0042 var2x = this.m$$Ioff8HkgqKwB66hdPTOzCiTeJlj6mFW2eIEd4jKEFxnXCXmB6cMaYUZIKGIpQTYiccBFJfRC0trTDbwYTeysmlnniZO0lR8Cf.m$$XVlJwMZo0GeHZunjmFkwzJ3bAEVDI9xfA7jmOhBZDwvp9WbKF5amam5vyeuXCPRnpdEhkfusEmp5YKwrk4mX5K4Bz3tcPNiCa;
         Boolean var3x = (Boolean)var2x.getValue();
         if (var3x) {
            int var5x = 369094740;
            AbstractClientPlayerEntity var4x = var1x;
            if (!MioType0342.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn((LivingEntity)var4x, var5x)) {
               return false;
            }
         }

         return true;
      };
      Stream var6 = var10000;
      var10000 = var6.filter(lambdaLocal7);
      Function<AbstractClientPlayerEntity, Float> lambdaLocal8 = var0 -> {
         ClientPlayerEntity var1x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         float var10000x = ((Entity)var1x).getYaw();
         int var3x = -1836670382;
         AbstractClientPlayerEntity var2x = var0;
         float var5x = MioType0626.m$$duGEGW4aAuF8ELv8D0Xkg2BHz0JW1ntY3F8yNprMUJz95OYYWr8sLAwYhKt5cfS9taEwTcIJjQQWOHBjLfNKjptMaIMSn791o((Entity)var2x, var3x)[0];
         float var4x = var10000x;
         float var6x = MathHelper.angleBetween(var4x, var5x);
         return var6x;
      };
      Comparator var10 = Comparator.comparing(lambdaLocal8);
      Stream var9 = var10000;
      Optional var15 = var9.min(var10);
      Object var12 = null;
      Optional var11 = var15;
      return (PlayerEntity)var11.orElse(var12);
   }

   public Box m$$DkoFkB6f560pYkrjzuWA1rnczGfxb5tKOccl1Uu1u7ercrjXvhf87cJz5RTCVun0Q11h4H2xvckzA5UpurwA5aKH2W79Jk4JD(PlayerEntity var1, int var2) {
      PlayerEntity var3 = var1;
      Box var10000 = ((Entity)var3).getBoundingBox();
      double var9;
      double var10001 = var9 = -MioType0725.m$$xKPTRfnvQ8e4cz8ltPsNjeMSRqX6qYDZAym2ckjvL1SuMNERu9ZP8Q9kJlUWkVk0WDxEd58tlgc3NilDUuOsy2cFNjylvGtAb;
      double var7 = 0.0;
      double var5 = var10001;
      Box var4 = var10000;
      var10000 = var4.expand(var5, var7, var9);
      PlayerEntity var11 = var1;
      double var13 = ((Entity)var11).getY();
      Box var12 = var10000;
      return var12.withMaxY(var13);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
