package kotakbaz.rain.ui.menu.component;

import com.mojang.blaze3d.textures.GpuTexture;

import kotakbaz.rain.account.PlayerSkinCache;
import kotakbaz.rain.client.ThemeColors;
import kotakbaz.rain.compat.KotlinDefaults;
import kotakbaz.rain.friend.FriendManager;
import kotakbaz.rain.friend.FriendManagerAddResult;
import kotakbaz.rain.friend.FriendManagerFriendEntry;
import kotakbaz.rain.friend.FriendManagerRemoveResult;
import kotakbaz.rain.render.Renderers;
import kotakbaz.rain.render.color.RenderColors;
import kotakbaz.rain.render.font.FontRegistry;
import kotakbaz.rain.render.font.MsdfFont;
import kotakbaz.rain.render.pipeline.ClientRenderPipeline;
import kotakbaz.rain.render.shape.TextureRectRenderer;
import kotakbaz.rain.render.state.ScissorState;
import kotakbaz.rain.ui.animation.AnimatedList;
import kotakbaz.rain.ui.animation.AnimatedListItem;
import kotakbaz.rain.ui.animation.AnimatedText;
import kotakbaz.rain.ui.animation.AnimatedTextLayer;
import kotakbaz.rain.ui.animation.AnimationUtil;
import kotakbaz.rain.ui.animation.Easings;
import kotakbaz.rain.ui.animation.easing.StandardDecelerateEasingAdapter;
import kotakbaz.rain.ui.api.BaseComponent;
import kotakbaz.rain.ui.api.PipelinedRender;
import kotakbaz.rain.ui.menu.render.EmptyStateRenderer;
import kotakbaz.rain.util.MinecraftAccess;
import kotakbaz.rain.util.ScrollUtil;
import kotakbaz.rain.util.entity.EntityUtils;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.texture.GlTexture;
import net.minecraft.util.Identifier;

import org.jetbrains.annotations.NotNull;
import org.lwjgl.glfw.GLFW;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

public final class FriendsCategoryComponent extends BaseComponent implements PipelinedRender {
    private final float headV1;
    @NotNull private final AnimatedList<String, FriendManagerFriendEntry> listAnimations;
    private final float footerReservedHeight;
    private final float inputHeight;
    private final float headU1;
    @NotNull private final AnimatedText emptyTextTransition;
    @NotNull private List<AnimatedListItem<FriendManagerFriendEntry>> renderedFriends;
    private final float headU2;
    private float cachedTotalHeight;
    private final float headOverlayV1;
    @NotNull private String friendNameText;
    @NotNull private final AnimationUtil createButtonAnimation;
    private final float createButtonWidth;
    private final float headOverlayU1;
    private final float contentTopOffset;
    @NotNull private final AnimationUtil createButtonHoverAnimation;
    @NotNull private final AnimationUtil emptyStateAnimation;
    private final float panelWidth;
    private float cachedViewHeight;
    private final int columns;
    private final float skinTextureSize;
    @NotNull private String normalizedSearch;
    @NotNull private ScrollUtil scroll;
    private final float headV2;
    private final int nameFieldMaxLength;
    @NotNull private final HashMap<String, AnimationUtil> deleteHoverAnimations;
    @NotNull private final AnimationUtil inputFocusAnimation;
    private final float headOverlayV2;
    private final float badgeSize;
    private boolean inputFocused;
    @NotNull private final HashMap<String, AnimationUtil> cardHoverAnimations;
    private final float skinUvScale;
    private final float rowHeight;
    private final float headOverlayU2;

    @Override
    public void render(int n, int n2, float f) {
        super.render(n, n2, f);
        FriendsCategoryComponentPanelArea friendsCategoryComponentPanelArea = this.contentArea();
        FriendsCategoryComponentPanelArea friendsCategoryComponentPanelArea2 =
                this.footerArea(friendsCategoryComponentPanelArea);
        FriendsCategoryComponentPanelArea friendsCategoryComponentPanelArea3 =
                this.listArea(
                        friendsCategoryComponentPanelArea, friendsCategoryComponentPanelArea2);
        List<FriendManagerFriendEntry> list = this.filteredFriends();
        this.renderedFriends =
                this.listAnimations.update(list, FriendsCategoryComponent::render$lambda$0);
        this.cachedTotalHeight = this.contentHeight(list.size());
        this.cachedViewHeight = friendsCategoryComponentPanelArea3.getHeight();
        this.scroll.setMax(
                RangesKt.coerceAtLeast(this.cachedTotalHeight - this.cachedViewHeight, 0.0f));
        this.scroll.update();
        this.renderList(
                friendsCategoryComponentPanelArea3,
                this.renderedFriends,
                this.scroll.value(),
                n,
                n2);
        Easings easings = Easings.INSTANCE;
        float f2 =
                RangesKt.coerceIn(
                        this.emptyStateAnimation.animate(
                                list.isEmpty() ? 1.0f : 0.0f,
                                190.0f,
                                new StandardDecelerateEasingAdapter(easings)),
                        0.0f,
                        1.0f);
        if (f2 > 0.001f) {
            this.renderEmptyState(friendsCategoryComponentPanelArea3, f2);
        }
        this.renderFooter(friendsCategoryComponentPanelArea2, n, n2);
    }

    @Override
    @NotNull
    public ClientRenderPipeline rectPipeline() {
        return ClientRenderPipeline.GUI_RECT;
    }

    private final boolean isShiftDown() {
        long l = MinecraftAccess.getMc().getWindow().getHandle();
        return GLFW.glfwGetKey(l, 340) == 1 || GLFW.glfwGetKey(l, 344) == 1;
    }

    public final void resetScroll() {
        this.scroll = new ScrollUtil(0.0f, 1, null);
    }

