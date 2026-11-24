package dev.kuruma.core.config;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.DynamicSelectSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.IntSetting;
import dev.kuruma.api.setting.ItemTheme;
import dev.kuruma.api.setting.ItemThemes;
import dev.kuruma.api.setting.ItemThemesSetting;
import dev.kuruma.api.setting.KeyBindSetting;
import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.setting.MultiColorSetting;
import dev.kuruma.api.setting.MultiSelectSetting;
import dev.kuruma.api.setting.SelectOption;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.Settings;
import dev.kuruma.api.setting.StringSetting;
import dev.kuruma.core.config.SettingCodec.Result;
import java.util.List;
import org.junit.jupiter.api.Test;

class SettingCodecTest {

    private enum Info { FPS, PING, MEMORY }

    private static final MultiColor COLORS = new MultiColor(0xFFE91E63, 0xFF3574F0, 0xFF9B59B6, 0xFFF9C12B);
    private static final List<SelectOption> STYLES =
        List.of(new SelectOption("style1", "gui.style.style1.name"), new SelectOption("neon", "gui.style.neon.name"));

    private final Settings settings = Settings.of("test");
    private final BooleanSetting flag = settings.bool("flag", true);
    private final IntSetting amount = settings.integer("amount", 30, 10, 70);
    private final FloatSetting alpha = settings.floating("alpha", 0.5f, 0.0f, 1.0f);
    private final StringSetting name = settings.string("name", "Protect", 16);
    private final EnumSetting<Info> mode = settings.enumValue("mode", Info.class, Info.FPS);
    private final KeyBindSetting key = settings.keyBind("key", 48);
    private final ColorSetting color = settings.color("color", 0xAA2ECC71);
    private final MultiColorSetting colors = settings.multiColor("colors", COLORS);
    private final MultiSelectSetting<Info> info =
        settings.multiSelect("info", Info.class, List.of(Info.FPS, Info.PING), List.of(Info.FPS));
    private final DynamicSelectSetting style = settings.dynamicSelect("style", "style1", () -> STYLES);
    private final ItemThemesSetting items = settings.itemThemes("items", ItemThemes.of(java.util.Map.of(
        "minecraft:diamond_sword", new ItemTheme(dev.kuruma.api.anim.Style2ShaderTheme.COSMOS, 0x8473FF, 0.18f, null, null))));

    private static JsonElement json(String text) {
        return JsonParser.parseString(text);
    }

    private void assertRejected(Setting<?> setting, String... inputs) {
        for (String input : inputs) {
            assertEquals(Result.REJECTED, SettingCodec.decode(setting, json(input)), input);
            assertTrue(setting.isDefault(), input);
        }
    }

    @Test
    void everyTypeSurvivesAWriteAndReadThroughText() {
        flag.set(false);
        amount.set(42);
        alpha.set(0.1f);
        name.set("Kuruma");
        mode.set(Info.MEMORY);
        key.set(-1);
        color.set(0x80FF0000);
        colors.set(1, 0x00000000);
        info.toggle(Info.PING);
        style.set("neon");
        items.set(items.value().withTheme("totem_of_undying", dev.kuruma.api.anim.Style2ShaderTheme.PLASMA)
            .without("minecraft:diamond_sword"));

        for (Setting<?> setting : settings.list()) {
            String written = SettingCodec.encode(setting).toString();
            Object expected = setting.value();
            setting.reset();
            assertEquals(Result.APPLIED, SettingCodec.decode(setting, json(written)), setting.id());
            assertEquals(expected, setting.value(), setting.id());
        }
    }

    @Test
    void itemThemesKeepTheirOptionalValuesAndDropWhatIsNotAnItemTheme() {
        assertEquals("{\"minecraft:diamond_sword\":{\"theme\":\"COSMOS\",\"tintColor\":\"#8473FF\",\"tintMix\":0.18}}",
            SettingCodec.encode(items).toString());
        assertEquals(Result.REPAIRED, SettingCodec.decode(items, json(
            "{\"Minecraft:Stick\":{\"theme\":\"AURORA\",\"pulseAlpha\":0.85,\"pulseEffectOnly\":true},"
                + "\"not an id\":{\"theme\":\"COSMOS\"},\"minecraft:apple\":{\"theme\":\"NOPE\"},"
                + "\"minecraft:bow\":{\"theme\":\"VOID\",\"tintColor\":\"red\",\"tintMix\":3}}")));
        assertEquals(java.util.List.of("minecraft:stick", "minecraft:bow"), java.util.List.copyOf(items.value().asMap().keySet()));
        assertEquals(new ItemTheme(dev.kuruma.api.anim.Style2ShaderTheme.AURORA, null, null, 0.85f, true),
            items.value().get("stick"));
        assertEquals(new ItemTheme(dev.kuruma.api.anim.Style2ShaderTheme.VOID, null, 1.0f, null, null),
            items.value().get("minecraft:bow"));
        assertRejected(items, "[]", "\"x\"", "3");
    }

