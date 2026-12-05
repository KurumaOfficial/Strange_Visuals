package dev.kuruma.core.config;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.google.gson.JsonObject;
import dev.kuruma.api.setting.SelectOption;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class ClientBrandingConfigTest {

    @TempDir
    Path directory;

    @Test
    void firstLaunchCreatesAnEditableFileWithBothBuiltInOptions() throws Exception {
        ClientBrandingConfig branding = new ClientBrandingConfig(directory, "Product Name", key -> key.equals("client.name.alternate") ? "Alt" : key);

        assertEquals("[]", Files.readString(directory.resolve(ClientBrandingConfig.FILE_NAME)).strip());
        assertEquals("Product Name", branding.name());
        assertEquals(List.of("kuruma", "alternate"), branding.options().stream().map(SelectOption::id).toList());
        branding.select("alternate");
        assertEquals("Alt", branding.name());
    }

    @Test
    void savesStableIdsAndRecoversAfterTheChosenNameIsRemoved() throws Exception {
        Path file = directory.resolve(ClientBrandingConfig.FILE_NAME);
        Files.writeString(file, """
            [
              {"id":"kuruma","name":"Override"},
              {"id":"sample","name":"Мой клиент"},
              {"id":"sample","name":"Duplicate"},
              {"id":"invalid name","name":"Invalid"},
              {"id":"broken","name":42},
              {"id":"multi_line","name":"First\\nSecond"}
            ]
            """);
        ClientBrandingConfig branding = new ClientBrandingConfig(directory, "Product Name", key -> key.equals("client.name.alternate") ? "Alt" : key);
        AtomicInteger writes = new AtomicInteger();
        branding.listen(writes::incrementAndGet);
        branding.select("sample");
        branding.select("sample");
        branding.select("unknown");

        assertEquals(1, writes.get());
        assertEquals("Мой клиент", branding.name());
        assertEquals(List.of("kuruma", "alternate", "sample"),
            branding.options().stream().map(SelectOption::id).toList());
        assertEquals("Мой клиент", branding.options().getLast().displayName(key -> "Translation"));
        JsonObject saved = new JsonObject();
        branding.write(saved);
        Files.writeString(file, "[{\"id\":\"sample\",\"name\":\"Renamed\"}]");
        ClientBrandingConfig restarted = new ClientBrandingConfig(directory, "Product Name", key -> key.equals("client.name.alternate") ? "Alt" : key);
        restarted.read(saved);
        assertEquals("Renamed", restarted.name());

        Files.writeString(file, "[]");
        ClientBrandingConfig removed = new ClientBrandingConfig(directory, "Product Name", key -> key.equals("client.name.alternate") ? "Alt" : key);
        removed.read(saved);
        assertEquals("Product Name", removed.name());
    }

    @Test
    void brokenJsonKeepsBuiltInsAndLeavesTheFileForTheUser() throws Exception {
        Path file = directory.resolve(ClientBrandingConfig.FILE_NAME);
        Files.writeString(file, "[");
        ClientBrandingConfig branding = new ClientBrandingConfig(directory, "Product Name", key -> key.equals("client.name.alternate") ? "Alt" : key);

        assertEquals("[", Files.readString(file));
        assertEquals(2, branding.options().size());
        assertEquals("Product Name", branding.name());
    }
}
