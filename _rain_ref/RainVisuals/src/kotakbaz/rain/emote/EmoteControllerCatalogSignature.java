package kotakbaz.rain.emote;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

public record EmoteControllerCatalogSignature(
        List<Path> files, Map<Path, EmoteControllerFileStamp> stamps) {
    public static EmoteControllerCatalogSignature empty() {
        return new EmoteControllerCatalogSignature(List.of(), Map.of());
    }

    public static EmoteControllerCatalogSignature read(Path var0) throws IOException {
        if (!Files.isDirectory(var0, new LinkOption[0])) {
            return empty();
        }

        Stream<Path> var2 = Files.walk(var0);

        List<Path> var1;
        try {
            var1 =
                    var2.filter(
                                    var0x ->
                                            Files.isRegularFile(var0x, new LinkOption[0])
                                                    && var0x.getFileName()
                                                            .toString()
                                                            .endsWith(".json"))
                            .sorted(
                                    Comparator.comparing(
                                            var1x -> var0.relativize(var1x).toString()))
                            .toList();
        } catch (Throwable var7) {
            if (var2 != null) {
                try {
                    var2.close();
                } catch (Throwable var6) {
                    var7.addSuppressed(var6);
                }
            }

            throw var7;
        }

        if (var2 != null) {
            var2.close();
        }

        LinkedHashMap var8 = new LinkedHashMap();

        for (Path var4 : var1) {
            FileTime var5 = Files.getLastModifiedTime(var4);
            var8.put(var4, new EmoteControllerFileStamp(Files.size(var4), var5.toMillis()));
        }

        return new EmoteControllerCatalogSignature(List.copyOf(var1), Map.copyOf(var8));
    }

    public static EmoteControllerCatalogSignature readFiles(List<Path> var0) throws IOException {
        ArrayList<Path> var1 = new ArrayList<>();

        for (Path var3 : var0) {
            Path var4 = var3.toAbsolutePath().normalize();
            if (Files.isRegularFile(var4, new LinkOption[0])
                    && var4.getFileName().toString().endsWith(".json")) {
                var1.add(var4);
            }
        }

        LinkedHashMap var6 = new LinkedHashMap();

        for (Path var8 : var1) {
            FileTime var5 = Files.getLastModifiedTime(var8);
            var6.put(var8, new EmoteControllerFileStamp(Files.size(var8), var5.toMillis()));
        }

        return new EmoteControllerCatalogSignature(List.copyOf(var1), Map.copyOf(var6));
    }

    public EmoteControllerFileStamp fileStamp(Path var1) {
        return (EmoteControllerFileStamp) this.stamps.get(var1);
    }
}
