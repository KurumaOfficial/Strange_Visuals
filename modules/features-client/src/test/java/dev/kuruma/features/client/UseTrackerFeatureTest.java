package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.client.Consumptions;
import dev.kuruma.api.localization.LocalizationService;
import net.minecraft.ChatFormatting;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TextColor;
import net.minecraft.network.chat.contents.TranslatableContents;
import org.junit.jupiter.api.Test;

final class UseTrackerFeatureTest {

    private final TestLanguage lang = new TestLanguage();

    @Test
    void listensOnlyWhileEnabled() {
        var feature = new UseTrackerFeature();
        var services = new TestServices();
        var consumptions = new TestConsumptions();
        services.put(Consumptions.class, consumptions);
        services.put(LocalizationService.class, lang);

        assertEquals("usetracker", feature.id());
        assertFalse(feature.enabledByDefault());
        assertFalse(feature.alwaysEnabled());
        assertFalse(consumptions.hasListeners());
        feature.onEnable(services);
        assertTrue(consumptions.hasListeners());
        feature.onDisable(services);
        assertFalse(consumptions.hasListeners());
        feature.onEnable(services);
        assertTrue(consumptions.hasListeners());
    }

    @Test
    void usesDifferentLocalMessagesForFoodAndDrink() {
        var food = UseTrackerFeature.message(lang, Consumptions.Kind.FOOD, Component.literal("Bread"));
        var drink = UseTrackerFeature.message(lang, Consumptions.Kind.DRINK, Component.literal("Milk"));

        assertEquals("Finished eating Bread", food.getString());
        assertEquals("Finished drinking Milk", drink.getString());
        var contents = assertInstanceOf(TranslatableContents.class, drink.getContents());
        var name = assertInstanceOf(Component.class, contents.getArgs()[0]);
        assertEquals(TextColor.fromLegacyFormat(ChatFormatting.GOLD), name.getStyle().getColor());
    }

    private static final class TestConsumptions implements Consumptions {
        private Listener listener;

        @Override
        public void addListener(Listener listener) {
            this.listener = listener;
        }

        @Override
        public void removeListener(Listener listener) {
            assertEquals(this.listener, listener);
            this.listener = null;
        }

        @Override
        public boolean hasListeners() {
            return listener != null;
        }

        @Override
        public void finished(LocalPlayer player, Kind kind, Component itemName) {
            throw new AssertionError("Unexpected consumption in the feature lifecycle test");
        }
    }

    private static final class TestLanguage implements LocalizationService {
        @Override
        public String get(String key) {
            return switch (key) {
                case "message.usetracker.ate" -> "Finished eating %s";
                case "message.usetracker.drank" -> "Finished drinking %s";
                default -> throw new AssertionError("Unexpected translation key " + key);
            };
        }

        @Override
        public boolean has(String key) {
            return key.equals("message.usetracker.ate") || key.equals("message.usetracker.drank");
        }

        @Override
        public String language() {
            return "en_us";
        }

        @Override
        public boolean setLanguage(String language) {
            return false;
        }

        @Override
        public void addListener(Runnable listener) {
        }

        @Override
        public void removeListener(Runnable listener) {
        }
    }
}
