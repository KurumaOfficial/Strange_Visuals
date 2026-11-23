package me.mioclient.mixin;

import me.mioclient.ESPModule;
import me.mioclient.NoRenderModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.block.entity.BlockEntityRenderManager;
import net.minecraft.client.render.block.entity.state.BlockEntityRenderState;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BlockEntityRenderManager.class)
public class MioType1865 {
   private static ESPModule m$$9oBuHERRMLEgT1Qm8BrdcdhDOAir857nrXq0Tw8lZV4QJjrcl3cASCsX3wzhNJ7FBILUlP1VnvKYaOOhE3BXhjE7aZd6Uf3eI;
   private static NoRenderModule m$$KyzlN4CZOYsM8qnlhDBE89RhcONlil21tRDbLiaeeKvXWpbogVqPRUwgYCK3Ece6JRwcA6blaUZeLMTFkIy0kga1p0J0WmQj6;
   private static int protectionSeed;

   @Inject(method = "render(Lnet/minecraft/client/render/block/entity/state/BlockEntityRenderState;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/render/state/CameraRenderState;)V", at = @At("HEAD"), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      BlockEntityRenderState var1, MatrixStack var2, OrderedRenderCommandQueue var3, CameraRenderState var4, CallbackInfo var5
   ) {
      if (!((ESPModule)NativeBridge.module(ESPModule.class))
         .m$$iE4yhOPHXArMbJWiH4K2iwREuSNm97lMHr1OYoXsVxLekNnp4igfkwip1PeJ5zYBzVkolAqXDxPKSm5WC9m8tT2aZ4QKaLfR6(
            ((642405747 ^ protectionSeed) - (protectionSeed & 65535) << 7 | (642405747 ^ protectionSeed) - (protectionSeed & 65535) >>> 25)
               ^ protectionSeed << 8
         )) {
         if (((NoRenderModule)NativeBridge.module(NoRenderModule.class))
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1.type)) {
            var5.cancel();
         } else {
            if (((NoRenderModule)NativeBridge.module(NoRenderModule.class)).isToggled()
               && (Boolean)((NoRenderModule)NativeBridge.module(NoRenderModule.class))
                  .m$$tUT7NQLls9ALqdaJ7WrHtsRnjpMh9eRG1RBmT7J9dHjV08VSjJzUUTGc3CtS2zoVjUqWjf01sYzGcm90as8QxzkFk6m6k92fB
                  .getValue()
               && var1.pos.getSquaredDistance(MinecraftClient.getInstance().gameRenderer.getCamera().getBlockPos())
                  > (Integer)((NoRenderModule)NativeBridge.module(NoRenderModule.class))
                        .m$$4s8V3fev4GsSzfcu5KkOigrIMTdUUa5TtxcaNGithxLdoGvijovOvXrnpeaRe4sLZLHFwlPL33JZ5XPKWvrvJpYNwpVPPzB9m
                        .getValue()
                     * (Integer)((NoRenderModule)NativeBridge.module(NoRenderModule.class))
                        .m$$4s8V3fev4GsSzfcu5KkOigrIMTdUUa5TtxcaNGithxLdoGvijovOvXrnpeaRe4sLZLHFwlPL33JZ5XPKWvrvJpYNwpVPPzB9m
                        .getValue()) {
               var5.cancel();
            }
         }
      }
   }
}
