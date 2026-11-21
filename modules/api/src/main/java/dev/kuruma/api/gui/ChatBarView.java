package dev.kuruma.api.gui;

import java.util.List;

/**
 * The chat translator's bar over the chat line, as data: what the active GUI style draws (see
 * {@link GuiOverlayRenderer}). The style lays the bar out, draws it and decides what a press hit;
 * the translator keeps the state and acts on {@link #press} and {@link #pick}. Client thread.
 */
public interface ChatBarView {

    /** The bar's chips, left to right. */
    enum Chip {
        /** Translation on or off. */
        STATE,
        /** The language one writes in; opens its list. */
        SOURCE,
        /** Swaps the two languages. */
        SWAP,
        /** The language messages go out in; opens its list. */
        TARGET,
        /** Whether others' messages are translated too. */
        INCOMING
    }

    /** Which language list is open over the bar. */
    enum OpenList { NONE, SOURCE, TARGET }

    /** A chip's text, in the client's language. */
    String text(Chip chip);

    /** Whether translation is on; with it off the language chips are drawn dimmed. */
    boolean enabled();

    /** Whether others' messages are translated. */
    boolean incoming();

    /** A note after the chips (a message is being translated), or {@code null}. */
    String status();

    OpenList openList();

    /** The languages of the open list, by their own names, top to bottom; empty when none is open. */
    List<String> languages();

    /**
     * The same languages named in the client's language (in its common script), for a style whose
     * font cannot draw a language's own name (Chinese, Kazakh letters and the like).
     */
    List<String> languagesInClientLanguage();

    /** The index in {@link #languages()} of the language now chosen. */
    int chosen();

    /** A press on a chip. */
    void press(Chip chip);

    /** A press on the open list's {@code index}th language. */
    void pick(int index);

    /** Closes the open list. */
    void closeList();
}
