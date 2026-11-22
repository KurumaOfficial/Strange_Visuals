package dev.kuruma.core.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import dev.kuruma.api.client.Cosmetics;
import java.util.List;
import org.junit.jupiter.api.Test;

final class CosmeticsRegistryTest {

    @Test
    void collectsMultipleItemsUnderTheSameCategoryAndRejectsDuplicateIds() {
        var registry = new CosmeticsRegistry();
        var hats = new Cosmetics.Category("hats", "cosmetics.category.hats");
        var pets = new Cosmetics.Category("pets", "cosmetics.category.pets");
        var first = item("chinahat");
        var second = item("beret");
        registry.register(hats, first);
        registry.register(hats, second);
        registry.register(pets, item("parrot"));

        assertEquals(List.of(hats, pets), registry.categories());
        assertEquals(List.of(first, second), registry.items("hats"));
        assertThrows(IllegalArgumentException.class, () -> registry.register(pets, first));
        assertEquals(1, registry.items("pets").size());
    }

    private static Cosmetics.Item item(String id) {
        return new Cosmetics.Item(id, id, id, List.of(), () -> false, enabled -> {},
            (pose, nodes, light, state, model) -> {}, (pose, nodes, light, state, model) -> {});
    }
}
