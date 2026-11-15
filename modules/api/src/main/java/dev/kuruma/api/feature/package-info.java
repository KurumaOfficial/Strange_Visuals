/**
 * The feature model. A feature is one user-visible function of the client: it owns its settings and
 * reacts to being enabled, disabled and ticked. Features never reference each other; anything shared
 * goes through a service.
 *
 * <p>Features are confined to the client thread. Parameters and return values in this package are
 * never {@code null}.
 */
package dev.kuruma.api.feature;
