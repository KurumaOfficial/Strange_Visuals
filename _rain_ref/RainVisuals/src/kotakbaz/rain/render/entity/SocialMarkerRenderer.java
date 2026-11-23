package kotakbaz.rain.render.entity;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.StyleSpriteSource;
import net.minecraft.text.Text;
import net.minecraft.text.TextColor;
import net.minecraft.util.Identifier;

import org.jetbrains.annotations.NotNull;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

public final class SocialMarkerRenderer {
    @NotNull private static final String INSERTION = "rain-social";
    @NotNull private static final String ICON_GLYPH = "\ue000";
    @NotNull private static final MutableText icon;
    @NotNull private static final StyleSpriteSource.Font iconFont;
    @NotNull public static final SocialMarkerRenderer INSTANCE;
    @NotNull private static final String SPACER = "  ";

    private static final Style icon$lambda$0(Style style) {
        Intrinsics.checkNotNullParameter(style, "style");
        return style.withFont(iconFont).withColor(TextColor.fromRgb(0xFFFFFF));
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @JvmStatic
    public static final boolean isMarked(@NotNull Text text) {
        Object t;
        Intrinsics.checkNotNullParameter(text, "name");
        if (Intrinsics.areEqual(text.getStyle().getInsertion(), INSERTION)) return true;
        List<Text> list = text.getSiblings();
        Intrinsics.checkNotNullExpressionValue(list, "getSiblings(...)");
        Iterable iterable = list;
        Function1 function1 = new SocialMarkerRendererIsMarkedAdapter(INSTANCE);
        boolean bl = false;
        if (iterable instanceof Collection && ((Collection) iterable).isEmpty()) {
            return false;
        }
        Iterator iterator2 = iterable.iterator();
        do {
            if (!iterator2.hasNext()) return false;
        } while (!((Boolean) function1.invoke(t = iterator2.next())).booleanValue());
        return true;
    }

    @JvmStatic
    @NotNull
    public static final Text icon() {
        return icon;
    }

    static {
        INSTANCE = new SocialMarkerRenderer();
        iconFont = new StyleSpriteSource.Font(Identifier.of("rain", "socials"));
        MutableText mutableText =
                Text.literal(ICON_GLYPH).styled(SocialMarkerRenderer::icon$lambda$0);
        Intrinsics.checkNotNullExpressionValue(mutableText, "withStyle(...)");
        icon = mutableText;
    }

    private static final Style markForTab$lambda$0(Style style) {
        Intrinsics.checkNotNullParameter(style, "style");
        return style.withInsertion(INSERTION);
    }

    private static final Style mark$lambda$0(Style style) {
        Intrinsics.checkNotNullParameter(style, "style");
        return style.withInsertion(INSERTION);
    }

    @JvmStatic
    @NotNull
    public static final Text markForTab(@NotNull Text text) {
        Intrinsics.checkNotNullParameter(text, "name");
        MutableText mutableText =
                Text.empty()
                        .styled(SocialMarkerRenderer::markForTab$lambda$0)
                        .append(Text.literal(SPACER))
                        .append(text);
        Intrinsics.checkNotNullExpressionValue(mutableText, "append(...)");
        return mutableText;
    }

    private SocialMarkerRenderer() {
        super();
    }

    @JvmStatic
    @NotNull
    public static final Text mark(@NotNull Text text) {
        Intrinsics.checkNotNullParameter(text, "name");
        MutableText mutableText =
                Text.empty()
                        .styled(SocialMarkerRenderer::mark$lambda$0)
                        .append(Text.literal(SPACER))
                        .append(text);
        Intrinsics.checkNotNullExpressionValue(mutableText, "append(...)");
        return mutableText;
    }
}
