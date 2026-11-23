package kotakbaz.rain.util.io;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.function.Function;

public enum ResourcePathMode {
    INSIDE_JAR(var0 -> ResourcePathMode.class.getClassLoader().getResourceAsStream(var0)),
    OUTSIDE_JAR(
            var0 -> {
                try {
                    return Files.newInputStream(Paths.get(var0));
                } catch (Exception var2) {
                    throw new RuntimeException(var2);
                }
            });

    public final Function<String, InputStream> streamCreateFunction;

    ResourcePathMode(Function<String, InputStream> var3) {
        this.streamCreateFunction = var3;
    }
}
