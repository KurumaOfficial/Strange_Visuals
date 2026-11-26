package dev.kuruma.render.menu;

import dev.kuruma.api.client.ConfigProfiles;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.lwjgl.glfw.GLFW;

/**
 * The configs page: the field filters the list; Enter (or the plus) loads the config named or saves
 * the current settings as a new one, Delete removes the one named. A card loads its config on a
 * click, a right click renames it in place (Enter keeps the new name, Escape drops it), its cross
 * deletes it - never the last one. The active config wears the green badge.
 */
public final class ProfilesPage extends NamesPage {

    private static final String MENU = "menu";

    private final ConfigProfiles profiles;
    private final Field rename = new Field(ProfilesPage::allowed, ConfigProfiles.MAX_NAME);
    private String renaming;

    public ProfilesPage(MenuWidgetHost screen, ConfigProfiles profiles) {
        super(screen, new Field(ProfilesPage::allowed, ConfigProfiles.MAX_NAME));
        this.profiles = profiles;
    }

    /** Config names take letters, digits, underscores and hyphens. */
    private static boolean allowed(int codePoint) {
        return Character.isLetterOrDigit(codePoint) || codePoint == '_' || codePoint == '-';
    }

    @Override
    String icon() {
        return MENU;
    }

    @Override
    String placeholder() {
        return screen.widgetText("configs.placeholder");
    }

    @Override
    public String hint() {
        String typed = field.text.strip();
        return screen.widgetText(typed.isEmpty() ? "configs.hint"
            : profiles.exists(typed) ? "configs.hint_exists" : "configs.hint_new");
    }

    @Override
    List<String> entries(String filter) {
        String query = filter.strip().toLowerCase(Locale.ROOT);
        List<String> shown = new ArrayList<>();
        for (String name : profiles.names()) {
            if (query.isEmpty() || name.toLowerCase(Locale.ROOT).contains(query)) {
                shown.add(name);
            }
        }
        return shown;
    }

    boolean existingTypedName() {
        return profiles.exists(field.text.strip());
    }

    @Override
    boolean canSubmit() {
        return profiles.valid(field.text.strip());
    }

    @Override
    String badge(String entry) {
        return entry.equals(profiles.active()) ? screen.widgetText("configs.active") : null;
    }

    @Override
    boolean good(String entry) {
        return true;
    }

    @Override
    boolean removable(String entry) {
        return profiles.names().size() > 1;
    }

    @Override
    void remove(String entry) {
        profiles.delete(entry);
    }

    @Override
    void enter() {
        String name = field.text.strip();
        if (name.isEmpty()) {
            return;
        }
        boolean applied = profiles.exists(name) ? profiles.load(name) : profiles.create(name);
        if (applied) {
            field.clear();
        }
    }

    @Override
    void select(String entry) {
        if (entry.equals(renaming)) {
            // A click in the name being edited keeps editing.
            return;
        }
        cancelRename();
        if (!entry.equals(profiles.active())) {
            profiles.load(entry);
        }
    }

    @Override
    void secondary(String entry) {
        renaming = entry;
        rename.text = entry;
        rename.typing = true;
        field.typing = false;
    }

    @Override
    Field editing(String entry) {
        return entry.equals(renaming) ? rename : null;
    }

    @Override
    Field focusedField() {
        return renaming == null ? field : rename;
    }

    @Override
    String emptyText() {
        return screen.widgetText("no_match");
    }

    @Override
    public boolean click(double mouseX, double mouseY, float x, float top, int button) {
        boolean taken = super.click(mouseX, mouseY, x, top, button);
        if (!taken || field.typing) {
            cancelRename();
        }
        return taken;
    }

    private void cancelRename() {
        renaming = null;
        rename.typing = false;
    }

    @Override
    public boolean key(int key) {
        if (renaming != null) {
            if (key == GLFW.GLFW_KEY_ESCAPE) {
                cancelRename();
                return true;
            }
            return rename.key(key, this::commitRename, null);
        }
        if (field.typing && key == GLFW.GLFW_KEY_DELETE) {
            String typed = field.text.strip();
            if (profiles.exists(typed) && profiles.delete(typed)) {
                field.clear();
            }
            return true;
        }
        return super.key(key);
    }

    private void commitRename() {
        String name = rename.text.strip();
        if (!name.isEmpty() && !name.equals(renaming)) {
            profiles.rename(renaming, name);
        }
        cancelRename();
    }

    @Override
    public boolean type(int codePoint) {
        if (renaming != null) {
            return rename.type(codePoint);
        }
        return super.type(codePoint);
    }

    @Override
    public boolean typing() {
        return field.typing || renaming != null;
    }

    @Override
    public void stopTyping() {
        super.stopTyping();
        cancelRename();
    }
}
