package me.mioclient.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.ParseResults;
import com.mojang.brigadier.StringReader;
import java.util.concurrent.CompletableFuture;
import me.mioclient.MioContract1416;
import me.mioclient.MioType1681;
import net.minecraft.client.gui.screen.ChatInputSuggestor;
import net.minecraft.client.gui.screen.ChatInputSuggestor.SuggestionWindow;
import net.minecraft.client.gui.widget.TextFieldWidget;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ChatInputSuggestor.class)
public abstract class MioType1962 implements MioContract1416 {
   @Shadow
   @Final
   TextFieldWidget textField;
   @Shadow
   boolean completingSuggestions;
   @Shadow
   private ParseResults parse;
   @Shadow
   private CompletableFuture pendingSuggestions;
   @Shadow
   private SuggestionWindow window;
   private static int protectionSeed;

   @Shadow
   public abstract void show(boolean var1);

   @Inject(method = "refresh()V", at = @At(value = "INVOKE", target = "Lcom/mojang/brigadier/StringReader;canRead()Z", remap = false), cancellable = true)
   public void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(CallbackInfo var1, @Local StringReader var2) {
      String var3 = MioType1681.m$$PozEFBiGKqTESvkodqjWWaDSjVcStkgq0OQ6ZpIio2RNoxx9bqJGmjaDmHNVslBwyoWOZCgzinLb50ygfG4sLdRvwn8I1zKHz(
         ((-1603266908 ^ protectionSeed << 7) - (protectionSeed & 65535) >>> 11 | (-1603266908 ^ protectionSeed << 7) - (protectionSeed & 65535) << 21)
            ^ protectionSeed >>> 16
      );
      if (var2.canRead(var3.length()) && var2.getString().startsWith(var3, var2.getCursor())) {
         var2.setCursor(var2.getCursor() + var3.length());
         CommandDispatcher var4 = MioType1681.m$$wo75fin3uG4mbkkCYGX40yMRqka0zNgpJUd4RNvqJH1YO45rnHtzek86tmGcxJYxxq8jvFGzFeyg4jo6XTXISkZEPVaNzxjpA;
         if (this.parse == null) {
            this.parse = var4.parse(var2, MioType1681.m$$19oz8Xys7eThxbR7clqzjE7EJEptkAhSTZq8Lm4k5UK4yo6pshqzlE2BVqZRG0mixfKLaku0NgJC4L3eZHD5c1eOUMnORgVtC);
         }

         int var5 = this.textField.getCursor();
         if (var5 >= 1 && (this.window == null || !this.completingSuggestions)) {
            this.pendingSuggestions = var4.getCompletionSuggestions(this.parse, var5);
            this.pendingSuggestions.thenRun(() -> {
               if (this.pendingSuggestions.isDone()) {
                  this.show(false);
               }
            });
         }

         var1.cancel();
      }
   }
}
