package dev.kuruma.gui.style1;

/** A row whose option list opens below it. At most one is open at a time. */
interface Dropdown {

    /** Whether the pointer is over the open list or its button. */
    boolean listHovered(double mouseX, double mouseY);

    default boolean scroll(double mouseX, double mouseY, double amount) {
        return false;
    }

    /** Folds the list without asking the host. */
    void fold();
}
