package me.mioclient;

import java.io.InputStream;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.sound.AbstractSoundInstance;
import net.minecraft.client.sound.OggAudioStream;
import net.minecraft.client.sound.SoundInstance;
import net.minecraft.client.sound.SoundLoader;
import net.minecraft.sound.SoundCategory;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;

public class MioType1018 extends AbstractSoundInstance {
   private InputStream m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn;

   public MioType1018(Vec3d var1, InputStream var2) {
      super(
         Identifier.of(
            MioContract1416.m$$OcXXUuSYuDYunjRHG588RsemYwGSutpgzdafUTosQywAOt4n9rn86ovqxm4i7dkJHC0qTNFg6COj2OROCNdldqigBJHFgTWz7()
               ? recoveredText$0()
               : recoveredText$1(),
            recoveredText$2()
         ),
         SoundCategory.MASTER,
         SoundInstance.createRandom()
      );
      this.x = var1.x;
      this.y = var1.y;
      this.z = var1.z;
      this.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn = var2;
   }

   public MioType1018(InputStream var1) {
      super(
         Identifier.of(
            MioContract1416.m$$OcXXUuSYuDYunjRHG588RsemYwGSutpgzdafUTosQywAOt4n9rn86ovqxm4i7dkJHC0qTNFg6COj2OROCNdldqigBJHFgTWz7()
               ? recoveredText$0()
               : recoveredText$1(),
            recoveredText$2()
         ),
         SoundCategory.MASTER,
         SoundInstance.createRandom()
      );
      this.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn = var1;
      this.relative = true;
      this.x = 0.0;
      this.y = 0.0;
      long var2 = -4616189618054758400L;
      this.z = -1.0;
   }

   public CompletableFuture getAudioStream(SoundLoader var1, Identifier var2, boolean var3) {
      try {
         OggAudioStream var5 = new OggAudioStream(this.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn);
         return CompletableFuture.completedFuture(var5);
      } catch (Exception var7) {
         return CompletableFuture.failedFuture(var7);
      }
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "mioloader";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "mio";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "sound";
   }
}
