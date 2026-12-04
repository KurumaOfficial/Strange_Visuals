package dev.kuruma.features.client.presence;

/** The player's choice of season: by the date of the computer, or one of the four fixed. */
public enum SeasonChoice {
    AUTO(null), WINTER(Season.WINTER), SPRING(Season.SPRING), SUMMER(Season.SUMMER), AUTUMN(Season.AUTUMN);

    private final Season fixed;

    SeasonChoice(Season fixed) {
        this.fixed = fixed;
    }

    /** The fixed season, or {@code byDate} when the choice is {@link #AUTO}. */
    public Season resolve(Season byDate) {
        return fixed == null ? byDate : fixed;
    }
}
