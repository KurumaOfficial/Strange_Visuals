package kotakbaz.rain.ui.inventory;

import kotakbaz.rain.client.ThemeColors;
import kotakbaz.rain.render.Renderers;
import kotakbaz.rain.render.color.RenderColors;
import kotakbaz.rain.render.font.FontRegistry;
import kotakbaz.rain.render.font.MsdfFont;
import kotakbaz.rain.render.pipeline.ClientRenderPipeline;
import kotakbaz.rain.render.state.ScissorState;
import kotakbaz.rain.ui.animation.Easings;
import kotakbaz.rain.ui.animation.easing.StandardDecelerateEasingAdapter;
import kotakbaz.rain.ui.api.CustomScreen;
import kotakbaz.rain.ui.api.PipelinedRender;
import kotakbaz.rain.ui.menu.layout.FriendPanelLayout;
import kotakbaz.rain.ui.menu.layout.SearchRowLayout;
import kotakbaz.rain.util.MinecraftAccess;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.world.World;

import org.jetbrains.annotations.NotNull;
import org.lwjgl.glfw.GLFW;

import java.awt.Color;
import java.util.Collection;
import java.util.List;
import java.util.Locale;

public final class InventoryManagerScreen extends CustomScreen implements PipelinedRender {
    private static boolean closing;
    @NotNull public static final InventoryManagerScreen INSTANCE;
    private static boolean searchFocused;
    @NotNull private static String searchText;
    private static float listScroll;

    private final InventorySnapshot captureInventory() {
        ClientPlayerEntity clientPlayerEntity = MinecraftAccess.getMc().player;
        if (clientPlayerEntity == null) {
            return null;
        }
        ClientPlayerEntity clientPlayerEntity2 = clientPlayerEntity;
        return InventorySnapshot.Companion.capture(clientPlayerEntity2);
    }

    @Override
    public void onMouseScroll(int n, int n2, float f) {
        float f2;
        super.onMouseScroll(n, n2, f);
        if (closing || this.getSavedCards().isEmpty()) {
            return;
        }
        float f3 = (float) MinecraftAccess.getMc().getWindow().getScaledWidth() * 0.5f - 219.0f;
        UiRect uiRect =
                FriendPanelLayout.cardListBounds(
                        f3,
                        f2 =
                                (float) MinecraftAccess.getMc().getWindow().getScaledHeight() * 0.5f
                                        - 117.0f);
        if (!uiRect.contains(n, n2)) {
            return;
        }
        listScroll =
                RangesKt.coerceIn(
                        listScroll - f * 38.0f,
                        0.0f,
                        FriendPanelLayout.maxListScroll(this.getSavedCards().size()));
    }

