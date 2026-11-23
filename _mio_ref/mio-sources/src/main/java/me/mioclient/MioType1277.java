package me.mioclient;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;
import me.mioclient.portable.NativeBridge;
import net.minecraft.block.BlockState;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.s2c.play.BlockBreakingProgressS2CPacket;
import net.minecraft.network.packet.s2c.play.BlockUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkDeltaUpdateS2CPacket;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.thread.ThreadExecutor;
import net.minecraft.world.World;

public final class MioType1277 implements MioContract1416 {
   private static SpeedMineModule m$$a9ry39ut9zKT22RT2AfjdfNSHCwrLmL4EhqPZYPsy8dTHScUEvCmiLCggIby5tSjz926BWiCKgmhRfOuMlaUqOWhd2gjA9Ul8;
   private static ItemStack m$$NyosXzmUPkq0fDs5IijkrQBLArHYmjPl5D0vktVg1wKw9t7q4fbarr3OGLdoNLtQliy7yVecPJrZPMAzyENvUAk1SCyNsr6EB;
   private final List m$$IYJUPblolkiwqHLD8G8eBSHHJbC0KEeEMYsnn9vfaxCsLjPqS6IZc9XfahkiT9H2B4k0HdwMssKL9vkoABnlgENFO0TRmNCgk;

