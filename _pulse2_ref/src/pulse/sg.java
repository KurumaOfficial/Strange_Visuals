package pulse;

import aethereal.NativeMethodLookup;
import java.io.File;
import java.util.Random;
import java.util.Set;
import javax.sound.sampled.AudioInputStream;
import net.minecraft.client.Minecraft;

public class sg {
   private static final Minecraft a;
   private static final Random b;
   private static final Set<String> c;

   public static native void a(String var0, float var1);

   public static native void a(float var0);

   public static native void a(File var0, float var1);

   private static native String a(File var0);

   private static native AudioInputStream b(File var0) throws Exception;

   private static native void a(AudioInputStream var0, float var1) throws Exception;

   static {
      NativeMethodLookup.lookup(sg.class, 1789);
      compiled$clinit$5e8b508a();
   }
}
