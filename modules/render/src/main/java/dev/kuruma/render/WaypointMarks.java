package dev.kuruma.render;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.Palette;
import dev.kuruma.api.client.WaypointIcon;
import dev.kuruma.api.hud.GpsView;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import org.joml.Vector3f;

/**
 * The card and panel looks of named points (ADR-0163), drawn by every HUD layout in the design it
 * resolves to; the compass look stays with each layout's GPS renderer.
 *
 * <p>The card, in style 6's unit of two frame pixels (its native design, by {@code MarkerRenderHandler}):
 * a box 22 high and at least 64 wide, radius 6, falling from (17, 17, 23) to (13, 13, 17) at 230 of 255
 * inside a half-unit edge from (24, 24, 31) to (19, 19, 25) at 200; a tile 16 across, radius 5, three in
 * from its corner, falling from the point's colour to that colour 150 darker inside an edge 50 lighter
 * at 50 to 10 of 255, with the symbol of style 6's icon face (9) in white; the name (medium 6) and the
 * distance in words (medium 5) in (223, 223, 243) after the tile; the arrow turned to point down under
 * the middle of the box. Every place rounds to half a unit; the box is centred on the point, 1.5
 * blocks over it.
 *
 * <p>The panel, at style 7's HUD size (1.2) times 0.7 (its native design, by {@code WaypointManager}):
 * a blurred box 51 high, radius 14, with a curved pointer 16 wide and 6.5 high under it, in the panel
 * colour; a blurred tile 35 across, radius 10, 8 in, in the header colour with the symbol (16) in the
 * icon colour mixed 14 % to the title colour; the name (14) 8 after the tile, 8 above the middle, in the
 * title colour; under it 3.5 lower the cube glyph (9) and, 4 after it, the whole metres (12), both white
 * at 64 of 255. The panel is centred on the point.
 *
 * <p>In another design each look keeps its geometry and takes the design's surfaces, text, face and
 * accent; the source's own glyphs (the panel's plain pin and cube) and the card's arrow texture stay
 * with their designs, and the pointer is the design's surface narrowing to a point. The symbols the
 * player picks come from one set ({@link #glyph}) in every design, as they are the point's own.
 */
public final class WaypointMarks {

    private static final GuiTexture ARROW = GuiTexture.classpath("/assets/kuruma/textures/style6/arrow.png");
    /** Style 6 leaves points within 100 units past the screen's edges on. */
    private static final float CARD_MARGIN = 100;
    private static final float CARD_HEIGHT = 22;
    private static final float CARD_MIN_WIDTH = 64;
    private static final float CARD_RADIUS = 6;
    private static final float TILE = 16;
    private static final float TILE_RADIUS = 5;
    private static final float TILE_INSET = 3;
    private static final float TEXT_GAP = 2.5f;
    private static final float TEXT_END = 5;
    /** Style 6's face sizes are half the index it picks them by: 12, 10 and 18 there. */
    private static final float NAME = 6;
    private static final float DISTANCE = 5;
    private static final float GLYPH = 9;
    private static final float ARROW_WIDTH = 6.5f;
    private static final float ARROW_HEIGHT = 10.5f;
    /** Style 7's waypoint size: its HUD's 1.2 times its own default of 0.7. */
    private static final float PANEL_UNIT = 1.2f * 0.7f;
    private static final float PANEL_HEIGHT = 51;
    private static final float PANEL_TILE = 35;
    private static final float PANEL_INSET = 8;
    private static final float PANEL_RADIUS = 14;
    private static final float PANEL_TILE_RADIUS = 10;
    private static final float PANEL_ICON = 16;
    private static final float PANEL_NAME = 14;
    private static final float PANEL_GAP = 8;
    private static final float PANEL_END = 18;
    private static final float PANEL_NAME_RISE = 8;
    private static final float PANEL_DETAIL_ICON = 9;
    private static final float PANEL_DETAIL = 12;
    private static final float PANEL_DETAIL_GAP = 4;
    private static final float PANEL_DETAIL_DROP = 3.5f;
    private static final float POINTER_WIDTH = 16;
    private static final float POINTER_HEIGHT = 6.5f;
    private static final String PANEL_PIN = "g";
    private static final String PANEL_CUBE = "s";

