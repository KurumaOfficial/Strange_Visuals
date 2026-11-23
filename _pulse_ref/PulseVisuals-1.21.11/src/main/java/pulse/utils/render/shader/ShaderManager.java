package pulse.utils.render.shader;

import com.google.common.collect.Maps;
import java.util.Map;
import java.util.Optional;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class ShaderManager {
   private final Map<String, ShaderProgram> a = Maps.newLinkedHashMap();

   public void a(String var1, ShaderProgram var2) {
      this.a.put(var1, var2);
   }

   public void b(String var1, ShaderProgram var2) {
      this.a.replace(var1, var2);
   }

   public Optional<ShaderProgram> a(String var1) {
      return Optional.ofNullable(this.a.get(var1));
   }
}
