package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.client.resources.sounds.Sound;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance.Attenuation;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.client.sounds.WeighedSoundEvents;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundSource;

public class sf implements SoundInstance {
   private final SoundInstance a;
   private final float b;

   public sf(SoundInstance var1, float var2) {
      this.compiled$init$5e8b5089$1917(var1, var2);
   }

   public native Identifier getIdentifier();

   public native WeighedSoundEvents getOrResolve(SoundManager var1);

   public native WeighedSoundEvents getSoundEvent();

   public native Sound getSound();

   public native SoundSource getSource();

   public native boolean isLooping();

   public native boolean isRelative();

   public native int getDelay();

   public native float getVolume();

   public native float getPitch();

   public native double getX();

   public native double getY();

   public native double getZ();

   public native Attenuation getAttenuation();

   public native boolean canStartSilent();

   public native boolean canPlaySound();

   static {
      NativeMethodLookup.lookup(sf.class, 1788);
   }
}
