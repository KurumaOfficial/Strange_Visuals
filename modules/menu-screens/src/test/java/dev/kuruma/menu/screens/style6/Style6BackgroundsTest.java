package dev.kuruma.menu.screens.style6;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import dev.kuruma.render.GifImage;
import dev.kuruma.render.GifPlayer;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import javax.imageio.metadata.IIOMetadataNode;
import javax.imageio.stream.ImageInputStream;
import org.junit.jupiter.api.Test;

/**
 * Every frame of every style 6 background, decoded by the client's GIF player, equals the JDK
 * reader's frames composed by the GIF89a rules in every pixel and colour: no frame and no colour is
 * lost. The frame counts and delays are the files' own.
 */
class Style6BackgroundsTest {

    private static final Map<Style6Background, Integer> FRAMES = Map.of(
        Style6Background.CHERRY, 301, Style6Background.CALMA, 40, Style6Background.BLUEBERRY, 24,
        Style6Background.CHRISTMAS, 78, Style6Background.FIRE, 94, Style6Background.SUMMER, 30);

    @Test
    void everyFrameDecodesWithoutLoss() throws IOException {
        for (Style6Background background : Style6Background.values()) {
            byte[] gif = read(background.gif());
            GifImage image = GifImage.read(gif);
            assertEquals(FRAMES.get(background), image.frameCount(), background.id());
            GifPlayer player = new GifPlayer(image);
            try (ImageInputStream in = ImageIO.createImageInputStream(new ByteArrayInputStream(gif))) {
                ImageReader reader = ImageIO.getImageReadersByFormatName("gif").next();
                reader.setInput(in, false);
                int[] canvas = new int[image.width() * image.height()];
                for (int i = 0; i < image.frameCount(); i++) {
                    IIOMetadataNode meta = (IIOMetadataNode) reader.getImageMetadata(i).getAsTree("javax_imageio_gif_image_1.0");
                    IIOMetadataNode descriptor = child(meta, "ImageDescriptor");
                    IIOMetadataNode control = child(meta, "GraphicControlExtension");
                    assertEquals("doNotDispose", control.getAttribute("disposalMethod"), background.id() + " frame " + i);
                    assertEquals(Integer.parseInt(control.getAttribute("delayTime")), image.frame(i).delayCentis());
                    int left = Integer.parseInt(descriptor.getAttribute("imageLeftPosition"));
                    int top = Integer.parseInt(descriptor.getAttribute("imageTopPosition"));
                    BufferedImage frame = reader.read(i);
                    for (int y = 0; y < frame.getHeight(); y++) {
                        for (int x = 0; x < frame.getWidth(); x++) {
                            int argb = frame.getRGB(x, y);
                            if (argb >>> 24 != 0 && left + x < image.width() && top + y < image.height()) {
                                canvas[(top + y) * image.width() + left + x] = argb;
                            }
                        }
                    }
                    player.step();
                    assertArrayEquals(canvas, player.canvas(), background.id() + " frame " + i);
                }
                reader.dispose();
            }
        }
    }

    @Test
    void everyPreviewIsThere() throws IOException {
        for (Style6Background background : Style6Background.values()) {
            String preview = "/assets/kuruma/textures/start/style6/previews/" + background.id() + ".png";
            BufferedImage image = ImageIO.read(new ByteArrayInputStream(read(preview)));
            assertEquals(221, image.getWidth(), preview);
            assertEquals(43, image.getHeight(), preview);
        }
    }

    private static byte[] read(String resource) throws IOException {
        try (InputStream in = Style6BackgroundsTest.class.getResourceAsStream(resource)) {
            assertNotNull(in, resource);
            return in.readAllBytes();
        }
    }

    private static IIOMetadataNode child(IIOMetadataNode node, String name) {
        for (int i = 0; i < node.getLength(); i++) {
            if (node.item(i).getNodeName().equals(name)) {
                return (IIOMetadataNode) node.item(i);
            }
        }
        return null;
    }
}
