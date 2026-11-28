package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.lang.reflect.Method;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.ModelPart.Cube;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.state.BoatRenderState;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;

public final class gT {
   private static final EnumMap<HumanoidArm, Boolean> a;
   private static final Map<Object, gT.a> b;

   private gT() {
   }

   public static native void a(HumanoidArm var0, boolean var1);

   public static native boolean a(HumanoidArm var0);

   public static native boolean a(LocalPlayer var0, HumanoidArm var1, PoseStack var2, SubmitNodeCollector var3, int var4, float var5);

   public static native boolean a(LocalPlayer var0, AbstractBoat var1, HumanoidArm var2, PoseStack var3, SubmitNodeCollector var4, int var5, float var6);

   private static native boolean a(AbstractBoat var0, HumanoidArm var1, PoseStack var2, SubmitNodeCollector var3, int var4, float var5);

   private static native EntityModel<BoatRenderState> a(EntityRenderer<? super AbstractBoat, ?> var0);

   private static native gT.a a(EntityModel<?> var0);

   private static native Identifier a(EntityRenderer<? super AbstractBoat, ?> var0, EntityRenderState var1);

   private static native Method a(Class<?> var0, String var1, Class<?> var2);

   private static native Identifier a(Object var0);

   private static native ho.a a(AbstractBoat var0);

   private static native void a(ModelPart var0, boolean var1);

   private static native ModelPart a(ModelPart var0);

   private static native void b(ModelPart var0);

   private static native ModelPart c(ModelPart var0);

   private static native List<Cube> d(ModelPart var0);

   private static native Map<String, ModelPart> e(ModelPart var0);

   private static native gT.b f(ModelPart var0);

   private static native void a(ModelPart var0, gT.b var1);

   static {
      NativeMethodLookup.lookup(gT.class, 882);
      compiled$clinit$5e8b4f03();
   }

   private record a() {
      private final ModelPart a;
      private final ModelPart b;

      private a(ModelPart var1, ModelPart var2) {
         this.compiled$init$68f39f00$960(var1, var2);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native ModelPart a();

      public native ModelPart b();

      static {
         NativeMethodLookup.lookup(gT.a.class, 880);
      }
   }

   private record b() {
      private final float a;
      private final float b;
      private final float c;
      private final float d;
      private final float e;
      private final float f;
      private final float g;
      private final float h;
      private final float i;
      private final boolean j;
      private final boolean k;
      private final Map<String, gT.b> l;

      private b(
         float var1,
         float var2,
         float var3,
         float var4,
         float var5,
         float var6,
         float var7,
         float var8,
         float var9,
         boolean var10,
         boolean var11,
         Map<String, gT.b> var12
      ) {
         this.compiled$init$68f39f01$961(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native float a();

      public native float b();

      public native float c();

      public native float d();

      public native float e();

      public native float f();

      public native float g();

      public native float h();

      public native float i();

      public native boolean j();

      public native boolean k();

      public native Map<String, gT.b> l();

      static {
         NativeMethodLookup.lookup(gT.b.class, 881);
      }
   }
}
