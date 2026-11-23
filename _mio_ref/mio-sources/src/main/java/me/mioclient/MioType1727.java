package me.mioclient;

import java.util.Optional;
import java.util.function.Supplier;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.BufferAllocator;

public class MioType1727 implements VertexConsumerProvider {
   private final Immediate m$$cqCRJufNmCek2F8R5tgU5DZv7bIzQGsklS7JQG0FomcbIWylIve5oTOce29KfK3CLesDiQ4AJr7LEOawHpKkSrD5OHJEs2vUa = VertexConsumerProvider.immediate(
      new BufferAllocator(1536)
   );
   private int m$$wi7x5L8HattSnstproLtQMSD2Jmxs7ZgBtRadEeDqhMJr0cNspuY7UYFdrOgOEkl2nBpkxFSjZOwmuv8Zemq75tnccZchrprB;
   private boolean m$$MfOzLYz0JVua4xqyuh5eoWRhe2CkVOvk1fFNHZp45NfBT6oBp2GSenqhdfvbxenDvqeffRlSn7I8rPdqqifPig4WSJ8F4vmwX;
   private static int protectionSeed;

   public void m$$pxFxgnAYmefN38FGDiI7JyXOXFHcmZyMTAhrQ62IifAyWMFVnt7xlZUyhpeRLtfplwrFsyfFWv1okdrrXWbFH2jss2GBhM1wN() {
      this.m$$cqCRJufNmCek2F8R5tgU5DZv7bIzQGsklS7JQG0FomcbIWylIve5oTOce29KfK3CLesDiQ4AJr7LEOawHpKkSrD5OHJEs2vUa.draw();
      MioType0169.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         this.m$$cqCRJufNmCek2F8R5tgU5DZv7bIzQGsklS7JQG0FomcbIWylIve5oTOce29KfK3CLesDiQ4AJr7LEOawHpKkSrD5OHJEs2vUa
      );
   }

   public void m$$tn53MVl2LS6AEj4ZxUds7nAxLeC3Hczip1QY3KWoXeJR8J1XMKHCmNhe5thf5ciZpN62XLFKT9xXqUDMltvIlvkQFFOxHYOIq(int var1) {
      this.m$$wi7x5L8HattSnstproLtQMSD2Jmxs7ZgBtRadEeDqhMJr0cNspuY7UYFdrOgOEkl2nBpkxFSjZOwmuv8Zemq75tnccZchrprB = var1;
      this.m$$MfOzLYz0JVua4xqyuh5eoWRhe2CkVOvk1fFNHZp45NfBT6oBp2GSenqhdfvbxenDvqeffRlSn7I8rPdqqifPig4WSJ8F4vmwX = true;
   }

   public int m$$70Nyi9yK71S1NVJWANuszgDCdHblXDcv9hxF3IqjBHPxVd8d1dttexbotTyCqKFW7JHilbl6i5ZE66ufIecHpSMyWfMRapMZW() {
      return this.m$$wi7x5L8HattSnstproLtQMSD2Jmxs7ZgBtRadEeDqhMJr0cNspuY7UYFdrOgOEkl2nBpkxFSjZOwmuv8Zemq75tnccZchrprB;
   }

   public VertexConsumer getBuffer(RenderLayer var1) {
      if (var1.isOutline()) {
         return new MioType1727.MioType1728(
            this, this.m$$cqCRJufNmCek2F8R5tgU5DZv7bIzQGsklS7JQG0FomcbIWylIve5oTOce29KfK3CLesDiQ4AJr7LEOawHpKkSrD5OHJEs2vUa.getBuffer(var1)
         );
      }

      Optional var2 = var1.getAffectedOutline();
      return (VertexConsumer)(var2.isPresent()
         ? new MioType1727.MioType1728(
            this, this.m$$cqCRJufNmCek2F8R5tgU5DZv7bIzQGsklS7JQG0FomcbIWylIve5oTOce29KfK3CLesDiQ4AJr7LEOawHpKkSrD5OHJEs2vUa.getBuffer((RenderLayer)var2.get())
         )
         : MioType0501.m$$Yww6rKfh9QPc1Yltmo5jxVvMvUS0pjHVk3W5oQ4JGyb2oLluU16MEoppvg2hQUZ22VPoz0XTzRiuXVmlZOieyf1D5Wb8NbiMs);
   }

   public boolean m$$ZjKXIAzzSO2YFsEbHep8hngfRqEXE4ReL77YfWlqJyLUb1IT98GcgOb7cU76m2LspQs4dJm5wkSwDV1jVSYAgosR8oPWHj79d() {
      return this.m$$MfOzLYz0JVua4xqyuh5eoWRhe2CkVOvk1fFNHZp45NfBT6oBp2GSenqhdfvbxenDvqeffRlSn7I8rPdqqifPig4WSJ8F4vmwX;
   }

   public void reset() {
      this.m$$MfOzLYz0JVua4xqyuh5eoWRhe2CkVOvk1fFNHZp45NfBT6oBp2GSenqhdfvbxenDvqeffRlSn7I8rPdqqifPig4WSJ8F4vmwX = false;
   }

   private record MioType1728(MioType1727 a, VertexConsumer b) implements VertexConsumer {
      private static int protectionSeed;

      public VertexConsumer vertex(float var1, float var2, float var3) {
         this.b.vertex(var1, var2, var3).color(this.a.m$$70Nyi9yK71S1NVJWANuszgDCdHblXDcv9hxF3IqjBHPxVd8d1dttexbotTyCqKFW7JHilbl6i5ZE66ufIecHpSMyWfMRapMZW());
         return this;
      }

      public VertexConsumer color(int var1, int var2, int var3, int var4) {
         return this;
      }

      public VertexConsumer color(int var1) {
         return this;
      }

      public VertexConsumer texture(float var1, float var2) {
         this.b.texture(var1, var2);
         return this;
      }

      public VertexConsumer overlay(int var1, int var2) {
         return this;
      }

      public VertexConsumer light(int var1, int var2) {
         return this;
      }

      public VertexConsumer normal(float var1, float var2, float var3) {
         return this;
      }

      public VertexConsumer lineWidth(float var1) {
         return this;
      }
   }

   public static class MioType1729 extends Immediate {
      private final Supplier<VertexConsumerProvider> m$$6WAwTLf31r3U9uJOBc38x2bS6Itt4YDCMra1YnYulAgCL7MqPVJeACM56BpqkIHuIPFa1R3xIJLyeLMterxGTTudpRi0vJGAL;
      private static int protectionSeed;

      public MioType1729(Supplier<VertexConsumerProvider> var1) {
         super(null, null);
         this.m$$6WAwTLf31r3U9uJOBc38x2bS6Itt4YDCMra1YnYulAgCL7MqPVJeACM56BpqkIHuIPFa1R3xIJLyeLMterxGTTudpRi0vJGAL = var1;
      }

      public VertexConsumer getBuffer(RenderLayer var1) {
         return this.m$$6WAwTLf31r3U9uJOBc38x2bS6Itt4YDCMra1YnYulAgCL7MqPVJeACM56BpqkIHuIPFa1R3xIJLyeLMterxGTTudpRi0vJGAL.get().getBuffer(var1);
      }

      public void draw() {
      }

      public void draw(RenderLayer var1) {
      }
   }
}
