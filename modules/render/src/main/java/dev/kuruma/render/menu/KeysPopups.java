package dev.kuruma.render.menu;

import dev.kuruma.api.client.CommandBinds;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.render.menu.KeysScreen.Binding;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.input.KeyEvent;
import org.lwjgl.glfw.GLFW;

/**
 * The windows of the key manager (style 6's overlays): a key's window, the quick bind, picking a
 * feature for a key and the confirmation of a reset. Each fades in over 0.18 s and out over 0.15 s
 * (out-quart) on style 6's card colour, radius 4, with its arrow at what opened it, and stays 4 off
 * the screen's edges.
 */
final class KeysPopups {

    private static final float PAD = 8;
    private static final float INNER = 112;
    private static final String ADD = "\uE075";

    private KeysPopups() {
    }

    /** One window: placed under its anchor (arrow up) or right of it (arrow left). */
    abstract static class Popup {
        final KeysScreen screen;
        final float anchorX;
        final float anchorY;
        final boolean up;
        private final DockAnim shown = new DockAnim(0);
        private boolean closing;
        float x;
        float y;
        float w;
        float h;

        Popup(KeysScreen screen, float anchorX, float anchorY, boolean up) {
            this.screen = screen;
            this.anchorX = anchorX;
            this.anchorY = anchorY;
            this.up = up;
            shown.to(1, 0.18, DockAnim.OUT_QUART);
        }

        abstract float width();

        abstract float height();

        /** The content over the window; the pointer is off the window when another lies over it. */
        abstract void content(double mx, double my, float alpha);

        boolean click(double mx, double my, int button) {
            return false;
        }

        boolean key(KeyEvent event) {
            return false;
        }

        boolean type(int codePoint) {
            return false;
        }

        /** Whether the window waits for the next key or mouse button. */
        boolean listening() {
            return false;
        }

        void capture(int code) {
        }

        final void draw(double mx, double my) {
            float alpha = shown.get();
            float width = width();
            float height = height();
            if (up) {
                x = anchorX - width / 2;
                y = anchorY + 4;
            } else {
                x = anchorX + 4;
                y = anchorY - height / 2;
            }
            x = Math.max(-screen.halfWidth() + 4, Math.min(x, screen.halfWidth() - width - 4));
            y = Math.max(-screen.halfHeight() + 4, Math.min(y, screen.halfHeight() - height - 4));
            w = width;
            h = height;
            int fill = KeysKit.at(screen.kit().key, alpha);
            screen.paint().rect(x, y, width, height, 4, fill);
            KeysKit.arrow(screen.paint(), x, y, width, height, up, fill);
            content(mx, my, alpha);
        }

        final boolean inside(double mx, double my) {
            return Row.inside(mx, my, x, y, w, h);
        }

        final void close() {
            if (!closing) {
                closing = true;
                shown.to(0, 0.15, DockAnim.OUT_QUART);
            }
        }

        final boolean closing() {
            return closing;
        }

        final boolean gone() {
            return closing && shown.done();
        }

        /** The title row: a glyph and a name, 16 high, from the window's top inset. */
        final void title(String glyph, int glyphColor, String text, float alpha) {
            FadingPaint paint = screen.paint();
            float top = y + 6;
            float size = KeysKit.NORMAL;
            KeysKit.glyph(paint, glyph, size, x + PAD, top + (16 - KeysKit.glyphHeight(size)) / 2,
                KeysKit.at(glyphColor, alpha));
            DockRows.middleMedium(paint, size, text, x + PAD + KeysKit.glyphWidth(glyph, size) + 4, top + 8,
                KeysKit.at(screen.kit().white, alpha));
        }

        /** The title row and the wrapped note under it: 18 and the note's height. */
        final float heading(String note) {
            return 18 + KeysKit.linesHeight(screen.paint(), KeysKit.SMALL,
                screen.wrap(KeysKit.SMALL, note, INNER, false).size(), 2);
        }

        final void note(String note, float alpha) {
            FadingPaint paint = screen.paint();
            KeysKit.lines(paint, KeysKit.SMALL, screen.wrap(KeysKit.SMALL, note, INNER, false), x + PAD,
                y + 6 + 16 + 2, 2, KeysKit.at(screen.kit().dim, alpha), false);
        }

