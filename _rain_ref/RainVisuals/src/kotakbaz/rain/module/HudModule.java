package kotakbaz.rain.module;

import com.mojang.blaze3d.textures.GpuTexture;

import kotakbaz.rain.event.impl.OverlayRenderEvent;
import kotakbaz.rain.mixin.GameRendererAccessor;
import kotakbaz.rain.render.Renderers;
import kotakbaz.rain.render.color.RenderColors;
import kotakbaz.rain.render.font.FontRegistry;
import kotakbaz.rain.render.font.MsdfFont;
import kotakbaz.rain.render.pipeline.ClientRenderPipeline;
import kotakbaz.rain.render.shape.BlurredRectRenderer;
import kotakbaz.rain.render.shape.TextureRectRenderer;
import kotakbaz.rain.ui.animation.AnimationUtil;
import kotakbaz.rain.ui.animation.Easings;
import kotakbaz.rain.ui.animation.easing.StandardAccelerateEasingAdapter;
import kotakbaz.rain.ui.hud.AnimatedHudEntry;
import kotakbaz.rain.ui.hud.DataLeading;
import kotakbaz.rain.ui.hud.DataLeadingGlyph;
import kotakbaz.rain.ui.hud.DataLeadingItem;
import kotakbaz.rain.ui.hud.DataLeadingResourceTexture;
import kotakbaz.rain.ui.hud.DataLeadingTexture;
import kotakbaz.rain.ui.hud.DraggableElement;
import kotakbaz.rain.ui.hud.HudEntryFirst;
import kotakbaz.rain.ui.hud.HudEntrySecond;
import kotakbaz.rain.ui.hud.HudStyle;
import kotakbaz.rain.util.MinecraftAccess;
import kotakbaz.rain.util.entity.EntityUtils;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.render.state.GuiRenderState;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.texture.GlTexture;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Identifier;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector4f;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

public abstract class HudModule extends ClientModule {
    @Nullable private DrawContext itemDrawContext;
    @NotNull private final AnimationUtil heightAnimation;
    @NotNull private final DraggableElement draggable;
    @NotNull private final Vector4f headerRound;
    private int syncGeneration;
    @NotNull private final String icon;
    @NotNull private static final HudModuleCompanion Companion;
    @NotNull private final AnimationUtil widthAnimation;
    @Deprecated public static final float TEXT_APPEAR_START = 0.72f;
    @NotNull private final AnimationUtil showAnimation;
    @NotNull private final ArrayList<AnimatedHudEntry> activeElements;
    @Deprecated public static final float RESOURCE_ICON_TEXTURE_SIZE = 18.0f;
    @NotNull private final LinkedHashMap<String, AnimatedHudEntry> elementLookup;
    @NotNull private final AnimationUtil penisAnimation;

    @NotNull
    protected abstract Map<HudEntryFirst, HudEntrySecond> getCurrentData();

    private final void drawLeadingDivider(float f, float f2, float f3, float f4) {
        float f5 = f3 / 2.5f;
        BlurredRectRenderer blurredRectRenderer =
                Renderers.INSTANCE.getBLURRED_RECT().priority(ClientRenderPipeline.HUD_RECT);
        Color color = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(color, "WHITE");
        blurredRectRenderer
                .color(RenderColors.INSTANCE.setAlpha(color, 0.39f * f4))
                .mix(HudStyle.INSTANCE.getBLUR_MIX())
                .round(0.0f)
                .draw(f, f2 + f3 / 2.0f - f5 / 2.0f, HudStyle.INSTANCE.rowDividerWidth(), f5);
    }

