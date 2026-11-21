package dev.kuruma.hooks;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.client.OverrideSlots.NameProtectValue;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Style;
import net.minecraft.util.FormattedCharSequence;
import org.junit.jupiter.api.Test;

class NameProtectTest {

    @Test
    void aliasesFriendsAndTheLocalNameInOnePass() {
        var filter = new NameFilter();
        var protection = new NameProtectValue("Alice", "Bob", List.of("Bob", "[Fake]", "alice"), true);
        assertEquals("§aBob, ⏏SystemFriend! SystemFriend§r", filter.apply("§aALICE, ⏏bOb! [Fake]§r", protection));
        String unchanged = "Alicebob Bob_2 [Fake]Account";
        assertSame(unchanged, filter.apply(unchanged, protection));
        assertEquals("SystemFriend Alice", filter.apply("Bob Alice", new NameProtectValue("", "", List.of("Bob"), false)));
        assertSame(unchanged, filter.apply(unchanged, null));
    }

    @Test
    void replacesAnExistingStyledSequenceAtLayoutAndRetainsUnchangedStyles() {
        var filter = new NameFilter();
        Style green = Style.EMPTY.withColor(ChatFormatting.GREEN);
        Style yellow = Style.EMPTY.withColor(ChatFormatting.YELLOW);
        Style red = Style.EMPTY.withColor(ChatFormatting.RED);
        var text = FormattedCharSequence.composite(
            FormattedCharSequence.forward("🚀", green),
            FormattedCharSequence.forward("Al", yellow),
            FormattedCharSequence.forward("ice ", green),
            FormattedCharSequence.forward("Bob!", red));
        assertSame(text, filter.apply(text, null));
        var chars = new StringBuilder();
        var styles = new ArrayList<Style>();
        filter.apply(text, new NameProtectValue("Alice", "Me", List.of("Bob"), true)).accept((index, style, codePoint) -> {
            chars.appendCodePoint(codePoint);
            styles.add(style);
            return true;
        });
        assertEquals("🚀Me SystemFriend!", chars.toString());
        assertEquals(List.of(green, yellow, yellow, green), styles.subList(0, 4));
        assertTrue(styles.subList(4, styles.size()).stream().allMatch(red::equals));
        assertSame(text, filter.apply(text, null));
    }

    @Test
    void masksOnlyArgumentsOfRecognisedCommandsPreservingOffsets() {
        for (String cmd : List.of("/login", "/l", "/register", "/reg", "/auth", "/changepassword",
            "/changepass", "/cp", "/2fa")) {
            assertTrue(AuthInputMask.protects(cmd + " "));
            assertEquals(cmd + " ** ****", AuthInputMask.mask(cmd + " aa 12🚀"));
        }
        assertEquals("/LOGIN      *", AuthInputMask.mask("/LOGIN      a"));
        assertEquals("/2FA ******", AuthInputMask.mask("/2FA 123456"));
        for (String plain : List.of("", "/login", "try /login pass", "/loginx pass", "/msg friend hi")) {
            assertFalse(AuthInputMask.protects(plain));
            assertSame(plain, AuthInputMask.mask(plain));
        }
    }
}
