package me.mioclient.mixin;

import me.mioclient.BetterChatModule;
import me.mioclient.MioContract0492;
import me.mioclient.MioType1557;
import net.minecraft.client.gui.hud.MessageIndicator;
import net.minecraft.client.gui.hud.ChatHudLine.Visible;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.text.OrderedText;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Visible.class)
public class MioType1972 implements MioContract0492 {
   @Unique
   private MioType1557 progress = null;
   @Unique
   private MessageSignatureData signature;
   @Mutable
   @Final
   @Shadow
   private OrderedText content;
   @Unique
   private long m$$OVOprl7oGrLhcI1pSL5iK9T09NDl6eLKjwikhWevLuKyuTJhQOlaAa7LQqxdi2RkEQlk3X7ruV9xtPamgaZfJtEYlYt6W85du;
   private static int protectionSeed;

   @Inject(method = "<init>", at = @At("RETURN"))
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      int var1, OrderedText var2, MessageIndicator var3, boolean var4, CallbackInfo var5
   ) {
      this.getProgress()
         .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(
            false, ((int)(61495L - (protectionSeed & 65535)) & 65535) << 16 | (int)((protectionSeed >>> 16 & 65535) - 22959L) & 65535
         );
      this.m$$OVOprl7oGrLhcI1pSL5iK9T09NDl6eLKjwikhWevLuKyuTJhQOlaAa7LQqxdi2RkEQlk3X7ruV9xtPamgaZfJtEYlYt6W85du = System.currentTimeMillis();
   }

   @Override
   public MessageSignatureData getSignature() {
      return this.signature;
   }

   @Override
   public void setSignature(MessageSignatureData var1) {
      this.signature = var1;
   }

   @Override
   public OrderedText getContent() {
      return this.content;
   }

   @Override
   public void setContent(OrderedText var1) {
      this.content = var1;
   }

   @Override
   public MioType1557 getProgress() {
      if (this.progress == null) {
         this.progress = new MioType1557(
            () -> (Float)BetterChatModule.m$$WuDospNfxGJfkxfKsKMQgu7o9oU0NnSmoy4lEc9idqRozzRYh27eRiezJxpHpMLS045WzFRCQSzTMaGvQ3ikq5UxL1chNLdEO(
                     (34845 ^ protectionSeed >>> 16 & 65535) << 16 | 49217 - (protectionSeed & 65535) & 65535
                  )
                  .m$$Ph5xWzjmh92QnRoyAl5FjnRypmdT8FBTjDtn6QjwGkOGu36wz8YkpkVPePOAQa1mI6AMwLESWEatt3D1K5jGdv4qizE9aYLMn
                  .getValue()
               * 2.0F,
            true
         );
      }

      return this.progress;
   }

   @Override
   public long mio$getAddTime() {
      return this.m$$OVOprl7oGrLhcI1pSL5iK9T09NDl6eLKjwikhWevLuKyuTJhQOlaAa7LQqxdi2RkEQlk3X7ruV9xtPamgaZfJtEYlYt6W85du;
   }

   @Override
   public void mio$setAddTime(long var1) {
      this.m$$OVOprl7oGrLhcI1pSL5iK9T09NDl6eLKjwikhWevLuKyuTJhQOlaAa7LQqxdi2RkEQlk3X7ruV9xtPamgaZfJtEYlYt6W85du = var1;
   }
}
