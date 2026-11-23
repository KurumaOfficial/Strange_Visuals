package me.mioclient.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import java.awt.Color;
import me.mioclient.MioType1030;
import me.mioclient.NoRenderModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.model.Model;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.equipment.EquipmentRenderer;
import net.minecraft.client.render.entity.equipment.EquipmentModel.LayerType;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(EquipmentRenderer.class)
public class MioType1871 {
   @Unique
   private static NoRenderModule m$$DY6hpgOT54A4t7b5o3Sc52SYXM1vHIvRYAuoGlypBRVOkdL6mugr2p4ca4CT0laX19KMGXHavsZQfxRTQxzoPyHuh33v15LgC;
   @Unique
   private LayerType m$$gTxK2T8PNNUegGuP5gZ5Ccb7AAaDcjPr59HRaTOMWYnU9SqUQ2R6Haf1fBvDzoOZjwIG9GMZIXyYZA9QSy6DQc56pq9Gc3IRL;
   private static int protectionSeed;

   @Inject(method = "render(Lnet/minecraft/client/render/entity/equipment/EquipmentModel$LayerType;Lnet/minecraft/registry/RegistryKey;Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lnet/minecraft/item/ItemStack;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;ILnet/minecraft/util/Identifier;II)V", at = @At("HEAD"))
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      LayerType var1,
      RegistryKey var2,
      Model var3,
      Object var4,
      ItemStack var5,
      MatrixStack var6,
      OrderedRenderCommandQueue var7,
      int var8,
      @Nullable Identifier var9,
      int var10,
      int var11,
      CallbackInfo var12
   ) {
      this.m$$gTxK2T8PNNUegGuP5gZ5Ccb7AAaDcjPr59HRaTOMWYnU9SqUQ2R6Haf1fBvDzoOZjwIG9GMZIXyYZA9QSy6DQc56pq9Gc3IRL = var1;
   }

   @ModifyArgs(
      method = "render(Lnet/minecraft/client/render/entity/equipment/EquipmentModel$LayerType;Lnet/minecraft/registry/RegistryKey;Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lnet/minecraft/item/ItemStack;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;ILnet/minecraft/util/Identifier;II)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/render/command/RenderCommandQueue;submitModel(Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/RenderLayer;IIILnet/minecraft/client/texture/Sprite;ILnet/minecraft/client/render/command/ModelCommandRenderer$CrumblingOverlayCommand;)V"
      )
   )
   private void m$$8JEZ0BThuKzPaLZeXGk9jfyc50n8ZvmqhtyGzhGsYALZr70RjQivwGC6hPiEHR71VnREezS7wBukCY9laK2ztJSo0yj3XSXd0(Args var1) {
      if (!this.m$$VzuGEw6f0oKo5OLqk5sACQr9LQHPg3Qc8HhwotLIQj5JXB2qtiq3xzjlEgyJHGrlnNgWdwwfNlpx6ttdWyXwxa3j0loZzd98l()) {
         Color var2 = new Color(
            var1.<Integer>get(
               ((1608847789 ^ protectionSeed << 7) - (protectionSeed & 65535) >>> 11 | (1608847789 ^ protectionSeed << 7) - (protectionSeed & 65535) << 21)
                  ^ protectionSeed >>> 16
            )
         );
         float var3 = ((NoRenderModule)NativeBridge.module(NoRenderModule.class))
               .m$$Js5GQAqJX1nlSSyq80LEGiASCOzsHi03Va1RuwOAEhmSaR50Ni0CniYWFYsHZFw1aVRZS06GEu6Tzy0K2ec6oZjYDUxcWu63a(
                  (64357 ^ protectionSeed >>> 16 & 65535) << 16 | 43040 - (protectionSeed & 65535) & 65535
               )
            * ((NoRenderModule)NativeBridge.module(NoRenderModule.class))
               .m$$p7pcWvZdcgryrpQynL5WyesmWERW0szA3Dan8Io5MetDCclGtZPKVkExBpsN2BfN4wUrfrgoQZ5l9OKkl4erSAluhSs2Yo268(35623335 ^ protectionSeed);
         var1.set(
            (22202 ^ protectionSeed >>> 16 & 65535) << 16 | 42803 - (protectionSeed & 65535) & 65535,
            MioType1030.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var2, var3).hashCode()
         );
      }
   }

   @ModifyExpressionValue(
      method = "render(Lnet/minecraft/client/render/entity/equipment/EquipmentModel$LayerType;Lnet/minecraft/registry/RegistryKey;Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lnet/minecraft/item/ItemStack;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;ILnet/minecraft/util/Identifier;II)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/render/RenderLayers;armorCutoutNoCull(Lnet/minecraft/util/Identifier;)Lnet/minecraft/client/render/RenderLayer;"
      )
   )
   private RenderLayer m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      RenderLayer var1, @Local(ordinal = 1) Identifier var2
   ) {
      if (this.m$$VzuGEw6f0oKo5OLqk5sACQr9LQHPg3Qc8HhwotLIQj5JXB2qtiq3xzjlEgyJHGrlnNgWdwwfNlpx6ttdWyXwxa3j0loZzd98l()) {
         return var1;
      }

      float var3 = ((NoRenderModule)NativeBridge.module(NoRenderModule.class))
            .m$$Js5GQAqJX1nlSSyq80LEGiASCOzsHi03Va1RuwOAEhmSaR50Ni0CniYWFYsHZFw1aVRZS06GEu6Tzy0K2ec6oZjYDUxcWu63a(
               ((2047363889 ^ protectionSeed ^ protectionSeed << 1) >>> 3 | (2047363889 ^ protectionSeed ^ protectionSeed << 1) << 29)
                  ^ protectionSeed
                  ^ protectionSeed >>> 1
            )
         * ((NoRenderModule)NativeBridge.module(NoRenderModule.class))
            .m$$p7pcWvZdcgryrpQynL5WyesmWERW0szA3Dan8Io5MetDCclGtZPKVkExBpsN2BfN4wUrfrgoQZ5l9OKkl4erSAluhSs2Yo268(
               ((1130761289 ^ protectionSeed) - (protectionSeed & 65535) << 7 | (1130761289 ^ protectionSeed) - (protectionSeed & 65535) >>> 25)
                  ^ protectionSeed << 8
            );
      return var3 == 1.0F ? var1 : RenderLayers.entityTranslucent(var2);
   }

   @ModifyExpressionValue(
      method = "render(Lnet/minecraft/client/render/entity/equipment/EquipmentModel$LayerType;Lnet/minecraft/registry/RegistryKey;Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lnet/minecraft/item/ItemStack;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;ILnet/minecraft/util/Identifier;II)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/item/ItemStack;get(Lnet/minecraft/component/ComponentType;)Ljava/lang/Object;")
   )
   private Object m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(Object var1) {
      return ((NoRenderModule)NativeBridge.module(NoRenderModule.class)).isToggled()
            && ((java.lang.Boolean)(((NoRenderModule)NativeBridge.module(NoRenderModule.class))
               .m$$x4oyqAKLNE54xpRbJbSmDQypMvppWh5qDu0irQN8ZI4NS7QSDtfuAl4sA46RDDdBpUsfQLwn5KwTMlocbp6H9vxViZGBiEbz9
               .getValue()))
         ? null
         : var1;
   }

   @Unique
   private boolean m$$VzuGEw6f0oKo5OLqk5sACQr9LQHPg3Qc8HhwotLIQj5JXB2qtiq3xzjlEgyJHGrlnNgWdwwfNlpx6ttdWyXwxa3j0loZzd98l() {
      return this.m$$gTxK2T8PNNUegGuP5gZ5Ccb7AAaDcjPr59HRaTOMWYnU9SqUQ2R6Haf1fBvDzoOZjwIG9GMZIXyYZA9QSy6DQc56pq9Gc3IRL == null
         ? false
         : this.m$$gTxK2T8PNNUegGuP5gZ5Ccb7AAaDcjPr59HRaTOMWYnU9SqUQ2R6Haf1fBvDzoOZjwIG9GMZIXyYZA9QSy6DQc56pq9Gc3IRL != LayerType.HUMANOID
            && this.m$$gTxK2T8PNNUegGuP5gZ5Ccb7AAaDcjPr59HRaTOMWYnU9SqUQ2R6Haf1fBvDzoOZjwIG9GMZIXyYZA9QSy6DQc56pq9Gc3IRL != LayerType.HUMANOID_LEGGINGS;
   }
}
