package me.mioclient.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReceiver;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import me.mioclient.ElytraFlyModule;
import me.mioclient.FreeLookModule;
import me.mioclient.FreecamModule;
import me.mioclient.MioContract1183;
import me.mioclient.MioContract1416;
import me.mioclient.MioEnum0880;
import me.mioclient.MioType0215;
import me.mioclient.MioType0869;
import me.mioclient.MioType1647;
import me.mioclient.NoRenderModule;
import me.mioclient.NoSlowModule;
import me.mioclient.VelocityModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.MovementType;
import net.minecraft.storage.NbtWriteView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.joml.Vector2f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public abstract class MioType1921 implements MioContract1183 {
   private static NoSlowModule m$$YblbNEZB5fjCJCmf6CHUowsoVMaPtZVcLwvbjTKU1TtAmTKyw0R6f36I6wWYU4c6BWZQAg7Y1sBrolW6sUMOTxoD5LF1nhiJE;
   private static ElytraFlyModule m$$ReERDkRAK9NzgIl3F3xB5FliRNMV3kYoyrkh4An5ggGgiRNh9JAHXhWg9KvWyafMzD8y3dJKYBQyOsclZzgvw5xq3xreir5X2;
   private static FreecamModule m$$9LFsDC0RYgZ5vxDx9xFc5kr1hSyjaW8v793YsmurRsM8EbrlueLMGUHhFQcDBBJ2AQ2QU3CTfGWugPk6RzrXTRUeIJInzIYhO;
   @Shadow
   private float yaw;
   @Shadow
   private float pitch;
   private static VelocityModule m$$vSySml33WJLfgBjBUplM4FN9uMMP8jihUgMVpbqcw6YFtmjBuAFWZig7T6coxlN0rRJAUB4czbr9qIqgrtN90Gt5hzweqQ8I1;
   private static FreeLookModule freelook;
   private static NoRenderModule norender;
   @Unique
   private float m$$C1gjpCAiphDCzkbOC0bqiNLeoy6h9IEn5c0B3MGKWSy23XVYPeqyHtxa8ef8tQFa9ETZBzv6YqNHPv6tmhtiuCuwS21oNIaBv;
   @Unique
   private float m$$BHaSsOXoFwHgaNHT1TYYH8qiiuoGUIoVDpc8O2DICwxQD0ckCmZvFfMkMxmkMmhwRfIw3qculPLm24DKfolmrj2tEuizOhOjE;
   @Unique
   private Vec3d m$$OJjr0fNeXFRXhFoRB0RwrXjcfqL9qEr6w1nwBjUpvRacEuuLCTVTMxrXRnBgcy36RPeQqjp7DszBVYVgMTtw5SyNsDS4q0JhP;
   private static int protectionSeed;

   @Shadow
   private Vec3d adjustMovementForCollisions(Vec3d var1) {
      return null;
   }

   @Shadow
   public abstract void move(MovementType var1, Vec3d var2);

   @Shadow
   @Override
   public abstract boolean equals(Object var1);

   @Shadow
   public abstract void setPosition(Vec3d var1);

   @Shadow
   public abstract void setPosition(double var1, double var3, double var5);

   @Shadow
   protected abstract void setRotation(float var1, float var2);

   @Shadow
   public abstract Vec3d getVelocity();

   @Shadow
   public abstract boolean isInPose(EntityPose var1);

   @Shadow
   public abstract Vec3d getRotationVector(float var1, float var2);

   @ModifyReceiver(method = "getVelocityMultiplier()F", at = @At(value = "INVOKE", target = "Lnet/minecraft/block/Block;getVelocityMultiplier()F"), require = 0)
   private Block m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(Block var1) {
      if (((java.lang.Object) this) != MinecraftClient.getInstance().player) {
         return var1;
      } else {
         return ((NoSlowModule)NativeBridge.module(NoSlowModule.class)).isToggled()
               && ((java.lang.Boolean)(((NoSlowModule)NativeBridge.module(NoSlowModule.class))
                  .m$$HLwzS4zw8Pd30tyMkhBQNlUqZ350B6FI6oblivrTS54WzCPQ0PG09egqQSYgHmkDDbefe4jmUCzqOhHiTv8DArP6AtcFuoHFT
                  .getValue()))
            ? Blocks.STONE
            : var1;
      }
   }

   @Inject(method = "pushAwayFrom(Lnet/minecraft/entity/Entity;)V", at = @At("HEAD"), cancellable = true)
   private void m$$5oW47g4JXltHL1QD95CicVF4v6qXtOPLYWg7BNYaozDVPvu2sjzrHSpWIPbCkeXpKw35OxlAGpdleLqCSTZy5O2XX0W8hNYU6(Entity var1, CallbackInfo var2) {
      if (this.equals(MinecraftClient.getInstance().player)
         && ((VelocityModule)NativeBridge.module(VelocityModule.class)).isToggled()
         && (Boolean)((VelocityModule)NativeBridge.module(VelocityModule.class))
            .m$$xdsWV7ztX91AJAj5ZE7wLeTaW86LAghUU23fakWVDT903gv9M4RgLSMoEfiRWxjj0OawIlbk2gialnRCMcpVCYH1ZZ9EJOqC1
            .getValue()) {
         var2.cancel();
      }
   }

   @ModifyExpressionValue(
      method = "updateMovementInFluid(Lnet/minecraft/registry/tag/TagKey;D)Z",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/fluid/FluidState;getVelocity(Lnet/minecraft/world/BlockView;Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/util/math/Vec3d;"
      )
   )
   private Vec3d m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(Vec3d var1) {
      return ((VelocityModule)NativeBridge.module(VelocityModule.class)).isToggled()
            && ((java.lang.Boolean)(((VelocityModule)NativeBridge.module(VelocityModule.class))
               .m$$WFjenZxb7KwdnN6OpxkUWG8Fx46h51WffgZWIvVQ6tc7tXh9DK30klKGontnFvC31aqicCyBwVuPpLUCq8Wq401XTnrilJlTP
               .getValue()))
         ? Vec3d.ZERO
         : var1;
   }

   @ModifyExpressionValue(
      method = "raycast(DFZ)Lnet/minecraft/util/hit/HitResult;",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/Entity;getRotationVec(F)Lnet/minecraft/util/math/Vec3d;")
   )
   private Vec3d m$$5oW47g4JXltHL1QD95CicVF4v6qXtOPLYWg7BNYaozDVPvu2sjzrHSpWIPbCkeXpKw35OxlAGpdleLqCSTZy5O2XX0W8hNYU6(Vec3d var1) {
      if (((FreeLookModule)NativeBridge.module(FreeLookModule.class)).isToggled()) {
         Vector2f var2 = ((FreeLookModule)NativeBridge.module(FreeLookModule.class))
            .m$$oKs1tANtKPxAHb1rVibuQSyNWq69YazbpHpvdqTVsAlyxfhasOX1EXyjhcp4OByRyWTlvSGAGEBBTHOjKS8UPHHAFPJtZLi3v(-880557860 ^ protectionSeed);
         return this.getRotationVector(var2.y(), var2.x());
      } else {
         return var1;
      }
   }

   @Inject(method = "changeLookDirection(DD)V", at = @At("HEAD"), cancellable = true)
   public void m$$5oW47g4JXltHL1QD95CicVF4v6qXtOPLYWg7BNYaozDVPvu2sjzrHSpWIPbCkeXpKw35OxlAGpdleLqCSTZy5O2XX0W8hNYU6(double var1, double var3, CallbackInfo var5) {
      if (!((FreecamModule)NativeBridge.module(FreecamModule.class)).isToggled()) {
         if (((FreeLookModule)NativeBridge.module(FreeLookModule.class)).isToggled()
            && MioContract1416.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(this)) {
            double var6 = var3 * 0.15;
            double var8 = var1 * 0.15;
            this.m$$C1gjpCAiphDCzkbOC0bqiNLeoy6h9IEn5c0B3MGKWSy23XVYPeqyHtxa8ef8tQFa9ETZBzv6YqNHPv6tmhtiuCuwS21oNIaBv = MathHelper.clamp(
               this.m$$C1gjpCAiphDCzkbOC0bqiNLeoy6h9IEn5c0B3MGKWSy23XVYPeqyHtxa8ef8tQFa9ETZBzv6YqNHPv6tmhtiuCuwS21oNIaBv + (float)var6,
               -MioType1647.m$$oYWvQZsEbpfDoTm4D0DoEIyWHeWi1TwkifHZ4VqXEdcdajalrFoLjDaoZPxmxe8hBVWwcpg7Gztpbos1dHWlS5pF19S3dmwjl,
               MioType1647.m$$oYWvQZsEbpfDoTm4D0DoEIyWHeWi1TwkifHZ4VqXEdcdajalrFoLjDaoZPxmxe8hBVWwcpg7Gztpbos1dHWlS5pF19S3dmwjl
            );
            this.m$$BHaSsOXoFwHgaNHT1TYYH8qiiuoGUIoVDpc8O2DICwxQD0ckCmZvFfMkMxmkMmhwRfIw3qculPLm24DKfolmrj2tEuizOhOjE += (float)var8;
            var5.cancel();
         }
      }
   }

   @ModifyExpressionValue(
      method = "move(Lnet/minecraft/entity/MovementType;Lnet/minecraft/util/math/Vec3d;)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/entity/Entity;adjustMovementForCollisions(Lnet/minecraft/util/math/Vec3d;)Lnet/minecraft/util/math/Vec3d;"
      )
   )
   private Vec3d m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      Vec3d var1, @Local(argsOnly = true) Vec3d var2
   ) {
      if (!MioContract1416.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(this)) {
         return this.adjustMovementForCollisions(var2);
      }

      LivingEntity var3 = (LivingEntity)(java.lang.Object)(this);
      float var4 = MioType0869.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
         var3, (55714 ^ protectionSeed >>> 16 & 65535) << 16 | 31809 - (protectionSeed & 65535) & 65535
      );
      MioType0215 var5 = new MioType0215(MioEnum0880.Pre, var4);
      MioContract1416.m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z
         .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var5);
      boolean var6 = var5.m$$ZjKXIAzzSO2YFsEbHep8hngfRqEXE4ReL77YfWlqJyLUb1IT98GcgOb7cU76m2LspQs4dJm5wkSwDV1jVSYAgosR8oPWHj79d();
      float var7 = var5.m$$Fjwhiq4CGQTtgSRpLM5UoNcKu9xIkx6rSG6MAPhcoHQSHkUNSRujqqUXa3erBRyFhnxmnVWSDx36LMDvwVg85nXAZxYtDXqRK();
      if (var6) {
         MioType0869.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var3, var7);
      }

      Vec3d var8 = this.adjustMovementForCollisions(var2);
      if (var6) {
         MioType0869.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var3, var4);
      }

      if (var8 != null) {
         MioContract1416.m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z
            .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(
               new MioType0215(MioEnum0880.Post, (float)var8.y)
            );
      }

      return var8;
   }

   @Inject(method = "getPose()Lnet/minecraft/entity/EntityPose;", at = @At("HEAD"), cancellable = true)
   private void m$$JsieKAYOHN38ZOy2bZ9BLebB9LExq4KKFe7lpitUf303cK4MHI1piUQmHR4Czm5c1pAx4DjwHnIKeOj2kljRe7VDsECNwBKA1(CallbackInfoReturnable var1) {
      if (((java.lang.Object) this) == MinecraftClient.getInstance().player && ((ElytraFlyModule)NativeBridge.module(ElytraFlyModule.class)).isToggled()) {
         if (((ElytraFlyModule)NativeBridge.module(ElytraFlyModule.class))
               .m$$2zYqD5diUjm9JRIYuegOE70FE6j3zhZv2LlWzrtQhPC92SMVUS38VnLktWHfisdyk2pij0RaJqmF1HIu0sVtSBqP3t1yGBzMq(
                  ((-1994138441 ^ protectionSeed ^ protectionSeed << 1) >>> 3 | (-1994138441 ^ protectionSeed ^ protectionSeed << 1) << 29)
                     ^ protectionSeed
                     ^ protectionSeed >>> 1
               )
            || ((ElytraFlyModule)NativeBridge.module(ElytraFlyModule.class))
               .m$$hHX0Lbs5aeFf0jkp0HwOYp6510jBugTK7d0itqJmJGY4G51oyGLrsLTqcwHqfWdnldYrJNbi5WCo56znyOFTAstBrGup1YQkx(
                  ((-885545509 ^ protectionSeed << 3) - (protectionSeed & 65535) >>> 13 | (-885545509 ^ protectionSeed << 3) - (protectionSeed & 65535) << 19)
                     ^ protectionSeed >>> 8
               )) {
            var1.setReturnValue(EntityPose.STANDING);
            var1.cancel();
         }
      }
   }

   @ModifyExpressionValue(method = "getCameraPosVec(F)Lnet/minecraft/util/math/Vec3d;", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/Entity;getStandingEyeHeight()F"))
   private float m$$8JEZ0BThuKzPaLZeXGk9jfyc50n8ZvmqhtyGzhGsYALZr70RjQivwGC6hPiEHR71VnREezS7wBukCY9laK2ztJSo0yj3XSXd0(float var1) {
      return ((NoRenderModule)NativeBridge.module(NoRenderModule.class)).isToggled()
            && ((java.lang.Boolean)(((NoRenderModule)NativeBridge.module(NoRenderModule.class))
               .m$$ePhGARtNdMnP1QlSqagO05N77EtRB60x9q1n7QDZkYWi8ehiBcqVdWvQDKAw8XWf1on5rNNulkGaazpTWoERYVIfhMlJkglik
               .getValue()))
            && this.isInPose(EntityPose.CROUCHING)
         ? 1.54F
         : var1;
   }

   @WrapOperation(
      method = "writeData(Lnet/minecraft/storage/WriteView;)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/Entity;writeCustomData(Lnet/minecraft/storage/WriteView;)V")
   )
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      Entity var1, WriteView var2, Operation var3
   ) {
      if (var2 instanceof NbtWriteView var4 && var4.getNbt().contains("mio_side_player")) {
         try {
            Object[] var7 = new Object[-1845043749 - (protectionSeed & 65535) + (protectionSeed >>> 16 & 65535) ^ protectionSeed];
            var7[0] = var1;
            var7[1] = var2;
            var3.call(var7);
         } catch (Throwable var6) {
         }
      } else {
         Object[] var10001 = new Object[((int)(14322L - (protectionSeed & 65535)) & 65535) << 16 | (int)((protectionSeed >>> 16 & 65535) - 37381L) & 65535];
         var10001[0] = var1;
         var10001[1] = var2;
         var3.call(var10001);
      }
   }

   @Inject(
      method = "baseTick()V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/util/profiler/Profiler;push(Ljava/lang/String;)V", ordinal = 0, shift = Shift.AFTER)
   )
   private void m$$XYlEuGJwbFA8qMPnqlOrUb9v43LuwBYbwPuM0f0t5XVmvBMxnqzwAYiwCcE3pgVfd2B2GiHt5sUgBhZ9pa3nWx4jJA7W20NUg(CallbackInfo var1) {
      this.m$$OJjr0fNeXFRXhFoRB0RwrXjcfqL9qEr6w1nwBjUpvRacEuuLCTVTMxrXRnBgcy36RPeQqjp7DszBVYVgMTtw5SyNsDS4q0JhP = this.getVelocity();
   }

   @Inject(method = "<init>", at = @At("TAIL"))
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      EntityType var1, World var2, CallbackInfo var3
   ) {
      this.m$$OJjr0fNeXFRXhFoRB0RwrXjcfqL9qEr6w1nwBjUpvRacEuuLCTVTMxrXRnBgcy36RPeQqjp7DszBVYVgMTtw5SyNsDS4q0JhP = Vec3d.ZERO;
   }

   @Unique
   @Override
   public float getCameraPitch() {
      return this.m$$C1gjpCAiphDCzkbOC0bqiNLeoy6h9IEn5c0B3MGKWSy23XVYPeqyHtxa8ef8tQFa9ETZBzv6YqNHPv6tmhtiuCuwS21oNIaBv;
   }

   @Unique
   @Override
   public float getCameraYaw() {
      return this.m$$BHaSsOXoFwHgaNHT1TYYH8qiiuoGUIoVDpc8O2DICwxQD0ckCmZvFfMkMxmkMmhwRfIw3qculPLm24DKfolmrj2tEuizOhOjE;
   }

   @Unique
   @Override
   public void setCameraPitch(float var1) {
      this.m$$C1gjpCAiphDCzkbOC0bqiNLeoy6h9IEn5c0B3MGKWSy23XVYPeqyHtxa8ef8tQFa9ETZBzv6YqNHPv6tmhtiuCuwS21oNIaBv = var1;
   }

   @Unique
   @Override
   public void setCameraYaw(float var1) {
      this.m$$BHaSsOXoFwHgaNHT1TYYH8qiiuoGUIoVDpc8O2DICwxQD0ckCmZvFfMkMxmkMmhwRfIw3qculPLm24DKfolmrj2tEuizOhOjE = var1;
   }

   @Override
   public Vec3d mio$getPrevVelocity() {
      return this.m$$OJjr0fNeXFRXhFoRB0RwrXjcfqL9qEr6w1nwBjUpvRacEuuLCTVTMxrXRnBgcy36RPeQqjp7DszBVYVgMTtw5SyNsDS4q0JhP;
   }
}
