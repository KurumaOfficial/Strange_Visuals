package me.mioclient.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.sugar.Local;
import me.mioclient.MioContract1416;
import me.mioclient.MioType0373;
import me.mioclient.NoHitDelayModule;
import me.mioclient.SwingModule;
import me.mioclient.ViewModelModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.PotionItem;
import net.minecraft.item.ShieldItem;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import org.joml.Quaternionfc;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(value = HeldItemRenderer.class, priority = 9999)
public abstract class MioType1833 {
   private static ViewModelModule m$$0k3WQuFXXC8YTRduuL5fMGoEVTAXFzeKR0qEgid0INvv2mMIKku8XhhzkIdBxu8LiAIZN2bTgUq67uA69m1e3TnGKg64LKDA5;
   private static SwingModule m$$spthk78mcvflOtxRlfr3oUQyjA422NDDmg2jOOroJ9X9IBlTYhEKNGZXfonXBCHXEwIgtzjeuTZzY0hKOEf2zA2DyIntqqmCA;
   private static NoHitDelayModule m$$B4QStYrR3R8dD88gMsUs91qIdUm2Cf0qG7A5ikFVPOoxPojz1mqKbeAHlNN16Q3RoSnvzJnBSrujKkAH1e2FIPFH7YY0wDQSW;
   @Unique
   private static final Vector3f m$$ktdDlbHme3V9OD5NRXZwsvmi2p60K4D5mHyI6PLHpMN65KRd03qhvQ9HqR22vxNjJpCPqTvNeV4U0Uklw9Pez8kPnXVchbLhJ = new Vector3f(
      120.0F, 15.0F, 100.0F
   );
   @Unique
   private static final Vector3f m$$hHGQ6E1UYOnpd1eU4t3DOEE6E62Lip0MJ9uuiUjFAixR6JSSHkuFZimXriP0HrPqjROOuT4x9iZjFC3OCSTPpDQK7AH86AY8Q = new Vector3f(
      0.15F, 0.05F, 0.0F
   );
   @Unique
   private final Vector3f m$$LE6hns5B9m8Mq1dnxrwuMSHbzOXGfHalgNHMbOWYtXnZRwheOuQ4odhVuWZLnsWeXMt0sjmT24UEz6nXafY2nwpWhIkn0Pqqc = new Vector3f(1.0F);
   @Shadow
   private ItemStack mainHand;
   @Shadow
   private float equipProgressMainHand;
   @Shadow
   @Final
   private MinecraftClient client;
   @Shadow
   private ItemStack offHand;
   @Shadow
   private float equipProgressOffHand;
   private static int protectionSeed;

   @Shadow
   public abstract void resetEquipProgress(Hand var1);

