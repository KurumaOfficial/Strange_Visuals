package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.tags.TagKey;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.joml.Matrix4f;

public final class ge {
   private static final ge a;
   private static final EnumMap<HumanoidArm, Matrix4f> b;
   private static final Map<List<String>, List<ge.a>> c;
   private final List<ga> d;
   private final fX e;
   private final gf f;

   private ge() {
      this.compiled$init$5e8b4f14$861();
   }

   public static native ge a();

   public static native void a(HumanoidArm var0, Matrix4f var1);

   public static native Matrix4f a(HumanoidArm var0);

   public static native void b(HumanoidArm var0);

   public native void a(ResourceManager var1);

   public native void a(Minecraft var1);

   native fX.b a(HumanoidArm var1, float var2);

   native gf.b b(HumanoidArm var1, float var2);

   public native boolean a(ItemStack var1, LocalPlayer var2, HumanoidArm var3, PoseStack var4, SubmitNodeCollector var5, int var6, float var7, boolean var8);

   public native boolean a(ItemStack var1);

   public native boolean b(ItemStack var1);

   public native boolean c(ItemStack var1);

   public native boolean d(ItemStack var1);

   native ga e(ItemStack var1);

   private static native String a(ItemStack var0, LocalPlayer var1, HumanoidArm var2);

   private static native boolean a(LocalPlayer var0, HumanoidArm var1, InteractionHand var2);

   static native boolean a(ItemStack var0, List<String> var1);

   private static native List<ge.a> a(List<String> var0);

   native boolean f(ItemStack var1);

   private static native String a(String var0);

   static {
      NativeMethodLookup.lookup(ge.class, 801);
      compiled$clinit$5e8b4f14();
   }

   private static final class a {
      private final Identifier a;
      private final TagKey<Item> b;

      private a(Identifier var1, TagKey<Item> var2) {
         this.compiled$init$68f3ded1$860(var1, var2);
      }

      private static native ge.a a(Identifier var0);

      private static native ge.a a(TagKey<Item> var0);

      static {
         NativeMethodLookup.lookup(ge.a.class, 800);
      }
   }
}