    private final ClientTheme theme;
    private final SurfaceLook nativeLook;
    private final Style7Tones tones = new Style7Tones();
    private final Vector3f place = new Vector3f();

    /** @param nativeLook the design the layout draws in when the player keeps its own */
    public WaypointMarks(ClientTheme theme, SurfaceLook nativeLook) {
        this.theme = theme;
        this.nativeLook = nativeLook;
    }

    /** The glyph of style 6's icon face for a symbol: the one set every design shows a point's symbol in. */
    public static String glyph(WaypointIcon icon) {
        return switch (icon) {
            case HOME -> "";
            case REPAIR -> "";
            case FAST -> "";
            case SHIELD -> "";
            case DEATH -> "";
            case DIAMOND -> "";
            case LOCKED -> "";
            case MOUNTAIN -> "";
            case CALENDAR -> "";
        };
    }

    /** Draws the visible points in the card or panel look, farthest first; nothing in the compass look. */
    public void draw(GuiGraphics graphics, GpsView view, float opacity) {
        GpsView.WaypointLook look = view.waypointLook();
        var points = view.waypoints();
        if (look == GpsView.WaypointLook.STYLE4 || points.isEmpty()) {
            return;
        }
        SurfaceLook design = SurfaceLook.resolve(theme.hudDesign(), nativeLook);
        float scale = view.waypointScale();
        if (look == GpsView.WaypointLook.STYLE7) {
            tones.update(design, theme);
        }
        for (int i = 0; i < points.size(); i++) {
            GpsView.WaypointHint point = points.get(i);
            if (!view.placeWaypoint(point, place)) {
                continue;
            }
            float alpha = place.z * opacity;
            if (look == GpsView.WaypointLook.STYLE6) {
                card(graphics, design, point, place.x, place.y, scale, alpha);
            } else {
                panel(graphics, design, point, place.x, place.y, scale, alpha);
            }
        }
    }

    private static float half(float value) {
        return Math.round(value * 2.0f) / 2.0f;
    }

    private void card(GuiGraphics graphics, SurfaceLook design, GpsView.WaypointHint point, float x, float y,
                      float scale, float alpha) {
        var window = Minecraft.getInstance().getWindow();
        float unit = StyleUnits.guiPerUnit(theme.unitScale(), 2, window.getGuiScale()) * scale;
        float centreX = half(x / unit);
        float centreY = half(y / unit);
        float screenWidth = window.getGuiScaledWidth() / unit;
        float screenHeight = window.getGuiScaledHeight() / unit;
        if (centreX < -CARD_MARGIN || centreX > screenWidth + CARD_MARGIN
            || centreY < -CARD_MARGIN || centreY > screenHeight + CARD_MARGIN) {
            return;
        }
        boolean own = design == SurfaceLook.STYLE6;
        FontFamily face = design.font(FontFamily.INTER_MEDIUM);
        String name = point.name();
        String distance = point.distance();
        float textWidth = Math.max(Fonts.width(face, NAME, name), Fonts.width(face, DISTANCE, distance));
        float width = Math.max(CARD_MIN_WIDTH, TILE_INSET + TILE + TEXT_GAP + textWidth + TEXT_END);
        float left = half(centreX - width / 2);
        float top = half(centreY - CARD_HEIGHT / 2);
        Palette palette = design.paletteFor(theme);
        int text = own ? 0xFFDFDFF3 : palette.text();
        var pose = graphics.pose();
        pose.pushMatrix().scale(unit, unit);
        if (own) {
            int edgeTop = Argb.fade(0xC818181F, alpha);
            int edgeBottom = Argb.fade(0xC8131319, alpha);
            Draw.shape(graphics, left - 0.5f, top - 0.5f, width + 1, CARD_HEIGHT + 1, CARD_RADIUS, CARD_RADIUS,
                CARD_RADIUS, CARD_RADIUS, 0, 0, edgeTop, edgeTop, edgeBottom, edgeBottom);
            int fillTop = Argb.fade(0xE6111117, alpha);
            int fillBottom = Argb.fade(0xE60D0D11, alpha);
            Draw.shape(graphics, left, top, width, CARD_HEIGHT, CARD_RADIUS, CARD_RADIUS, CARD_RADIUS, CARD_RADIUS,
                0, 0, fillTop, fillTop, fillBottom, fillBottom);
            arrow(graphics, centreX, top + CARD_HEIGHT, Argb.fade(0xFF111117, alpha));
        } else {
            box(graphics, design, left, top, width, CARD_HEIGHT, CARD_RADIUS, ARROW_HEIGHT, ARROW_WIDTH, palette, alpha,
                unit);
        }
        float tileX = half(left + TILE_INSET);
        float tileY = half(top + TILE_INSET);
        tile(graphics, point, tileX, tileY, alpha);
        float textX = half(tileX + TILE + TEXT_GAP);
        float nameHeight = cellHeight(face, NAME);
        float distanceHeight = cellHeight(face, DISTANCE);
        float block = nameHeight - 7 + distanceHeight - 4;
        float nameY = half(top + (CARD_HEIGHT - block) / 2 + 1);
        float distanceY = half(nameY + nameHeight - 7);
        Draw.text(graphics, face, NAME, name, textX, nameY, Argb.fade(text, alpha));
        Draw.text(graphics, face, DISTANCE, distance, textX, distanceY, Argb.fade(text, alpha));
        pose.popMatrix();
    }

