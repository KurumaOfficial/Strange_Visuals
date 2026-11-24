package dev.kuruma.gui.style1;

import dev.kuruma.api.client.ConfigProfiles;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.lwjgl.glfw.GLFW;

/**
 * The home page's config manager: the field searches the profiles; Enter loads the one named or
 * saves the current settings as a new one, Delete removes the one named. An entry loads on click;
 * its pencil renames it in place, its trash deletes it (never the last). The active profile is in
 * the accent colour with a dot.
 */
final class ProfilesCard extends HomeCard {

    private static final int NAME_LIMIT = 13;
    private static final float EDIT_SIZE = 12;

    private final ConfigProfiles profiles;
    private final java.util.Map<String, Motion> editHover = new java.util.HashMap<>();
    private final java.util.Map<String, Motion> deleteHover = new java.util.HashMap<>();
    private String renaming;
    private String renameText = "";
    private int renameCursor;
    private float renameOffset;

    ProfilesCard(ConfigProfiles profiles) {
        super(ProfilesCard::allowed);
        this.profiles = profiles;
    }

    /** Profile names take letters, digits, underscores and hyphens. */
    private static boolean allowed(int codePoint) {
        return Character.isLetterOrDigit(codePoint) || codePoint == '_' || codePoint == '-';
    }

    @Override
    List<String> entries() {
        String query = field.text.strip().toLowerCase(Locale.ROOT);
        List<String> shown = new ArrayList<>();
        for (String name : profiles.names()) {
            if (query.isEmpty() || name.toLowerCase(Locale.ROOT).contains(query)) {
                shown.add(name);
            }
        }
        return shown;
    }

    @Override
    String title(Ui ui) {
        return ui.lang.get("gui.style1.configs.title");
    }

    @Override
    String placeholder(Ui ui) {
        return ui.lang.get("gui.style1.configs.placeholder");
    }

    @Override
    String hint(Ui ui) {
        String typed = field.text.strip();
        return ui.lang.get(typed.isEmpty() ? "gui.style1.configs.hint_empty"
            : profiles.exists(typed) ? "gui.style1.configs.hint_exists" : "gui.style1.configs.hint_new");
    }

    @Override
    String[] empty(Ui ui) {
        boolean searching = !field.text.strip().isEmpty();
        return new String[] {
            ui.lang.get(searching ? "gui.style1.configs.no_match_title" : "gui.style1.configs.empty_title"),
            ui.lang.get(searching ? "gui.style1.configs.no_match_subtitle" : "gui.style1.configs.empty_subtitle")};
    }

    @Override
    float drawnListHeight() {
        // The reference keeps 5 units free under the drawn list, but not for clicks.
        return listHeight() - 5;
    }

    private float editX() {
        return x + width - PADDING - ICON * 2 - 8;
    }

    private float deleteX() {
        return x + width - PADDING - ICON - 4;
    }

    @Override
    void drawEntry(Ui ui, String entry, float entryY, boolean hovered, int alpha) {
        boolean active = entry.equals(profiles.active());
        int nameColor = faded(active ? ui.accent : Style1Colors.text(), alpha);
        if (entry.equals(renaming)) {
            drawRename(ui, x + PADDING + 5, entryY + 2, width - PADDING * 2 - 50);
        } else {
            String indicator = active ? ui.lang.get("gui.style1.configs.active") : "";
            String name = entry.length() > NAME_LIMIT ? entry.substring(0, NAME_LIMIT) + "..." : entry;
            ui.text(12, name + indicator, x + PADDING + 5, entryY + 6, nameColor);
        }
        if (active) {
            float dot = 4;
            ui.fill(x + width - PADDING - 44, entryY + ENTRY / 2 - dot / 2, dot, dot, dot / 2, faded(ui.accent, alpha));
        }
        float iconY = entryY + (ENTRY - ICON) / 2;
        int grey = Style1Colors.description();
        // Hovering eases an icon from grey to the accent; the trash stays dim while it cannot delete.
        Motion edit = editHover.computeIfAbsent(entry, key -> Motion.decelerate(150, 1));
        edit.direction(!ui.hovered(editX(), iconY, ICON, ICON));
        ui.sprite(EDIT, editX(), iconY, ICON, ICON, faded(Style1Colors.mix(ui.accent, grey, edit.value()), alpha));
        boolean canDelete = profiles.names().size() > 1;
        Motion delete = deleteHover.computeIfAbsent(entry, key -> Motion.decelerate(150, 1));
        delete.direction(!(ui.hovered(deleteX(), iconY, ICON, ICON) && canDelete));
        int disabled = Style1Colors.alpha(grey, 0.27f);
        int deleteColor = Style1Colors.mix(canDelete ? ui.accent : disabled, canDelete ? grey : disabled, delete.value());
        ui.sprite(TRASH, deleteX(), iconY, ICON, ICON, faded(deleteColor, alpha));
    }

