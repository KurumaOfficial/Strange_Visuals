package me.mioclient.mixin;

import me.mioclient.MioContract1046;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(PlayerInteractBlockC2SPacket.class)
public class MioType1864 implements MioContract1046 {
   @Unique
   private boolean m$$i2M0leuTaXcUqTqA0quBYbKSqLwvyHB0N3k8SMiE9ZSIzKoocqRt1vlXZPMrYqqBBNqrtGLvFG954VQkARYhgIMLEo1yaewAv;
   private static int protectionSeed;

   @Override
   public void mio$markImportant() {
      this.m$$i2M0leuTaXcUqTqA0quBYbKSqLwvyHB0N3k8SMiE9ZSIzKoocqRt1vlXZPMrYqqBBNqrtGLvFG954VQkARYhgIMLEo1yaewAv = true;
   }

   @Override
   public boolean mio$isImportant() {
      return this.m$$i2M0leuTaXcUqTqA0quBYbKSqLwvyHB0N3k8SMiE9ZSIzKoocqRt1vlXZPMrYqqBBNqrtGLvFG954VQkARYhgIMLEo1yaewAv;
   }
}
