package dev.kuruma.api.world;

import net.minecraft.resources.Identifier;

/**
 * One item-cooldown event received from the server.
 *
 * @param group        cooldown group identifier
 * @param ticks        cooldown duration in ticks
 * @param receivedAtMs client wall-clock receive time
 */
public record CooldownEvent(Identifier group, int ticks, long receivedAtMs) {
}
