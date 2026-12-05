package dev.kuruma.features.client.presence;

/** The player's choice of season: by the date of the computer, or one of the fixed ones, the New Year included. */
public enum SeasonChoice {
    AUTO(null), WINTER(Season.WINTER), SPRING(Season.SPRING), SUMMER(Season.SUMMER), AUTUMN(Season.AUTUMN),
    NEW_YEAR(Season.NEW_YEAR);

    private final Season fixed;

    SeasonChoice(Season fixed) {
        this.fixed = fixed;
    }

    /** The fixed season, or {@code byDate} when the choice is {@link #AUTO}. */
    public Season resolve(Season byDate) {
        return fixed == null ? byDate : fixed;
    }
}
