package me.mioclient;

import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.function.Supplier;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.util.Window;

public final class MioType0751 implements MioContract1416 {
   private static final ObjectArrayList m$$bdHQexGQgJSu8vgWVt2u2ZlIBWnqNlOvf2WIgLzEAaE8jLA5ZfMrvR0yeBStdTOmmnPuVVmNptbgsMiZ76Ea18O3RX03gcBde = new ObjectArrayList();
   private static int protectionSeed;

   private MioType0751() {
   }

   public static Framebuffer m$$uQVXs8br23FlfWBdKBcbvwlHmZ8gzOwrTUETvyoeL8V5TVHCk4ZAZgmLzYTjr77v9rl7s0HalgfR7H8hZddzfRn1SDUFpwnuC(String var0) {
      return m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var0, 1);
   }

   public static Framebuffer m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(String var0, int var1) {
      Window var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.getWindow();
      SimpleFramebuffer var3 = new SimpleFramebuffer(
         var0,
         m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var2.getFramebufferWidth(), var1),
         m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var2.getFramebufferHeight(), var1),
         true
      );
      m$$bdHQexGQgJSu8vgWVt2u2ZlIBWnqNlOvf2WIgLzEAaE8jLA5ZfMrvR0yeBStdTOmmnPuVVmNptbgsMiZ76Ea18O3RX03gcBde.add(new MioType0751.MioType0752(var3, var1));
      return var3;
   }

   public static java.util.function.Supplier<net.minecraft.client.gl.Framebuffer> m$$7aIsGLf2r8oVJUszDmNNSdqG6Xqgw3Bs0EjSzzCeLdGyj4hHdpfe6F5zoPNPgVgnSdNtUuIe0eGnEF6ToijgKIVFpWXHkQEtI(String var0) {
      Framebuffer[] var1 = new Framebuffer[1];
      return () -> {
         if (var1[0] == null) {
            var1[0] = m$$uQVXs8br23FlfWBdKBcbvwlHmZ8gzOwrTUETvyoeL8V5TVHCk4ZAZgmLzYTjr77v9rl7s0HalgfR7H8hZddzfRn1SDUFpwnuC(var0);
         }

         return var1[0];
      };
   }

   public static void m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(int var0, int var1) {
      m$$bdHQexGQgJSu8vgWVt2u2ZlIBWnqNlOvf2WIgLzEAaE8jLA5ZfMrvR0yeBStdTOmmnPuVVmNptbgsMiZ76Ea18O3RX03gcBde.forEach(
         ((java.util.function.Consumer<me.mioclient.MioType0751.MioType0752>) (var2 -> var2.a()
            .resize(
               m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var0, var2.b()),
               m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var1, var2.b())
            )))
      );
   }

   private static int m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(int var0, int var1) {
      return Math.max(1, var0 / var1);
   }

   private record MioType0752(Framebuffer a, int b) {
      private static int protectionSeed;
   }
}
