package me.mioclient;

import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.util.function.BiConsumer;
import net.minecraft.client.render.VertexFormats;

public enum MioEnum1618 {
   DEFAULT,
   FRIEND,
   ENEMY;

   private final MioType0138 m$$XTTyTdJxBfyGZ62LqiW3z2SzJusl0t3c9aAK5sCFiZAIRger0az05AML7ym3Bo3hNsOtyUQD4yNztIfeHE9NwdAProGvw1ilG = MioType0138.m$$nvMAzHrDijcjtOftd020NQs0DiYXIc4d2i2DKPvMULn28m9oQCNqKh8rk2agcfrTpdW8MLLZmsNcfXpSnPjswOUEyribPz6dn()
      .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE);

   public MioType0138 m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S() {
      return this.m$$XTTyTdJxBfyGZ62LqiW3z2SzJusl0t3c9aAK5sCFiZAIRger0az05AML7ym3Bo3hNsOtyUQD4yNztIfeHE9NwdAProGvw1ilG;
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(BiConsumer var0) {
      for (MioEnum1618 var4 : values()) {
         var0.accept(var4, var4.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S());
      }
   }

   // $VF: synthetic method
   private static MioEnum1618[] m$$00iihy4JrTKRHrUt9QL03HLUtUfCPZlLq0Q6OWW4WgwJuzR27lQFxBO4gwREf7TxIpSogxF3ZPf1c4gYMUcOVPTyj3XSAPoJY() {
      return new MioEnum1618[]{DEFAULT, FRIEND, ENEMY};
   }
}
