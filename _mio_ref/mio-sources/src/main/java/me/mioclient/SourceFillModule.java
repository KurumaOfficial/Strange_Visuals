package me.mioclient;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.minecraft.block.Block;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.fluid.FlowableFluid;
import net.minecraft.fluid.Fluid;
import net.minecraft.fluid.FluidState;
import net.minecraft.fluid.Fluids;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public final class SourceFillModule extends Module {
   private static AntiCheatModule m$$5evLKiM5y96XI5HMoSnzd7Q07Imi9Jcuq0o9x0rFIqFZ6WzGU1B2o95n1igcALsVlx8s2GyuRLWEu7bmtVATlKxAD2gwFjHON;
   private MioType0042 m$$0s5BpqmhAiFcQTOmBHGYERZBMVq1bVWXgyCqPTf2eL24D4s0L6AHDRqmScU0Ge91keYsu4yvxNhVdp20r2g34GnTt0NjSSg7D;
   private MioType0042 m$$6YAXkV6jAXfhe5fvkN9SvX8zTFwZrUCns7WGDRhArKWYHUWIdW8Tj4V063zmO5lrYHkdozBnSowL0TvpmknDGwSmkJVJ0XZe4;
   private MioType0042 m$$Lx8NACNledym11wIxVlWDOhTM4FtcAtnu5N5ZLK18xxUc6pnRTZ86TQ4cDwMyG7QwYc33BPXjbS6gQHba675p5Vipc4GMHHxU;
   private MioType0042 m$$CLGWWoVyAVNfWOpP8Dueenguf1Z3j2ZZELweTnc6xT1FdCyzV1uJyExlu4eAVhQboWwxlXGsYfq9TGQu4Yzn8The9DRFZj6pd;
   private MioType0042 m$$yiMrd8tZRgQCiCqcsK6zc0b1uxOM8c8ucgA2w6bSgGJccZMEaegz0Yl2jCHA04Py54CIp0Q44qtf5YKHI5D9gppv0Q8EKZzx8;
   private MioType0042 m$$wgse1Fu8LwShhDkYZQlpoYcpLYXvSaxn0uFvCZ3uHz3s3vQN5kSGKowgj6PQG57ClhSfMvUlrgNAIbFk9PKDVQkmRAJavPZdQ;
   private MioType0042 m$$15BuCqInBWQZaVHsmaYBn3ztLX8IH9mRxCah2elVtsBw2cZDqlk2GgbMbb72exfMHqDKFLy0lzEuULkP6vV12tS5BneopcXvN;
   private MioType0042 m$$eK8DrO57NQ64WqTGQEYKv13UXXIpvzrZTb4tawQ3wXiOurqVQ6W3kDke2WJfSl2CwfJVE0Y1lMjPcMOPe6Xuo6Xfw5cP7bY1d;
   private MioType0042 m$$oIwm2I3m3XHUCOO4GCKwUIjYXJluubnPamHb5u5YRogCAGYP5bqgQwkioUVtIkKnPNASvu6ZxpSOMwQn8O4EwNhbjRkRVZZaX;
   private MioType0042 m$$TVYcRBfcCdWrhzM6LbtBTp70x0IgSEDrPtRZEDnp7MXrxginrEXYOUiW2M4IHn9MVEbqAxbNeRMzcQME1In9f9OhzJNHuKCp1;
   private MioType0042 m$$k629PxGKUyN6TMMBqsIQM1ybtKWmk9jXkhIxNwdlKjPvXzcXUv7WHLMs9N60rZH34SKPyCHtFvY57G7IpLPgUV9hLS9N8bALG;
   private MioType0042 m$$l8A6YgnKGhEZNWhO9L1FfuDe27tZpZJe87yEacuZPxsi7lg6boUgIBLsFQS4nnyEEBvsw47X0zZ7XIfna0KIfssxQHgYqq7Eq;
   private MioType0042 m$$9S6No3htiRILUbIeQonZ5Obtv5fNSoIZmwC0fHhDSxZFBIZX6ZZNWNlVH945B7oCqOwigwAdIbGdFee4pmFw1SDgLyGCICldL;
   private MioType0042 m$$eIpZfBP3x3dWpOd7MIRq386HhbxmNMttIGc9s2A1LUhUWUAioqNY11Uz9RAbkOxxN6P5X1SJ0Z4G5V9H6npN1zMOsM9gyXwjc;
   private MioType0042 m$$krWSgFB1mqlE6iTUZChDp2TfQbkZY8NW7IuZAo0OUxvsfmMSZo9JDrmo9OSvfGKkzTLbBFyxaK9TwStnkeFrgYYFuAg4h8n03;
   private final Map m$$fWtGDKerwYzPuKFTz1EcJaPoi19piQQGy6y3PcRmCFXzwu6NPBgwOPZ9sp5MkWXjRTTO43dsygeMEByMLidnxC4OXXUIXNe35;
   private final MioType0557 m$$ZsgiacAbcqwesphQxvvRYtBcVzB6ebxOW3xeG3iwtC0wBp4fh3lEAXQIoqYXSk9YaWF1wwCUpurNUPo0cYLqtjJU0YBxLptli;
   private boolean m$$5rfs3dnCOyWpG3kmfCmOVPRWJNnPgu1qHIOZahYpHx2GHD3kIwvwXDeMnaFDWGg7gYVP93W5ranrudEcr4gSN0RsR6Mv7hVmj;
   private boolean m$$Qn5vdy8a2h7YVHyEyzlGwRzIKJqYSv3ag9UDfGEgb20AGjdqNxpDrSZQqO0BFePtvTuYFfwYZrF2x6CdbMdCS3KzCq9xUz1VW;

   public SourceFillModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.PLAYER);
      SourceFillModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$fWtGDKerwYzPuKFTz1EcJaPoi19piQQGy6y3PcRmCFXzwu6NPBgwOPZ9sp5MkWXjRTTO43dsygeMEByMLidnxC4OXXUIXNe35 = new HashMap();
      this.m$$ZsgiacAbcqwesphQxvvRYtBcVzB6ebxOW3xeG3iwtC0wBp4fh3lEAXQIoqYXSk9YaWF1wwCUpurNUPo0cYLqtjJU0YBxLptli = new MioType0557();
      MioType0093 var10000 = MioClient.m$$tn3qOUlrze9I3dIhS9u0kEUKL4AARWSwIgvd7I5nJPj8mHtDkL95ygNaabAKESjADPYQELC3zzqiSAO2deulWxG2GQ63v3NsE;
      MioType0093.MioType0094 var10001 = new MioType0093.MioType0094(
         this,
         this.m$$9S6No3htiRILUbIeQonZ5Obtv5fNSoIZmwC0fHhDSxZFBIZX6ZZNWNlVH945B7oCqOwigwAdIbGdFee4pmFw1SDgLyGCICldL,
         this.m$$eIpZfBP3x3dWpOd7MIRq386HhbxmNMttIGc9s2A1LUhUWUAioqNY11Uz9RAbkOxxN6P5X1SJ0Z4G5V9H6npN1zMOsM9gyXwjc
      );
      MioType0042 var3 = this.m$$krWSgFB1mqlE6iTUZChDp2TfQbkZY8NW7IuZAo0OUxvsfmMSZo9JDrmo9OSvfGKkzTLbBFyxaK9TwStnkeFrgYYFuAg4h8n03;
      MioType0093.MioType0094 var2 = var10001;
      MioType0093.MioType0094 var4 = var2.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3);
      MioType0093.MioType0095 var6 = var4.m$$dnVuntGAml6RUBwoTloqFV0VUlB8DhzLPggwKgKMEH67Ly6iiqnz349vZynbLYX6TLXd3EBuWsgFJJQOcmE4XwuRllHWzEjjH();
      MioType0093 var5 = var10000;
      var5.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var6);
      MioType0042 var10 = this.m$$6YAXkV6jAXfhe5fvkN9SvX8zTFwZrUCns7WGDRhArKWYHUWIdW8Tj4V063zmO5lrYHkdozBnSowL0TvpmknDGwSmkJVJ0XZe4;
      Predicate<Set> var11 = var1x -> {
         MioType0042 var2x = this.m$$0s5BpqmhAiFcQTOmBHGYERZBMVq1bVWXgyCqPTf2eL24D4s0L6AHDRqmScU0Ge91keYsu4yvxNhVdp20r2g34GnTt0NjSSg7D;
         MioEnum1089 var3x = (MioEnum1089)var2x.getValue();
         return var3x.m$$PxFxSvRuH7Jspd5eabaQvwr9u0drhfpIJioLAVqxjNTYbVn0CPoqkEfTnJ4CZFfhXhPwq7vXtdBYrSb4kyu4TtAg0nIgrrEbU();
      };
      int var9 = 462569197;
      Predicate<Set> lambdaLocal8 = var11;
      MioType0042 var7 = var10;
      var7.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(lambdaLocal8, var9);
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType0516 var1) {
      this.m$$5rfs3dnCOyWpG3kmfCmOVPRWJNnPgu1qHIOZahYpHx2GHD3kIwvwXDeMnaFDWGg7gYVP93W5ranrudEcr4gSN0RsR6Mv7hVmj = false;
      MioType0557 var10000 = this.m$$ZsgiacAbcqwesphQxvvRYtBcVzB6ebxOW3xeG3iwtC0wBp4fh3lEAXQIoqYXSk9YaWF1wwCUpurNUPo0cYLqtjJU0YBxLptli;
      MioType0042 var8 = this.m$$yiMrd8tZRgQCiCqcsK6zc0b1uxOM8c8ucgA2w6bSgGJccZMEaegz0Yl2jCHA04Py54CIp0Q44qtf5YKHI5D9gppv0Q8EKZzx8;
      Integer var9 = (Integer)var8.getValue();
      long var10001 = var9.intValue();
      int var13 = -1642444778;
      long var11 = var10001;
      MioType0557 var10 = var10000;
      if (var10.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var11, var13)) {
         ClientPlayerEntity var14 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         PlayerInventory var15 = ((PlayerEntity)var14).getInventory();
         int var2 = var15.getSelectedSlot();
         Predicate<ItemStack> var47 = this::m$$bIh7Z2iw22RIXQNqmDPtFeV5v50AxFxGJ3Udqi7PwsfEQyuctyrHQMdJ5vMbSKYQLH16rJOT6SPQNGle7YjADjD4imCg3WXgq;
         boolean var17 = false;
         Predicate<ItemStack> lambdaLocal16 = var47;
         MioType1253.MioType1254 var3 = MioType1253.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
            lambdaLocal16, var17
         );
         MioType1253.MioType1254 var18 = var3;
         if (var18.m$$ZH20gWjdxubCOv4I14QKY2SugEl4bm03pL8PbmjNVjAxnaQKDz6gkaQKRFU8ktNJA3LrnDogJGXFyKhDsjNqxBuOokHCdI95S()) {
            Map var19 = this.m$$fWtGDKerwYzPuKFTz1EcJaPoi19piQQGy6y3PcRmCFXzwu6NPBgwOPZ9sp5MkWXjRTTO43dsygeMEByMLidnxC4OXXUIXNe35;
            Set var48 = var19.entrySet();
            Predicate<Entry> lambdaLocal21 = var0 -> {
               long var10000x = System.currentTimeMillis();
               Entry var1x = var0;
               Long var2x = (Long)var1x.getValue();
               return var10000x > var2x;
            };
            Set var20 = var48;
            var20.removeIf(lambdaLocal21);
            int var23 = 570826060;
            SourceFillModule var22 = this;
            List var4 = var22.m$$89HPuUHnQdVfYcTcWpPHxsuYDFi2aGeMIZhdAeY9mFxUZjNBVIK7ZGIFw6dMGZnWf0eYavfI8JgaiQ2XBfpO3s1ehD2Oc5wBY(var23);
            List var24 = var4;
            if (!var24.isEmpty()) {
               int var5 = 0;
               MioType1253.MioType1254 var25 = var3;
               MioType1253.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var25);
               List var26 = var4;
               Iterator var6 = var26.iterator();

               while (true) {
                  Iterator var27 = var6;
                  if (!var27.hasNext()) {
                     break;
                  }

                  Iterator var28 = var6;
                  BlockPos var7 = (BlockPos)var28.next();
                  MioType0042 var29 = this.m$$wgse1Fu8LwShhDkYZQlpoYcpLYXvSaxn0uFvCZ3uHz3s3vQN5kSGKowgj6PQG57ClhSfMvUlrgNAIbFk9PKDVQkmRAJavPZdQ;
                  Integer var30 = (Integer)var29.getValue();
                  if (var5 >= var30) {
                     break;
                  }

                  int var33 = 1907429402;
                  BlockPos var32 = var7;
                  SourceFillModule var31 = this;
                  if (!var31.m$$kkG31uJo2o2sIldInlnfMoMUHT8lKH8FwaQKlC8pH6KlzIJCBkMFs9TqusNfFif6ijWZ6vmvwnxiAmqnZqnHSNb4qysWRhaSG(var32, var33)) {
                     MioType1253.MioType1254 var34 = var3;
                     ItemStack var49 = var34.m$$KN3KLxV2FoDnDIC0sgcn6chnVfM0OhazlrsBRb4hrvOL1EPFXtafmL6qnVXJ912ha73U313lmrA0HwUX8DHXx9AIM1UDvLNxV();
                     Item var36 = Items.SPONGE;
                     ItemStack var35 = var49;
                     if (var35.isOf(var36)) {
                        continue;
                     }
                  }

                  MioType1253.MioType1254 var39 = var3;
                  BlockPos var38 = var7;
                  SourceFillModule var37 = this;
                  if (var37.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var38, var39)) {
                     int var41 = -1036018400;
                     MioType0557 var40 = this.m$$ZsgiacAbcqwesphQxvvRYtBcVzB6ebxOW3xeG3iwtC0wBp4fh3lEAXQIoqYXSk9YaWF1wwCUpurNUPo0cYLqtjJU0YBxLptli;
                     var40.reset(var41);
                     var5++;
                  }
               }

               int var43 = 1979165453;
               SourceFillModule var42 = this;
               if (var42.m$$8ZNwmoXA32xF4QPNzBMOmShrk4J4N5JouCYBBx4z8LCvWFTSEhbGch1vC6hX0w5Dv57JsrIeYSgQJv8LeRY5lA5O1qJs7mSzf(var43)) {
                  int var44 = 711019043;
                  MioType1000.m$$p7eYc2pLpP9ZQhtg1T3K2MtmeVdFhcNWaefipc9eLXXBFRjUjFqzXDiWg8cf4qa668gHbpTO3ymSmX5ZuOESHUNtuMrENWICS(var44);
               }

               MioType1253.MioType1254 var46 = var3;
               int var45 = var2;
               MioType1253.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var45, var46);
            }
         }
      }
   }

   private boolean m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
      BlockPos var1, MioType1253.MioType1254 var2
   ) {
      int var7 = -377772978;
      BlockPos var6 = var1;
      Direction var3 = MioType1431.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(var6, var7);
      MioType0042 var8 = this.m$$15BuCqInBWQZaVHsmaYBn3ztLX8IH9mRxCah2elVtsBw2cZDqlk2GgbMbb72exfMHqDKFLy0lzEuULkP6vV12tS5BneopcXvN;
      Boolean var9 = (Boolean)var8.getValue();
      if (!var9 && var3 == null) {
         return false;
      }

      if (var3 == null) {
         this.m$$5rfs3dnCOyWpG3kmfCmOVPRWJNnPgu1qHIOZahYpHx2GHD3kIwvwXDeMnaFDWGg7gYVP93W5ranrudEcr4gSN0RsR6Mv7hVmj = true;
      }

      MioType1253.MioType1254 var10 = var2;
      Hand var4 = var10.c();
      int var12 = 1979165453;
      SourceFillModule var11 = this;
      if (var11.m$$8ZNwmoXA32xF4QPNzBMOmShrk4J4N5JouCYBBx4z8LCvWFTSEhbGch1vC6hX0w5Dv57JsrIeYSgQJv8LeRY5lA5O1qJs7mSzf(var12)
         && !this.m$$Qn5vdy8a2h7YVHyEyzlGwRzIKJqYSv3ag9UDfGEgb20AGjdqNxpDrSZQqO0BFePtvTuYFfwYZrF2x6CdbMdCS3KzCq9xUz1VW) {
         int var14 = 235895651;
         Hand var13 = var4;
         var4 = MioType0342.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var13, var14);
         int var15 = 711019043;
         MioType1000.m$$p7eYc2pLpP9ZQhtg1T3K2MtmeVdFhcNWaefipc9eLXXBFRjUjFqzXDiWg8cf4qa668gHbpTO3ymSmX5ZuOESHUNtuMrENWICS(var15);
         this.m$$Qn5vdy8a2h7YVHyEyzlGwRzIKJqYSv3ag9UDfGEgb20AGjdqNxpDrSZQqO0BFePtvTuYFfwYZrF2x6CdbMdCS3KzCq9xUz1VW = true;
      }

      MioType1253.MioType1254 var16 = var2;
      ItemStack var10000 = var16.m$$KN3KLxV2FoDnDIC0sgcn6chnVfM0OhazlrsBRb4hrvOL1EPFXtafmL6qnVXJ912ha73U313lmrA0HwUX8DHXx9AIM1UDvLNxV();
      Item var18 = Items.SPONGE;
      ItemStack var17 = var10000;
      if (var17.isOf(var18)) {
         Map var43 = this.m$$fWtGDKerwYzPuKFTz1EcJaPoi19piQQGy6y3PcRmCFXzwu6NPBgwOPZ9sp5MkWXjRTTO43dsygeMEByMLidnxC4OXXUIXNe35;
         long var19 = System.currentTimeMillis() + 2500L;
         Long var23 = var19;
         BlockPos var22 = var1;
         Map var21 = var43;
         var21.put(var22, var23);
      }

      MioType0042 var24 = this.m$$15BuCqInBWQZaVHsmaYBn3ztLX8IH9mRxCah2elVtsBw2cZDqlk2GgbMbb72exfMHqDKFLy0lzEuULkP6vV12tS5BneopcXvN;
      Boolean var25 = (Boolean)var24.getValue();
      boolean var10002 = var25;
      Hand var29 = var4;
      boolean var28 = var10002;
      Direction var27 = var3;
      BlockPos var26 = var1;
      MioType1431.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var26, var27, var28, var29);
      MioType0042 var30 = this.m$$eK8DrO57NQ64WqTGQEYKv13UXXIpvzrZTb4tawQ3wXiOurqVQ6W3kDke2WJfSl2CwfJVE0Y1lMjPcMOPe6Xuo6Xfw5cP7bY1d;
      Boolean var31 = (Boolean)var30.getValue();
      if (var31) {
         BlockPos var32 = var1;
         Vec3d var44 = var32.toCenterPos();
         Direction var34 = var3;
         Vec3d var33 = var44;
         float[] var5 = MioType0626.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var33, var34);
         byte var37 = 100;
         float[] var36 = var5;
         MioType0626 var35 = MioClient.m$$ieGRbQSaEAdBsNmw3w7A4ALxX5w9a2JvEvCRlvkpamfN2X03QKNgfT48RFX7lUPDeoldobdQHrXMiX2SKG2Vn7NvdluEJeIbN;
         var35.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var36, var37);
      }

      MioType0042 var38 = this.m$$l8A6YgnKGhEZNWhO9L1FfuDe27tZpZJe87yEacuZPxsi7lg6boUgIBLsFQS4nnyEEBvsw47X0zZ7XIfna0KIfssxQHgYqq7Eq;
      Boolean var39 = (Boolean)var38.getValue();
      if (var39) {
         BlockPos var42 = var1;
         SourceFillModule var41 = this;
         MioType0093 var40 = MioClient.m$$tn3qOUlrze9I3dIhS9u0kEUKL4AARWSwIgvd7I5nJPj8mHtDkL95ygNaabAKESjADPYQELC3zzqiSAO2deulWxG2GQ63v3NsE;
         var40.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var41, var42);
      }

      return true;
   }

   private List m$$89HPuUHnQdVfYcTcWpPHxsuYDFi2aGeMIZhdAeY9mFxUZjNBVIK7ZGIFw6dMGZnWf0eYavfI8JgaiQ2XBfpO3s1ehD2Oc5wBY(int var1) {
      ClientPlayerEntity var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Vec3d var10000 = ((Entity)var2).getEyePos();
      MioType0042 var3 = this.m$$Lx8NACNledym11wIxVlWDOhTM4FtcAtnu5N5ZLK18xxUc6pnRTZ86TQ4cDwMyG7QwYc33BPXjbS6gQHba675p5Vipc4GMHHxU;
      Float var4 = (Float)var3.getValue();
      float var6 = var4;
      Vec3d var5 = var10000;
      Stream var14 = MioType1312.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5, var6);
      Predicate<BlockPos> lambdaLocal8 = var1x -> {
         ClientWorld var10000x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         Predicate<FluidState> lambdaLocal4 = this::m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM;
         BlockPos var3x = var1x;
         ClientWorld var2x = var10000x;
         return ((World)var2x).testFluidState(var3x, lambdaLocal4);
      };
      Stream var7 = var14;
      Stream var15 = var7.filter(lambdaLocal8);
      Predicate<BlockPos> lambdaLocal10 = var0 -> {
         int var3x = 367800841;
         boolean var2x = true;
         BlockPos var1x = var0;
         return MioType1431.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var1x, var2x, var3x);
      };
      Stream var9 = var15;
      Stream var16 = var9.filter(lambdaLocal10);
      Predicate<BlockPos> lambdaLocal12 = this::m$$UFHktAeURm2p60FKzmLd8dpC6NzJvUI72c4oW4DbQJhy0XKHDjsEyMMu9Qd3vCz4h1ouzyqRvKAvkfZPFKyhZtmVRZ3xpj15F;
      Stream var11 = var16;
      Stream var13 = var11.filter(lambdaLocal12);
      return var13.toList();
   }

   private boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(FluidState var1) {
      FlowableFluid var3 = Fluids.LAVA;
      FluidState var2 = var1;
      if (var2.isOf((Fluid)var3)) {
         MioType0042 var4 = this.m$$k629PxGKUyN6TMMBqsIQM1ybtKWmk9jXkhIxNwdlKjPvXzcXUv7WHLMs9N60rZH34SKPyCHtFvY57G7IpLPgUV9hLS9N8bALG;
         Boolean var5 = (Boolean)var4.getValue();
         if (var5) {
            return true;
         }
      }

      FlowableFluid var7 = Fluids.WATER;
      FluidState var6 = var1;
      if (var6.isOf((Fluid)var7)) {
         MioType0042 var8 = this.m$$TVYcRBfcCdWrhzM6LbtBTp70x0IgSEDrPtRZEDnp7MXrxginrEXYOUiW2M4IHn9MVEbqAxbNeRMzcQME1In9f9OhzJNHuKCp1;
         Boolean var9 = (Boolean)var8.getValue();
         if (var9) {
            return true;
         }
      }

      return false;
   }

   private boolean m$$bIh7Z2iw22RIXQNqmDPtFeV5v50AxFxGJ3Udqi7PwsfEQyuctyrHQMdJ5vMbSKYQLH16rJOT6SPQNGle7YjADjD4imCg3WXgq(ItemStack var1) {
      ItemStack var4 = var1;
      if (var4.getItem() instanceof BlockItem var2) {
         MioType0042 var5 = this.m$$0s5BpqmhAiFcQTOmBHGYERZBMVq1bVWXgyCqPTf2eL24D4s0L6AHDRqmScU0Ge91keYsu4yvxNhVdp20r2g34GnTt0NjSSg7D;
         MioEnum1089 var10000 = (MioEnum1089)var5.getValue();
         BlockItem var6 = var2;
         Block var10001 = var6.getBlock();
         MioType0042 var9 = this.m$$6YAXkV6jAXfhe5fvkN9SvX8zTFwZrUCns7WGDRhArKWYHUWIdW8Tj4V063zmO5lrYHkdozBnSowL0TvpmknDGwSmkJVJ0XZe4;
         Block var8 = var10001;
         MioEnum1089 var7 = var10000;
         if (var7.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var8, var9)) {
            return true;
         }
      }

      return false;
   }

   private boolean m$$8ZNwmoXA32xF4QPNzBMOmShrk4J4N5JouCYBBx4z8LCvWFTSEhbGch1vC6hX0w5Dv57JsrIeYSgQJv8LeRY5lA5O1qJs7mSzf(int var1) {
      return false;
   }

   private boolean m$$UFHktAeURm2p60FKzmLd8dpC6NzJvUI72c4oW4DbQJhy0XKHDjsEyMMu9Qd3vCz4h1ouzyqRvKAvkfZPFKyhZtmVRZ3xpj15F(BlockPos var1) {
      BlockPos var4 = var1;
      MioEnum0791 var3 = MioEnum0791.X4;
      List var5 = var3.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var4);
      if (MioType1312.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5)) {
         return true;
      }

      ClientPlayerEntity var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Vec3d var2 = ((Entity)var6).getEyePos();
      BlockPos var7 = var1;
      Vec3d var9 = var7.toCenterPos();
      Vec3d var8 = var2;
      double var10000 = var8.distanceTo(var9);
      MioType0042 var10 = this.m$$CLGWWoVyAVNfWOpP8Dueenguf1Z3j2ZZELweTnc6xT1FdCyzV1uJyExlu4eAVhQboWwxlXGsYfq9TGQu4Yzn8The9DRFZj6pd;
      Float var11 = (Float)var10.getValue();
      return var10000 <= var11.floatValue();
   }

   private boolean m$$kkG31uJo2o2sIldInlnfMoMUHT8lKH8FwaQKlC8pH6KlzIJCBkMFs9TqusNfFif6ijWZ6vmvwnxiAmqnZqnHSNb4qysWRhaSG(BlockPos var1, int var2) {
      Map var7 = this.m$$fWtGDKerwYzPuKFTz1EcJaPoi19piQQGy6y3PcRmCFXzwu6NPBgwOPZ9sp5MkWXjRTTO43dsygeMEByMLidnxC4OXXUIXNe35;
      Set var8 = var7.keySet();
      Iterator var3 = var8.iterator();

      double var5;
      do {
         Iterator var9 = var3;
         if (!var9.hasNext()) {
            return true;
         }

         Iterator var10 = var3;
         BlockPos var4 = (BlockPos)var10.next();
         BlockPos var11 = var4;
         Vec3d var10000 = var11.toCenterPos();
         BlockPos var12 = var1;
         Vec3d var14 = var12.toCenterPos();
         Vec3d var13 = var10000;
         var5 = var13.distanceTo(var14);
         long var15 = 4616189618054758400L;
      } while (!(var5 <= 4.0));

      return false;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "SourceFill";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Replaces liquid blocks with solid blocks.";
   }
}
