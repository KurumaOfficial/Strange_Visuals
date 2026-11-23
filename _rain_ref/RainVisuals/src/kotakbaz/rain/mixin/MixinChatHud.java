package kotakbaz.rain.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;

import kotakbaz.rain.module.modules.hud.InterfaceAnimationModule;
import kotakbaz.rain.module.modules.player.ChatHistoryModule;
import kotakbaz.rain.module.modules.player.ChatTranslationModule;
import kotakbaz.rain.module.modules.player.PingInChatModule;
import kotakbaz.rain.module.modules.player.SensitiveTextMasker;
import kotakbaz.rain.module.modules.render.WayPointModule;
import kotakbaz.rain.ui.chat.ChatLineOffset;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.ChatHud;
import net.minecraft.client.gui.hud.ChatHudLine;
import net.minecraft.client.gui.hud.ChatHudLine.Visible;
import net.minecraft.client.gui.hud.MessageIndicator;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.text.Text;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

@Mixin(ChatHud.class)
public class MixinChatHud {
    @Unique private boolean rain$suppressVisibleAnimations;
    @Unique private static final int RAIN_CHAT_BACKGROUND_RIGHT_PADDING = 8;
    @Unique private int rain$currentAnimatedLineOffset;
    @Unique private static final double RAIN_CHAT_MESSAGE_ANIMATION_NANOS = 2.4E8;
    @Final @Shadow private MinecraftClient client;
    @Shadow @Final private List<Visible> visibleMessages;
    @Unique private boolean rain$rewritingAntiFloodMessage;
    @Shadow private int scrolledLines;
    @Unique private final Map<Visible, Long> rain$visibleLineAnimations = new IdentityHashMap<>();
    @Unique private Visible rain$currentAnimatedLine;
    @Unique private Visible rain$visibleHeadBeforeAdd;

    private Text rain$maskText(Text text) {
        if (!SensitiveTextMasker.INSTANCE.shouldMask()) {
            return text;
        }

        String s = SensitiveTextMasker.INSTANCE.maskIfSensitive(text.getString());
        return (Text)
                (s != null && !s.equals(text.getString())
                        ? Text.literal(s).setStyle(text.getStyle())
                        : text);
    }

    @Unique
    private int rain$getVisibleLineOffset(Visible visible) {
        if (this.rain$shouldAnimateChat() && visible != null) {
            Long olong = this.rain$visibleLineAnimations.get(visible);
            if (olong == null) {
                return 0;
            }

            double d0 = Math.min((System.nanoTime() - olong) / 2.4E8, 1.0);
            double d1 = 1.0 - Math.pow(1.0 - d0, 2.0);
            if (d0 >= 1.0) {
                this.rain$visibleLineAnimations.remove(visible);
            }

            double d2 = Math.max(this.rain$getChatScale(), 0.01);
            double d3 = Math.ceil(this.rain$getChatWidth() / d2);
            double d4 = -(d3 + 8.0);
            return (int) Math.round((1.0 - d1) * d4);
        } else {
            return 0;
        }
    }

    @Inject(method = "clear", at = @At("HEAD"))
    private void rain$clearLineAnimations(boolean flag, CallbackInfo callbackinfo) {
        ChatHistoryModule.INSTANCE.onChatCleared();
        this.rain$visibleLineAnimations.clear();
        this.rain$visibleHeadBeforeAdd = null;
        this.rain$currentAnimatedLine = null;
        this.rain$currentAnimatedLineOffset = 0;
        this.rain$suppressVisibleAnimations = false;
    }

    @Unique
    private String rain$getHoveredMessageText(int i) {
        int j = i;

        while (j > 0 && !this.visibleMessages.get(j).endOfEntry()) {
            j--;
        }

        int k = j + 1;

        while (k < this.visibleMessages.size() && !this.visibleMessages.get(k).endOfEntry()) {
            k++;
        }

        StringBuilder stringbuilder = new StringBuilder();

        for (int l = k - 1; l >= j; l--) {
            stringbuilder.append(this.rain$getVisibleMessageText(this.visibleMessages.get(l)));
        }

        return stringbuilder.toString();
    }

    @Unique
    private void rain$drawTranslation(
            DrawContext drawcontext, TextRenderer textrenderer, int i, int j, String s) {
        drawcontext.drawTooltip(textrenderer, Text.literal(s), i, j);
    }

    @ModifyVariable(method = "addMessage", at = @At("HEAD"), argsOnly = true)
    private Text rain$maskSignedMessage(Text text) {
        return this.rain$maskText(text);
    }

