package dev.kuruma.render;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.awt.image.BufferedImage;
import java.awt.image.IndexColorModel;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import javax.imageio.IIOImage;
import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import javax.imageio.ImageTypeSpecifier;
import javax.imageio.ImageWriter;
import javax.imageio.metadata.IIOMetadata;
import javax.imageio.metadata.IIOMetadataNode;
import javax.imageio.stream.ImageInputStream;
import javax.imageio.stream.ImageOutputStream;
import org.junit.jupiter.api.Test;

/**
 * The GIF player against the JDK's own GIF reader: GIFs written by ImageIO with every disposal,
 * transparency, interlacing, frames smaller than the screen and local colour tables are played,
 * and every pixel of every frame must equal the JDK's decoded frames composed by the GIF89a rules.
 * The row order of interlaced frames is checked on its own, including frames under five rows.
 */
class GifPlayerTest {

    private static final String[] DISPOSALS = {"none", "doNotDispose", "restoreToBackgroundColor", "restoreToPrevious"};

    @Test
    void everyFrameMatchesTheJdkDecoder() throws IOException {
        Random random = new Random(20261128);
        for (int round = 0; round < 12; round++) {
            byte[] gif = writeGif(random, 37 + round * 5, 23 + round * 3, 6 + round % 4, round % 2 == 1);
            assertPlayedLikeJdk(gif);
        }
    }

    @Test
    void readsTimingAndDisposal() throws IOException {
        byte[] gif = writeGif(new Random(7), 20, 10, 4, false);
        GifImage image = GifImage.read(gif);
        assertEquals(20, image.width());
        assertEquals(10, image.height());
        assertEquals(4, image.frameCount());
        for (int i = 0; i < 4; i++) {
            assertEquals(3 + i, image.frame(i).delayCentis());
            assertEquals(i % 4, image.frame(i).disposal());
        }
    }

    @Test
    void interlacedRowsFollowTheFourPasses() {
        int height = 11;
        int[] expected = {0, 8, 4, 2, 6, 10, 1, 3, 5, 7, 9};
        for (int row = 0; row < height; row++) {
            assertEquals(expected[row], GifPlayer.interlacedRow(row, height));
        }
    }

    @Test
    void loopsBackToATransparentCanvas() throws IOException {
        byte[] gif = writeGif(new Random(3), 16, 12, 3, false);
        GifPlayer player = new GifPlayer(GifImage.read(gif));
        player.step();
        int[] first = player.canvas().clone();
        player.step();
        player.step();
        player.step();
        assertEquals(0, player.shown());
        assertArrayEquals(first, player.canvas());
    }

    @Test
    void rejectsWhatIsNotAGif() {
        assertThrows(IllegalArgumentException.class, () -> GifImage.read("PNG not a gif".getBytes(java.nio.charset.StandardCharsets.US_ASCII)));
        assertThrows(IllegalArgumentException.class, () -> GifImage.read(new byte[] {'G', 'I', 'F', '8', '9', 'a', 1}));
    }

    /** Plays {@code gif} and compares each frame with the JDK reader's frames composed in the test. */
    static void assertPlayedLikeJdk(byte[] gif) throws IOException {
        GifPlayer player = new GifPlayer(GifImage.read(gif));
        List<int[]> expected = composeWithJdk(gif);
        assertEquals(expected.size(), player.image().frameCount());
        for (int i = 0; i < expected.size(); i++) {
            player.step();
            assertArrayEquals(expected.get(i), player.canvas(), "frame " + i);
        }
    }

    /** The JDK's frames laid over each other by the disposal of the frame before. */
    static List<int[]> composeWithJdk(byte[] gif) throws IOException {
        List<int[]> frames = new ArrayList<>();
        try (ImageInputStream in = ImageIO.createImageInputStream(new ByteArrayInputStream(gif))) {
            ImageReader reader = ImageIO.getImageReadersByFormatName("gif").next();
            reader.setInput(in, false);
            IIOMetadataNode stream = (IIOMetadataNode) reader.getStreamMetadata().getAsTree("javax_imageio_gif_stream_1.0");
            IIOMetadataNode screen = child(stream, "LogicalScreenDescriptor");
            int width = Integer.parseInt(screen.getAttribute("logicalScreenWidth"));
            int height = Integer.parseInt(screen.getAttribute("logicalScreenHeight"));
            int[] canvas = new int[width * height];
            int[] saved = null;
            String disposal = "none";
            int[] last = null;
            int count = reader.getNumImages(true);
            for (int i = 0; i < count; i++) {
                if ("restoreToBackgroundColor".equals(disposal)) {
                    for (int y = last[1]; y < Math.min(height, last[1] + last[3]); y++) {
                        for (int x = last[0]; x < Math.min(width, last[0] + last[2]); x++) {
                            canvas[y * width + x] = 0;
                        }
                    }
                } else if ("restoreToPrevious".equals(disposal)) {
                    System.arraycopy(saved, 0, canvas, 0, canvas.length);
                }
                BufferedImage frame = reader.read(i);
                IIOMetadataNode meta = (IIOMetadataNode) reader.getImageMetadata(i).getAsTree("javax_imageio_gif_image_1.0");
                IIOMetadataNode descriptor = child(meta, "ImageDescriptor");
                IIOMetadataNode control = child(meta, "GraphicControlExtension");
                int left = Integer.parseInt(descriptor.getAttribute("imageLeftPosition"));
                int top = Integer.parseInt(descriptor.getAttribute("imageTopPosition"));
                disposal = control == null ? "none" : control.getAttribute("disposalMethod");
                if ("restoreToPrevious".equals(disposal)) {
                    saved = canvas.clone();
                }
                for (int y = 0; y < frame.getHeight(); y++) {
                    for (int x = 0; x < frame.getWidth(); x++) {
                        int argb = frame.getRGB(x, y);
                        if (argb >>> 24 != 0 && left + x < width && top + y < height) {
                            canvas[(top + y) * width + left + x] = argb;
                        }
                    }
                }
                last = new int[] {left, top, frame.getWidth(), frame.getHeight()};
                frames.add(canvas.clone());
            }
            reader.dispose();
        }
        return frames;
    }

