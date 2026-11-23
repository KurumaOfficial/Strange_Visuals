package kotakbaz.rain.ui.menu.layout;

import kotakbaz.rain.ui.inventory.UiRect;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

import org.jetbrains.annotations.NotNull;

public final class FriendPanelLayout {
    public static final float TOP_INFO_PADDING = 5.0F;
    @NotNull public static final String INFO_ICON = "N";
    @NotNull public static final String INFO_DESCRIPTION = "Менеджер инвентарей";
    public static final float PANEL_WIDTH = 438.0F;
    @NotNull public static final String EMPTY_STATE_TEXT = "Здесь пока что пусто";
    public static final float VIEW_PREVIEW_GAP = 8.0F;
    public static final float CARD_HEIGHT = 33.0F;
    public static final float CORNER_RADIUS = 9.36F;
    public static final float SEARCH_INSET = 8.0F;
    public static final float VIEW_PREVIEW_RADIUS = 1.0F;
    @NotNull public static final String INFO_TITLE = "InvManager";
    @NotNull public static final String SEARCH_PLACEHOLDER = "Введите название..";
    public static final float CONTENT_TEXT_SIZE = 8.0F;
    public static final float CARD_ACTION_TEXT_SIZE = 6.2F;
    public static final float VIEW_LABEL_GAP = 16.0F;
    public static final float SEARCH_TEXT_OFFSET_X = 1.0F;
    public static final float VIEW_PREVIEW_ROW_GAP = 8.0F;
    public static final float ADD_ICON_X_OFFSET = -0.7F;
    @NotNull public static final String VIEW_LABEL_TEXT = "Просмотр:";
    public static final float LEFT_PANEL_WIDTH = 197.09999F;
    public static final float CARD_ACTION_WIDTH = 42.0F;
    @NotNull public static final String SEARCH_ICON = "g";
    public static final float VIEW_LABEL_SIZE = 8.0F;
    public static final float PANEL_HEIGHT = 234.0F;
    public static final float CARD_DELETE_GAP = 3.0F;
    public static final float VIEW_PREVIEW_SIZE = 22.0F;
    public static final float CARD_NAME_OFFSET_X = 1.0F;
    public static final float CARD_LIST_TOP_GAP = 8.0F;
    public static final float CARD_PADDING = 5.0F;
    public static final float CARD_DELETE_AREA_SIZE = 14.0F;
    public static final float CARD_SCROLL_STEP = 38.0F;
    public static final int MAX_CARD_NAME_LENGTH = 20;
    public static final float CARD_GAP = 5.0F;
    public static final float SEARCH_ACTION_GAP = 5.0F;
    public static final float INNER_PANEL_INSET = 12.0F;
    public static final float TOP_INFO_HEIGHT = 27.0F;
    public static final float CARD_ACTION_HEIGHT = 17.0F;
    public static final float VIEW_PREVIEW_ITEM_GAP = 3.0F;
    public static final float CARD_DELETE_ICON_SIZE = 6.2F;

    @NotNull
    public static final UiRect cardDeleteBounds(@NotNull UiRect var0, float var1) {
        Intrinsics.checkNotNullParameter(var0, "list");
        UiRect var2 = cardActionBounds(var0, var1);
        return new UiRect(var2.getX() - 3.0F - 14.0F, var1 + 9.5F, 14.0F, 14.0F);
    }

    @NotNull
    public static final UiRect cardActionBounds(@NotNull UiRect var0, float var1) {
        Intrinsics.checkNotNullParameter(var0, "list");
        return new UiRect(var0.getX() + var0.getWidth() - 7.5F - 42.0F, var1 + 8.0F, 42.0F, 17.0F);
    }

    @NotNull
    public static final SearchRowLayout searchLayout(float var0, float var1) {
        float var2 = var0 + 12.0F + 8.0F;
        float var3 = var1 + 12.0F + 8.0F;
        float var4 = 157.09999F;
        float var5 = var4 - 5.0F - 27.0F;
        return new SearchRowLayout(var2, var3, var5, var2 + var5 + 5.0F, var4);
    }

    public static final float maxListScroll(int var0) {
        float var1 = RangesKt.coerceAtLeast(var0 * 38.0F - 5.0F, 0.0F);
        float var2 = 159.0F;
        return RangesKt.coerceAtLeast(var1 - var2, 0.0F);
    }

    @NotNull
    public static final UiRect cardListBounds(float var0, float var1) {
        SearchRowLayout var2 = searchLayout(var0, var1);
        float var3 = var2.getY() + 27.0F + 8.0F;
        float var4 = var1 + 234.0F - 12.0F - 8.0F;
        return new UiRect(
                var2.getSearchX(),
                var3,
                var2.getRowWidth(),
                RangesKt.coerceAtLeast(var4 - var3, 0.0F));
    }
}