    private final void renderSavedCards(float f, float f2, int n, int n2) {
        if (this.getSavedCards().isEmpty()) {
            return;
        }
        UiRect uiRect = FriendPanelLayout.cardListBounds(f, f2);
        listScroll =
                RangesKt.coerceIn(
                        listScroll,
                        0.0f,
                        FriendPanelLayout.maxListScroll(this.getSavedCards().size()));
        ScissorState.INSTANCE.start(
                uiRect.getX(), uiRect.getY(), uiRect.getWidth(), uiRect.getHeight());
        Iterable iterable = this.getSavedCards();
        boolean bl = false;
        int n3 = 0;
        for (Object t : iterable) {
            int n4;
            if ((n4 = n3++) < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            InventoryPresetCard inventoryPresetCard = (InventoryPresetCard) t;
            int n5 = n4;
            boolean bl2 = false;
            float f3 = uiRect.getY() + (float) n5 * 38.0f - listScroll;
            if (f3 + 33.0f < uiRect.getY() || f3 > uiRect.getY() + uiRect.getHeight()) continue;
            boolean bl3 =
                    Intrinsics.areEqual(
                            INSTANCE.getSelectedCardName(), inventoryPresetCard.getName());
            Easings easings = Easings.INSTANCE;
            float f4 =
                    RangesKt.coerceIn(
                            inventoryPresetCard
                                    .getSelectionAnimation()
                                    .animate(
                                            bl3 ? 1.0f : 0.0f,
                                            220.0f,
                                            new StandardDecelerateEasingAdapter(easings)),
                            0.0f,
                            1.0f);
            boolean bl4 =
                    uiRect.contains(n, n2)
                            && new UiRect(uiRect.getX(), f3, uiRect.getWidth(), 33.0f)
                                    .contains(n, n2);
            UiRect uiRect2 = FriendPanelLayout.cardDeleteBounds(uiRect, f3);
            boolean bl5 = bl4 && uiRect2.contains(n, n2);
            Easings easings2 = Easings.INSTANCE;
            float f5 =
                    RangesKt.coerceIn(
                            inventoryPresetCard
                                    .getDeleteRevealAnimation()
                                    .animate(
                                            bl4 ? 1.0f : 0.0f,
                                            180.0f,
                                            new StandardDecelerateEasingAdapter(easings2)),
                            0.0f,
                            1.0f);
            Object object = Easings.INSTANCE;
            float f6 =
                    RangesKt.coerceIn(
                            inventoryPresetCard
                                    .getDeleteHoverAnimation()
                                    .animate(
                                            bl5 ? 1.0f : 0.0f,
                                            180.0f,
                                            new StandardDecelerateEasingAdapter((Easings) object)),
                            0.0f,
                            1.0f);
            object = ThemeColors.INSTANCE.surface(0.05f + 0.09f * f4);
            Color color = ThemeColors.INSTANCE.title(0.08f + 0.12f * f4);
            Renderers.INSTANCE
                    .getBLURRED_RECT()
                    .priority(INSTANCE.rectPipeline())
                    .color((Color) object)
                    .round(4.0f)
                    .mix(ThemeColors.INSTANCE.getBLUR_MIX())
                    .border(1.0f, color)
                    .draw(uiRect.getX(), f3, uiRect.getWidth(), 33.0f);
            float f7 = 8.0f;
            float f8 = f3 + (33.0f - f7) * 0.5f - 1.0f;
            MsdfFont.drawText$default(
                    FontRegistry.INSTANCE.getGS_MEDIUM().priority(INSTANCE.textPipeline()),
                    inventoryPresetCard.getName(),
                    uiRect.getX() + 7.5f + 1.0f,
                    f8,
                    f7,
                    ThemeColors.title$default(ThemeColors.INSTANCE, 0.0f, 1, null),
                    0.0f,
                    0.0f,
                    0.0f,
                    0,
                    0.0f,
                    992,
                    null);
            Color color2 =
                    RenderColors.INSTANCE.interpolateColor(
                            ThemeColors.value$default(ThemeColors.INSTANCE, 0.0f, 1, null),
                            ThemeColors.title$default(ThemeColors.INSTANCE, 0.0f, 1, null),
                            f4);
            Renderers.INSTANCE
                    .getBASIC_RECT()
                    .priority(INSTANCE.rectPipeline())
                    .color(color2)
                    .round(0.3f)
                    .draw(uiRect.getX() + uiRect.getWidth() - 7.5f, f3 + 5.0f, 2.5f, 2.5f);
            INSTANCE.renderCardAction(f3, uiRect, f4);
            INSTANCE.renderCardDelete(uiRect2, f5, f6);
        }
        ScissorState.INSTANCE.end();
    }

    private static final void renderSavedInventoryItems$renderStack(
            DrawContext drawContext,
            int n,
            int n2,
            Ref.ObjectRef<ItemStack> objectRef,
            Ref.BooleanRef booleanRef,
            ItemStack itemStack,
            float f,
            float f2) {
        if (itemStack.isEmpty()) {
            return;
        }
        float f3 = 3.0f;
        int n3 = MathKt.roundToInt(f + f3);
        int n4 = MathKt.roundToInt(f2 + f3);
        drawContext.drawItem(itemStack, n3, n4);
        if (itemStack.getCount() != 1) {
            String string = String.valueOf(itemStack.getCount());
            drawContext.drawText(
                    MinecraftAccess.getMc().textRenderer,
                    string,
                    n3 + 17 - MinecraftAccess.getMc().textRenderer.getWidth(string),
                    n4 + 9,
                    -1,
                    true);
        }
        float f4 = f + 22.0f;
        float f5 = n;
        boolean bl = f <= f5 ? f5 <= f4 : false;
        if (bl) {
            f4 = f2 + 22.0f;
            f5 = n2;
            boolean bl2 = f2 <= f5 ? f5 <= f4 : false;
            if (bl2) {
                objectRef.element = itemStack;
            }
        }
        booleanRef.element = true;
    }

    @Override
    @NotNull
    public ClientRenderPipeline rectPipeline() {
        return ClientRenderPipeline.GUI_RECT;
    }

    private final void renderSearch(float f, float f2) {
        float f3;
        CharSequence charSequence;
        SearchRowLayout searchRowLayout = FriendPanelLayout.searchLayout(f, f2);
        Renderers.INSTANCE
                .getBASIC_RECT()
                .priority(this.rectPipeline())
                .round(4.0f)
                .color(ThemeColors.INSTANCE.surface(0.01f))
                .border(1.0f, ThemeColors.INSTANCE.surface(0.07f))
                .draw(
                        searchRowLayout.getSearchX(),
                        searchRowLayout.getY(),
                        searchRowLayout.getSearchWidth(),
                        27.0f);
        float f4 = 8.0f;
        float f5 = searchRowLayout.getSearchX() + 6.5f + 1.0f;
        float f6 = searchRowLayout.getY() + (27.0f - f4) * 0.46f;
        String searchValue = searchText;
        if (StringsKt.isBlank((CharSequence) searchValue)) {
            boolean bl = false;
            charSequence = searchFocused ? " " : "Введите название..";
        } else {
            charSequence = searchValue;
        }
        String string = (String) charSequence;
        Object object =
                StringsKt.isBlank(searchText)
                        ? ThemeColors.INSTANCE.value(0.45f)
                        : ThemeColors.INSTANCE.title(0.76f);
        MsdfFont.drawText$default(
                FontRegistry.INSTANCE.getGS_MEDIUM().priority(this.textPipeline()),
                string,
                f5,
                f6,
                f4,
                (Color) object,
                0.0f,
                0.0f,
                0.0f,
                0,
                0.0f,
                992,
                null);
        MsdfFont.drawText$default(
                FontRegistry.INSTANCE.getICON().priority(this.iconsPipeline()),
                "g",
                searchRowLayout.getSearchX() + searchRowLayout.getSearchWidth() - 13.5f,
                f6 + 1.0f,
                f4,
                ThemeColors.INSTANCE.icon(0.45f),
                0.0f,
                0.0f,
                0.0f,
                0,
                0.0f,
                992,
                null);
        if (searchFocused && System.currentTimeMillis() / 450L % 2L == 0L) {
            float f7 =
                    MsdfFont.getWidth$default(
                            FontRegistry.INSTANCE.getGS_MEDIUM(), searchText, f4, 0.0f, 4, null);
            f3 = searchRowLayout.getSearchX() + searchRowLayout.getSearchWidth() - 20.0f;
            MsdfFont.drawText$default(
                    FontRegistry.INSTANCE.getGS_MEDIUM().priority(this.textPipeline()),
                    "|",
                    RangesKt.coerceAtMost(f5 + f7 + 1.0f, f3),
                    f6,
                    f4,
                    ThemeColors.INSTANCE.title(0.86f),
                    0.0f,
                    0.0f,
                    0.0f,
                    0,
                    0.0f,
                    992,
                    null);
        }
        Renderers.INSTANCE
                .getBASIC_RECT()
                .priority(this.rectPipeline())
                .round(4.0f)
                .color(ThemeColors.INSTANCE.surface(0.01f))
                .border(1.0f, ThemeColors.INSTANCE.surface(0.07f))
                .draw(searchRowLayout.getActionX(), searchRowLayout.getY(), 27.0f, 27.0f);
        float f8 = 9.18f;
        f3 =
                searchRowLayout.getY()
                        + (27.0f - FontRegistry.INSTANCE.getICON2().getHeight(f8)) * 0.5f;
        MsdfFont.drawCenteredText$default(
                FontRegistry.INSTANCE.getICON2().priority(this.iconsPipeline()),
                "b",
                searchRowLayout.getActionX() + 13.5f + -0.7f,
                f3,
                f8,
                ThemeColors.INSTANCE.icon(0.45f),
                0.0f,
                32,
                null);
    }

    private final void renderViewSlot(float f, float f2) {
        Renderers.INSTANCE
                .getBLURRED_RECT()
                .priority(this.rectPipeline())
                .color(ThemeColors.INSTANCE.value(0.45f))
                .round(1.0f)
                .mix(ThemeColors.INSTANCE.getBLUR_MIX())
                .draw(f, f2, 22.0f, 22.0f);
    }

    private final List<InventoryPresetCard> getSavedCards() {
        return InventoryPresetController.INSTANCE.getCards();
    }

    private InventoryManagerScreen() {
        super();
    }

    @Override
    public void onKeyPress(int n, int n2, int n3) {
        String string;
        super.onKeyPress(n, n2, n3);
        if (closing || !searchFocused) {
            return;
        }
        switch (n3) {
            case 257:
            case 335:
                {
                    this.addCardFromInput();
                    return;
                }
            case 259:
                {
                    if (((CharSequence) searchText).length() > 0) {
                        searchText = StringsKt.dropLast(searchText, 1);
                    }
                    return;
                }
            case 261:
                {
                    searchText = "";
                    return;
                }
            case 32:
                {
                    this.appendSearchText(" ");
                    return;
                }
        }
        String string2 = GLFW.glfwGetKeyName(n3, 0);
        if (string2 == null) {
            return;
        }
        String string3 = string2;
        if (string3.length() != 1) {
            return;
        }
        if (this.isShiftDown()) {
            String string4 = string3.toUpperCase(Locale.ROOT);
            string = string4;
            Intrinsics.checkNotNullExpressionValue(string4, "toUpperCase(...)");
        } else {
            String string5 = string3.toLowerCase(Locale.ROOT);
            string = string5;
            Intrinsics.checkNotNullExpressionValue(string5, "toLowerCase(...)");
        }
        this.appendSearchText(string);
    }

    private final void reloadSavedCards() {
        Object object = MinecraftAccess.getMc().world;
        if (object == null || (object = ((World) object).getRegistryManager()) == null) {
            return;
        }
        Object object2 = object;
        InventoryPresetController.INSTANCE.reload((RegistryWrapper.WrapperLookup) object2);
    }

    @Override
    @NotNull
    public ClientRenderPipeline iconsPipeline() {
        return ClientRenderPipeline.GUI_SPECIAL;
    }

    @Override
    public void onMouseClick(int n, int n2, int n3) {
        float f;
        float f2;
        float f3;
        super.onMouseClick(n, n2, n3);
        if (closing || n3 != 0) {
            return;
        }
        float f4 = (float) MinecraftAccess.getMc().getWindow().getScaledWidth() * 0.5f - 219.0f;
        SearchRowLayout searchRowLayout =
                FriendPanelLayout.searchLayout(
                        f4,
                        f3 =
                                (float) MinecraftAccess.getMc().getWindow().getScaledHeight() * 0.5f
                                        - 117.0f);
        if (searchRowLayout.isInsideAction(f2 = (float) n, f = (float) n2)) {
            searchFocused = true;
            this.addCardFromInput();
            return;
        }
        if (this.handleCardActionClick(f4, f3, f2, f)) {
            searchFocused = false;
            return;
        }
        searchFocused = searchRowLayout.isInsideSearch(f2, f);
    }

    private final void renderTopInfo(float f, float f2) {
        float f3 = f + 197.09999f;
        float f4 = f2 + 12.0f;
        float f5 = 228.90001f;
        Renderers.INSTANCE
                .getBASIC_RECT()
                .priority(this.rectPipeline())
                .round(4.0f)
                .color(ThemeColors.INSTANCE.surface(0.01f))
                .border(1.0f, ThemeColors.INSTANCE.surface(0.06f))
                .draw(f3, f4, f5, 27.0f);
        float f6 = 9.45f;
        float f7 = 8.0f;
        float f8 = f3 + 7.5f;
        float f9 = f4 + (27.0f - f6) * 0.5f;
        float f10 =
                MsdfFont.getWidth$default(FontRegistry.INSTANCE.getICON(), "N", f6, 0.0f, 4, null);
        float f11 = f8 + f10 + 5.0f;
        float f12 = f4 + (27.0f - f7) * 0.46f;
        float f13 = f3 + f5 - 7.5f;
        MsdfFont.drawText$default(
                FontRegistry.INSTANCE.getICON().priority(this.iconsPipeline()),
                "N",
                f8,
                f9,
                f6,
                ThemeColors.INSTANCE.icon(0.86f),
                0.0f,
                0.0f,
                0.0f,
                0,
                0.0f,
                992,
                null);
        MsdfFont.drawText$default(
                FontRegistry.INSTANCE.getGS_MEDIUM().priority(this.textPipeline()),
                "InvManager",
                f11,
                f12,
                f7,
                ThemeColors.INSTANCE.title(0.86f),
                0.0f,
                0.0f,
                0.0f,
                0,
                0.0f,
                992,
                null);
        float f14 =
                MsdfFont.getWidth$default(
                        FontRegistry.INSTANCE.getGS_MEDIUM(),
                        "Менеджер инвентарей",
                        f7,
                        0.0f,
                        4,
                        null);
        MsdfFont.drawText$default(
                FontRegistry.INSTANCE.getGS_MEDIUM().priority(this.textPipeline()).resetFade(),
                "Менеджер инвентарей",
                f13 - f14,
                f12,
                f7,
                ThemeColors.INSTANCE.value(0.4f),
                0.0f,
                0.0f,
                0.0f,
                0,
                0.0f,
                992,
                null);
    }

    public final void clearLoadedSelection() {
        InventoryPresetController.INSTANCE.clearSelection();
    }

    private final void renderViewLabel(float f, float f2) {
        String string = this.getSelectedCardName();
        if (string == null) {
            return;
        }
        String string2 = string;
        float f3 = f + 197.09999f;
        float f4 = f2 + 12.0f + 27.0f + 16.0f;
        MsdfFont msdfFont = FontRegistry.INSTANCE.getGS_MEDIUM().priority(this.textPipeline());
        MsdfFont.drawText$default(
                msdfFont,
                "Просмотр:",
                f3,
                f4,
                8.0f,
                ThemeColors.title$default(ThemeColors.INSTANCE, 0.0f, 1, null),
                0.0f,
                0.0f,
                0.0f,
                0,
                0.0f,
                992,
                null);
        MsdfFont.drawText$default(
                msdfFont,
                string2,
                f3 + MsdfFont.getWidth$default(msdfFont, "Просмотр:", 8.0f, 0.0f, 4, null) + 4.0f,
                f4,
                8.0f,
                ThemeColors.INSTANCE.value(0.75f),
                0.0f,
                0.0f,
                0.0f,
                0,
                0.0f,
                992,
                null);
    }

    @Override
    @NotNull
    public ClientRenderPipeline textPipeline() {
        return ClientRenderPipeline.GUI_TEXT;
    }

    private final void renderCardAction(float f, UiRect uiRect, float f2) {
        UiRect uiRect2 = FriendPanelLayout.cardActionBounds(uiRect, f);
        Color color = ThemeColors.INSTANCE.surface(0.04f);
        Color color2 = new Color(125, 28, 38, 220);
        Color color3 = ThemeColors.INSTANCE.title(0.08f);
        Color color4 = new Color(180, 48, 58, 235);
        Renderers.INSTANCE
                .getBLURRED_RECT()
                .priority(this.rectPipeline())
                .color(RenderColors.INSTANCE.interpolateColor(color, color2, f2))
                .round(3.0f)
                .mix(ThemeColors.INSTANCE.getBLUR_MIX())
                .border(1.0f, RenderColors.INSTANCE.interpolateColor(color3, color4, f2))
                .draw(uiRect2.getX(), uiRect2.getY(), uiRect2.getWidth(), uiRect2.getHeight());
        float f3 = uiRect2.getY() + (uiRect2.getHeight() - 6.2f) * 0.46f - 0.3f;
        float f4 = uiRect2.getX() + uiRect2.getWidth() * 0.5f;
        if (f2 < 0.999f) {
            MsdfFont.drawCenteredText$default(
                    FontRegistry.INSTANCE.getGS_MEDIUM().priority(this.textPipeline()),
                    "Загрузить",
                    f4,
                    f3,
                    6.2f,
                    RenderColors.INSTANCE.setAlpha(
                            ThemeColors.title$default(ThemeColors.INSTANCE, 0.0f, 1, null),
                            0.78f * (1.0f - f2)),
                    0.0f,
                    32,
                    null);
        }
        if (f2 > 0.001f) {
            MsdfFont msdfFont = FontRegistry.INSTANCE.getGS_MEDIUM().priority(this.textPipeline());
            Color color5 = Color.WHITE;
            Intrinsics.checkNotNullExpressionValue(color5, "WHITE");
            MsdfFont.drawCenteredText$default(
                    msdfFont,
                    "Выгрузить",
                    f4,
                    f3,
                    6.2f,
                    RenderColors.INSTANCE.setAlpha(color5, f2),
                    0.0f,
                    32,
                    null);
        }
    }

    private final void renderViewPreview(float f, float f2) {
        int n;
        int n2;
        int n3;
        if (this.getSelectedCardName() == null) {
            return;
        }
        float f3 = f + 197.09999f;
        float f4 = f2 + 12.0f + 27.0f + 16.0f;
        float f5 = f4 + 8.0f + 8.0f;
        float f6 = 25.0f;
        int n4 = 4;
        int n5 = 0;
        while (n5 < n4) {
            n3 = n5++;
            n2 = 0;
            INSTANCE.renderViewSlot(f3 + (float) n3 * f6, f5);
        }
        this.renderViewSlot(f3 + (float) 8 * f6, f5);
        float f7 = f5 + 22.0f + 8.0f;
        n5 = 3;
        for (n3 = 0; n3 < n5; ++n3) {
            n2 = n3;
            n = 0;
            float f8 = f7 + (float) n2 * f6;
            int n6 = 9;
            int n7 = 0;
            while (n7 < n6) {
                int n8 = n7++;
                boolean bl = false;
                INSTANCE.renderViewSlot(f3 + (float) n8 * f6, f8);
            }
        }
        float f9 = f7 + (float) 2 * f6 + 22.0f + 8.0f;
        n3 = 9;
        n2 = 0;
        while (n2 < n3) {
            n = n2++;
            boolean bl = false;
            INSTANCE.renderViewSlot(f3 + (float) n * f6, f9);
        }
    }

    @Override
    public void init() {
        closing = false;
        searchText = "";
        searchFocused = false;
        this.reloadSavedCards();
        listScroll =
                RangesKt.coerceIn(
                        listScroll,
                        0.0f,
                        FriendPanelLayout.maxListScroll(this.getSavedCards().size()));
    }

    public final boolean renderSavedInventoryItems(
            @NotNull DrawContext drawContext, int n, int n2) {
        Ref.BooleanRef booleanRef;
        block10:
        {
            boolean bl;
            int n3;
            ItemStack itemStack;
            int n4;
            Object object;
            Object v1;
            block9:
            {
                Intrinsics.checkNotNullParameter(drawContext, "graphics");
                String string = this.getSelectedCardName();
                if (string == null) {
                    return false;
                }
                String string2 = string;
                Iterable iterable = this.getSavedCards();
                boolean bl2 = false;
                for (Object t : iterable) {
                    InventoryPresetCard inventoryPresetCard = (InventoryPresetCard) t;
                    boolean bl3 = false;
                    if (!Intrinsics.areEqual(inventoryPresetCard.getName(), string2)) continue;
                    v1 = t;
                    break block9;
                }
                v1 = null;
            }
            if ((object = (InventoryPresetCard) v1) == null
                    || (object = ((InventoryPresetCard) object).getSnapshot()) == null) {
                return false;
            }
            Object object2 = object;
            float f = (float) MinecraftAccess.getMc().getWindow().getScaledWidth() * 0.5f - 219.0f;
            float f2 =
                    (float) MinecraftAccess.getMc().getWindow().getScaledHeight() * 0.5f - 117.0f;
            float f3 = f + 197.09999f;
            float f4 = f2 + 12.0f + 27.0f + 16.0f;
            float f5 = f4 + 8.0f + 8.0f;
            float f6 = 25.0f;
            float f7 = f5 + 22.0f + 8.0f;
            float f8 = f7 + (float) 2 * f6 + 22.0f + 8.0f;
            booleanRef = new Ref.BooleanRef();
            Ref.ObjectRef<ItemStack> objectRef = new Ref.ObjectRef<ItemStack>();
            Iterable iterable = ((InventorySnapshot) object2).getArmor();
            boolean bl4 = false;
            int n5 = 0;
            for (Object t : iterable) {
                if ((n4 = n5++) < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                itemStack = (ItemStack) t;
                n3 = n4;
                bl = false;
                InventoryManagerScreen.renderSavedInventoryItems$renderStack(
                        drawContext,
                        n,
                        n2,
                        objectRef,
                        booleanRef,
                        itemStack,
                        f3 + (float) n3 * f6,
                        f5);
            }
            InventoryManagerScreen.renderSavedInventoryItems$renderStack(
                    drawContext,
                    n,
                    n2,
                    objectRef,
                    booleanRef,
                    ((InventorySnapshot) object2).getOffhand(),
                    f3 + (float) 8 * f6,
                    f5);
            iterable = ((InventorySnapshot) object2).getInventory();
            bl4 = false;
            n5 = 0;
            for (Object t : iterable) {
                if ((n4 = n5++) < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                itemStack = (ItemStack) t;
                n3 = n4;
                bl = false;
                InventoryManagerScreen.renderSavedInventoryItems$renderStack(
                        drawContext,
                        n,
                        n2,
                        objectRef,
                        booleanRef,
                        itemStack,
                        f3 + (float) (n3 % 9) * f6,
                        f7 + (float) (n3 / 9) * f6);
            }
            iterable = ((InventorySnapshot) object2).getHotbar();
            bl4 = false;
            n5 = 0;
            for (Object t : iterable) {
                if ((n4 = n5++) < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                itemStack = (ItemStack) t;
                n3 = n4;
                bl = false;
                InventoryManagerScreen.renderSavedInventoryItems$renderStack(
                        drawContext,
                        n,
                        n2,
                        objectRef,
                        booleanRef,
                        itemStack,
                        f3 + (float) n3 * f6,
                        f8);
            }
            ItemStack itemStack2 = (ItemStack) objectRef.element;
            if (itemStack2 == null) break block10;
            ItemStack itemStack3 = itemStack2;
            boolean bl5 = false;
            drawContext.drawItemTooltip(MinecraftAccess.getMc().textRenderer, itemStack3, n, n2);
            drawContext.drawDeferredElements();
        }
        return booleanRef.element;
    }

    @Override
    public void render(int n, int n2, float f) {
        float f2 = (float) MinecraftAccess.getMc().getWindow().getScaledWidth() * 0.5f - 219.0f;
        float f3 = (float) MinecraftAccess.getMc().getWindow().getScaledHeight() * 0.5f - 117.0f;
        Renderers.INSTANCE
                .getBLURRED_RECT()
                .priority(this.rectPipeline())
                .round(9.36f)
                .color(ThemeColors.panel$default(ThemeColors.INSTANCE, 0.0f, 1, null))
                .mix(ThemeColors.INSTANCE.getBLUR_MIX())
                .draw(f2, f3, 438.0f, 234.0f);
        Renderers.INSTANCE
                .getBLURRED_RECT()
                .priority(this.rectPipeline())
                .round(9.36f)
                .color(ThemeColors.surface$default(ThemeColors.INSTANCE, 0.0f, 1, null))
                .mix(ThemeColors.INSTANCE.getBLUR_MIX())
                .draw(f2 + 12.0f, f3 + 12.0f, 173.09999f, 210.0f);
        this.renderTopInfo(f2, f3);
        this.renderViewLabel(f2, f3);
        this.renderViewPreview(f2, f3);
        this.renderEmptyState(f2, f3);
        this.renderSearch(f2, f3);
        this.renderSavedCards(f2, f3, n, n2);
        this.renderPanelBorder(f2, f3);
    }

    private final boolean isShiftDown() {
        long l = MinecraftAccess.getMc().getWindow().getHandle();
        return GLFW.glfwGetKey(l, 340) == 1 || GLFW.glfwGetKey(l, 344) == 1;
    }

    private final void renderCardDelete(UiRect uiRect, float f, float f2) {
        if (f <= 0.001f) {
            return;
        }
        float f3 =
                uiRect.getX()
                        + (uiRect.getWidth()
                                        - MsdfFont.getWidth$default(
                                                FontRegistry.INSTANCE.getICON(),
                                                "i",
                                                6.2f,
                                                0.0f,
                                                4,
                                                null))
                                * 0.5f;
        float f4 =
                uiRect.getY()
                        + (uiRect.getHeight() - FontRegistry.INSTANCE.getICON().getHeight(6.2f))
                                * 0.5f
                        - 0.2f;
        Color color =
                RenderColors.INSTANCE.interpolateColor(
                        ThemeColors.INSTANCE.icon(0.42f * f),
                        ThemeColors.INSTANCE.title(0.82f * f),
                        f2);
        MsdfFont.drawText$default(
                FontRegistry.INSTANCE.getICON().priority(this.iconsPipeline()),
                "i",
                f3,
                f4,
                6.2f,
                color,
                0.0f,
                0.0f,
                0.0f,
                0,
                0.0f,
                992,
                null);
    }

    @Override
    public void close() {
        closing = true;
        searchFocused = false;
    }

    private final String getSelectedCardName() {
        return InventoryPresetController.INSTANCE.getSelectedName();
    }

    private final void renderPanelBorder(float f, float f2) {
        Renderers.INSTANCE
                .getBASIC_RECT()
                .priority(this.rectPipeline())
                .round(9.36f)
                .color(ThemeColors.INSTANCE.panel(0.0f))
                .border(1.0f, ThemeColors.INSTANCE.title(0.08f))
                .draw(f, f2, 438.0f, 234.0f);
    }

    private final void appendSearchText(String string) {
        if (((CharSequence) string).length() == 0 || searchText.length() >= 20) {
            return;
        }
        searchText = StringsKt.take(searchText + string, 20);
    }

    private final boolean handleCardActionClick(float f, float f2, float f3, float f4) {
        UiRect uiRect = FriendPanelLayout.cardListBounds(f, f2);
        if (!uiRect.contains(f3, f4)) {
            return false;
        }
        int n = ((Collection) this.getSavedCards()).size();
        for (int i = 0; i < n; ++i) {
            InventoryPresetCard inventoryPresetCard = this.getSavedCards().get(i);
            float f5 = uiRect.getY() + (float) i * 38.0f - listScroll;
            if (f5 + 33.0f < uiRect.getY() || f5 > uiRect.getY() + uiRect.getHeight()) continue;
            if (FriendPanelLayout.cardDeleteBounds(uiRect, f5).contains(f3, f4)) {
                if (!InventoryPresetController.INSTANCE.delete(i)) {
                    return true;
                }
                listScroll =
                        RangesKt.coerceIn(
                                listScroll,
                                0.0f,
                                FriendPanelLayout.maxListScroll(this.getSavedCards().size()));
                return true;
            }
            if (!FriendPanelLayout.cardActionBounds(uiRect, f5).contains(f3, f4)) continue;
            InventoryPresetController.INSTANCE.toggle(inventoryPresetCard);
            return true;
        }
        return false;
    }

    @Override
    public boolean shouldRemove() {
        return closing;
    }

    static {
        INSTANCE = new InventoryManagerScreen();
        searchText = "";
    }

    private final void addCardFromInput() {
        String string = ((Object) StringsKt.trim((CharSequence) searchText)).toString();
        if (((CharSequence) string).length() == 0) {
            return;
        }
        InventorySnapshot inventorySnapshot = this.captureInventory();
        if (inventorySnapshot == null) {
            return;
        }
        InventorySnapshot inventorySnapshot2 = inventorySnapshot;
        Object object = MinecraftAccess.getMc().world;
        if (object == null || (object = ((World) object).getRegistryManager()) == null) {
            return;
        }
        Object object2 = object;
        if (!InventoryPresetController.INSTANCE.add(
                string, inventorySnapshot2, (RegistryWrapper.WrapperLookup) object2)) {
            return;
        }
        searchText = "";
        listScroll = FriendPanelLayout.maxListScroll(this.getSavedCards().size());
    }

    private final void renderEmptyState(float f, float f2) {
        if (this.getSelectedCardName() != null) {
            return;
        }
        float f3 = f + 197.09999f;
        float f4 = f2 + 12.0f + 27.0f + 8.0f;
        float f5 = 228.90001f;
        float f6 = 175.0f;
        float f7 = 11.0f;
        MsdfFont.drawCenteredText$default(
                FontRegistry.INSTANCE.getGS_MEDIUM().priority(this.textPipeline()),
                "Здесь пока что пусто",
                f3 + f5 * 0.5f,
                f4 + (f6 - f7) * 0.46f,
                f7,
                ThemeColors.INSTANCE.value(0.5f),
                0.0f,
                32,
                null);
    }
}
