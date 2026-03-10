# ПОЛНЫЙ СПИСОК ФАЙЛОВ ОРИГИНАЛА
## Holo_Visuals/padej/holo/

Всего файлов: **413 Java файлов**
Проверено: 2026-01-27 — список совпадает с *.java в `Holo_Visuals/padej/holo/`.

---

## 🧾 ПРАВИЛА ПРОВЕРКИ

1. Каждый файл читается полностью (100% строк).
2. Визуальное соответствие — строго $1{:}1$ (pixel‑perfect).
3. Поведение и дефолты должны совпадать.
4. Любые расхождения фиксируются в колонке «Что делает/заметки».

## ✅ СТАТУС И РАЗМЕТКА

**Колонки для заполнения:**
- **Проверено:** ✅ / ⚠️ / ❌
- **Что делает/заметки:** краткое описание назначения или найденных отличий.

**Уточнения для следующих чатов (важно):**
1. Идём строго по списку сверху вниз — ничего не пропускаем.
2. Каждый найденный разрыв фиксируем сразу: создаём/исправляем файл и сразу обновляем секцию «ПРОГРЕСС СВЕРКИ».
3. В заметках указывать:
   - что именно исправлено,
   - путь файла в рекоде,
   - если остаются отличия — почему (и пометка ⚠️).
4. Если добавлен/исправлен файл — обязательно обновить этот документ и (если нужно) счётчик вверху.
5. После изменений проверять на символ замены (U+FFFD) в коде/ресурсах.
5. Всегда использовать абсолютные даты (YYYY-MM-DD) при фиксации прогресса.

### 📌 Дополнительные правила, которые соблюдаю при сверке
1. Сверка 1:1 с оригиналом: поведение, дефолты, форматы данных.
2. Любое расхождение исправляется сразу в коде, затем фиксируется в прогрессе.
3. Изменения минимальные и локальные, без лишнего рефакторинга.
4. Публичные API не ломаются; совместимость сохраняется.
5. Улучшения допустимы только без изменения дефолтного поведения.


**Пример строки для заполнения:**

| Файл | Проверено | Что делает | | Файл в рекоде | Проверено | Что делает | |Улучшен ли код в рекоде и сохранены ли 100% функционала пиксель перфект|
|---|---|---|---|---|---|---|---|---|---|---|
| `api/system/logger/Logger.java` | ✅ | Логгер для вывода сообщений | | `api/system/logger/Logger.java` | ✅ | Логгер для вывода сообщений | | ✅ |

---

## 🧩 ПРОГРЕСС СВЕРКИ (обновляется)

---

## api/accessor/
- IEntity.java

## api/event/
- EventHandler.java
- EventManager.java

## api/event/events/
- Cancellable.java
- Event.java
- EventStoppable.java

## api/event/events/callables/
- EventCancellable.java

## api/event/types/
- Priority.java

## api/feature/draggable/
- AbstractDraggable.java
- Draggable.java
- DraggableRepository.java

## api/feature/module/
- IParticleModule.java
- ITargetRenderModule.java
- McTiersModule.java
- Module.java
- ModuleCategory.java
- ModuleDescription.java
- ModuleProvider.java
- ModuleRepository.java
- ModuleSwitcher.java

## api/feature/module/exception/
- ModuleException.java

## api/feature/module/setting/
- Setting.java
- SettingComponentAdder.java
- SettingRepository.java

## api/feature/module/setting/implement/
- BindSetting.java
- BooleanSetting.java
- ButtonSetting.java
- ColorSetting.java
- GroupSetting.java
- MultiColorSetting.java
- MultiSelectSetting.java
- SelectSetting.java
- TextSetting.java
- ValueSetting.java

## api/file/
- ClientFile.java
- DirectoryCreator.java
- FileController.java
- FileRepository.java

## api/file/exception/
- FileLoadException.java
- FileProcessingException.java
- FileSaveException.java

## api/file/impl/
- ConfigFile.java
- CurrentConfigFile.java
- CurrentLanguageFile.java
- FriendFile.java
- ModuleFile.java

## api/repository/box/
- BoxRepository.java

## api/repository/client/
- ClientUserRepository.java

## api/repository/config/
- Config.java
- ConfigManager.java
- ConfigUtils.java

## api/repository/friend/
- Friend.java
- FriendUtils.java