        /** A 16-high button with a glyph and a label centred in it. */
        final void button(float bx, float by, float bw, String glyph, String label, int fill, int ink, float alpha) {
            FadingPaint paint = screen.paint();
            paint.rect(bx, by, bw, 16, 4, KeysKit.at(fill, alpha));
            float glyphWidth = glyph == null ? 0 : KeysKit.glyphWidth(glyph, KeysKit.NORMAL);
            float gap = glyph == null ? 0 : 2;
            float total = glyphWidth + gap + paint.measure(KeysKit.SMALL, label);
            float left = bx + (bw - total) / 2;
            if (glyph != null) {
                KeysKit.glyph(paint, glyph, KeysKit.NORMAL, left, by + 8 - KeysKit.glyphHeight(KeysKit.NORMAL) / 2,
                    KeysKit.at(ink, alpha));
            }
            DockRows.middleMedium(paint, KeysKit.SMALL, label, left + glyphWidth + gap, by + 8, KeysKit.at(ink, alpha));
        }
    }

    /** A hover fade of 0.15 s (out-quad) that also sets the hand cursor. */
    static final class Hover {
        private final DockAnim value = new DockAnim(0);
        private boolean over;

        float update(KeysScreen screen, boolean now) {
            if (now) {
                screen.point();
            }
            if (now != over) {
                over = now;
                value.to(now ? 1 : 0, 0.15, DockAnim.OUT_QUAD);
            }
            return value.get();
        }

        float get() {
            return value.get();
        }
    }

    /** A key's window: its name, and the feature on it with a cross, or a button to add one. */
    static final class KeyPopup extends Popup {
        private final int code;
        private final DockAnim bound = new DockAnim(0);
        private final Hover add = new Hover();
        private final Hover remove = new Hover();
        private Binding last;

        KeyPopup(KeysScreen screen, int code, float anchorX, float anchorY) {
            super(screen, anchorX, anchorY, true);
            this.code = code;
            bound.set(screen.boundTo(code) != null ? 1 : 0);
        }

        private Binding feature() {
            Binding now = screen.boundTo(code);
            if (now != null) {
                last = now;
            }
            return now != null ? now : last;
        }

        private float badgeWidth() {
            return screen.paint().measure(KeysKit.NORMAL, screen.keyName(code)) + 12;
        }

        private float head() {
            return badgeWidth() + 4 + screen.paint().measure(KeysKit.NORMAL, screen.text("keys.key"));
        }

        private float addWidth() {
            return 4 + KeysKit.glyphWidth(ADD, KeysKit.NORMAL) + 2 + screen.paint().measure(KeysKit.SMALL,
                screen.text("keys.add")) + 4;
        }

        @Override
        float width() {
            float empty = PAD + head() + PAD + 4 + addWidth() + PAD;
            Binding feature = feature();
            float names = feature == null ? 0 : Math.max(screen.paint().measure(KeysKit.NORMAL, screen.name(feature)),
                screen.paint().regularMeasure(KeysKit.SMALL, screen.category(feature)));
            float full = Math.clamp(Math.max(PAD + head() + PAD, 12 + names + 4 + 12 + 4 + PAD), 128, 192);
            return empty + (full - empty) * bound.get();
        }

        @Override
        float height() {
            float target = screen.boundTo(code) != null ? 1 : 0;
            if (Math.abs(bound.target() - target) > 0.001f) {
                bound.to(target, 0.2, DockAnim.OUT_QUART);
            }
            return 28 + bound.get() * 33.5f;
        }