    public FriendsCategoryComponent(float f, float f2) {
        super();
        this.panelWidth = f;
        this.contentTopOffset = f2;
        this.skinTextureSize = 64.0f;
        this.skinUvScale = 0.015625f;
        this.headU1 = 8.0f * this.skinUvScale;
        this.headV1 = 8.0f * this.skinUvScale;
        this.headU2 = 16.0f * this.skinUvScale;
        this.headV2 = 16.0f * this.skinUvScale;
        this.headOverlayU1 = 40.0f * this.skinUvScale;
        this.headOverlayV1 = 8.0f * this.skinUvScale;
        this.headOverlayU2 = 48.0f * this.skinUvScale;
        this.headOverlayV2 = 16.0f * this.skinUvScale;
        this.columns = 2;
        this.rowHeight = 33.0f;
        this.badgeSize = 18.0f;
        this.inputHeight = 22.0f;
        this.footerReservedHeight = 30.0f;
        this.createButtonWidth = 86.0f;
        this.nameFieldMaxLength = 16;
        this.deleteHoverAnimations = new HashMap();
        this.cardHoverAnimations = new HashMap();
        this.listAnimations = new AnimatedList(0.0f, 0.0f, 3, null);
        this.inputFocusAnimation = new AnimationUtil(0.0f, 1, null);
        this.createButtonAnimation = new AnimationUtil(0.0f, 1, null);
        this.createButtonHoverAnimation = new AnimationUtil(0.0f, 1, null);
        this.emptyStateAnimation = new AnimationUtil(0.0f, 1, null);
        this.emptyTextTransition = new AnimatedText(0.0f, 0.0f, 3, null);
        this.renderedFriends = CollectionsKt.emptyList();
        this.scroll = new ScrollUtil(0.0f, 1, null);
        this.normalizedSearch = "";
        this.friendNameText = "";
    }

    private final void renderList(
            FriendsCategoryComponentPanelArea friendsCategoryComponentPanelArea,
            List<AnimatedListItem<FriendManagerFriendEntry>> list,
            float f,
            int n,
            int n2) {
        if (friendsCategoryComponentPanelArea.getWidth() <= 0.0f
                || friendsCategoryComponentPanelArea.getHeight() <= 0.0f) {
            return;
        }
        ScissorState.INSTANCE.start(
                friendsCategoryComponentPanelArea.getLeft(),
                friendsCategoryComponentPanelArea.getTop(),
                friendsCategoryComponentPanelArea.getWidth(),
                friendsCategoryComponentPanelArea.getHeight());
        Iterable iterable = list;
        boolean bl = false;
        for (Object t : iterable) {
            AnimatedListItem animatedListItem = (AnimatedListItem) t;
            boolean bl2 = false;
            FriendsCategoryComponentPanelArea friendsCategoryComponentPanelArea2 =
                    this.friendCardBounds(
                            friendsCategoryComponentPanelArea, animatedListItem.getPosition(), f);
            if (friendsCategoryComponentPanelArea2.getTop() + this.rowHeight
                            < friendsCategoryComponentPanelArea.getTop()
                    || friendsCategoryComponentPanelArea2.getTop()
                            > friendsCategoryComponentPanelArea.getTop()
                                    + friendsCategoryComponentPanelArea.getHeight()) continue;
            this.renderRow(
                    (FriendManagerFriendEntry) animatedListItem.getValue(),
                    friendsCategoryComponentPanelArea2.getLeft(),
                    friendsCategoryComponentPanelArea2.getTop()
                            + (1.0f - animatedListItem.getPresence()) * 4.0f,
                    friendsCategoryComponentPanelArea2.getWidth(),
                    n,
                    n2,
                    animatedListItem.getPresence());
        }
        ScissorState.INSTANCE.end();
    }

    private final String trimToWidth(String string, float f, float f2) {
        if (f <= 0.0f) {
            return "";
        }
        if (MsdfFont.getWidth$default(this.getDefaultFont(), string, f2, 0.0f, 4, null) <= f) {
            return string;
        }
        String string2 = string;
        while (((CharSequence) string2).length() > 0
                && MsdfFont.getWidth$default(
                                this.getDefaultFont(), string2 + "...", f2, 0.0f, 4, null)
                        > f) {
            string2 = StringsKt.dropLast(string2, 1);
        }
        return ((CharSequence) string2).length() == 0 ? "" : string2 + "...";
    }

    private final boolean insideInputBox(
            FriendsCategoryComponentPanelArea friendsCategoryComponentPanelArea,
            float f,
            float f2) {
        FriendsCategoryComponentPanelArea friendsCategoryComponentPanelArea2 =
                this.inputBounds(friendsCategoryComponentPanelArea);
        return this.inside(friendsCategoryComponentPanelArea2, f, f2);
    }

    private final boolean canAddFriend() {
        String string = ((Object) StringsKt.trim((CharSequence) this.friendNameText)).toString();
        return this.isValidFriendName(string) && !FriendManager.INSTANCE.isFriend(string);
    }

    @Override
    public void onMouseScroll(int n, int n2, float f) {
        super.onMouseScroll(n, n2, f);
        FriendsCategoryComponentPanelArea friendsCategoryComponentPanelArea = this.contentArea();
        FriendsCategoryComponentPanelArea friendsCategoryComponentPanelArea2 =
                this.footerArea(friendsCategoryComponentPanelArea);
        FriendsCategoryComponentPanelArea friendsCategoryComponentPanelArea3 =
                this.listArea(
                        friendsCategoryComponentPanelArea, friendsCategoryComponentPanelArea2);
        if (!this.inside(friendsCategoryComponentPanelArea3, n, n2)) {
            return;
        }
        this.scrollWheel(f);
    }

    private final float inputRowTop(
            FriendsCategoryComponentPanelArea friendsCategoryComponentPanelArea) {
        return friendsCategoryComponentPanelArea.getTop()
                + (friendsCategoryComponentPanelArea.getHeight() - this.inputHeight) * 0.5f;
    }

