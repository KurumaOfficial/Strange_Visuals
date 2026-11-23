package me.mioclient;

import java.util.Random;
import java.util.function.Predicate;
import me.mioclient.mixin.MioContract1926;
import me.mioclient.portable.NativeBridge;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.ComponentHolder;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ExperienceBottleItem;
import net.minecraft.item.FireworkRocketItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.SignItem;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Hand;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.thread.ThreadExecutor;
import net.minecraft.world.World;

public class FastPlaceModule extends Module {
   private static SpeedMineModule m$$D2EDqLIJD7XS5OJTc6y2yE9YTBcOtfiUAPWLQYrNpVrTOjzH7tsLyyojjOSD6o77JUaJRglIZAeSYYfGsD5fxngTSoEIAnJzA;
   private static MultiTaskModule m$$LdtpB077UwJVtXxBX4AORNebhkTtxqdUXGuzB9Kso0FTxIQ3zzshO26nAbrUMVkEeCYBnQGtbNLe7V0z96iAd48cNn6knuj4Y;
   public MioType0042 m$$im4dC3pElLOgLFNu3kmRJy1lj05uoTcl2b28XjbHxf8IW1NCfFX2CCEnSDP5oI3MoxORb4Qfxw7PLVrrC4sUbFl1N4kYC0igb;
   private MioType0042 m$$mB6NIGtKYkMt46DWebnCG8NOFKnc6rbQF39oRFUUHnQCtCDrdwT8XidT7MVBgDeadPcGX8mkoxYLPGXpSudMkSSo3aSes9fHg;
   private MioType0042 m$$wL8Bbc4uws1Jyk4c3DJpnCn6pYaCfsS8fIDPwSD5n9U6CoJsfQ0rpWwnLy82z8F92Lg4t9tfnGMdIhUQqdLgVH2v1mAnmJFqe;
   private MioType0042 m$$kGyN9yvZyGqyyWE0FtocLCcUSk7XFWf6JMj55KbgIf51XQloKsFmF4YiwiAUXMF4xN9kfak13U7PwdInqerfzieFyLX2RfpW1;
   public MioType0042 m$$hnuosjL3dsY74VAfc17cuOVFFKRpmSe4A1x4iCxyT5hu4YRH1e8ZfTAHmeowSUY9i8C7MoU2ioRZze0t2xE91sehT4wF3tNDF;
   private MioType0042 m$$d9yzXHYSXEj5zeJ1khkwBWhFATK67ne7Xyst94qnBZgRnv7tk88Ife6xiT9AjdczfYHLrWjfDjnOkbVqYeMKFeoagPxD5TtEv;
   private MioType0042 m$$TUGUYYPQ0BJJn0qzlpNxSLgHA4YTRdVYbQaGRlvrxC2cwJklc2FcVsQ3fyY8oKqHpF99TLEl1USDVkG8TwE1oc5ma8SnUl0kR;
   public MioType0042 m$$5O3BWm30Jnj5h5OFOlOhvg3WUk9ZlvOc3WghZU3iGdd4rwtPSbtVUkkvYcGUtOgwJu7k3Ixnkdu6KwXxr6dMdRRy4Zk4dq4XM;
   private MioType0042 m$$AFN2rKZI2C6kfKfyewJK4x8aUyNLNZQAvPxSyCPPg9Bu5ML3MpeVgDXMju4OXYElPPHUy95qGwDELLT2IlNcsZSNqNrr1jnJN;
   private MioType0042 m$$rKhI8J6cDefZy1PuSYYAETdwzO9OKMHt7Xqy55qO5KKA4G1xb4EEYgdn9zh62wQxeM4slAjVbRmsc7DVVMmSSHVkR3hgFTqhv;
   private MioType0042 m$$L9bbYilEfqbGcFN1XA3AUmjvsS4z0AY8ggGJcq9k1CrM1yPRGXZuK7kOUHKWeHnmNIQz5HMa1pgESdMPTXJYcpsjXZ3zzivve;
   private MioType0042 m$$UOj38qLeJryBtPAMAEMUvFVDKmEvUIUVj0RH1eZMx3NMIDcFiRwjaU8SCcfuThzGvh743vajG7xlSO8Q9rPUaV4HLLsEHYfa4;
   private final Random m$$TOJtQc7uU4Mw5BBRXXIfNj86D3RcN67LLhfTtWCc4o3ELha0pC9HnHCjaWIldHXGbmU11Q8nWjNWUrw8u9YODEF8ojNsKyYt0;
   private boolean skip;