        @Override
        void content(double mx, double my, float alpha) {
            FadingPaint paint = screen.paint();
            KeysKit.Tones kit = screen.kit();
            float on = bound.get();
            float middle = y + 14;
            float badgeWidth = badgeWidth();
            paint.rect(x + PAD, middle - 6, badgeWidth, 12, 4, KeysKit.at(DockTones.mix(kit.badge, kit.accent, on), alpha));
            KeysKit.centred(paint, KeysKit.NORMAL, screen.keyName(code), x + PAD + badgeWidth / 2, middle,
                KeysKit.at(kit.white, alpha), true);
            DockRows.middleMedium(paint, KeysKit.NORMAL, screen.text("keys.key"), x + PAD + badgeWidth + 4, middle,
                KeysKit.at(kit.white, alpha));
            if (on < 0.999f) {
                float fade = alpha * (1 - on);
                float bw = addWidth();
                float bx = x + w - PAD - bw;
                float hover = add.update(screen, Row.inside(mx, my, bx, middle - 8, bw, 16) && screen.boundTo(code) == null);
                paint.rect(bx, middle - 8, bw, 16, 4, KeysKit.at(DockTones.mix(kit.keyHover, kit.badge, hover), fade));
                int ink = KeysKit.at(DockTones.mix(kit.dim, kit.white, hover), fade);
                KeysKit.glyph(paint, ADD, KeysKit.NORMAL, bx + 4, middle - KeysKit.glyphHeight(KeysKit.NORMAL) / 2, ink);
                DockRows.middleMedium(paint, KeysKit.SMALL, screen.text("keys.add"),
                    bx + 4 + KeysKit.glyphWidth(ADD, KeysKit.NORMAL) + 2, middle, ink);
            }
            if (on > 0.001f) {
                float fade = alpha * on;
                float cardX = x + PAD;
                float cardY = y + 28;
                float cardWidth = w - 16;
                paint.rect(cardX, cardY, cardWidth, 25.5f, 4, KeysKit.at(kit.card, fade));
                Binding feature = feature();
                if (feature != null) {
                    float room = Math.max(0, cardWidth - 4 - 4 - 12 - 4);
                    String name = KeysKit.fit(paint, KeysKit.NORMAL, screen.name(feature), room, true);
                    String kind = KeysKit.fit(paint, KeysKit.SMALL, screen.category(feature), room, false);
                    float nameHeight = paint.lineHeight(KeysKit.NORMAL);
                    float top = cardY + (25.5f - (nameHeight + 1 + paint.lineHeight(KeysKit.SMALL))) / 2;
                    DockRows.labelMedium(paint, KeysKit.NORMAL, name, cardX + 4, top, KeysKit.at(kit.white, fade));
                    DockRows.label(paint, KeysKit.SMALL, kind, cardX + 4, top + nameHeight + 1, KeysKit.at(kit.dim, fade));
                }
                float crossX = cardX + cardWidth - 4 - 12;
                float crossY = cardY + 6.75f;
                float hover = remove.update(screen, Row.inside(mx, my, crossX, crossY, 12, 12)
                    && screen.boundTo(code) != null);
                paint.rect(crossX, crossY, 12, 12, 4, KeysKit.at(DockTones.mix(kit.red, kit.redDark, hover), fade));
                KeysKit.cross(paint, crossX + 6, crossY + 6, KeysKit.glyphHeight(KeysKit.NORMAL), KeysKit.at(kit.white, fade));
            }
        }

        @Override
        boolean click(double mx, double my, int button) {
            if (button != GLFW.GLFW_MOUSE_BUTTON_LEFT) {
                return false;
            }
            if (screen.boundTo(code) != null) {
                if (Row.inside(mx, my, x + PAD + w - 16 - 4 - 12, y + 28 + 6.75f, 12, 12)) {
                    screen.unbind(code);
                    return true;
                }
            } else {
                float bw = addWidth();
                if (Row.inside(mx, my, x + w - PAD - bw, y + 14 - 8, bw, 16)) {
                    screen.open(new AddPopup(screen, code, x + w / 2, y + h));
                    return true;
                }
            }
            return false;
        }
    }

    /** Waits for a key or a mouse button, then offers a feature for it. */
    static final class QuickBindPopup extends Popup {
        private final DockAnim captureGlow = new DockAnim(0);
        private boolean brightening = true;
        private boolean captured;
        private int code;

        QuickBindPopup(KeysScreen screen, float anchorX, float anchorY) {
            super(screen, anchorX, anchorY, false);
        }

        @Override
        float width() {
            return 128;
        }

        @Override
        float height() {
            return 6 + heading(screen.text("keys.quick.note")) + 6 + 19 + 6;
        }

