package kotakbaz.rain.render.texture.gif;

import org.w3c.dom.Node;

import javax.imageio.metadata.IIOInvalidTreeException;
import javax.imageio.metadata.IIOMetadata;

public abstract class GifMetadata extends IIOMetadata {
    static final int UNDEFINED_INTEGER_VALUE = -1;

    protected static boolean getBooleanAttribute(Node var0, String var1, boolean var2, boolean var3)
            throws IIOInvalidTreeException {
        Node var4 = var0.getAttributes().getNamedItem(var1);
        if (var4 == null) {
            if (!var3) {
                return var2;
            }

            fatal(var0, var1 + "");
        }

        String var5 = var4.getNodeValue();
        if (var5.equals("TRUE") || var5.equals("true")) {
            return true;
        } else if (!var5.equals("FALSE") && !var5.equals("false")) {
            fatal(var0, var1 + "");
            return false;
        } else {
            return false;
        }
    }

    protected static void fatal(Node var0, String var1) throws IIOInvalidTreeException {
        throw new IIOInvalidTreeException(var1, var0);
    }

    protected static int getEnumeratedAttribute(Node var0, String var1, String[] var2)
            throws IIOInvalidTreeException {
        return getEnumeratedAttribute(var0, var1, var2, -1, true);
    }

    protected static float getFloatAttribute(Node var0, String var1)
            throws IIOInvalidTreeException {
        return getFloatAttribute(var0, var1, -1.0F, true);
    }

    protected static String getStringAttribute(
            Node var0, String var1, String var2, boolean var3, String[] var4)
            throws IIOInvalidTreeException {
        Node var5 = var0.getAttributes().getNamedItem(var1);
        if (var5 == null) {
            if (!var3) {
                return var2;
            }

            fatal(var0, var1 + "");
        }

        String var6 = var5.getNodeValue();
        if (var4 != null) {
            if (var6 == null) {
                fatal(var0, var0.getNodeName() + var1);
            }

            boolean var7 = false;

            for (String var11 : var4) {
                if (var6.equals(var11)) {
                    var7 = true;
                    break;
                }
            }

            if (!var7) {
                fatal(var0, var0.getNodeName() + var1);
            }
        }

        return var6;
    }

    protected static boolean getBooleanAttribute(Node var0, String var1)
            throws IIOInvalidTreeException {
        return getBooleanAttribute(var0, var1, false, true);
    }

    public void mergeTree(String var1, Node var2) throws IIOInvalidTreeException {
        if (var1.equals(this.nativeMetadataFormatName)) {
            if (var2 == null) {
                throw new IllegalArgumentException("root == null!");
            }

            this.mergeNativeTree(var2);
        } else {
            if (!var1.equals("javax_imageio_1.0")) {
                throw new IllegalArgumentException("Not a recognized format!");
            }

            if (var2 == null) {
                throw new IllegalArgumentException("root == null!");
            }

            this.mergeStandardTree(var2);
        }
    }

    protected abstract void mergeStandardTree(Node var1) throws IIOInvalidTreeException;

    protected GifMetadata(boolean var1, String var2, String var3, String[] var4, String[] var5) {
        super(var1, var2, var3, var4, var5);
    }

    protected static String getAttribute(Node var0, String var1) throws IIOInvalidTreeException {
        return getAttribute(var0, var1, null, true);
    }

    protected static String getAttribute(Node var0, String var1, String var2, boolean var3)
            throws IIOInvalidTreeException {
        Node var4 = var0.getAttributes().getNamedItem(var1);
        if (var4 == null) {
            if (!var3) {
                return var2;
            }

            fatal(var0, var1 + "");
        }

        return var4.getNodeValue();
    }

    protected static int getIntAttribute(
            Node var0, String var1, int var2, boolean var3, boolean var4, int var5, int var6)
            throws IIOInvalidTreeException {
        String var7 = getStringAttribute(var0, var1, null, var3, null);
        if (var7 != null && !var7.isEmpty()) {
            int var8 = var2;

            try {
                var8 = Integer.parseInt(var7);
            } catch (NumberFormatException var10) {
                fatal(var0, var0.getNodeName() + var1);
            }

            if (var4 && (var8 < var5 || var8 > var6)) {
                fatal(var0, var0.getNodeName() + var1);
            }

            return var8;
        } else {
            return var2;
        }
    }

    protected static int getEnumeratedAttribute(
            Node var0, String var1, String[] var2, int var3, boolean var4)
            throws IIOInvalidTreeException {
        Node var5 = var0.getAttributes().getNamedItem(var1);
        if (var5 == null) {
            if (!var4) {
                return var3;
            }

            fatal(var0, var1 + "");
        }

        String var6 = var5.getNodeValue();

        for (int var7 = 0; var7 < var2.length; var7++) {
            if (var6.equals(var2[var7])) {
                return var7;
            }
        }

        fatal(var0, var1 + "");
        return -1;
    }

    protected static float getFloatAttribute(Node var0, String var1, float var2, boolean var3)
            throws IIOInvalidTreeException {
        String var4 = getStringAttribute(var0, var1, null, var3, null);
        return var4 == null ? var2 : Float.parseFloat(var4);
    }

    protected abstract void mergeNativeTree(Node var1) throws IIOInvalidTreeException;

    protected static int getIntAttribute(Node var0, String var1, boolean var2, int var3, int var4)
            throws IIOInvalidTreeException {
        return getIntAttribute(var0, var1, -1, true, var2, var3, var4);
    }

    protected byte[] getColorTable(Node var1, String var2, boolean var3, int var4)
            throws IIOInvalidTreeException {
        byte[] var5 = new byte[256];
        byte[] var6 = new byte[256];
        byte[] var7 = new byte[256];
        int var8 = -1;
        Node var9 = var1.getFirstChild();
        if (var9 == null) {
            fatal(var1, "Palette has no entries!");
        }

        while (var9 != null) {
            if (!var9.getNodeName().equals(var2)) {
                fatal(var1, var2 + var9.getNodeName());
            }

            int var10 = getIntAttribute(var9, "index", true, 0, 255);
            if (var10 > var8) {
                var8 = var10;
            }

            var5[var10] = (byte) getIntAttribute(var9, "red", true, 0, 255);
            var6[var10] = (byte) getIntAttribute(var9, "green", true, 0, 255);
            var7[var10] = (byte) getIntAttribute(var9, "blue", true, 0, 255);
            var9 = var9.getNextSibling();
        }

        int var14 = var8 + 1;
        if (var3 && var14 != var4) {
            fatal(var1, "Unexpected length for palette!");
        }

        byte[] var11 = new byte[3 * var14];
        int var12 = 0;
        int var13 = 0;

        while (var12 < var14) {
            var11[var13++] = var5[var12];
            var11[var13++] = var6[var12];
            var11[var13++] = var7[var12];
            var12++;
        }

        return var11;
    }
}
