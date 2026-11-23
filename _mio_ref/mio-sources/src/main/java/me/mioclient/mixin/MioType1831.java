package me.mioclient.mixin;

import com.llamalad7.mixinextras.injector.ModifyReceiver;
import me.mioclient.MioContract1416;
import me.mioclient.MioType0312;
import me.mioclient.MioType1213;
import me.mioclient.MioType1470;
import me.mioclient.NoSlowModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.input.Input;
import net.minecraft.client.input.KeyboardInput;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.util.math.Vec2f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(KeyboardInput.class)
public class MioType1831 extends Input {
   private static NoSlowModule m$$IKlEQIZqScIvpnizOXUnjmfXo9i8vkLdOxVijusW9Qov0rKVnlIftJ6Jj0c1iu86AFNRLKxCdxqFMwjAZVzxR3gB6J9QTQ0vm;
   @Unique
   private final MioType0312 m$$vuX7RusdxxV4IkI02rtB7puV1Afu7mq40rBfV7iRnwxbeE6UxRnOLTS5y3MwS6XXE4qvBw5r4jkPKNBbMmNdBkkrWyKfgS809 = new MioType0312();
   @Shadow
   @Final
   private GameOptions settings;
   private static int protectionSeed;

   @Inject(method = "tick", at = @At("HEAD"), cancellable = true)
   private void m$$xs1j7N9mxKhUXHB6G5Gp9KAYMB73dF6JkG4rwVybDpjJpw2rKJ7qA62AZxVSWIz3LT4GaYKM4hev8eb4S24GKzHT7LpTeL2Vk(CallbackInfo var1) {
      MioType1470.MioType1471 var2 = new MioType1470.MioType1471((KeyboardInput)(java.lang.Object)(this));
      MioContract1416.m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z
         .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var2);
      if (var2.m$$BXxXQJ9sGJbt2sPekIUNRmcv1IMQaTijOr5E4MOLFUnrKfh64UYMbk6y0jkAen5LBqOMrcxRaNhzK27oxedehAl3x5kgcca9q()) {
         this.movementVector = new Vec2f(0.0F, 0.0F);
         MioType1470 var3 = new MioType1470(var2.m$$hj5oyKTZFzggN0KaFF0r24SH0jWRq33IpInpLwM69svQenG6ybdNhzrLPJM0YhlUtpzSxzQcnW8dZTR6YnMFhrWa698wr3sqq());
         MioContract1416.m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z
            .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var3);
         var1.cancel();
      }
   }

   @Inject(method = "tick", at = @At("TAIL"))
   private void m$$SLQLp3tRM4o77zEKErDfuRZc0JPSGMkzuNe9vu3JYTogpgvzHn8d1hvGNrVgKf23vsNqZrRRSeLEpp8kXyXAI5N4vunyjaZiz(CallbackInfo var1) {
      MioType1470 var2 = new MioType1470((KeyboardInput)(java.lang.Object)(this));
      MioContract1416.m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z
         .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var2);
   }

   @ModifyReceiver(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/option/KeyBinding;isPressed()Z"))
   private KeyBinding m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(KeyBinding var1) {
      if (((NoSlowModule)NativeBridge.module(NoSlowModule.class)).isToggled()
         && ((NoSlowModule)NativeBridge.module(NoSlowModule.class))
            .m$$4BkkbPPYkeZr0XrbUy5DFHDduD754L7YtqZuBriSzSeauiMwow58lQbj0T72ltAPacQXjUaDndM0SOydbKF1mcoSxwg469cWS(
               ((int)(49042L - (protectionSeed >>> 16 & 65535) - (protectionSeed & 65535)) & 65535) << 16
                  | (int)(30655L - (protectionSeed >>> 16 & 65535) + (protectionSeed & 65535)) & 65535
            )
         && (Boolean)((NoSlowModule)NativeBridge.module(NoSlowModule.class))
            .m$$WHeXZVoX8MkiISlICYvhhVwUliQWkFTSeC7VZ0fdnX9hvImXzQqCBkiwSLpon0Vd9fYR2zLS17laM4zDPjgJYKv5RaAGouhFC
            .getValue()
         && var1 != this.settings.sneakKey) {
         int var2 = ((MioContract1929)var1).getKey().getCode();
         if (var2 == -1) {
            return var1;
         }

         this.m$$vuX7RusdxxV4IkI02rtB7puV1Afu7mq40rBfV7iRnwxbeE6UxRnOLTS5y3MwS6XXE4qvBw5r4jkPKNBbMmNdBkkrWyKfgS809
            .setPressed(MioType1213.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var2));
         return this.m$$vuX7RusdxxV4IkI02rtB7puV1Afu7mq40rBfV7iRnwxbeE6UxRnOLTS5y3MwS6XXE4qvBw5r4jkPKNBbMmNdBkkrWyKfgS809;
      } else {
         return var1;
      }
   }
}
