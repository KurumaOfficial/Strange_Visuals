package kotakbaz.rain.ui.mainmenu.changelog;

import kotakbaz.rain.render.Renderers;
import kotakbaz.rain.render.font.FontRegistry;
import kotakbaz.rain.render.pipeline.ClientRenderPipeline;
import kotakbaz.rain.render.state.ScissorState;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

import org.jetbrains.annotations.NotNull;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collection;

public final class ChangeLogs {
    @Deprecated public static final float X = 24.0f;
    @NotNull private static final ChangeLogsCompanion Companion;
    @NotNull private final ArrayList<ChangeLogVersion> logs = new ArrayList();
    private float scroll;
    @Deprecated public static final float GAP = 5.0f;
    @Deprecated public static final float HEIGHT = 130.0f;
    @Deprecated public static final float WIDTH = 192.0f;
    @Deprecated public static final float CARD_BORDER = 0.33f;
    @Deprecated public static final float Y = 24.0f;

    private final float contentHeight() {
        float f = 0.0f;
        Iterable iterable = this.logs;
        boolean bl = false;
        for (Object t : iterable) {
            ChangeLogVersion changeLogVersion = (ChangeLogVersion) t;
            boolean bl2 = false;
            f += 14.0f;
            f += (float) changeLogVersion.getItems().size() * 12.0f;
            f += 17.5f;
        }
        return f;
    }

    private final void rect(float f, float f2, float f3, float f4, float f5, Color color) {
        Renderers.INSTANCE
                .getBASIC_RECT()
                .priority(ClientRenderPipeline.GUI_RECT)
                .round(f5)
                .color(color)
                .draw(f, f2, f3, f4);
    }

    @NotNull
    public final ChangeLogs add(@NotNull ChangeLogVersion changeLogVersion) {
        Intrinsics.checkNotNullParameter(changeLogVersion, "version");
        ((Collection) this.logs).add(changeLogVersion);
        return this;
    }

    private final void iconText(String string, float f, float f2, float f3, Color color) {
        FontRegistry.INSTANCE
                .getICON()
                .priority(ClientRenderPipeline.GUI_TEXT)
                .size(f3)
                .color(color)
                .drawText(string, f, f2);
    }

    private final Color itemColor(ChangeLogItem changeLogItem) {
        Color color;
        if (Intrinsics.areEqual(changeLogItem.getType(), "-")) {
            color = ChangeLogs.rgba$default(this, 120, 120, 120, 0, 8, null);
        } else {
            Color color2 = Color.WHITE;
            color = color2;
            Intrinsics.checkNotNullExpressionValue(color2, "WHITE");
        }
        return color;
    }

    private final String itemIcon(ChangeLogItem changeLogItem) {
        String string = changeLogItem.getType();
        return Intrinsics.areEqual(string, "+")
                ? "h"
                : (Intrinsics.areEqual(string, "-") ? "i" : "l");
    }

    public static /* synthetic */ Color rgba$default(
            ChangeLogs changeLogs, int n, int n2, int n3, int n4, int n5, Object object) {
        if ((n5 & 8) != 0) {
            n4 = 255;
        }
        return changeLogs.rgba(n, n2, n3, n4);
    }

    private final void drawScrollBar(float f, float f2, float f3, float f4) {
        if (f3 <= f2) {
            return;
        }
        float f5 = 208.5f;
        float f6 = 1.0f;
        float f7 = f2 / f3;
        float f8 = Math.max(25.0f, f2 * f7);
        float f9 = f4 == 0.0f ? 0.0f : this.scroll / f4;
        float f10 = (f2 - f8) * f9;
        this.rect(f5, f, f6, f2, 2.0f, ChangeLogs.rgba$default(this, 20, 20, 20, 0, 8, null));
        this.rect(f5, f + f10, f6, f8, 3.0f, ChangeLogs.rgba$default(this, 45, 45, 45, 0, 8, null));
    }

    private final boolean contains(float f, float f2) {
        return f >= 24.0f && f <= 216.0f && f2 >= 24.0f && f2 <= 154.0f;
    }

