package dev.kuruma.features.client.balancer;

/**
 * Soup MC Tiers balancer fix type.
 *
 * <p>The identifiers match Soup's RPC icon names after lowercasing.</p>
 */
public enum BalancerFixType {
    VANILLA("Vanilla", "vanilla"),
    UHC("UHC", "uhc"),
    POT("Pot", "pot"),
    NETH_OP("NethOP", "nethop"),
    SMP("SMP", "smp"),
    SWORD("Sword", "sword"),
    AXE("Axe", "axe"),
    MACE("Mace", "mace");

    private final String displayName;
    private final String id;

    BalancerFixType(String displayName, String id) {
        this.displayName = displayName;
        this.id = id;
    }

    /**
     * Returns the Soup display name.
     *
     * @return display name
     */
    public String displayName() {
        return displayName;
    }

    /**
     * Returns the lowercase identifier used by Soup's RPC icon.
     *
     * @return lowercase identifier
     */
    public String id() {
        return id;
    }
}
