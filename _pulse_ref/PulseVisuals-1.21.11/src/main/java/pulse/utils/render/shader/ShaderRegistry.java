package pulse.utils.render.shader;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public final class ShaderRegistry {
   private static final ShaderManager a = new ShaderManager();

   public static ShaderManager a() {
      return a;
   }

   public static void b() {
      a.a(
         "player_ping_ring",
         ShaderProgramBuilder.a()
            .a("vertex/passthrough.vsh", ShaderProgramBuilder.ShaderType.a)
            .a("fragment/player_ping_ring.fsh", ShaderProgramBuilder.ShaderType.b)
            .b()
            .c()
      );
      a.a(
         "emote_wheel",
         ShaderProgramBuilder.a()
            .a("vertex/passthrough.vsh", ShaderProgramBuilder.ShaderType.a)
            .a("fragment/emote_wheel.fsh", ShaderProgramBuilder.ShaderType.b)
            .b()
            .c()
      );
      a.a(
         "hue_bar",
         ShaderProgramBuilder.a()
            .a("vertex/passthrough.vsh", ShaderProgramBuilder.ShaderType.a)
            .a("fragment/hue_bar.fsh", ShaderProgramBuilder.ShaderType.b)
            .b()
            .c()
      );
      a.a(
         "drop_shadow",
         ShaderProgramBuilder.a()
            .a("vertex/passthrough.vsh", ShaderProgramBuilder.ShaderType.a)
            .a("fragment/drop_shadow.fsh", ShaderProgramBuilder.ShaderType.b)
            .b()
            .c()
      );
      a.a(
         "gradient",
         ShaderProgramBuilder.a()
            .a("vertex/passthrough.vsh", ShaderProgramBuilder.ShaderType.a)
            .a("fragment/gradient.fsh", ShaderProgramBuilder.ShaderType.b)
            .b()
            .c()
      );
      a.a(
         "color_picker",
         ShaderProgramBuilder.a()
            .a("vertex/passthrough.vsh", ShaderProgramBuilder.ShaderType.a)
            .a("fragment/color_picker.fsh", ShaderProgramBuilder.ShaderType.b)
            .b()
            .c()
      );
      a.a(
         "round_rect",
         ShaderProgramBuilder.a()
            .a("vertex/passthrough.vsh", ShaderProgramBuilder.ShaderType.a)
            .a("fragment/round_rect.fsh", ShaderProgramBuilder.ShaderType.b)
            .b()
            .c()
      );
      a.a(
         "round_rect_outline",
         ShaderProgramBuilder.a()
            .a("vertex/passthrough.vsh", ShaderProgramBuilder.ShaderType.a)
            .a("fragment/round_rect_outline.fsh", ShaderProgramBuilder.ShaderType.b)
            .b()
            .c()
      );
      a.a(
         "round_texture",
         ShaderProgramBuilder.a()
            .a("vertex/passthrough.vsh", ShaderProgramBuilder.ShaderType.a)
            .a("fragment/round_texture.fsh", ShaderProgramBuilder.ShaderType.b)
            .b()
            .c()
      );
      a.a(
         "rect_glow",
         ShaderProgramBuilder.a()
            .a("vertex/passthrough.vsh", ShaderProgramBuilder.ShaderType.a)
            .a("fragment/rect_glow.fsh", ShaderProgramBuilder.ShaderType.b)
            .b()
            .c()
      );
      a.a(
         "block_nebula",
         ShaderProgramBuilder.a()
            .a("vertex/passthrough.vsh", ShaderProgramBuilder.ShaderType.a)
            .a("fragment/block_nebula.fsh", ShaderProgramBuilder.ShaderType.b)
            .b()
            .c()
      );
      a.a(
         "block_starfield",
         ShaderProgramBuilder.a()
            .a("vertex/passthrough.vsh", ShaderProgramBuilder.ShaderType.a)
            .a("fragment/block_starfield.fsh", ShaderProgramBuilder.ShaderType.b)
            .b()
            .c()
      );
      a.a(
         "block_cobweb",
         ShaderProgramBuilder.a()
            .a("vertex/passthrough.vsh", ShaderProgramBuilder.ShaderType.a)
            .a("fragment/block_cobweb.fsh", ShaderProgramBuilder.ShaderType.b)
            .b()
            .c()
      );
      a.a(
         "block_plasma",
         ShaderProgramBuilder.a()
            .a("vertex/passthrough.vsh", ShaderProgramBuilder.ShaderType.a)
            .a("fragment/block_plasma.fsh", ShaderProgramBuilder.ShaderType.b)
            .b()
            .c()
      );
      a.a(
         "kill_impact",
         ShaderProgramBuilder.a()
            .a("vertex/passthrough.vsh", ShaderProgramBuilder.ShaderType.a)
            .a("fragment/kill_impact.fsh", ShaderProgramBuilder.ShaderType.b)
            .b()
            .c()
      );
      a.a(
         "kill_lightning",
         ShaderProgramBuilder.a()
            .a("vertex/passthrough.vsh", ShaderProgramBuilder.ShaderType.a)
            .a("fragment/kill_lightning.fsh", ShaderProgramBuilder.ShaderType.b)
            .b()
            .c()
      );
      a.a(
         "kill_vortex",
         ShaderProgramBuilder.a()
            .a("vertex/passthrough.vsh", ShaderProgramBuilder.ShaderType.a)
            .a("fragment/kill_vortex.fsh", ShaderProgramBuilder.ShaderType.b)
            .b()
            .c()
      );
      a.a(
         "kill_shockwave",
         ShaderProgramBuilder.a()
            .a("vertex/passthrough.vsh", ShaderProgramBuilder.ShaderType.a)
            .a("fragment/kill_shockwave.fsh", ShaderProgramBuilder.ShaderType.b)
            .b()
            .c()
      );
      a.a(
         "kill_inferno",
         ShaderProgramBuilder.a()
            .a("vertex/passthrough.vsh", ShaderProgramBuilder.ShaderType.a)
            .a("fragment/kill_inferno.fsh", ShaderProgramBuilder.ShaderType.b)
            .b()
            .c()
      );
      a.a(
         "kill_spirit",
         ShaderProgramBuilder.a()
            .a("vertex/passthrough.vsh", ShaderProgramBuilder.ShaderType.a)
            .a("fragment/kill_spirit.fsh", ShaderProgramBuilder.ShaderType.b)
            .b()
            .c()
      );
      a.a(
         "hand_shader",
         ShaderProgramBuilder.a()
            .a("vertex/passthrough.vsh", ShaderProgramBuilder.ShaderType.a)
            .a("fragment/hand_shader.fsh", ShaderProgramBuilder.ShaderType.b)
            .b()
            .c()
      );
      a.a(
         "hand_trail_accumulate",
         ShaderProgramBuilder.a()
            .a("vertex/passthrough.vsh", ShaderProgramBuilder.ShaderType.a)
            .a("fragment/hand_trail_accumulate.fsh", ShaderProgramBuilder.ShaderType.b)
            .b()
            .c()
      );
      a.a(
         "hand_trail",
         ShaderProgramBuilder.a()
            .a("vertex/passthrough.vsh", ShaderProgramBuilder.ShaderType.a)
            .a("fragment/hand_trail.fsh", ShaderProgramBuilder.ShaderType.b)
            .b()
            .c()
      );
   }
}