    @Test
    void valuesAreWrittenInTheDocumentedShapes() {
        assertEquals("true", SettingCodec.encode(flag).toString());
        assertEquals("30", SettingCodec.encode(amount).toString());
        assertEquals("0.5", SettingCodec.encode(alpha).toString());
        assertEquals("\"Protect\"", SettingCodec.encode(name).toString());
        assertEquals("\"FPS\"", SettingCodec.encode(mode).toString());
        assertEquals("48", SettingCodec.encode(key).toString());
        assertEquals("-1439773583", SettingCodec.encode(color).toString());
        assertEquals("[-1499549,-13273872,-6596170,-409301]", SettingCodec.encode(colors).toString());
        assertEquals("[\"FPS\"]", SettingCodec.encode(info).toString());
        assertEquals("\"style1\"", SettingCodec.encode(style).toString());
    }

    @Test
    void valuesOfTheWrongShapeResetTheSettingToItsDefault() {
        flag.set(false);
        assertRejected(flag, "1", "\"true\"", "null", "[]");
        amount.set(11);
        assertRejected(amount, "1.5", "\"30\"", "true", "1e300", "{}");
        alpha.set(0.9f);
        assertRejected(alpha, "\"0.5\"", "false", "1e99", "[0.5]");
        name.set("x");
        assertRejected(name, "5", "null", "[\"a\"]");
        mode.set(Info.PING);
        assertRejected(mode, "\"fps\"", "\"UNKNOWN\"", "0");
        key.set(65);
        assertRejected(key, "-2", "20", "9999", "48.5", "\"A\"");
        color.set(0);
        assertRejected(color, "4294967296", "-2147483649", "0.5", "\"#FFFFFF\"");
        colors.set(0, 0);
        assertRejected(colors, "[1,2,3]", "[1,2,3,4,5]", "[1,2,3,\"4\"]", "7");
        info.toggle(Info.PING);
        assertRejected(info, "\"FPS\"", "{}");
        style.set("neon");
        assertRejected(style, "\"missing\"", "3");
    }

    @Test
    void usableValuesAreAdjustedAndReportedAsRepaired() {
        assertEquals(Result.REPAIRED, SettingCodec.decode(amount, json("500")));
        assertEquals(70, amount.get());
        assertEquals(Result.REPAIRED, SettingCodec.decode(alpha, json("-4")));
        assertEquals(0.0f, alpha.get());
        assertEquals(Result.REPAIRED, SettingCodec.decode(name, json("\"0123456789abcdefXYZ\"")));
        assertEquals("0123456789abcdef", name.value());
    }

    @Test
    void coloursAcceptTheUnsignedNotationAndStoreTheSameBits() {
        assertEquals(Result.REPAIRED, SettingCodec.decode(color, json("4293467747")));
        assertEquals(0xFFE91E63, color.get());
        assertEquals(Result.APPLIED, SettingCodec.decode(color, json("-1499549")));
        assertEquals(0xFFE91E63, color.get());

        assertEquals(Result.REPAIRED, SettingCodec.decode(colors, json("[4294967295,0,-1,255]")));
        assertEquals(new MultiColor(-1, 0, -1, 255), colors.value());
    }

    @Test
    void multiSelectDropsUnknownAndRepeatedNamesButKeepsStoredOrder() {
        assertEquals(Result.APPLIED, SettingCodec.decode(info, json("[\"PING\",\"FPS\"]")));
        assertEquals(List.of(Info.PING, Info.FPS), info.value().selected());

        assertEquals(Result.REPAIRED, SettingCodec.decode(info, json("[\"PING\",\"MEMORY\",\"PING\",7,\"FPS\"]")));
        assertEquals(List.of(Info.PING, Info.FPS), info.value().selected());

        assertEquals(Result.APPLIED, SettingCodec.decode(info, json("[]")));
        assertFalse(info.contains(Info.FPS));
    }
}
