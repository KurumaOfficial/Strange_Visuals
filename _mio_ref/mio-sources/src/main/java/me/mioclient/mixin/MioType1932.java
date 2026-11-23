package me.mioclient.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import java.io.FileInputStream;
import java.util.Optional;
import me.mioclient.MioContract1416;
import me.mioclient.MioType0043;
import me.mioclient.MioType0151;
import me.mioclient.MioType0836;
import net.minecraft.resource.NamespaceResourceManager;
import net.minecraft.resource.Resource;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(NamespaceResourceManager.class)
public class MioType1932 {
   private static int protectionSeed;

   @ModifyReturnValue(method = "getResource", at = @At("RETURN"))
   private Optional m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      Optional var1, @Local(argsOnly = true) Identifier var2
   ) {
      if (var2.getNamespace().equals("mio-mount")) {
         return Optional.of(
            new Resource(
               new MioType0043(),
               () -> new FileInputStream(
                  MioType0151.m$$xXqeNuVZqsmT21Vx94YtjMbXwiOOEtG0rx7T33zzHGI9Zdz5Zg5qJkjwjKFubyGBSfRMf2fNyRRGBfbSoXHCl4PdngVO1myN3
                     .resolve(var2.getPath())
                     .toFile()
               )
            )
         );
      } else if (var1.isEmpty()
         && (var2.getNamespace().equals("mio") || m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(var2))
         && MioContract1416.m$$OcXXUuSYuDYunjRHG588RsemYwGSutpgzdafUTosQywAOt4n9rn86ovqxm4i7dkJHC0qTNFg6COj2OROCNdldqigBJHFgTWz7()) {
         String var3 = m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(var2) ? "minecraft" : "mio";
         return Optional.of(
            new Resource(
               new MioType0043(),
               () -> {
                  ClassLoader var10000 = MioType0836.class.getClassLoader();
                  Object[] var10002 = new Object[(39 ^ protectionSeed & 0xFF) << 24
                     | (29 ^ protectionSeed >>> 8 & 0xFF) << 16
                     | (244 ^ protectionSeed >>> 16 & 0xFF) << 8
                     | 111 ^ protectionSeed >>> 24 & 0xFF];
                  var10002[0] = var3;
                  var10002[1] = var2.getPath();
                  return var10000.getResourceAsStream("assets/%s/%s".formatted(var10002));
               }
            )
         );
      } else {
         return var1;
      }
   }

   private static boolean m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(Identifier var0) {
      String var1 = var0.getPath();
      return var1.contains("/blur_mask.") || var1.contains("/bloom.");
   }
}