    private final void drawLeading(
            DataLeading dataLeading, float f, float f2, float f3, float f4, float f5) {
        if (dataLeading == null) {
            return;
        }
        float f6 = f2 + (f3 - f4) / 2.0f;
        DataLeading dataLeading2 = dataLeading;
        if (dataLeading2 instanceof DataLeadingGlyph) {
            FontRegistry.INSTANCE
                    .getICON()
                    .priority(ClientRenderPipeline.HUD_SPECIAL)
                    .size(f4)
                    .color(RenderColors.INSTANCE.setAlpha(HudStyle.INSTANCE.getTITLE_COLOR(), f5))
                    .drawText(((DataLeadingGlyph) dataLeading).getText(), f, f6);
        } else if (dataLeading2 instanceof DataLeadingTexture) {
            TextureRectRenderer textureRectRenderer =
                    Renderers.INSTANCE
                            .getTEXTURE_RECT()
                            .priority(ClientRenderPipeline.HUD_SPECIAL)
                            .texture(((DataLeadingTexture) dataLeading).getTextureId());
            Color color = Color.WHITE;
            Intrinsics.checkNotNullExpressionValue(color, "WHITE");
            textureRectRenderer.draw(
                    f,
                    f6,
                    f4,
                    f4,
                    color,
                    0.0f,
                    0.0f,
                    ((DataLeadingTexture) dataLeading).getU(),
                    ((DataLeadingTexture) dataLeading).getV(),
                    ((DataLeadingTexture) dataLeading).getTexW(),
                    ((DataLeadingTexture) dataLeading).getTexH(),
                    f5);
        } else if (dataLeading2 instanceof DataLeadingResourceTexture) {
            this.drawResourceLeading(
                    ((DataLeadingResourceTexture) dataLeading).getTexture(), f, f6, f4, f5);
        } else if (dataLeading2 instanceof DataLeadingItem) {
            this.drawItemLeading(((DataLeadingItem) dataLeading).getStack(), f, f6, f4);
        } else {
            throw new NoWhenBranchMatchedException();
        }
    }

    @NotNull
    public final String getIcon() {
        return this.icon;
    }

    protected final void renderContainer(@NotNull OverlayRenderEvent overlayRenderEvent) {
        Intrinsics.checkNotNullParameter(overlayRenderEvent, "event");
        this.syncData();
        float f = HudStyle.INSTANCE.margin();
        float f2 = HudStyle.INSTANCE.headerTextSize();
        float f3 = HudStyle.INSTANCE.rowTextSize();
        float f4 = f;
        float f5 = f3 + f4 * 1.2f;
        float f6 = f2 + f * 2.2f;
        float f7 = HudStyle.INSTANCE.scaled(6.0f);
        float f8 = HudStyle.INSTANCE.scaled(5.5f);
        boolean bl = MinecraftAccess.getMc().currentScreen instanceof ChatScreen;
        if (!bl) {
            for (int i = 0; i < this.activeElements.size(); ++i) {
                if (!(this.activeElements.get(i).getProgress() > 0.5f)) continue;
                bl = true;
                break;
            }
        }
        Easings easings = Easings.INSTANCE;
        float f9 =
                this.showAnimation.animate(
                        bl ? 1.0f : 0.0f, 80.0f, new StandardAccelerateEasingAdapter(easings));
        Easings easings2 = Easings.INSTANCE;
        float f10 =
                this.penisAnimation.animate(
                        this.activeElements.isEmpty() ? 1.0f : 0.0f,
                        80.0f,
                        new StandardAccelerateEasingAdapter(easings2));
        if (f9 < 0.01f && !(MinecraftAccess.getMc().currentScreen instanceof ChatScreen)) {
            this.draggable.setWidth(0.0f);
            this.draggable.setHeight(0.0f);
            return;
        }
        float f11 = 0.0f;
        float f12 = 0.0f;
        float f13 = f * 3.0f;
        for (int i = 0; i < this.activeElements.size(); ++i) {
            AnimatedHudEntry animatedHudEntry;
            animatedHudEntry = this.activeElements.get(i);
            Intrinsics.checkNotNullExpressionValue(animatedHudEntry, "get(...)");
            animatedHudEntry.updateSize(f3);
            f11 = Math.max(f11, animatedHudEntry.totalWidth(f13));
            if (!animatedHudEntry.getValid()) continue;
            f12 += f5 * animatedHudEntry.getProgress();
        }
        if (f12 > 0.1f) {
            f12 += f;
        }
        float f14 = f2 * 11.0f;
        float f15 = Math.max(f14, f11 + f);
        float f16 = f6 + f12;
        Easings easings3 = Easings.INSTANCE;
        float f17 =
                RangesKt.coerceAtLeast(
                        this.widthAnimation.animate(
                                f15, 80.0f, new StandardAccelerateEasingAdapter(easings3)),
                        f14);
        Easings easings4 = Easings.INSTANCE;
        float f18 =
                RangesKt.coerceAtLeast(
                        this.heightAnimation.animate(
                                f16, 80.0f, new StandardAccelerateEasingAdapter(easings4)),
                        f6);
        float f19 = this.draggable.getX();
        float f20 = this.draggable.getY();
        Color color = this.withAlpha(HudStyle.INSTANCE.getPANEL_COLOR(), f9);
        Color color2 = this.withAlpha(HudStyle.INSTANCE.getHEADER_COLOR(), f9);
        Color color3 = this.withAlpha(HudStyle.INSTANCE.getTITLE_COLOR(), f9);
        HudStyle.INSTANCE.drawGlow(f19, f20, f17, f18, f7, f9);
        Renderers.INSTANCE
                .getBLURRED_RECT()
                .priority(ClientRenderPipeline.HUD_RECT)
                .color(color)
                .mix(HudStyle.INSTANCE.getBLUR_MIX())
                .round(f7)
                .draw(f19, f20, f17, f18);
        BlurredRectRenderer blurredRectRenderer =
                Renderers.INSTANCE
                        .getBLURRED_RECT()
                        .priority(ClientRenderPipeline.HUD_RECT)
                        .color(color2)
                        .mix(HudStyle.INSTANCE.getBLUR_MIX());
        Vector4f vector4f = this.headerRound.set(f8, f8, f7 * f10, f7 * f10);
        Intrinsics.checkNotNullExpressionValue(vector4f, "set(...)");
        blurredRectRenderer.round(vector4f).draw(f19, f20, f17, f6);
        float f21 = f2 - HudStyle.INSTANCE.scaled(1.5f);
        float f22 = f20 + (f6 - f21) / 2.0f;
        float f23 =
                MsdfFont.getWidth$default(
                        FontRegistry.INSTANCE.getICON(), this.icon, f2, 0.0f, 4, null);
        float f24 = f * 1.2f;
        FontRegistry.INSTANCE
                .getGS_MEDIUM()
                .priority(ClientRenderPipeline.HUD_TEXT)
                .size(f21)
                .color(color3)
                .drawText(this.getName(), f19 + f23 + f24 * 1.3f, f22 - f / 6.0f);
        FontRegistry.INSTANCE
                .getICON()
                .priority(ClientRenderPipeline.HUD_TEXT)
                .size(f21)
                .color(color3)
                .drawText(this.icon, f19 + f24, f22);
        BlurredRectRenderer blurredRectRenderer2 =
                Renderers.INSTANCE.getBLURRED_RECT().priority(ClientRenderPipeline.HUD_RECT);
        Color color4 = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(color4, "WHITE");
        blurredRectRenderer2
                .color(RenderColors.INSTANCE.setAlpha(color4, f9))
                .mix(1.0f)
                .round(HudStyle.INSTANCE.scaled(0.75f))
                .draw(
                        f19 + f17 - f * 1.5f,
                        f20 + f,
                        HudStyle.INSTANCE.scaled(2.5f),
                        HudStyle.INSTANCE.scaled(2.5f));
        this.drawElements(f19 + f24, f19 + f17 - f, f20 + f6 + f / 4.0f, f5, f3, f9);
        this.draggable.setWidth(f17);
        this.draggable.setHeight(f18);
    }

