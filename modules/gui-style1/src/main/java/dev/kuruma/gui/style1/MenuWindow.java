package dev.kuruma.gui.style1;

/** A small window floating over the menu: the colour picker or a settings group. */
interface MenuWindow {

    void render(Ui ui);

    boolean hovered(double mouseX, double mouseY);

    /** Description key of what the pointer is over in the window, or {@code null}. */
    String descriptionAt(double mouseX, double mouseY);

    /** @return whether the click was taken; a click inside the window always is */
    boolean click(Ui ui, double mouseX, double mouseY, int button);

    void release(double mouseX, double mouseY, int button);

    /** @return whether the scroll was taken */
    boolean scroll(double mouseX, double mouseY, double amount);

    boolean key(int key, boolean control);

    boolean type(int codePoint);

    /** Starts the closing animation. */
    void close();

    /** Whether the closing animation is over and the window can go. */
    boolean closed();
}
