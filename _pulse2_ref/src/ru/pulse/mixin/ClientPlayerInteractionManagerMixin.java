package ru.pulse.mixin;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.Packet;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pulse.bO;
import pulse.bQ;
import pulse.bV;
import pulse.cn;
import pulse.kC;
import pulse.lY;
import pulse.qQ;

@Environment(EnvType.CLIENT)
@Mixin({MultiPlayerGameMode.class})
public class ClientPlayerInteractionManagerMixin {
   @Inject(
      method = {"ensureHasSentCarriedItem"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void pulse$guardSyncWhenNoPlayer(CallbackInfo var1) {
      if (Minecraft.getInstance().player == null) {
         var1.cancel();
      }
   }

   @Inject(
      method = {"useItem"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onInteractItem(Player var1, InteractionHand var2, CallbackInfoReturnable<InteractionResult> var3) {
      ClientLevel var4 = Minecraft.getInstance().level;
      cn var5 = new cn(var1, var4, var2);
      bO.a.post(var5);
      if (var5.c()) {
         var3.setReturnValue(InteractionResult.FAIL);
      }
   }

   @Inject(
      method = {"startDestroyBlock"},
      at = {@At("HEAD")}
   )
   private void pulse$onAttackBlock(BlockPos var1, Direction var2, CallbackInfoReturnable<Boolean> var3) {
      bO.a.post(new bQ(var1, var2));
   }

   @Inject(
      method = {"dropItem"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onDropSelectedItem(LocalPlayer var1, boolean var2, CallbackInfo var3) {
      bV var4 = new bV(var1.getInventory().getSelectedSlot(), var2);
      bO.a.post(var4);
      if (var4.c()) {
         var3.cancel();
      } else {
         qQ.a(var1.getMainHandItem(), var2);
      }
   }

   @WrapWithCondition(
      method = {"attack"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/ClientPacketListener;send(Lnet/minecraft/network/protocol/Packet;)V"
      )}
   )
   private boolean pulse$suppressAttackPacket(ClientPacketListener var1, Packet<?> var2, Player var3, Entity var4) {
      return !this.pulse$isFakeTarget(var4);
   }

   @WrapWithCondition(
      method = {"interact"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/ClientPacketListener;send(Lnet/minecraft/network/protocol/Packet;)V"
      )}
   )
   private boolean pulse$suppressInteractPacket(ClientPacketListener var1, Packet<?> var2, Player var3, Entity var4, EntityHitResult var5, InteractionHand var6) {
      return !this.pulse$isFakeTarget(var4);
   }

   @Unique
   private boolean pulse$isFakeTarget(Entity var1) {
      lY var2 = kC.ay;
      return var2 != null && var2.a(var1);
   }

   @Inject(
      method = {"useItem"},
      at = {@At("HEAD")}
   )
   private void pulse$telemetryUseHead(Player var1, InteractionHand var2, CallbackInfoReturnable<InteractionResult> var3) {
      qQ.a(var1, var2);
   }

   @Inject(
      method = {"useItem"},
      at = {@At("RETURN")}
   )
   private void pulse$telemetryUseReturn(Player var1, InteractionHand var2, CallbackInfoReturnable<InteractionResult> var3) {
      qQ.b((InteractionResult)var3.getReturnValue());
   }

   @Inject(
      method = {"useItemOn"},
      at = {@At("HEAD")}
   )
   private void pulse$telemetryPlaceHead(LocalPlayer var1, InteractionHand var2, BlockHitResult var3, CallbackInfoReturnable<InteractionResult> var4) {
      qQ.a(var1, var2, var3);
   }

   @Inject(
      method = {"useItemOn"},
      at = {@At("RETURN")}
   )
   private void pulse$telemetryPlaceReturn(LocalPlayer var1, InteractionHand var2, BlockHitResult var3, CallbackInfoReturnable<InteractionResult> var4) {
      qQ.a((InteractionResult)var4.getReturnValue());
   }

   @Inject(
      method = {"destroyBlock"},
      at = {@At("HEAD")}
   )
   private void pulse$telemetryBreakHead(BlockPos var1, CallbackInfoReturnable<Boolean> var2) {
      qQ.a(var1);
   }

   @Inject(
      method = {"destroyBlock"},
      at = {@At("RETURN")}
   )
   private void pulse$telemetryBreakReturn(BlockPos var1, CallbackInfoReturnable<Boolean> var2) {
      Boolean var3 = (Boolean)var2.getReturnValue();
      qQ.b(var3 != null && var3);
   }

   @Inject(
      method = {"interact"},
      at = {@At("HEAD")}
   )
   private void pulse$telemetryInteractEntity(
      Player var1, Entity var2, EntityHitResult var3, InteractionHand var4, CallbackInfoReturnable<InteractionResult> var5
   ) {
      qQ.a(var1, var2, var4);
   }

   @Inject(
      method = {"handleContainerInput"},
      at = {@At("HEAD")}
   )
   private void pulse$telemetryClickSlot(int var1, int var2, int var3, ContainerInput var4, Player var5, CallbackInfo var6) {
      qQ.a(var1, var2, var3, var4, var5);
   }

   @Inject(
      method = {"handleInventoryButtonClick"},
      at = {@At("HEAD")}
   )
   private void pulse$telemetryClickButton(int var1, int var2, CallbackInfo var3) {
      qQ.a(var1, var2);
   }
}