## api/style/
- StyleInfo.java
- StyleManager.java
- StyleMetadata.java
- StyleRepository.java
- StyleType.java

## api/style/gui/
- AbstractGuiStyle.java
- GuiContext.java
- GuiContextProvider.java
- GuiStyle.java

## api/style/gui/widget/
- AbstractWidget.java
- Widget.java
- WidgetFactory.java
- WidgetRenderer.java

## api/style/hud/
- AbstractHudStyle.java
- AbstractTypedHudRenderer.java
- HudElementRenderer.java
- HudElements.java
- HudStyle.java
- HudStyleHelper.java
- TypedHudElementRenderer.java

## api/style/hud/data/
- ArmorData.java
- HudElementData.java
- ModulesListData.java
- PotionsData.java
- TargetHudData.java
- WatermarkData.java

## api/style/theme/
- ThemeProvider.java

## api/style/user/
- UserDataProvider.java

## api/system/activity/
- ActivityData.java
- ActivityManager.java

## api/system/animation/
- Animation.java
- AnimationCalculation.java
- Direction.java

## api/system/animation/implement/
- DecelerateAnimation.java
- EaseInOutAnimation.java
- LinearAnimation.java

## api/system/discord/
- DiscordManager.java

## api/system/discord/callbacks/
- DisconnectedCallback.java
- ErroredCallback.java
- JoinGameCallback.java
- JoinRequestCallback.java
- ReadyCallback.java
- SpectateGameCallback.java

## api/system/discord/utils/
- DiscordEventHandlers.java
- DiscordRichPresence.java
- DiscordRPC.java
- DiscordUser.java
- RPCButton.java

## api/system/draw/
- DrawEngine.java
- DrawEngineImpl.java

## api/system/font/
- FontRenderer.java
- Fonts.java

## api/system/font/entry/
- DrawEntry.java

## api/system/font/glyph/
- Glyph.java
- GlyphMap.java

## api/system/localization/
- LocalizationManager.java

## api/system/logger/
- Logger.java

## api/system/logger/implement/
- ConsoleLogger.java
- MinecraftLogger.java

## api/system/shape/
- AbstractShape.java
- Shape.java
- ShapeProperties.java

## api/system/shape/implement/
- Arc.java
- Blur.java
- Image.java
- InvertedArc.java
- InvertedRectangle.java
- Rectangle.java

## api/system/sound/
- SoundManager.java

## base/
- QuickImports.java
- QuickImportsHelper.java
- QuickLogger.java

## base/trait/
- Producer.java
- ResizableMovable.java
- Setupable.java

## base/util/animation/
- Interpolation.java
- Interpolations.java
- ThreeStageAnimation.java

## base/util/color/
- ColorPalette.java
- ColorUtil.java
- CustomPalette.java
- DarkPalette.java
- LightPalette.java
- SoftDarkPalette.java
- SoftLightPalette.java

## base/util/compat/
- ModCompatibility.java

## base/util/entity/
- PlayerIntersectionUtil.java
- VisibleUtils.java

## base/util/item/
- ItemUtil.java

## base/util/logger/
- ConsoleColors.java
- LoggerUtil.java

## base/util/math/
- Counter.java
- MathUtil.java
- ProjectionUtil.java

## base/util/other/
- BufferUtil.java
- Instance.java
- Pool.java
- RoleCache.java
- ScrollHandler.java
- StopWatch.java
- StringUtil.java

## base/util/particle/
- AbstractParticle.java
- ParticleColorUtil.java
- ParticleUpdateExecutor.java

## base/util/render/
- BadgeRenderer.java
- ChinaHatBatchRenderer.java
- ChinaHatFeatureRenderer.java
- CrosshairRenderer.java
- EndCrystalRenderer.java
- HitBubblesRenderer.java
- HotBarStatusRenderer.java
- ItemOverlayRenderer.java
- JumpCircleRenderer.java
- PhysicsIconRenderer.java
- Render2DUtil.java
- Render3DUtil.java
- ScissorManager.java
- TargetHudRenderer.java
- TargetRenderer.java
- TrailRenderer.java

## base/util/render/shader/
- Shader.java
- ShaderHelper.java

## base/util/spatial/
- BlockCollisionGrid.java
- SpatialGrid2D.java
- SpatialGrid3D.java

## base/util/texture/
- TextureObfuscator.java

