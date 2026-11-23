package ru.method.linkenvisuals.utils.render.fonts;

import ru.method.linkenvisuals.api.render.msdf.MsdfFont;
import lombok.experimental.UtilityClass;

@UtilityClass
public class Fonts {
    public Font BOLD, MEDIUM, REGULAR, SEMIBOLD, MEDIA_PLAYER, ICONSNEW, ICONS2, ICONSLINK, ROUNDBOLD, FORT, MODICONS, ICONSFA;
    // Шрифты редизайна главного меню (Linken Menu 1b): Unbounded / Golos Text / IBM Plex Mono (кириллица).
    public Font UNBOUNDED, UNBOUNDED_L, GOLOS, GOLOS_SEMI, PLEXMONO;

    static {
        UNBOUNDED = new Font(MsdfFont.builder().atlas("unbounded").data("unbounded").build());
        UNBOUNDED_L = new Font(MsdfFont.builder().atlas("unbounded_light").data("unbounded_light").build());
        GOLOS = new Font(MsdfFont.builder().atlas("golos").data("golos").build());
        GOLOS_SEMI = new Font(MsdfFont.builder().atlas("golos_semi").data("golos_semi").build());
        PLEXMONO = new Font(MsdfFont.builder().atlas("plexmono").data("plexmono").build());
        BOLD = new Font(MsdfFont.builder().atlas("sf_bold").data("sf_bold").build());
        MEDIUM = new Font(MsdfFont.builder().atlas("sf_medium").data("sf_medium").build());
        REGULAR = new Font(MsdfFont.builder().atlas("sf_regular").data("sf_regular").build());
        SEMIBOLD = new Font(MsdfFont.builder().atlas("sf_semibold").data("sf_semibold").build());
        ROUNDBOLD = new Font(MsdfFont.builder().atlas("round").data("round").build());
        MEDIA_PLAYER = new Font(MsdfFont.builder().atlas("media_player").data("media_player").build());
        ICONSNEW = new Font(MsdfFont.builder().atlas("iconsnew").data("iconsnew").build());
        ICONS2 = new Font(MsdfFont.builder().atlas("icons2").data("icons2").build());
        ICONSLINK = new Font(MsdfFont.builder().atlas("iconslink").data("iconslink").build()); // «Друзья» (A) / «Метки» (B)
        FORT = new Font(MsdfFont.builder().atlas("fort").data("fort").build());
        // Иконки модулей ClickGUI: MTSDF-атлас из сгенерированных пиктограмм (build_atlas.py).
        MODICONS = new Font(MsdfFont.builder().atlas("modicons").data("modicons").build());
        // Единый UI-иконочный шрифт (FontAwesome Solid → mtsdf, 43 глифа) — им рисует ClickGuiIcons;
        // вектор из ломаных заменён глифами, чтобы убрать пиксельность и кривую центровку.
        ICONSFA = new Font(MsdfFont.builder().atlas("iconsfa").data("iconsfa").build());
    }
}
