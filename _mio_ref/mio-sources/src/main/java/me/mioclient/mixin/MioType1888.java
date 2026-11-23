package me.mioclient.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import com.mojang.blaze3d.systems.RenderSystem;
import me.mioclient.FreeLookModule;
import me.mioclient.FreecamModule;
import me.mioclient.HUDModule;
import me.mioclient.MioClient;
import me.mioclient.MioContract1416;
import me.mioclient.MioType0235;
import me.mioclient.MioType0380;
import me.mioclient.MioType0527;
import me.mioclient.MioType0609;
import me.mioclient.MioType0910;
import me.mioclient.MioType1173;
import me.mioclient.MioType1643;
import me.mioclient.MioType1674;
import me.mioclient.MioType1682;
import me.mioclient.NameProtectModule;
import me.mioclient.NoBobModule;
import me.mioclient.NoRenderModule;
import me.mioclient.ShaderModule;
import me.mioclient.ViewModelModule;
import me.mioclient.ZoomModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameOverlayRenderer;
import net.minecraft.client.gui.render.GuiRenderer;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.screen.Overlay;
import net.minecraft.client.render.BufferBuilderStorage;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.render.block.BlockRenderManager;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.fog.FogRenderer;
import net.minecraft.client.render.fog.FogRenderer.FogType;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.math.MathHelper;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Quaternionf;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
public abstract class MioType1888 {
   private static ZoomModule m$$5HwscVG7VUe0mZqUcYTfURajFvYKYtdmSXluVcGqFkmxs0RGToPUUcxCcgACWcuF61V34pI35pPtOk8aKU5Ut1fru2NPlhDAz;
   private static NoRenderModule norender;
   private static ShaderModule shader;
   private static FreecamModule freecam;
   private static FreeLookModule freelook;
   private static ViewModelModule viewmodel;
   private static NoBobModule m$$IgPEJZxHL8xjI6V3XArxCF2g6fjHx5HS8yeU2LhmniBB4mgfuXgIHZiG4SeClz3BRmPKLeaL05PaBtr5IEfiFV8NX2UdxaBe0;
   private static HUDModule hud;
   @Unique
   private DrawContext m$$czMssKtoo9GcgqrNo0aifTLp1bvlh66CIIuxifLi9ceeeliIA3LOxteiTZTz2u1N3jIQa9c2RTtAdo2gAyahaNmExV0kaYlEv;
   @Final
   @Shadow
   private MinecraftClient client;
   @Shadow
   @Final
   public GuiRenderer guiRenderer;
   @Shadow
   @Final
   public FogRenderer fogRenderer;
   private boolean m$$FCldQXYtPz42rUfJLqgCocA5KUMJb4sf9BYv6dYI8jReAL3WmkT5nqtBmvd4xdUzQ0nDUMFBlMNiyv4uqNBAmGcrlrkkahXwv = false;
   private static int protectionSeed;

   @Shadow
   public abstract void tick();

   @Shadow
   public abstract void updateCrosshairTarget(float var1);

