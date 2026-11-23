package me.mioclient;

import it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.render.command.OrderedRenderCommandQueueImpl;
import net.minecraft.client.render.command.RenderDispatcher;
import net.minecraft.client.util.BufferAllocator;

public final class MioType0186 implements MioContract1416 {
   private static final OrderedRenderCommandQueueImpl m$$KssRAQhJyMLIhudQZqJADOhkzv4PRBJbbdAd3kXZ3eLTsZK75mLyZi05DySgyxRXqIoSefT7acsyV5Rg9R8kkKF0NdjSrmUSZ = new OrderedRenderCommandQueueImpl();
   private static final MioType0186.MioType0187 m$$goM53b4lwb4Ye8Kd0ejenOQ8idDvie6yGNwya7DOKBgCx99TLOpFO2r3Wds9uOH1dsBnkQV5VvouOF1ctPQc0LK8ZzPMoihaU = new MioType0186.MioType0187();
   private static final RenderDispatcher m$$0AyOD6bqKhI7kdpz4UYHoYhs4CqxZ1bxEjnHCv4eMirnSPcl6KQEeBnNZuuBXNYI6h5OgsPVhMorFooClKofb8y6YHgCw7LlY = new RenderDispatcher(
      m$$KssRAQhJyMLIhudQZqJADOhkzv4PRBJbbdAd3kXZ3eLTsZK75mLyZi05DySgyxRXqIoSefT7acsyV5Rg9R8kkKF0NdjSrmUSZ,
      m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.getBlockRenderManager(),
      m$$goM53b4lwb4Ye8Kd0ejenOQ8idDvie6yGNwya7DOKBgCx99TLOpFO2r3Wds9uOH1dsBnkQV5VvouOF1ctPQc0LK8ZzPMoihaU,
      m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.getAtlasManager(),
      MioType0339.m$$0NGOghpPJOSUGKNuWiGPNIy1LaOspwATAPgKFFejxtjsOlGElXo1zn4zdbWglBU2WkHVbZKYzsVdIIleNGYIkE3G20K50AkF2,
      MioType1175.m$$kPoQUKWGfQvvzrMZwtU633KvICEOJO0AqMxfXTVdIqgDSqIm7iNwBlT0GomGdcXzJR9KQipUNhrJrLWopypMoJMUlJJmlAzUu,
      m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.textRenderer
   );
   private static int protectionSeed;

   private MioType0186() {
      throw new AssertionError();
   }

   public static OrderedRenderCommandQueueImpl m$$mNYHjJfAbif8fI3LWbuoLy97jbNbuUJDp7Ynryo2psxBiqne5dDUqCGZ0Fywsxs1Y9O6rIdtaeDuWYhPDSWEJpOs6Bs9xuVtS() {
      return m$$KssRAQhJyMLIhudQZqJADOhkzv4PRBJbbdAd3kXZ3eLTsZK75mLyZi05DySgyxRXqIoSefT7acsyV5Rg9R8kkKF0NdjSrmUSZ;
   }

   public static void m$$rAHmUlz1UYnKKx4zVYrqERjW1UtF4HTVhIaw3co8Abgx72WmHjpXysvO1mGKk1jiLz6bLeTRz4ego795pL2yc9it5cFgWAkAJ() {
      m$$0AyOD6bqKhI7kdpz4UYHoYhs4CqxZ1bxEjnHCv4eMirnSPcl6KQEeBnNZuuBXNYI6h5OgsPVhMorFooClKofb8y6YHgCw7LlY.render();
      m$$goM53b4lwb4Ye8Kd0ejenOQ8idDvie6yGNwya7DOKBgCx99TLOpFO2r3Wds9uOH1dsBnkQV5VvouOF1ctPQc0LK8ZzPMoihaU.draw();
      m$$KssRAQhJyMLIhudQZqJADOhkzv4PRBJbbdAd3kXZ3eLTsZK75mLyZi05DySgyxRXqIoSefT7acsyV5Rg9R8kkKF0NdjSrmUSZ.onNextFrame();
   }

   private static final class MioType0187 extends Immediate {
      private static int protectionSeed;

      MioType0187() {
         super(new BufferAllocator(786432), new Object2ObjectLinkedOpenHashMap());
      }

      public VertexConsumer getBuffer(RenderLayer var1) {
         RenderLayer var2 = MioType0368.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var1);
         if (MioType1757.isGlint(var2.renderSetup.pipeline)) {
            this.layerBuffers.computeIfAbsent(var2, var0 -> new BufferAllocator(var0.getExpectedBufferSize()));
         }

         return super.getBuffer(var2);
      }
   }
}