    public static /* synthetic */ void setScrollProgress$default(
            FriendsCategoryComponent friendsCategoryComponent,
            float f,
            boolean bl,
            int n,
            Object object) {
        if ((n & 2) != 0) {
            bl = false;
        }
        friendsCategoryComponent.setScrollProgress(f, bl);
    }

    private final boolean isInsideDelete(float f, float f2, float f3, float f4, float f5) {
        float f6 = 14.0f;
        float f7 = this.deleteAreaX(f, f3);
        float f8 = f2 + (this.rowHeight - f6) * 0.5f;
        return f4 >= f7 && f4 <= f7 + f6 && f5 >= f8 && f5 <= f8 + f6;
    }

    public final void setScrollProgress(float f, boolean bl) {
        float f2 = this.scroll.max();
        if (f2 <= 0.0f) {
            this.scroll.setValue(0.0f).setTargetValue(0.0f);
            return;
        }
        float f3 = -f2 * RangesKt.coerceIn(f, 0.0f, 1.0f);
        this.scroll.setTargetValue(f3);
        if (bl) {
            this.scroll.setValue(f3);
        }
    }

    private final float contentHeight(int n) {
        if (n <= 0) {
            return 0.0f;
        }
        int n2 = (n + this.columns - 1) / this.columns;
        return (float) n2 * this.rowHeight + (float) (n2 + -1) * this.getPadding();
    }

    @Override
    @NotNull
    public ClientRenderPipeline iconsPipeline() {
        return ClientRenderPipeline.GUI_SPECIAL;
    }

    public final float scrollOffsetValue() {
        return this.scroll.value();
    }

    private final float deleteAreaX(float f, float f2) {
        float f3 = 8.0f;
        float f4 = 14.0f;
        float f5 = this.deleteIconX(f, f2, f3);
        return f5
                - (f4 - MsdfFont.getWidth$default(this.getIconFont(), "i", f3, 0.0f, 4, null))
                        * 0.5f;
    }

    private final FriendsCategoryComponentPanelArea listArea(
            FriendsCategoryComponentPanelArea friendsCategoryComponentPanelArea,
            FriendsCategoryComponentPanelArea friendsCategoryComponentPanelArea2) {
        float f =
                RangesKt.coerceAtLeast(
                        friendsCategoryComponentPanelArea2.getTop()
                                - friendsCategoryComponentPanelArea.getTop()
                                - this.getPadding(),
                        0.0f);
        return new FriendsCategoryComponentPanelArea(
                friendsCategoryComponentPanelArea.getLeft(),
                friendsCategoryComponentPanelArea.getTop(),
                friendsCategoryComponentPanelArea.getWidth(),
                f);
    }

    private final FriendsCategoryComponentPanelArea contentArea() {
        float f = this.getX() + this.panelWidth + this.getPadding();
        float f2 = this.getX() + this.getWidth() - 13.333f;
        float f3 = this.getY() + this.contentTopOffset;
        float f4 = RangesKt.coerceAtLeast(f2 - f, 0.0f);
        float f5 =
                RangesKt.coerceAtLeast(
                        this.getY() + this.getHeight() - f3 - this.getPadding(), 0.0f);
        return new FriendsCategoryComponentPanelArea(f, f3, f4, f5);
    }

    public final void scrollWheel(float f) {
        this.scroll.scroll(f * 2.5f);
    }

    private final void createFriend() {
        if (!this.canAddFriend()) {
            return;
        }
        if (FriendManager.INSTANCE.add(
                        ((Object) StringsKt.trim((CharSequence) this.friendNameText)).toString())
                != FriendManagerAddResult.ADDED) {
            return;
        }
        this.friendNameText = "";
        this.scroll = new ScrollUtil(0.0f, 1, null);
    }

    private final List<FriendManagerFriendEntry> filteredFriends() {
        List<FriendManagerFriendEntry> list = FriendManager.INSTANCE.getFriendEntries();
        if (StringsKt.isBlank(this.normalizedSearch)) {
            return list;
        }
        Iterable iterable = list;
        boolean bl = false;
        Iterable iterable2 = iterable;
        Collection collection = new ArrayList();
        boolean bl2 = false;
        for (Object t : iterable2) {
            FriendManagerFriendEntry friendManagerFriendEntry = (FriendManagerFriendEntry) t;
            boolean bl3 = false;
            String string = friendManagerFriendEntry.getName().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
            if (!KotlinDefaults.contains$default(
                    (CharSequence) string, this.normalizedSearch, false, 2, null)) continue;
            collection.add(t);
        }
        return (List) collection;
    }

    private final boolean inside(float f, float f2, float f3, float f4, float f5, float f6) {
        return f5 >= f && f5 <= f + f3 && f6 >= f2 && f6 <= f2 + f4;
    }

    private final boolean isAllowedFriendNameKey(String string) {
        boolean bl;
        block1:
        {
            CharSequence charSequence = string;
            boolean bl2 = false;
            for (int i = 0; i < charSequence.length(); ++i) {
                char c;
                char c2 = c = charSequence.charAt(i);
                boolean bl3 = false;
                if (Character.isLetterOrDigit(c2) || c2 == '_') continue;
                bl = false;
                break block1;
            }
            bl = true;
        }
        return bl;
    }

    private final boolean inside(
            FriendsCategoryComponentPanelArea friendsCategoryComponentPanelArea,
            float f,
            float f2) {
        return this.inside(
                friendsCategoryComponentPanelArea.getLeft(),
                friendsCategoryComponentPanelArea.getTop(),
                friendsCategoryComponentPanelArea.getWidth(),
                friendsCategoryComponentPanelArea.getHeight(),
                f,
                f2);
    }

