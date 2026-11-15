/**
 * GUI drawing for every Kuruma style: SDF boxes, TrueType text and class-path textures.
 *
 * <p>{@link dev.kuruma.render.Draw} is the whole drawing surface; {@link dev.kuruma.render.Fonts}
 * measures text. Elements go into vanilla's GUI render state, so they layer, clip and batch like
 * vanilla's own. The hooks module wires two vanilla events in: the frame reset
 * ({@link dev.kuruma.render.GuiFrame#reset()}) and shader lookup ({@link dev.kuruma.render.GuiShaders}).
 */
package dev.kuruma.render;