   public FastPlaceModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.PLAYER);
      FastPlaceModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$TOJtQc7uU4Mw5BBRXXIfNj86D3RcN67LLhfTtWCc4o3ELha0pC9HnHCjaWIldHXGbmU11Q8nWjNWUrw8u9YODEF8ojNsKyYt0 = new Random();
      this.skip = false;
      MioType0042[] var3 = new MioType0042[]{
         this.m$$d9yzXHYSXEj5zeJ1khkwBWhFATK67ne7Xyst94qnBZgRnv7tk88Ife6xiT9AjdczfYHLrWjfDjnOkbVqYeMKFeoagPxD5TtEv,
         this.m$$TUGUYYPQ0BJJn0qzlpNxSLgHA4YTRdVYbQaGRlvrxC2cwJklc2FcVsQ3fyY8oKqHpF99TLEl1USDVkG8TwE1oc5ma8SnUl0kR,
         this.m$$5O3BWm30Jnj5h5OFOlOhvg3WUk9ZlvOc3WghZU3iGdd4rwtPSbtVUkkvYcGUtOgwJu7k3Ixnkdu6KwXxr6dMdRRy4Zk4dq4XM,
         this.m$$L9bbYilEfqbGcFN1XA3AUmjvsS4z0AY8ggGJcq9k1CrM1yPRGXZuK7kOUHKWeHnmNIQz5HMa1pgESdMPTXJYcpsjXZ3zzivve,
         this.m$$AFN2rKZI2C6kfKfyewJK4x8aUyNLNZQAvPxSyCPPg9Bu5ML3MpeVgDXMju4OXYElPPHUy95qGwDELLT2IlNcsZSNqNrr1jnJN,
         this.m$$rKhI8J6cDefZy1PuSYYAETdwzO9OKMHt7Xqy55qO5KKA4G1xb4EEYgdn9zh62wQxeM4slAjVbRmsc7DVVMmSSHVkR3hgFTqhv
      };
      FastPlaceModule var2 = this;
      var2.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var3);
      int var6 = 11325847;
      boolean var5 = false;
      FastPlaceModule var4 = this;
      var4.setDrawn(var5, var6);
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1257 var1) {
      MioContract1926 var2 = (MioContract1926)m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
      ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      ItemStack var10000 = ((LivingEntity)var3).getMainHandStack();
      ComponentType var5 = DataComponentTypes.FOOD;
      ItemStack var4 = var10000;
      if (!((ComponentHolder)var4).contains(var5)) {
         MioType0042 var6 = this.m$$mB6NIGtKYkMt46DWebnCG8NOFKnc6rbQF39oRFUUHnQCtCDrdwT8XidT7MVBgDeadPcGX8mkoxYLPGXpSudMkSSo3aSes9fHg;
         Boolean var7 = (Boolean)var6.getValue();
         if (var7 && var2.getItemUseCooldown() == 0) {
            var2.interact();
         }
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
      FastPlaceModule var4 = this;
      if (!var4.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         ClientPlayerEntity var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         ItemStack var2 = ((LivingEntity)var5).getMainHandStack();
         ItemStack var6 = var2;
         Item var3 = var6.getItem();
         Item var9 = var3;
         ItemStack var8 = var2;
         FastPlaceModule var7 = this;
         if (var7.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var8, var9)) {
            MioContract1926 var10000 = (MioContract1926)m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
            int var10001 = ((MioContract1926)m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh)
               .getItemUseCooldown();
            MioType0042 var10 = this.m$$im4dC3pElLOgLFNu3kmRJy1lj05uoTcl2b28XjbHxf8IW1NCfFX2CCEnSDP5oI3MoxORb4Qfxw7PLVrrC4sUbFl1N4kYC0igb;
            Integer var11 = (Integer)var10.getValue();
            int var13 = var11;
            int var12 = var10001;
            var10000.setItemUseCooldown(Math.min(var12, var13));
         }
      }
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType0469 var1) {
      if (!this.skip) {
         ClientPlayerEntity var10 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (!var10.isSneaking()) {
            MioType0469 var11 = var1;
            BlockHitResult var2 = var11.m$$0IWdHM3rl1ZRrz4Sluc6xh8tG1zAMoz2WWE2350AvnwIh9pclpOl3Y0A2Gqdh8Sh942BI8fG7Bs6Sr73pAOE6An7yB7L5eNpF();
            MioType0042 var12 = this.m$$L9bbYilEfqbGcFN1XA3AUmjvsS4z0AY8ggGJcq9k1CrM1yPRGXZuK7kOUHKWeHnmNIQz5HMa1pgESdMPTXJYcpsjXZ3zzivve;
            Boolean var13 = (Boolean)var12.getValue();
            if (!var13) {
               MioType0042 var14 = this.m$$hnuosjL3dsY74VAfc17cuOVFFKRpmSe4A1x4iCxyT5hu4YRH1e8ZfTAHmeowSUY9i8C7MoU2ioRZze0t2xE91sehT4wF3tNDF;
               Boolean var15 = (Boolean)var14.getValue();
               if (!var15) {
                  return;
               }
            }

            Item var17 = Items.ENDER_CHEST;
            ClientPlayerEntity var16 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            if (!((LivingEntity)var16).isHolding(var17)) {
               return;
            }

            ClientWorld var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
            BlockHitResult var18 = var2;
            BlockPos var20 = var18.getBlockPos();
            ClientWorld var19 = var10000;
            BlockState var63 = ((World)var19).getBlockState(var20);
            Block var22 = Blocks.ENDER_CHEST;
            BlockState var21 = var63;
            if (!((AbstractBlockState)var21).isOf(var22)) {
               return;
            }

            BlockHitResult var23 = var2;
            BlockPos var64 = var23.getBlockPos();
            int var24 = -561111701;
            boolean var26 = MioType1431.m$$zUMv5mA17JHEo2bLdYT2GSRa8k0uhBl7lYN2moqhQhAd3dK0LKdexBZCkXYl3YEyxFoxSQGARMEiTP3hSn2xaobL3cSzyVvHl(var24);
            BlockPos var25 = var64;
            Direction var3 = MioType1431.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var25, var26);
            if (var3 == null) {
               return;
            }

            BlockHitResult var27 = var2;
            BlockPos var65 = var27.getBlockPos();
            Direction var29 = var3;
            BlockPos var28 = var65;
            BlockPos var4 = var28.offset(var29);
            BlockPos var30 = var4;
            Vec3d var66 = var30.toCenterPos();
            Direction var31 = var3;
            Direction var10001 = var31.getOpposite();
            double var34 = MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2;
            Direction var33 = var10001;
            Vec3d var32 = var66;
            Vec3d var5 = var32.offset(var33, var34);
            Direction var36 = var3;
            BlockHitResult var6 = new BlockHitResult(var5, var36.getOpposite(), var4, false);
            ClientPlayerEntity var37 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            ItemStack var67 = ((LivingEntity)var37).getOffHandStack();
            Item var39 = Items.ENDER_CHEST;
            ItemStack var38 = var67;
            Hand var7 = var38.isOf(var39) ? Hand.OFF_HAND : Hand.MAIN_HAND;
            int var40 = -1555323580;
            if (MioType0626.m$$RN5ZXlxS4VnXkZ8r9mXb4UaZenDRRxerDnJRMwfs7eeNqflY7pnS6XiVRrg4WwZFfhD5P5d6Cj5VXBpghCNepGrLSoJFa8bXh(var40)) {
               int var41 = -794544040;
               if (MioType0626.m$$MmsdzkeANpTLf3d4MAJeGbKs1wUp1oulizaBBbFT7OXpvyKrEW3Nebjw8OYqaGuJd37pv5MdqMBlbca6HIRsgELsnpAze3yUq(var41)) {
                  int var43 = 628622988;
                  Vec3d var42 = var5;
                  float[] var8 = MioType0626.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var42, var43);
                  float var9 = (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.age % 6 - 3)
                     * AntiCheatModule.m$$SffF3bMyZBrql7ZIrTAI7JEOJCVHGBUfDIW4SfQNQPmsy7uJeU4XOvALnAxv8K2NEedLTbcpuwqzElstg3cYUQuVL7l6CZC6f;
                  ClientPlayerEntity var44 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  double var68 = ((Entity)var44).getX();
                  ClientPlayerEntity var45 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  double var69 = ((Entity)var45).getY();
                  ClientPlayerEntity var46 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  double var10002 = ((Entity)var46).getZ();
                  float var10003 = var8[0] + var9;
                  float var10004 = var8[1];
                  int var48 = 1622884010;
                  MioType1463 var47 = MioClient.m$$C90DhUSfEvs5qHzNLPNmsCkye88E4rJecGr7UkMvUBW3mQ6Cc3moMWMfdjcjyBuiJyuRGYwr9kVLRKtTfGWNiAsWhz0NFPijP;
                  boolean var57 = var47.m$$xLGpGBZHwZEo8jRqVEOfOAfezKXdcDNnijLDZkmeygc3w9SPQIUdOGrH2W0vLmaHBYxEAdRkImn2R3kqYnElU91B4pmEPrJnf(var48);
                  float var56 = var10004;
                  float var55 = var10003;
                  double var53 = var10002;
                  double var51 = var69;
                  double var49 = var68;
                  MioType1000.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                     var49, var51, var53, var55, var56, var57
                  );
               }
            }

            this.skip = true;
            BlockHitResult var61 = var6;
            Hand var60 = var7;
            ClientPlayerEntity var59 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            ClientPlayerInteractionManager var58 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.interactionManager;
            var58.interactBlock(var59, var60, var61);
            MioType0469 var62 = var1;
            var62.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
            this.skip = false;
            return;
         }
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1552.MioType1555 var1) {
      MioType1552.MioType1555 var4 = var1;
      if (var4.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof PlayerInteractBlockC2SPacket var2
         )
       {
         ClientPlayerEntity var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         PlayerInteractBlockC2SPacket var5 = var2;
         Hand var7 = var5.getHand();
         ClientPlayerEntity var6 = var10000;
         ItemStack var8 = ((LivingEntity)var6).getStackInHand(var7);
         if (var8.getItem() instanceof BlockItem) {
            MinecraftClient var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
            Runnable var10 = this::m$$GJGDK40JYe0oLA5WaJmwkJIQY1gxBlxmM6kiawn3L2ohxG5mLk8Sd0CjncE2GDPGNMmRQF858T0gcOEKZGOKtg7YtFU5ePp50;
            MinecraftClient var9 = var11;
            ((ThreadExecutor)var9).execute(var10);
         }
      }
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType0516 var1) {
      MioType0042 var7 = this.m$$UOj38qLeJryBtPAMAEMUvFVDKmEvUIUVj0RH1eZMx3NMIDcFiRwjaU8SCcfuThzGvh743vajG7xlSO8Q9rPUaV4HLLsEHYfa4;
      Boolean var8 = (Boolean)var7.getValue();
      if (var8) {
         MioType0042 var9 = this.m$$L9bbYilEfqbGcFN1XA3AUmjvsS4z0AY8ggGJcq9k1CrM1yPRGXZuK7kOUHKWeHnmNIQz5HMa1pgESdMPTXJYcpsjXZ3zzivve;
         Boolean var10 = (Boolean)var9.getValue();
         if (var10) {
            SpeedMineModule var10000 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
            int var12 = -755079400;
            SpeedMineModule var11 = var10000;
            BlockPos var2 = var11.m$$1R9WejmiNHGK0HLtf02SlH4LO5B6waqy9FKT3XP6dzQ6RF2qZKNIFyBiC8vFtNhDOyrhRexP2Qi7lRGIgvzTxmM7qmBwQRfHJ(var12);
            var10000 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
            int var14 = -1109168218;
            SpeedMineModule var13 = var10000;
            float var61 = var13.m$$sYrWZGkNLs1JUgSaY24hhpaeOrOwtSp5HIZVoO7EtKGTUj3bwmw0lV5wlw5gKjSgWnEdoFEwXOB2wzD1BUQLMmOY4ig4z7Lsf(var14);
            int var15 = 1065353216;
            boolean var3 = var61 >= 1.0F;
            if (var2 == null) {
               return;
            }

            int var17 = -1492826137;
            BlockPos var16 = var2;
            if (!MioType1312.m$$QrVwFi97paDED2BXJsOdKyxhs6rxar8H4XwjzCgtVLjpDp5UR7cVyvlzAo9EQEv4GsDZkpts9shTTqtmrvFkmrFXto87uBngN(var16, var17)) {
               int var19 = 1526234814;
               BlockPos var18 = var2;
               if (MioType1312.m$$qiVrG1ODQa89y9Ve7q8zfW5AzB43decCD9lWi7Gj1RRzbNHIiwZXTdlhk61o7B2aYPIi7MkA7LDFVY7WW76bAnzjuQlrMZUad(var18, var19)
                     != Blocks.ENDER_CHEST
                  || !var3) {
                  return;
               }
            }

            int var21 = 1595531749;
            BlockPos var20 = var2;
            if (MioType1431.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var20, var21)) {
               return;
            }

            Block var23 = Blocks.ENDER_CHEST;
            BlockPos var22 = var2;
            Box var62 = MioType0725.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var22, var23);
            boolean var26 = true;
            boolean var25 = false;
            Box var24 = var62;
            if (MioType1431.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var24, var25, var26)) {
               return;
            }

            MultiTaskModule var63 = (MultiTaskModule)NativeBridge.module(MultiTaskModule.class);
            int var28 = -395744807;
            MultiTaskModule var27 = var63;
            if (var27.m$$3Bpd947fIQUpPSmetO8bIFok3fhZr0kyZz0q4M7FpKa3g1ZQW3gCsK2bFFjfodlDEgLhq6YMwsBS6QnPUdOTYbpy3iaVYDCOc(var28)) {
               MultiTaskModule var64 = (MultiTaskModule)NativeBridge.module(MultiTaskModule.class);
               int var30 = -1452413153;
               MultiTaskModule var29 = var64;
               if (var29.m$$k8JSdTHDxlAhG0YsAKmB8AEeEUKyxkeXFeHMEqHuYf6ulxuFIJws9YYlGBEGYvEyfFSznbqJ4DGmxInTlP0k8oBHEKJwAyg41(var30)) {
                  return;
               }
            }

            int var31 = 1517428458;
            int var4 = MioType1253.m$$iJ3keIJPFMSwQY3nHndeUnfkrB0lyN1xkQCzF23cDor7WVazbedxUdP2f0JCNFz6BiuVeRFJz2EMQU10MeSs3AQvrhT7h0ruX(var31);
            int var33 = -1693824131;
            Item var32 = Items.ENDER_CHEST;
            int var5 = MioType1253.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var32, var33);
            int var34 = -561111701;
            boolean var36 = MioType1431.m$$zUMv5mA17JHEo2bLdYT2GSRa8k0uhBl7lYN2moqhQhAd3dK0LKdexBZCkXYl3YEyxFoxSQGARMEiTP3hSn2xaobL3cSzyVvHl(var34);
            BlockPos var35 = var2;
            Direction var6 = MioType1431.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var35, var36);
            if (var6 != null && var5 != -1) {
               int var38 = -1456070922;
               int var37 = var5;
               MioType1253.m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(var37, var38);
               int var44 = 520718947;
               Hand var43 = Hand.MAIN_HAND;
               boolean var42 = false;
               Direction var41 = var6;
               Object var40 = null;
               BlockPos var39 = var2;
               MioType1431.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
                  var39, (Vec3d)var40, var41, var42, var43, var44
               );
               MioEnum0366 var47 = MioEnum0366.INTERACT;
               Hand var46 = Hand.MAIN_HAND;
               MioType0038 var45 = MioClient.m$$WJo1vFFRvBQTIDoD76lwq8JRi5CHAWFdHVJvIvHeGOKP5Yfm4h4pNyd27yRnYaVNWBEE3Eqo5LqmVdrtouUBe65tMLW7j0WMQ;
               var45.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var46, var47);
               int var49 = -1456070922;
               int var48 = var4;
               MioType1253.m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(var48, var49);
               MioType0626 var65 = MioClient.m$$ieGRbQSaEAdBsNmw3w7A4ALxX5w9a2JvEvCRlvkpamfN2X03QKNgfT48RFX7lUPDeoldobdQHrXMiX2SKG2Vn7NvdluEJeIbN;
               BlockPos var50 = var2;
               Vec3d var10001 = var50.toCenterPos();
               double var53 = MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2;
               Direction var52 = var6;
               Vec3d var51 = var10001;
               var10001 = var51.offset(var52, var53);
               int var56 = 628622988;
               Vec3d var55 = var10001;
               float[] var67 = MioType0626.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var55, var56);
               short var59 = 200;
               float[] var58 = var67;
               MioType0626 var57 = var65;
               var57.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var58, var59);
               return;
            }

            return;
         }
      }
   }

   private boolean m$$RO51h0wRQcVICYbRwRjohGxCcg3TjsghK4Iw0M1AS9VV9CL4IObiM3tBAHZektI792BsaSwDVo1bj0YIQHSZFHDvicVMUVaIL(ItemStack var1, int var2) {
      TagKey var4 = ItemTags.AXES;
      ItemStack var3 = var1;
      if (!var3.isIn(var4)) {
         TagKey var6 = ItemTags.SHOVELS;
         ItemStack var5 = var1;
         if (!var5.isIn(var6)) {
            TagKey var8 = ItemTags.HOES;
            ItemStack var7 = var1;
            if (!var7.isIn(var8)) {
               return false;
            }
         }
      }

      return true;
   }

   private boolean m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(ItemStack var1, Item var2) {
      if (var2 instanceof SignItem) {
         return false;
      }

      MioType0042 var3 = this.m$$hnuosjL3dsY74VAfc17cuOVFFKRpmSe4A1x4iCxyT5hu4YRH1e8ZfTAHmeowSUY9i8C7MoU2ioRZze0t2xE91sehT4wF3tNDF;
      Boolean var4 = (Boolean)var3.getValue();
      if (var4) {
         return true;
      }

      if (var2 instanceof ExperienceBottleItem) {
         MioType0042 var5 = this.m$$d9yzXHYSXEj5zeJ1khkwBWhFATK67ne7Xyst94qnBZgRnv7tk88Ife6xiT9AjdczfYHLrWjfDjnOkbVqYeMKFeoagPxD5TtEv;
         Boolean var6 = (Boolean)var5.getValue();
         if (var6) {
            return true;
         }
      }

      if (var2 instanceof FireworkRocketItem) {
         MioType0042 var7 = this.m$$TUGUYYPQ0BJJn0qzlpNxSLgHA4YTRdVYbQaGRlvrxC2cwJklc2FcVsQ3fyY8oKqHpF99TLEl1USDVkG8TwE1oc5ma8SnUl0kR;
         Boolean var8 = (Boolean)var7.getValue();
         if (var8) {
            return true;
         }
      }

      if (var2 instanceof BlockItem) {
         MioType0042 var9 = this.m$$5O3BWm30Jnj5h5OFOlOhvg3WUk9ZlvOc3WghZU3iGdd4rwtPSbtVUkkvYcGUtOgwJu7k3Ixnkdu6KwXxr6dMdRRy4Zk4dq4XM;
         Boolean var10 = (Boolean)var9.getValue();
         if (var10) {
            return true;
         }
      }

      if (var2 == Items.ENDER_CHEST) {
         MioType0042 var11 = this.m$$L9bbYilEfqbGcFN1XA3AUmjvsS4z0AY8ggGJcq9k1CrM1yPRGXZuK7kOUHKWeHnmNIQz5HMa1pgESdMPTXJYcpsjXZ3zzivve;
         Boolean var12 = (Boolean)var11.getValue();
         if (var12) {
            return true;
         }
      }

      int var15 = -1876418366;
      ItemStack var14 = var1;
      FastPlaceModule var13 = this;
      if (var13.m$$RO51h0wRQcVICYbRwRjohGxCcg3TjsghK4Iw0M1AS9VV9CL4IObiM3tBAHZektI792BsaSwDVo1bj0YIQHSZFHDvicVMUVaIL(var14, var15)) {
         MioType0042 var16 = this.m$$rKhI8J6cDefZy1PuSYYAETdwzO9OKMHt7Xqy55qO5KKA4G1xb4EEYgdn9zh62wQxeM4slAjVbRmsc7DVVMmSSHVkR3hgFTqhv;
         Boolean var17 = (Boolean)var16.getValue();
         if (var17) {
            return true;
         }
      }

      ComponentType var19 = DataComponentTypes.CONSUMABLE;
      ItemStack var18 = var1;
      if (((ComponentHolder)var18).contains(var19)) {
         MioType0042 var20 = this.m$$AFN2rKZI2C6kfKfyewJK4x8aUyNLNZQAvPxSyCPPg9Bu5ML3MpeVgDXMju4OXYElPPHUy95qGwDELLT2IlNcsZSNqNrr1jnJN;
         Boolean var21 = (Boolean)var20.getValue();
         if (var21) {
            return true;
         }
      }

      return false;
   }

   private void m$$GJGDK40JYe0oLA5WaJmwkJIQY1gxBlxmM6kiawn3L2ohxG5mLk8Sd0CjncE2GDPGNMmRQF858T0gcOEKZGOKtg7YtFU5ePp50() {
      MioType0042 var5 = this.m$$wL8Bbc4uws1Jyk4c3DJpnCn6pYaCfsS8fIDPwSD5n9U6CoJsfQ0rpWwnLy82z8F92Lg4t9tfnGMdIhUQqdLgVH2v1mAnmJFqe;
      Boolean var6 = (Boolean)var5.getValue();
      if (var6) {
         int[] var1 = new int[9];
         int var2 = 0;

         for (int var3 = 0; var3 < 9; var3++) {
            ClientPlayerEntity var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            PlayerInventory var10000 = ((PlayerEntity)var7).getInventory();
            int var9 = var3;
            PlayerInventory var8 = var10000;
            ItemStack var4 = var8.getStack(var9);
            ItemStack var10 = var4;
            if (!var10.isEmpty()) {
               ItemStack var11 = var4;
               if (var11.getItem() instanceof BlockItem) {
                  var1[var2++] = var3;
               }
            }
         }

         if (var2 >= 2) {
            int var13 = var2;
            Random var12 = this.m$$TOJtQc7uU4Mw5BBRXXIfNj86D3RcN67LLhfTtWCc4o3ELha0pC9HnHCjaWIldHXGbmU11Q8nWjNWUrw8u9YODEF8ojNsKyYt0;
            int var16 = var1[var12.nextInt(var13)];
            int var15 = 1002650110;
            int var14 = var16;
            MioType1253.m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(var14, var15);
         }
      }
   }

   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType0042... var1) {
      for (MioType0042 var5 : var1) {
         Predicate<Object> var10001 = var1x -> {
            MioType0042 var2 = this.m$$hnuosjL3dsY74VAfc17cuOVFFKRpmSe4A1x4iCxyT5hu4YRH1e8ZfTAHmeowSUY9i8C7MoU2ioRZze0t2xE91sehT4wF3tNDF;
            Boolean var3 = (Boolean)var2.getValue();
            return !var3;
         };
         int var8 = 462569197;
         Predicate<Object> lambdaLocal7 = var10001;
         MioType0042 var6 = var5;
         var6.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(lambdaLocal7, var8);
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "FastPlace";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Removes the right-click delay for some items.";
   }
}