    @Override
    public void onMouseClick(int n, int n2, int n3) {
        super.onMouseClick(n, n2, n3);
        if (n3 != 0) {
            return;
        }
        FriendsCategoryComponentPanelArea friendsCategoryComponentPanelArea = this.contentArea();
        if (!this.inside(friendsCategoryComponentPanelArea, n, n2)) {
            this.clearInputFocus();
            return;
        }
        FriendsCategoryComponentPanelArea friendsCategoryComponentPanelArea2 =
                this.footerArea(friendsCategoryComponentPanelArea);
        if (this.insideInputBox(friendsCategoryComponentPanelArea2, n, n2)) {
            this.inputFocused = true;
            return;
        }
        if (this.insideCreateButton(friendsCategoryComponentPanelArea2, n, n2)) {
            this.inputFocused = true;
            this.createFriend();
            return;
        }
        FriendsCategoryComponentPanelArea friendsCategoryComponentPanelArea3 =
                this.listArea(
                        friendsCategoryComponentPanelArea, friendsCategoryComponentPanelArea2);
        if (this.inside(friendsCategoryComponentPanelArea3, n, n2)) {
            Object object;
            Object object2;
            Iterable iterable = this.renderedFriends;
            boolean bl = false;
            Iterable iterable2 = iterable;
            Collection collection2 = new ArrayList();
            boolean bl2 = false;
            Iterator iterator2 = iterable2.iterator();
            while (iterator2.hasNext()) {
                object2 = iterator2.next();
                object = (AnimatedListItem) object2;
                boolean bl3 = false;
                if (!((AnimatedListItem) object).getPresent()) continue;
                collection2.add(object2);
            }
            iterable = (List) collection2;
            bl = false;
            for (Object collection2$loopElement : iterable) {
                AnimatedListItem animatedListItem =
                        (AnimatedListItem) ((Object) collection2$loopElement);
                boolean bl4 = false;
                object2 = (FriendManagerFriendEntry) animatedListItem.getValue();
                object =
                        this.friendCardBounds(
                                friendsCategoryComponentPanelArea3,
                                animatedListItem.getPosition(),
                                this.scroll.value());
                if (!this.inside((FriendsCategoryComponentPanelArea) object, n, n2)
                        || !this.isInsideDelete(
                                ((FriendsCategoryComponentPanelArea) object).getLeft(),
                                ((FriendsCategoryComponentPanelArea) object).getTop(),
                                ((FriendsCategoryComponentPanelArea) object).getWidth(),
                                n,
                                n2)) continue;
                if (FriendManager.INSTANCE.remove(((FriendManagerFriendEntry) object2).getName())
                        == FriendManagerRemoveResult.REMOVED) {
                    this.deleteHoverAnimations.remove(
                            ((FriendManagerFriendEntry) object2).getName());
                    this.cardHoverAnimations.remove(((FriendManagerFriendEntry) object2).getName());
                }
                this.clearInputFocus();
                return;
            }
        }
        this.clearInputFocus();
    }

    private final void renderRow(
            FriendManagerFriendEntry friendManagerFriendEntry,
            float f,
            float f2,
            float f3,
            int n,
            int n2,
            float f4) {
        Object animationUtil;
        Object object;
        Object object2;
        Object object3;
        String string = friendManagerFriendEntry.getName();
        boolean bl = this.inside(f, f2, f3, this.rowHeight, n, n2);
        boolean bl2 = bl && this.isInsideDelete(f, f2, f3, n, n2);
        java.util.Map object4$map = this.deleteHoverAnimations;
        Object object5 = string;
        boolean bl3 = false;
        Object v = object4$map.get(object5);
        if (v == null) {
            boolean bl4 = false;
            object3 = new AnimationUtil(0.0f, 1, null);
            object4$map.put(object5, object3);
            object2 = object3;
        } else {
            object2 = v;
        }
        AnimationUtil animationUtil2 = (AnimationUtil) object2;
        java.util.Map object5$map = this.cardHoverAnimations;
        Object object6 = string;
        boolean bl5 = false;
        object3 = object5$map.get(object6);
        if (object3 == null) {
            boolean bl6 = false;
            object = new AnimationUtil(0.0f, 1, null);
            object5$map.put(object6, object);
            animationUtil = object;
        } else {
            animationUtil = object3;
        }
        AnimationUtil object4 = (AnimationUtil) animationUtil;
        object6 = Easings.INSTANCE;
        float f5 =
                animationUtil2.animate(
                        bl2 ? 1.0f : 0.0f,
                        180.0f,
                        new StandardDecelerateEasingAdapter((Easings) object6));
        Easings easings = Easings.INSTANCE;
        float f6 =
                RangesKt.coerceIn(
                        (object4)
                                .animate(
                                        bl ? 1.0f : 0.0f,
                                        180.0f,
                                        new StandardDecelerateEasingAdapter(easings)),
                        0.0f,
                        1.0f);
        float f7 = this.getAlpha() * f4;
        object3 = ThemeColors.INSTANCE.surface(f7 * (0.03f + 0.02f * f6));
        object = ThemeColors.INSTANCE.title(f7 * (0.06f + 0.06f * f6));
        Color color = ThemeColors.INSTANCE.surface(f7 * (0.08f + 0.025f * f6));
        Color color2 = ThemeColors.INSTANCE.title(f7 * 0.84f);
        Color color3 = ThemeColors.INSTANCE.value(f7 * 0.5f);
        Color color4 =
                RenderColors.INSTANCE.interpolateColor(
                        ThemeColors.INSTANCE.icon(f7 * (0.28f + 0.18f * f5)),
                        ThemeColors.INSTANCE.title(f7 * (0.35f + 0.35f * f5)),
                        f5);
        Renderers.INSTANCE
                .getBLURRED_RECT()
                .priority(this.rectPipeline())
                .color((Color) object3)
                .round(4.0f)
                .mix(ThemeColors.INSTANCE.getBLUR_MIX())
                .border(1.0f, (Color) object)
                .draw(f, f2, f3, this.rowHeight);
        Renderers.INSTANCE
                .getBASIC_RECT()
                .priority(this.rectPipeline())
                .color(ThemeColors.INSTANCE.title(f7 * 0.72f))
                .round(0.3f)
                .draw(f + f3 - this.getPadding() * 1.5f, f2 + this.getPadding(), 2.5f, 2.5f);
        float f8 = f + this.getPadding() * 1.3f;
        float f9 = f2 + (this.rowHeight - this.badgeSize) * 0.5f;
        Renderers.INSTANCE
                .getBASIC_RECT()
                .priority(this.rectPipeline())
                .color(color)
                .round(4.0f)
                .draw(f8, f9, this.badgeSize, this.badgeSize);
        this.renderFriendFace(friendManagerFriendEntry, f8, f9, this.badgeSize, f7);
        float f10 = f8 + this.badgeSize + this.getPadding() * 1.15f;
        float f11 =
                RangesKt.coerceAtLeast(
                        this.deleteAreaX(f, f3) - this.getPadding() * 0.6f - f10, 0.0f);
        float f12 = 8.0f;
        float f13 = 5.6f;
        float f14 = f2 + this.getPadding() * 1.5f;
        float f15 = f14 + this.getDefaultFont().getHeight(f12) + this.getPadding() / 1.5f;
        String string2 = "Добавлен: " + friendManagerFriendEntry.getAddedAt();
        MsdfFont.drawText$default(
                this.getDefaultFont().priority(this.textPipeline()),
                this.trimToWidth(string, f11, f12),
                f10,
                f14,
                f12,
                color2,
                0.0f,
                0.0f,
                0.0f,
                0,
                0.0f,
                992,
                null);
        MsdfFont.drawText$default(
                this.getDefaultFont().priority(this.textPipeline()),
                this.trimToWidth(string2, f11, f13),
                f10,
                f15,
                f13,
                color3,
                0.0f,
                0.0f,
                0.0f,
                0,
                0.0f,
                992,
                null);
        float f16 = 6.2f;
        float f17 = this.deleteIconX(f, f3, f16);
        float f18 = f2 + (this.rowHeight - this.getIconFont().getHeight(f16)) * 0.5f - 0.2f;
        MsdfFont.drawText$default(
                this.getIconFont().priority(this.iconsPipeline()),
                "i",
                f17,
                f18,
                f16,
                color4,
                0.0f,
                0.0f,
                0.0f,
                0,
                0.0f,
                992,
                null);
    }