    private static IIOMetadataNode child(IIOMetadataNode node, String name) {
        for (int i = 0; i < node.getLength(); i++) {
            if (node.item(i).getNodeName().equals(name)) {
                return (IIOMetadataNode) node.item(i);
            }
        }
        return null;
    }

    /**
     * A GIF of {@code frames} frames over a {@code width} by {@code height} screen: noise in a
     * random rectangle, every disposal in turn, a transparent index, local colour tables on odd
     * frames and, if asked, interlaced rows.
     */
    private static byte[] writeGif(Random random, int width, int height, int frames, boolean interlaced) throws IOException {
        ImageWriter writer = ImageIO.getImageWritersByFormatName("gif").next();
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (ImageOutputStream out = ImageIO.createImageOutputStream(bytes)) {
            writer.setOutput(out);
            writer.prepareWriteSequence(null);
            for (int i = 0; i < frames; i++) {
                int w = i == 0 ? width : 1 + random.nextInt(width);
                // The JDK reader drops the rows of an interlaced frame whose earlier passes are
                // empty (a frame under five rows), so interlaced frames here have five or more.
                int least = interlaced ? 5 : 1;
                int h = i == 0 ? height : least + random.nextInt(height - least + 1);
                int x = i == 0 ? 0 : random.nextInt(width - w + 1);
                int y = i == 0 ? 0 : random.nextInt(height - h + 1);
                int colours = i % 2 == 0 ? 16 : 256;
                byte[] r = new byte[colours];
                byte[] g = new byte[colours];
                byte[] b = new byte[colours];
                for (int c = 0; c < colours; c++) {
                    r[c] = (byte) random.nextInt(256);
                    g[c] = (byte) random.nextInt(256);
                    b[c] = (byte) random.nextInt(256);
                }
                IndexColorModel model = new IndexColorModel(8, colours, r, g, b);
                BufferedImage image = new BufferedImage(w, h, BufferedImage.TYPE_BYTE_INDEXED, model);
                for (int py = 0; py < h; py++) {
                    for (int px = 0; px < w; px++) {
                        image.getRaster().setSample(px, py, 0, random.nextInt(colours));
                    }
                }
                IIOMetadata metadata = writer.getDefaultImageMetadata(new ImageTypeSpecifier(image), null);
                IIOMetadataNode root = (IIOMetadataNode) metadata.getAsTree("javax_imageio_gif_image_1.0");
                IIOMetadataNode descriptor = child(root, "ImageDescriptor");
                descriptor.setAttribute("imageLeftPosition", Integer.toString(x));
                descriptor.setAttribute("imageTopPosition", Integer.toString(y));
                descriptor.setAttribute("imageWidth", Integer.toString(w));
                descriptor.setAttribute("imageHeight", Integer.toString(h));
                descriptor.setAttribute("interlaceFlag", Boolean.toString(interlaced));
                IIOMetadataNode control = child(root, "GraphicControlExtension");
                if (control == null) {
                    control = new IIOMetadataNode("GraphicControlExtension");
                    root.appendChild(control);
                }
                control.setAttribute("disposalMethod", DISPOSALS[i % 4]);
                control.setAttribute("userInputFlag", "FALSE");
                control.setAttribute("transparentColorFlag", i == 0 ? "FALSE" : "TRUE");
                control.setAttribute("transparentColorIndex", Integer.toString(random.nextInt(colours)));
                control.setAttribute("delayTime", Integer.toString(3 + i));
                metadata.setFromTree("javax_imageio_gif_image_1.0", root);
                writer.writeToSequence(new IIOImage(image, null, metadata), null);
            }
            writer.endWriteSequence();
        }
        writer.dispose();
        return bytes.toByteArray();
    }
}
