package me.mioclient;

import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.minecraft.client.render.OutputTarget;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;

public final class MioType1164 extends Immediate {
   public static final MioType1164 m$$TAtFQpqvd7bhUBsLd8Rvrm4VIARkFa8y8MWVXS77k22yHA7BCtM51UzkJJCyeVN7G7nhH0tUKewkiLsbUm45fPxYR9qebbJqW = new MioType1164();
   private final Object2ObjectOpenHashMap m$$SYQpIgXiifEgPMRGw4c09y8EwDL32PPqsacLg3dGmNEbj9Il4LAQYo21Wzc0peaSWi0wJ2EdZoVyN2V6aoVmu1SZPhkBjQCmI = new Object2ObjectOpenHashMap();
   private static int protectionSeed;

   MioType1164() {
      super(null, null);
   }

   public VertexConsumer getBuffer(RenderLayer var1) {
      return var1.renderSetup.outputTarget == OutputTarget.ITEM_ENTITY_TARGET
         ? MioType0501.m$$Yww6rKfh9QPc1Yltmo5jxVvMvUS0pjHVk3W5oQ4JGyb2oLluU16MEoppvg2hQUZ22VPoz0XTzRiuXVmlZOieyf1D5Wb8NbiMs
         : (VertexConsumer)this.m$$SYQpIgXiifEgPMRGw4c09y8EwDL32PPqsacLg3dGmNEbj9Il4LAQYo21Wzc0peaSWi0wJ2EdZoVyN2V6aoVmu1SZPhkBjQCmI
            .computeIfAbsent(var1, var0 -> new MioType0891());
   }
}