## base/util/world/
- LightingUtil.java
- ServerUtil.java

## core/
- Main.java

## core/client/
- ClientInfo.java
- ClientInfoProvider.java

## core/listener/
- Listener.java
- ListenerRepository.java

## core/listener/impl/
- EventListener.java

## core/server/
- ServerApi.java
- ServerConfigManager.java
- ServerLimitCfg.java
- SSLHelper.java

## implement/events/container/
- CloseScreenEvent.java
- SetScreenEvent.java

## implement/events/item/
- HandAnimationEvent.java
- HandOffsetEvent.java
- HandScaleEvent.java
- SwingDurationEvent.java

## implement/events/keyboard/
- HotBarScrollEvent.java
- KeyEvent.java
- MouseRotationEvent.java

## implement/events/packet/
- PacketEvent.java

## implement/events/player/
- EventAttack.java
- JumpEvent.java
- TickEvent.java

## implement/events/render/
- DrawEvent.java
- FogEvent.java
- LightmapUpdateEvent.java
- TextFactoryEvent.java
- WorldRenderEvent.java

## implement/features/draggables/
- Armor.java
- BossBars.java
- Consumable.java
- CoolDowns.java
- HotBar.java
- HotKeys.java
- Inventory.java
- ModulesList.java
- Notifications.java
- PlayerInfo.java
- Potions.java
- ScoreBoard.java
- TargetHud.java
- Watermark.java

## implement/features/draggables/particles/
- TargetHudParticle.java

## implement/features/draggables/playerinfo/
- BPSComponent.java
- PlayerInfoComponent.java
- TPSComponent.java
- XYZComponent.java

## implement/features/draggables/watermark/
- ClientIconComponent.java
- ClientNameComponent.java
- CPUComponent.java
- FPSComponent.java
- MemoryComponent.java
- PingComponent.java
- RoleComponent.java
- ServerIPComponent.java
- UserComponent.java
- WatermarkComponent.java

## implement/features/modules/client/
- FakePlayer.java
- FakePlayerEntity.java
- KeyBind.java
- Language.java
- StyleSwitcher.java
- Test.java
- Theme.java

## implement/features/modules/hud/
- Armor.java
- BossBars.java
- Consumable.java
- CoolDowns.java
- CrossHair.java
- HotBar.java
- HotKeys.java
- Icons.java
- Inventory.java
- ItemOverlay.java
- ModulesList.java
- NoFire.java
- Notifications.java
- PlayerInfo.java
- Potions.java
- ScoreBoard.java
- TabList.java
- TargetHud.java
- TotemPop.java
- Watermark.java

## implement/features/modules/mctiers/
- Balancer.java

## implement/features/modules/other/
- AspectRatio.java
- EndCrystal.java
- HandTweaks.java
- HitSounds.java
- KillEffect.java
- NameProtect.java
- Trinket.java

## implement/features/modules/particles/
- AmbientParticles.java
- HitBubbles.java
- HitParticles.java
- ParticleData.java
- TotemParticles.java

## implement/features/modules/particles/render/
- NetworkRenderer.java
- ParticleBatchRenderer.java
- ParticleRenderer.java

## implement/features/modules/particles/types/
- FireFlyParticle.java
- WorldParticle.java

## implement/features/modules/visuals/
- BlockHighLight.java
- ChinaHat.java
- FriendsTargetRender.java
- HandsShader.java
- Hitboxes.java
- JumpCircles.java
- TargetRender.java
- Trails.java

## implement/features/modules/world/
- Bright.java
- Fog.java
- Gps.java
- Light.java
- Time.java

## implement/files/
- MenuBindFile.java

## implement/menu/
- FriendsScreen.java
- MenuScreen.java

## implement/menu/components/
- AbstractComponent.java
- Component.java

## implement/menu/components/implement/category/
- CategoryComponent.java

## implement/menu/components/implement/module/
- ModuleComponent.java

## implement/menu/components/implement/other/
- ActivityCalendarComponent.java
- BackgroundComponent.java
- ButtonComponent.java
- CategoryContainerComponent.java
- CheckComponent.java
- ConfigManagerComponent.java
- FriendsListComponent.java
- HomeComponent.java
- ModuleDescriptionComponent.java
- SearchComponent.java
- SettingComponent.java
- UserComponent.java

