package kotakbaz.rain.client;

import kotakbaz.rain.render.color.RenderColors;
import kotakbaz.rain.ui.animation.Easings;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

import org.jetbrains.annotations.NotNull;

import java.awt.Color;

public final class PaletteTransition {
    @NotNull private ClientThemePaletteTransitionFrame start;
    @NotNull private ClientThemePaletteTransitionFrame target;
    private long sampledAt;
    @NotNull private ClientThemePaletteTransitionFrame current;
    private long startedAt;

    public PaletteTransition(@NotNull Color var1) {
        this(prepareConstructor1(var1), var1);
    }

    private static final Color sample$mix(float var0, Color var1, Color var2) {
        return RenderColors.INSTANCE.interpolateColor(var1, var2, var0);
    }

    public final void retarget(@NotNull Color var1, long var2) {
        Intrinsics.checkNotNullParameter(var1, "color");
        if (!Intrinsics.areEqual(var1, this.target.getAccent())) {
            this.start = this.sample(var2);
            this.target =
                    new ClientThemePaletteTransitionFrame(
                            var1, ClientTheme.INSTANCE.paletteFor(var1));
            this.startedAt = var2;
            this.sampledAt = Long.MIN_VALUE;
        }
    }

    @NotNull
    public final ClientThemePaletteTransitionFrame sample(long var1) {
        if (this.sampledAt == var1) {
            return this.current;
        }

        this.sampledAt = var1;
        float var3 = RangesKt.coerceIn((float) (var1 - this.startedAt) / 480.0F, 0.0F, 1.0F);
        ClientThemePaletteTransitionFrame var10001;
        if (var3 <= 0.0F) {
            var10001 = this.start;
        } else if (var3 >= 1.0F) {
            var10001 = this.target;
        } else {
            float var4 = Easings.INSTANCE.standard(var3);
            var10001 =
                    new ClientThemePaletteTransitionFrame(
                            sample$mix(var4, this.start.getAccent(), this.target.getAccent()),
                            new ClientThemePalette(
                                    sample$mix(
                                            var4,
                                            this.start.getPalette().getAccent(),
                                            this.target.getPalette().getAccent()),
                                    sample$mix(
                                            var4,
                                            this.start.getPalette().getPanel(),
                                            this.target.getPalette().getPanel()),
                                    sample$mix(
                                            var4,
                                            this.start.getPalette().getHeader(),
                                            this.target.getPalette().getHeader()),
                                    sample$mix(
                                            var4,
                                            this.start.getPalette().getTitle(),
                                            this.target.getPalette().getTitle()),
                                    sample$mix(
                                            var4,
                                            this.start.getPalette().getValue(),
                                            this.target.getPalette().getValue()),
                                    sample$mix(
                                            var4,
                                            this.start.getPalette().getIcon(),
                                            this.target.getPalette().getIcon()),
                                    sample$mix(
                                            var4,
                                            this.start.getPalette().getShadow(),
                                            this.target.getPalette().getShadow())));
        }

        this.current = var10001;
        return this.current;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(@NotNull Color var1) {

        Intrinsics.checkNotNullParameter(var1, "initialColor");

        return null;
    }

    private PaletteTransition(ConstructorPrelude1 constructorPrelude, @NotNull Color var1) {
        super();
        this.target =
                new ClientThemePaletteTransitionFrame(var1, ClientTheme.INSTANCE.paletteFor(var1));
        this.start = this.target;
        this.current = this.target;
        this.sampledAt = Long.MIN_VALUE;
    }
}
