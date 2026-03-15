pluginManagement {
    repositories {
        gradlePluginPortal()
        maven("https://maven.fabricmc.net/")
        mavenCentral()
    }
    plugins {
        id("fabric-loom") version "1.10.2"
    }
}

rootProject.name = "holo-visuals-recode"

// ═══════════════════════════════════════════════════════════════════════════════
// МОДУЛИ РЕКОДА
// ═══════════════════════════════════════════════════════════════════════════════

// API — публичные контракты, DTO и default-реализации feature settings
// для zero-dependency feature DSL
include("holo_api")
project(":holo_api").projectDir = file("src/modules/holo_api")

// Rendering — конкретные рендер-утилиты (ShapeRenderer, FontRenderer, Fonts,
// ScissorStack, StringUtil), вынесенные из holo_api
include("holo_rendering")
project(":holo_rendering").projectDir = file("src/modules/holo_rendering")

// Core — точка входа, FeatureManager, ServiceRegistry, Diagnostics
include("holo_core")
project(":holo_core").projectDir = file("src/modules/holo_core")

// Hooks — Mixins, единственное место для инъекций в игру
include("holo_hooks")
project(":holo_hooks").projectDir = file("src/modules/holo_hooks")

// Dev GUI — простой UI для разработчиков
include("holo_dev_gui")
project(":holo_dev_gui").projectDir = file("src/modules/holo_dev_gui")

// Main Menu — красивое главное меню (позже)
include("holo_mainmenu")
project(":holo_mainmenu").projectDir = file("src/modules/holo_mainmenu")

// Features — наборы фич
include("holo_features_part_1")
project(":holo_features_part_1").projectDir = file("src/modules/holo_features_part_1")

include("holo_features_part_2")
project(":holo_features_part_2").projectDir = file("src/modules/holo_features_part_2")

// [WIP] Третий пакет фич — scaffold, в разработке
include("holo_features_part_3")
project(":holo_features_part_3").projectDir = file("src/modules/holo_features_part_3")

// Четвёртый пакет фич
include("holo_features_part_4")
project(":holo_features_part_4").projectDir = file("src/modules/holo_features_part_4")

// GUI Themes
include("holo_gui_theme_1")
project(":holo_gui_theme_1").projectDir = file("src/modules/holo_gui_theme_1")

// [WIP] GUI темы 2 и 3 — scaffold, в разработке
include("holo_gui_theme_2")
project(":holo_gui_theme_2").projectDir = file("src/modules/holo_gui_theme_2")

include("holo_gui_theme_3")
project(":holo_gui_theme_3").projectDir = file("src/modules/holo_gui_theme_3")

// HUD Themes
include("holo_hud_theme_1")
project(":holo_hud_theme_1").projectDir = file("src/modules/holo_hud_theme_1")

// [WIP] HUD темы 2 и 3 — scaffold, в разработке
include("holo_hud_theme_2")
project(":holo_hud_theme_2").projectDir = file("src/modules/holo_hud_theme_2")

include("holo_hud_theme_3")
project(":holo_hud_theme_3").projectDir = file("src/modules/holo_hud_theme_3")
