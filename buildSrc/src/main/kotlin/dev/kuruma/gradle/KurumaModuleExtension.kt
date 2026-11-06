package dev.kuruma.gradle

import org.gradle.api.provider.Property

/**
 * Per-module metadata used to expand {@code fabric.mod.json} templates.
 */
abstract class KurumaModuleExtension {
    abstract val id: Property<String>
    abstract val displayName: Property<String>
    abstract val description: Property<String>
}