    private final void drawResourceLeading(
            Identifier identifier, float f, float f2, float f3, float f4) {
        AbstractTexture abstractTexture =
                MinecraftAccess.getMc().getTextureManager().getTexture(identifier);
        Intrinsics.checkNotNullExpressionValue(abstractTexture, "getTexture(...)");
        GpuTexture gpuTexture = EntityUtils.getGlTextureView(abstractTexture).texture();
        GlTexture glTexture = gpuTexture instanceof GlTexture ? (GlTexture) gpuTexture : null;
        if (glTexture == null) {
            return;
        }
        int n = glTexture.getGlId();
        TextureRectRenderer textureRectRenderer =
                Renderers.INSTANCE
                        .getTEXTURE_RECT()
                        .priority(ClientRenderPipeline.HUD_SPECIAL)
                        .texture(n)
                        .pixelated(18.0f);
        Color color = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(color, "WHITE");
        textureRectRenderer.draw(f, f2, f3, f3, color, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, -1.0f, f4);
    }

    private final void drawItemLeading(ItemStack itemStack, float f, float f2, float f3) {
        if (itemStack.isEmpty()) {
            return;
        }
        DrawContext drawContext = this.createItemDrawContext();
        float f4 = f3 / 16.0f;
        drawContext.getMatrices().pushMatrix();
        drawContext.getMatrices().translate(f, f2);
        drawContext.getMatrices().scale(f4, f4);
        drawContext.drawItem(itemStack, 0, 0);
        drawContext.getMatrices().popMatrix();
    }

    public HudModule(
            @NotNull String string,
            @NotNull String string2,
            float f,
            float f2,
            @NotNull String string3,
            @NotNull String string4) {
        this(
                prepareConstructor1(string, string2, f, f2, string3, string4),
                string,
                string2,
                f,
                f2,
                string3,
                string4);
    }

