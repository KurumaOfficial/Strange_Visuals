package me.mioclient;

import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.AddressMode;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.TextureFormat;
import java.nio.file.Path;
import java.util.function.Supplier;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.texture.DynamicTexture;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.util.Identifier;

public class MioType0119 extends AbstractTexture implements DynamicTexture {
   private NativeImage[] m$$z7Udlasz8yK29uktWnqGh1nqG3rxvunjrARX5GzMMOnN1qpLy49ooT37i8qSYVs20hY1FKl6j30SnZ1KbZWyKEMwFiaCmJymA;
   private final int m$$O7OPgCeNF3EvvbpsR9TlcY22m9u99Qrf8tTUH3GWylQWV8KKkiJDmSPSLSIWucclOMgM39ZMTFNha4U5o5kqVWaJZpqEvPFhw;
   private static int protectionSeed = -865831543;

   public MioType0119(Supplier<String> var1, NativeImage[] var2) {
      this.m$$z7Udlasz8yK29uktWnqGh1nqG3rxvunjrARX5GzMMOnN1qpLy49ooT37i8qSYVs20hY1FKl6j30SnZ1KbZWyKEMwFiaCmJymA = var2;
      this.m$$O7OPgCeNF3EvvbpsR9TlcY22m9u99Qrf8tTUH3GWylQWV8KKkiJDmSPSLSIWucclOMgM39ZMTFNha4U5o5kqVWaJZpqEvPFhw = var2.length;
      this.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var1, 1222541193);
      this.m$$3JpFLq5u0M903N1zPpHQWWRXphKU3lyOh7PIdOaEIpiU0V3zYEdUVrK3TLUn8MNi4SFVYNowuVhtILEx9l9ma6DhDzpLfIZOn(977962134);
   }

   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(Supplier var1, int var2) {
      GpuDevice var3 = RenderSystem.getDevice();
      NativeImage var4 = this.m$$z7Udlasz8yK29uktWnqGh1nqG3rxvunjrARX5GzMMOnN1qpLy49ooT37i8qSYVs20hY1FKl6j30SnZ1KbZWyKEMwFiaCmJymA[0];
      this.glTexture = var3.createTexture(
         var1,
         (306149532 ^ var2 >>> 4) - -831641128 ^ protectionSeed & var2,
         TextureFormat.RGBA8,
         var4.getWidth(),
         var4.getHeight(),
         1,
         this.m$$O7OPgCeNF3EvvbpsR9TlcY22m9u99Qrf8tTUH3GWylQWV8KKkiJDmSPSLSIWucclOMgM39ZMTFNha4U5o5kqVWaJZpqEvPFhw
      );
      this.sampler = RenderSystem.getSamplerCache().get(AddressMode.CLAMP_TO_EDGE, AddressMode.CLAMP_TO_EDGE, FilterMode.LINEAR, FilterMode.LINEAR, true);
      this.glTextureView = var3.createTextureView(
         this.glTexture, 0, this.m$$O7OPgCeNF3EvvbpsR9TlcY22m9u99Qrf8tTUH3GWylQWV8KKkiJDmSPSLSIWucclOMgM39ZMTFNha4U5o5kqVWaJZpqEvPFhw
      );
   }

   public void m$$3JpFLq5u0M903N1zPpHQWWRXphKU3lyOh7PIdOaEIpiU0V3zYEdUVrK3TLUn8MNi4SFVYNowuVhtILEx9l9ma6DhDzpLfIZOn(int var1) {
      if (this.m$$z7Udlasz8yK29uktWnqGh1nqG3rxvunjrARX5GzMMOnN1qpLy49ooT37i8qSYVs20hY1FKl6j30SnZ1KbZWyKEMwFiaCmJymA != null && this.glTexture != null) {
         CommandEncoder var2 = RenderSystem.getDevice().createCommandEncoder();

         for (int var3 = 0; var3 < this.m$$z7Udlasz8yK29uktWnqGh1nqG3rxvunjrARX5GzMMOnN1qpLy49ooT37i8qSYVs20hY1FKl6j30SnZ1KbZWyKEMwFiaCmJymA.length; var3++) {
            NativeImage var4 = this.m$$z7Udlasz8yK29uktWnqGh1nqG3rxvunjrARX5GzMMOnN1qpLy49ooT37i8qSYVs20hY1FKl6j30SnZ1KbZWyKEMwFiaCmJymA[var3];
            var2.writeToTexture(this.glTexture, var4, var3, 0, 0, 0, var4.getWidth(), var4.getHeight(), 0, 0);
         }
      }
   }

   public NativeImage m$$kKBshXnBkt3mPjwWIbPuGZ2aQ0AtdVAIPevBB4QlupAOS4Dw2D4CxKTJAKJNwKZDnwNgyWgFqN9iLdUo1aDyIjpNOUJXZ7aGt(int var1) {
      return this.m$$z7Udlasz8yK29uktWnqGh1nqG3rxvunjrARX5GzMMOnN1qpLy49ooT37i8qSYVs20hY1FKl6j30SnZ1KbZWyKEMwFiaCmJymA != null
         ? this.m$$z7Udlasz8yK29uktWnqGh1nqG3rxvunjrARX5GzMMOnN1qpLy49ooT37i8qSYVs20hY1FKl6j30SnZ1KbZWyKEMwFiaCmJymA[0]
         : null;
   }

   public void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(NativeImage var1, int var2) {
      if (this.m$$z7Udlasz8yK29uktWnqGh1nqG3rxvunjrARX5GzMMOnN1qpLy49ooT37i8qSYVs20hY1FKl6j30SnZ1KbZWyKEMwFiaCmJymA != null) {
         for (NativeImage var6 : this.m$$z7Udlasz8yK29uktWnqGh1nqG3rxvunjrARX5GzMMOnN1qpLy49ooT37i8qSYVs20hY1FKl6j30SnZ1KbZWyKEMwFiaCmJymA) {
            var6.close();
         }
      }

      this.m$$z7Udlasz8yK29uktWnqGh1nqG3rxvunjrARX5GzMMOnN1qpLy49ooT37i8qSYVs20hY1FKl6j30SnZ1KbZWyKEMwFiaCmJymA = new NativeImage[]{var1};
   }

   public void close() {
      if (this.m$$z7Udlasz8yK29uktWnqGh1nqG3rxvunjrARX5GzMMOnN1qpLy49ooT37i8qSYVs20hY1FKl6j30SnZ1KbZWyKEMwFiaCmJymA != null) {
         for (NativeImage var4 : this.m$$z7Udlasz8yK29uktWnqGh1nqG3rxvunjrARX5GzMMOnN1qpLy49ooT37i8qSYVs20hY1FKl6j30SnZ1KbZWyKEMwFiaCmJymA) {
            var4.close();
         }

         this.m$$z7Udlasz8yK29uktWnqGh1nqG3rxvunjrARX5GzMMOnN1qpLy49ooT37i8qSYVs20hY1FKl6j30SnZ1KbZWyKEMwFiaCmJymA = null;
      }

      super.close();
   }

   public void save(Identifier var1, Path var2) {
      try {

      if (this.m$$z7Udlasz8yK29uktWnqGh1nqG3rxvunjrARX5GzMMOnN1qpLy49ooT37i8qSYVs20hY1FKl6j30SnZ1KbZWyKEMwFiaCmJymA != null) {
         String var3 = new MioType1511()
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1.toUnderscoreSeparatedString())
            .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ("\u0001.png");
         Path var4 = var2.resolve(var3);
         this.m$$z7Udlasz8yK29uktWnqGh1nqG3rxvunjrARX5GzMMOnN1qpLy49ooT37i8qSYVs20hY1FKl6j30SnZ1KbZWyKEMwFiaCmJymA[0].writeTo(var4);
      }
   
      } catch (Throwable $sourceException12) {
         throw me.mioclient.portable.SourceExceptions.<RuntimeException>propagate($sourceException12);
      }
}
}
