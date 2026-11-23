package pulse.utils.audio;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.sound.Sound;
import net.minecraft.client.sound.SoundInstance;
import net.minecraft.client.sound.SoundManager;
import net.minecraft.client.sound.WeightedSoundSet;
import net.minecraft.client.sound.SoundInstance.AttenuationType;
import net.minecraft.sound.SoundCategory;
import net.minecraft.util.Identifier;

@Environment(EnvType.CLIENT)
public class SoundInstanceWrapper implements SoundInstance {
   private final SoundInstance a;
   private final float b;

   public SoundInstanceWrapper(SoundInstance var1, float var2) {
      this.a = var1;
      this.b = var2;
   }

   @Override
   public Identifier getId() {
      return this.a.getId();
   }

   @Override
   public WeightedSoundSet getSoundSet(SoundManager soundManager) {
      return this.a.getSoundSet(soundManager);
   }

   @Override
   public Sound getSound() {
      return this.a.getSound();
   }

   @Override
   public SoundCategory getCategory() {
      return this.a.getCategory();
   }

   @Override
   public boolean isRepeatable() {
      return this.a.isRepeatable();
   }

   @Override
   public boolean isRelative() {
      return this.a.isRelative();
   }

   @Override
   public int getRepeatDelay() {
      return this.a.getRepeatDelay();
   }

   @Override
   public float getVolume() {
      return this.a.getVolume() * this.b;
   }

   @Override
   public float getPitch() {
      return this.a.getPitch();
   }

   @Override
   public double getX() {
      return this.a.getX();
   }

   @Override
   public double getY() {
      return this.a.getY();
   }

   @Override
   public double getZ() {
      return this.a.getZ();
   }

   @Override
   public AttenuationType getAttenuationType() {
      return this.a.getAttenuationType();
   }

   @Override
   public boolean shouldAlwaysPlay() {
      return this.a.shouldAlwaysPlay();
   }

   @Override
   public boolean canPlay() {
      return this.a.canPlay();
   }
}
