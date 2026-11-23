package pulse.utils.render.backends.gl;

import java.nio.IntBuffer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.lwjgl.opengl.GL20;
import org.lwjgl.system.MemoryStack;

@Environment(EnvType.CLIENT)
public final class ShaderProgram {
   private final int a;

   public ShaderProgram(String var1, String var2) {
      int var3 = a(35633, var1);
      int var4 = a(35632, var2);
      this.a = GL20.glCreateProgram();
      GL20.glAttachShader(this.a, var3);
      GL20.glAttachShader(this.a, var4);
      GL20.glLinkProgram(this.a);

      try (MemoryStack var5 = MemoryStack.stackPush()) {
         IntBuffer var6 = var5.mallocInt(1);
         GL20.glGetProgramiv(this.a, 35714, var6);
         if (var6.get(0) == 0) {
            String var7 = GL20.glGetProgramInfoLog(this.a);
            GL20.glDeleteShader(var3);
            GL20.glDeleteShader(var4);
            GL20.glDeleteProgram(this.a);
            throw new IllegalStateException("Program link failed: " + var7);
         }
      }

      GL20.glDetachShader(this.a, var3);
      GL20.glDetachShader(this.a, var4);
      GL20.glDeleteShader(var3);
      GL20.glDeleteShader(var4);
   }

   public static ShaderProgram a(String var0, String var1) {
      String var2 = ResourceUtils.a(var0);
      String var3 = ResourceUtils.a(var1);
      return new ShaderProgram(var2, var3);
   }

   private static int a(int var0, String var1) {
      int var2 = GL20.glCreateShader(var0);
      GL20.glShaderSource(var2, var1);
      GL20.glCompileShader(var2);

      try (MemoryStack var3 = MemoryStack.stackPush()) {
         IntBuffer var4 = var3.mallocInt(1);
         GL20.glGetShaderiv(var2, 35713, var4);
         if (var4.get(0) == 0) {
            String var5 = GL20.glGetShaderInfoLog(var2);
            GL20.glDeleteShader(var2);
            throw new IllegalStateException("Shader compile failed: " + var5);
         }
      }

      return var2;
   }

   public void a() {
      GL20.glUseProgram(this.a);
   }

   public void b() {
      GL20.glDeleteProgram(this.a);
   }

   public int c() {
      return this.a;
   }

   public int a(String var1) {
      return GL20.glGetUniformLocation(this.a, var1);
   }
}
