package me.mioclient;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.AddressMode;
import com.mojang.blaze3d.textures.FilterMode;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Supplier;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.LayeringTransform;
import net.minecraft.client.render.OutputTarget;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.TextureTransform;
import net.minecraft.client.render.RenderSetup.Builder;
import net.minecraft.client.render.RenderSetup.OutlineMode;
import net.minecraft.client.render.item.ItemRenderer;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;

public final class MioType0368 {
   private static final Function m$$rtGyErV56CUPsov26RDyFkas1rYYmHbiCOdLqET4kOkoeAvqP8JYRRvDHunDo1LxfDs1re16qEBV8s5FFrSfXxuMuseZ7fcA0 = Util.memoize(
      ((java.util.function.Function<net.minecraft.util.Identifier, net.minecraft.client.render.RenderLayer>) (var0 -> m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM("armor_cutout_no_cull", var0)))
   );
   private static final Function m$$Y6Y9CG66bT1B63fmJemmHSplJJKaoh9Xlga4JM0qJOblprkVRKmZptoQITtHbavJQRzcqwESiPcTHRV0j4CU53uC3zxB54EzA = Util.memoize(
      ((java.util.function.Function<net.minecraft.util.Identifier, net.minecraft.client.render.RenderLayer>) (var0 -> {
         RenderSetup var1 = m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               MioType1757.m$$WFVRvyVsNLoQHE836GHYcsPEaahsBgKlKcrNdQ9DtYrmgIeIJwFDCIze8M7HHhOYLm2MiEiZdIQip6cSbg9mjd9y6Jv5P1Xyk
            )
            .texture("Sampler0", var0)
            .useLightmap()
            .useOverlay()
            .build();
         return RenderLayer.of("entity_solid", var1);
      }))
   );
   private static final BiFunction m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD = Util.memoize(
      ((java.util.function.BiFunction<net.minecraft.util.Identifier, java.lang.Boolean, net.minecraft.client.render.RenderLayer>) ((var0, var1) -> {
         RenderSetup var2 = m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               MioType1757.m$$NwCasRiFSHiauOh6hDuYtai5Fid8IYB1VIh87MiqCDYdnJv9kMTXNtYkBgOuDOv6Pj3VgZHKgFOVzYXOSWCHWikBsIQfyw2WU
            )
            .texture("Sampler0", var0, m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var0, var1))
            .build();
         return RenderLayer.of("mio_font", var2);
      }))
   );
   private static final BiFunction m$$X9MmYjBe85zGPOUvuhC0Rz1vBjHRbpBJVYUkX2Omk7cdZ9wm3qy1qHBTUCltF192DrWa4Sw0HiKvteEop5HvGUtRRq4ZSfjaz = Util.memoize(
      ((java.util.function.BiFunction<net.minecraft.util.Identifier, java.lang.Boolean, net.minecraft.client.render.RenderLayer>) ((var0, var1) -> {
         RenderSetup var2 = m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               MioType1757.m$$NwCasRiFSHiauOh6hDuYtai5Fid8IYB1VIh87MiqCDYdnJv9kMTXNtYkBgOuDOv6Pj3VgZHKgFOVzYXOSWCHWikBsIQfyw2WU
            )
            .texture("Sampler0", var0, m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var0, var1))
            .build();
         return RenderLayer.of("mio_image", var2);
      }))
   );
   private static final BiFunction m$$AAsY0vrbShOU0qkub7z8t0nRnJ1zUQXBKEt3xlZbQGTAAX8SpHziygbm7563LafNMzhgqkUz61p1co2Gwvc25INGZBR5w86fE = Util.memoize(
      ((java.util.function.BiFunction<net.minecraft.util.Identifier, java.lang.Boolean, net.minecraft.client.render.RenderLayer>) ((var0, var1) -> {
         RenderSetup var2 = m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               MioType1757.m$$hmR5499KmAyYCmY0w3itapWMo8JaYHYPjeUDrnEYMSOyCSC0vdpFrRrMsFuvJhNKkhKoGYhDZq45k0tQsjub2vRlWhdHvVsVd
            )
            .texture("Sampler0", var0, m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var0, var1))
            .build();
         return RenderLayer.of("mio_image_no_depth", var2);
      }))
   );
   private static final Function m$$GMVkO2vGnig4XQPxuPgeQ4cKBoWQLBvCJa8nGSHsBng3TvYEbW0wogI8HWqIzCHC94maqmq0jWs3DwNsTGyUBXH0RTX8yEd5c = Util.memoize(
      ((java.util.function.Function<net.minecraft.client.render.RenderLayer, net.minecraft.client.render.RenderLayer>) (MioType0368::m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs))
   );
   private static final RenderLayer m$$ujdltUiessdjMM7GjvnlJIpSkGnjSPXqPv8SUUmHFZV1opiiVN4k9Cg0rlLvJUiUYkrwx8y8CpuA1wn4eIUEEe27bJmBoYBcg = RenderLayer.of(
      "gui_lines",
      m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         MioType1757.m$$eZWHwkmxTcggPhMpqxeq6H5FGvw0XuSK5dFJFTfUO2g3HRRc6cwkU1upRMfPPNLUuZp8luyCkzG9YrnOLUps9S3gwZxDjYqbu
      )
   );
   private static final RenderLayer m$$aN0YmIk82CmY54qAwUnp6T6B8vkUwxg3gy4tSe4TGBORnIKqa4i8V93j7iW9Sbkc0xXo1Joa4NNYvRv7lqy9KGG56uKZoBkoe = RenderLayer.of(
      "world_fill",
      m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         MioType1757.m$$sTYmZS8mDC1fhCRoxXtVxAxA6q29egS5n6qK5erZTXlMJOYLcB0aDmGOwpvWcZmmj9ITxbBQb3wYJ54kCQ4amONF7PDqbTWLF
      )
   );
   private static final RenderLayer m$$sFaMRYlKkZGspr5VX3QmLJ1iLXkFRgmIEonMRN5Vqm1AxlXbXjxUV34sni1eCQ9XE2tZXxRYNtgVhQoxxkP6DuhHlWZoLACtt = m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      "world_fill_light", MioType1757.m$$F28vhrC95ZXNgj74MIeaEcnuUfjbsfjqV0oyv25EUjKQZ7KT7qtLn831OcpLL1ThNTPotcGhoOYackWaFcZZlYUWGwR1JBSXS
   );
   private static final RenderLayer m$$VhArybzXdGbkbCPw5ovYOffxN9FjxacetTbzY60lJ196buUqip1LOwiGKgysvsrHCh34WVtPKdMiyUfHA2lbYKxBveam5SXkd = RenderLayer.of(
      "world_fill_depth",
      m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         MioType1757.m$$Byx5Q0Ct4YKZeMRSfCzKV8UnmKqhVGQ01fNR9bAUCvIyS3rCHIxBRZileyK356SsaKRdNpuKacKZ61Gg64wLpobx1pMDx6Tjb
      )
   );
   private static final RenderLayer m$$ZcXTJYHdhjvUs1n1dze7japPn9vehYu3f8luOhvx5uWCIJESktDK54bwP6yoRDjl8r12n0TtZlXmC86gy1rKYn12k6rZTJXbK = RenderLayer.of(
      "world_lines",
      m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         MioType1757.m$$sAcyZMTVBfzULPth2k3qNhzfV0ZCq3xqOSkZV5u5slI34LEEChnTidneLh4j9ZkZY4GNNaj7kcQEPwBKY3fdAbSNCNXEUrvn5
      )
   );
   private static final RenderLayer m$$NGGmna3CKAYK01VoKfuZCuHrcytpVIyFv71TsLIVBU4iLqd5CiZYzaxm07uWpsLfvSlYEZHExQKD1xXKfIlbdi7MWh9ZUmFcW = RenderLayer.of(
      "world_lines_depth",
      m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         MioType1757.m$$VDpPUBamj5yrExfyD9VLXMZnrfdgjUjlU1HF3Tn1EOfiya5wRKNei8kGftITI56Ttas4oVr8ybKB5ef9uwFttm6DUfKKrZD3l
      )
   );
   private static final RenderLayer m$$wBoq2bngAlUTUnmuV5RgEbx4jnENPNno93bGmlavqe4wM8X8eKiOxB5hxUB0aW9D5o4D7JV8aNDJLzEpXFJpvReHi9fb3WhW4 = m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      "world_fill_light", MioType1757.m$$FzJhGoTsVvZNyg2yPhVoALKu0qVSrYC3mhv53GayC0Wl7cbNzZnx62fT8GwF0BV9X3uuYazVJKRhkTuXus5HUc0YQ2KTYdfnP
   );
   private static final RenderLayer m$$6Uz0dzU2XeHcpCDTH3twHdBlnDVlaLujZ0IvoU7IaacaRjThdWEtytbtYWmGCzwM6zd8Ad5g89n8B19omiGnihdwkO6HnNEOR = RenderLayer.of(
      "entity_shader",
      m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         MioType1757.m$$S8MCFSIQGLTp1nYaq2I82VPgZufw1eedmj6wNOs17Oxa1Nbj1UhtaaTmi8BkesSkk0i843KA2QQSpN6dYpHlwxHt1BYBSEyYG
      )
   );
   private static final RenderLayer m$$Z4zBeTtFFvIV9Rn0nFcWlyONqgmYiX2NTelEjlENQCL617BASzMzUQC5ClD9YToXaW38hMKpIiCRfozDvfOx3dAhuPFEni9tl = m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      "world_tag_quads", MioType1757.m$$9D84N3iHgJp12ByDBUpTjnDT3U9cs2h6J7oHxcwZoAc43ZWdn870lBSdfur0hbSvLFKCsUGvCVKdPhg0f2vE11bUaW8JTcSKG
   );
   private static final RenderLayer m$$EtMOfDCWCPRsHCcTZ4NpWe9KCBd3dxToVsjIFuEXquzmRmrVIQf3jv08AQQNLCDRWGy6V1hYMTns3gskMvP7j9L39kbQDlaft = m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      "world_tag_lines", MioType1757.m$$sZdWW0JtOWjZdrmxsc6sKjjd4jzJ6s8yCXfuP82GVP9AYVd0ulbjoQo4WB00opu5sC22W4jElO6fSMyA9DRrMh9Z2zgOjvFUH
   );
   private static final RenderLayer m$$0IWdHM3rl1ZRrz4Sluc6xh8tG1zAMoz2WWE2350AvnwIh9pclpOl3Y0A2Gqdh8Sh942BI8fG7Bs6Sr73pAOE6An7yB7L5eNpF = RenderLayer.of(
      "shine_glint",
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            MioType1757.m$$axEqb1l3H6Mbp00cjWFcSgv8LEewz57iGHjk6qYUZnS0qAh4StxIxkz7n1DyqZ6MytOW5aOiCB0MQmbln1x0QVyVoDynpxLc0
         )
         .texture("Sampler0", ItemRenderer.ENTITY_ENCHANTMENT_GLINT)
         .textureTransform(TextureTransform.ARMOR_ENTITY_GLINT_TEXTURING)
         .layeringTransform(LayeringTransform.VIEW_OFFSET_Z_LAYERING)
         .build()
   );
   private static final RenderLayer m$$X4UpAb95DurnYEQkkcNqzlpFdHkqRDhnqteNG8fmwvyi8NrlsQX3no233WascyfF4Rccs9Otp07m00PySCNbFV2ljpdEJw91k = RenderLayer.of(
      "gui", m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(RenderPipelines.DEBUG_QUADS)
   );
   private static final RenderLayer m$$oiIGf5jCats15wuBpM4QWSCL35zj5iY5ZqyTmlD91sobrwHB2V5T7BlOVGADj7r5g9SMT2BUnA5lIJnLnwSpwaY8BRwET1pJl = RenderLayer.of(
      "gui_trig",
      m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         MioType1757.m$$xLGpGBZHwZEo8jRqVEOfOAfezKXdcDNnijLDZkmeygc3w9SPQIUdOGrH2W0vLmaHBYxEAdRkImn2R3kqYnElU91B4pmEPrJnf
      )
   );
   private static final RenderLayer m$$RZM1vHejHkQUm31dCu2UYs1SUduOHhTNHt9vyKwiAxrul9IJbcLxnkCZoX863bVB3CSzHg2U52esQXEsDkg2aYRDaUbqLVk41 = RenderLayer.of(
      "gui_trig_strip",
      m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         MioType1757.m$$UHKZaPDY9CQfEX6F7061E0FFUaaQNRasb2UUPLoqe2IKrL8YpFjXHTSQOqZqX8QBndSiXQ8mw9idtodYluaglGP99mgIVyp8D
      )
   );
   private static final RenderLayer m$$4scPzi427kg4iq6Tbzk8cGaUa6MuOwpUwStbryAQkUXWrxOozfeuEVDyp1wR9yvAdDizfO9U6uNcBoavTaQ7mgkbC7Z8M0qr0 = RenderLayer.of(
      "gui_light",
      m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         MioType1757.m$$jiUH4SbtUZT1UwK81LDRYP1o2QjCxg7rhU2LltOpFl6lLeZT11yhv2aS0PxuZWMbjd6huSJM0k9sJsc5CA7ZmMsDRHQm3JLyi
      )
   );
   private static int protectionSeed;

   private static RenderLayer m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(RenderLayer var0) {
      RenderSetup var1 = var0.renderSetup;
      RenderPipeline var2 = MioType1757.getNametagItem(var1.pipeline);
      return var2 == null
         ? var0
         : RenderLayer.of(
            "mio_nametag_item",
            new RenderSetup(
               var2,
               var1.textures,
               var1.useLightmap,
               var1.useOverlay,
               var1.layeringTransform,
               OutputTarget.MAIN_TARGET,
               var1.textureTransform,
               OutlineMode.NONE,
               false,
               var1.translucent,
               var1.expectedBufferSize
            )
         );
   }

   private static RenderLayer m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(String var0, Identifier var1) {
      RenderSetup var2 = m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            MioType1757.m$$jgx8fxyVHU9HqCkOS64fIbf0oZ0HnGsLLzyWH2t0WJsxhdoxo2gLanxObsksCB7vhDcH2dL2RcUovYys2YXw5lvaXYOqc4FST
         )
         .texture("Sampler0", var1)
         .useLightmap()
         .useOverlay()
         .layeringTransform(LayeringTransform.VIEW_OFFSET_Z_LAYERING)
         .build();
      return RenderLayer.of(var0, var2);
   }

   public static RenderLayer m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Identifier var0) {
      return (RenderLayer)m$$rtGyErV56CUPsov26RDyFkas1rYYmHbiCOdLqET4kOkoeAvqP8JYRRvDHunDo1LxfDs1re16qEBV8s5FFrSfXxuMuseZ7fcA0.apply(var0);
   }

   public static RenderLayer m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(Identifier var0) {
      return (RenderLayer)m$$Y6Y9CG66bT1B63fmJemmHSplJJKaoh9Xlga4JM0qJOblprkVRKmZptoQITtHbavJQRzcqwESiPcTHRV0j4CU53uC3zxB54EzA.apply(var0);
   }

   public static RenderLayer m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Identifier var0, boolean var1) {
      return (RenderLayer)m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD.apply(var0, var1);
   }

   public static RenderLayer m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(Identifier var0) {
      return m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var0, true);
   }

   public static RenderLayer m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(Identifier var0, boolean var1) {
      return (RenderLayer)m$$X9MmYjBe85zGPOUvuhC0Rz1vBjHRbpBJVYUkX2Omk7cdZ9wm3qy1qHBTUCltF192DrWa4Sw0HiKvteEop5HvGUtRRq4ZSfjaz.apply(var0, var1);
   }

   public static RenderLayer m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(Identifier var0, boolean var1) {
      return (RenderLayer)m$$AAsY0vrbShOU0qkub7z8t0nRnJ1zUQXBKEt3xlZbQGTAAX8SpHziygbm7563LafNMzhgqkUz61p1co2Gwvc25INGZBR5w86fE.apply(var0, var1);
   }

   public static RenderLayer m$$xn0SmaUjctWJDpVyzUlMkFZ4LLuYudIMo1hfpIzAxsxXXe2gdnZ7NT6gbUF7vmmG2B7SxV0QJ52Fp33hAbFz5DOyKeLBnjNyM() {
      return m$$ujdltUiessdjMM7GjvnlJIpSkGnjSPXqPv8SUUmHFZV1opiiVN4k9Cg0rlLvJUiUYkrwx8y8CpuA1wn4eIUEEe27bJmBoYBcg;
   }

   public static RenderLayer m$$NrqvBvHR8hx3LxHc0MmlGzoKtNXxGsIT1txIgGlibUDWI0h6BUBoqX8RmW9hYKGmCXRTeSIZjWiuYoIYmLJVcyDgV4vgboCPn() {
      return m$$aN0YmIk82CmY54qAwUnp6T6B8vkUwxg3gy4tSe4TGBORnIKqa4i8V93j7iW9Sbkc0xXo1Joa4NNYvRv7lqy9KGG56uKZoBkoe;
   }

   public static RenderLayer m$$BIpLIu06XtqrSbHfIcIUhblH57NbUfbJWW5yEBTH2k54T3Xvb2DsHlvBzKkyuuYAR49LmSOgaml1i0bBRN4oJLZTq6sL6ItX0() {
      return m$$VhArybzXdGbkbCPw5ovYOffxN9FjxacetTbzY60lJ196buUqip1LOwiGKgysvsrHCh34WVtPKdMiyUfHA2lbYKxBveam5SXkd;
   }

   public static RenderLayer m$$vRwJGQTdhhIrSbA5XaqdnnpjR7xEe5YjxZnY6Jbxz32gdwAtIwWWyaoAmEPPxY1eSM8vxYWXad0DNDQek88QsMOVZFZANsj5x() {
      return m$$sFaMRYlKkZGspr5VX3QmLJ1iLXkFRgmIEonMRN5Vqm1AxlXbXjxUV34sni1eCQ9XE2tZXxRYNtgVhQoxxkP6DuhHlWZoLACtt;
   }

   public static RenderLayer m$$9Fbby8BNsLN7MALv0hdaV06CoNcJQGhuZg3UulIXM4lxioNeSxfWimStyvVwZRtePJqC8tWODkBzrlKsAF7pefZ1z6clW84zE() {
      return m$$ZcXTJYHdhjvUs1n1dze7japPn9vehYu3f8luOhvx5uWCIJESktDK54bwP6yoRDjl8r12n0TtZlXmC86gy1rKYn12k6rZTJXbK;
   }

   public static RenderLayer m$$xtDotTnV8ijXOHCuUFuiwvQ7RBl9BunXBMVO4brONi06VAG6tuspPNVDIwj8NYXWVA2LdLdcGveyLNmt9xNrnnE91mCoYVo22() {
      return m$$NGGmna3CKAYK01VoKfuZCuHrcytpVIyFv71TsLIVBU4iLqd5CiZYzaxm07uWpsLfvSlYEZHExQKD1xXKfIlbdi7MWh9ZUmFcW;
   }

   public static RenderLayer m$$eexupojegLFDcmqjDuEnhcxx2pa1NMWcvUqhP0ZqYxOYVCX1oy62njfbKgteYwYVj4EzsbikLRytqJgk81w8ozQNCG6OPKFLt() {
      return m$$wBoq2bngAlUTUnmuV5RgEbx4jnENPNno93bGmlavqe4wM8X8eKiOxB5hxUB0aW9D5o4D7JV8aNDJLzEpXFJpvReHi9fb3WhW4;
   }

   public static RenderLayer m$$OnZKybphAzQtAWx0K5uBVDNyBONT0FWwZfY8nb1quP2rMUz245IXArGCLh3NMHmuU74ys3AStshFbAGg8K6AjPT0k4HpzVBGw() {
      return m$$6Uz0dzU2XeHcpCDTH3twHdBlnDVlaLujZ0IvoU7IaacaRjThdWEtytbtYWmGCzwM6zd8Ad5g89n8B19omiGnihdwkO6HnNEOR;
   }

   public static RenderLayer m$$4rvrl5nN7nUuqJ7QZtsK2iRN0WoSQcJOrnS8lfpdvXHSoEzrCHceHUrQbgRWOBQNMDhftAzlTBNFygrgXeTYEuZiFIxJ4Ia4B() {
      return m$$Z4zBeTtFFvIV9Rn0nFcWlyONqgmYiX2NTelEjlENQCL617BASzMzUQC5ClD9YToXaW38hMKpIiCRfozDvfOx3dAhuPFEni9tl;
   }

   public static RenderLayer m$$myyOURMJdMBxGiKj73kdXOFuspJda6LGFoXAmmykbWd59abepULCbiGXWeckeyqMtU6eFp2lGGXTAIyOutXaFfEOHpkcOdVem() {
      return m$$EtMOfDCWCPRsHCcTZ4NpWe9KCBd3dxToVsjIFuEXquzmRmrVIQf3jv08AQQNLCDRWGy6V1hYMTns3gskMvP7j9L39kbQDlaft;
   }

   public static RenderLayer m$$FsssAMwcB4qUslkx0ZjMycj6RJ6t2dzaIkc5fLdHWISAFjTAxJjDqtgQsn5Psp8voMPHXkvXHmjp53eKEH9lafTRTgWSQt55c() {
      return m$$0IWdHM3rl1ZRrz4Sluc6xh8tG1zAMoz2WWE2350AvnwIh9pclpOl3Y0A2Gqdh8Sh942BI8fG7Bs6Sr73pAOE6An7yB7L5eNpF;
   }

   public static RenderLayer m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(RenderLayer var0) {
      return (RenderLayer)m$$GMVkO2vGnig4XQPxuPgeQ4cKBoWQLBvCJa8nGSHsBng3TvYEbW0wogI8HWqIzCHC94maqmq0jWs3DwNsTGyUBXH0RTX8yEd5c.apply(var0);
   }

   public static RenderLayer m$$UhCliDRyufpTa1lrcFGR3sxFAnropgXqSmidXUwlWVrbZumX9rFP4hcK8GLegfa8hp5eVeIu8Fti7GkHWiop7vA0MsYfKOlQ9() {
      return m$$X4UpAb95DurnYEQkkcNqzlpFdHkqRDhnqteNG8fmwvyi8NrlsQX3no233WascyfF4Rccs9Otp07m00PySCNbFV2ljpdEJw91k;
   }

   public static RenderLayer m$$VKUDxLTRDzLtrlllcKZGX7fhaHDJ5X0Jp2LqXIOAmMKrOZ8AoJAqXiIn3soXIQhgNYsd43rUJdLx0jJSDOo9N3cou80RA8Oa1() {
      return m$$4scPzi427kg4iq6Tbzk8cGaUa6MuOwpUwStbryAQkUXWrxOozfeuEVDyp1wR9yvAdDizfO9U6uNcBoavTaQ7mgkbC7Z8M0qr0;
   }

   public static RenderLayer m$$kWZ3AdPaLkevANz90o7lFvUkzjSeLqFe0F5dxSRNz7X05mFZ0Q2hPSpcjGZ1vIRnpMJKBwudQdtpB70CMnOZH5l9OFW77iu9a() {
      return m$$oiIGf5jCats15wuBpM4QWSCL35zj5iY5ZqyTmlD91sobrwHB2V5T7BlOVGADj7r5g9SMT2BUnA5lIJnLnwSpwaY8BRwET1pJl;
   }

   public static RenderLayer m$$uIOeLU0fLu1emyLUBl1pG2iSTZEMHx2n6KGaCb0HMJIuNbe2WA3u7DDxedVCd1GvFeGSRDuFaw8ZXH5wC3ZAiTjsOcHCTZ9oA() {
      return m$$RZM1vHejHkQUm31dCu2UYs1SUduOHhTNHt9vyKwiAxrul9IJbcLxnkCZoX863bVB3CSzHg2U52esQXEsDkg2aYRDaUbqLVk41;
   }

   private static Builder m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(RenderPipeline var0) {
      return RenderSetup.builder(var0);
   }

   private static java.util.function.Supplier<net.minecraft.client.gl.GpuSampler> m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(Identifier var0, boolean var1) {
      FilterMode var2 = var1 ? FilterMode.LINEAR : FilterMode.NEAREST;
      return () -> RenderSystem.getSamplerCache().get(AddressMode.CLAMP_TO_EDGE, AddressMode.CLAMP_TO_EDGE, var2, var2, true);
   }

   private static RenderSetup m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(RenderPipeline var0) {
      return m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var0).build();
   }

   private static RenderLayer m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      String var0, RenderPipeline var1
   ) {
      return RenderLayer.of(var0, m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var1));
   }
}