    private final void pasteFriendName() {
        String string;
        String string2 =
                GLFW.glfwGetClipboardString(MinecraftAccess.getMc().getWindow().getHandle());
        if (string2 == null) {
            return;
        }
        String string3 = string = string2;
        boolean bl = false;
        CharSequence charSequence = string3;
        StringBuilder appendable = new StringBuilder();
        boolean bl2 = false;
        int n = charSequence.length();
        for (int i = 0; i < n; ++i) {
            char c;
            char c2 = c = charSequence.charAt(i);
            boolean bl3 = false;
            if (!(Character.isLetterOrDigit(c2) || c2 == '_')) continue;
            appendable.append(c);
        }
        String string4 = ((StringBuilder) appendable).toString();
        this.appendFriendName(string4);
    }

    private final void renderInputBox(
            FriendsCategoryComponentPanelArea friendsCategoryComponentPanelArea,
            String string,
            String string2,
            String string3,
            boolean bl) {
        boolean bl2;
        Object object = Easings.INSTANCE;
        float f =
                RangesKt.coerceIn(
                        this.inputFocusAnimation.animate(
                                bl ? 1.0f : 0.0f,
                                190.0f,
                                new StandardDecelerateEasingAdapter((Easings) object)),
                        0.0f,
                        1.0f);
        object = ThemeColors.INSTANCE.surface((0.01f + 0.03f * f) * this.getAlpha());
        Color color = ThemeColors.INSTANCE.title((0.07f + 0.04f * f) * this.getAlpha());
        boolean bl3 = !StringsKt.isBlank(string);
        Color color2 =
                bl3
                        ? ThemeColors.INSTANCE.title(0.76f * this.getAlpha())
                        : ThemeColors.INSTANCE.value(0.45f * this.getAlpha());
        Color color3 =
                RenderColors.INSTANCE.interpolateColor(
                        ThemeColors.INSTANCE.icon(0.55f * this.getAlpha()),
                        ThemeColors.INSTANCE.title(0.72f * this.getAlpha()),
                        Math.max(f, bl3 ? 1.0f : 0.0f));
        float f2 = this.inputHeight * 0.27f;
        float f3 = this.inputHeight * 0.31f;
        float f4 = friendsCategoryComponentPanelArea.getLeft() + this.getPadding() * 1.15f;
        float f5 =
                friendsCategoryComponentPanelArea.getTop()
                        + (friendsCategoryComponentPanelArea.getHeight() - f3) * 0.5f;
        float f6 =
                f4
                        + MsdfFont.getWidth$default(this.getIconFont(), string3, f3, 0.0f, 4, null)
                        + 4.0f;
        float f7 =
                friendsCategoryComponentPanelArea.getTop()
                        + (friendsCategoryComponentPanelArea.getHeight() - f2) * 0.46f;
        String string4 = bl3 ? string : (bl ? " " : string2);
        float f8 =
                RangesKt.coerceAtLeast(
                        friendsCategoryComponentPanelArea.getWidth()
                                - (f6 - friendsCategoryComponentPanelArea.getLeft())
                                - this.getPadding() * 1.2f,
                        0.0f);
        String string5 = this.trimToWidth(string4, f8, f2);
        MsdfFont msdfFont = FontRegistry.INSTANCE.getGS_MEDIUM().priority(this.textPipeline());
        Renderers.INSTANCE
                .getBASIC_RECT()
                .priority(this.rectPipeline())
                .color((Color) object)
                .round(4.0f)
                .border(1.0f, color)
                .draw(
                        friendsCategoryComponentPanelArea.getLeft(),
                        friendsCategoryComponentPanelArea.getTop(),
                        friendsCategoryComponentPanelArea.getWidth(),
                        friendsCategoryComponentPanelArea.getHeight());
        MsdfFont.drawText$default(
                this.getIconFont().priority(this.iconsPipeline()),
                string3,
                f4,
                f5,
                f3,
                color3,
                0.0f,
                0.0f,
                0.0f,
                0,
                0.0f,
                992,
                null);
        MsdfFont.drawText$default(
                msdfFont, string5, f6, f7, f2, color2, 0.0f, 0.0f, 0.0f, 0, 0.0f, 992, null);
        boolean bl4 = bl2 = bl && System.currentTimeMillis() / 450L % 2L == 0L;
        if (!bl2) {
            return;
        }
        String string6 = bl3 ? string5 : "";
        float f9 = f6 + MsdfFont.getWidth$default(msdfFont, string6, f2, 0.0f, 4, null) + 1.0f;
        MsdfFont.drawText$default(
                msdfFont,
                "|",
                f9,
                f7,
                f2,
                ThemeColors.INSTANCE.title(0.86f * this.getAlpha()),
                0.0f,
                0.0f,
                0.0f,
                0,
                0.0f,
                992,
                null);
    }

