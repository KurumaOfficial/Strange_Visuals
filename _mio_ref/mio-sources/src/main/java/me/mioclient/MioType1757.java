package me.mioclient;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.render.VertexFormats;

public final class MioType1757 {
   public static final Snippet m$$Fjwhiq4CGQTtgSRpLM5UoNcKu9xIkx6rSG6MAPhcoHQSHkUNSRujqqUXa3erBRyFhnxmnVWSDx36LMDvwVg85nXAZxYtDXqRK = RenderPipeline.builder(
         new Snippet[]{RenderPipelines.POSITION_TEX_COLOR_SNIPPET}
      )
      .withVertexShader("core/mio_pos_tex_color")
      .withFragmentShader("core/mio_pos_tex_color")
      .buildSnippet();
   public static final Snippet m$$hj5oyKTZFzggN0KaFF0r24SH0jWRq33IpInpLwM69svQenG6ybdNhzrLPJM0YhlUtpzSxzQcnW8dZTR6YnMFhrWa698wr3sqq = RenderPipeline.builder(
         new Snippet[]{RenderPipelines.GUI_SNIPPET}
      )
      .withVertexShader("core/gui")
      .withFragmentShader("core/gui")
      .withBlend(BlendFunction.TRANSLUCENT)
      .withVertexFormat(VertexFormats.POSITION_COLOR_NORMAL_LINE_WIDTH, DrawMode.LINES)
      .buildSnippet();
   public static final Snippet m$$OJzprHxbcAzFpQeeN4gKWo7WczGJ6HuPaWH6r2oCcVeOgHuxJYYe2gouqHMo3vjJ4FrccfiwMh8NHrRviIPnJ1xNq2LKDHRwK = RenderPipeline.builder(
         new Snippet[]{RenderPipelines.GUI_SNIPPET}
      )
      .withVertexShader("core/mio_lines_smooth")
      .withFragmentShader("core/mio_lines_smooth")
      .withVertexFormat(VertexFormats.POSITION_COLOR_NORMAL_LINE_WIDTH, DrawMode.LINES)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withCull(false)
      .buildSnippet();
   public static final Snippet m$$T8tGQOln1I2cZrWAwfzgrk8iOK6W9tHTYqIuSOwGNSZRkA9JXlGzLTSb9wo2dyxRcy3vSAhsE8nfxFEqbkVbl0SL3fPnQqkYT = RenderPipeline.builder(
         new Snippet[]{RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET}
      )
      .withVertexShader("core/gui")
      .withFragmentShader("core/gui")
      .withBlend(BlendFunction.LIGHTNING)
      .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.QUADS)
      .buildSnippet();
   public static final Snippet m$$1liTGXQwxqaYso4rKXlkO0CgE5rOGbuYF90kn0Er9qVQFS9rkfypkwCKaY0tBot78VBne9S9JyQSRsqsoHRZKwUVBlbcln2TH = RenderPipeline.builder(
         new Snippet[]{RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET}
      )
      .withVertexShader("core/gui")
      .withFragmentShader("core/gui")
      .withBlend(BlendFunction.TRANSLUCENT)
      .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.TRIANGLES)
      .buildSnippet();
   public static final Snippet m$$wOPC7l4qp3l6c4HpiXv28OyP0Y0JqwWPfjz8Yk8LT1i0LtsPhXEn7rVBAgDSaJL9L4kCo1yFah2diPr60QIvm3448xondHb3V = RenderPipeline.builder(
         new Snippet[]{RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET}
      )
      .withVertexShader("core/gui")
      .withFragmentShader("core/gui")
      .withBlend(BlendFunction.TRANSLUCENT)
      .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.TRIANGLE_STRIP)
      .buildSnippet();
   public static final RenderPipeline m$$78b1c7QhT78HLkAZDFGkTcanq809sbuXgRXpHosOM53S2UpFlOveD6qsywSRat3YFwtCapYGZYuK6Oj2szko27E0qlpHgXs91 = RenderPipeline.builder(
         new Snippet[]{m$$Fjwhiq4CGQTtgSRpLM5UoNcKu9xIkx6rSG6MAPhcoHQSHkUNSRujqqUXa3erBRyFhnxmnVWSDx36LMDvwVg85nXAZxYtDXqRK}
      )
      .withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.QUADS)
      .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
      .withLocation("pipeline/mio_pos_tex_color")
      .withBlend(BlendFunction.TRANSLUCENT)
      .build();
   public static final RenderPipeline m$$WFVRvyVsNLoQHE836GHYcsPEaahsBgKlKcrNdQ9DtYrmgIeIJwFDCIze8M7HHhOYLm2MiEiZdIQip6cSbg9mjd9y6Jv5P1Xyk = RenderPipeline.builder(
         new Snippet[]{RenderPipelines.ENTITY_SNIPPET}
      )
      .withVertexFormat(VertexFormats.POSITION_COLOR_TEXTURE_OVERLAY_LIGHT_NORMAL, DrawMode.QUADS)
      .withLocation("pipeline/entity_solid_transparent")
      .withBlend(BlendFunction.TRANSLUCENT)
      .withSampler("Sampler1")
      .build();
   public static final RenderPipeline m$$J9XfLtbwmQa9JFhc86g9IdIIq0KEtmTVFe1T5454vC1VZr1fv1ZkfmuruZFZWuANQ6vZAqs9BDJd87hb5bpxCzApZm2MSdf6M = RenderPipeline.builder(
         new Snippet[]{RenderPipelines.ENTITY_SNIPPET}
      )
      .withVertexFormat(VertexFormats.POSITION_COLOR_TEXTURE_OVERLAY_LIGHT_NORMAL, DrawMode.QUADS)
      .withLocation("pipeline/entity_cutout_no_cull_transparent")
      .withBlend(BlendFunction.TRANSLUCENT)
      .withSampler("Sampler1")
      .withCull(false)
      .build();
   public static final RenderPipeline m$$jgx8fxyVHU9HqCkOS64fIbf0oZ0HnGsLLzyWH2t0WJsxhdoxo2gLanxObsksCB7vhDcH2dL2RcUovYys2YXw5lvaXYOqc4FST = RenderPipeline.builder(
         new Snippet[]{RenderPipelines.ENTITY_SNIPPET}
      )
      .withVertexFormat(VertexFormats.POSITION_COLOR_TEXTURE_OVERLAY_LIGHT_NORMAL, DrawMode.QUADS)
      .withLocation("pipeline/armor_cutout_no_cull_transparent")
      .withShaderDefine("ALPHA_CUTOUT", 0.1F)
      .withSampler("Sampler1")
      .withCull(false)
      .withBlend(BlendFunction.TRANSLUCENT)
      .build();
   public static final RenderPipeline m$$eZWHwkmxTcggPhMpqxeq6H5FGvw0XuSK5dFJFTfUO2g3HRRc6cwkU1upRMfPPNLUuZp8luyCkzG9YrnOLUps9S3gwZxDjYqbu = RenderPipeline.builder(
         new Snippet[]{m$$hj5oyKTZFzggN0KaFF0r24SH0jWRq33IpInpLwM69svQenG6ybdNhzrLPJM0YhlUtpzSxzQcnW8dZTR6YnMFhrWa698wr3sqq}
      )
      .withLocation("pipeline/gui_lines")
      .build();
   public static final RenderPipeline m$$jiUH4SbtUZT1UwK81LDRYP1o2QjCxg7rhU2LltOpFl6lLeZT11yhv2aS0PxuZWMbjd6huSJM0k9sJsc5CA7ZmMsDRHQm3JLyi = RenderPipeline.builder(
         new Snippet[]{m$$T8tGQOln1I2cZrWAwfzgrk8iOK6W9tHTYqIuSOwGNSZRkA9JXlGzLTSb9wo2dyxRcy3vSAhsE8nfxFEqbkVbl0SL3fPnQqkYT}
      )
      .withLocation("pipeline/gui_light")
      .build();
   public static final RenderPipeline m$$xLGpGBZHwZEo8jRqVEOfOAfezKXdcDNnijLDZkmeygc3w9SPQIUdOGrH2W0vLmaHBYxEAdRkImn2R3kqYnElU91B4pmEPrJnf = RenderPipeline.builder(
         new Snippet[]{m$$1liTGXQwxqaYso4rKXlkO0CgE5rOGbuYF90kn0Er9qVQFS9rkfypkwCKaY0tBot78VBne9S9JyQSRsqsoHRZKwUVBlbcln2TH}
      )
      .withLocation("pipeline/gui_trigs")
      .build();
   public static final RenderPipeline m$$UHKZaPDY9CQfEX6F7061E0FFUaaQNRasb2UUPLoqe2IKrL8YpFjXHTSQOqZqX8QBndSiXQ8mw9idtodYluaglGP99mgIVyp8D = RenderPipeline.builder(
         new Snippet[]{m$$wOPC7l4qp3l6c4HpiXv28OyP0Y0JqwWPfjz8Yk8LT1i0LtsPhXEn7rVBAgDSaJL9L4kCo1yFah2diPr60QIvm3448xondHb3V}
      )
      .withLocation("pipeline/gui_trigs")
      .build();
   public static final RenderPipeline m$$sTYmZS8mDC1fhCRoxXtVxAxA6q29egS5n6qK5erZTXlMJOYLcB0aDmGOwpvWcZmmj9ITxbBQb3wYJ54kCQ4amONF7PDqbTWLF = RenderPipeline.builder(
         new Snippet[]{RenderPipelines.POSITION_COLOR_SNIPPET}
      )
      .withLocation("pipeline/world_fill_pipeline")
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withCull(false)
      .withDepthWrite(true)
      .build();
   public static final RenderPipeline m$$F28vhrC95ZXNgj74MIeaEcnuUfjbsfjqV0oyv25EUjKQZ7KT7qtLn831OcpLL1ThNTPotcGhoOYackWaFcZZlYUWGwR1JBSXS = RenderPipeline.builder(
         new Snippet[]{RenderPipelines.POSITION_COLOR_SNIPPET}
      )
      .withLocation("pipeline/world_fill_light_pipeline")
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withBlend(BlendFunction.LIGHTNING)
      .withCull(false)
      .withDepthWrite(true)
      .build();
   public static final RenderPipeline m$$Byx5Q0Ct4YKZeMRSfCzKV8UnmKqhVGQ01fNR9bAUCvIyS3rCHIxBRZileyK356SsaKRdNpuKacKZ61Gg64wLpobx1pMDx6Tjb = RenderPipeline.builder(
         new Snippet[]{RenderPipelines.POSITION_COLOR_SNIPPET}
      )
      .withLocation("pipeline/world_fill_depth_pipeline")
      .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withCull(false)
      .withDepthWrite(true)
      .build();
   public static final RenderPipeline m$$sAcyZMTVBfzULPth2k3qNhzfV0ZCq3xqOSkZV5u5slI34LEEChnTidneLh4j9ZkZY4GNNaj7kcQEPwBKY3fdAbSNCNXEUrvn5 = RenderPipeline.builder(
         new Snippet[]{m$$OJzprHxbcAzFpQeeN4gKWo7WczGJ6HuPaWH6r2oCcVeOgHuxJYYe2gouqHMo3vjJ4FrccfiwMh8NHrRviIPnJ1xNq2LKDHRwK}
      )
      .withLocation("pipeline/world_lines_pipeline")
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withCull(false)
      .withDepthWrite(true)
      .build();
   public static final RenderPipeline m$$FzJhGoTsVvZNyg2yPhVoALKu0qVSrYC3mhv53GayC0Wl7cbNzZnx62fT8GwF0BV9X3uuYazVJKRhkTuXus5HUc0YQ2KTYdfnP = RenderPipeline.builder(
         new Snippet[]{m$$OJzprHxbcAzFpQeeN4gKWo7WczGJ6HuPaWH6r2oCcVeOgHuxJYYe2gouqHMo3vjJ4FrccfiwMh8NHrRviIPnJ1xNq2LKDHRwK}
      )
      .withLocation("pipeline/world_lines_light_pipeline")
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withBlend(BlendFunction.LIGHTNING)
      .withCull(false)
      .withDepthWrite(true)
      .build();
   public static final RenderPipeline m$$VDpPUBamj5yrExfyD9VLXMZnrfdgjUjlU1HF3Tn1EOfiya5wRKNei8kGftITI56Ttas4oVr8ybKB5ef9uwFttm6DUfKKrZD3l = RenderPipeline.builder(
         new Snippet[]{m$$OJzprHxbcAzFpQeeN4gKWo7WczGJ6HuPaWH6r2oCcVeOgHuxJYYe2gouqHMo3vjJ4FrccfiwMh8NHrRviIPnJ1xNq2LKDHRwK}
      )
      .withLocation("pipeline/world_lines_pipeline")
      .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withCull(false)
      .withDepthWrite(true)
      .build();
   public static final RenderPipeline m$$S8MCFSIQGLTp1nYaq2I82VPgZufw1eedmj6wNOs17Oxa1Nbj1UhtaaTmi8BkesSkk0i843KA2QQSpN6dYpHlwxHt1BYBSEyYG = RenderPipeline.builder(
         new Snippet[]{RenderPipelines.ENTITY_SNIPPET}
      )
      .withVertexFormat(VertexFormats.POSITION, DrawMode.QUADS)
      .withLocation("pipeline/entity_shader_pipeline")
      .withVertexShader("core/position")
      .withFragmentShader("core/position")
      .withBlend(BlendFunction.TRANSLUCENT)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withCull(false)
      .build();
   public static final RenderPipeline m$$uQl6C9cOXoq4faCklD5MBDxRwe2uJjm3uuRR9s0t0dUIjWmf95OhIuqDaLW6rfbTPHF7GHjXEQG9Wd8kPvh7Aic0ZqK7bce6o = RenderPipeline.builder(
         new Snippet[0]
      )
      .withLocation("pipeline/tracy_blit")
      .withVertexShader("core/screenquad")
      .withFragmentShader("core/blit_screen")
      .withSampler("InSampler")
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withVertexFormat(VertexFormats.POSITION, DrawMode.QUADS)
      .build();
   public static final RenderPipeline m$$WY7CeWXVaTYG6HQcBizbeIvJ3yO07cEg9dkJPvzjz8n096gjA5hgRPv0TuEhLbqtkypiVPa16kZC7I8W5v9HdZJe4rsLweAzO = RenderPipeline.builder(
         new Snippet[0]
      )
      .withLocation("pipeline/tracy_blit")
      .withVertexShader("core/screenquad")
      .withFragmentShader("core/blit_screen")
      .withSampler("InSampler")
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
      .withVertexFormat(VertexFormats.POSITION, DrawMode.QUADS)
      .build();
   public static final RenderPipeline m$$o1vYgYazOAcWhHitZ7bmT1yA7IRvGnllQAudbQRHdbrBb209IvmOrM8cIxG7NTgGN43AuvxwjFDUpToyRTTnsFugfo9RFb6hw = RenderPipeline.builder(
         new Snippet[0]
      )
      .withLocation("pipeline/tracy_blit")
      .withVertexShader("core/screenquad")
      .withFragmentShader("core/blit_screen")
      .withSampler("InSampler")
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withBlend(BlendFunction.LIGHTNING)
      .withVertexFormat(VertexFormats.POSITION, DrawMode.QUADS)
      .build();
   public static final RenderPipeline m$$zbrQxMjQU9dQSKKG5P3SRmDqxa4QcXHEH08MLyr5wP8TM9TqEmNJMvKVwhCGLLGRTdtjH51wcSFozG3ji7h8nAXnBrxJWCesX = RenderPipeline.builder(
         new Snippet[0]
      )
      .withLocation("pipeline/tracy_blit")
      .withVertexShader("core/screenquad")
      .withFragmentShader("core/blit_screen")
      .withSampler("InSampler")
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withoutBlend()
      .withVertexFormat(VertexFormats.POSITION, DrawMode.QUADS)
      .build();
   public static final RenderPipeline m$$hmR5499KmAyYCmY0w3itapWMo8JaYHYPjeUDrnEYMSOyCSC0vdpFrRrMsFuvJhNKkhKoGYhDZq45k0tQsjub2vRlWhdHvVsVd = RenderPipeline.builder(
         new Snippet[]{RenderPipelines.POSITION_TEX_COLOR_SNIPPET}
      )
      .withLocation("pipeline/gui_textured_no_depth")
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withCull(false)
      .build();
   public static final RenderPipeline m$$NwCasRiFSHiauOh6hDuYtai5Fid8IYB1VIh87MiqCDYdnJv9kMTXNtYkBgOuDOv6Pj3VgZHKgFOVzYXOSWCHWikBsIQfyw2WU = RenderPipeline.builder(
         new Snippet[]{RenderPipelines.POSITION_TEX_COLOR_SNIPPET}
      )
      .withLocation("pipeline/mio_gui_textured")
      .withCull(false)
      .build();
   public static final RenderPipeline m$$9D84N3iHgJp12ByDBUpTjnDT3U9cs2h6J7oHxcwZoAc43ZWdn870lBSdfur0hbSvLFKCsUGvCVKdPhg0f2vE11bUaW8JTcSKG = RenderPipeline.builder(
         new Snippet[]{RenderPipelines.POSITION_COLOR_SNIPPET}
      )
      .withLocation("pipeline/mio_world_tag_quads")
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withDepthWrite(false)
      .withCull(false)
      .build();
   public static final RenderPipeline m$$sZdWW0JtOWjZdrmxsc6sKjjd4jzJ6s8yCXfuP82GVP9AYVd0ulbjoQo4WB00opu5sC22W4jElO6fSMyA9DRrMh9Z2zgOjvFUH = RenderPipeline.builder(
         new Snippet[]{m$$OJzprHxbcAzFpQeeN4gKWo7WczGJ6HuPaWH6r2oCcVeOgHuxJYYe2gouqHMo3vjJ4FrccfiwMh8NHrRviIPnJ1xNq2LKDHRwK}
      )
      .withLocation("pipeline/mio_world_tag_lines")
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withDepthWrite(false)
      .build();
   public static final RenderPipeline m$$axEqb1l3H6Mbp00cjWFcSgv8LEewz57iGHjk6qYUZnS0qAh4StxIxkz7n1DyqZ6MytOW5aOiCB0MQmbln1x0QVyVoDynpxLc0 = RenderPipeline.builder(
         new Snippet[]{RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET, RenderPipelines.FOG_SNIPPET, RenderPipelines.GLOBALS_SNIPPET}
      )
      .withLocation("pipeline/mio_shine_glint")
      .withVertexShader("core/glint")
      .withFragmentShader("core/glint")
      .withSampler("Sampler0")
      .withDepthWrite(false)
      .withCull(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withBlend(BlendFunction.GLINT)
      .withVertexFormat(VertexFormats.POSITION_TEXTURE, DrawMode.QUADS)
      .build();
   private static final float m$$UjPIESc9nNmsb7Zyguy1GCRAxmeyXjR8wZly48OKicX24f7nRhnfwTYcJsHO0VjCSxZ4YpSg8b64sRBVWLXchdLl6D8C6n3iR = 1.0F;
   private static final float m$$UeUeDfxpvt3DEKuvoVN6lQBc7Q88aQxAIYuXP6cQohsnO8OeeFXOshIaoCVVnh51yfZcKy7mOIuH3jZRFyWzjbOLqa5GZjv01 = -500000.0F;
   public static final RenderPipeline m$$ZeuORDzxL4yWVJe6QecGwVyVEVi876l8MoKq6lGhyCERytkIzhLMhKBErBj5MilTXpcRZ8ZdyB2y7o4nEYvGcHlSJs38MNhVj = RenderPipeline.builder(
         new Snippet[]{RenderPipelines.TRANSFORMS_PROJECTION_FOG_LIGHTING_SNIPPET}
      )
      .withLocation("pipeline/mio_nametag_item")
      .withVertexShader("core/rendertype_item_entity_translucent_cull")
      .withFragmentShader("core/rendertype_item_entity_translucent_cull")
      .withSampler("Sampler0")
      .withSampler("Sampler2")
      .withBlend(BlendFunction.TRANSLUCENT)
      .withCull(false)
      .withVertexFormat(VertexFormats.POSITION_COLOR_TEXTURE_OVERLAY_LIGHT_NORMAL, DrawMode.QUADS)
      .withDepthBias(1.0F, -500000.0F)
      .build();
   public static final RenderPipeline m$$Yyd1FNgDvM5mI70OA1IMwFFRmIAyKcBJbjYRfeaIBsg9wn9CvKtr8rM7RSoHnWL15UiIhjr1swpEE53Ti78CxHZSFX7nakrco = RenderPipeline.builder(
         new Snippet[]{RenderPipelines.ENTITY_SNIPPET}
      )
      .withLocation("pipeline/mio_nametag_item_entity")
      .withShaderDefine("ALPHA_CUTOUT", 0.1F)
      .withSampler("Sampler1")
      .withBlend(BlendFunction.TRANSLUCENT)
      .withCull(false)
      .withDepthBias(1.0F, -500000.0F)
      .build();
   public static final RenderPipeline m$$xtjUWvFc8SN9HTLVubBYR1OQDTdBVrpzvD8EBQvdQgsD47PCa6TaL3xJG1S2o6w7LwfzfNtMfkKh1pL15BJ33Rp4KaWlsLu3a = RenderPipeline.builder(
         new Snippet[]{RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET, RenderPipelines.FOG_SNIPPET, RenderPipelines.GLOBALS_SNIPPET}
      )
      .withLocation("pipeline/mio_nametag_item_glint")
      .withVertexShader("core/glint")
      .withFragmentShader("core/glint")
      .withSampler("Sampler0")
      .withDepthWrite(false)
      .withCull(false)
      .withDepthTestFunction(DepthTestFunction.EQUAL_DEPTH_TEST)
      .withBlend(BlendFunction.GLINT)
      .withVertexFormat(VertexFormats.POSITION_TEXTURE, DrawMode.QUADS)
      .withDepthBias(1.0F, -500000.0F)
      .build();
   public static final RenderPipeline m$$8FvRdaEkUA8SOtkPTwajL7omp7JFVoJ1vXqt9231MsmEkBQp94eK8jqKbFQnhr1tuaAtNoRVwlwoPlb3GTzArWbchAzcTFNXP = RenderPipeline.builder(
         new Snippet[0]
      )
      .withLocation("pipeline/mio_ambience")
      .withVertexShader("core/screenquad")
      .withFragmentShader("core/mio_lightmap")
      .withUniform("LightmapInfo", UniformType.UNIFORM_BUFFER)
      .withVertexFormat(VertexFormats.POSITION, DrawMode.QUADS)
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .build();
   public static final RenderPipeline m$$dsEpNudnCQWVJhhfmk8bcR1Sn5d9M51GKPH5lTpn2zEevs6VwKmRtZXsW0SvI6qRRad5ghUMmBDIvr9r1HvcUlD5GQaJ5T0zw = RenderPipeline.builder(
         new Snippet[0]
      )
      .withLocation("pipeline/mio_occlusion")
      .withVertexShader("core/screenquad")
      .withFragmentShader("core/mio_occlusion")
      .withUniform("LightmapInfo", UniformType.UNIFORM_BUFFER)
      .withVertexFormat(VertexFormats.POSITION, DrawMode.QUADS)
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .build();
   private static int protectionSeed;

   public static boolean isGlint(RenderPipeline var0) {
      return var0 == RenderPipelines.GLINT
         || var0 == m$$axEqb1l3H6Mbp00cjWFcSgv8LEewz57iGHjk6qYUZnS0qAh4StxIxkz7n1DyqZ6MytOW5aOiCB0MQmbln1x0QVyVoDynpxLc0
         || var0 == m$$xtjUWvFc8SN9HTLVubBYR1OQDTdBVrpzvD8EBQvdQgsD47PCa6TaL3xJG1S2o6w7LwfzfNtMfkKh1pL15BJ33Rp4KaWlsLu3a;
   }

   public static RenderPipeline getNametagItem(RenderPipeline var0) {
      if (var0 == RenderPipelines.RENDERTYPE_ITEM_ENTITY_TRANSLUCENT_CULL) {
         return m$$ZeuORDzxL4yWVJe6QecGwVyVEVi876l8MoKq6lGhyCERytkIzhLMhKBErBj5MilTXpcRZ8ZdyB2y7o4nEYvGcHlSJs38MNhVj;
      } else if (var0 == RenderPipelines.GLINT) {
         return m$$xtjUWvFc8SN9HTLVubBYR1OQDTdBVrpzvD8EBQvdQgsD47PCa6TaL3xJG1S2o6w7LwfzfNtMfkKh1pL15BJ33Rp4KaWlsLu3a;
      } else {
         return var0 != RenderPipelines.ENTITY_SOLID
               && var0 != RenderPipelines.ENTITY_CUTOUT
               && var0 != RenderPipelines.ENTITY_CUTOUT_NO_CULL
               && var0 != RenderPipelines.ENTITY_CUTOUT_NO_CULL_Z_OFFSET
               && var0 != RenderPipelines.ENTITY_SMOOTH_CUTOUT
               && var0 != RenderPipelines.ENTITY_TRANSLUCENT
            ? null
            : m$$Yyd1FNgDvM5mI70OA1IMwFFRmIAyKcBJbjYRfeaIBsg9wn9CvKtr8rM7RSoHnWL15UiIhjr1swpEE53Ti78CxHZSFX7nakrco;
      }
   }
}