    /**
     * Style 6's text height as its card places text by: the glyph cell of its face rasterised at
     * twice the size, whole pixels, which it does not halve as it does the widths.
     */
    private static float cellHeight(FontFamily face, float size) {
        return (float) Math.ceil(Fonts.lineHeight(face, size * 2));
    }

    /** The card's tile: the point's colour falling 150 darker, a lighter edge, the symbol in white. */
    private static void tile(GuiGraphics graphics, GpsView.WaypointHint point, float x, float y, float alpha) {
        int color = point.arrowColor() | 0xFF000000;
        int light = shift(color, 50);
        int edgeTop = Argb.fade(50 << 24 | light & 0xFFFFFF, alpha);
        int edgeBottom = Argb.fade(10 << 24 | light & 0xFFFFFF, alpha);
        Draw.shape(graphics, x - 0.5f, y - 0.5f, TILE + 1, TILE + 1, TILE_RADIUS, TILE_RADIUS, TILE_RADIUS, TILE_RADIUS,
            0, 0, edgeTop, edgeTop, edgeBottom, edgeBottom);
        int top = Argb.fade(color, alpha);
        int bottom = Argb.fade(shift(color, -150), alpha);
        Draw.shape(graphics, x, y, TILE, TILE, TILE_RADIUS, TILE_RADIUS, TILE_RADIUS, TILE_RADIUS, 0, 0,
            top, top, bottom, bottom);
        if (point.icon() != null) {
            Draw.text(graphics, FontFamily.STYLE6_ICONS, GLYPH, glyph(point.icon()), x + TILE_INSET + 0.5f,
                y + TILE_INSET + 0.5f, Argb.fade(0xFFFFFFFF, alpha));
        }
    }

    /** Every colour channel moved by {@code amount}, held within 0 to 255; alpha kept. */
    private static int shift(int color, int amount) {
        int r = Math.clamp((color >> 16 & 0xFF) + amount, 0, 255);
        int g = Math.clamp((color >> 8 & 0xFF) + amount, 0, 255);
        int b = Math.clamp((color & 0xFF) + amount, 0, 255);
        return color & 0xFF000000 | r << 16 | g << 8 | b;
    }