   @Inject(
      method = "renderFirstPersonItem(Lnet/minecraft/client/network/AbstractClientPlayerEntity;FFLnet/minecraft/util/Hand;FLnet/minecraft/item/ItemStack;FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;I)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/render/item/HeldItemRenderer;renderItem(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/item/ItemStack;Lnet/minecraft/item/ItemDisplayContext;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;I)V"
      )
   )
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      AbstractClientPlayerEntity var1,
      float var2,
      float var3,
      Hand var4,
      float var5,
      ItemStack var6,
      float var7,
      MatrixStack var8,
      OrderedRenderCommandQueue var9,
      int var10,
      CallbackInfo var11
   ) {
      boolean var12 = false;
      float var13 = 0.0F;
      float var14 = 0.0F;
      float var15 = 0.0F;
      this.m$$LE6hns5B9m8Mq1dnxrwuMSHbzOXGfHalgNHMbOWYtXnZRwheOuQ4odhVuWZLnsWeXMt0sjmT24UEz6nXafY2nwpWhIkn0Pqqc.set(0.0F);
      if (((NoHitDelayModule)NativeBridge.module(NoHitDelayModule.class)).isToggled()
         && ((NoHitDelayModule)NativeBridge.module(NoHitDelayModule.class))
            .m$$LDsOpDgwttLV8GIZsJOF0zpXA7sEPP3ohQfgm6EWxnUdULXiIqRclWqKvctxyw34mg4b93vDwuvIK3qStbnh6SUfXGdcq5C3O(
               (~(527860704 - (~protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535) - (protectionSeed & 65535)
            )
         && var4 == Hand.MAIN_HAND
         && (
            !MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.isUsingItem()
               || !(
                  MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh
                     .player
                     .getOffHandStack()
                     .getItem() instanceof ShieldItem
               )
         )
         && MioType0373.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(
            MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.getMainHandStack(),
            -173259679 ^ protectionSeed
         )) {
         if (MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.getMainArm()
            == Arm.LEFT) {
            this.m$$LE6hns5B9m8Mq1dnxrwuMSHbzOXGfHalgNHMbOWYtXnZRwheOuQ4odhVuWZLnsWeXMt0sjmT24UEz6nXafY2nwpWhIkn0Pqqc
               .set(
                  this.m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
                     m$$ktdDlbHme3V9OD5NRXZwsvmi2p60K4D5mHyI6PLHpMN65KRd03qhvQ9HqR22vxNjJpCPqTvNeV4U0Uklw9Pez8kPnXVchbLhJ
                  )
               );
            var13 += m$$hHGQ6E1UYOnpd1eU4t3DOEE6E62Lip0MJ9uuiUjFAixR6JSSHkuFZimXriP0HrPqjROOuT4x9iZjFC3OCSTPpDQK7AH86AY8Q.x;
         } else {
            this.m$$LE6hns5B9m8Mq1dnxrwuMSHbzOXGfHalgNHMbOWYtXnZRwheOuQ4odhVuWZLnsWeXMt0sjmT24UEz6nXafY2nwpWhIkn0Pqqc
               .set(m$$ktdDlbHme3V9OD5NRXZwsvmi2p60K4D5mHyI6PLHpMN65KRd03qhvQ9HqR22vxNjJpCPqTvNeV4U0Uklw9Pez8kPnXVchbLhJ);
            var13 -= m$$hHGQ6E1UYOnpd1eU4t3DOEE6E62Lip0MJ9uuiUjFAixR6JSSHkuFZimXriP0HrPqjROOuT4x9iZjFC3OCSTPpDQK7AH86AY8Q.x;
         }

         var14 += m$$hHGQ6E1UYOnpd1eU4t3DOEE6E62Lip0MJ9uuiUjFAixR6JSSHkuFZimXriP0HrPqjROOuT4x9iZjFC3OCSTPpDQK7AH86AY8Q.y;
         var12 = true;
      }

      if (((ViewModelModule)NativeBridge.module(ViewModelModule.class)).isToggled()) {
         boolean var16 = var6.contains(DataComponentTypes.FOOD) || var6.getItem() instanceof PotionItem;
         boolean var17 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh
               .player
               .getActiveItem()
               .getItem()
            == var6.getItem();
         if (var16
            && var17
            && MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.isUsingItem()
            && !(Boolean)((ViewModelModule)NativeBridge.module(ViewModelModule.class))
               .m$$FFbNekQlDCneH4rKpSHxnrR7bLqpUy2Jz4NLH5n2Ugm1UDKxj9G9YZ0lfeLX0QijtdR1IJhenWRORGCVd8gtW9oD7cHdiDxw2
               .getValue()) {
            return;
         }

         if (var4 == Hand.MAIN_HAND) {
            var13 += var16 && var17
               ? 0.0F
               : -(Float)((ViewModelModule)NativeBridge.module(ViewModelModule.class))
                  .m$$JmSkmLkzCJgW82gv2rIBvozVbqlgBrqZ5MAG8kyzOcvdrqKcFCGgK6DWEBMDFhj7JktWB3SkVTVMnyffZ6cAqSwy5fC6yfLUg
                  .getValue();
            var14 += (Float)((ViewModelModule)NativeBridge.module(ViewModelModule.class))
               .m$$uLBG7XGetmm5DDHM1obhFTETeDqggbXS6YJdjttZYQa2Vin50GbKBsBxSCVpySvlxza88GUwoZ974b9jMzJ3ZQOJXd16ESinh
               .getValue();
            var15 = var16 && var17
               ? 0.0F
               : (Float)((ViewModelModule)NativeBridge.module(ViewModelModule.class))
                  .m$$wkjzvMTPb0UIl2SeQtt7PHWEkMT45gOzepmYDgKgCP6jouHJVkuURxYXsYAumWVxrMZsesNM8HMXg6pfKvA8vJg1tzlkUr8ac
                  .getValue();
            if (!var12) {
               this.m$$LE6hns5B9m8Mq1dnxrwuMSHbzOXGfHalgNHMbOWYtXnZRwheOuQ4odhVuWZLnsWeXMt0sjmT24UEz6nXafY2nwpWhIkn0Pqqc
                  .set(
                     (Float)((ViewModelModule)NativeBridge.module(ViewModelModule.class))
                        .m$$MdKi6JA06jAZP0UwSDvL5pfLPvpQKhioHz1i5ducEeLJKDwuw3Ql9mz6FRpVLeiCrooKqf5Xwvf41akNvy9ZnghOChA5JHN3i
                        .getValue(),
                     (Float)((ViewModelModule)NativeBridge.module(ViewModelModule.class))
                        .m$$J48JznejGkyNKgfAY2HitD493p9O0VAiHW1hV854vJODDSaoUzUMhoLKw2L8pLJNTUXIz9aR2kqlh2YR7DOyRvDSntR8VSkoM
                        .getValue(),
                     (Float)((ViewModelModule)NativeBridge.module(ViewModelModule.class))
                        .m$$Z3UxZYwqqyHV2f6nDrLRpB0rGZvieGv6aiISVU1GQe1Dm89g1e5sqJxe9DkAjthw7aK641x4lv7wLR3xTM7IZcNeX64db0zRq
                        .getValue()
                  );
            }
         } else {
            var13 += var16 && var17
               ? 0.0F
               : (Float)((ViewModelModule)NativeBridge.module(ViewModelModule.class))
                  .m$$0MUP9MEbSKj9k4vz76MJiQsJWvBYleoXI8sUMOrEtyPknv6rBIiC1jeKDK29gfKISiU5qKS0edpIZiZmBb8sO8Ppkus0A1ayW
                  .getValue();
            var14 = (Float)((ViewModelModule)NativeBridge.module(ViewModelModule.class))
               .m$$StZyYE1k20FX8omCxFeHKU7eA43bdjRUPwcyNHA5EFKMbVTrOe2j1UnjoSF0TvK69Li4MI2VS9n0oMPCbXIyjJ9lso98BQzuh
               .getValue();
            var15 = var16 && var17
               ? 0.0F
               : (Float)((ViewModelModule)NativeBridge.module(ViewModelModule.class))
                  .m$$NWfaQhzUf14RVgljAB8HDLrwyk5Krv6lITWObiafkXO2SbJrrP5RXmzqjT74s0eG6zSIYEXkyyB5UloCtPjf0HMhboukkuMhF
                  .getValue();
            this.m$$LE6hns5B9m8Mq1dnxrwuMSHbzOXGfHalgNHMbOWYtXnZRwheOuQ4odhVuWZLnsWeXMt0sjmT24UEz6nXafY2nwpWhIkn0Pqqc
               .set(
                  (Float)((ViewModelModule)NativeBridge.module(ViewModelModule.class))
                     .m$$bGRqagB4mNBwKWpiWjrBaEDB22kcrIA3tcFAe1PCYCI592w4GjfUo6voJ4YVJpzT9hFAjS0ozNZQQIhbeREfTT2Es3kAFnq7v
                     .getValue(),
                  (Float)((ViewModelModule)NativeBridge.module(ViewModelModule.class))
                     .m$$mKTeXSUvtUPIAa2yBEOZthFtJJElPiLuHsKstuSFLFpyGOtNjrYecNwd2xfTi5DrCKNAsD1aFRnoqd9mAHlMmnjvATkkQpSFQ
                     .getValue(),
                  (Float)((ViewModelModule)NativeBridge.module(ViewModelModule.class))
                     .m$$wfOJ9hSpnm1Brn4t1OrAcVYRUMMS3xt6BvhqrOZ0kWWE1pdbHv4qbtIk2b555r6VQz4Dfc20m2gyxEtaKRh4x3uiMBtvGnvW7
                     .getValue()
               );
         }

         Vector3f var18 = ((ViewModelModule)NativeBridge.module(ViewModelModule.class))
            .m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW(
               var4,
               ((1157969354 ^ protectionSeed << 3) - (protectionSeed & 65535) >>> 13 | (1157969354 ^ protectionSeed << 3) - (protectionSeed & 65535) << 19)
                  ^ protectionSeed >>> 8
            );
         var8.scale(var18.x, var18.y, var18.z);
      }

      if (MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.getMainArm() == Arm.LEFT) {
         var13 = -var13;
      }

      var8.translate(var13, var14, var15);
      var8.multiply(
         RotationAxis.NEGATIVE_X.rotationDegrees(this.m$$LE6hns5B9m8Mq1dnxrwuMSHbzOXGfHalgNHMbOWYtXnZRwheOuQ4odhVuWZLnsWeXMt0sjmT24UEz6nXafY2nwpWhIkn0Pqqc.x)
      );
      var8.multiply(
         RotationAxis.POSITIVE_Y.rotationDegrees(this.m$$LE6hns5B9m8Mq1dnxrwuMSHbzOXGfHalgNHMbOWYtXnZRwheOuQ4odhVuWZLnsWeXMt0sjmT24UEz6nXafY2nwpWhIkn0Pqqc.y)
      );
      var8.multiply(
         RotationAxis.POSITIVE_Z.rotationDegrees(this.m$$LE6hns5B9m8Mq1dnxrwuMSHbzOXGfHalgNHMbOWYtXnZRwheOuQ4odhVuWZLnsWeXMt0sjmT24UEz6nXafY2nwpWhIkn0Pqqc.z)
      );
   }

   @Inject(method = "renderArmHoldingItem(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;IFFLnet/minecraft/util/Arm;)V", at = @At("HEAD"))
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      MatrixStack var1, OrderedRenderCommandQueue var2, int var3, float var4, float var5, Arm var6, CallbackInfo var7
   ) {
      if (((ViewModelModule)NativeBridge.module(ViewModelModule.class)).isToggled()
         && (Boolean)((ViewModelModule)NativeBridge.module(ViewModelModule.class))
            .m$$Qp2efvbvYVdD9QxrvYfE49o17zoL0tmFurXZPJq6Hvjpqxo90UVT6GV3HpxiOee6rGPU8V0Eptt37bis077HV2lc7KogpxYvs
            .getValue()) {
         float var8 = -(Float)((ViewModelModule)NativeBridge.module(ViewModelModule.class))
            .m$$JmSkmLkzCJgW82gv2rIBvozVbqlgBrqZ5MAG8kyzOcvdrqKcFCGgK6DWEBMDFhj7JktWB3SkVTVMnyffZ6cAqSwy5fC6yfLUg
            .getValue();
         if (MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.getMainArm()
            == Arm.LEFT) {
            var8 = -var8;
         }

         var1.translate(
            var8,
            (Float)((ViewModelModule)NativeBridge.module(ViewModelModule.class))
               .m$$uLBG7XGetmm5DDHM1obhFTETeDqggbXS6YJdjttZYQa2Vin50GbKBsBxSCVpySvlxza88GUwoZ974b9jMzJ3ZQOJXd16ESinh
               .getValue(),
            (Float)((ViewModelModule)NativeBridge.module(ViewModelModule.class))
               .m$$wkjzvMTPb0UIl2SeQtt7PHWEkMT45gOzepmYDgKgCP6jouHJVkuURxYXsYAumWVxrMZsesNM8HMXg6pfKvA8vJg1tzlkUr8ac
               .getValue()
         );
         var1.scale(
            (Float)((ViewModelModule)NativeBridge.module(ViewModelModule.class))
               .m$$uePAZ6l4LiYHTdDv67je0JfodaYxOFWmiEvTFQFsUIlnQGBXqZZlIR0juUFXisPwMLl0TrbUxJEF8V7FdvcsHoN7IFwew37zX
               .getValue(),
            (Float)((ViewModelModule)NativeBridge.module(ViewModelModule.class))
               .m$$JdOD3ys90oOm7Q9LJrcEczcpmpZSMtimXTHoWBFMbXr8gDiwWIK3WwLMYlGKHf5sP51FtGFk6Hbuq6DIeW34SPdYEQ61xH65W
               .getValue(),
            (Float)((ViewModelModule)NativeBridge.module(ViewModelModule.class))
               .m$$rn8SqXWW0a5IY8gprEv1Aw8GllR9piUskYU4WeTmAcbqDlv0GXUh8B66N0Ay3ar8i7I9RFXC22XGOnxhRfCS2HvmdWb4LAs7Y
               .getValue()
         );
      }
   }

   @ModifyArgs(
      method = "renderItem(FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/network/ClientPlayerEntity;I)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/render/item/HeldItemRenderer;renderFirstPersonItem(Lnet/minecraft/client/network/AbstractClientPlayerEntity;FFLnet/minecraft/util/Hand;FLnet/minecraft/item/ItemStack;FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;I)V"
      ),
      require = 0
   )
   private void m$$bUWHXOl5q9gtMqphOOFyoH7SPiBmOoF4zXpNxaoKx5BeBiK3vxkDfxkSbfpJaqsNI7bUOnfoGQh6zb6Mr5kRtzG8yWGbGybso(Args var1) {
      Hand var2 = var1.get(
         ((-1846547070 ^ protectionSeed << 7) - (protectionSeed & 65535) >>> 11 | (-1846547070 ^ protectionSeed << 7) - (protectionSeed & 65535) << 21)
            ^ protectionSeed >>> 16
      );
      float var3 = var1.<Float>get(
         ((int)(63405L - (protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535 & 65535) << 16
            | (int)(63409L - (protectionSeed >>> 16 & 65535)) ^ protectionSeed & 65535 & 65535
      );
      var1.set(
         ((int)(63405L - (protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535 & 65535) << 16
            | (int)(63409L - (protectionSeed >>> 16 & 65535)) ^ protectionSeed & 65535 & 65535,
         ((ViewModelModule)NativeBridge.module(ViewModelModule.class))
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var2, var3)
      );
   }

   @Inject(method = "renderFirstPersonItem(Lnet/minecraft/client/network/AbstractClientPlayerEntity;FFLnet/minecraft/util/Hand;FLnet/minecraft/item/ItemStack;FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;I)V", at = @At("HEAD"), cancellable = true)
   private void m$$5oW47g4JXltHL1QD95CicVF4v6qXtOPLYWg7BNYaozDVPvu2sjzrHSpWIPbCkeXpKw35OxlAGpdleLqCSTZy5O2XX0W8hNYU6(
      AbstractClientPlayerEntity var1,
      float var2,
      float var3,
      Hand var4,
      float var5,
      ItemStack var6,
      float var7,
      MatrixStack var8,
      OrderedRenderCommandQueue var9,
      int var10,
      CallbackInfo var11
   ) {
      if (((NoHitDelayModule)NativeBridge.module(NoHitDelayModule.class)).isToggled() && var4 == Hand.OFF_HAND && var6.isOf(Items.SHIELD)) {
         var11.cancel();
      }
   }

   @WrapWithCondition(
      method = "renderItem(FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/network/ClientPlayerEntity;I)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/util/math/MatrixStack;multiply(Lorg/joml/Quaternionfc;)V")
   )
   private boolean m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(MatrixStack var1, Quaternionfc var2) {
      return !((ViewModelModule)NativeBridge.module(ViewModelModule.class)).isToggled()
         || !(Boolean)((ViewModelModule)NativeBridge.module(ViewModelModule.class))
            .m$$M9bjbTzPAcKFSygH6N9kwujCIX2KoZz0pBsjWKVTmzjT0XVgOEIkhirLPB8qRiWbuxKJ9o0QMHf6RHxBbppYaiNeiUmEWZ2er
            .getValue();
   }

   @ModifyExpressionValue(method = "updateHeldItems()V", at = @At(value = "INVOKE", target = "Lnet/minecraft/util/math/MathHelper;clamp(FFF)F", ordinal = 2))
   private float m$$bUWHXOl5q9gtMqphOOFyoH7SPiBmOoF4zXpNxaoKx5BeBiK3vxkDfxkSbfpJaqsNI7bUOnfoGQh6zb6Mr5kRtzG8yWGbGybso(float var1) {
      if (((SwingModule)NativeBridge.module(SwingModule.class)).isToggled()
         && ((SwingModule)NativeBridge.module(SwingModule.class))
               .m$$BLIVPwNqHUUXCmIayByRNRQY0sWGrYM8uapKnP8d05DHfC9WrXYixM7bu7BjJcaIstTDVj34Nh4t2pJHyrMfuqDuk5vgczWY1
               .getValue()
            != SwingModule.MioEnum1790.VANILLA) {
         boolean var2 = ((SwingModule)NativeBridge.module(SwingModule.class))
               .m$$BLIVPwNqHUUXCmIayByRNRQY0sWGrYM8uapKnP8d05DHfC9WrXYixM7bu7BjJcaIstTDVj34Nh4t2pJHyrMfuqDuk5vgczWY1
               .getValue()
            == SwingModule.MioEnum1790.ONE_EIGHT;
         float var3 = this.client.player.getAttackCooldownProgress(1.0F);
         if (var2) {
            var3 = 1.0F;
         }

         boolean var4 = !ItemStack.areItemsAndComponentsEqual(
            this.mainHand,
            MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.getMainHandStack()
         );
         float var5 = var2 ? -0.6F : -0.4F;
         return MathHelper.clamp((var4 ? 0.0F : var3 * var3 * var3) - this.equipProgressMainHand, var5, 0.4F);
      } else {
         return var1;
      }
   }

   @ModifyExpressionValue(method = "updateHeldItems()V", at = @At(value = "INVOKE", target = "Lnet/minecraft/util/math/MathHelper;clamp(FFF)F", ordinal = 3))
   private float m$$6Q5pXj0sesMuEiMFCZb7gH7mY0BfIhoLKPXhQ2sOYjhGeVzl7wV6FDOHKCwgxBC5CxJXmJdsemcZyfRw01sqb1c2G5Dd5mTDr(float var1) {
      if (((SwingModule)NativeBridge.module(SwingModule.class)).isToggled()
         && ((SwingModule)NativeBridge.module(SwingModule.class))
               .m$$BLIVPwNqHUUXCmIayByRNRQY0sWGrYM8uapKnP8d05DHfC9WrXYixM7bu7BjJcaIstTDVj34Nh4t2pJHyrMfuqDuk5vgczWY1
               .getValue()
            != SwingModule.MioEnum1790.VANILLA) {
         boolean var2 = !ItemStack.areItemsAndComponentsEqual(
            this.offHand,
            MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.getOffHandStack()
         );
         if (((SwingModule)NativeBridge.module(SwingModule.class))
                  .m$$BLIVPwNqHUUXCmIayByRNRQY0sWGrYM8uapKnP8d05DHfC9WrXYixM7bu7BjJcaIstTDVj34Nh4t2pJHyrMfuqDuk5vgczWY1
                  .getValue()
               == SwingModule.MioEnum1790.ONE_TWELVE
            && (Boolean)((SwingModule)NativeBridge.module(SwingModule.class))
               .m$$oyRwUKSipjZj0m84heAnyvVmah4HBAwqT63VVeL99q12Nmu0Hgc54R8HZeRi7rfwHjUdzCiOL4Jn2D0y7Q1euvVfHPCBnwjAF
               .getValue()
            && ((SwingModule)NativeBridge.module(SwingModule.class))
               .m$$Jl7s3dC2MTxBzbCWktcOGKYyWRgHw2BD58iWER5PIWKZRRWiw0TDVXRrrbT0uSFCkKCV4ujIvo5TgvP7PitBKDsYnu7nKhlwl(
                  ((-861145270 ^ protectionSeed << 3) - (protectionSeed & 65535) >>> 13 | (-861145270 ^ protectionSeed << 3) - (protectionSeed & 65535) << 19)
                     ^ protectionSeed >>> 8
               )) {
            var2 = true;
         }

         return MathHelper.clamp((var2 ? 0 : 1) - this.equipProgressOffHand, -0.4F, 0.4F);
      } else {
         return var1;
      }
   }

   @ModifyExpressionValue(
      method = "renderFirstPersonItem(Lnet/minecraft/client/network/AbstractClientPlayerEntity;FFLnet/minecraft/util/Hand;FLnet/minecraft/item/ItemStack;FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;I)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/AbstractClientPlayerEntity;isUsingRiptide()Z")
   )
   private boolean m$$6Q5pXj0sesMuEiMFCZb7gH7mY0BfIhoLKPXhQ2sOYjhGeVzl7wV6FDOHKCwgxBC5CxJXmJdsemcZyfRw01sqb1c2G5Dd5mTDr(boolean var1) {
      return ((ViewModelModule)NativeBridge.module(ViewModelModule.class)).isToggled()
            && ((java.lang.Boolean)(((ViewModelModule)NativeBridge.module(ViewModelModule.class))
               .m$$H9EdlPQonGmgY6ym8wLveH41t0i4sW7xJPYPdvrLE2BIuBT4Ti4unukh7L3fKdVVE2W8ZlweAlR1jevjogpCsqmo2v1xv6nbn
               .getValue()))
         ? false
         : var1;
   }

   @ModifyArgs(method = "applyEquipOffset(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/util/Arm;F)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/util/math/MatrixStack;translate(FFF)V"))
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      Args var1, @Local(argsOnly = true) Arm var2
   ) {
      if (((ViewModelModule)NativeBridge.module(ViewModelModule.class)).isToggled()
         && (Boolean)((ViewModelModule)NativeBridge.module(ViewModelModule.class))
            .m$$l1QJ43no337v7F3uwzfSocUyvT8PmXlpks8U3yFr6ZzdoPgLGFAJeIsGZdEpT6jA0gL9zXmZWsBEazAbWKGgq6UXpeCsATpk2
            .getValue()
         && !MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh
            .player
            .getStackInArm(var2)
            .isOf(Items.SHIELD)) {
         var1.set(1, -0.52F);
      }
   }

   @ModifyArgs(
      method = "applyEatOrDrinkTransformation(Lnet/minecraft/client/util/math/MatrixStack;FLnet/minecraft/util/Arm;Lnet/minecraft/item/ItemStack;Lnet/minecraft/entity/player/PlayerEntity;)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/util/math/MatrixStack;translate(FFF)V", ordinal = 0)
   )
   private void m$$6Q5pXj0sesMuEiMFCZb7gH7mY0BfIhoLKPXhQ2sOYjhGeVzl7wV6FDOHKCwgxBC5CxJXmJdsemcZyfRw01sqb1c2G5Dd5mTDr(Args var1) {
      if (((ViewModelModule)NativeBridge.module(ViewModelModule.class)).isToggled()) {
         var1.set(
            1,
            var1.<Float>get(1)
               * (Float)((ViewModelModule)NativeBridge.module(ViewModelModule.class))
                  .m$$ImivXKWgQUKiTqWD2bV8o8olo9npj5okIa3W4qkB3ByKDLAvEQlEFd4Vk8IsOJe73inkqmF2BOnEyZeoCvPWb4JOIazl6kKfE
                  .getValue()
         );
      }
   }

   @Unique
   private Vector3f m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(Vector3f var1) {
      return var1.set(var1.x, -var1.y, -var1.z);
   }
}
