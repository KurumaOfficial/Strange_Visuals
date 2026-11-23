package kotakbaz.rain.client;

import kotakbaz.rain.render.color.RenderColors;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

import org.jetbrains.annotations.NotNull;

import java.awt.Color;
import java.util.List;
import java.util.Locale;

public final class ClientTheme {
    @NotNull private static final PaletteTransition transition;
    private static int cachedRgb;
    private static Color cachedColor;
    @NotNull public static final ClientTheme INSTANCE;
    @NotNull private static final List<ClientThemePreset> presets;

    public final void select(@NotNull Color color) {
        Intrinsics.checkNotNullParameter(color, "color");
        ClickGuiSettings.INSTANCE.getThemeColorSetting().setColor(new Color(color.getRGB()));
    }

    private ClientTheme() {
        super();
    }

    static {
        INSTANCE = new ClientTheme();
        ClientThemePreset[] clientThemePresetArray = new ClientThemePreset[6];
        Color color = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(color, "WHITE");
        clientThemePresetArray[0] = new ClientThemePreset("Классика", color);
        clientThemePresetArray[1] = new ClientThemePreset("Красная", new Color(16728136));
        clientThemePresetArray[2] = new ClientThemePreset("Синяя", new Color(3965183));
        clientThemePresetArray[3] = new ClientThemePreset("Зелёная", new Color(3528821));
        clientThemePresetArray[4] = new ClientThemePreset("Фиолетовая", new Color(10114303));
        clientThemePresetArray[5] = new ClientThemePreset("Янтарная", new Color(16758062));
        presets = CollectionsKt.listOf(clientThemePresetArray);
        cachedRgb = Color.WHITE.getRGB();
        cachedColor = Color.WHITE;
        Color color2 = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(color2, "WHITE");
        transition = new PaletteTransition(color2);
    }

    @NotNull
    public final List<ClientThemePreset> getPresets() {
        return presets;
    }

    private final ClientThemePaletteTransitionFrame updateFrame() {
        long l = System.nanoTime() / 1000000L;
        int n =
                ((Color) ClickGuiSettings.INSTANCE.getThemeColorSetting().getValue()).getRGB()
                        | 0xFF000000;
        if (n != cachedRgb) {
            cachedRgb = n;
            Color color = cachedColor = new Color(n);
            Intrinsics.checkNotNullExpressionValue(color, "cachedColor");
            transition.retarget(color, l);
        }
        return transition.sample(l);
    }

    @NotNull
    public final ClientThemePalette getPalette() {
        return this.updateFrame().getPalette();
    }

    @NotNull
    public final ClientThemePalette paletteFor(@NotNull Color color) {
        Color color2;
        Color color3;
        Intrinsics.checkNotNullParameter(color, "color");
        boolean bl = (color.getRGB() & 0xFFFFFF) == 0xFFFFFF;
        Color color4 =
                bl
                        ? Color.WHITE
                        : RenderColors.INSTANCE.interpolateColor(
                                new Color(color.getRGB()), new Color(80, 80, 80), 0.14f);
        Intrinsics.checkNotNull(color4);
        Color color5 = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(color5, "WHITE");
        Color color6 = RenderColors.INSTANCE.interpolateColor(color4, color5, 0.18f);
        Color color7 =
                bl
                        ? new Color(8, 8, 8)
                        : RenderColors.INSTANCE.interpolateColor(
                                new Color(12, 12, 14), color4, 0.18f);
        Color color8 =
                bl
                        ? new Color(255, 255, 255, 25)
                        : new Color(color6.getRed(), color6.getGreen(), color6.getBlue(), 48);
        Color color9 =
                bl
                        ? new Color(236, 236, 240)
                        : RenderColors.INSTANCE.interpolateColor(
                                new Color(236, 236, 240), color4, 0.18f);
        if (bl) {
            color3 = new Color(128, 128, 128);
        } else {
            Color color10 = Color.WHITE;
            Intrinsics.checkNotNullExpressionValue(color10, "WHITE");
            color3 = RenderColors.INSTANCE.interpolateColor(color4, color10, 0.48f);
        }
        Color color11 = bl ? new Color(128, 128, 128) : color6;
        if (bl) {
            color2 = Color.BLACK;
        } else {
            Color color12 = Color.BLACK;
            Intrinsics.checkNotNullExpressionValue(color12, "BLACK");
            color2 = RenderColors.INSTANCE.interpolateColor(color12, color4, 0.12f);
        }
        Color color13 = color2;
        Intrinsics.checkNotNull(color13);
        return new ClientThemePalette(color4, color7, color8, color9, color3, color11, color13);
    }

    public static /* synthetic */ String hex$default(
            ClientTheme clientTheme, Color color, int n, Object object) {
        if ((n & 1) != 0) {
            color = clientTheme.getColor();
        }
        return clientTheme.hex(color);
    }

    @NotNull
    public final String hex(@NotNull Color color) {
        Intrinsics.checkNotNullParameter(color, "color");
        String string = Integer.toString(color.getRGB() & 0xFFFFFF, CharsKt.checkRadix(16));
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String string2 = StringsKt.padStart(string, 6, '0').toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(string2, "toUpperCase(...)");
        return "#" + string2;
    }

    @NotNull
    public final Color getColor() {
        this.updateFrame();
        Color color = cachedColor;
        Intrinsics.checkNotNullExpressionValue(color, "cachedColor");
        return color;
    }

    @NotNull
    public final Color getDisplayColor() {
        return this.updateFrame().getPalette().getAccent();
    }
}
