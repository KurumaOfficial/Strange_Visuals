package dev.kuruma.gradle

import org.gradle.api.GradleException
import org.gradle.api.Project

/** `-Pkuruma_styles=style6`: the GUI and HUD lists in one (ADR-0365). */
const val STYLES_PROPERTY = "kuruma_styles"

/**
 * The style selection of this build's Gradle properties (`kuruma_gui_styles`, `kuruma_hud_styles`,
 * `kuruma_start_styles`, `kuruma_styles`; `gradle.properties` and `-P`). A mistake stops the build with
 * the list of known ids, so a typo never builds a mod that offers more or fewer styles than asked.
 */
fun Project.kurumaStyleSelection(): StyleSelection {
    val catalog = ModuleCatalog.load(rootProject.file(FabricModulePlugin.CATALOG_FILE))
    fun property(name: String) = providers.gradleProperty(name).orNull
    return try {
        StyleSelection.fromProperties(
            property(StyleSurface.GUI.gradleProperty), property(StyleSurface.HUD.gradleProperty),
            property(StyleSurface.START.gradleProperty), property(STYLES_PROPERTY), catalog,
        )
    } catch (e: IllegalArgumentException) {
        throw GradleException(e.message ?: "invalid style selection", e)
    }
}