    private final void drawSkinHeadPart(
            int n,
            float f,
            float f2,
            float f3,
            float f4,
            float f5,
            float f6,
            float f7,
            float f8,
            float f9) {
        TextureRectRenderer textureRectRenderer =
                Renderers.INSTANCE
                        .getTEXTURE_RECT()
                        .priority(this.iconsPipeline())
                        .texture(n)
                        .pixelated(this.skinTextureSize);
        Color color = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(color, "WHITE");
        textureRectRenderer.draw(f, f2, f3, f3, color, f4, 0.0f, f5, f8, f7 - f5, f6 - f8, f9);
    }

    @Override
    @NotNull
    public ClientRenderPipeline textPipeline() {
        return ClientRenderPipeline.GUI_TEXT;
    }

    private final FriendsCategoryComponentPanelArea createButtonBounds(
            FriendsCategoryComponentPanelArea friendsCategoryComponentPanelArea) {
        return new FriendsCategoryComponentPanelArea(
                friendsCategoryComponentPanelArea.getLeft()
                        + friendsCategoryComponentPanelArea.getWidth()
                        - this.createButtonWidth,
                this.inputRowTop(friendsCategoryComponentPanelArea),
                this.createButtonWidth,
                this.inputHeight);
    }

    private final void appendFriendName(String string) {
        if (((CharSequence) string).length() == 0) {
            return;
        }
        if (this.friendNameText.length() >= this.nameFieldMaxLength) {
            return;
        }
        this.friendNameText = StringsKt.take(this.friendNameText + string, this.nameFieldMaxLength);
    }