## implement/menu/components/implement/settings/
- AbstractSettingComponent.java
- BindComponent.java
- CheckboxComponent.java
- ColorComponent.java
- GroupComponent.java
- MultiColorComponent.java
- ResetIconComponent.java
- SButtonComponent.java
- TextComponent.java
- ValueComponent.java

## implement/menu/components/implement/settings/multiselect/
- MultiSelectComponent.java
- MultiSelectedButton.java

## implement/menu/components/implement/settings/select/
- SelectComponent.java
- SelectedButton.java

## implement/menu/components/implement/window/
- AbstractWindow.java
- WindowManager.java

## implement/menu/components/implement/window/implement/
- AbstractBindWindow.java

## implement/menu/components/implement/window/implement/module/
- ModuleBindWindow.java

## implement/menu/components/implement/window/implement/settings/
- BindCheckboxWindow.java

## implement/menu/components/implement/window/implement/settings/color/
- ColorPresetButton.java
- ColorWindow.java

## implement/menu/components/implement/window/implement/settings/color/component/
- AlphaComponent.java
- ColorEditorComponent.java
- ColorPresetComponent.java
- HueComponent.java
- SaturationComponent.java

## implement/menu/components/implement/window/implement/settings/group/
- GroupWindow.java

## implement/styles/
- StyledMenuScreen.java

## implement/styles/gui/
- DefaultGuiStyle.java
- MinimalGuiStyle.java

## implement/styles/gui/minced/
- MincedCategory.java
- MincedColors.java
- MincedConstants.java
- MincedGuiStyle.java

## implement/styles/gui/minced/component/
- MincedAbstractComponent.java
- MincedBindComponent.java
- MincedBooleanComponent.java
- MincedButtonSettingComponent.java
- MincedColorSettingComponent.java
- MincedGroupComponent.java
- MincedModeComponent.java
- MincedMultiColorComponent.java
- MincedMultiSelectComponent.java
- MincedSliderComponent.java
- MincedTextSettingComponent.java
- MincedToggleComponent.java

## implement/styles/gui/minced/element/
- MincedCategoryElement.java
- MincedInfoElement.java
- MincedModuleElement.java
- MincedProfileContent.java
- MincedProfilePanel.java

## implement/styles/hud/
- DefaultHudStyle.java
- MinimalHudStyle.java

## implement/styles/hud/renderers/
- DefaultArmorRenderer.java
- DefaultModulesListRenderer.java
- DefaultPotionsRenderer.java
- DefaultTargetHudRenderer.java
- DefaultWatermarkRenderer.java

## implement/styles/hud/renderers/minimal/
- MinimalModulesListRenderer.java
- MinimalTargetHudRenderer.java
- MinimalWatermarkRenderer.java

## mixins/
- BackGroundRendererMixin.java
- BossBarHudMixin.java
- ChatScreenMixin.java
- ClientConnectionMixin.java
- ClientPlayerEntityMixin.java
- ClientPlayerInteractionManagerMixin.java
- ClientPlayNetworkHandlerMixin.java
- ClientWorldMixin.java
- ClientWorldPropertiesMixin.java
- DrawContextMixin.java
- EndCrystalEntityRendererMixin.java
- EntityMixin.java
- EntityRenderDispatcherMixin.java
- EntityRendererMixin.java
- GameRendererMixin.java
- HeldItemRendererMixin.java
- InGameHudMixin.java
- InGameOverlayRendererMixin.java
- KeyBindingMixin.java
- KeyboardMixin.java
- LightmapCoordinatesRetrieverMixin.java
- LightmapTextureManagerMixin.java
- LivingEntityMixin.java
- MinecraftClientMixin.java
- MouseMixin.java
- MultiplayerScreenMixin.java
- NativeImageMixin.java
- PlayerEntityRendererMixin.java
- PlayerListHudMixin.java
- ScoreboardMixin.java
- ScreenMixin.java
- SurvivalInventoryMixin.java
- TextVisitFactoryMixin.java
- WorldRendererMixin.java

## mixins/accessor/
- EndCrystalEntityModelAccessor.java
- PlayerListEntryAccessor.java

## tools/
- TextureCryptoTool.java

---

*Документ создан: 2025-01-25*
*Последнее обновление: 2026-01-28*
*Источник: Holo_Visuals/padej/holo/*

