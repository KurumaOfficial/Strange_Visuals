/**
 * The settings model: typed, validated, observable values owned by one feature.
 *
 * <p>A feature creates its settings through a {@link dev.kuruma.api.setting.Settings} scope, which
 * derives the localisation keys, enforces unique ids and remembers declaration order. The
 * {@link dev.kuruma.api.setting.Setting} hierarchy is sealed, so the config codec and every GUI style
 * handle the types with an exhaustive {@code switch}; adding a type is a compile-checked change.
 *
 * <p>Settings are confined to the client thread. Parameters and return values in this package are
 * never {@code null}.
 */
package dev.kuruma.api.setting;
