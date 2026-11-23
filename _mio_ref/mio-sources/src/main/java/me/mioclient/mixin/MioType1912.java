package me.mioclient.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.sugar.Local;
import me.mioclient.AntiCheatModule;
import me.mioclient.AutoClickerModule;
import me.mioclient.AutoToolModule;
import me.mioclient.InventoryTweaksModule;
import me.mioclient.MioClient;
import me.mioclient.MioContract0289;
import me.mioclient.MioContract1416;
import me.mioclient.MioType0373;
import me.mioclient.MioType0396;
import me.mioclient.MioType0469;
import me.mioclient.MioType0539;
import me.mioclient.MioType1000;
import me.mioclient.MioType1139;
import me.mioclient.MioType1253;
import me.mioclient.MioType1514;
import me.mioclient.MioType1706;
import me.mioclient.NoInteractModule;
import me.mioclient.SpeedMineModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.block.BlockState;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.network.SequencedPacketCreator;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import org.apache.commons.lang3.mutable.MutableObject;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientPlayerInteractionManager.class)
public abstract class MioType1912 implements MioContract0289, MioContract1416 {
   private static AutoToolModule m$$0JtCgvCnf13IEammSJBVnRT6768YRFmIaSNqrAmSqQEJVcMYN7DLV3X2GsGR4jdgqaY49f5II2CjNxpIbJACZFp57XTSF9pPa;
   private static AutoClickerModule m$$LFflfVcGnRbLbCjpn47wahktwyQpBAIUEinai7QLzPjIcgodzEvMKr4Fv9fkkUvTLTdgfbC1EOVIAJA3r3e82EKjQBApchXvU;
   private static NoInteractModule m$$T28W4417q4iZ8zY0DSozxrE0P9d5xLh1VOscOvwFxL9telLTaxvH9sX3tZgZH3MxsJOtoM3qri5iC1oaTDDE9gengYOjEWiZJ;
   private static InventoryTweaksModule m$$qWZDXDAC7AiRSUBBLXTRfOQbxaix0blMSqtpWJ3bUj4ima8y2sfiJHzAKFWWBP6lbxgQzIyjut92BILpxsZ7HntwtRwl0fVmG;
   private static AntiCheatModule m$$CYkblJwQQb7avLKGZgYdrIdG3E7DI2RTf9QB6iBiEgCtzv9amaEe9AOc5YZh9eJ0eTKXAbQT3AAXPEncgrln2K9HW5fQIcTkK;
   private static SpeedMineModule speedmine;
   @Shadow
   private boolean breakingBlock;
   @Shadow
   private float currentBreakingProgress;
   @Shadow
   private BlockPos currentBreakingPos;
   @Shadow
   private int blockBreakingCooldown;
   private static int protectionSeed;

   @Shadow
   public abstract void clickSlot(int var1, int var2, int var3, SlotActionType var4, PlayerEntity var5);

   @Shadow
   protected abstract void sendSequencedPacket(ClientWorld var1, SequencedPacketCreator var2);

