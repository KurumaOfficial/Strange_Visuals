package me.mioclient;

import net.minecraft.network.packet.s2c.play.EntityVelocityUpdateS2CPacket;
import net.minecraft.util.math.Vec3d;

public final class MioType0714 extends MioType0065 {
   private final int m$$i77oIuws8ImmtSxKApRymxgXSWLjZ7q9iUp1CmpO1bKUrqmPFcIwWKCkhSk8YISRxyrFwkZpMN9KmhmK6fAe8Ahk3NeOhxaO5;
   private float m$$0pdDd5BWonYIB8L8PLsOUjPf3R7XmGt3tPj8FzJGpYOFoJ9k26VHamkcHlwbgct3ZDqUHuVv1qItZQrucC971JEAA3TmMxHpN;
   private float m$$NMbldumWoPuM41N8NpoelvXyYwNQYklTDpWZ65bmRCLvtJy5b2KHukgifloutbRYOkiRWs2FJdekLcxtSSmfe1RkVieAmRn6z;
   private float m$$yOeOdfCuf2QhWoQQD3IWt6zmryJ8bjz2nceharwqNVwHe9MJQBjBYAESCMsu0ie4p0YmTq5d1gYSCgMw8ruTIHKlrCySYHbIo;
   private boolean m$$MfOzLYz0JVua4xqyuh5eoWRhe2CkVOvk1fFNHZp45NfBT6oBp2GSenqhdfvbxenDvqeffRlSn7I8rPdqqifPig4WSJ8F4vmwX;
   private static int protectionSeed;

   public MioType0714(EntityVelocityUpdateS2CPacket var1) {
      this.m$$i77oIuws8ImmtSxKApRymxgXSWLjZ7q9iUp1CmpO1bKUrqmPFcIwWKCkhSk8YISRxyrFwkZpMN9KmhmK6fAe8Ahk3NeOhxaO5 = var1.getEntityId();
      this.m$$0pdDd5BWonYIB8L8PLsOUjPf3R7XmGt3tPj8FzJGpYOFoJ9k26VHamkcHlwbgct3ZDqUHuVv1qItZQrucC971JEAA3TmMxHpN = (float)var1.getVelocity().getX();
      this.m$$NMbldumWoPuM41N8NpoelvXyYwNQYklTDpWZ65bmRCLvtJy5b2KHukgifloutbRYOkiRWs2FJdekLcxtSSmfe1RkVieAmRn6z = (float)var1.getVelocity().getY();
      this.m$$yOeOdfCuf2QhWoQQD3IWt6zmryJ8bjz2nceharwqNVwHe9MJQBjBYAESCMsu0ie4p0YmTq5d1gYSCgMw8ruTIHKlrCySYHbIo = (float)var1.getVelocity().getZ();
   }

   public MioType0714(int var1, float var2, float var3, float var4) {
      this.m$$i77oIuws8ImmtSxKApRymxgXSWLjZ7q9iUp1CmpO1bKUrqmPFcIwWKCkhSk8YISRxyrFwkZpMN9KmhmK6fAe8Ahk3NeOhxaO5 = var1;
      this.m$$0pdDd5BWonYIB8L8PLsOUjPf3R7XmGt3tPj8FzJGpYOFoJ9k26VHamkcHlwbgct3ZDqUHuVv1qItZQrucC971JEAA3TmMxHpN = var2;
      this.m$$NMbldumWoPuM41N8NpoelvXyYwNQYklTDpWZ65bmRCLvtJy5b2KHukgifloutbRYOkiRWs2FJdekLcxtSSmfe1RkVieAmRn6z = var3;
      this.m$$yOeOdfCuf2QhWoQQD3IWt6zmryJ8bjz2nceharwqNVwHe9MJQBjBYAESCMsu0ie4p0YmTq5d1gYSCgMw8ruTIHKlrCySYHbIo = var4;
   }

   public int m$$sFaMRYlKkZGspr5VX3QmLJ1iLXkFRgmIEonMRN5Vqm1AxlXbXjxUV34sni1eCQ9XE2tZXxRYNtgVhQoxxkP6DuhHlWZoLACtt() {
      return this.m$$i77oIuws8ImmtSxKApRymxgXSWLjZ7q9iUp1CmpO1bKUrqmPFcIwWKCkhSk8YISRxyrFwkZpMN9KmhmK6fAe8Ahk3NeOhxaO5;
   }

   public float m$$VhArybzXdGbkbCPw5ovYOffxN9FjxacetTbzY60lJ196buUqip1LOwiGKgysvsrHCh34WVtPKdMiyUfHA2lbYKxBveam5SXkd() {
      return this.m$$0pdDd5BWonYIB8L8PLsOUjPf3R7XmGt3tPj8FzJGpYOFoJ9k26VHamkcHlwbgct3ZDqUHuVv1qItZQrucC971JEAA3TmMxHpN;
   }

   public float m$$ZcXTJYHdhjvUs1n1dze7japPn9vehYu3f8luOhvx5uWCIJESktDK54bwP6yoRDjl8r12n0TtZlXmC86gy1rKYn12k6rZTJXbK() {
      return this.m$$NMbldumWoPuM41N8NpoelvXyYwNQYklTDpWZ65bmRCLvtJy5b2KHukgifloutbRYOkiRWs2FJdekLcxtSSmfe1RkVieAmRn6z;
   }