    /** Style 6's arrow at half its size, turned a quarter clockwise to point down from {@code bottom}. */
    private static void arrow(GuiGraphics graphics, float centreX, float bottom, int color) {
        float pivotY = bottom + ARROW_WIDTH / 2;
        var pose = graphics.pose();
        pose.pushMatrix().translate(centreX, pivotY).rotate((float) (Math.PI / 2)).translate(-centreX, -pivotY);
        Draw.sprite(graphics, ARROW, centreX - ARROW_WIDTH / 2 - 0.5f, pivotY - ARROW_HEIGHT / 2, ARROW_WIDTH,
            ARROW_HEIGHT, color);
        pose.popMatrix();
    }

    private void panel(GuiGraphics graphics, SurfaceLook design, GpsView.WaypointHint point, float x, float y,
                       float scale, float alpha) {
        if (Float.isNaN(x) || Float.isNaN(y) || Float.isInfinite(x) || Float.isInfinite(y)) {
            return;
        }
        boolean own = design == SurfaceLook.STYLE7;
        float unit = PANEL_UNIT * scale;
        String name = point.name();
        String meters = point.meters();
        float nameSize = PANEL_NAME * unit;
        float detailSize = PANEL_DETAIL * unit;
        float detailIcon = PANEL_DETAIL_ICON * unit;
        float detailGap = PANEL_DETAIL_GAP * unit;
        FontFamily face = design.font(FontFamily.INTER_MEDIUM);
        float nameWidth = own ? Style7Look.width(Style7Font.MEDIUM, name, nameSize) : Fonts.width(face, nameSize, name);
        float detailWidth = own
            ? Style7Look.width(Style7Font.ICON2, PANEL_CUBE, detailIcon) + detailGap
                + Style7Look.width(Style7Font.MEDIUM, meters, detailSize)
            : Fonts.width(face, detailSize, meters);
        float inset = PANEL_INSET * unit;
        float tile = PANEL_TILE * unit;
        float height = PANEL_HEIGHT * unit;
        float width = inset + tile + PANEL_GAP * unit + Math.max(nameWidth, detailWidth) + PANEL_END * unit;
        float left = x - width * 0.5f;
        float top = y - height * 0.5f;
        float tileX = left + inset;
        float tileY = top + inset;
        float textX = tileX + tile + PANEL_GAP * unit;
        float iconSize = PANEL_ICON * unit;
        if (own) {
            int panelColor = Style7Tones.withAlpha(tones.panel, (tones.panel >>> 24) / 255.0f * alpha);
            Style7Look.hudPointer(graphics, left, top, width, height, PANEL_RADIUS * unit, POINTER_WIDTH * unit,
                POINTER_HEIGHT * unit, panelColor);
            int header = Style7Tones.withAlpha(tones.header, (tones.header >>> 24) / 255.0f * alpha);
            Style7Look.hudBlurred(graphics, tileX, tileY, tile, tile, PANEL_TILE_RADIUS * unit, header);
            int iconColor = Style7Tones.lerp(tones.icon, tones.title, 0.14f);
            iconColor = Style7Tones.withAlpha(iconColor, (iconColor >>> 24) / 255.0f * alpha);
            if (point.icon() == null) {
                float glyphX = tileX + (tile - Style7Look.width(Style7Font.ICON2, PANEL_PIN, iconSize)) * 0.5f - 1.3f * unit;
                float glyphY = tileY + (tile - Style7Font.ICON2.height(iconSize)) * 0.5f + 0.43f * unit;
                Style7Look.text(graphics, Style7Font.ICON2, PANEL_PIN, glyphX, glyphY, iconSize, iconColor);
            } else {
                symbol(graphics, point.icon(), tileX, tileY, tile, iconSize, iconColor);
            }
            float nameY = top + (height - Style7Font.MEDIUM.height(nameSize)) * 0.5f - PANEL_NAME_RISE * unit;
            int title = Style7Tones.withAlpha(tones.title, (tones.title >>> 24) / 255.0f * alpha);
            Style7Look.text(graphics, Style7Font.MEDIUM, name, textX, nameY, nameSize, title);
            float detailY = nameY + Style7Font.MEDIUM.height(nameSize) + PANEL_DETAIL_DROP * unit;
            int detail = Style7Tones.withAlpha(0x40FFFFFF, 64 / 255.0f * alpha);
            float cubeY = detailY + (Style7Font.MEDIUM.height(detailSize) - Style7Font.ICON2.height(detailIcon)) * 0.5f
                + 0.5f * unit;
            Style7Look.text(graphics, Style7Font.ICON2, PANEL_CUBE, textX, cubeY, detailIcon, detail);
            Style7Look.text(graphics, Style7Font.MEDIUM, meters,
                textX + Style7Look.width(Style7Font.ICON2, PANEL_CUBE, detailIcon) + detailGap, detailY - unit,
                detailSize, detail);
            return;
        }
        Palette palette = design.paletteFor(theme);
        box(graphics, design, left, top, width, height, PANEL_RADIUS * unit, POINTER_WIDTH * unit, POINTER_HEIGHT * unit,
            palette, alpha, 1);
        design.surface(graphics, tileX, tileY, tile, tile, PANEL_TILE_RADIUS * unit, PANEL_TILE_RADIUS * unit,
            PANEL_TILE_RADIUS * unit, PANEL_TILE_RADIUS * unit, Argb.fade(palette.guiRect2(), alpha));
        if (point.icon() != null) {
            symbol(graphics, point.icon(), tileX, tileY, tile, iconSize, Argb.fade(design.accent(theme) | 0xFF000000, alpha));
        }
        float nameY = top + (height - Fonts.lineHeight(face, nameSize)) * 0.5f - PANEL_NAME_RISE * unit;
        Draw.text(graphics, face, nameSize, name, textX, nameY, Argb.fade(palette.text(), alpha));
        float detailY = nameY + Fonts.lineHeight(face, nameSize) + PANEL_DETAIL_DROP * unit;
        Draw.text(graphics, face, detailSize, meters, textX, detailY - unit, Argb.fade(palette.description(), alpha));
    }