   @Inject(method = "breakBlock(Lnet/minecraft/util/math/BlockPos;)Z", at = @At("HEAD"), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(BlockPos var1, CallbackInfoReturnable var2) {
      MioType1706 var3 = new MioType1706(var1);
      m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(
         var3
      );
      if (var3.m$$BXxXQJ9sGJbt2sPekIUNRmcv1IMQaTijOr5E4MOLFUnrKfh64UYMbk6y0jkAen5LBqOMrcxRaNhzK27oxedehAl3x5kgcca9q()) {
         var2.setReturnValue(false);
         var2.cancel();
      }
   }

   @Inject(method = "attackBlock(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/math/Direction;)Z", at = @At("HEAD"), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      BlockPos var1, Direction var2, CallbackInfoReturnable var3
   ) {
      MioType0396 var4 = new MioType0396(var1, var2);
      m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(
         var4
      );
      if (var4.m$$BXxXQJ9sGJbt2sPekIUNRmcv1IMQaTijOr5E4MOLFUnrKfh64UYMbk6y0jkAen5LBqOMrcxRaNhzK27oxedehAl3x5kgcca9q()) {
         var3.setReturnValue(true);
         var3.cancel();
      }
   }

   @Inject(method = "clickSlot(IIILnet/minecraft/screen/slot/SlotActionType;Lnet/minecraft/entity/player/PlayerEntity;)V", at = @At("HEAD"), cancellable = true)
   public void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      int var1, int var2, int var3, SlotActionType var4, PlayerEntity var5, CallbackInfo var6
   ) {
      if (((InventoryTweaksModule)NativeBridge.module(InventoryTweaksModule.class)).isToggled()) {
         ScreenHandler var7 = var5.currentScreenHandler;
         if ((Boolean)((InventoryTweaksModule)NativeBridge.module(InventoryTweaksModule.class))
               .m$$Un6UYXasGWKnf8P7lXBanoseAM4FPiQzlpQcnUVBmy472hvwyUkwUs1cAdy1YKKAYxdHpi5ZtNiJafbpzJP5w9qA6wdqxzNgN
               .getValue()
            && var3 == 1
            && var4 == SlotActionType.QUICK_MOVE) {
            Slot var8 = var7.getSlot(var2);
            if (var8.getStack().contains(DataComponentTypes.EQUIPPABLE) || var8.getStack().isOf(Items.ELYTRA)) {
               MioType1253.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(
                  var2,
                  (
                        (
                              (1518808986 ^ protectionSeed << 7) - (protectionSeed & 65535) >>> 11
                                 | (1518808986 ^ protectionSeed << 7) - (protectionSeed & 65535) << 21
                           )
                           ^ protectionSeed >>> 16
                     )
                     - m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player
                        .getPreferredEquipmentSlot(var8.getStack())
                        .getEntitySlotId(),
                  (-1023727459 ^ protectionSeed & 65535) - (protectionSeed >> 16 & 65535)
               );
               var6.cancel();
               return;
            }
         }

         if ((Boolean)((InventoryTweaksModule)NativeBridge.module(InventoryTweaksModule.class))
               .m$$zHRPkxtfpr2RRURPLQ5susU2AMtcb3RZJeXhwPo8OdwzKJrh9UxSQsTNNzQe2Rlzx5hv2gFLHHzQ9fzwRX85lr4eyChRKUP3c
               .getValue()
            && var3 == 1
            && var4 == SlotActionType.QUICK_MOVE
            && var2 > ((40124 ^ protectionSeed >>> 16 & 65535) << 16 | 49822 - (protectionSeed & 65535) & 65535)
            && var7 instanceof PlayerScreenHandler) {
            for (int var10 = 0;
               var10
                  < (
                     (
                           (1518849946 ^ protectionSeed << 7) - (protectionSeed & 65535) >>> 11
                              | (1518849946 ^ protectionSeed << 7) - (protectionSeed & 65535) << 21
                        )
                        ^ protectionSeed >>> 16
                  );
               var10++
            ) {
               ItemStack var9 = (ItemStack)m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player
                  .playerScreenHandler
                  .getCraftingInput()
                  .getHeldStacks()
                  .get(var10);
               if (var9.isEmpty()) {
                  this.clickSlot(
                     var1,
                     var2,
                     0,
                     SlotActionType.PICKUP,
                     m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player
                  );
                  this.clickSlot(
                     var1,
                     var10 + 1,
                     0,
                     SlotActionType.PICKUP,
                     m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player
                  );
                  var6.cancel();
                  return;
               }
            }
         }
      }
   }