        @Override
        boolean listening() {
            return !captured;
        }

        @Override
        void capture(int code) {
            // As style 6: the left and right buttons work the screen and are never captured.
            if (captured || code == GLFW.GLFW_MOUSE_BUTTON_LEFT || code == GLFW.GLFW_MOUSE_BUTTON_RIGHT) {
                return;
            }
            captured = true;
            this.code = code;
            if (screen.boundTo(code) != null) {
                screen.open(new KeyPopup(screen, code, x + w / 2, y + h));
            } else {
                screen.open(new AddPopup(screen, code, x + w / 2, y + h));
            }
        }

        @Override
        void content(double mx, double my, float alpha) {
            FadingPaint paint = screen.paint();
            KeysKit.Tones kit = screen.kit();
            title("\uE0B7", kit.dim, screen.text("keys.quick"), alpha);
            note(screen.text("keys.quick.note"), alpha);
            float fieldY = y + 6 + heading(screen.text("keys.quick.note")) + 6;
            if (captured && Row.inside(mx, my, x + PAD, fieldY, INNER, 19)) {
                screen.point();
            }
            paint.rect(x + PAD, fieldY, INNER, 19, 4, KeysKit.at(captured ? kit.accent : kit.card, alpha));
            int ink;
            String label;
            if (captured) {
                label = screen.text("keys.quick.button").formatted(screen.keyName(code));
                ink = kit.white;
            } else {
                label = screen.text("keys.quick.wait");
                if (captureGlow.done()) {
                    brightening = !brightening;
                    captureGlow.restart(brightening ? 1 : 0, 0.8, DockAnim.IN_OUT_QUAD);
                }
                ink = DockTones.mix(kit.badge, kit.dim, captureGlow.get());
            }
            KeysKit.centred(paint, KeysKit.NORMAL, label, x + PAD + 56, fieldY + 9.5f, KeysKit.at(ink, alpha), true);
        }

        @Override
        boolean click(double mx, double my, int button) {
            float fieldY = y + 6 + heading(screen.text("keys.quick.note")) + 6;
            if (button == GLFW.GLFW_MOUSE_BUTTON_LEFT && captured && Row.inside(mx, my, x + PAD, fieldY, INNER, 19)) {
                captured = false;
                return true;
            }
            return false;
        }
    }

    /** Picks a feature by name for a key: the name completes as it is typed. */
    static final class AddPopup extends Popup {
        private final int code;
        private final TextEdit edit = new TextEdit(CommandBinds::printable, CommandBinds.MAX_LENGTH);
        private final DockRows.EditMarks marks = new DockRows.EditMarks();
        private final DockAnim blink = new DockAnim(1);
        private final Hover addHover = new Hover();
        private final DockAnim ready = new DockAnim(0);
        private boolean blinkUp = true;
        private boolean readyShown;
        private String resolvedFor;
        private Feature resolved;

        AddPopup(KeysScreen screen, int code, float anchorX, float anchorY) {
            super(screen, anchorX, anchorY, true);
            this.code = code;
            edit.focus(true);
        }

        @Override
        float width() {
            return 128;
        }

        private float fieldY() {
            return y + 6 + heading(screen.text("keys.add.note")) + 6;
        }

        @Override
        float height() {
            return 6 + heading(screen.text("keys.add.note")) + 6 + 19 + 6 + 16 + 6;
        }

        /** As style 6: the feature named exactly, else the shortest one starting so, else the first containing it. */
        Feature resolve() {
            String typed = edit.text();
            if (typed.equals(resolvedFor)) {
                return resolved;
            }
            resolvedFor = typed;
            resolved = typed.stripLeading().startsWith("/") ? null : match(screen.features(), screen::name, typed);
            return resolved;
        }

        static Feature match(List<Feature> features, java.util.function.Function<Feature, String> names, String typed) {
            String wanted = squeeze(typed);
            if (wanted.isEmpty()) {
                return null;
            }
            Feature starting = null;
            Feature containing = null;
            for (Feature feature : features) {
                String name = names.apply(feature);
                String squeezed = squeeze(name);
                if (squeezed.equals(wanted)) {
                    return feature;
                }
                if (squeezed.startsWith(wanted)) {
                    if (starting == null || name.length() < names.apply(starting).length()) {
                        starting = feature;
                    }
                } else if (containing == null && squeezed.contains(wanted)) {
                    containing = feature;
                }
            }
            return starting != null ? starting : containing;
        }