    /** A picked symbol centred in a tile. */
    private static void symbol(GuiGraphics graphics, WaypointIcon icon, float x, float y, float tile, float size,
                               int color) {
        String glyph = glyph(icon);
        float glyphX = x + (tile - Fonts.width(FontFamily.STYLE6_ICONS, size, glyph)) * 0.5f;
        float glyphY = y + (tile - Fonts.lineHeight(FontFamily.STYLE6_ICONS, size)) * 0.5f;
        Draw.text(graphics, FontFamily.STYLE6_ICONS, size, glyph, glyphX, glyphY, color);
    }

    /**
     * A box of a design with a pointer under the middle of its bottom edge. Style 7's design draws
     * both as one blurred shape; the others draw their panel over a square of its fill turned on its
     * corner and squeezed to {@code pointerHeight}, cut at the box's bottom edge, which leaves a
     * triangle {@code pointerWidth} across. {@code unit} is the pose's scale over GUI units.
     */
    private static void box(GuiGraphics graphics, SurfaceLook design, float left, float top, float width, float height,
                            float radius, float pointerWidth, float pointerHeight, Palette palette, float alpha,
                            float unit) {
        int fill = Argb.fade(palette.rect(), alpha);
        if (design == SurfaceLook.STYLE7) {
            Style7Look.hudPointer(graphics, left, top, width, height, radius, pointerWidth, pointerHeight, fill);
            return;
        }
        if (fill >>> 24 != 0) {
            var pose = graphics.pose();
            pose.pushMatrix().scale(1 / unit, 1 / unit);
            float centreX = (left + width / 2) * unit;
            float bottom = (top + height) * unit;
            float across = pointerWidth * unit;
            float down = pointerHeight * unit;
            graphics.enableScissor(Math.round(centreX - across), Math.round(bottom), Math.round(centreX + across),
                Math.round(bottom + down) + 1);
            float side = across / (float) Math.sqrt(2);
            pose.translate(centreX, bottom).scale(1, 2 * down / across).rotate((float) (Math.PI / 4));
            design.surface(graphics, -side / 2, -side / 2, side, side, 0, 0, 0, 0, fill);
            pose.popMatrix();
            graphics.disableScissor();
        }
        design.panel(graphics, left, top, width, height, radius, fill, Argb.fade(palette.outline(), alpha));
    }
}