   public MioType1277() {
      ArrayList var1 = new ArrayList();
      this.m$$IYJUPblolkiwqHLD8G8eBSHHJbC0KEeEMYsnn9vfaxCsLjPqS6IZc9XfahkiT9H2B4k0HdwMssKL9vkoABnlgENFO0TRmNCgk = Collections.synchronizedList(var1);
      MioType1277 var3 = this;
      MioType0280 var2 = m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z;
      var2.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(var3);
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
      List var10000 = this.m$$IYJUPblolkiwqHLD8G8eBSHHJbC0KEeEMYsnn9vfaxCsLjPqS6IZc9XfahkiT9H2B4k0HdwMssKL9vkoABnlgENFO0TRmNCgk;
      Predicate<MioType1100> lambdaLocal9 = MioType1100::m$$gMk9vgyCp2qMiEdGAUxVMuvXINsxxdThVVjZNv80NzQQRQUIX4K370jBZnRsaccgNcArXvZlUaveiwyvZKGjmbjinpNitgj0Z;
      List var8 = var10000;
      var8.removeIf(lambdaLocal9);
      List var10 = this.m$$IYJUPblolkiwqHLD8G8eBSHHJbC0KEeEMYsnn9vfaxCsLjPqS6IZc9XfahkiT9H2B4k0HdwMssKL9vkoABnlgENFO0TRmNCgk;
      Iterator var2 = var10.iterator();

      while (true) {
         Iterator var11 = var2;
         if (!var11.hasNext()) {
            return;
         }

         Iterator var12 = var2;
         MioType1100 var3 = (MioType1100)var12.next();
         ClientWorld var75 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         int var14 = 1777232618;
         MioType1100 var13 = var3;
         BlockPos var16 = var13.m$$rDSJBqUU72n2PjTrZv9Trr9JgEkkhjkIB6nN02yNaYQNQFELRiwpqjgxmaYTJ1HjsDuKQQqgE8D0fs2HOYCBSviYxYjAOsnxQ(var14);
         ClientWorld var15 = var75;
         BlockState var4 = ((World)var15).getBlockState(var16);
         int var17 = 1709911912;
         ItemStack var76 = m$$AQA4Y5m5xKkyXXPcnzUZTAXQMPFY3GiqNuGSxvjkfZamPWf4hS4D8C9sukxfAIWPgMCk4zlSHgnRmFCC37xmpHpGnTiw0RHI8(var17);
         boolean var20 = true;
         BlockState var19 = var4;
         ItemStack var18 = var76;
         float var77 = (float)MioType1312.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var18, var19, var20
         );
         int var22 = -1817764069;
         MioType0431 var21 = MioClient.m$$i5MrzpqlNzjyKaoOoxk5d5Da0kJwUWpcfglBRpOpJX10E3WSU8OoG78xfxi0Xf8z5JZhPzogPsD9QQNZGZqAgAoFsj7IAsuOz;
         float var5 = var77 * var21.m$$EmfLpAxBcPKnQnQj7JTPSvbdBKW7hl3wZMjub63mqdpeUJEcXQNHJxylhqcY2dBRAjDsmawayOcXmowOAjBi8VJwjp6uYh94r(var22);
         SpeedMineModule var23 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
         if (var23.isToggled()) {
            int var25 = 590933574;
            MioType1100 var24 = var3;
            if (!var24.m$$9PMjC6Vumi0JrfOi1qcjsES34oWCVClXilscDzFoLuVwOgQM9oUgAEpc7c2eIYMAM2x5KIsapkexJgKFOcc3mitKXHrN26uXF(var25)) {
               MioType0042 var26 = ((SpeedMineModule)NativeBridge.module(SpeedMineModule.class)).m$$YJcUwwZy2Q7zrjW7kQ8j3G8F2FMLXwFF7lSUTOdh1Dthi04MbqSU5gQzwCDHpPKouR5jwgv7MQNmhhy05hs6SoV7jP05qXaDq;
               Float var27 = (Float)var26.getValue();
               var5 /= var27;
            }
         }

         int var29 = 1777232618;
         MioType1100 var28 = var3;
         BlockPos var30 = var28.m$$rDSJBqUU72n2PjTrZv9Trr9JgEkkhjkIB6nN02yNaYQNQFELRiwpqjgxmaYTJ1HjsDuKQQqgE8D0fs2HOYCBSviYxYjAOsnxQ(var29);
         if (MioType1312.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var30)) {
            int var32 = -1955594539;
            MioType1100 var31 = var3;
            int var10001 = var31.m$$gIQxzYnCyl2GBsGPB4NS7YtvHgdFH9ex8aEluumZXgYpf0nCTe4qllCmB1xHr1V8EcD9WfN1xacIfOIbWKEIZUujoQvbsDudA(var32);
            byte var34 = 1;
            int var33 = var10001;
            var5 *= Math.max(var33, var34);
            int var37 = 1533326903;
            byte var36 = 0;
            MioType1100 var35 = var3;
            var35.m$$uQVXs8br23FlfWBdKBcbvwlHmZ8gzOwrTUETvyoeL8V5TVHCk4ZAZgmLzYTjr77v9rl7s0HalgfR7H8hZddzfRn1SDUFpwnuC(var36, var37);
         } else {
            var5 = 0.0F;
            int var39 = -1955594539;
            MioType1100 var38 = var3;
            int var83 = var38.m$$gIQxzYnCyl2GBsGPB4NS7YtvHgdFH9ex8aEluumZXgYpf0nCTe4qllCmB1xHr1V8EcD9WfN1xacIfOIbWKEIZUujoQvbsDudA(var39) + 1;
            int var42 = 1533326903;
            int var41 = var83;
            MioType1100 var40 = var3;
            var40.m$$uQVXs8br23FlfWBdKBcbvwlHmZ8gzOwrTUETvyoeL8V5TVHCk4ZAZgmLzYTjr77v9rl7s0HalgfR7H8hZddzfRn1SDUFpwnuC(var41, var42);
            int var44 = 446798026;
            MioType1100 var43 = var3;
            var43.m$$Dds228I1nTkGwLcDIA3IigdP3dj3RBXphFe6KpbMfwECL4G0IPuD3yx74Zu5XZ5Czj4scT3eVgxr74bQjmbIi7xzXIZ3lIGKf(var44);
         }

         MioType1100 var45 = var3;
         float var6 = var45.m$$sYrWZGkNLs1JUgSaY24hhpaeOrOwtSp5HIZVoO7EtKGTUj3bwmw0lV5wlw5gKjSgWnEdoFEwXOB2wzD1BUQLMmOY4ig4z7Lsf();
         float var7 = var6 + var5;
         int var48 = 243491423;
         float var47 = var7;
         MioType1100 var46 = var3;
         var46.m$$kvnhnDhhXPKHipQ2WIa8FW8terZl7HvBGIwKTTODQbeotMYQfX9sXLEMBNlASpOHUJiJi7rhWP19iTNJazvWQBKNj1F7Yq8Tt(var47, var48);
         double var78 = var7;
         long var49 = 4607182418800017408L;
         double var53 = 1.0;
         double var51 = var78;
         if (Math.min(var51, var53) > var6) {
            int var56 = -1234219473;
            MioType1100 var55 = var3;
            MioType0557 var79 = var55.m$$wQKXl78xAULYcyfWdgbCoeh0HmH9s2MhJltXW6mcQ9qApjr6sIzAZmHQeRt7Lc4Fhr2hpgquV3LyJMFoMp3fTFhssYrv71QV5(var56);
            int var58 = -1036018400;
            MioType0557 var57 = var79;
            var57.reset(var58);
         }