    private void drawRename(Ui ui, float fieldX, float fieldY, float fieldWidth) {
        float caret = Ui.width(EDIT_SIZE, renameText.substring(0, renameCursor));
        float room = width - PADDING * 2 - 50 - 6;
        if (caret < renameOffset) {
            renameOffset = caret;
        } else if (caret - renameOffset > room) {
            renameOffset = caret - room;
        }
        ui.clip(fieldX + 2, fieldY, fieldWidth - 4, 10);
        ui.text(EDIT_SIZE, renameText, fieldX + 3 - renameOffset, fieldY + 4, 0xFFFFFFFF);
        if (System.currentTimeMillis() % 1000 < 500) {
            ui.fill(fieldX + 3 - renameOffset + caret, fieldY + 1, 0.5f, 8, 0, 0xFFFFFFFF);
        }
        ui.unclip();
    }

    @Override
    void clickEntry(String entry, float entryY, double mouseX, double mouseY) {
        if (onIcon(mouseX, mouseY, editX(), entryY, ICON)) {
            renaming = entry;
            renameText = entry;
            renameCursor = entry.length();
            renameOffset = 0;
            field.typing = false;
            return;
        }
        if (profiles.names().size() > 1 && onIcon(mouseX, mouseY, deleteX(), entryY, ICON)) {
            profiles.delete(entry);
            return;
        }
        if (mouseY >= entryY && mouseY <= entryY + ENTRY && mouseX < editX() - 5) {
            if (entry.equals(renaming)) {
                float relative = (float) mouseX - (x + PADDING + 5) - 3 + renameOffset;
                int index = 0;
                while (index < renameText.length() && Ui.width(EDIT_SIZE, renameText.substring(0, index + 1)) <= relative) {
                    index++;
                }
                renameCursor = index;
            } else if (!entry.equals(profiles.active())) {
                profiles.load(entry);
            }
        }
    }

    @Override
    boolean click(double mouseX, double mouseY, int button) {
        boolean taken = super.click(mouseX, mouseY, button);
        if (!taken && button == 0) {
            renaming = null;
        }
        return taken;
    }

    @Override
    boolean key(int key) {
        if (renaming != null) {
            switch (key) {
                case GLFW.GLFW_KEY_ESCAPE -> renaming = null;
                case GLFW.GLFW_KEY_ENTER, GLFW.GLFW_KEY_KP_ENTER -> {
                    String name = renameText.strip();
                    if (!name.isEmpty()) {
                        profiles.rename(renaming, name);
                    }
                    renaming = null;
                }
                case GLFW.GLFW_KEY_BACKSPACE -> {
                    if (renameCursor > 0) {
                        renameText = renameText.substring(0, renameCursor - 1) + renameText.substring(renameCursor);
                        renameCursor--;
                    }
                }
                case GLFW.GLFW_KEY_LEFT -> renameCursor = Math.max(0, renameCursor - 1);
                case GLFW.GLFW_KEY_RIGHT -> renameCursor = Math.min(renameText.length(), renameCursor + 1);
                default -> {
                    return false;
                }
            }
            return true;
        }
        if (field.typing && key == GLFW.GLFW_KEY_DELETE) {
            // The reference's hint promises Delete; here it removes the profile named in the field.
            String typed = field.text.strip();
            if (profiles.exists(typed) && profiles.delete(typed)) {
                field.clear();
            }
            return true;
        }
        return field.key(key, this::enter, null);
    }

    private void enter() {
        String name = field.text.strip();
        if (name.isEmpty()) {
            return;
        }
        if (profiles.exists(name)) {
            profiles.load(name);
        } else {
            profiles.create(name);
        }
        field.clear();
    }

    @Override
    boolean type(int codePoint) {
        if (renaming != null) {
            if (codePoint >= 32 && allowed(codePoint) && renameText.length() < ConfigProfiles.MAX_NAME) {
                String typed = Character.toString(codePoint);
                renameText = renameText.substring(0, renameCursor) + typed + renameText.substring(renameCursor);
                renameCursor += typed.length();
            }
            return true;
        }
        if (field.text.length() >= ConfigProfiles.MAX_NAME) {
            return field.typing;
        }
        return super.type(codePoint);
    }

    /** Whether a name is being typed into this card, the field or a rename. */
    boolean typing() {
        return field.typing || renaming != null;
    }

    void stopTyping() {
        field.typing = false;
        renaming = null;
    }
}
