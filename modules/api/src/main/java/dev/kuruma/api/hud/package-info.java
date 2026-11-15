/**
 * The HUD contract between the three owners of an element.
 *
 * <ul>
 *   <li>A feature owns the data: it keeps a {@link dev.kuruma.api.hud.HudView} up to date on the tick
 *       and shows it through {@link dev.kuruma.api.hud.Hud}. It never draws.</li>
 *   <li>A {@link dev.kuruma.api.hud.HudStyle} owns the look: a {@link dev.kuruma.api.hud.HudRenderer}
 *       per element type it supports measures and draws the view.</li>
 *   <li>The core owns the placement: position, dragging, snapping, persistence and the appear
 *       animation.</li>
 * </ul>
 *
 * <p>An element type the active style does not support is not shown and is reported once; a feature
 * never draws in a style's place (Docs/009 §4).
 */
package dev.kuruma.api.hud;
