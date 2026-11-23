package me.mioclient.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import me.mioclient.MioType0771;
import me.mioclient.MioType0857;
import me.mioclient.MioType1202;
import me.mioclient.MioType1673;
import me.mioclient.TooltipsModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.font.DrawnTextConsumer.Transformation;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.DrawContext.HoverType;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix3x2fStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(DrawContext.class)
public abstract class MioType1959 {
   @Unique
   private boolean m$$vYmvKkoGoxAwvIJ8uHYQp648gia9QX51HIZxR6OEv69QrxxiYlgxBY3CS6zuh6X71fT6VTt8ktfs8HGRT1AmDry8Bv3nPtSJo;
   private static TooltipsModule tooltips;
   private static int protectionSeed;

   @Shadow
   public abstract void drawItem(ItemStack var1, int var2, int var3);

   @Shadow
   public abstract Matrix3x2fStack getMatrices();

   @Shadow
   public abstract void drawStackCount(TextRenderer var1, ItemStack var2, int var3, int var4, @Nullable String var5);

   @Shadow
   protected abstract Transformation getTransformationForCurrentState(float var1);

   @Inject(
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/DrawContext;drawItemBar(Lnet/minecraft/item/ItemStack;II)V"),
      method = "drawStackOverlay(Lnet/minecraft/client/font/TextRenderer;Lnet/minecraft/item/ItemStack;IILjava/lang/String;)V"
   )
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      TextRenderer var1, ItemStack var2, int var3, int var4, @Nullable String var5, CallbackInfo var6
   ) {
      if (((TooltipsModule)NativeBridge.module(TooltipsModule.class)).isToggled()
         && (Boolean)((TooltipsModule)NativeBridge.module(TooltipsModule.class))
            .m$$D4rLJtDbT5dSKW8nQOCUkQDa9dAyBBTLqMo1KIBkfgTWAGg7F1Q0GpMd3EDMdvEWkMAlaTOGW2ypSl0gKfqB0TxKBS71BZSG1
            .getValue()) {
         for (MioType1673 var8 : ((java.util.List<me.mioclient.MioType1673>) (java.util.List) (((TooltipsModule)NativeBridge.module(TooltipsModule.class)).m$$SGSeozg2M5X0cWhzEZ6zhw62FfLbPdfTKefdr5E2wSzFNnLZR58VMr0z7VJ9upc8QxXu7wy5TzPQpJujKr3mqplzvvPwd27fu))) {
            if (var8.m$$NccSBxqgAMkh3KKGqZt1CoN7LrqQyjuMQzWVLL52Y33mgALbIWcmLkdQpdquiTuQzY9t9aMDo3JsomHOra8fZBvio5ooYolui(
                     ((int)(80963L - (protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535 & 65535) << 16
                        | (int)(68437L - (protectionSeed >>> 16 & 65535)) ^ protectionSeed & 65535 & 65535
                  )
                  == var2
               && var8.m$$w7R4Pl2fbwbY6H93sNV62U2yDproolR1X8WsjmkbJTXQ3kg5vV49PRmSPf7QqTR7eG77YYJJpTy2HMch7ZGDe0dE4VqUupVFQ(
                     (-1389852267 ^ protectionSeed & 65535) - (protectionSeed >> 16 & 65535)
                  )
                  != null) {
               ((TooltipsModule)NativeBridge.module(TooltipsModule.class))
                  .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                     (DrawContext)(java.lang.Object)(this),
                     var8.m$$w7R4Pl2fbwbY6H93sNV62U2yDproolR1X8WsjmkbJTXQ3kg5vV49PRmSPf7QqTR7eG77YYJJpTy2HMch7ZGDe0dE4VqUupVFQ(
                        ((-193362917 ^ protectionSeed) - (protectionSeed & 65535) << 7 | (-193362917 ^ protectionSeed) - (protectionSeed & 65535) >>> 25)
                           ^ protectionSeed << 8
                     ),
                     var3,
                     var4
                  );
               break;
            }
         }
      }
   }

   @Inject(method = "drawStackCount(Lnet/minecraft/client/font/TextRenderer;Lnet/minecraft/item/ItemStack;IILjava/lang/String;)V", at = @At("HEAD"), cancellable = true)
   private void m$$5oW47g4JXltHL1QD95CicVF4v6qXtOPLYWg7BNYaozDVPvu2sjzrHSpWIPbCkeXpKw35OxlAGpdleLqCSTZy5O2XX0W8hNYU6(
      TextRenderer var1, ItemStack var2, int var3, int var4, String var5, CallbackInfo var6
   ) {
      if (!this.m$$vYmvKkoGoxAwvIJ8uHYQp648gia9QX51HIZxR6OEv69QrxxiYlgxBY3CS6zuh6X71fT6VTt8ktfs8HGRT1AmDry8Bv3nPtSJo) {
         if (MioType1202.m$$zQTkxwL5JbBaWu8HvCbdDPdrvsCsFuWfDDXuoamMtXrtjKHGUqUM77E2ePTHRBymL3AfRaZCCHu30vzKVivJEDOMF0j7D1sTk(
               ((-1570435583 ^ protectionSeed << 7) - (protectionSeed & 65535) >>> 11 | (-1570435583 ^ protectionSeed << 7) - (protectionSeed & 65535) << 21)
                  ^ protectionSeed >>> 16
            )
            && var2.getCount() == 0) {
            this.m$$vYmvKkoGoxAwvIJ8uHYQp648gia9QX51HIZxR6OEv69QrxxiYlgxBY3CS6zuh6X71fT6VTt8ktfs8HGRT1AmDry8Bv3nPtSJo = true;
            this.drawStackCount(var1, var2, var3, var4, Formatting.RED + "0");
            var6.cancel();
            this.m$$vYmvKkoGoxAwvIJ8uHYQp648gia9QX51HIZxR6OEv69QrxxiYlgxBY3CS6zuh6X71fT6VTt8ktfs8HGRT1AmDry8Bv3nPtSJo = false;
         }
      }
   }

   @Inject(
      method = "drawTooltip(Lnet/minecraft/client/font/TextRenderer;Ljava/util/List;Ljava/util/Optional;IILnet/minecraft/util/Identifier;)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/DrawContext;drawTooltip(Lnet/minecraft/client/font/TextRenderer;Ljava/util/List;IILnet/minecraft/client/gui/tooltip/TooltipPositioner;Lnet/minecraft/util/Identifier;Z)V",
         shift = Shift.BEFORE
      ),
      cancellable = true
   )
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      TextRenderer var1, List var2, Optional var3, int var4, int var5, Identifier var6, CallbackInfo var7, @Local(ordinal = 1) List var8
   ) {
      if (MioType0857.m$$PD7BQVOrOh1muiFxj1fQhM1tuyh0bNSxQ7ysxTyLSlL2Zh3QLstIKJmyFaENXrpy3XaDGcPFJFxb5XjWY1UakdcWRSBNs7fMn(
         ((int)(61652L - (protectionSeed & 65535)) & 65535) << 16 | (int)((protectionSeed >>> 16 & 65535) - -7382L) & 65535
      )) {
         MioType0857.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(
            var8, (~(-150759521 - (~protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535) - (protectionSeed & 65535)
         );
         var7.cancel();
      }
   }

   @Inject(method = "getTextConsumer(Lnet/minecraft/client/gui/DrawContext$HoverType;Ljava/util/function/Consumer;)Lnet/minecraft/client/font/DrawnTextConsumer;", at = @At("HEAD"), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      HoverType var1, Consumer var2, CallbackInfoReturnable var3
   ) {
      if (MioType0771.m$$TOyDq8jGlw8L5lGqBYVcCpOmtVHcqUOPE5Sau0QvHgI5vNprIRDkbZhnRR4aRuTYQkoIeAr18OzT1h6XtSdEXXHQxdLf9hTQh) {
         MioType0771 var4 = new MioType0771(this.getTransformationForCurrentState(1.0F), (DrawContext)(java.lang.Object)(this), var1, var2);
         var3.setReturnValue(var4);
      }
   }
}
