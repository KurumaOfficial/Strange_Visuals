package dev.kuruma.features.visuals.companion;

import java.util.function.Supplier;
import net.minecraft.world.entity.EntityType;

/**
 * The creatures that can follow one's own player as a companion, drawn with the game's own model of
 * each (ADR-0425). Only the gait is decided here, and for some a picture of our own (ADR-0474); the model and
 * animation are the creature's.
 */
public enum CompanionKind {
    BAT("bat", Gait.FLY, () -> EntityType.BAT),
    PARROT("parrot", Gait.FLY, () -> EntityType.PARROT),
    FAIRY("fairy", Gait.FLY, () -> EntityType.ALLAY),
    BEE("bee", Gait.FLY, () -> EntityType.BEE),
    VEX("vex", Gait.FLY, () -> EntityType.VEX),
    AXOLOTL("axolotl", Gait.FLY, () -> EntityType.AXOLOTL),
    FOX("fox", Gait.WALK, () -> EntityType.FOX),
    PIG("pig", Gait.WALK, () -> EntityType.PIG),
    FROG("frog", Gait.WALK, () -> EntityType.FROG),
    /** Swims round the player in the air and puffs up and down (ADR-0473); the game no longer lays a dry pufferfish on its side. */
    PUFFERFISH("pufferfish", Gait.FLY, () -> EntityType.PUFFERFISH),
    SLIME("slime", Gait.HOP, () -> EntityType.SLIME),
    /** The parrot's model and animation in a black raven's picture (ADR-0474). */
    RAVEN("raven", Gait.FLY, () -> EntityType.PARROT, "/assets/kuruma/textures/companions/raven.png");

    /** How a companion gets about: circling in the air, following on the ground, or following in hops. */
    public enum Gait { FLY, WALK, HOP }

    private final String id;
    private final Gait gait;
    private final Supplier<EntityType<?>> type;
    private final String picture;

    CompanionKind(String id, Gait gait, Supplier<EntityType<?>> type) {
        this(id, gait, type, null);
    }

    CompanionKind(String id, Gait gait, Supplier<EntityType<?>> type, String picture) {
        this.id = id;
        this.gait = gait;
        this.type = type;
        this.picture = picture;
    }

    /** The item id's tail and the lang key's tail. */
    public String id() {
        return id;
    }

    public Gait gait() {
        return gait;
    }

    /** The creature's type; reading it loads the game's registries, so tests do not. */
    public EntityType<?> type() {
        return type.get();
    }

    /** The class path of a picture drawn on the creature's model in place of its own, or {@code null} to keep the creature's. */
    public String picture() {
        return picture;
    }

    /** The kind of {@code id} (the setting's value), or {@code null} for none or an unknown one. */
    public static CompanionKind of(String id) {
        for (CompanionKind kind : values()) {
            if (kind.id.equals(id)) {
                return kind;
            }
        }
        return null;
    }
}
