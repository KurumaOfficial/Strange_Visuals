package me.mioclient.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import java.io.InputStream;
import java.util.Map;
import me.mioclient.MioType0043;
import me.mioclient.MioType0836;
import net.minecraft.client.gl.ShaderLoader;
import net.minecraft.resource.Resource;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ShaderLoader.class)
public class MioType1814 {
   private static int protectionSeed;

   @ModifyExpressionValue(
      method = "prepare(Lnet/minecraft/resource/ResourceManager;Lnet/minecraft/util/profiler/Profiler;)Lnet/minecraft/client/gl/ShaderLoader$Definitions;",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/resource/ResourceManager;findResources(Ljava/lang/String;Ljava/util/function/Predicate;)Ljava/util/Map;"
      )
   )
   private Map m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(Map var1) {
      if (var1.keySet().stream().noneMatch(((java.util.function.Predicate<net.minecraft.util.Identifier>) (var0 -> var0.toString().contains("mio_lightmap"))))) {
         m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(var1, "shaders/core/mio_lightmap");
      }

      if (var1.keySet().stream().noneMatch(((java.util.function.Predicate<net.minecraft.util.Identifier>) (var0 -> var0.toString().contains("mio_occlusion"))))) {
         m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(var1, "shaders/core/mio_occlusion");
      }

      if (var1.keySet().stream().noneMatch(((java.util.function.Predicate<net.minecraft.util.Identifier>) (var0 -> var0.toString().contains("mio_pos_tex_color"))))) {
         m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(var1, "shaders/core/mio_pos_tex_color");
      }

      if (var1.keySet().stream().noneMatch(((java.util.function.Predicate<net.minecraft.util.Identifier>) (var0 -> var0.toString().contains("mio_lines_smooth"))))) {
         m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(var1, "shaders/core/mio_lines_smooth");
      }

      return var1;
   }

   @Unique
   private static void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(Map var0, String var1) {
      String[] var10000 = new String[(
            (502824663 ^ protectionSeed << 7) - (protectionSeed & 65535) >>> 11 | (502824663 ^ protectionSeed << 7) - (protectionSeed & 65535) << 21
         )
         ^ protectionSeed >>> 16];
      var10000[0] = "fsh";
      var10000[1] = "vsh";
      var10000[1077933397 ^ protectionSeed] = "json";
      String[] var2 = var10000;

      for (String var6 : var2) {
         ClassLoader var10 = MioType0836.class.getClassLoader();
         Object[] var10002 = new Object[(~((62807 ^ protectionSeed & 65535) & 65535) + 1 & 65535) << 16 | (16445 ^ protectionSeed >>> 16 & 65535) & 65535];
         var10002[0] = var1;
         var10002[1] = var6;
         InputStream var7 = var10.getResourceAsStream("assets/minecraft/%s.%s".formatted(var10002));
         if (var7 != null) {
            try {
               var7.close();
            } catch (Exception var9) {
            }

            var10002 = new Object[(
                  (1153373522 ^ protectionSeed) - (protectionSeed & 65535) << 7 | (1153373522 ^ protectionSeed) - (protectionSeed & 65535) >>> 25
               )
               ^ protectionSeed << 8];
            var10002[0] = var1;
            var10002[1] = var6;
            m$$5oW47g4JXltHL1QD95CicVF4v6qXtOPLYWg7BNYaozDVPvu2sjzrHSpWIPbCkeXpKw35OxlAGpdleLqCSTZy5O2XX0W8hNYU6(var0, "%s.%s".formatted(var10002));
         }
      }
   }

   @Unique
   private static void m$$5oW47g4JXltHL1QD95CicVF4v6qXtOPLYWg7BNYaozDVPvu2sjzrHSpWIPbCkeXpKw35OxlAGpdleLqCSTZy5O2XX0W8hNYU6(Map var0, String var1) {
      Resource var2 = new Resource(new MioType0043(), () -> MioType0836.class.getClassLoader().getResourceAsStream("assets/minecraft/" + var1));
      var0.put(Identifier.of("minecraft", var1), var2);
   }
}
