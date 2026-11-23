package me.mioclient.mixin;

import net.minecraft.client.gl.GlobalSettings;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.memory.ObjectPool;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(GameRenderer.class)
public interface MioContract1961 {
   @Accessor("pool")
   ObjectPool getPool();

   @Accessor("globalSettings")
   GlobalSettings getGlobalSettings();

   @Invoker("bobView")
   void mio$bobView(MatrixStack var1, float var2);

   @Invoker("tiltViewWhenHurt")
   void mio$bobViewHurt(MatrixStack var1, float var2);
}
