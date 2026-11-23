package pulse.utils.render.shader;

import java.io.InputStream;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import pulse.Pulse;
import pulse.utils.io.IOUtil;

@Environment(EnvType.CLIENT)
public class ShaderProgramBuilder {
   private final ShaderProgram a = new ShaderProgram();

   private ShaderProgramBuilder() {
   }

   public static ShaderProgramBuilder a() {
      return new ShaderProgramBuilder();
   }

   public ShaderProgramBuilder a(String var1, ShaderProgramBuilder.ShaderType var2) {
      InputStream var3 = this.getClass().getResourceAsStream("/assets/pulse/shaders/".concat(var1));
      if (var3 == null) {
         Pulse.m().error("Shader file not found: /assets/pulse/shaders/{}", var1);
         return this;
      } else {
         this.a.a(IOUtil.a(var3), var2.a());
         return this;
      }
   }

   public ShaderProgramBuilder b() {
      this.a.c();
      return this;
   }

   public ShaderProgram c() {
      return this.a;
   }

   @Environment(EnvType.CLIENT)
   public static enum ShaderType {
      a(35633),
      b(35632);

      private final int c;

      public int a() {
         return this.c;
      }

      private ShaderType(int var3) {
         this.c = var3;
      }

      private static ShaderProgramBuilder.ShaderType[] b() {
         return new ShaderProgramBuilder.ShaderType[]{a, b};
      }
   }
}
