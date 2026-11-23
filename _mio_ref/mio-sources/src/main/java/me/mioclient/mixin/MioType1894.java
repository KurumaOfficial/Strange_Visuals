package me.mioclient.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import me.mioclient.AnimationsModule;
import me.mioclient.AutoCrystalModule;
import me.mioclient.MioContract0756;
import me.mioclient.MioContract1508;
import me.mioclient.MioEnum1049;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.entity.model.EndCrystalEntityModel;
import net.minecraft.client.render.entity.state.EndCrystalEntityRenderState;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(EndCrystalEntityModel.class)
public class MioType1894 {
   private static AutoCrystalModule m$$vaB3gBt4yJCAoJcp46c4MTFbjD7EXaefk2hmyDRyT1D1D1lCJ5KBLCmg6IJpc0c1quHscNdual08z0rAj9seuyWKnJzaW0Bfh;
   private static AnimationsModule m$$ylOYRtU2qoPXSddKZHYFh8n8eA9c39lpe08RdTJkSqXWwjDbfsxSqecl4zK1O7La1Vb41qfWabySaZtNICiQvvtabDYdVfWNO;
   @Shadow
   @Final
   public ModelPart base;
   @Shadow
   @Final
   public ModelPart innerGlass;
   @Shadow
   @Final
   public ModelPart outerGlass;
   @Shadow
   @Final
   public ModelPart cube;
   private static int protectionSeed;

   @ModifyExpressionValue(
      method = "setAngles(Lnet/minecraft/client/render/entity/state/EndCrystalEntityRenderState;)V",
      at = @At(value = "FIELD", target = "Lnet/minecraft/client/render/entity/state/EndCrystalEntityRenderState;age:F", ordinal = 0),
      require = 0
   )
   private float m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      float var1, @Local(argsOnly = true) EndCrystalEntityRenderState var2
   ) {
      return var1 * this.m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(var2);
   }

   @Unique
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(ModelPart var1, boolean var2) {
      var1.hidden = var2;
   }

   @Unique
   private float m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(EndCrystalEntityRenderState var1) {
      Entity var2 = MioContract1508.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1);
      float var3 = 1.0F;
      if (var2.age
            < (
               ((-1101905656 ^ protectionSeed) - (protectionSeed & 65535) << 7 | (-1101905656 ^ protectionSeed) - (protectionSeed & 65535) >>> 25)
                  ^ protectionSeed << 8
            )
         && ((AutoCrystalModule)NativeBridge.module(AutoCrystalModule.class)).isToggled()
         && ((MioEnum1049)((AutoCrystalModule)NativeBridge.module(AutoCrystalModule.class))
               .m$$JxkfcPxbVj9kibw2ZAgxjE2DgQ3LUTrs8mxJYDzDEtAwsD8VTlhiE6AoxwjikI1qj4iovWEN4hCGhDFhPdfYiop9KDxqZSUsa
               .getValue())
            .m$$KXTKnUaSKvCTCQQzzovEL4knq153SSxpu8M9jJNWdnuoK5T6cHz3RAvxX9ckcv1KUOb0f9PnvEgkxTYIjjpef36oIy6HROX0Z()
         && ((MioContract0756)var2).isMioAttacked()) {
         var3 = 1.5F;
      }

      if (((AnimationsModule)NativeBridge.module(AnimationsModule.class)).isToggled()
         && (Boolean)((AnimationsModule)NativeBridge.module(AnimationsModule.class))
            .m$$UOBNyaPfLw8PgquqwDHiNZeXD2BUawqY9fHcPlWURQE1D3FO8R5ZI0mKa9FIwvKqa00JU4E0RXZmZTSfz2iHdadlr2tnjr0zn
            .getValue()) {
         var3 *= (Float)((AnimationsModule)NativeBridge.module(AnimationsModule.class))
            .m$$bPmqQKnZTWxWvN74OamSoBIXDHCMwLK53ZvwkPUSukBtVjxttZUArb5YbqdykYWOabk9Yz0HFbgZpGiBTBLJpkpijNYgTZcCA
            .getValue();
         this.m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
            this.base,
            ((AnimationsModule)NativeBridge.module(AnimationsModule.class))
               .m$$AcykhH1Z6oaECx7ss6rM7O5uDmRPkne5gIQwRjolmdpjFxyoF3ki0DoYbCtlBNdvP8uGxpGUQrJDxxXfqUkra5oAvDVcyPk2z(
                  0, (19109 ^ protectionSeed >>> 16 & 65535) << 16 | 64471 - (protectionSeed & 65535) & 65535
               )
         );
         this.m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
            this.outerGlass,
            ((AnimationsModule)NativeBridge.module(AnimationsModule.class))
               .m$$AcykhH1Z6oaECx7ss6rM7O5uDmRPkne5gIQwRjolmdpjFxyoF3ki0DoYbCtlBNdvP8uGxpGUQrJDxxXfqUkra5oAvDVcyPk2z(
                  1,
                  ((int)(76329L - (protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535 & 65535) << 16
                     | (int)(93703L - (protectionSeed >>> 16 & 65535)) ^ protectionSeed & 65535 & 65535
               )
         );
         this.m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
            this.innerGlass,
            ((AnimationsModule)NativeBridge.module(AnimationsModule.class))
               .m$$AcykhH1Z6oaECx7ss6rM7O5uDmRPkne5gIQwRjolmdpjFxyoF3ki0DoYbCtlBNdvP8uGxpGUQrJDxxXfqUkra5oAvDVcyPk2z(
                  (43568 ^ protectionSeed >>> 16 & 65535) << 16 | 57222 - (protectionSeed & 65535) & 65535,
                  (19109 ^ protectionSeed >>> 16 & 65535) << 16 | 64471 - (protectionSeed & 65535) & 65535
               )
         );
         this.m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
            this.cube,
            ((AnimationsModule)NativeBridge.module(AnimationsModule.class))
               .m$$AcykhH1Z6oaECx7ss6rM7O5uDmRPkne5gIQwRjolmdpjFxyoF3ki0DoYbCtlBNdvP8uGxpGUQrJDxxXfqUkra5oAvDVcyPk2z(
                  -1439623973 - (protectionSeed & 65535) + (protectionSeed >>> 16 & 65535) ^ protectionSeed,
                  ((-1243857784 ^ protectionSeed << 7) - (protectionSeed & 65535) >>> 11 | (-1243857784 ^ protectionSeed << 7) - (protectionSeed & 65535) << 21)
                     ^ protectionSeed >>> 16
               )
         );
         return var3;
      } else {
         return var3;
      }
   }
}
