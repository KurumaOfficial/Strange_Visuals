package kotakbaz.rain.render.texture;

import kotakbaz.rain.client.ClientConstants;
import kotakbaz.rain.util.io.Resources;

import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.io.Closeable;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public final class TextureLoader {
    @NotNull private static final Map<String, TextureLoaderTextureRequest> loadQueue;
    private static boolean bootstrapped;
    @NotNull public static final TextureLoader INSTANCE;

    static {
        INSTANCE = new TextureLoader();
        loadQueue = new HashMap();
    }

    @Nullable
    public final RainGlTexture get(@NotNull String string) {
        Intrinsics.checkNotNullParameter(string, "name");
        return TextureRegistry.getTexture(string);
    }

    public final void register(
            @NotNull String string,
            @NotNull String string2,
            @NotNull TextureFiltering textureFiltering) {
        Intrinsics.checkNotNullParameter(string, "name");
        Intrinsics.checkNotNullParameter(string2, "path");
        Intrinsics.checkNotNullParameter((Object) textureFiltering, "filtering");
        TextureLoaderTextureRequest textureLoaderTextureRequest =
                new TextureLoaderTextureRequest(string2, textureFiltering);
        if (bootstrapped) {
            this.loadSingle(string, textureLoaderTextureRequest);
        } else {
            loadQueue.put(string, textureLoaderTextureRequest);
        }
    }

    public static /* synthetic */ void register$default(
            TextureLoader textureLoader,
            String string,
            String string2,
            TextureFiltering textureFiltering,
            int n,
            Object object) {
        if ((n & 4) != 0) {
            textureFiltering = TextureFiltering.SMOOTH;
        }
        textureLoader.register(string, string2, textureFiltering);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private final void loadSingle(
            String string, TextureLoaderTextureRequest textureLoaderTextureRequest) {
        String string2 = textureLoaderTextureRequest.getPath();
        String string3 = "assets/" + ClientConstants.getCLIENT_ID() + "/" + string2;
        InputStream inputStream = Resources.fromAssets(string3);
        if (inputStream == null) {
            System.err.println("Texture file not found: " + string2);
            return;
        }
        try {
            Closeable closeable = inputStream;
            Throwable throwable = null;
            try {
                Object object = (InputStream) closeable;
                boolean bl = false;
                TexturePixels texturePixels =
                        TextureSources.INPUT_STREAM.load(
                                (InputStream) object,
                                TextureColorMode.RGBA,
                                textureLoaderTextureRequest.getFiltering(),
                                TextureWrapping.DEFAULT);
                RainGlTexture rainGlTexture = RainGlTexture.of(string, texturePixels);
                boolean bl2 = TextureRegistry.addTexture(string, rainGlTexture);
                System.out.println(
                        (Object) ((bl2 ? "[SUCCESS]" : "[FAILED]") + " Loaded texture: " + string));
                object = Unit.INSTANCE;
            } catch (Throwable throwable2) {
                throwable = throwable2;
                throw throwable2;
            } finally {
                CloseableKt.closeFinally(closeable, throwable);
            }
        } catch (Exception exception) {
            System.err.println("Failed to load texture: " + string);
            exception.printStackTrace();
        }
    }

    public final void load() {
        if (bootstrapped) {
            return;
        }
        System.out.println((Object) "Starting texture loading...");
        long l = System.currentTimeMillis();
        Map<String, TextureLoaderTextureRequest> map = loadQueue;
        boolean bl = false;
        Iterator<Map.Entry<String, TextureLoaderTextureRequest>> iterator2 =
                map.entrySet().iterator();
        while (iterator2.hasNext()) {
            Map.Entry<String, TextureLoaderTextureRequest> entry;
            Map.Entry<String, TextureLoaderTextureRequest> entry2 = entry = iterator2.next();
            boolean bl2 = false;
            String string = entry2.getKey();
            TextureLoaderTextureRequest textureLoaderTextureRequest = entry2.getValue();
            INSTANCE.loadSingle(string, textureLoaderTextureRequest);
        }
        loadQueue.clear();
        bootstrapped = true;
        System.out.println(
                (Object) ("Loaded textures in " + (System.currentTimeMillis() - l) + " ms"));
    }

    private TextureLoader() {
        super();
    }
}
