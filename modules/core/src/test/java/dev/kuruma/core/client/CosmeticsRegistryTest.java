package dev.kuruma.core.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.client.Cosmetics;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import net.minecraft.SharedConstants;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.server.Bootstrap;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

final class CosmeticsRegistryTest {

    @BeforeAll
    static void loadItems() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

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

    @Test
    void preparesVanillaLayersOnlyForEquippedItemsAndVisibleAvatars() {
        var registry = new CosmeticsRegistry();
        var enabled = new AtomicBoolean(false);
        registry.register(new Cosmetics.Category("capes", "cosmetics.category.capes"),
            new Cosmetics.Item("cape", "cape", "cape", List.of(), enabled::get, enabled::set,
                (Cosmetics.AvatarAppearance) state -> state.showCape = true));
        var state = new AvatarRenderState();
        state.showCape = false;
        registry.prepare(state, false);
        assertFalse(state.showCape);
        enabled.set(true);
        state.isInvisible = true;
        registry.prepare(state, false);
        assertFalse(state.showCape);
        state.isInvisible = false;
        registry.prepare(state, false);
        assertTrue(state.showCape);
    }

    @Test
    void aTriedOnItemIsShownOnTheDollInPlaceOfWhatIsWornFromItsCategoryAndNotInTheWorld() {
        var registry = new CosmeticsRegistry();
        var capes = new Cosmetics.Category("capes", "cosmetics.category.capes");
        var hats = new Cosmetics.Category("hats", "cosmetics.category.hats");
        StringBuilder drawn = new StringBuilder();
        registry.register(capes, look("red", true, drawn));
        registry.register(capes, look("blue", false, drawn));
        registry.register(hats, look("crown", true, drawn));
        var state = new AvatarRenderState();

        registry.prepare(state, true);
        assertEquals("red crown ", drawn.toString(), "nothing tried on: the doll wears what is worn");
        drawn.setLength(0);

        registry.preview("blue");
        assertEquals("blue", registry.previewed());
        registry.prepare(state, true);
        assertEquals("crown blue ", drawn.toString(), "the worn cape is put aside, the tried one drawn last");
        drawn.setLength(0);
        registry.prepare(state, false);
        assertEquals("red crown ", drawn.toString(), "the world keeps what is worn");
        drawn.setLength(0);

        registry.preview("nothing");
        assertNull(registry.previewed(), "an unknown item is not tried on");
        registry.preview("blue");
        registry.remove("blue");
        assertNull(registry.previewed(), "a removed item is no longer tried on");
    }

    @Test
    void aFailureWhileOnlyTriedOnDoesNotKeepTheItemFromBeingWorn() {
        var registry = new CosmeticsRegistry();
        var worn = new AtomicBoolean(false);
        var calls = new int[1];
        registry.register(new Cosmetics.Category("capes", "cosmetics.category.capes"),
            new Cosmetics.Item("broken", "broken", "broken", List.of(), worn::get, worn::set,
                (Cosmetics.AvatarAppearance) state -> {
                    calls[0]++;
                    if (!worn.get()) {
                        throw new IllegalStateException("not ready while not worn");
                    }
                }));
        var state = new AvatarRenderState();
        registry.preview("broken");
        registry.prepare(state, true);
        registry.prepare(state, true);
        assertEquals(1, calls[0], "after one failure it is not tried on again");
        worn.set(true);
        registry.prepare(state, false);
        assertEquals(2, calls[0], "worn, it is drawn in the world");
    }

    private static Cosmetics.Item look(String id, boolean worn, StringBuilder drawn) {
        return new Cosmetics.Item(id, id, id, List.of(), () -> worn, on -> {},
            (Cosmetics.AvatarAppearance) state -> drawn.append(id).append(' '));
    }

    private static Cosmetics.Item item(String id) {
        return new Cosmetics.Item(id, id, id, List.of(), () -> false, enabled -> {},
            (pose, nodes, light, state, model) -> {}, (pose, nodes, light, state, model) -> {});
    }
}
