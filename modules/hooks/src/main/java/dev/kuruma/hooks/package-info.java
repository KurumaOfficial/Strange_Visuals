/**
 * The only module that touches vanilla classes.
 *
 * <p>Its mixins forward the client tick and raw input; they make no decisions and hold no state.
 * Everything they reach lives behind the contracts of {@code dev.kuruma.api.client}.
 */
package dev.kuruma.hooks;
