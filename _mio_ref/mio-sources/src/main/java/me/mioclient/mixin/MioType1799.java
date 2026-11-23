package me.mioclient.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.brigadier.ParseResults;
import com.mojang.brigadier.context.ParsedCommandNode;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.tree.CommandNode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import me.mioclient.BetterChatModule;
import me.mioclient.FontsModule;
import me.mioclient.HUDModule;
import me.mioclient.MioContract0492;
import me.mioclient.MioType0676;
import me.mioclient.MioType0771;
import me.mioclient.MioType1427;
import me.mioclient.MioType1681;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.ChatHudLine.Visible;
import net.minecraft.client.gui.screen.ChatInputSuggestor;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ChatScreen.class)
public abstract class MioType1799 extends Screen {
   private static FontsModule m$$F68yEmI5oj2NVDut3ckzNFVHGwzVSXWeJwYZyne9FOZSHMhmwkzha3jfaHbYSJjPkdoVwR0rK6ORBVWzjGbLZPzzaqcP3MajZ;
   private static BetterChatModule m$$c77vv6Wui3YTTLMJiqBU4ga0uYHL75rRL1cP0G6A6ruHRBvHdQ5HA8RKSQPOYFzoJA39v7ZjMiyUjCac3Ja5SwN8gW3kTRzjQ;
   private static HUDModule m$$W8W5e6hCAU0yWkdI7CF2e5Gr7af2TseUEBcQfTiHnYRDigl0soSD9iVImZh6HCxZKLnO6pmmAb5wJgjiu772ODfDSNAM1o9XA;
   @Shadow
   protected TextFieldWidget chatField;
   @Shadow
   ChatInputSuggestor chatInputSuggestor;
   private static int protectionSeed;

   @Shadow
   protected abstract boolean shouldInsert();

   protected MioType1799(Text var1) {
      super(var1);
   }

   @Inject(method = "init", at = @At("HEAD"))
   private void m$$ss7s6SFl8lHu1FriRdsdoCPiA73UdI86VQbi265snFGby7JGp6tTJfTeehckXlAxGROQrQQ8t5Fo8Jlv6Rp84QgVsPL1j8kYB(CallbackInfo var1) {
      if ((Boolean)((BetterChatModule)NativeBridge.module(BetterChatModule.class))
            .m$$RCQRTY5jbs8SK6OBeqe4vnEE6k9wXYmnadnquE9Rq2wcig6pdAkg1jcbWId6dDv010bYIUfO80E4UZC2x8pgCQt0X207C9n4s
            .getValue()
         && ((BetterChatModule)NativeBridge.module(BetterChatModule.class))
            .m$$PBRbSptTefBn1baiuBa9gD86kQ2fWonvDLtY3BQtwIRLn4lCjinECFsWdCYYxWGFNLRoj0it8xRQ7gkV9ux4D3aJJaawsS6UO(
               (~((52496 ^ protectionSeed & 65535) & 65535) + 1 & 65535) << 16 | (35895 ^ protectionSeed >>> 16 & 65535) & 65535
            )) {
         for (Visible var3 : MinecraftClient.getInstance().inGameHud.getChatHud().visibleMessages) {
            ((MioContract0492)(java.lang.Object)(var3))
               .getProgress()
               .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(false, -1243828148 ^ protectionSeed);
            ((MioContract0492)(java.lang.Object)(var3)).mio$setAddTime(System.currentTimeMillis());
         }
      }
   }

   @WrapWithCondition(method = "render", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/DrawContext;fill(IIIII)V"))
   private boolean m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      DrawContext var1, int var2, int var3, int var4, int var5, int var6
   ) {
      return false;
   }

