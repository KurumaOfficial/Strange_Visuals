import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import javax.imageio.ImageIO;

/**
 * Offline generator for the color-picker strip textures.
 *
 * <p>The runtime never rasterizes gradients on the CPU; it samples these pre-baked 2x strips.
 * Both images are 276x8 (138x4 GUI pixels at 2x density) with capsule alpha masks so the
 * endpoints match the rounded Soup picker geometry.</p>
 *
 * <pre>
 * javac -d build/color-tool tools/ColorStripGenerator.java
 * java -cp build/color-tool ColorStripGenerator \
 *     modules/themes-gui/src/main/resources/assets/kuruma_themes_gui/textures/gui
 * </pre>
 */
public final class ColorStripGenerator {
    private static final int WIDTH = 276;
    private static final int HEIGHT = 8;
    private static final int SUPERSAMPLE = 4;
    private static final int CHECKER_CELL = 8;
    private static final int CHECKER_LIGHT_R = 243;
    private static final int CHECKER_LIGHT_G = 242;
    private static final int CHECKER_LIGHT_B = 244;
    private static final int CHECKER_DARK_R = 208;
    private static final int CHECKER_DARK_G = 208;
    private static final int CHECKER_DARK_B = 214;

    private ColorStripGenerator() {
    }

    public static void main(String[] args) throws IOException {
        if (args.length != 1) {
            throw new IllegalArgumentException("usage: ColorStripGenerator <outputDir>");
        }
        Path outputDir = Path.of(args[0]);
        Files.createDirectories(outputDir);
        write(outputDir.resolve("hue.png"), true);
        write(outputDir.resolve("alpha.png"), false);
    }

    private static void write(Path file, boolean hueStrip) throws IOException {
        BufferedImage image = new BufferedImage(WIDTH, HEIGHT, BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y < HEIGHT; y++) {
            for (int x = 0; x < WIDTH; x++) {
                int alpha = capsuleCoverage(x, y);
                int red;
                int green;
                int blue;
                if (hueStrip) {
                    float hue = x / (float) (WIDTH - 1);
                    int rgb = hsvToRgb(hue);
                    red = (rgb >> 16) & 0xFF;
                    green = (rgb >> 8) & 0xFF;
                    blue = rgb & 0xFF;
                } else if (((x / CHECKER_CELL) + (y / CHECKER_CELL)) % 2 == 0) {
                    red = CHECKER_LIGHT_R;
                    green = CHECKER_LIGHT_G;
                    blue = CHECKER_LIGHT_B;
                } else {
                    red = CHECKER_DARK_R;
                    green = CHECKER_DARK_G;
                    blue = CHECKER_DARK_B;
                }
                image.setRGB(x, y, (alpha << 24) | (red << 16) | (green << 8) | blue);
            }
        }
        ImageIO.write(image, "png", file.toFile());
        System.out.println("Generated " + file);
    }

    private static int capsuleCoverage(int x, int y) {
        int inside = 0;
        for (int sy = 0; sy < SUPERSAMPLE; sy++) {
            for (int sx = 0; sx < SUPERSAMPLE; sx++) {
                double sampleX = x + (sx + 0.5) / SUPERSAMPLE;
                double sampleY = y + (sy + 0.5) / SUPERSAMPLE;
                if (insideCapsule(sampleX, sampleY)) {
                    inside++;
                }
            }
        }
        return Math.round(inside * 255.0f / (SUPERSAMPLE * SUPERSAMPLE));
    }

    private static boolean insideCapsule(double x, double y) {
        double radius = HEIGHT / 2.0;
        double centerY = radius;
        double leftCenter = radius;
        double rightCenter = WIDTH - radius;
        if (x >= leftCenter && x <= rightCenter) {
            return Math.abs(y - centerY) <= radius;
        }
        double centerX = x < leftCenter ? leftCenter : rightCenter;
        double dx = x - centerX;
        double dy = y - centerY;
        return dx * dx + dy * dy <= radius * radius;
    }

    private static int hsvToRgb(float hue) {
        float sector = (hue - (float) Math.floor(hue)) * 6.0f;
        int wholeSector = (int) sector;
        float fraction = sector - wholeSector;
        float falling = 1.0f - fraction;
        return switch (wholeSector) {
            case 0 -> pack(255, Math.round(fraction * 255.0f), 0);
            case 1 -> pack(Math.round(falling * 255.0f), 255, 0);
            case 2 -> pack(0, 255, Math.round(fraction * 255.0f));
            case 3 -> pack(0, Math.round(falling * 255.0f), 255);
            case 4 -> pack(Math.round(fraction * 255.0f), 0, 255);
            default -> pack(255, 0, Math.round(falling * 255.0f));
        };
    }

    private static int pack(int red, int green, int blue) {
        return (red << 16) | (green << 8) | blue;
    }
}
