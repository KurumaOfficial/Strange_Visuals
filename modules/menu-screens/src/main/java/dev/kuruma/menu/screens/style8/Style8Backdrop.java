package dev.kuruma.menu.screens.style8;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.runtime.KurumaRuntime;
import dev.kuruma.api.setting.SelectOption;
import dev.kuruma.api.start.StartScreens;
import dev.kuruma.render.Draw;
import dev.kuruma.render.GuiTexture;
import dev.kuruma.render.Style8MenuBackground;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.stream.Stream;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.ConnectScreen;
import net.minecraft.client.gui.screens.GenericMessageScreen;
import net.minecraft.client.gui.screens.LevelLoadingScreen;
import net.minecraft.client.gui.screens.PauseScreen;
import net.minecraft.client.gui.screens.ProgressScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.options.OptionsScreen;
import net.minecraft.client.gui.screens.options.OptionsSubScreen;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * What style 8 puts behind its menus (ADR-0220, ADR-0289): the picture the player chose - one of the fifteen
 * shaders (the cosmos by default), a picture of their own from the menu backgrounds folder, or the game's own
 * panorama - under a dark veil. Outside a world every menu has it, as do the screens standing in front of
 * a world being loaded; in a world the pause menu and the settings get dark glass with a glow of the accent.
 * Render thread only.
 */
final class Style8Backdrop {

    static final String IMAGE = "image";
    static final String PANORAMA = "panorama";
    /** The shaders, in the order of their numbers in the shader: the first is the default. */
    static final List<String> SHADERS = List.of("cosmos", "nebula", "starfield", "cobweb", "plasma", "aurora", "ocean",
        "toxin", "thunder", "sunset", "void", "solaris", "fractal", "monsoon", "bloom");
    static final String DEFAULT = SHADERS.get(0);
    /** How dark the player's picture goes, as the reference's default. */
    static final float PICTURE_DARKENING = 0.35F;
    private static final long RESCAN_MILLIS = 3_000L;
    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/start");

    private static Path folder;
    private static PictureSlot picture = new PictureSlot();
    private static long scannedAt = Long.MIN_VALUE;
    private static boolean pictureMissingLogged;

    private Style8Backdrop() {
    }

    /** The choices the shared settings show: the fifteen shaders, the player's picture and the panorama. */
    static List<SelectOption> options() {
        List<SelectOption> options = new ArrayList<>(SHADERS.size() + 2);
        for (String shader : SHADERS) {
            options.add(new SelectOption(shader, "startscreen.style8.background." + shader));
        }
        options.add(new SelectOption(IMAGE, "startscreen.style8.background.image"));
        options.add(new SelectOption(PANORAMA, "startscreen.style8.background.panorama"));
        return List.copyOf(options);
    }

    /** The shader number of a stored id; an id that is no shader's (or is unknown) gives the cosmos. */
    static int shader(String id) {
        int index = SHADERS.indexOf(id);
        return Math.max(index, 0);
    }

    /** The background chosen now, as the shared setting holds it. */
    static String chosen() {
        String id = KurumaRuntime.services().get(StartScreens.class).map(StartScreens::backgroundId).orElse("");
        return id.isEmpty() ? DEFAULT : id;
    }

    /** Whether the backdrop belongs behind {@code screen}. */
    static boolean claims(Screen screen) {
        if (Minecraft.getInstance().level == null) {
            return true;
        }
        return screen instanceof LevelLoadingScreen || screen instanceof ProgressScreen || screen instanceof ConnectScreen
            || screen instanceof GenericMessageScreen || isInWorldGlass(screen);
    }

    /** The screens that stand over the world as dark glass: the pause menu and the settings. */
    static boolean isInWorldGlass(Screen screen) {
        return screen instanceof PauseScreen || screen instanceof OptionsScreen || screen instanceof OptionsSubScreen;
    }

    // ---- the picture ----

    /**
     * The picture behind a menu that is not over a world. {@code opened} is how far the main menu has
     * opened (the shader sweeps a light across while it is below 1); other menus pass 1.
     */
    static void picture(GuiGraphics graphics, int width, int height, float opened) {
        String id = chosen();
        int accent = accent();
        if (PANORAMA.equals(id)) {
            Minecraft.getInstance().gameRenderer.getPanorama().render(graphics, width, height, true);
            return;
        }
        if (IMAGE.equals(id)) {
            GuiTexture own = ownPicture();
            if (own != null) {
                cover(graphics, own, width, height);
                int veil = Math.round(PICTURE_DARKENING * 255.0F);
                Draw.gradientRect(graphics, 0, 0, width, height, 0, veil << 24, veil << 24, veil << 24 | 0x05070A,
                    veil << 24 | 0x05070A);
                return;
            }
            if (!pictureMissingLogged) {
                pictureMissingLogged = true;
                LOGGER.info("Style 8's picture background has no picture in {}; the cosmos is drawn", folder());
            }
            id = DEFAULT;
        }
        Style8MenuBackground.draw(opened, shader(id), 1.0F, PICTURE_DARKENING, 1.0F, accent);
    }