        private static String squeeze(String value) {
            return value.toLowerCase(Locale.ROOT).replace(" ", "");
        }

        @Override
        void content(double mx, double my, float alpha) {
            FadingPaint paint = screen.paint();
            KeysKit.Tones kit = screen.kit();
            title("\uE051", kit.accent, screen.text("keys.add.title"), alpha);
            note(screen.text("keys.add.note"), alpha);
            float fieldX = x + PAD;
            float fieldY = fieldY();
            if (Row.inside(mx, my, fieldX, fieldY, INNER, 19)) {
                screen.point();
            }
            paint.rect(fieldX, fieldY, INNER, 19, 4, KeysKit.at(kit.keyHover, alpha));
            field(paint, kit, fieldX, fieldY, alpha);
            boolean can = canCommit();
            if (can != readyShown) {
                readyShown = can;
                ready.to(can ? 1 : 0, 0.15, DockAnim.OUT_QUAD);
            }
            float on = ready.get();
            float buttonY = fieldY + 19 + 6;
            float hover = addHover.update(screen, can && Row.inside(mx, my, fieldX, buttonY, INNER, 16));
            int fill = DockTones.mix(kit.key, DockTones.mix(kit.accent, kit.white, 0.12f * hover), on);
            int ink = DockTones.mix(kit.dim, kit.white, on);
            button(fieldX, buttonY, INNER, ADD, screen.text("keys.add"), fill, ink, alpha);
        }

        private void field(FadingPaint paint, KeysKit.Tones kit, float fieldX, float fieldY, float alpha) {
            float textX = fieldX + 6;
            float lineHeight = paint.lineHeight(KeysKit.SMALL);
            float top = fieldY + (19 - lineHeight) / 2;
            float room = Math.max(0, INNER - 12);
            String text = edit.text();
            if (!edit.typing() && text.isEmpty()) {
                DockRows.label(paint, KeysKit.SMALL, KeysKit.fit(paint, KeysKit.SMALL, screen.text("keys.add.placeholder"),
                    room, false), textX, top, DockTones.fade(kit.dim, alpha));
                return;
            }
            screen.clip(fieldX + 6, fieldY, room, 19);
            marks.update(paint, KeysKit.SMALL, edit, false);
            float shift = marks.shift(room);
            if (edit.hasSelection()) {
                paint.rect(textX - shift + marks.startX, top - 1, marks.endX - marks.startX, lineHeight + 2, 0,
                    KeysKit.at(kit.accent, alpha * 0.45f));
            }
            DockRows.label(paint, KeysKit.SMALL, text, textX - shift, top, DockTones.fade(kit.white, alpha));
            Feature match = resolve();
            if (match != null && edit.caret() == text.length()) {
                String name = screen.name(match);
                if (name.toLowerCase(Locale.ROOT).startsWith(text.toLowerCase(Locale.ROOT)) && name.length() > text.length()) {
                    DockRows.label(paint, KeysKit.SMALL, name.substring(text.length()),
                        textX - shift + paint.regularMeasure(KeysKit.SMALL, text), top, DockTones.fade(kit.dim, alpha));
                }
            }
            if (edit.typing() && !edit.hasSelection()) {
                if (blink.done()) {
                    blinkUp = !blinkUp;
                    blink.restart(blinkUp ? 1 : 0.15, 0.5, DockAnim.IN_OUT_QUAD);
                }
                float shown = blink.get();
                if (shown > 0.2f) {
                    paint.rect(textX - shift + marks.caretX + 0.5f, top, 0.5f, lineHeight, 0,
                        DockTones.fade(kit.white, alpha * shown));
                }
            }
            paint.graphics().disableScissor();
        }

        private boolean canCommit() {
            return resolve() != null || CommandBinds.valid(edit.text().strip());
        }

        private void commit() {
            Feature feature = resolve();
            if (feature != null) {
                screen.bind(code, feature);
            } else {
                screen.bindCommand(code, edit.text().strip());
            }
        }