   @WrapWithCondition(
      method = "render",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screen/Screen;render(Lnet/minecraft/client/gui/DrawContext;IIF)V")
   )
   private boolean m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      Screen var1, DrawContext var2, int var3, int var4, float var5
   ) {
      return ((HUDModule)NativeBridge.module(HUDModule.class))
               .m$$seykG4dGcf9PuyAn5WzBbBx8hPRuxQzYRomh5xCo8mO7z1eBAmYWSXjZ9FIy2D1cRj7Be7kn8gXrZWnepAh7ZxFfafDQXO6xq(
                  -886556865 - (protectionSeed & 65535) + (protectionSeed >>> 16 & 65535) ^ protectionSeed
               )
            / 12.0F
         > MioType0676.m$$75lODMOptS82iWOKuKRtOWf1AgNCwW3fYanUFCal8LBSx533nGcx8EuzFxHPsaQ2HOW1rklkhv4V1mv218SciwCcix23KzPar;
   }

   @Inject(
      method = "render",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screen/ChatInputSuggestor;render(Lnet/minecraft/client/gui/DrawContext;II)V",
         shift = Shift.BEFORE
      )
   )
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      DrawContext var1, int var2, int var3, float var4, CallbackInfo var5
   ) {
      if (this.chatField
         .getText()
         .startsWith(
            MioType1681.m$$PozEFBiGKqTESvkodqjWWaDSjVcStkgq0OQ6ZpIio2RNoxx9bqJGmjaDmHNVslBwyoWOZCgzinLb50ygfG4sLdRvwn8I1zKHz(
               150473798 ^ protectionSeed << 2 ^ protectionSeed >>> 1 ^ protectionSeed << 1
            )
         )) {
         MioContract1901 var6 = (MioContract1901)((MioContract1977)this.chatInputSuggestor).getWindow();
         CompletableFuture var7 = ((MioContract1977)this.chatInputSuggestor).getSuggestion();
         if (var7 != null
            && var7.isDone()
            && this.chatField
               .getText()
               .startsWith(
                  MioType1681.m$$PozEFBiGKqTESvkodqjWWaDSjVcStkgq0OQ6ZpIio2RNoxx9bqJGmjaDmHNVslBwyoWOZCgzinLb50ygfG4sLdRvwn8I1zKHz(
                     ((int)(84142L - (protectionSeed & 65535)) & 65535) << 16 | (int)((protectionSeed >>> 16 & 65535) - 42658L) & 65535
                  )
               )) {
            String var8 = "";
            Suggestions var9 = (Suggestions)var7.join();
            ParseResults var10 = ((MioContract1977)this.chatInputSuggestor).getParse();
            List var11 = Collections.emptyList();
            if (var10 != null && this.chatField.getCursor() == this.chatField.getText().length()) {
               List var12 = var10.getContext().getNodes();
               if (!var10.getContext().getNodes().isEmpty()) {
                  var11 = this.m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
                     ((ParsedCommandNode)var12.getLast()).getNode().getChildren()
                  );
               }
            }

            if (var6 != null && !var9.getList().isEmpty()) {
               String var14 = var9.getList().get(var6.getSelection()).apply(var6.getTypedText());
               var8 = var8 + (var14.startsWith(this.chatField.getText()) ? var14.substring(this.chatField.getText().length()) : "");
            }

            if (this.chatField.getCursor() > 0
                  && this.chatField.getText().charAt(this.chatField.getCursor() - 1)
                     != (
                        ((int)(85988L - (protectionSeed >>> 16 & 65535) - (protectionSeed & 65535)) & 65535) << 16
                           | (int)(1574L - (protectionSeed >>> 16 & 65535) + (protectionSeed & 65535)) & 65535
                     )
               || !var8.isEmpty()) {
               var8 = var8 + " ";
            }

            if (var10 != null
               && var10.getReader().canRead()
               && (
                  var10.getReader().peek()
                        != (
                           ((int)(85988L - (protectionSeed >>> 16 & 65535) - (protectionSeed & 65535)) & 65535) << 16
                              | (int)(1574L - (protectionSeed >>> 16 & 65535) + (protectionSeed & 65535)) & 65535
                        )
                     || var6 != null
               )
               && !var11.isEmpty()) {
               var11.removeFirst();
            }

            var8 = var8 + String.join(" ", var11);
            this.chatField.setSuggestion(var8);
         }
      }
   }

   @ModifyExpressionValue(
      method = "mouseClicked",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/font/DrawnTextConsumer$ClickHandler;getStyle()Lnet/minecraft/text/Style;")
   )
   private Style m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      Style var1, @Local(argsOnly = true) Click var2
   ) {
      if (((FontsModule)NativeBridge.module(FontsModule.class)).isToggled()
         && (Boolean)((FontsModule)NativeBridge.module(FontsModule.class))
            .m$$CQoDutVF8L7y5IwdPddrKeRezP3tBFu6H0NOEp0SlHZcBzS7fC78SgWQRAhkMYzPlI1Jkm4yxrg5Vp3SGJ1qr8sjnnh2ZpG1r
            .getValue()) {
         int var3 = this.client.getWindow().getScaledHeight();
         MioType0771.MioType0773 var4 = new MioType0771.MioType0773(var2.x(), var2.y(), this.shouldInsert());
         this.client.inGameHud.getChatHud().render(var4, var3, this.client.inGameHud.getTicks(), true);
         return var4.m$$K8HzPqdZotaG9ppRrmqqtiYqkZN7DpjmlQtnvxrkvauNHcbWzCGi7MlQfDiQCfO2AovRvQdbRecW5ynyG0fzscdkRGcRR7vQi();
      } else {
         return var1;
      }
   }

   public void onFilesDropped(List var1) {
      MioType1427.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(this, var1);
   }

   @Unique
   private List m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(Collection var1) {
      ArrayList var2 = new ArrayList();

      while (true) {
         CommandNode var3 = null;
         int var4 = 0;
         StringBuilder var5 = new StringBuilder("<");

         for (CommandNode var7 : ((java.util.Collection<com.mojang.brigadier.tree.CommandNode>) (java.util.Collection) (var1))) {
            var4++;
            var5.append(var7.getName());
            if (var4 != var1.size()) {
               var5.append(", ");
            } else {
               var3 = var7;
            }
         }

         var5.append(">");
         if (!var1.isEmpty()) {
            var2.add(var5.toString());
         }

         if (var1.size() != 1 || var3 == null) {
            return var2;
         }

         var1 = var3.getChildren();
      }
   }
}