    private final DrawContext createItemDrawContext() {
        DrawContext drawContext;
        DrawContext drawContext2 = this.itemDrawContext;
        if (drawContext2 != null) {
            DrawContext drawContext3 = drawContext2;
            boolean bl = false;
            return drawContext3;
        }
        GameRenderer gameRenderer = MinecraftAccess.getMc().gameRenderer;
        Intrinsics.checkNotNull(
                gameRenderer,
                "null cannot be cast to non-null type kotakbaz.rain.mixin.GameRendererAccessor");
        GuiRenderState guiRenderState =
                ((GameRendererAccessor) ((Object) gameRenderer)).rain$getGuiState();
        DrawContext drawContext4 =
                drawContext =
                        new DrawContext(
                                MinecraftAccess.getMc(),
                                guiRenderState,
                                MinecraftAccess.getMc().getWindow().getScaledWidth(),
                                MinecraftAccess.getMc().getWindow().getScaledHeight());
        boolean bl = false;
        this.itemDrawContext = drawContext4;
        return drawContext;
    }

    private final void syncData() {
        Object object;
        int n;
        Map<HudEntryFirst, HudEntrySecond> map = this.getCurrentData();
        HudModule hudModule = this;
        if (this.syncGeneration == Integer.MAX_VALUE) {
            HudModule hudModule2 = hudModule;
            for (int i = 0; i < this.activeElements.size(); ++i) {
                this.activeElements.get(i).setSeenGeneration(0);
            }
            hudModule = hudModule2;
            n = 1;
        } else {
            n = this.syncGeneration + 1;
        }
        hudModule.syncGeneration = n;
        for (Map.Entry<HudEntryFirst, HudEntrySecond> object2 : map.entrySet()) {
            object = object2.getKey();
            HudEntrySecond hudEntrySecond = object2.getValue();
            String string = ((HudEntryFirst) object).getText();
            AnimatedHudEntry animatedHudEntry = this.elementLookup.get(string);
            if (animatedHudEntry == null) {
                AnimatedHudEntry animatedHudEntry2 =
                        new AnimatedHudEntry((HudEntryFirst) object, hudEntrySecond);
                animatedHudEntry2.setValid(true);
                animatedHudEntry2.setSeenGeneration(this.syncGeneration);
                ((Collection) this.activeElements).add(animatedHudEntry2);
                ((Map) this.elementLookup).put(string, animatedHudEntry2);
                continue;
            }
            animatedHudEntry.updateData((HudEntryFirst) object, hudEntrySecond);
            animatedHudEntry.setSeenGeneration(this.syncGeneration);
            if (animatedHudEntry.getValid()) continue;
            animatedHudEntry.setValid(true);
        }
        int n2 = 0;
        while (n2 < this.activeElements.size()) {
            Object n3;
            AnimatedHudEntry animatedHudEntry;
            animatedHudEntry = this.activeElements.get(n2);
            Intrinsics.checkNotNullExpressionValue(animatedHudEntry, "get(...)");
            if (animatedHudEntry.getSeenGeneration() != this.syncGeneration) {
                animatedHudEntry.setValid(false);
            }
            object = Easings.INSTANCE;
            animatedHudEntry.setProgress(
                    animatedHudEntry
                            .getAnimation()
                            .animate(
                                    animatedHudEntry.getValid() ? 1.0f : 0.0f,
                                    80.0f,
                                    new StandardAccelerateEasingAdapter((Easings) object)));
            if (!animatedHudEntry.getValid() && animatedHudEntry.getProgress() <= 0.1f) {
                this.activeElements.remove(n2);
                n3 = this.elementLookup.remove(animatedHudEntry.getFirst().getText());
                continue;
            }
            n3 = n2++;
        }
    }

    private final Color withAlpha(Color color, float f) {
        return RenderColors.INSTANCE.setAlpha(color, (float) color.getAlpha() / 255.0f * f);
    }