        @Override
        boolean click(double mx, double my, int button) {
            if (button != GLFW.GLFW_MOUSE_BUTTON_LEFT) {
                return false;
            }
            float fieldY = fieldY();
            if (Row.inside(mx, my, x + PAD, fieldY, INNER, 19)) {
                marks.update(screen.paint(), KeysKit.SMALL, edit, false);
                edit.pressAt(marks.indexAt((float) mx - (x + PAD + 6) + marks.shift(INNER - 12)));
                return true;
            }
            if (Row.inside(mx, my, x + PAD, fieldY + 19 + 6, INNER, 16)) {
                commit();
                return true;
            }
            edit.focus(false);
            return false;
        }

        @Override
        boolean key(KeyEvent event) {
            if (!edit.typing()) {
                return false;
            }
            int key = event.key();
            if (key == GLFW.GLFW_KEY_ENTER || key == GLFW.GLFW_KEY_KP_ENTER) {
                if (canCommit()) {
                    commit();
                } else {
                    edit.focus(false);
                }
                return true;
            }
            if (key == GLFW.GLFW_KEY_TAB) {
                Feature match = resolve();
                if (match != null) {
                    edit.text(screen.name(match));
                }
                return true;
            }
            return edit.key(key, event.hasShiftDown(), event.hasControlDown(), DockRows.CLIPBOARD);
        }

        @Override
        boolean type(int codePoint) {
            return edit.typing() && edit.type(codePoint);
        }
    }

    /** Asks before every key is cleared. */
    static final class ResetPopup extends Popup {
        private final Hover confirm = new Hover();
        private final Hover cancel = new Hover();

        ResetPopup(KeysScreen screen, float anchorX, float anchorY) {
            super(screen, anchorX, anchorY, true);
        }

        @Override
        float width() {
            return 128;
        }

        @Override
        float height() {
            return 6 + heading(screen.text("keys.reset.note")) + 6 + 16 + 6;
        }

        private float confirmWidth() {
            return Math.min(screen.paint().measure(KeysKit.SMALL, screen.text("keys.reset.confirm")) + 51.5f, 82);
        }

        @Override
        void content(double mx, double my, float alpha) {
            FadingPaint paint = screen.paint();
            KeysKit.Tones kit = screen.kit();
            title("\uE0AA", kit.red, screen.text("keys.reset.title"), alpha);
            note(screen.text("keys.reset.note"), alpha);
            float rowY = y + 6 + heading(screen.text("keys.reset.note")) + 6;
            float first = confirmWidth();
            float left = x + PAD;
            float hover = confirm.update(screen, Row.inside(mx, my, left, rowY, first, 16));
            paint.rect(left, rowY, first, 16, 4, KeysKit.at(kit.red, (0.2f + 0.2f * hover) * alpha));
            KeysKit.centred(paint, KeysKit.SMALL, screen.text("keys.reset.confirm"), left + first / 2, rowY + 8,
                KeysKit.at(kit.red, alpha), true);
            float second = INNER - first - 6;
            float secondX = left + first + 6;
            float back = cancel.update(screen, Row.inside(mx, my, secondX, rowY, second, 16));
            paint.rect(secondX, rowY, second, 16, 4, KeysKit.at(DockTones.mix(kit.keyHover, kit.badge, back), alpha));
            KeysKit.centred(paint, KeysKit.SMALL, screen.text("keys.reset.cancel"), secondX + second / 2, rowY + 8,
                KeysKit.at(DockTones.mix(kit.dim, kit.white, back), alpha), true);
        }

        @Override
        boolean click(double mx, double my, int button) {
            if (button != GLFW.GLFW_MOUSE_BUTTON_LEFT) {
                return false;
            }
            float rowY = y + 6 + heading(screen.text("keys.reset.note")) + 6;
            float first = confirmWidth();
            if (Row.inside(mx, my, x + PAD, rowY, first, 16)) {
                screen.resetAll();
                return true;
            }
            if (Row.inside(mx, my, x + PAD + first + 6, rowY, INNER - first - 6, 16)) {
                close();
                return true;
            }
            return false;
        }
    }
}
