package me.mioclient.mixin;

import me.mioclient.MioClient;
import me.mioclient.SkyboxModule;
import net.minecraft.client.MinecraftClient;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.world.dimension.DimensionType;
import net.minecraft.world.dimension.DimensionTypes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(DimensionType.class)
public class MioType1795 {
   private static int protectionSeed;

   @Inject(method = "timelines", at = @At("HEAD"), cancellable = true)
   private void m$$Crm1RCRWbUzubPLpyTZ6DREgs7NMNiOwSroiZknDErFOyLqNAoIzDmu5at0iQRUnOW1lUpdIf8b9JNnZgui7Ry2TsZxiAq019(CallbackInfoReturnable var1) {
      SkyboxModule var2 = (SkyboxModule)MioClient.m$$jGwXBdHl4gLNXMUb90RBTous4z7OlksYscG5OL7cbsED5Y0CuAC67xqyJSAmVW5kWR0SarvvriQE8w5fw2s70TRSk8i7N30zf
         .m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(SkyboxModule.class);
      if (var2.isToggled()
         && var2.m$$onrOZpitexFiWDHB4JecRyd4Irdtsn7WZ0C3XjB7tk0A6rIVS3LtTHCdvoMdIKUS3ynddEe5uAzAGf5CRMn1yG6Z0OwdL49Hw.getValue()
            == SkyboxModule.MioEnum0971.OVERWORLD) {
         MinecraftClient var3 = MinecraftClient.getInstance();
         if (var3.getNetworkHandler() != null) {
            Registry var4 = (Registry)var3.getNetworkHandler().getRegistryManager().getOptional(RegistryKeys.DIMENSION_TYPE).orElse(null);
            if (var4 != null) {
               DimensionType var5 = (DimensionType)var4.get(DimensionTypes.OVERWORLD);
               if (((java.lang.Object) this) != var5 && var5 != null) {
                  var1.setReturnValue(var5.timelines());
               }
            }
         }
      }
   }
}
