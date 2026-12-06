package dev.kuruma.api.start;

/**
 * A title screen built on the game's own that writes its own version line in the corner (ADR-0490): the game's
 * title screen asks it for the line in place of the one it would draw.
 */
public interface TitleVersionLine {

    /** The line to draw in place of {@code vanilla}, the game's own ("Minecraft 1.21.11/Fabric (Modded)"). */
    String versionLine(String vanilla);
}
