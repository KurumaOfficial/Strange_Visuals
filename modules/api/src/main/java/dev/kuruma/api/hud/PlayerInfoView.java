package dev.kuruma.api.hud;

/** Readings about the player at the bottom left: speed, server TPS and block position. */
public interface PlayerInfoView extends HudView {

    enum Layout { HORIZONTAL, VERTICAL }

    /** One panel for all readings, or a panel each. */
    enum Style { MONO, SPLIT }

    enum Reading { BPS, TPS, XYZ }

    Layout layout();

    Style style();

    boolean showBackground();

    boolean coloredSeparators();

    boolean separatorGradient();

    HudIconStyle icons();

    int size();

    Reading reading(int index);

    String text(int index);

    @Override
    default boolean hasContent() {
        return size() > 0;
    }
}
