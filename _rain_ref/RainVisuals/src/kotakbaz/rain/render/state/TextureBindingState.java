package kotakbaz.rain.render.state;

import org.lwjgl.opengl.GL30;
import org.lwjgl.opengl.GL33;

import java.util.Arrays;

public final class TextureBindingState {
    private static int[] previousBindings;
    private static int touchedUnits;

    private TextureBindingState() {}

    public static void useTextureFiltering(int var0) {
        if (var0 >= previousBindings.length) {
            int var1 = previousBindings.length;
            previousBindings = Arrays.copyOf(previousBindings, Math.max(var0 + 1, var1 * 2));
            Arrays.fill(previousBindings, var1, previousBindings.length, -1);
        }

        if (previousBindings[var0] == -1) {
            previousBindings[var0] = GL30.glGetIntegeri(35097, var0);
            touchedUnits = Math.max(touchedUnits, var0 + 1);
        }

        GL33.glBindSampler(var0, 0);
    }

    public static void restore() {
        for (int var0 = 0; var0 < touchedUnits; var0++) {
            if (previousBindings[var0] != -1) {
                GL33.glBindSampler(var0, previousBindings[var0]);
                previousBindings[var0] = -1;
            }
        }

        touchedUnits = 0;
    }

    static {
        previousBindings = new int[16];
        Arrays.fill(previousBindings, -1);
    }
}
