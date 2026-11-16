package dev.kuruma.gui.soup;

/** A row whose option list opens below it. At most one is open at a time. */
interface Dropdown {

    /** Whether the pointer is over the open list or its button. */
    boolean listHovered(double mouseX, double mouseY);

    /** Folds the list without asking the host. */
    void fold();
}