    private final void card(float f, float f2, float f3, float f4, float f5, Color color) {
        this.rect(f, f2, f3, f4, f5, this.rgba(255, 255, 255, 20));
        this.rect(
                f + 0.33f,
                f2 + 0.33f,
                f3 - 0.66f,
                f4 - 0.66f,
                RangesKt.coerceAtLeast(f5 - 0.33f, 0.0f),
                color);
    }

    public final void render() {
        this.card(24.0f, 24.0f, 192.0f, 130.0f, 7.0f, this.rgba(12, 12, 12, 220));
        this.iconText(
                "l", 32.0f, 32.0f, 5.0f, ChangeLogs.rgba$default(this, 154, 154, 154, 0, 8, null));
        this.text(
                "Recent Updates",
                41.0f,
                31.25f,
                6.0f,
                ChangeLogs.rgba$default(this, 154, 154, 154, 0, 8, null));
        float f = 49.0f;
        float f2 = this.contentHeight();
        float f3 = 92.5f;
        float f4 = Math.min(0.0f, f3 - f2);
        this.scroll = RangesKt.coerceIn(this.scroll, f4, 0.0f);
        this.drawScrollBar(f, f3, f2, f4);
        float f5 = 0.0f;
        f5 = f + this.scroll;
        ScissorState.INSTANCE.start(24.0f, f, 192.0f, f3);
        Iterable iterable = this.logs;
        boolean bl = false;
        for (Object t : iterable) {
            ChangeLogVersion changeLogVersion = (ChangeLogVersion) t;
            boolean bl2 = false;
            Color color = Color.WHITE;
            Intrinsics.checkNotNullExpressionValue(color, "WHITE");
            this.rect(31.75f, f5 + 2.75f - 0.25f, 2.5f, 2.5f, 1.25f, color);
            this.text(
                    changeLogVersion.getVersion(),
                    38.0f,
                    f5 - 0.5f,
                    6.2f,
                    ChangeLogs.rgba$default(this, 220, 220, 220, 0, 8, null));
            f5 += 14.0f;
            Iterable iterable2 = changeLogVersion.getItems();
            boolean bl3 = false;
            for (Object t2 : iterable2) {
                ChangeLogItem changeLogItem = (ChangeLogItem) t2;
                boolean bl4 = false;
                Color color2 = this.itemColor(changeLogItem);
                this.iconText(this.itemIcon(changeLogItem), 31.25f, f5 - 0.6f, 5.3f, color2);
                this.text(changeLogItem.getText(), 41.0f, f5 - 0.1f, 6.1f, color2);
                f5 += 12.0f;
            }
            this.rect(
                    29.0f,
                    f5 += 7.5f,
                    172.0f,
                    0.5f,
                    0.0f,
                    ChangeLogs.rgba$default(this, 35, 35, 35, 0, 8, null));
            f5 += 10.0f;
        }
        ScissorState.INSTANCE.end();
    }

    private final void text(String string, float f, float f2, float f3, Color color) {
        FontRegistry.INSTANCE
                .getGS_MEDIUM()
                .priority(ClientRenderPipeline.GUI_TEXT)
                .size(f3)
                .color(color)
                .drawText(string, f, f2);
    }

    private final Color rgba(int n, int n2, int n3, int n4) {
        return new Color(n, n2, n3, n4);
    }

    public ChangeLogs() {
        super();
        ChangeLogItem[] changeLogItemArray = new ChangeLogItem[3];
        changeLogItemArray[0] = new ChangeLogItem("+", "Click GUI style");
        changeLogItemArray[1] = new ChangeLogItem("+", "Old main menu background");
        changeLogItemArray[2] = new ChangeLogItem("-", "Account button removed");
        this.add(new ChangeLogVersion("Latest", changeLogItemArray));
    }

    public final boolean onScroll(double d, double d2, double d3) {
        if (!this.contains((float) d, (float) d2)) {
            return false;
        }
        float f = 92.5f;
        float f2 = Math.min(0.0f, f - this.contentHeight());
        if (f2 >= 0.0f) {
            return false;
        }
        this.scroll = RangesKt.coerceIn(this.scroll + (float) d3 * 10.0f, f2, 0.0f);
        return true;
    }

    static {
        Companion = new ChangeLogsCompanion(null);
    }
}