   public float m$$NGGmna3CKAYK01VoKfuZCuHrcytpVIyFv71TsLIVBU4iLqd5CiZYzaxm07uWpsLfvSlYEZHExQKD1xXKfIlbdi7MWh9ZUmFcW() {
      return this.m$$yOeOdfCuf2QhWoQQD3IWt6zmryJ8bjz2nceharwqNVwHe9MJQBjBYAESCMsu0ie4p0YmTq5d1gYSCgMw8ruTIHKlrCySYHbIo;
   }

   public void m$$wse7CHyQfkqi4pJVn1DQZnlc7asXhxvJH8K0GHtRFZcwdktfUACQQosUB68OCfSPHsyENMroOhnBkeSaGEG2RyOEyzhaFhafb(float var1) {
      this.m$$0pdDd5BWonYIB8L8PLsOUjPf3R7XmGt3tPj8FzJGpYOFoJ9k26VHamkcHlwbgct3ZDqUHuVv1qItZQrucC971JEAA3TmMxHpN = var1;
      this.m$$MfOzLYz0JVua4xqyuh5eoWRhe2CkVOvk1fFNHZp45NfBT6oBp2GSenqhdfvbxenDvqeffRlSn7I8rPdqqifPig4WSJ8F4vmwX = true;
   }

   public void m$$zAvTj10yGsBx4fkSSTSvlspSHfukzFsLKh1usse5vbaFwNkGkLi9RCWToTOsGhuB8wPwGI1aVg2uTLXvnqdr8J0bYy488GBqZ(float var1) {
      this.m$$NMbldumWoPuM41N8NpoelvXyYwNQYklTDpWZ65bmRCLvtJy5b2KHukgifloutbRYOkiRWs2FJdekLcxtSSmfe1RkVieAmRn6z = var1;
      this.m$$MfOzLYz0JVua4xqyuh5eoWRhe2CkVOvk1fFNHZp45NfBT6oBp2GSenqhdfvbxenDvqeffRlSn7I8rPdqqifPig4WSJ8F4vmwX = true;
   }

   public void m$$at9566VMQjxptDHYYBk1e1hM3W9LzJ3OqTnqvb6PjyhMy6cJCknqHmfHJGLq7Ubn6NoxxWFPl2huKvmesyXkuMyyfGZjsUcDZ(float var1) {
      this.m$$yOeOdfCuf2QhWoQQD3IWt6zmryJ8bjz2nceharwqNVwHe9MJQBjBYAESCMsu0ie4p0YmTq5d1gYSCgMw8ruTIHKlrCySYHbIo = var1;
      this.m$$MfOzLYz0JVua4xqyuh5eoWRhe2CkVOvk1fFNHZp45NfBT6oBp2GSenqhdfvbxenDvqeffRlSn7I8rPdqqifPig4WSJ8F4vmwX = true;
   }

   public void setVelocity(Vec3d var1) {
      this.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
         (float)var1.getX(), (float)var1.getY(), (float)var1.getZ()
      );
   }

   public void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(float var1, float var2, float var3) {
      this.m$$wse7CHyQfkqi4pJVn1DQZnlc7asXhxvJH8K0GHtRFZcwdktfUACQQosUB68OCfSPHsyENMroOhnBkeSaGEG2RyOEyzhaFhafb(var1);
      this.m$$zAvTj10yGsBx4fkSSTSvlspSHfukzFsLKh1usse5vbaFwNkGkLi9RCWToTOsGhuB8wPwGI1aVg2uTLXvnqdr8J0bYy488GBqZ(var2);
      this.m$$at9566VMQjxptDHYYBk1e1hM3W9LzJ3OqTnqvb6PjyhMy6cJCknqHmfHJGLq7Ubn6NoxxWFPl2huKvmesyXkuMyyfGZjsUcDZ(var3);
   }

   public Vec3d m$$wBoq2bngAlUTUnmuV5RgEbx4jnENPNno93bGmlavqe4wM8X8eKiOxB5hxUB0aW9D5o4D7JV8aNDJLzEpXFJpvReHi9fb3WhW4() {
      return new Vec3d(
         this.m$$0pdDd5BWonYIB8L8PLsOUjPf3R7XmGt3tPj8FzJGpYOFoJ9k26VHamkcHlwbgct3ZDqUHuVv1qItZQrucC971JEAA3TmMxHpN,
         this.m$$NMbldumWoPuM41N8NpoelvXyYwNQYklTDpWZ65bmRCLvtJy5b2KHukgifloutbRYOkiRWs2FJdekLcxtSSmfe1RkVieAmRn6z,
         this.m$$yOeOdfCuf2QhWoQQD3IWt6zmryJ8bjz2nceharwqNVwHe9MJQBjBYAESCMsu0ie4p0YmTq5d1gYSCgMw8ruTIHKlrCySYHbIo
      );
   }

   public boolean m$$ZjKXIAzzSO2YFsEbHep8hngfRqEXE4ReL77YfWlqJyLUb1IT98GcgOb7cU76m2LspQs4dJm5wkSwDV1jVSYAgosR8oPWHj79d() {
      return this.m$$MfOzLYz0JVua4xqyuh5eoWRhe2CkVOvk1fFNHZp45NfBT6oBp2GSenqhdfvbxenDvqeffRlSn7I8rPdqqifPig4WSJ8F4vmwX;
   }
}