    @Unique
    private int rain$getChatWidth() {
        return ChatHud.getWidth((Double) (Object) this.client.options.getChatWidth().getValue());
    }

    @Unique
    private int rain$getVisibleLineCount() {
        return ChatHud.getHeight(
                        (Double) (Object) this.client.options.getChatHeightFocused().getValue())
                / this.rain$getChatLineHeight();
    }

    @ModifyVariable(method = "addToMessageHistory", at = @At("HEAD"), argsOnly = true)
    private String rain$maskHistory(String s) {
        return !SensitiveTextMasker.INSTANCE.shouldMask()
                ? s
                : SensitiveTextMasker.INSTANCE.maskForHistory(s);
    }

    @Unique
    private int rain$getChatLineHeight() {
        return (int)
                (9.0
                        * ((Double) (Object) this.client.options.getChatLineSpacing().getValue()
                                + 1.0));
    }

    @WrapOperation(
            method = "forEachVisibleLine",
            at =
                    @At(
                            value = "INVOKE",
                            target =
                                    "Lnet/minecraft/client/gui/hud/ChatHud$LineConsumer;accept(Lnet/minecraft/client/gui/hud/ChatHudLine$Visible;IF)V"))
    private void rain$withAnimatedLineOffset(
            @Coerce Object object, Visible visible, int i, float f, Operation<Void> operation) {
        int j = ChatLineOffset.getLineOffset();
        ChatLineOffset.setLineOffset(this.rain$getVisibleLineOffset(visible));

        try {
            operation.call(new Object[] {object, visible, i, f});
        } finally {
            ChatLineOffset.setLineOffset(j);
        }
    }

    @Unique
    private double rain$getChatScale() {
        return (Double) (Object) this.client.options.getChatScale().getValue();
    }

    @Inject(
            method = "clear",
            at =
                    @At(
                            value = "INVOKE",
                            target = "Ljava/util/List;clear()V",
                            ordinal = 0,
                            shift = Shift.AFTER),
            cancellable = true)
    private void rain$preserveChatHistory(boolean flag, CallbackInfo callbackinfo) {
        if (ChatHistoryModule.INSTANCE.shouldKeepHistory(flag)) {
            callbackinfo.cancel();
        }
    }

    @Inject(method = "render", at = @At("TAIL"))
    private void rain$renderHoveredTranslation(
            DrawContext drawcontext,
            TextRenderer textrenderer,
            int i,
            int j,
            int k,
            boolean flag,
            boolean flag1,
            CallbackInfo callbackinfo) {
        if (flag && ChatTranslationModule.INSTANCE.isEnabled()) {
            double d0 = this.rain$getChatScale();
            double d1 = j / d0 - 4.0;
            int l = (int) Math.ceil(this.rain$getChatWidth() / d0);
            if (!(d1 < -4.0) && !(d1 > l + 4.0)) {
                double d2 =
                        (drawcontext.getScaledWindowHeight() - k - 40.0)
                                / (d0 * this.rain$getChatLineHeight());
                int i1 = Math.min(this.rain$getVisibleLineCount(), this.visibleMessages.size());
                if (!(d2 < 0.0) && !(d2 >= i1)) {
                    int j1 = (int) Math.floor(d2) + this.scrolledLines;
                    if (j1 >= 0 && j1 < this.visibleMessages.size()) {
                        String s = this.rain$getHoveredMessageText(j1);
                        String s1 = ChatTranslationModule.INSTANCE.getHoveredTranslation(s);
                        if (s1 == null) {
                            this.rain$drawTranslation(
                                    drawcontext, textrenderer, j, k, "Переводится...");
                        } else if (!s1.isBlank()) {
                            this.rain$drawTranslation(drawcontext, textrenderer, j, k, s1);
                        }
                    }
                }
            }
        }
    }

    @Inject(method = "addVisibleMessage", at = @At("HEAD"))
    private void rain$captureVisibleHead(ChatHudLine chathudline, CallbackInfo callbackinfo) {
        if (this.rain$shouldAnimateChat() && !this.rain$suppressVisibleAnimations) {
            this.rain$visibleHeadBeforeAdd =
                    this.visibleMessages.isEmpty() ? null : this.visibleMessages.get(0);
        } else {
            this.rain$visibleHeadBeforeAdd = null;
        }
    }

