package me.mioclient.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import java.awt.Color;
import me.mioclient.MioType1030;
import me.mioclient.SkyboxModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.render.fog.AtmosphericFogModifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(AtmosphericFogModifier.class)
public class MioType1853 {
   private static SkyboxModule m$$DSeLBniCp3YTtWdFwbGtTbLn1eR4TQkZFMXYrcY5anaiNeOSQUoyRuwkUuk109zvdPEEfM1keL31eAloODmWr5TfmaECxOQY9;
   private static int protectionSeed;

   @ModifyReturnValue(method = "getFogColor", at = @At("RETURN"))
   private int m$$6VfeBbPaLGnbefBt6Vgypq3xtB1fP6HzBmuEYMa8eHAqJj71BLlgB43EMvFqXBua6GlX2TOwuMCBZGvwnaw4QXNynlQ9T8lwv(int var1) {
      if (((SkyboxModule)NativeBridge.module(SkyboxModule.class)).isToggled()
         && ((SkyboxModule)NativeBridge.module(SkyboxModule.class))
            .m$$jEFbYJ8RCr5TONzP9D56wIPxVEp11C22OIGs2NBP0I8WJdg9aKaBid0EIygmkmWmiKWfjKGi0mjEGCTiEdbbq0oey3bKEpF9X(
               (964250982 ^ protectionSeed & 65535) - (protectionSeed >> 16 & 65535)
            )) {
         Color var2 = (Color)((SkyboxModule)NativeBridge.module(SkyboxModule.class))
            .m$$YI2sDHw4dE1fKbG2Q0PWaTNbsd4OAng3gxyCCBoUMexnBowSqJTByQeo5847VoWP5dPadazNLHI2RIZPAVX4CaartiCLc1as3
            .getValue();
         Color var3 = new Color(var1, true);
         return MioType1030.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var2, var3, var2.getAlpha() / 255.0F
            )
            .hashCode();
      } else {
         return var1;
      }
   }
}
