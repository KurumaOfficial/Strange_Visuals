package ru.pulse.mixin;

import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import net.fabricmc.loader.api.FabricLoader;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;
import pulse.nv;
import pulse.sh;

public class PulseMixinPlugin implements IMixinConfigPlugin {
   private static final boolean IMMEDIATELYFAST_LOADED = FabricLoader.getInstance().isModLoaded("immediatelyfast");
   private static final AtomicBoolean MARKED_LOAD = new AtomicBoolean();
   private static final AtomicBoolean WARM_UP_STARTED = new AtomicBoolean();

   public boolean shouldApplyMixin(String var1, String var2) {
      if (var2.endsWith(".GlyphAtlasTextureMixin")) {
         return !IMMEDIATELYFAST_LOADED;
      } else if (var2.endsWith(".TextRendererGlyphDrawerMixin")) {
         return !IMMEDIATELYFAST_LOADED;
      } else if (var2.contains(".mixin.optimization.skin.")) {
         return nv.d;
      } else if (var2.contains(".mixin.optimization.hud.")) {
         return nv.e;
      } else if (var2.contains(".mixin.optimization.models.")) {
         return nv.f;
      } else if (var2.contains(".mixin.optimization.sign.")) {
         return nv.g;
      } else if (var2.contains(".mixin.optimization.text.")) {
         return nv.c;
      } else {
         return var2.contains(".mixin.optimization.") ? nv.b : true;
      }
   }

   public void onLoad(String var1) {
      if (MARKED_LOAD.compareAndSet(false, true)) {
         sh.a("JVM -> Fabric Loader дошёл до миксинов Pulse");
      }
   }

   private static void startWarmUp() {
   }

   public String getRefMapperConfig() {
      return null;
   }

   public void acceptTargets(Set<String> var1, Set<String> var2) {
   }

   public List<String> getMixins() {
      return null;
   }

   public void preApply(String var1, ClassNode var2, String var3, IMixinInfo var4) {
      startWarmUp();
   }

   public void postApply(String var1, ClassNode var2, String var3, IMixinInfo var4) {
   }
}