    @Unique
    private String rain$getVisibleMessageText(Visible visible) {
        StringBuilder stringbuilder = new StringBuilder();
        visible.content()
                .accept(
                        (i, style, j) -> {
                            stringbuilder.appendCodePoint(j);
                            return true;
                        });
        return stringbuilder.toString();
    }

    @Inject(method = "render", at = @At("HEAD"))
    private void rain$prepareRender(
            DrawContext drawcontext,
            TextRenderer textrenderer,
            int i,
            int j,
            int k,
            boolean flag,
            boolean flag1,
            CallbackInfo callbackinfo) {
        if (!this.rain$shouldAnimateChat() && !this.rain$visibleLineAnimations.isEmpty()) {
            this.rain$visibleLineAnimations.clear();
        }
    }

    public MixinChatHud() {
        this.rain$currentAnimatedLineOffset = 0;
        this.rain$suppressVisibleAnimations = false;
        this.rain$rewritingAntiFloodMessage = false;
    }

    @Inject(method = "refresh", at = @At("HEAD"))
    private void rain$disableRefreshAnimations(CallbackInfo callbackinfo) {
        this.rain$suppressVisibleAnimations = true;
        this.rain$visibleLineAnimations.clear();
    }

    @Inject(method = "addVisibleMessage", at = @At("RETURN"))
    private void rain$trackAnimatedVisibleLines(
            ChatHudLine chathudline, CallbackInfo callbackinfo) {
        if (this.rain$shouldAnimateChat() && !this.rain$suppressVisibleAnimations) {
            long i = System.nanoTime();

            for (Visible visible : this.visibleMessages) {
                if (visible == this.rain$visibleHeadBeforeAdd) {
                    break;
                }

                this.rain$visibleLineAnimations.putIfAbsent(visible, i);
            }

            this.rain$visibleHeadBeforeAdd = null;
            this.rain$cleanupVisibleAnimations();
        }
    }

    @ModifyVariable(method = "addMessage", at = @At("HEAD"), argsOnly = true)
    private Text rain$maskSingleMessage(Text text) {
        return this.rain$maskText(text);
    }

    @Unique
    private boolean rain$shouldAnimateChat() {
        return InterfaceAnimationModule.INSTANCE.isEnabled()
                && (Boolean) InterfaceAnimationModule.INSTANCE.getAnimateChat().getValue();
    }

    @Unique
    private void rain$cleanupVisibleAnimations() {
        Iterator iterator = this.rain$visibleLineAnimations.entrySet().iterator();

        while (iterator.hasNext()) {
            Entry entry = (Entry) iterator.next();
            if (!this.visibleMessages.contains(entry.getKey())) {
                iterator.remove();
            }
        }
    }

    @Inject(
            method =
                    "addMessage(Lnet/minecraft/text/Text;Lnet/minecraft/network/message/MessageSignatureData;Lnet/minecraft/client/gui/hud/MessageIndicator;)V",
            at = @At("HEAD"),
            cancellable = true)
    private void onChatMessage(
            Text text,
            MessageSignatureData messagesignaturedata,
            MessageIndicator messageindicator,
            CallbackInfo callbackinfo) {
        if (WayPointModule.INSTANCE.handleIncomingMessage(text)) {
            callbackinfo.cancel();
        } else {
            if (!this.rain$rewritingAntiFloodMessage) {
                Text text1 = ChatHistoryModule.INSTANCE.processIncomingMessage(text);
                if (text1 != null) {
                    ChatComponentAccessor chatcomponentaccessor =
                            (ChatComponentAccessor) (Object) this;
                    List list = chatcomponentaccessor.rain$getAllMessages();
                    if (!list.isEmpty()) {
                        list.remove(0);
                    }

                    chatcomponentaccessor.rain$refreshTrimmedMessages();
                    this.rain$rewritingAntiFloodMessage = true;

                    try {
                        ((ChatHud) (Object) this)
                                .addMessage(text1, messagesignaturedata, messageindicator);
                    } finally {
                        this.rain$rewritingAntiFloodMessage = false;
                    }

                    callbackinfo.cancel();
                    return;
                }
            }

            PingInChatModule.INSTANCE.checkForMention(text);
        }
    }

    @Inject(method = "refresh", at = @At("RETURN"))
    private void rain$enableRefreshAnimations(CallbackInfo callbackinfo) {
        this.rain$suppressVisibleAnimations = false;
        this.rain$visibleHeadBeforeAdd = null;
        this.rain$currentAnimatedLine = null;
        this.rain$currentAnimatedLineOffset = 0;
    }
}
