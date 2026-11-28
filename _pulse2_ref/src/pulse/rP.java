package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.platform.InputConstants.Key;
import com.mojang.blaze3d.platform.InputConstants.Type;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.KeyMapping.Category;
import net.minecraft.network.chat.Component;

public class rP extends KeyMapping {
   public rP(String var1, Category var2) {
      super(var1, Type.KEYBOARD, 0, var2);
   }

   public native void setKey(Key var1);

   public native Component getTranslatedKeyMessage();

   public native boolean isUnbound();

   public native boolean isDefault();

   public native boolean same(KeyMapping var1);

   static {
      NativeMethodLookup.lookup(rP.class, 1769);
   }
}
