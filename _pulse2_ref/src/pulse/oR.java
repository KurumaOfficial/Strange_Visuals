package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.QuadInstance;
import com.mojang.blaze3d.vertex.VertexConsumer;
import java.util.function.Consumer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.SubmitNodeStorage;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer.Submit;
import net.minecraft.client.renderer.feature.submit.SubmitNode;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.Nullable;

public final class oR {
   @Nullable
   private static SubmitNodeStorage a;
   private static final PoseStack b;
   private static final QuadInstance c;

   private oR() {
   }

   public static native void a(Consumer<SubmitNodeCollector> var0, oR.a var1);

   private static native void a(SubmitNode var0, oR.a var1);

   private static native <S> void a(Submit<S> var0, oR.a var1);

   private static native void a(net.minecraft.client.renderer.feature.ItemFeatureRenderer.Submit var0, oR.a var1);

   @Nullable
   private static native Identifier a(RenderType var0);

   static {
      NativeMethodLookup.lookup(oR.class, 1516);
      compiled$clinit$5e8b4ff9();
   }

   @FunctionalInterface
   public interface a {
      VertexConsumer buffer(RenderType var1, @Nullable Identifier var2);
   }
}
