package me.mioclient.mixin;

import me.mioclient.MioContract1416;
import me.mioclient.SkyboxModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.world.ClientWorld.Properties;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Properties.class)
public class MioType1943 {
   private static SkyboxModule m$$HQyh0r1GhDVP9JbB2vn9RYzaTbQDolGXPgZo8KsCrEyqTwMAynXHH8d0MBmXsZb7NrSULQVYLw9rJOZo1Rd8DsPvUIrPj3qlm;
   private static int protectionSeed;

   @Inject(method = "getSkyDarknessHeight(Lnet/minecraft/world/HeightLimitView;)D", at = @At("HEAD"), cancellable = true)
   private void m$$LH34E2sxSh6InavZGkgfnDQ6HbHrwAsARryp8eFVBxgDz1wHx3xigZez52jbgrks91arYP18zGGHfocpFPZTyutlLXVajACKh(CallbackInfoReturnable var1) {
      if (MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world != null) {
         if (((SkyboxModule)NativeBridge.module(SkyboxModule.class)).isToggled()
            && ((SkyboxModule)NativeBridge.module(SkyboxModule.class))
               .m$$jEFbYJ8RCr5TONzP9D56wIPxVEp11C22OIGs2NBP0I8WJdg9aKaBid0EIygmkmWmiKWfjKGi0mjEGCTiEdbbq0oey3bKEpF9X(
                  ((int)(79861L - (protectionSeed >>> 16 & 65535) - (protectionSeed & 65535)) & 65535) << 16
                     | (int)(-13647L - (protectionSeed >>> 16 & 65535) + (protectionSeed & 65535)) & 65535
               )
            && !MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh
               .world
               .getRegistryKey()
               .getValue()
               .getPath()
               .contains("over")) {
            var1.setReturnValue(1.0);
            var1.cancel();
         }
      }
   }
}