    @Override
    public void onKeyPress(int n, int n2, int n3) {
        super.onKeyPress(n, n2, n3);
        if (!this.inputFocused) {
            return;
        }
        if (n3 == 86 && this.isControlDown()) {
            this.pasteFriendName();
            return;
        }
        switch (n3) {
            case 257:
            case 335:
                {
                    this.createFriend();
                    return;
                }
            case 259:
                {
                    this.friendNameText = StringsKt.dropLast(this.friendNameText, 1);
                    return;
                }
            case 261:
                {
                    this.friendNameText = "";
                    return;
                }
        }
        String string = this.resolveTypedKey(n3);
        if (string == null) {
            return;
        }
        String string2 = string;
        if (!this.isAllowedFriendNameKey(string2)) {
            return;
        }
        this.appendFriendName(string2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final boolean isValidFriendName(String string) {
        if (StringsKt.isBlank(string)) return false;
        boolean bl = true;
        if (!bl) return false;
        if (string.length() > this.nameFieldMaxLength) return false;
        CharSequence charSequence = string;
        boolean bl2 = false;
        int n = 0;
        while (n < charSequence.length()) {
            char c;
            char c2 = c = charSequence.charAt(n);
            boolean bl3 = false;
            if (!Character.isLetterOrDigit(c2)) {
                if (c2 != '_') return false;
            }
            boolean bl4 = true;
            if (!bl4) {
                return false;
            }
            ++n;
        }
        return true;
    }

    private final void renderFriendFace(
            FriendManagerFriendEntry friendManagerFriendEntry,
            float f,
            float f2,
            float f3,
            float f4) {
        Identifier identifier = PlayerSkinCache.INSTANCE.resolveTexture(friendManagerFriendEntry);
        AbstractTexture abstractTexture =
                MinecraftAccess.getMc().getTextureManager().getTexture(identifier);
        Intrinsics.checkNotNullExpressionValue(abstractTexture, "getTexture(...)");
        GpuTexture gpuTexture = EntityUtils.getGlTextureView(abstractTexture).texture();
        GlTexture glTexture = gpuTexture instanceof GlTexture ? (GlTexture) gpuTexture : null;
        if (glTexture == null) {
            return;
        }
        int n = glTexture.getGlId();
        float f5 = f3 * 0.22f;
        this.drawSkinHeadPart(
                n, f, f2, f3, f5, this.headU1, this.headV1, this.headU2, this.headV2, f4);
        this.drawSkinHeadPart(
                n,
                f,
                f2,
                f3,
                f5,
                this.headOverlayU1,
                this.headOverlayV1,
                this.headOverlayU2,
                this.headOverlayV2,
                f4);
    }

    private final FriendsCategoryComponentPanelArea footerArea(
            FriendsCategoryComponentPanelArea friendsCategoryComponentPanelArea) {
        float f =
                RangesKt.coerceAtMost(
                        this.footerReservedHeight, friendsCategoryComponentPanelArea.getHeight());
        return new FriendsCategoryComponentPanelArea(
                friendsCategoryComponentPanelArea.getLeft(),
                friendsCategoryComponentPanelArea.getTop()
                        + friendsCategoryComponentPanelArea.getHeight()
                        - f,
                friendsCategoryComponentPanelArea.getWidth(),
                f);
    }

    private final String resolveTypedKey(int n) {
        String string;
        boolean bl;
        String string2;
        block6:
        {
            String string3 = GLFW.glfwGetKeyName(n, 0);
            if (string3 == null) {
                return null;
            }
            string2 = string3;
            if (!this.isShiftDown()) {
                return string2;
            }
            if (Intrinsics.areEqual(string2, "-")) {
                return "_";
            }
            CharSequence charSequence = string2;
            boolean bl2 = false;
            for (int i = 0; i < charSequence.length(); ++i) {
                char c;
                char c2 = c = charSequence.charAt(i);
                boolean bl3 = false;
                if (Character.isLetter(c2)) continue;
                bl = false;
                break block6;
            }
            bl = true;
        }
        if (bl) {
            String string4 = string2.toUpperCase(Locale.ROOT);
            string = string4;
            Intrinsics.checkNotNullExpressionValue(string4, "toUpperCase(...)");
        } else {
            string = string2;
        }
        return string;
    }

    private final float deleteIconX(float f, float f2, float f3) {
        return f
                + f2
                - this.getPadding() * 1.6f
                - MsdfFont.getWidth$default(this.getIconFont(), "i", f3, 0.0f, 4, null);
    }

    private final void renderCreateButton(
            FriendsCategoryComponentPanelArea friendsCategoryComponentPanelArea, int n, int n2) {
        boolean bl = this.canAddFriend();
        float f = bl ? 1.0f : 0.0f;
        Easings easings = Easings.INSTANCE;
        float f2 =
                RangesKt.coerceIn(
                        this.createButtonAnimation.animate(
                                f, 220.0f, new StandardDecelerateEasingAdapter(easings)),
                        0.0f,
                        1.0f);
        Easings easings2 = Easings.INSTANCE;
        float f3 =
                RangesKt.coerceIn(
                        this.createButtonHoverAnimation.animate(
                                this.inside(friendsCategoryComponentPanelArea, n, n2) ? 1.0f : 0.0f,
                                170.0f,
                                new StandardDecelerateEasingAdapter(easings2)),
                        0.0f,
                        1.0f);
        int n3 = RangesKt.coerceIn((int) (this.getAlpha() * 255.0f), 0, 255);
        int n4 = RangesKt.coerceIn((int) (255.0f - 10.0f * f3), 0, 255);
        Color color =
                RenderColors.INSTANCE.interpolateColor(
                        ThemeColors.INSTANCE.surface((0.01f + 0.025f * f3) * this.getAlpha()),
                        new Color(n4, n4, n4, n3),
                        f2);
        Color color2 =
                RenderColors.INSTANCE.interpolateColor(
                        ThemeColors.INSTANCE.surface((0.07f + 0.05f * f3) * this.getAlpha()),
                        new Color(n4, n4, n4, n3),
                        f2);
        Color color3 =
                RenderColors.INSTANCE.interpolateColor(
                        ThemeColors.INSTANCE.value(0.48f * this.getAlpha()),
                        new Color(0, 0, 0, n3),
                        f2);
        String string = "Добавить";
        float f4 = this.inputHeight * 0.27f;
        float f5 =
                MsdfFont.getWidth$default(
                        FontRegistry.INSTANCE.getGS_MEDIUM(), string, f4, 0.0f, 4, null);
        float f6 =
                friendsCategoryComponentPanelArea.getLeft()
                        + (friendsCategoryComponentPanelArea.getWidth() - f5) * 0.5f;
        float f7 =
                friendsCategoryComponentPanelArea.getTop()
                        + (friendsCategoryComponentPanelArea.getHeight() - f4) * 0.46f;
        Renderers.INSTANCE
                .getBASIC_RECT()
                .priority(this.rectPipeline())
                .color(color)
                .round(4.0f)
                .border(1.0f, color2)
                .draw(
                        friendsCategoryComponentPanelArea.getLeft(),
                        friendsCategoryComponentPanelArea.getTop(),
                        friendsCategoryComponentPanelArea.getWidth(),
                        friendsCategoryComponentPanelArea.getHeight());
        MsdfFont.drawText$default(
                FontRegistry.INSTANCE.getGS_MEDIUM().priority(this.textPipeline()),
                string,
                f6,
                f7,
                f4,
                color3,
                0.0f,
                0.0f,
                0.0f,
                0,
                0.0f,
                992,
                null);
    }

    private final FriendsCategoryComponentPanelArea inputBounds(
            FriendsCategoryComponentPanelArea friendsCategoryComponentPanelArea) {
        return new FriendsCategoryComponentPanelArea(
                friendsCategoryComponentPanelArea.getLeft(),
                this.inputRowTop(friendsCategoryComponentPanelArea),
                RangesKt.coerceAtLeast(
                        friendsCategoryComponentPanelArea.getWidth()
                                - this.createButtonWidth
                                - this.getPadding(),
                        0.0f),
                this.inputHeight);
    }

    public final float scrollViewHeight() {
        return this.cachedViewHeight;
    }

    private final void renderEmptyState(
            FriendsCategoryComponentPanelArea friendsCategoryComponentPanelArea, float f) {
        String string =
                StringsKt.isBlank(this.normalizedSearch)
                        ? "Список друзей пуст"
                        : "Ничего не найдено";
        Iterable iterable = this.emptyTextTransition.update(string);
        boolean bl = false;
        for (Object t : iterable) {
            AnimatedTextLayer animatedTextLayer = (AnimatedTextLayer) t;
            boolean bl2 = false;
            EmptyStateRenderer.render$default(
                    EmptyStateRenderer.INSTANCE,
                    animatedTextLayer.getText(),
                    friendsCategoryComponentPanelArea.getLeft(),
                    friendsCategoryComponentPanelArea.getTop(),
                    friendsCategoryComponentPanelArea.getWidth(),
                    friendsCategoryComponentPanelArea.getHeight(),
                    this.getAlpha() * f * animatedTextLayer.getAlpha(),
                    animatedTextLayer.getOffsetY(),
                    0.0f,
                    128,
                    null);
        }
    }

    public final float scrollContentHeight() {
        return this.cachedTotalHeight;
    }

    private final boolean insideCreateButton(
            FriendsCategoryComponentPanelArea friendsCategoryComponentPanelArea,
            float f,
            float f2) {
        FriendsCategoryComponentPanelArea friendsCategoryComponentPanelArea2 =
                this.createButtonBounds(friendsCategoryComponentPanelArea);
        return this.inside(friendsCategoryComponentPanelArea2, f, f2);
    }

    private final void renderFooter(
            FriendsCategoryComponentPanelArea friendsCategoryComponentPanelArea, int n, int n2) {
        if (friendsCategoryComponentPanelArea.getWidth() <= 0.0f
                || friendsCategoryComponentPanelArea.getHeight() <= 0.0f) {
            return;
        }
        FriendsCategoryComponentPanelArea friendsCategoryComponentPanelArea2 =
                this.inputBounds(friendsCategoryComponentPanelArea);
        FriendsCategoryComponentPanelArea friendsCategoryComponentPanelArea3 =
                this.createButtonBounds(friendsCategoryComponentPanelArea);
        this.renderInputBox(
                friendsCategoryComponentPanelArea2,
                this.friendNameText,
                "Никнейм",
                "c",
                this.inputFocused);
        this.renderCreateButton(friendsCategoryComponentPanelArea3, n, n2);
    }

    private final boolean isControlDown() {
        long l = MinecraftAccess.getMc().getWindow().getHandle();
        return GLFW.glfwGetKey(l, 341) == 1 || GLFW.glfwGetKey(l, 345) == 1;
    }

    private final FriendsCategoryComponentPanelArea friendCardBounds(
            FriendsCategoryComponentPanelArea friendsCategoryComponentPanelArea,
            float f,
            float f2) {
        int n = RangesKt.coerceAtLeast((int) Math.floor(f), 0);
        int n2 = RangesKt.coerceAtLeast(n + 1, n);
        float f3 = RangesKt.coerceIn(f - (float) n, 0.0f, 1.0f);
        FriendsCategoryComponentPanelArea friendsCategoryComponentPanelArea2 =
                this.friendCardBoundsAtIndex(friendsCategoryComponentPanelArea, n, f2);
        FriendsCategoryComponentPanelArea friendsCategoryComponentPanelArea3 =
                this.friendCardBoundsAtIndex(friendsCategoryComponentPanelArea, n2, f2);
        return new FriendsCategoryComponentPanelArea(
                friendsCategoryComponentPanelArea2.getLeft()
                        + (friendsCategoryComponentPanelArea3.getLeft()
                                        - friendsCategoryComponentPanelArea2.getLeft())
                                * f3,
                friendsCategoryComponentPanelArea2.getTop()
                        + (friendsCategoryComponentPanelArea3.getTop()
                                        - friendsCategoryComponentPanelArea2.getTop())
                                * f3,
                friendsCategoryComponentPanelArea2.getWidth()
                        + (friendsCategoryComponentPanelArea3.getWidth()
                                        - friendsCategoryComponentPanelArea2.getWidth())
                                * f3,
                this.rowHeight);
    }

    private static final String render$lambda$0(FriendManagerFriendEntry friendManagerFriendEntry) {
        Intrinsics.checkNotNullParameter(friendManagerFriendEntry, "it");
        String string = friendManagerFriendEntry.getName().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
        return string;
    }

    public final void setSearchQuery(@NotNull String string) {
        Intrinsics.checkNotNullParameter(string, "query");
        String string2 =
                ((Object) StringsKt.trim((CharSequence) string))
                        .toString()
                        .toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(string2, "toLowerCase(...)");
        String string3 = string2;
        if (Intrinsics.areEqual(string3, this.normalizedSearch)) {
            return;
        }
        this.normalizedSearch = string3;
        this.scroll = new ScrollUtil(0.0f, 1, null);
    }

    private final FriendsCategoryComponentPanelArea friendCardBoundsAtIndex(
            FriendsCategoryComponentPanelArea friendsCategoryComponentPanelArea, int n, float f) {
        int n2 = n / this.columns;
        int n3 = n % this.columns;
        float f2 = this.getPadding();
        float f3 =
                RangesKt.coerceAtLeast(
                        (friendsCategoryComponentPanelArea.getWidth()
                                        - f2 * (float) (this.columns - 1))
                                / (float) this.columns,
                        0.0f);
        float f4 = friendsCategoryComponentPanelArea.getLeft() + (float) n3 * (f3 + f2);
        float f5 =
                friendsCategoryComponentPanelArea.getTop()
                        - f
                        + (float) n2 * (this.rowHeight + this.getPadding());
        return new FriendsCategoryComponentPanelArea(f4, f5, f3, this.rowHeight);
    }

    public final void clearInputFocus() {
        this.inputFocused = false;
    }
}
