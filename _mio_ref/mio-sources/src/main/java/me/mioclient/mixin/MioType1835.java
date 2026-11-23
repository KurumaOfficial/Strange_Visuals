package me.mioclient.mixin;

import me.mioclient.ChamsModule;
import me.mioclient.MioContract1416;
import me.mioclient.MioType0579;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.render.TextureTransform;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(TextureTransform.class)
public class MioType1835 {
   private static ChamsModule m$$GLULrFejz3LYbn0OLtXjZ4HLDMpuaMm9P65fSucXyVVYpSPtI3E8QiEO5pD5OJTySE2YT6rNDdqMIvynfBOE0MBxpyXlVJSdY;
   private static int protectionSeed;

   @ModifyArgs(method = "getGlintTransformation(F)Lorg/joml/Matrix4f;", at = @At(value = "INVOKE", target = "Lorg/joml/Matrix4f;scale(F)Lorg/joml/Matrix4f;", remap = false))
   private static void m$$J92UHu15sei0hny7gWXJsH8lCKgAjWW0o74E73LRkAoS5ibvtEBg89RfuaLZ2l0Y4PUrfsxIj9legA8UzKPI0Qjemd92MxqxP(Args var0) {
      MioType0579 var1 = MioType0579.m$$cqCRJufNmCek2F8R5tgU5DZv7bIzQGsklS7JQG0FomcbIWylIve5oTOce29KfK3CLesDiQ4AJr7LEOawHpKkSrD5OHJEs2vUa();
      MioContract1416.m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z
         .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var1);
      var0.set(0, var0.<Float>get(0) * var1.m$$EmfLpAxBcPKnQnQj7JTPSvbdBKW7hl3wZMjub63mqdpeUJEcXQNHJxylhqcY2dBRAjDsmawayOcXmowOAjBi8VJwjp6uYh94r());
   }

   @ModifyArgs(method = "getGlintTransformation(F)Lorg/joml/Matrix4f;", at = @At(value = "INVOKE", target = "Lorg/joml/Matrix4f;translation(FFF)Lorg/joml/Matrix4f;", remap = false))
   private static void m$$SLQLp3tRM4o77zEKErDfuRZc0JPSGMkzuNe9vu3JYTogpgvzHn8d1hvGNrVgKf23vsNqZrRRSeLEpp8kXyXAI5N4vunyjaZiz(Args var0) {
      int var10001 = (673039324 ^ protectionSeed << 7) - (protectionSeed & 65535) >>> 11;
      if (((ChamsModule)NativeBridge.module(ChamsModule.class))
            .m$$TGdeyNIfiwMOrcXc0iRKJXUWPjKlhovpg2ib4j1GsrEvCNZ3bGqAWg5aUpunI7s9n1hTQUiStvlxpU4VIKVrSDeT165kip5gB
            .m$$CRmrd9yVBcYcYGwgLJvyjfcYbvaz3hKDOBBymOwAfcybntzn0iCfVh2GcfPYbW91Mw42zkCK9fN2BalysVjyYTDsWJL0Op5SK(
               (var10001 | (673039324 ^ protectionSeed << 7) - (protectionSeed & 65535) << 21) ^ protectionSeed >>> 16
            )
         && ChamsModule.m$$zUfZ4x6wnrFXvvtR0m2e6ltPyuW4q6zjCxakIZutVjJIyeDxXNWOGkH8ayPgFRxJxxRGgB7FBfmNpXtblSRPgQLWNLppQLb1I) {
         float var1 = ((Integer)((ChamsModule)NativeBridge.module(ChamsModule.class))
                  .m$$wVfQBiyNWxvzk3YcMXttek4ta5z8q2EqTQAWcTUSMl0SxKUcG8UTC0YG3lIRFOIVnzVYsGGeycHx4XuJ5T25wDVz7QIM3InIk
                  .getValue())
               .intValue()
            / 100.0F;
         var0.set(0, -var1);
         var0.set(1, var1);
      }
   }
}
