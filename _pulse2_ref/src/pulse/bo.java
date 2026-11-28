package pulse;

import aethereal.NativeMethodLookup;
import com.google.gson.JsonObject;
import java.util.Map;
import net.minecraft.resources.Identifier;

public class bo {
   private static final float a = 0.5F;
   private static bo b;
   private final Map<Integer, bp> c;
   private final Map<String, Identifier> d;

   public bo() {
      this.compiled$init$5e8b4e83$290();
   }

   public static native bo a();

   public native bp a(String var1);

   public native bp a(String var1, Identifier var2);

   public native bp a(String var1, Identifier var2, int var3);

   public native bp a(JsonObject var1);

   public native bp a(JsonObject var1, Identifier var2, int var3);

   private native void a(JsonObject var1, bp var2);

   private native void a(bp var1);

   private native Identifier a(String var1, int var2, String var3);

   public native bp a(int var1);

   static {
      NativeMethodLookup.lookup(bo.class, 251);
   }
}
