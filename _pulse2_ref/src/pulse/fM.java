package pulse;

import aethereal.NativeMethodLookup;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.server.packs.resources.ResourceManager;

public class fM {
   public static final fO a;
   private static final Map<String, fQ> b;
   private static String c;
   private static String d;

   public static native void a(ResourceManager var0);

   public static native fQ a(String var0);

   public static native void a(Minecraft var0);

   private static native void b(Minecraft var0);

   public static native void b(String var0);

   private static native boolean a();

   static {
      NativeMethodLookup.lookup(fM.class, 735);
      compiled$clinit$5e8b4edd();
   }
}
