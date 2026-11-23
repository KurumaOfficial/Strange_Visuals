package ru.method.linkenvisuals.cosmetics;

import com.google.gson.JsonParser;
import org.junit.jupiter.api.Test;
import ru.method.linkenvisuals.cosmetics.model.CosmeticProfile;
import ru.method.linkenvisuals.cosmetics.model.CosmeticSlot;
import ru.method.linkenvisuals.cosmetics.persistence.CosmeticProfileCodec;
import static org.junit.jupiter.api.Assertions.*;

class CharacterProfileTest {
    @Test void characterAndAttachmentsSurviveSyncRoundTrip() {
        var profile = new CosmeticProfile().with(CosmeticSlot.CHARACTER, "character_rudy")
                .with(CosmeticSlot.HAT, "hat_halo").with(CosmeticSlot.WINGS, "wings_angel")
                .withTint(CosmeticSlot.HAT, 0xFF99BBFF);
        var decoded = CosmeticProfileCodec.fromJson(CosmeticProfileCodec.toJson(profile));
        assertEquals("character_rudy", decoded.get(CosmeticSlot.CHARACTER));
        assertEquals("hat_halo", decoded.get(CosmeticSlot.HAT));
        assertEquals("wings_angel", decoded.get(CosmeticSlot.WINGS));
        assertEquals(0xFF99BBFF, decoded.getTint(CosmeticSlot.HAT));
    }

    @Test void oldProfilesKeepTheVanillaPlayerAndUnknownCharactersAreIgnored() {
        var old = CosmeticProfileCodec.fromJson(JsonParser.parseString("{\"wings\":\"wings_angel\"}"));
        assertEquals("none", old.get(CosmeticSlot.CHARACTER));
        assertEquals("wings_angel", old.get(CosmeticSlot.WINGS));
        var future = CosmeticProfileCodec.fromJson(JsonParser.parseString("{\"character\":\"missing_model\"}"));
        assertEquals("none", future.get(CosmeticSlot.CHARACTER));
        var wrongSlot = CosmeticProfileCodec.fromJson(JsonParser.parseString("{\"character\":\"wings_angel\"}"));
        assertEquals("none", wrongSlot.get(CosmeticSlot.CHARACTER));
    }
}