    private final void drawElements(float f, float f2, float f3, float f4, float f5, float f6) {
        this.itemDrawContext = null;
        float f7 = f3;
        float f8 = HudStyle.INSTANCE.rowLeadingSize(f5);
        float f9 = HudStyle.INSTANCE.rowLeadingGap();
        float f10 = HudStyle.INSTANCE.scaled(1.0f);
        float f11 = HudStyle.INSTANCE.scaled(3.0f);
        float f12 = HudStyle.INSTANCE.scaled(3.0f);
        float f13 = HudStyle.INSTANCE.scaled(1.0f);
        int n = 0;
        while (n < this.activeElements.size()) {
            AnimatedHudEntry animatedHudEntry;
            animatedHudEntry = this.activeElements.get(n);
            Intrinsics.checkNotNullExpressionValue(animatedHudEntry, "get(...)");
            float f14 = animatedHudEntry.getProgress();
            if (f14 < 0.01f) {
                ++n;
                continue;
            }
            float f15 = f7 + (f4 - f5) / 2.0f;
            float f16 =
                    animatedHudEntry.getValid()
                            ? RangesKt.coerceIn((f14 - 0.72f) / 0.27999997f, 0.0f, 1.0f)
                            : RangesKt.coerceIn(f14, 0.0f, 1.0f);
            float f17 = RangesKt.coerceIn(f16 * f6, 0.0f, 1.0f);
            if (f17 > 0.01f) {
                float f18 =
                        animatedHudEntry.getFirst().getLeading() != null
                                ? f + animatedHudEntry.getCachedWidthLeading() + f9
                                : f;
                try {
                    this.drawLeading(
                            animatedHudEntry.getFirst().getLeading(), f, f7 + f10, f4, f8, f17);
                } catch (RuntimeException runtimeException) {
                    // empty catch block
                }
                if (animatedHudEntry.getFirst().getLeading() != null) {
                    this.drawLeadingDivider(
                            f
                                    + animatedHudEntry.getCachedWidthLeading()
                                    + (f9
                                                    - HudStyle.INSTANCE.scaled(0.5f)
                                                    - HudStyle.INSTANCE.rowDividerWidth())
                                            / 2.0f,
                            f7 + f10,
                            f4,
                            f17);
                }
                FontRegistry.INSTANCE
                        .getGS_MEDIUM()
                        .priority(ClientRenderPipeline.HUD_TEXT)
                        .size(f5)
                        .color(
                                RenderColors.INSTANCE.setAlpha(
                                        HudStyle.INSTANCE.getTITLE_COLOR(), f17))
                        .drawText(animatedHudEntry.getFirst().getText(), f18, f15);
                float f19 = f11;
                float f20 = animatedHudEntry.getCachedWidthSecond();
                float f21 = RangesKt.coerceAtLeast(f20 + f19 * 2.0f, f20 + f19 * 2.5f);
                float f22 = f5 + f19 * 2.0f;
                float f23 = f2 - f20 - f19 * 2.0f;
                float f24 = f15 - f19 / 1.5f;
                Renderers.INSTANCE
                        .getBLURRED_RECT()
                        .priority(ClientRenderPipeline.HUD_RECT)
                        .drawWithBorder(
                                f23,
                                f24,
                                f21,
                                f22,
                                f12,
                                RenderColors.INSTANCE.setAlpha(
                                        HudStyle.INSTANCE.getHEADER_COLOR(), f17 * 0.2f),
                                0.9f,
                                f13,
                                RenderColors.INSTANCE.setAlpha(
                                        HudStyle.INSTANCE.getHEADER_COLOR(), f17 * 0.1f));
                FontRegistry.INSTANCE
                        .getGS_MEDIUM()
                        .priority(ClientRenderPipeline.HUD_TEXT)
                        .size(f5)
                        .color(
                                RenderColors.INSTANCE.setAlpha(
                                        HudStyle.INSTANCE.getTITLE_COLOR(), f17))
                        .drawText(
                                animatedHudEntry.getSecond().getText(),
                                f23 + f21 / 2.0f - f20 / 2.0f,
                                f15);
            }
            f7 += f4 * f14;
            ++n;
        }
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull String string,
            @NotNull String string2,
            float f,
            float f2,
            @NotNull String string3,
            @NotNull String string4) {

        Intrinsics.checkNotNullParameter(string, "name");
        Intrinsics.checkNotNullParameter(string2, "desc");
        Intrinsics.checkNotNullParameter(string3, "icon");
        Intrinsics.checkNotNullParameter(string4, "configKey");

        return null;
    }

    private HudModule(
            ConstructorPrelude1 constructorPrelude,
            @NotNull String string,
            @NotNull String string2,
            float f,
            float f2,
            @NotNull String string3,
            @NotNull String string4) {
        super(string, ModuleCategories.getHUD(), string2, string4);
        this.icon = string3;
        this.draggable = this.draggable(string, f, f2);
        this.activeElements = new ArrayList();
        this.elementLookup = new LinkedHashMap();
        this.headerRound = new Vector4f();
        this.showAnimation = new AnimationUtil(0.0f);
        this.widthAnimation = new AnimationUtil(0.0f);
        this.heightAnimation = new AnimationUtil(0.0f);
        this.penisAnimation = new AnimationUtil(0.0f);
    }

    static {
        Companion = new HudModuleCompanion(null);
    }
}