         double var80 = var7;
         long var59 = 4605380978949069210L;
         if (var80 >= 0.8) {
            int var62 = -1809587152;
            MioType1100 var61 = var3;
            if (!var61.m$$sYTHBq1O48Rlc29UgZSpy6bkeJQ5BC32tpMqMww4nqVMLGbzsUkwsbCFleiIHj0CGjUGdzmabKb4go2ZYfZbThCpHSyGIvNBL(var62)) {
               int var64 = -1234219473;
               MioType1100 var63 = var3;
               MioType0557 var81 = var63.m$$wQKXl78xAULYcyfWdgbCoeh0HmH9s2MhJltXW6mcQ9qApjr6sIzAZmHQeRt7Lc4Fhr2hpgquV3LyJMFoMp3fTFhssYrv71QV5(var64);
               int var68 = -1642444778;
               long var66 = 150L;
               MioType0557 var65 = var81;
               if (!var65.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var66, var68)) {
                  MioType0406 var82 = MioClient.m$$FJxmcmkBHpodLdRLCa4VqVbos8mkceZMCATI7nANyaBhe0eiwx8qWP69CybjbkUqevo1gzz1x5Ex01RQ4npWc4ONc1iRWER7b;
                  int var70 = 1777232618;
                  MioType1100 var69 = var3;
                  BlockPos var84 = var69.m$$rDSJBqUU72n2PjTrZv9Trr9JgEkkhjkIB6nN02yNaYQNQFELRiwpqjgxmaYTJ1HjsDuKQQqgE8D0fs2HOYCBSviYxYjAOsnxQ(var70);
                  int var73 = 1271561263;
                  BlockPos var72 = var84;
                  MioType0406 var71 = var82;
                  var71.m$$IzxcqkpClb8Znlv4jJPsTXKy04vCFgMkaBfmaloOmh91rQYi68ZafUsmGvgvjcdiuck65TUY9MXagqnqjHV2JFZ1PDmEcSaYg(var72, var73);
               }
            }
         }
      }
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType1552.MioType1554 var1) {
      MioType1552.MioType1554 var4 = var1;
      if (var4.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof BlockBreakingProgressS2CPacket var2
         )
       {
         MinecraftClient var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
         Runnable var6 = () -> {
            BlockBreakingProgressS2CPacket var2x = var2;
            if (var2x.getProgress() >= 0) {
               BlockBreakingProgressS2CPacket var3 = var2;
               if (var3.getProgress() <= 10) {
                  BlockBreakingProgressS2CPacket var4x = var2;
                  BlockPos var10001x = var4x.getPos();
                  BlockBreakingProgressS2CPacket var5x = var2;
                  int var8x = var5x.getEntityId();
                  BlockPos var7x = var10001x;
                  MioType1277 var6x = this;
                  var6x.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var7x, var8x);
               }
            }
         };
         MinecraftClient var5 = var10000;
         ((ThreadExecutor)var5).execute(var6);
      }

      MioType1552.MioType1554 var7 = var1;
      if (var7.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof BlockUpdateS2CPacket var17) {
         BlockUpdateS2CPacket var8 = var17;
         BlockState var9 = var8.getState();
         if (((AbstractBlockState)var9).isAir()) {
            BlockUpdateS2CPacket var10 = var17;
            BlockPos var10001 = var10.getPos();
            int var13 = -889703830;
            BlockPos var12 = var10001;
            MioType1277 var11 = this;
            var11.m$$opLjay2jCOjhnIW0BQoTya8UaWqJQLWKDJr0VeaP3HqkHTFsuYXyKoV9rAyQnF2btoxj3AboEkCvVsibbXNB8SIhoGkHrm9hc(var12, var13);
         }
      }

      MioType1552.MioType1554 var14 = var1;
      if (var14.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof ChunkDeltaUpdateS2CPacket var18
         )
       {
         BiConsumer<BlockPos, BlockState> lambdaLocal16 = (var1x, var2x) -> {
            BlockState var3 = var2x;
            if (((AbstractBlockState)var3).isAir()) {
               int var6x = -889703830;
               BlockPos var5x = var1x;
               MioType1277 var4x = this;
               var4x.m$$opLjay2jCOjhnIW0BQoTya8UaWqJQLWKDJr0VeaP3HqkHTFsuYXyKoV9rAyQnF2btoxj3AboEkCvVsibbXNB8SIhoGkHrm9hc(var5x, var6x);
            }
         };
         ChunkDeltaUpdateS2CPacket var15 = var18;
         var15.visitUpdates(lambdaLocal16);
      }
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1574 var1) {
      List var2 = this.m$$IYJUPblolkiwqHLD8G8eBSHHJbC0KEeEMYsnn9vfaxCsLjPqS6IZc9XfahkiT9H2B4k0HdwMssKL9vkoABnlgENFO0TRmNCgk;
      var2.clear();
   }

   private void m$$opLjay2jCOjhnIW0BQoTya8UaWqJQLWKDJr0VeaP3HqkHTFsuYXyKoV9rAyQnF2btoxj3AboEkCvVsibbXNB8SIhoGkHrm9hc(BlockPos var1, int var2) {
      MinecraftClient var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
      Runnable var4 = () -> {
         List var4x = this.m$$IYJUPblolkiwqHLD8G8eBSHHJbC0KEeEMYsnn9vfaxCsLjPqS6IZc9XfahkiT9H2B4k0HdwMssKL9vkoABnlgENFO0TRmNCgk;
         Iterator var2x = var4x.iterator();

         while (true) {
            Iterator var5 = var2x;
            if (!var5.hasNext()) {
               return;
            }

            Iterator var6 = var2x;
            MioType1100 var3x = (MioType1100)var6.next();
            int var8 = 1777232618;
            MioType1100 var7 = var3x;
            if (var1.equals(var7.m$$rDSJBqUU72n2PjTrZv9Trr9JgEkkhjkIB6nN02yNaYQNQFELRiwpqjgxmaYTJ1HjsDuKQQqgE8D0fs2HOYCBSviYxYjAOsnxQ(var8))) {
               MioType0042 var9 = ((SpeedMineModule)NativeBridge.module(SpeedMineModule.class)).m$$hVrmgElQK0sbEd9Dp79SNqMzaaqEhZ1gu7IDxT3jqHV3OrORTJNUwErnv9YdnhC8CtoGrAzO9TQNuZ6baBj88zSkI96UwCefE;
               if (var9.getValue() != MioEnum1507.INSTANT) {
                  int var12 = 243491423;
                  float var11 = 0.0F;
                  MioType1100 var10 = var3x;
                  var10.m$$kvnhnDhhXPKHipQ2WIa8FW8terZl7HvBGIwKTTODQbeotMYQfX9sXLEMBNlASpOHUJiJi7rhWP19iTNJazvWQBKNj1F7Yq8Tt(var11, var12);
                  int var15 = 1533326903;
                  byte var14 = 0;
                  MioType1100 var13 = var3x;
                  var13.m$$uQVXs8br23FlfWBdKBcbvwlHmZ8gzOwrTUETvyoeL8V5TVHCk4ZAZgmLzYTjr77v9rl7s0HalgfR7H8hZddzfRn1SDUFpwnuC(var14, var15);
               }

               int var17 = -424130903;
               MioType1100 var16 = var3x;
               var16.m$$MmnYF5FUHUW4pYQxiOVicjP6m5DwMoMzceg0cO1GZpLYFBs4YWMqy3aYIBmebg0wuv3v3M7Gkm9X01wlMT3hBt1hgw9TTaS7Q(var17);
               int var19 = -1234219473;
               MioType1100 var18 = var3x;
               MioType0557 var10000x = var18.m$$wQKXl78xAULYcyfWdgbCoeh0HmH9s2MhJltXW6mcQ9qApjr6sIzAZmHQeRt7Lc4Fhr2hpgquV3LyJMFoMp3fTFhssYrv71QV5(var19);
               int var21 = -1036018400;
               MioType0557 var20 = var10000x;
               var20.reset(var21);
            }
         }
      };
      MinecraftClient var3 = var10000;
      ((ThreadExecutor)var3).execute(var4);
   }

   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(BlockPos var1, int var2) {
      boolean var3 = false;
      boolean var4 = false;
      List var7 = this.m$$IYJUPblolkiwqHLD8G8eBSHHJbC0KEeEMYsnn9vfaxCsLjPqS6IZc9XfahkiT9H2B4k0HdwMssKL9vkoABnlgENFO0TRmNCgk;
      Iterator var5 = var7.iterator();

      while (true) {
         Iterator var8 = var5;
         if (!var8.hasNext()) {
            if (var3) {
               return;
            }

            boolean var10000;
            label33: {
               if (!var4) {
                  MioType0042 var16 = ((SpeedMineModule)NativeBridge.module(SpeedMineModule.class)).m$$mJw4MMIjo48eRllrUFq4OY1BuZz4acB4W5qCbqzktO8IVmu0pH5C1PnlXRRHVmCvUU0yNo7lb9c4mJIGKCztwu4oqXFyfhDRf;
                  Boolean var17 = (Boolean)var16.getValue();
                  if (var17) {
                     var10000 = true;
                     break label33;
                  }
               }

               var10000 = false;
            }

            boolean var23 = var10000;
            List var24 = this.m$$IYJUPblolkiwqHLD8G8eBSHHJbC0KEeEMYsnn9vfaxCsLjPqS6IZc9XfahkiT9H2B4k0HdwMssKL9vkoABnlgENFO0TRmNCgk;
            Predicate<MioType1100> lambdaLocal19 = var2x -> {
               int var4x = 590933574;
               MioType1100 var3x = var2x;
               if (!var3x.m$$9PMjC6Vumi0JrfOi1qcjsES34oWCVClXilscDzFoLuVwOgQM9oUgAEpc7c2eIYMAM2x5KIsapkexJgKFOcc3mitKXHrN26uXF(var4x)) {
                  int var6x = 1777232618;
                  MioType1100 var5x = var2x;
                  if (var5x.m$$rDSJBqUU72n2PjTrZv9Trr9JgEkkhjkIB6nN02yNaYQNQFELRiwpqjgxmaYTJ1HjsDuKQQqgE8D0fs2HOYCBSviYxYjAOsnxQ(var6x).equals(var1)) {
                     return true;
                  }

                  int var8x = -1998809486;
                  MioType1100 var7x = var2x;
                  if (var7x.getEntityId(var8x) == var2) {
                     return true;
                  }
               }

               return false;
            };
            List var18 = var24;
            var18.removeIf(lambdaLocal19);
            BlockPos var20 = var1;
            if (MioType1312.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var20)) {
               List var25 = this.m$$IYJUPblolkiwqHLD8G8eBSHHJbC0KEeEMYsnn9vfaxCsLjPqS6IZc9XfahkiT9H2B4k0HdwMssKL9vkoABnlgENFO0TRmNCgk;
               MioType1100 var22 = new MioType1100(var2, var1, var23);
               List var21 = var25;
               var21.add(var22);
            }

            return;
         }

         Iterator var9 = var5;
         MioType1100 var6 = (MioType1100)var9.next();
         int var11 = -1998809486;
         MioType1100 var10 = var6;
         if (var10.getEntityId(var11) == var2) {
            int var13 = 1777232618;
            MioType1100 var12 = var6;
            if (var12.m$$rDSJBqUU72n2PjTrZv9Trr9JgEkkhjkIB6nN02yNaYQNQFELRiwpqjgxmaYTJ1HjsDuKQQqgE8D0fs2HOYCBSviYxYjAOsnxQ(var13).equals(var1)) {
               var3 = true;
            }

            int var15 = 590933574;
            MioType1100 var14 = var6;
            if (var14.m$$9PMjC6Vumi0JrfOi1qcjsES34oWCVClXilscDzFoLuVwOgQM9oUgAEpc7c2eIYMAM2x5KIsapkexJgKFOcc3mitKXHrN26uXF(var15)) {
               var4 = true;
            }
         }
      }
   }

   public float m$$lGuulQ6vEza3s83gVqtV7SGSP3ZUVakhu5bJzZV1MYjZUegL6HA8dsQ1X5IA6hLsYMF32lRku8AEHhwmDKzo15BLUdynLAONx(BlockPos var1, int var2) {
      BlockPos var3 = var1;
      if (!MioType1312.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var3)) {
         return 0.0F;
      }

      List var4 = this.m$$IYJUPblolkiwqHLD8G8eBSHHJbC0KEeEMYsnn9vfaxCsLjPqS6IZc9XfahkiT9H2B4k0HdwMssKL9vkoABnlgENFO0TRmNCgk;
      Stream var10000 = var4.stream();
      Predicate<MioType1100> lambdaLocal6 = var1x -> {
         int var3x = 1777232618;
         MioType1100 var2x = var1x;
         return var2x.m$$rDSJBqUU72n2PjTrZv9Trr9JgEkkhjkIB6nN02yNaYQNQFELRiwpqjgxmaYTJ1HjsDuKQQqgE8D0fs2HOYCBSviYxYjAOsnxQ(var3x).equals(var1);
      };
      Stream var5 = var10000;
      var10000 = var5.filter(lambdaLocal6);
      Function<MioType1100, Float> lambdaLocal8 = MioType1100::m$$sYrWZGkNLs1JUgSaY24hhpaeOrOwtSp5HIZVoO7EtKGTUj3bwmw0lV5wlw5gKjSgWnEdoFEwXOB2wzD1BUQLMmOY4ig4z7Lsf;
      Stream var7 = var10000;
      Stream var9 = var7.map(lambdaLocal8);
      Optional var15 = var9.findAny();
      float var10 = 0.0F;
      Float var12 = var10;
      Optional var11 = var15;
      Float var13 = ((java.lang.Float) (java.lang.Object) (var11.orElse(var12)));
      return var13;
   }

   public List m$$MRSGAPe6FgxC9aofWcnZAArsTwxgj53WTmapXVe9430tD7IHi2eqyg9PO9R1zGYrDzlD7BuDajYBc4Hj0O2tCsUcqUKll29zT(int var1) {
      return this.m$$IYJUPblolkiwqHLD8G8eBSHHJbC0KEeEMYsnn9vfaxCsLjPqS6IZc9XfahkiT9H2B4k0HdwMssKL9vkoABnlgENFO0TRmNCgk;
   }

   private static ItemStack m$$AQA4Y5m5xKkyXXPcnzUZTAXQMPFY3GiqNuGSxvjkfZamPWf4hS4D8C9sukxfAIWPgMCk4zlSHgnRmFCC37xmpHpGnTiw0RHI8(int var0) {
      if (m$$NyosXzmUPkq0fDs5IijkrQBLArHYmjPl5D0vktVg1wKw9t7q4fbarr3OGLdoNLtQliy7yVecPJrZPMAzyENvUAk1SCyNsr6EB == null) {
         m$$NyosXzmUPkq0fDs5IijkrQBLArHYmjPl5D0vktVg1wKw9t7q4fbarr3OGLdoNLtQliy7yVecPJrZPMAzyENvUAk1SCyNsr6EB = new ItemStack(Items.NETHERITE_PICKAXE);
         ItemStack var10000 = m$$NyosXzmUPkq0fDs5IijkrQBLArHYmjPl5D0vktVg1wKw9t7q4fbarr3OGLdoNLtQliy7yVecPJrZPMAzyENvUAk1SCyNsr6EB;
         RegistryKey var1 = Enchantments.EFFICIENCY;
         RegistryEntry var10001 = MioType1060.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1);
         int var2 = -354631317;
         int var10002 = (Integer.reverseBytes(var2) ^ var0 - 37) + 43 << 16;
         int var3 = -354631317;
         int var4 = (var10002 | (Integer.reverseBytes(var3) ^ var0 - 37) + 43 >>> 16) ^ -1479274966;
         int var7 = Integer.reverse(var4) - 37;
         RegistryEntry var6 = var10001;
         ItemStack var5 = var10000;
         var5.addEnchantment(var6, var7);
      }

      return m$$NyosXzmUPkq0fDs5IijkrQBLArHYmjPl5D0vktVg1wKw9t7q4fbarr3OGLdoNLtQliy7yVecPJrZPMAzyENvUAk1SCyNsr6EB;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
