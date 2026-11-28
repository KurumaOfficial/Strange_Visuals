package ru.pulse.mixin.render.frame;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.ProjectionMatrixBuffer;
import net.minecraft.client.renderer.state.OptionsRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.state.level.PlayerRenderState;
import org.joml.Matrix4f;
import org.joml.Vector4fc;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.oC;
import pulse.oD;
import pulse.oF;
import pulse.oz;

@Mixin({GameRenderer.class})
public abstract class GameRendererFrameMixin {
   @Inject(
      method = {"extract(Lnet/minecraft/client/DeltaTracker;Z)V"},
      at = {@At("HEAD")}
   )
   private void pulse$extractStart(DeltaTracker var1, boolean var2, CallbackInfo var3) {
      oz.a();
   }

   @WrapOperation(
      method = {"extract(Lnet/minecraft/client/DeltaTracker;Z)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/Gui;extractRenderState(Lnet/minecraft/client/DeltaTracker;ZZ)V"
      )}
   )
   private void pulse$deferGuiExtraction(Gui var1, DeltaTracker var2, boolean var3, boolean var4, Operation<Void> var5) {
      if (var3) {
         ((GameRenderer)this).gameRenderState().guiRenderState.isHudHidden = var1.hud.isHidden();
      }

      oD.a(var2, var3, var4);
   }

   @Inject(
      method = {"render()V"},
      at = {@At("HEAD")}
   )
   private void pulse$frameStart(CallbackInfo var1) {
      oz.a(oC.b);
   }

   @ModifyArg(
      method = {"render()V"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/renderpearl/api/commands/CommandEncoder;clearColorAndDepthTextures(Lcom/mojang/renderpearl/api/textures/GpuTexture;Lorg/joml/Vector4fc;Lcom/mojang/renderpearl/api/textures/GpuTexture;D)V"
      )},
      index = 1
   )
   private Vector4fc pulse$clearColor(Vector4fc var1) {
      return oD.a(var1);
   }

   @Inject(
      method = {"render()V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;blitEntityOutline()V",
         shift = Shift.AFTER
      )}
   )
   private void pulse$afterOutline(CallbackInfo var1) {
      oz.a(oC.g);
   }

   @Inject(
      method = {"render()V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/GameRenderer;applyPostEffects()V",
         shift = Shift.AFTER
      )}
   )
   private void pulse$afterPost(CallbackInfo var1) {
      oz.a(oC.h);
   }

   @Inject(
      method = {"render()V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/render/GuiRenderer;render()V"
      )}
   )
   private void pulse$guiPhase(CallbackInfo var1) {
      oz.c();
   }

   @Inject(
      method = {"render()V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/render/GuiRenderer;render()V",
         shift = Shift.AFTER
      )}
   )
   private void pulse$afterGui(CallbackInfo var1) {
      oz.a(oC.l);
   }

   @Inject(
      method = {"render()V"},
      at = {@At("TAIL")}
   )
   private void pulse$frameEnd(CallbackInfo var1) {
      oz.d();
   }

   @Inject(
      method = {"render3dHud(Lnet/minecraft/client/renderer/state/level/CameraRenderState;Lnet/minecraft/client/renderer/state/level/PlayerRenderState;Lnet/minecraft/client/renderer/state/OptionsRenderState;Z)V"},
      at = {@At("HEAD")}
   )
   private void pulse$worldDone(CameraRenderState var1, PlayerRenderState var2, OptionsRenderState var3, boolean var4, CallbackInfo var5) {
      oz.a(oC.e);
   }

   @Inject(
      method = {"render3dHud(Lnet/minecraft/client/renderer/state/level/CameraRenderState;Lnet/minecraft/client/renderer/state/level/PlayerRenderState;Lnet/minecraft/client/renderer/state/OptionsRenderState;Z)V"},
      at = {@At("TAIL")}
   )
   private void pulse$afterHand(CameraRenderState var1, PlayerRenderState var2, OptionsRenderState var3, boolean var4, CallbackInfo var5) {
      oz.a(oC.f);
   }

   @WrapOperation(
      method = {"renderLevel()V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/ProjectionMatrixBuffer;getBuffer(Lorg/joml/Matrix4f;)Lcom/mojang/renderpearl/api/buffers/GpuBufferSlice;"
      )}
   )
   private GpuBufferSlice pulse$captureWorldView(ProjectionMatrixBuffer var1, Matrix4f var2, Operation<GpuBufferSlice> var3) {
      GpuBufferSlice var4 = (GpuBufferSlice)var3.call(new Object[]{var1, var2});
      oF.a(var2, var4, ((GameRenderer)this).gameRenderState().levelRenderState.cameraRenderState);
      return var4;
   }
}
