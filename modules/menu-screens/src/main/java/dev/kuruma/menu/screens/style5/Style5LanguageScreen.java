package dev.kuruma.menu.screens.style5;

import dev.kuruma.api.start.StartScreenContext;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.client.OptionInstance;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.resources.language.LanguageInfo;
import net.minecraft.client.resources.language.LanguageManager;
import net.minecraft.network.chat.CommonComponents;

/**
 * Style 5's language list (ADR-0275), in place of vanilla's: one row to a language, the chosen one with the
 * accent bar and a tick, a search field, and above the list the "force unicode font" switch. Done applies the
 * choice as vanilla does: the language manager, the option, and a reload of the resources.
 */
final class Style5LanguageScreen extends Style5ListScreen {

    private record Language(String code, String name) {
    }

    private final List<Language> languages = new ArrayList<>();
    private String chosen;

    Style5LanguageScreen(StartScreenContext context, Screen vanilla) {
        super(context, vanilla, "startscreen.style5.language");
        LanguageManager manager = minecraft.getLanguageManager();
        for (Map.Entry<String, LanguageInfo> entry : manager.getLanguages().entrySet()) {
            languages.add(new Language(entry.getKey(), entry.getValue().toComponent().getString()));
        }
        languages.sort((a, b) -> a.name.compareToIgnoreCase(b.name));
        chosen = manager.getSelected();
    }

    @Override
    protected boolean searchable() {
        return true;
    }

    @Override
    protected void build(List<Row> out, String text) {
        OptionInstance<Boolean> unicode = minecraft.options.forceUnicodeFont();
        out.add(Row.of(game("options.forceUnicodeFont"), CommonComponents.optionStatus(unicode.get()).getString(), false,
            () -> {
                unicode.set(!unicode.get());
                refresh();
            }));
        for (Language language : languages) {
            if (!text.isEmpty() && !language.name.toLowerCase(Locale.ROOT).contains(text)
                && !language.code.toLowerCase(Locale.ROOT).contains(text)) {
                continue;
            }
            out.add(Row.of(language.name, language.code, language.code.equals(chosen), () -> {
                chosen = language.code;
                refresh();
            }));
        }
    }

    @Override
    protected List<Action> actions() {
        return List.of(new Action(CommonComponents.GUI_CANCEL.getString(), this::onClose),
            new Action(CommonComponents.GUI_DONE.getString(), this::apply));
    }

    /** What vanilla's Done does: take the language if it changed, reload, and go back. */
    private void apply() {
        LanguageManager manager = minecraft.getLanguageManager();
        if (chosen != null && !chosen.equals(manager.getSelected())) {
            manager.setSelected(chosen);
            minecraft.options.languageCode = chosen;
            minecraft.reloadResourcePacks();
        }
        onClose();
    }
}