   @ModifyExpressionValue(method = "bobView(Lnet/minecraft/client/util/math/MatrixStack;F)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/util/math/MathHelper;sin(D)F"))
   private float m$$ss7s6SFl8lHu1FriRdsdoCPiA73UdI86VQbi265snFGby7JGp6tTJfTeehckXlAxGROQrQQ8t5Fo8Jlv6Rp84QgVsPL1j8kYB(float var1) {
      return MioType0910.m$$7cewYH7qmvMmt40MaxUJCnzzTGZ1jZ9idOrzGzkwR5aiAx7cWrX52MSvQiZliJdNin9d1JVvIjdr7I3gybp1FRLb92GDrvJdW() ? -var1 : var1;
   }

   @ModifyExpressionValue(method = "bobView(Lnet/minecraft/client/util/math/MatrixStack;F)V", at = @At(value = "INVOKE", target = "Ljava/lang/Math;abs(F)F"))
   private float m$$VzuGEw6f0oKo5OLqk5sACQr9LQHPg3Qc8HhwotLIQj5JXB2qtiq3xzjlEgyJHGrlnNgWdwwfNlpx6ttdWyXwxa3j0loZzd98l(float var1) {
      return MioType0910.m$$7cewYH7qmvMmt40MaxUJCnzzTGZ1jZ9idOrzGzkwR5aiAx7cWrX52MSvQiZliJdNin9d1JVvIjdr7I3gybp1FRLb92GDrvJdW() ? -var1 : var1;
   }

   @Inject(method = "<init>", at = @At("RETURN"))
   public void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      MinecraftClient var1, HeldItemRenderer var2, BufferBuilderStorage var3, BlockRenderManager var4, CallbackInfo var5
   ) {
      MioClient.m$$iOlDXvp3OBrRVSgkeGArKd4fAQI7hUaBiurFPmyOkqvRawNp869mNqVq2pHytvVJGCHk1Je5r1q7Zg0C9mTxcIXNjjUy2f8K6 = new MioType1682();
   }

   @Inject(method = "tiltViewWhenHurt(Lnet/minecraft/client/util/math/MatrixStack;F)V", at = @At("HEAD"), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      MatrixStack var1, float var2, CallbackInfo var3
   ) {
      if (((NoRenderModule)NativeBridge.module(NoRenderModule.class)).isToggled()
         && (Boolean)((NoRenderModule)NativeBridge.module(NoRenderModule.class))
            .m$$TDVuUgEsb7SY5H86NL7RfXvvExvyeRg8q1Iz5uBNDQrxflGYevp4FXcpsiXDfOHY86SSy8JTluPtzzG1hBOKqUhy3xGTAmoJk
            .getValue()) {
         var3.cancel();
      }
   }

   @Inject(method = "showFloatingItem(Lnet/minecraft/item/ItemStack;)V", at = @At("HEAD"), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(ItemStack var1, CallbackInfo var2) {
      if (var1.getItem() == Items.TOTEM_OF_UNDYING
         && ((NoRenderModule)NativeBridge.module(NoRenderModule.class)).isToggled()
         && (Boolean)((NoRenderModule)NativeBridge.module(NoRenderModule.class))
            .m$$KZFzo7tk373e1Lp5bVXRGOC0VhvWM0gPmxpfRAaUBjK39J6a5sI58I6vYhCNJWvFeeZa9baqOPCsYRt43OxUATWKBCFS9AAuK
            .getValue()) {
         var2.cancel();
      }
   }

   @WrapOperation(method = "renderWorld(Lnet/minecraft/client/render/RenderTickCounter;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/util/math/MathHelper;lerp(FFF)F"), require = 0)
   private float m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      float var1, float var2, float var3, Operation var4
   ) {
      return ((NoRenderModule)NativeBridge.module(NoRenderModule.class)).isToggled()
            && ((java.lang.Boolean)(((NoRenderModule)NativeBridge.module(NoRenderModule.class))
               .m$$tGvVJpGfGVcFx4maAlrHylCgLqslgg7VZYcnGZDWDRr3iM4ykmiaopI99uLO5WykTWxju8Ul86PwKCnostqSDbDFRUBdNYcrc
               .getValue()))
         ? 0.0F
         : MathHelper.lerp(var1, var2, var3);
   }

   @Inject(
      method = "renderWorld(Lnet/minecraft/client/render/RenderTickCounter;)V",
      at = @At(value = "INVOKE_STRING", target = "Lnet/minecraft/util/profiler/Profiler;swap(Ljava/lang/String;)V", args = "ldc=level")
   )
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      RenderTickCounter var1,
      CallbackInfo var2,
      @Local(ordinal = 0) Matrix4f var3,
      @Local(ordinal = 1) Matrix4f var4,
      @Local(ordinal = 1) float var5,
      @Local MatrixStack var6
   ) {
      MioType0910.m$$qoaEszaCJYHblnU6GS9D3BJ8E4A8Vvo1vDwnh6pd2Ns2NNOc0WpEVhQKZgNyTs4PawIB9Koxqg4APao45C5FBkHKHqMGf3T1O.set(var3);
      MioType0910.m$$I0hpFmod054zNFNRNklViSn90N0i3NKPOnZB9GIsU6sDSjcruMRMswhF3QKYlhkv7XFgVbDqrDQCyPsJEeo0eEn1UO2qzMoXs.set(RenderSystem.getModelViewMatrix());
   }

   @WrapWithCondition(
      method = "renderWorld(Lnet/minecraft/client/render/RenderTickCounter;)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/GameRenderer;renderHand(FZLorg/joml/Matrix4f;)V")
   )
   private boolean m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      GameRenderer var1, float var2, boolean var3, Matrix4f var4
   ) {
      return !((ShaderModule)NativeBridge.module(ShaderModule.class)).isToggled()
         || !(Boolean)((ShaderModule)NativeBridge.module(ShaderModule.class))
            .m$$rt6R76l9pdAIvdvdaqrUPCQ6ZbgY2KWlFrIswGjXyRVMFlTas2TSGuY4Fqd64DvgGoP5k9BAinMwjbOldh5LNBl8gXxOQ1O7t
            .getValue();
   }

   @WrapWithCondition(method = "bobView(Lnet/minecraft/client/util/math/MatrixStack;F)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/util/math/MatrixStack;translate(FFF)V"))
   private boolean m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      MatrixStack var1, float var2, float var3, float var4
   ) {
      if (!((NoBobModule)NativeBridge.module(NoBobModule.class)).isToggled()) {
         return true;
      }

      float var5 = (Float)((NoBobModule)NativeBridge.module(NoBobModule.class))
         .m$$jLMALrjZcp69m0NVhRT0pN1K9cdSGYUUNqzef1n0mkco65wYeoVkKEWQ3tWVstix2FP0idn7vWrr3UfFrdu5qD94D1FcrFJTp
         .getValue();
      if (var5 == 0.0F) {
         return true;
      }

      var1.translate(var2 * var5, var3 * var5, var4 * var5);
      return false;
   }

   @ModifyReturnValue(method = "getFov(Lnet/minecraft/client/render/Camera;FZ)F", at = @At(value = "RETURN", ordinal = 1))
   private float m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      float var1, @Local(argsOnly = true) boolean var2
   ) {
      if (var2) {
         return var1;
      }

      float var3 = 1.0F
         - ((ZoomModule)NativeBridge.module(ZoomModule.class))
            .m$$Mv617Q7EbjM3s6z6q3uFqhkw5ObPK5bv9myaqyhlmmSh1aCZAteIGFuB5TiLP9InPrn154vkIw136k1z1D7TzZkSgpiYVcPPO(
               (179 ^ protectionSeed & 0xFF) << 24
                  | (244 ^ protectionSeed >>> 8 & 0xFF) << 16
                  | (122 ^ protectionSeed >>> 16 & 0xFF) << 8
                  | 222 ^ protectionSeed >>> 24 & 0xFF
            );
      return ((ViewModelModule)NativeBridge.module(ViewModelModule.class)).isToggled()
            && ((java.lang.Boolean)(((ViewModelModule)NativeBridge.module(ViewModelModule.class))
               .m$$GutVfXbRyBek1w4phVRYp0rX1p4X85LSwRKCOq8DG9YfA08oK037SOhoYHirzXEyzmsVno3nkFS9MrrKiYUzanwJ4vTrYkinS
               .getValue()))
         ? ((Integer)((ViewModelModule)NativeBridge.module(ViewModelModule.class))
                  .m$$NPLCDAInnYkvedXZ7jzgwL7mn3PUsERSaRXRjuqwMUlrtjRt01mSm7Cs8G5eTQPSKxlGoTOWqyTMNcXt3lC2yyKpMIrHEprAF
                  .getValue())
               .intValue()
            * var3
         : var1 * var3;
   }

   @Inject(method = "renderHand(FZLorg/joml/Matrix4f;)V", at = @At("HEAD"), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      float var1, boolean var2, Matrix4f var3, CallbackInfo var4, @Share("backupMatrix") LocalRef var5
   ) {
      var5.set(new Matrix4f(var3));
      MioType0910.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         1.0F,
         1.0F,
         1.0F,
         ((NoRenderModule)NativeBridge.module(NoRenderModule.class))
            .m$$jLAbJHbUsJJWUCngEiEn1N1teuhzkall4lnmN8xaylWFQlHSrP4tKQzA58KXzy9vReiaBDeO1elz8DsVafsQhPzrE1aH13RdB(
               -93338445 ^ protectionSeed << 2 ^ protectionSeed >>> 1 ^ protectionSeed << 1
            )
      );
      if (((ViewModelModule)NativeBridge.module(ViewModelModule.class)).isToggled()
         && (Boolean)((ViewModelModule)NativeBridge.module(ViewModelModule.class))
            .m$$XsWkOH8JhdOs2hB5J8L2gR5bD6MdfUw2ufyILUfxtKtNRJxTZG82W2RF6UuBd9SLBgZxYmEZVG4ZXJdZBX8wdEsVxdvL4lsuZ
            .getValue()) {
         float var6 = -95.0F;
         float var7 = MioType1173.m$$K1ZKT9u1NACzxRYc0h3EcACKkzPKTw7iuhzF3xrGxx43FoEjSSyaW6ZekEILGmxdPSPAjTqskdFfSl4fLg3e90zsTF3kfrR8g;
         Quaternionf var8 = new Quaternionf().rotationYXZ((float)Math.toRadians(275.0), (float)Math.toRadians(-var7), 0.0F).conjugate();
         var3.set(new Matrix4f().rotation(var8));
      }

      if (((FreecamModule)NativeBridge.module(FreecamModule.class))
         .m$$pY58YTwIKYGo2KtkkpCnb1PHNNomBYPcVgraPkKaiS6PV4W7366NJSGNMGIHAw10RIZ6MVPfeE82AzX7o3NZVnIOYNQC9mgCs(
            ((24040422 ^ protectionSeed ^ protectionSeed << 1) >>> 3 | (24040422 ^ protectionSeed ^ protectionSeed << 1) << 29)
               ^ protectionSeed
               ^ protectionSeed >>> 1
         )) {
         var4.cancel();
      }
   }

   @Inject(method = "renderHand(FZLorg/joml/Matrix4f;)V", at = @At("RETURN"))
   private void m$$5oW47g4JXltHL1QD95CicVF4v6qXtOPLYWg7BNYaozDVPvu2sjzrHSpWIPbCkeXpKw35OxlAGpdleLqCSTZy5O2XX0W8hNYU6(
      float var1, boolean var2, Matrix4f var3, CallbackInfo var4, @Share("backupMatrix") LocalRef var5
   ) {
      MioType0910.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(1.0F, 1.0F, 1.0F, 1.0F);
      if (((ViewModelModule)NativeBridge.module(ViewModelModule.class)).isToggled()
         && (Boolean)((ViewModelModule)NativeBridge.module(ViewModelModule.class))
            .m$$XsWkOH8JhdOs2hB5J8L2gR5bD6MdfUw2ufyILUfxtKtNRJxTZG82W2RF6UuBd9SLBgZxYmEZVG4ZXJdZBX8wdEsVxdvL4lsuZ
            .getValue()) {
         var3.set((Matrix4fc)var5.get());
      }
   }

   @ModifyExpressionValue(
      method = "renderHand(FZLorg/joml/Matrix4f;)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/entity/EntityRenderManager;getLight(Lnet/minecraft/entity/Entity;F)I")
   )
   private int m$$VzuGEw6f0oKo5OLqk5sACQr9LQHPg3Qc8HhwotLIQj5JXB2qtiq3xzjlEgyJHGrlnNgWdwwfNlpx6ttdWyXwxa3j0loZzd98l(int var1) {
      return ((ViewModelModule)NativeBridge.module(ViewModelModule.class)).isToggled()
            && ((java.lang.Boolean)(((ViewModelModule)NativeBridge.module(ViewModelModule.class))
               .m$$XsWkOH8JhdOs2hB5J8L2gR5bD6MdfUw2ufyILUfxtKtNRJxTZG82W2RF6UuBd9SLBgZxYmEZVG4ZXJdZBX8wdEsVxdvL4lsuZ
               .getValue()))
         ? -1234717143 ^ protectionSeed
         : var1;
   }

   @WrapWithCondition(
      method = "renderWorld(Lnet/minecraft/client/render/RenderTickCounter;)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/hud/InGameOverlayRenderer;renderOverlays(ZFLnet/minecraft/client/render/command/OrderedRenderCommandQueue;)V"
      )
   )
   private boolean m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      InGameOverlayRenderer var1, boolean var2, float var3, OrderedRenderCommandQueue var4
   ) {
      return !MioClient.m$$iOlDXvp3OBrRVSgkeGArKd4fAQI7hUaBiurFPmyOkqvRawNp869mNqVq2pHytvVJGCHk1Je5r1q7Zg0C9mTxcIXNjjUy2f8K6.m$$PiRI9hlbMvM38bRATdXHZiCtRGDei21hoB7cxAMKEb7yiG83hU5x84fqm7tbrffLMmTcG3VPgTgeTTeuAdP89DwDp2PuwyGqQ;
   }

   @Inject(method = "updateCrosshairTarget(F)V", at = @At("HEAD"), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(float var1, CallbackInfo var2) {
      if (((FreecamModule)NativeBridge.module(FreecamModule.class)).isToggled()
         && this.client.getCameraEntity() != null
         && !this.m$$FCldQXYtPz42rUfJLqgCocA5KUMJb4sf9BYv6dYI8jReAL3WmkT5nqtBmvd4xdUzQ0nDUMFBlMNiyv4uqNBAmGcrlrkkahXwv) {
         var2.cancel();
         Entity var3 = this.client.getCameraEntity();
         double var4 = var3.getX();
         double var6 = var3.getY();
         double var8 = var3.getZ();
         double var10 = var3.lastX;
         double var12 = var3.lastY;
         double var14 = var3.lastZ;
         float var16 = var3.getYaw();
         float var17 = var3.getPitch();
         float var18 = var3.lastYaw;
         float var19 = var3.lastPitch;
         var3.lastX = ((FreecamModule)NativeBridge.module(FreecamModule.class))
            .m$$RElKcvjQU3Zs3JXgaPS6G7p2CzoeOLRVg59TDoYswC0hZ6Di5TIaBHWswoMqBc1GF3wYs6O1vQim2AEtBOFVOn0sF54cVsLgx
            .x;
         var3.lastY = ((FreecamModule)NativeBridge.module(FreecamModule.class))
               .m$$RElKcvjQU3Zs3JXgaPS6G7p2CzoeOLRVg59TDoYswC0hZ6Di5TIaBHWswoMqBc1GF3wYs6O1vQim2AEtBOFVOn0sF54cVsLgx
               .y
            - var3.getEyeHeight(var3.getPose());
         var3.lastZ = ((FreecamModule)NativeBridge.module(FreecamModule.class))
            .m$$RElKcvjQU3Zs3JXgaPS6G7p2CzoeOLRVg59TDoYswC0hZ6Di5TIaBHWswoMqBc1GF3wYs6O1vQim2AEtBOFVOn0sF54cVsLgx
            .z;
         var3.setYaw(
            ((FreecamModule)NativeBridge.module(FreecamModule.class)).m$$luaKuZRZq39NTdMDk9KwocWDe8Te7GOuDMC1X9RFzkumAeYkvD8DpQcQvnj2TF1menYPBgRhI6c9ZErt5boIx7PCx65hxvI6Q
         );
         var3.setHeadYaw(
            ((FreecamModule)NativeBridge.module(FreecamModule.class)).m$$luaKuZRZq39NTdMDk9KwocWDe8Te7GOuDMC1X9RFzkumAeYkvD8DpQcQvnj2TF1menYPBgRhI6c9ZErt5boIx7PCx65hxvI6Q
         );
         var3.setPitch(
            ((FreecamModule)NativeBridge.module(FreecamModule.class)).m$$JPlxxuOn7PUULs4dBLuHcLaaWUiyhgiRsB6RV8oZsTcjpgDcPJOu6T9IvH2Ngvdp56loW7veqQzSgi7jJ5KYJJKLAuy8Ps3JB
         );
         var3.lastYaw = ((FreecamModule)NativeBridge.module(FreecamModule.class)).m$$zhbSYawxR1cVffGGEYoRQxb9zNs7JfdWkwO5skQ5liXcmWNTCBt20HZjNF00FMKNvygrMnSf1uc1ajiMLrFDMBqu5UQF3J9l1;
         var3.lastPitch = ((FreecamModule)NativeBridge.module(FreecamModule.class)).m$$sWUj5TSVSqkKFPkObNbQPNZRIL1IrFbhgVYnh8lerQxqCCKuy9l5TF0H63h2aYK3wcQXjvM0VbIqK3aXphIKKW3RhCtLPxp5s;
         this.m$$FCldQXYtPz42rUfJLqgCocA5KUMJb4sf9BYv6dYI8jReAL3WmkT5nqtBmvd4xdUzQ0nDUMFBlMNiyv4uqNBAmGcrlrkkahXwv = true;
         MioType0609.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
            () -> {
               MioType0527.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                  var3.getEntityPos(),
                  ((FreecamModule)NativeBridge.module(FreecamModule.class))
                     .m$$c5g8nV7ABqpH7THqQBZtfGLIZCljlCom0n3BsdOmuQQXXe1FXBHIxMqBnFPOWXUbzai8znhn9zwbHZDTvuiipnrz8qIQAxLOw
                     .x,
                  ((FreecamModule)NativeBridge.module(FreecamModule.class))
                        .m$$c5g8nV7ABqpH7THqQBZtfGLIZCljlCom0n3BsdOmuQQXXe1FXBHIxMqBnFPOWXUbzai8znhn9zwbHZDTvuiipnrz8qIQAxLOw
                        .y
                     - var3.getEyeHeight(var3.getPose()),
                  ((FreecamModule)NativeBridge.module(FreecamModule.class))
                     .m$$c5g8nV7ABqpH7THqQBZtfGLIZCljlCom0n3BsdOmuQQXXe1FXBHIxMqBnFPOWXUbzai8znhn9zwbHZDTvuiipnrz8qIQAxLOw
                     .z
               );
               this.updateCrosshairTarget(var1);
               MioType0527.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                  var3.getEntityPos(), var4, var6, var8
               );
            },
            ((-947050731 ^ protectionSeed << 3) - (protectionSeed & 65535) >>> 13 | (-947050731 ^ protectionSeed << 3) - (protectionSeed & 65535) << 19)
               ^ protectionSeed >>> 8
         );
         this.m$$FCldQXYtPz42rUfJLqgCocA5KUMJb4sf9BYv6dYI8jReAL3WmkT5nqtBmvd4xdUzQ0nDUMFBlMNiyv4uqNBAmGcrlrkkahXwv = false;
         var3.lastX = var10;
         var3.lastY = var12;
         var3.lastZ = var14;
         var3.setYaw(var16);
         var3.setPitch(var17);
         var3.lastYaw = var18;
         var3.lastPitch = var19;
      }

      if (((FreeLookModule)NativeBridge.module(FreeLookModule.class)).isToggled() && !((FreecamModule)NativeBridge.module(FreecamModule.class)).isToggled()) {
         var2.cancel();
      }
   }

   @Inject(
      method = "render(Lnet/minecraft/client/render/RenderTickCounter;Z)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screen/Screen;renderWithTooltip(Lnet/minecraft/client/gui/DrawContext;IIF)V",
         shift = Shift.BEFORE
      )
   )
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      RenderTickCounter var1, boolean var2, CallbackInfo var3, @Local DrawContext var4
   ) {
      NameProtectModule.m$$6wBLMxIedwf99EK6H4AuINp7g10aM7BxeLfsUHeLKCpCWLhQNrLFDIJfEfmjtXr2NFzUVxfrNSi64mKrCfuvoLFpxPMuFvcfh = true;
      if (this.client.currentScreen instanceof MioType0380 var5) {
         if (var5.m$$AIawk8PpIZSFJjBnfCMUE4Q3VxVJW9yvh7850RJiyC2Z12jFbDKvaqnADDN1LFOViRaBq2EhaN5LSx1JNJiwZdfnr0ju5EK8c(
            (201518611 ^ protectionSeed) >>> (protectionSeed & 31) | (201518611 ^ protectionSeed) << 32 - (protectionSeed & 31)
         )) {
            var5.m$$uQmbBEWZrx66yc3Kfk7HTnZTO6tFE4KV0WRKZ5aaK0XIESyH8B9WxJ7w9S30JkTg8rl0fuqEGrRGfYYLx6DkDGBEBRgoo8tFV(
                  ((int)(59131L - (protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535 & 65535) << 16
                     | (int)(75660L - (protectionSeed >>> 16 & 65535)) ^ protectionSeed & 65535 & 65535
               )
               .renderWithTooltip(
                  var4,
                  (18792 ^ protectionSeed >>> 16 & 65535) << 16 | 46694 - (protectionSeed & 65535) & 65535,
                  1231571284 ^ protectionSeed,
                  MioType0910.m$$prPi2tHC0EYQljFJ16N5j4EvTMzL3nDvWq94gazwdu0ffDOpwf2BPeezgzxDqvE0kBW9GT9342CR2fn3elCKD4wV2FnvCf5J3()
               );
         }

         this.guiRenderer.render(this.fogRenderer.getFogBuffer(FogType.NONE));
         this.guiRenderer.incrementFrame();
         MioType0910.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(this.client.getFramebuffer());
         MioType1674.m$$Kd8yzxL8L8CSwfgV85wncQFFedoQ5bXGr0fxW2wqNtZmHzHd7inW27xdyCK1Ei09pj8r7AldVXvRAwkwBrklfJZdWkyiRSyNx(
            -1645124947 ^ protectionSeed << 2 ^ protectionSeed >>> 1 ^ protectionSeed << 1
         );
         this.m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(var4, false);
      } else if (this.client.currentScreen != null) {
         this.guiRenderer.render(this.fogRenderer.getFogBuffer(FogType.NONE));
         this.guiRenderer.incrementFrame();
         MioType0910.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(this.client.getFramebuffer());
         this.m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(var4, true);
      }
   }

   @Inject(
      method = "render(Lnet/minecraft/client/render/RenderTickCounter;Z)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screen/Screen;renderWithTooltip(Lnet/minecraft/client/gui/DrawContext;IIF)V",
         shift = Shift.AFTER
      )
   )
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      RenderTickCounter var1, boolean var2, CallbackInfo var3
   ) {
      NameProtectModule.m$$6wBLMxIedwf99EK6H4AuINp7g10aM7BxeLfsUHeLKCpCWLhQNrLFDIJfEfmjtXr2NFzUVxfrNSi64mKrCfuvoLFpxPMuFvcfh = false;
      if (this.client.currentScreen instanceof MioType0380) {
         MioType1674.m$$IGNoHTXImACgTr05srfTZa7z9RMAuMVIX9J2N7x2T7faSiFmSjpjVxFgvkIRKWtCw7T3GPA9EA2FK3nnp6XCwGgTdOWeFR0oX(
            ((993573025 ^ protectionSeed) - (protectionSeed & 65535) << 7 | (993573025 ^ protectionSeed) - (protectionSeed & 65535) >>> 25)
               ^ protectionSeed << 8
         );
      }
   }

   @ModifyExpressionValue(
      method = "render(Lnet/minecraft/client/render/RenderTickCounter;Z)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/MinecraftClient;getOverlay()Lnet/minecraft/client/gui/screen/Overlay;", ordinal = 0)
   )
   private Overlay m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(Overlay var1, @Local DrawContext var2) {
      this.m$$czMssKtoo9GcgqrNo0aifTLp1bvlh66CIIuxifLi9ceeeliIA3LOxteiTZTz2u1N3jIQa9c2RTtAdo2gAyahaNmExV0kaYlEv = var2;
      this.m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(var2);
      return var1;
   }

   @Inject(method = "render(Lnet/minecraft/client/render/RenderTickCounter;Z)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/render/GuiRenderer;incrementFrame()V", shift = Shift.AFTER))
   private void m$$5oW47g4JXltHL1QD95CicVF4v6qXtOPLYWg7BNYaozDVPvu2sjzrHSpWIPbCkeXpKw35OxlAGpdleLqCSTZy5O2XX0W8hNYU6(
      RenderTickCounter var1, boolean var2, CallbackInfo var3
   ) {
      if (this.client.currentScreen == null) {
         MioType0910.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(this.client.getFramebuffer());
         this.m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
            this.m$$czMssKtoo9GcgqrNo0aifTLp1bvlh66CIIuxifLi9ceeeliIA3LOxteiTZTz2u1N3jIQa9c2RTtAdo2gAyahaNmExV0kaYlEv, true
         );
      }
   }

   @Inject(method = "render(Lnet/minecraft/client/render/RenderTickCounter;Z)V", at = @At("HEAD"))
   private void m$$Dn9M0JYOq3k6wN6twaASj1459JDW56rUqkAnjdWwdTnm4Uz1LDJ0rr8ABxgDyWnAZCwvJ2oz9HPxLKPhXRVsrk2lkbdrYA2jJ(
      RenderTickCounter var1, boolean var2, CallbackInfo var3
   ) {
      ((HUDModule)NativeBridge.module(HUDModule.class))
         .m$$7aIsGLf2r8oVJUszDmNNSdqG6Xqgw3Bs0EjSzzCeLdGyj4hHdpfe6F5zoPNPgVgnSdNtUuIe0eGnEF6ToijgKIVFpWXHkQEtI(
            MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen instanceof ChatScreen
               ? 12.0F
               : 0.0F,
            1869573973 - (protectionSeed & 65535) + (protectionSeed >>> 16 & 65535) ^ protectionSeed
         );
      MioClient.m$$nsR17iH5wJHLjSTYrGE0hcxBeL8FLk4Muy51DLlkFQTS3wyyIcVlRKLYV1FQikKMQe9tzN5qaDWcPXn0bwVUhvwCWagzVqAO5
         .m$$ZI88o7F1e5FvSppes6AJRol4nSzs5s8FPB1LBJLgRKv5V4d4xMBge0aycxil5kr9OL5dN3cS4sGbYGvjEa3kMJpoAtPH276LW(
            (942745626 ^ protectionSeed) >>> (protectionSeed & 31) | (942745626 ^ protectionSeed) << 32 - (protectionSeed & 31)
         );
   }

   public void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(DrawContext var1) {
      MatrixStack var2 = MioType1674.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1);
      if (!MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options.hudHidden
         && !MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh
            .debugHudEntryList
            .isF3Enabled()) {
         MioType1674.m$$Kd8yzxL8L8CSwfgV85wncQFFedoQ5bXGr0fxW2wqNtZmHzHd7inW27xdyCK1Ei09pj8r7AldVXvRAwkwBrklfJZdWkyiRSyNx(
            ((1230636188 ^ protectionSeed) - (protectionSeed & 65535) << 7 | (1230636188 ^ protectionSeed) - (protectionSeed & 65535) >>> 25)
               ^ protectionSeed << 8
         );
         MioType1643.MioType1645 var3 = MioType1643.MioType1645.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
            var2, var1, MioType0910.m$$prPi2tHC0EYQljFJ16N5j4EvTMzL3nDvWq94gazwdu0ffDOpwf2BPeezgzxDqvE0kBW9GT9342CR2fn3elCKD4wV2FnvCf5J3()
         );
         MioContract1416.m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z
            .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var3);
         MioType0235.m$$pxFxgnAYmefN38FGDiI7JyXOXFHcmZyMTAhrQ62IifAyWMFVnt7xlZUyhpeRLtfplwrFsyfFWv1okdrrXWbFH2jss2GBhM1wN();
         MioType1674.m$$IGNoHTXImACgTr05srfTZa7z9RMAuMVIX9J2N7x2T7faSiFmSjpjVxFgvkIRKWtCw7T3GPA9EA2FK3nnp6XCwGgTdOWeFR0oX(
            ((-963442554 ^ protectionSeed << 3) - (protectionSeed & 65535) >>> 13 | (-963442554 ^ protectionSeed << 3) - (protectionSeed & 65535) << 19)
               ^ protectionSeed >>> 8
         );
      }
   }

   @Unique
   public void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(DrawContext var1, boolean var2) {
      if (MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world != null) {
         boolean var3 = NameProtectModule.m$$6wBLMxIedwf99EK6H4AuINp7g10aM7BxeLfsUHeLKCpCWLhQNrLFDIJfEfmjtXr2NFzUVxfrNSi64mKrCfuvoLFpxPMuFvcfh;
         if (var3) {
            NameProtectModule.m$$6wBLMxIedwf99EK6H4AuINp7g10aM7BxeLfsUHeLKCpCWLhQNrLFDIJfEfmjtXr2NFzUVxfrNSi64mKrCfuvoLFpxPMuFvcfh = false;
         }

         if (var2) {
            MioType1674.m$$Kd8yzxL8L8CSwfgV85wncQFFedoQ5bXGr0fxW2wqNtZmHzHd7inW27xdyCK1Ei09pj8r7AldVXvRAwkwBrklfJZdWkyiRSyNx(
               (~((14588 ^ protectionSeed & 65535) & 65535) + 1 & 65535) << 16 | (47592 ^ protectionSeed >>> 16 & 65535) & 65535
            );
         }

         MatrixStack var4 = MioType1674.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1);
         if (!MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options.hudHidden
            && !MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh
               .debugHudEntryList
               .isF3Enabled()) {
            MioType1643 var5 = MioType1643.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var4, var1, MioType0910.m$$prPi2tHC0EYQljFJ16N5j4EvTMzL3nDvWq94gazwdu0ffDOpwf2BPeezgzxDqvE0kBW9GT9342CR2fn3elCKD4wV2FnvCf5J3()
            );
            MioContract1416.m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z
               .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var5);
         }

         MioType1643.MioType1644 var6 = MioType1643.MioType1644.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
            var4, var1, MioType0910.m$$prPi2tHC0EYQljFJ16N5j4EvTMzL3nDvWq94gazwdu0ffDOpwf2BPeezgzxDqvE0kBW9GT9342CR2fn3elCKD4wV2FnvCf5J3()
         );
         MioContract1416.m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z
            .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var6);
         MioType0235.m$$pxFxgnAYmefN38FGDiI7JyXOXFHcmZyMTAhrQ62IifAyWMFVnt7xlZUyhpeRLtfplwrFsyfFWv1okdrrXWbFH2jss2GBhM1wN();
         if (var2) {
            MioType1674.m$$IGNoHTXImACgTr05srfTZa7z9RMAuMVIX9J2N7x2T7faSiFmSjpjVxFgvkIRKWtCw7T3GPA9EA2FK3nnp6XCwGgTdOWeFR0oX(
               (~(-1084015075 - (~protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535) - (protectionSeed & 65535)
            );
         }

         if (var3) {
            NameProtectModule.m$$6wBLMxIedwf99EK6H4AuINp7g10aM7BxeLfsUHeLKCpCWLhQNrLFDIJfEfmjtXr2NFzUVxfrNSi64mKrCfuvoLFpxPMuFvcfh = true;
         }
      }
   }
}