   @Inject(method = "interactBlock(Lnet/minecraft/client/network/ClientPlayerEntity;Lnet/minecraft/util/Hand;Lnet/minecraft/util/hit/BlockHitResult;)Lnet/minecraft/util/ActionResult;", at = @At("HEAD"), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      ClientPlayerEntity var1, Hand var2, BlockHitResult var3, CallbackInfoReturnable var4
   ) {
      MioType0469 var5 = new MioType0469(var3, var2);
      m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(
         var5
      );
      if (var5.m$$BXxXQJ9sGJbt2sPekIUNRmcv1IMQaTijOr5E4MOLFUnrKfh64UYMbk6y0jkAen5LBqOMrcxRaNhzK27oxedehAl3x5kgcca9q()) {
         var4.setReturnValue(ActionResult.FAIL);
         var4.cancel();
      } else {
         var2 = NoInteractModule.m$$Qm9Yz3cwAXR10Hd3qPifcSvmjr0SmfE7w96DWNHcMeQS69HZt1YhTDQLoewbIFLBKTA4sPyFzBXbjm6gw808kM6iOUyvepU34(
            (10110 ^ protectionSeed >>> 16 & 65535) << 16 | 32005 - (protectionSeed & 65535) & 65535
         );
         ItemStack var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player
            .getStackInHand(
               NoInteractModule.m$$Qm9Yz3cwAXR10Hd3qPifcSvmjr0SmfE7w96DWNHcMeQS69HZt1YhTDQLoewbIFLBKTA4sPyFzBXbjm6gw808kM6iOUyvepU34(
                  662609615 - (protectionSeed & 65535) + (protectionSeed >>> 16 & 65535) ^ protectionSeed
               )
            );
         if (((NoInteractModule)NativeBridge.module(NoInteractModule.class))
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var6, var3.getBlockPos())) {
            if (((NoInteractModule)NativeBridge.module(NoInteractModule.class))
                  .m$$TWGle5b0XHlautmrOejLbGKV7qr3EQ341jfPuB1b9PrUuxFdTq2AH2B4GmhjsMtQEgniHQyEcun4MUH0YJHV4wHIGsFG5VHLf
                  .getValue()
               == NoInteractModule.MioEnum0840.SHIFT) {
               ((NoInteractModule)NativeBridge.module(NoInteractModule.class)).m$$kcz1RC6cjFz9EJixaV4VFNftyswgWLzBs03Z8QKmUHeHERy5lWXuqxAAxpoINSyNu9yoZf15PTKFXJaDhzV3IXsJD3cCuVt6Q = !MioClient.m$$i5MrzpqlNzjyKaoOoxk5d5Da0kJwUWpcfglBRpOpJX10E3WSU8OoG78xfxi0Xf8z5JZhPzogPsD9QQNZGZqAgAoFsj7IAsuOz
                  .m$$s33nHYgsze7cZDIFFUBByeZY67P0URa5M5IlqfzS0ueay94d5rqKGXCwj2w63G2QC6QDwQJZa8u6J3RDD0ivHrdx1z1QT3mEd(
                     1786221529 ^ protectionSeed << 2 ^ protectionSeed >>> 1 ^ protectionSeed << 1
                  );
               MioClient.m$$C90DhUSfEvs5qHzNLPNmsCkye88E4rJecGr7UkMvUBW3mQ6Cc3moMWMfdjcjyBuiJyuRGYwr9kVLRKtTfGWNiAsWhz0NFPijP
                  .m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(
                     true,
                     ((int)(103122L - (protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535 & 65535) << 16
                        | (int)(96155L - (protectionSeed >>> 16 & 65535)) ^ protectionSeed & 65535 & 65535
                  );
            } else {
               var4.setReturnValue(ActionResult.FAIL);
               var4.cancel();
            }

            m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.interactionManager
               .interactItem(m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player, var2);
         }
      }
   }

   @Inject(method = "method_41929(Lnet/minecraft/util/Hand;Lnet/minecraft/entity/player/PlayerEntity;Lorg/apache/commons/lang3/mutable/MutableObject;I)Lnet/minecraft/network/packet/Packet;", at = @At("TAIL"))
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      Hand var1, PlayerEntity var2, MutableObject var3, int var4, CallbackInfoReturnable var5, @Local PlayerInteractItemC2SPacket var6
   ) {
      if (var2.isUsingItem()
         || MioType0373.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
            var2.getStackInHand(var1), (9762 ^ protectionSeed >>> 16 & 65535) << 16 | 53306 - (protectionSeed & 65535) & 65535
         )) {
         MioType1000.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var6);
      }
   }

   @Inject(method = "interactBlock(Lnet/minecraft/client/network/ClientPlayerEntity;Lnet/minecraft/util/Hand;Lnet/minecraft/util/hit/BlockHitResult;)Lnet/minecraft/util/ActionResult;", at = @At("RETURN"))
   private void m$$5oW47g4JXltHL1QD95CicVF4v6qXtOPLYWg7BNYaozDVPvu2sjzrHSpWIPbCkeXpKw35OxlAGpdleLqCSTZy5O2XX0W8hNYU6(
      ClientPlayerEntity var1, Hand var2, BlockHitResult var3, CallbackInfoReturnable var4
   ) {
      if (((NoInteractModule)NativeBridge.module(NoInteractModule.class)).m$$kcz1RC6cjFz9EJixaV4VFNftyswgWLzBs03Z8QKmUHeHERy5lWXuqxAAxpoINSyNu9yoZf15PTKFXJaDhzV3IXsJD3cCuVt6Q
         )
       {
         MioClient.m$$C90DhUSfEvs5qHzNLPNmsCkye88E4rJecGr7UkMvUBW3mQ6Cc3moMWMfdjcjyBuiJyuRGYwr9kVLRKtTfGWNiAsWhz0NFPijP
            .m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(
               false, (~((29158 ^ protectionSeed & 65535) & 65535) + 1 & 65535) << 16 | (34041 ^ protectionSeed >>> 16 & 65535) & 65535
            );
         ((NoInteractModule)NativeBridge.module(NoInteractModule.class)).m$$kcz1RC6cjFz9EJixaV4VFNftyswgWLzBs03Z8QKmUHeHERy5lWXuqxAAxpoINSyNu9yoZf15PTKFXJaDhzV3IXsJD3cCuVt6Q = false;
      }
   }

   @Inject(method = "stopUsingItem(Lnet/minecraft/entity/player/PlayerEntity;)V", at = @At("HEAD"), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(PlayerEntity var1, CallbackInfo var2) {
      MioType1514 var3 = new MioType1514();
      m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(
         var3
      );
      if (var3.m$$BXxXQJ9sGJbt2sPekIUNRmcv1IMQaTijOr5E4MOLFUnrKfh64UYMbk6y0jkAen5LBqOMrcxRaNhzK27oxedehAl3x5kgcca9q()) {
         var2.cancel();
      }
   }

   @Inject(method = "interactItem(Lnet/minecraft/entity/player/PlayerEntity;Lnet/minecraft/util/Hand;)Lnet/minecraft/util/ActionResult;", at = @At("HEAD"), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      PlayerEntity var1, Hand var2, CallbackInfoReturnable var3
   ) {
      MioType1139 var4 = new MioType1139(var2);
      m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(
         var4
      );
      if (var4.m$$BXxXQJ9sGJbt2sPekIUNRmcv1IMQaTijOr5E4MOLFUnrKfh64UYMbk6y0jkAen5LBqOMrcxRaNhzK27oxedehAl3x5kgcca9q()) {
         var3.cancel();
         var3.setReturnValue(ActionResult.FAIL);
      }
   }

   @Inject(method = "attackEntity(Lnet/minecraft/entity/player/PlayerEntity;Lnet/minecraft/entity/Entity;)V", at = @At("HEAD"), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      PlayerEntity var1, Entity var2, CallbackInfo var3
   ) {
      if (((AutoClickerModule)NativeBridge.module(AutoClickerModule.class))
            .m$$kfYj5FBIfUVFFXxgXUbhZ1VPa6csIpvDkUwPatfjROAOlUn2lBX1C9CZT7kh3kFbQCkrGBtyVUUTMQleFiZlDWxNnYydeHgVG(
               var2, ((int)(88776L - (protectionSeed & 65535)) & 65535) << 16 | (int)((protectionSeed >>> 16 & 65535) - 32999L) & 65535
            )
         && var1 == m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player) {
         var3.cancel();
      }
   }

   @WrapWithCondition(
      method = "cancelBlockBreaking()V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayNetworkHandler;sendPacket(Lnet/minecraft/network/packet/Packet;)V")
   )
   private boolean m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      ClientPlayNetworkHandler var1, Packet var2
   ) {
      return !((SpeedMineModule)NativeBridge.module(SpeedMineModule.class)).isToggled();
   }

   @Inject(method = "updateBlockBreakingProgress(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/math/Direction;)Z", at = @At("HEAD"))
   private void m$$5oW47g4JXltHL1QD95CicVF4v6qXtOPLYWg7BNYaozDVPvu2sjzrHSpWIPbCkeXpKw35OxlAGpdleLqCSTZy5O2XX0W8hNYU6(
      BlockPos var1, Direction var2, CallbackInfoReturnable var3
   ) {
      if (((SpeedMineModule)NativeBridge.module(SpeedMineModule.class)).isToggled()) {
         this.blockBreakingCooldown = 0;
      }
   }

   @ModifyExpressionValue(
      method = "method_41929(Lnet/minecraft/util/Hand;Lnet/minecraft/entity/player/PlayerEntity;Lorg/apache/commons/lang3/mutable/MutableObject;I)Lnet/minecraft/network/packet/Packet;",
      at = @At(value = "NEW", target = "(Lnet/minecraft/util/Hand;IFF)Lnet/minecraft/network/packet/c2s/play/PlayerInteractItemC2SPacket;")
   )
   private PlayerInteractItemC2SPacket m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      PlayerInteractItemC2SPacket var1
   ) {
      MioType0539 var2 = new MioType0539(var1);
      m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(
         var2
      );
      return var2.m$$BXxXQJ9sGJbt2sPekIUNRmcv1IMQaTijOr5E4MOLFUnrKfh64UYMbk6y0jkAen5LBqOMrcxRaNhzK27oxedehAl3x5kgcca9q()
         ? var2.m$$4scPzi427kg4iq6Tbzk8cGaUa6MuOwpUwStbryAQkUXWrxOozfeuEVDyp1wR9yvAdDizfO9U6uNcBoavTaQ7mgkbC7Z8M0qr0()
         : var1;
   }

   @ModifyExpressionValue(method = "updateBlockBreakingProgress(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/math/Direction;)Z", at = @At(value = "CONSTANT", args = "floatValue=1.0"), require = 0)
   private float m$$5oW47g4JXltHL1QD95CicVF4v6qXtOPLYWg7BNYaozDVPvu2sjzrHSpWIPbCkeXpKw35OxlAGpdleLqCSTZy5O2XX0W8hNYU6(float var1) {
      return ((AutoToolModule)NativeBridge.module(AutoToolModule.class))
            .m$$9DnZY6vBlq4l4xbA61gw5JY2vDYfUcRJna0zKE6iOVfo3Khb17QTi9vfseuH2S1cMAmKEkqIsawLgvAMXwgsW23AUAX18CVWA(
               (~(-497551685 - (~protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535) - (protectionSeed & 65535)
            )
         ? (Float)((AutoToolModule)NativeBridge.module(AutoToolModule.class))
            .m$$0fGeaYXNdAt60My0yaZImjtkebo1h6xWo22PqB3CsiBebFxXkTMUUOW9FBa8ZS0eyMorf8mMQCG54XJdcypU9reEikPYUwar8
            .getValue()
         : var1;
   }

   @ModifyExpressionValue(method = "method_41930(Lnet/minecraft/block/BlockState;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/math/Direction;I)Lnet/minecraft/network/packet/Packet;", at = @At(value = "CONSTANT", args = "floatValue=1.0"), require = 0)
   private float m$$Dn9M0JYOq3k6wN6twaASj1459JDW56rUqkAnjdWwdTnm4Uz1LDJ0rr8ABxgDyWnAZCwvJ2oz9HPxLKPhXRVsrk2lkbdrYA2jJ(float var1) {
      return ((AutoToolModule)NativeBridge.module(AutoToolModule.class))
            .m$$9DnZY6vBlq4l4xbA61gw5JY2vDYfUcRJna0zKE6iOVfo3Khb17QTi9vfseuH2S1cMAmKEkqIsawLgvAMXwgsW23AUAX18CVWA(
               (497579693 ^ protectionSeed & 65535) - (protectionSeed >> 16 & 65535)
            )
         ? (Float)((AutoToolModule)NativeBridge.module(AutoToolModule.class))
            .m$$0fGeaYXNdAt60My0yaZImjtkebo1h6xWo22PqB3CsiBebFxXkTMUUOW9FBa8ZS0eyMorf8mMQCG54XJdcypU9reEikPYUwar8
            .getValue()
         : var1;
   }

   @Inject(
      method = "attackBlock(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/math/Direction;)Z",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/network/ClientPlayerInteractionManager;sendSequencedPacket(Lnet/minecraft/client/world/ClientWorld;Lnet/minecraft/client/network/SequencedPacketCreator;)V",
         ordinal = 1,
         shift = Shift.AFTER
      )
   )
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      BlockPos var1, Direction var2, CallbackInfoReturnable var3, @Local BlockState var4
   ) {
      float var5 = (Float)((AutoToolModule)NativeBridge.module(AutoToolModule.class))
         .m$$0fGeaYXNdAt60My0yaZImjtkebo1h6xWo22PqB3CsiBebFxXkTMUUOW9FBa8ZS0eyMorf8mMQCG54XJdcypU9reEikPYUwar8
         .getValue();
      if (((AutoToolModule)NativeBridge.module(AutoToolModule.class))
         .m$$9DnZY6vBlq4l4xbA61gw5JY2vDYfUcRJna0zKE6iOVfo3Khb17QTi9vfseuH2S1cMAmKEkqIsawLgvAMXwgsW23AUAX18CVWA(
            ((440383111 ^ protectionSeed << 7) - (protectionSeed & 65535) >>> 11 | (440383111 ^ protectionSeed << 7) - (protectionSeed & 65535) << 21)
               ^ protectionSeed >>> 16
         )) {
         if (var4.calcBlockBreakingDelta(
                  m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player,
                  m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.getEntityWorld(),
                  var1
               )
               >= var5
            && !var4.isAir()) {
            this.sendSequencedPacket(
               m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world,
               var2x -> new PlayerActionC2SPacket(Action.STOP_DESTROY_BLOCK, var1, var2, var2x)
            );
            if (((AntiCheatModule)NativeBridge.module(AntiCheatModule.class))
               .m$$ChrnjTEzNG9415EldTBjV1bblLHCb8rl3cr1B0xvFhThigK4iGQmHK8Tf7eQRZDifRrJtNEyyW3j8TSOiiuHiXTq7OGEPndVD(
                  ((int)(143571L - (protectionSeed >>> 16 & 65535) - (protectionSeed & 65535)) & 65535) << 16
                     | (int)(31222L - (protectionSeed >>> 16 & 65535) + (protectionSeed & 65535)) & 65535
               )) {
               this.sendSequencedPacket(
                  m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world,
                  var2x -> new PlayerActionC2SPacket(Action.ABORT_DESTROY_BLOCK, var1, var2, var2x)
               );
            }
         }
      }
   }

   @ModifyExpressionValue(
      method = "updateBlockBreakingProgress(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/math/Direction;)Z",
      at = @At(value = "FIELD", target = "Lnet/minecraft/client/network/ClientPlayerInteractionManager;blockBreakingCooldown:I", ordinal = 0)
   )
   private int m$$8JEZ0BThuKzPaLZeXGk9jfyc50n8ZvmqhtyGzhGsYALZr70RjQivwGC6hPiEHR71VnREezS7wBukCY9laK2ztJSo0yj3XSXd0(int var1) {
      return ((AutoToolModule)NativeBridge.module(AutoToolModule.class)).isToggled()
            && ((java.lang.Boolean)(((AutoToolModule)NativeBridge.module(AutoToolModule.class))
               .m$$OB4loHr1sr57ZbX6BbF4qBUuKrUPPAnnBdGdSkhLJzYpD36JMFoRCfQmf8lEBBm4gdO14C1e2mq1GhEFFxV0kqUq72sOhZuDY
               .getValue()))
         ? 0
         : var1;
   }

   @Override
   public boolean isBreakingBlock() {
      return this.breakingBlock;
   }

   @Override
   public void setBreakingBlock(boolean var1) {
      this.breakingBlock = var1;
   }

   @Override
   public float getBreakingProgress() {
      return this.currentBreakingProgress;
   }

   @Override
   public void setBreakingProgress(float var1) {
      this.currentBreakingProgress = var1;
   }

   @Override
   public BlockPos getCurrentBreakingBlock() {
      return this.currentBreakingPos;
   }

   @Override
   public void setCurrentBreakingBlock(BlockPos var1) {
      this.currentBreakingPos = var1;
   }
}