    /** The veil over the picture: a vertical gradient, darker for the screens that carry text on a world's way in. */
    static void veil(GuiGraphics graphics, int x, int y, int width, int height, boolean heavy) {
        if (PANORAMA.equals(chosen())) {
            Draw.gradientRect(graphics, x, y, width, height, 0, 0x33000000, 0x33000000, 0x88020406, 0x88020406);
            return;
        }
        int top = heavy ? 0x66000000 : 0x44000000;
        int bottom = heavy ? 0x99020406 : 0x88020406;
        Draw.gradientRect(graphics, x, y, width, height, 0, top, top, bottom, bottom);
    }

    /** Dark glass with a soft glow of the accent over a world: the reference's pause and settings backdrop. */
    static void glass(GuiGraphics graphics, int x, int y, int width, int height) {
        Draw.gradientRect(graphics, x, y, width, height, 0, 0x9905070B, 0x9905070B, 0xCC080B12, 0xCC080B12);
        Draw.radialGlow(graphics, x + width * 0.5F, y + height * 0.5F, Math.max(width, height) * 0.45F,
            0x22 << 24 | accent() & 0xFFFFFF);
    }

    private static int accent() {
        return KurumaRuntime.services().get(ClientTheme.class).map(theme -> theme.accent() & 0xFFFFFF).orElse(0x7C8CFF);
    }

    // ---- the player's own picture ----

    private static Path folder() {
        if (folder == null) {
            folder = Minecraft.getInstance().gameDirectory.toPath().resolve("config").resolve("kuruma")
                .resolve("menu_backgrounds");
        }
        return folder;
    }

    /** The picture to draw, or {@code null} when the folder holds none; follows the folder every few seconds. */
    private static GuiTexture ownPicture() {
        long now = System.nanoTime() / 1_000_000L;
        if (rescanDue(now, scannedAt)) {
            scannedAt = now;
            Path found = firstPicture(folder());
            String print = found == null ? "" : fingerprint(found);
            if (!print.equals(picture.print)) {
                picture.close();
                picture = found == null ? new PictureSlot() : new PictureSlot(print, GuiTexture.file(found));
                pictureMissingLogged = false;
            }
        }
        return picture.texture;
    }

    /** Whether the folder is looked at again: at the first draw ({@code last} is {@link Long#MIN_VALUE}), then every few seconds. */
    static boolean rescanDue(long now, long last) {
        return last == Long.MIN_VALUE || now - last >= RESCAN_MILLIS;
    }

    /** The first picture of {@code directory} by name, or {@code null}. Names ending in png, jpg, jpeg, gif or bmp. */
    static Path firstPicture(Path directory) {
        if (!Files.isDirectory(directory)) {
            return null;
        }
        try (Stream<Path> files = Files.list(directory)) {
            return files.filter(Files::isRegularFile).filter(file -> isPicture(file.getFileName().toString()))
                .min((a, b) -> a.getFileName().toString().compareToIgnoreCase(b.getFileName().toString())).orElse(null);
        } catch (IOException e) {
            LOGGER.warn("The menu backgrounds folder {} cannot be read", directory, e);
            return null;
        }
    }

    static boolean isPicture(String name) {
        String lower = name.toLowerCase(Locale.ROOT);
        return lower.endsWith(".png") || lower.endsWith(".jpg") || lower.endsWith(".jpeg") || lower.endsWith(".gif")
            || lower.endsWith(".bmp");
    }

    private static String fingerprint(Path file) {
        try {
            return file + "|" + Files.size(file) + "|" + Files.getLastModifiedTime(file).toMillis();
        } catch (IOException e) {
            return file.toString();
        }
    }

    /** The texture of the picture of {@code print}, kept while the file stays the same. */
    private static final class PictureSlot {
        final String print;
        final GuiTexture texture;

        PictureSlot() {
            this("", null);
        }

        PictureSlot(String print, GuiTexture texture) {
            this.print = print;
            this.texture = texture;
        }

        void close() {
            if (texture != null) {
                texture.close();
            }
        }
    }

    /**
     * Fills the window with the picture, as much as it takes to cover it, the middle kept (the reference stretches it
     * to the window; a picture of another shape then looks squeezed).
     */
    static void cover(GuiGraphics graphics, GuiTexture texture, int width, int height) {
        float[] uv = coverUv(texture.width(), texture.height(), width, height);
        Draw.sprite(graphics, texture, 0, 0, width, height, uv[0], uv[1], uv[2], uv[3], 0xFFFFFFFF);
    }

    /** The part of a picture (normalised) that covers a window of the given shape: {u0, v0, u1, v1}. */
    static float[] coverUv(int pictureWidth, int pictureHeight, int width, int height) {
        if (pictureWidth <= 0 || pictureHeight <= 0 || width <= 0 || height <= 0) {
            return new float[] {0, 0, 1, 1};
        }
        float picture = pictureWidth / (float) pictureHeight;
        float window = width / (float) height;
        if (picture > window) {
            float share = window / picture;
            return new float[] {(1 - share) * 0.5F, 0, (1 + share) * 0.5F, 1};
        }
        float share = picture / window;
        return new float[] {0, (1 - share) * 0.5F, 1, (1 + share) * 0.5F};
    }
}
