package me.mioclient;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import me.mioclient.mixin.MioContract1926;
import net.minecraft.client.gl.Framebuffer;
import org.apache.commons.io.IOUtils;

public final class MioType0590 implements MioContract1416 {
   private static Framebuffer m$$XRP6m0vqUtNKuIuOQ74faekzAAiy3uBJ7FIJKaXgDF4M2xh2ootx9qpqLrJiJpmoCVBZ11U2BnBGlPOjJBxzqI9xxfllk0sCG;
   // $VF: synthetic field
   static final boolean m$$whFT8TDtgaZa5baTHYgtP8NdITG3GXsRPMX3pjU9q9Ap5gBVLYHqT0XtH288VDu9MsPak86o8PPUxJ3otCWC460Eog4O0Gzno = !MioType0590.class
      .desiredAssertionStatus();
   private static int protectionSeed;

   private MioType0590() {
      throw new AssertionError();
   }

   public static void m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(Framebuffer var0) {
      ((MioContract0620)m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.worldRenderer)
         .mio$pushFramebuffer(var0);
   }

   public static void m$$DQKaaG5YTxB8icR4n99SBEChaNPKnlrKTesHQzErUrKru1EjeDem1xKDLEqe4OZi2eALkP3KA90uBvCkg9UO23iyMDtHV9KMg() {
      ((MioContract0620)m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.worldRenderer)
         .mio$popFramebuffer();
   }

   public static void m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(Framebuffer var0) {
      m$$XRP6m0vqUtNKuIuOQ74faekzAAiy3uBJ7FIJKaXgDF4M2xh2ootx9qpqLrJiJpmoCVBZ11U2BnBGlPOjJBxzqI9xxfllk0sCG = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.getFramebuffer();
      m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var0);
      m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var0);
   }

   public static void m$$oU6rW46BilUwU9lCzWtCLANi7QjCwv2E9Xdeg2PGSdPg3kkI7V0YNHarEoSKhfjXBa5XVgTnxWnM8PJwDESVtawDKjYQSzDA3() {
      m$$DQKaaG5YTxB8icR4n99SBEChaNPKnlrKTesHQzErUrKru1EjeDem1xKDLEqe4OZi2eALkP3KA90uBvCkg9UO23iyMDtHV9KMg();
      if (m$$XRP6m0vqUtNKuIuOQ74faekzAAiy3uBJ7FIJKaXgDF4M2xh2ootx9qpqLrJiJpmoCVBZ11U2BnBGlPOjJBxzqI9xxfllk0sCG != null) {
         m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(
            m$$XRP6m0vqUtNKuIuOQ74faekzAAiy3uBJ7FIJKaXgDF4M2xh2ootx9qpqLrJiJpmoCVBZ11U2BnBGlPOjJBxzqI9xxfllk0sCG
         );
         m$$XRP6m0vqUtNKuIuOQ74faekzAAiy3uBJ7FIJKaXgDF4M2xh2ootx9qpqLrJiJpmoCVBZ11U2BnBGlPOjJBxzqI9xxfllk0sCG = null;
      }
   }

   public static void m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(Framebuffer var0) {
      ((MioContract1926)m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh).mio$setFramebuffer(var0);
   }

   public static String m$$uDOZLWXwsG672kb7sUIk4Qh2qzHAQ6bhBkwirUIafQWRSWp3OLkAQlI9JYEcOgKWPhGOLx7hVcTAtdF9X2ZQqvKCbcF9u5ZYV(String var0) {
      try {
         InputStream var1 = MioType0546.class.getResourceAsStream("/assets/mio/shaders/" + var0);
         assert var1 != null;
         return IOUtils.toString(var1, StandardCharsets.UTF_8);
      } catch (IOException | AssertionError var2) {
         var2.printStackTrace();
         return "";
      }
   }
}
