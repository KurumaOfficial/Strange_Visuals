/**
 * HitSounds Feature — кастомные звуки удара и управление vanilla-громкостью.
 *
 * <p>Реализует <b>1:1</b> функционал оригинального модуля {@code HitSounds} (OTHER).</p>
 *
 * <h2>Настройки (8 шт., 2 группы):</h2>
 * <h3>Группа «Custom Sound» (5 настроек):</h3>
 * <ul>
 *   <li>{@code enable_custom_sound} — BooleanSetting, default=false</li>
 *   <li>{@code sound_type} — SelectSetting&lt;String&gt; (16 вариантов), default="Hit",
 *       visible: enable_custom_sound</li>
 *   <li>{@code volume} — FloatSetting, default=1.0, range[0.1, 2.0],
 *       visible: enable_custom_sound</li>
 *   <li>{@code pitch} — FloatSetting, default=1.0, range[0.5, 2.0],
 *       visible: enable_custom_sound</li>
 *   <li>{@code only_crits} — BooleanSetting, default=false,
 *       visible: enable_custom_sound</li>
 * </ul>
 * <h3>Группа «Vanilla Sounds» (3 настройки):</h3>
 * <ul>
 *   <li>{@code sweep_volume} — FloatSetting, default=1.0, range[0.0, 2.0]</li>
 *   <li>{@code crit_volume} — FloatSetting, default=1.0, range[0.0, 2.0]</li>
 *   <li>{@code knockback_volume} — FloatSetting, default=1.0, range[0.0, 2.0]</li>
 * </ul>
 *
 * <h2>Логика (1:1 с оригиналом):</h2>
 * <pre>
 *   // PRE-фаза (event.isPre() == true):
 *   if (player.getAttackCooldownProgress(0.5F) > 0.9F)
 *       wasLastAttackCrit = isCrit();
 *
 *   // POST-фаза (event.isPre() == false):
 *   if (enableCustomSound && target != null && (!onlyCrits || wasLastAttackCrit)):
 *       SoundEvent → по sound_type → playSound(volume, pitch)
 *
 *   // Vanilla-громкость: MixinClientWorld использует getSweep/Crit/KnockbackVolume()
 * </pre>
 *
 * <h2>Звуки (holo_core namespace):</h2>
 * <ul>
 *   <li>Hit → {@code holo_core:trinket_hit}</li>
 *   <li>8Bit → {@code holo_core:8bit}</li>
 *   <li>Glass → {@code holo_core:glass}</li>
 *   <li>Drum Bass → {@code holo_core:drum_bass}</li>
 *   <li>AimBooster → {@code holo_core:aimbooster_hit}</li>
 *   <li>Plastic → {@code holo_core:plastic_ball}</li>
 *   <li>Blip → {@code holo_core:blip}</li>
 *   <li>Pop → {@code holo_core:pop}</li>
 *   <li>Bell → {@code holo_core:bell}</li>
 *   <li>Bonk → {@code holo_core:bonk}</li>
 *   <li>Bubble → {@code holo_core:bubble}</li>
 *   <li>Get → {@code holo_core:get}</li>
 *   <li>Magic Pok → {@code holo_core:magic_pok}</li>
 *   <li>Off → {@code holo_core:off}</li>
 *   <li>On → {@code holo_core:on}</li>
 *   <li>Squish → {@code holo_core:squish}</li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.features.part1;

import Holo.Project.api.event.Subscription;
import Holo.Project.api.event.events.AttackEvent;
import Holo.Project.api.feature.Feature;
import Holo.Project.api.feature.FeatureCategory;
import Holo.Project.api.feature.context.FeatureContext;
import Holo.Project.api.feature.context.RenderContext;
import Holo.Project.api.feature.health.HealthStatus;
import Holo.Project.api.feature.setting.BooleanSetting;
import Holo.Project.api.feature.setting.FeatureSettings;
import Holo.Project.api.feature.setting.SelectSetting;
import Holo.Project.api.feature.setting.ValueSetting;
import Holo.Project.api.feature.setting.impl.AbstractFeatureSettings;
import Holo.Project.api.feature.setting.impl.BooleanSettingImpl;
import Holo.Project.api.feature.setting.impl.FloatSettingImpl;
import Holo.Project.api.feature.setting.impl.SelectSettingImpl;
import Holo.Project.api.feature.settings.HitSoundsSettings;
import Holo.Project.api.util.HoloLogger;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class HitSoundsFeature implements Feature, HitSoundsSettings {

    // ─── Sound namespace ──────────────────────────────────────────────────────────
    private static final String SOUND_NAMESPACE = "holo_core";

    /**
     * Соответствие: displayName (из SelectSetting) → path в holo_core namespace.
     * 1:1 с оригинальным switch(soundType) → SoundManager.TRINKET_*.
     */
    private static final Map<String, String> SOUND_PATHS = new HashMap<>();

    static {
        SOUND_PATHS.put("Hit",       "trinket_hit");
        SOUND_PATHS.put("8Bit",      "8bit");
        SOUND_PATHS.put("Glass",     "glass");
        SOUND_PATHS.put("Drum Bass", "drum_bass");
        SOUND_PATHS.put("AimBooster","aimbooster_hit");
        SOUND_PATHS.put("Plastic",   "plastic_ball");
        SOUND_PATHS.put("Blip",      "blip");
        SOUND_PATHS.put("Pop",       "pop");
        SOUND_PATHS.put("Bell",      "bell");
        SOUND_PATHS.put("Bonk",      "bonk");
        SOUND_PATHS.put("Bubble",    "bubble");
        SOUND_PATHS.put("Get",       "get");
        SOUND_PATHS.put("Magic Pok", "magic_pok");
        SOUND_PATHS.put("Off",       "off");
        SOUND_PATHS.put("On",        "on");
        SOUND_PATHS.put("Squish",    "squish");
    }

    // ─── State ────────────────────────────────────────────────────────────────────
    private final HitSoundsFeatureSettings settings = new HitSoundsFeatureSettings();

    /**
     * Кэшированные SoundEvent по displayName.
     * Заполняется в {@link #onRegister(FeatureContext)}.
     */
    private final Map<String, SoundEvent> soundCache = new HashMap<>();

    /**
     * Был ли последний удар критическим.
     *
     * <p>1:1: {@code HitSounds.wasLastAttackCrit}</p>
     */
    private boolean wasLastAttackCrit = false;

    /** Подписка на AttackEvent — хранится для отписки при onDisable (необязательно). */
    @Nullable
    private Subscription attackSubscription;

    // ═══════════════════════════════════════════════════════════════════════════════
    // FEATURE INTERFACE
    // ═══════════════════════════════════════════════════════════════════════════════

    @Override
    @NotNull
    public String id() {
        return "hit_sounds";
    }

    @Override
    @NotNull
    public String displayName() {
        return "HitSounds";
    }

    @Override
    @NotNull
    public String description() {
        return "Play custom sounds on hit and adjust vanilla attack sound volumes";
    }

    @Override
    @NotNull
    public FeatureCategory category() {
        return FeatureCategory.OTHER;
    }

    @Override
    @NotNull
    public FeatureSettings settings() {
        return settings;
    }

    @Override
    public void onRegister(@NotNull FeatureContext ctx) {
        // Регистрируем себя как HitSoundsSettings для MixinClientWorld
        ctx.services().register(HitSoundsSettings.class, this);

        // Регистрируем 16 звуков атаки в Minecraft SoundEvent registry
        registerHitSounds();

        // Подписываемся на AttackEvent через EventBus
        attackSubscription = ctx.eventBus().subscribe(AttackEvent.class, this::onAttack);

        HoloLogger.debug("[HitSoundsFeature] Registered ({} sounds cached)", soundCache.size());
    }

    @Override
    public void onEnable(@NotNull FeatureContext ctx) {
        // Логика в EventBus-обработчике, mixin всегда активен
    }

    @Override
    public void onDisable(@NotNull FeatureContext ctx) {
        wasLastAttackCrit = false;
    }

    @Override
    public void onTick(@NotNull FeatureContext ctx) {
        // HitSounds не требует tick
    }

    @Override
    public void onRender(@NotNull RenderContext ctx) {
        // HitSounds не рисует HUD
    }

    @Override
    @NotNull
    public HealthStatus healthCheck() {
        return HealthStatus.ok();
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // HIT SOUNDS SETTINGS INTERFACE (для MixinClientWorld)
    // ═══════════════════════════════════════════════════════════════════════════════

    @Override
    public boolean isEnabled() {
        return settings.enabled().isEnabled();
    }

    /**
     * {@inheritDoc}
     * <p>1:1: {@code HitSounds.getSweepVolume().getValue()}</p>
     */
    @Override
    public float getSweepVolume() {
        return settings.sweepVolume().value();
    }

    /**
     * {@inheritDoc}
     * <p>1:1: {@code HitSounds.getCritVolume().getValue()}</p>
     */
    @Override
    public float getCritVolume() {
        return settings.critVolume().value();
    }

    /**
     * {@inheritDoc}
     * <p>1:1: {@code HitSounds.getKnockbackVolume().getValue()}</p>
     */
    @Override
    public float getKnockbackVolume() {
        return settings.knockbackVolume().value();
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // ATTACK EVENT HANDLER (1:1 с оригиналом onAttack)
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Обрабатывает AtackEvent.
     *
     * <h3>PRE-фаза:</h3>
     * <pre>
     *   if (cooldownProgress > 0.9F)
     *       wasLastAttackCrit = isCrit();
     * </pre>
     *
     * <h3>POST-фаза:</h3>
     * <pre>
     *   if (enableCustomSound && target != null && (!onlyCrits || wasLastAttackCrit)):
     *       playHitSound(soundType, volume, pitch);
     * </pre>
     */
    private void onAttack(@NotNull AttackEvent event) {
        if (!isEnabled()) return;

        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || client.world == null) return;

        if (event.isPre()) {
            // PRE: запоминаем, был ли это крит
            // 1:1: if (mc().player.getAttackCooldownProgress(0.5F) > 0.9F)
            if (client.player.getAttackCooldownProgress(0.5F) > 0.9F) {
                wasLastAttackCrit = isCrit(client.player);
            }
        } else {
            // POST: воспроизводим кастомный звук если нужно
            if (!settings.enableCustomSound().isEnabled()) return;
            if (event.getTarget() == null) return;
            if (settings.onlyCrits().isEnabled() && !wasLastAttackCrit) return;

            // 1:1: switch(soundType) → playSound(sound, volume, pitch)
            String selected = settings.soundType().value();
            playHitSound(client, selected,
                settings.volume().value(),
                settings.pitch().value());
        }
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // CRIT CHECK (1:1 с оригиналом isCrit())
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Проверяет, является ли текущий удар критическим.
     *
     * <p>1:1 с оригинальным {@code HitSounds.isCrit()}:</p>
     * <pre>
     *   cooldownProgress(0.5F) > 0.9F
     *   && fallDistance > 0.0F
     *   && !onGround
     *   && !isClimbing
     *   && !touchingWater
     *   && !blindness
     *   && !hasVehicle
     *   && !isSprinting
     * </pre>
     */
    private boolean isCrit(@NotNull ClientPlayerEntity player) {
        // 1:1: bl = getAttackCooldownProgress(0.5F) > 0.9F (уже проверено в onAttack,
        // но здесь для точного соответствия оригиналу дублируем)
        boolean cooldownOk = player.getAttackCooldownProgress(0.5F) > 0.9F;
        return cooldownOk
            && player.fallDistance > 0.0F
            && !player.isOnGround()
            && !player.isClimbing()
            && !player.isTouchingWater()
            && !player.hasStatusEffect(StatusEffects.BLINDNESS)
            && !player.hasVehicle()
            && !player.isSprinting();
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // SOUND REGISTRATION & PLAYBACK
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Регистрирует все 16 звуков атаки в MC SoundEvent registry.
     *
     * <p>Звуки объявлены в {@code holo_core/sounds.json}.
     * Аналог оригинального {@code SoundManager.TRINKET_*} — статические SoundEvent поля.</p>
     *
     * <p>Безопасно вызывать из {@code onRegister()} — реестр ещё не заморожен.</p>
     */
    private void registerHitSounds() {
        for (Map.Entry<String, String> entry : SOUND_PATHS.entrySet()) {
            String displayName = entry.getKey();
            String path = entry.getValue();
            Identifier id = Identifier.of(SOUND_NAMESPACE, path);

            SoundEvent event;
            if (Registries.SOUND_EVENT.containsId(id)) {
                // Уже зарегистрирован (например, Trinket зарегистрировал)
                event = Registries.SOUND_EVENT.get(id);
            } else {
                event = SoundEvent.of(id);
                Registry.register(Registries.SOUND_EVENT, id, event);
            }

            soundCache.put(displayName, event);
        }
    }

    /**
     * Воспроизводит кастомный звук удара.
     *
     * <p>1:1: {@code SoundManager.playSound(sound, volume, pitch)} из оригинала.</p>
     */
    private void playHitSound(@NotNull MinecraftClient client,
                               @NotNull String soundName,
                               float volume,
                               float pitch) {
        SoundEvent event = soundCache.get(soundName);
        if (event == null) {
            // Fallback на "Hit"
            event = soundCache.get("Hit");
        }
        if (event == null) return;
        if (client.player == null || client.world == null) return;

        // 1:1: SoundManager.playSound() → world.playSound(player, pos, event, MASTER, vol, pitch)
        client.world.playSound(
            client.player,
            client.player.getBlockPos(),
            event,
            SoundCategory.MASTER,
            volume,
            pitch
        );
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // SETTINGS CLASS
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Настройки HitSounds (1:1 с оригиналом).
     *
     * <h3>Группа Custom Sound (5 настроек):</h3>
     * <ul>
     *   <li>enableCustomSound: BooleanSetting, default=false</li>
     *   <li>soundType: SelectSetting, 16 вариантов, default="Hit", vis: enableCustomSound</li>
     *   <li>volume: FloatSetting, 1.0, [0.1, 2.0], vis: enableCustomSound</li>
     *   <li>pitch: FloatSetting, 1.0, [0.5, 2.0], vis: enableCustomSound</li>
     *   <li>onlyCrits: BooleanSetting, default=false, vis: enableCustomSound</li>
     * </ul>
     *
     * <h3>Группа Vanilla Sounds (3 настройки):</h3>
     * <ul>
     *   <li>sweepVolume: FloatSetting, 1.0, [0.0, 2.0]</li>
     *   <li>critVolume: FloatSetting, 1.0, [0.0, 2.0]</li>
     *   <li>knockbackVolume: FloatSetting, 1.0, [0.0, 2.0]</li>
     * </ul>
     */
    public static final class HitSoundsFeatureSettings extends AbstractFeatureSettings {

        // ─────────────────────────────────────────────────────────────────────────
        // DEFAULTS (из оригинала)
        // ─────────────────────────────────────────────────────────────────────────

        private static final boolean DEFAULT_ENABLE_CUSTOM_SOUND = false;
        private static final String  DEFAULT_SOUND_TYPE          = "Hit";
        private static final float   DEFAULT_VOLUME              = 1.0f;
        private static final float   MIN_VOLUME                  = 0.1f;
        private static final float   MAX_VOLUME                  = 2.0f;
        private static final float   DEFAULT_PITCH               = 1.0f;
        private static final float   MIN_PITCH                   = 0.5f;
        private static final float   MAX_PITCH                   = 2.0f;
        private static final boolean DEFAULT_ONLY_CRITS          = false;
        private static final float   DEFAULT_SWEEP_VOLUME        = 1.0f;
        private static final float   MIN_VANILLA_VOLUME          = 0.0f;
        private static final float   MAX_VANILLA_VOLUME          = 2.0f;
        private static final float   DEFAULT_CRIT_VOLUME         = 1.0f;
        private static final float   DEFAULT_KNOCKBACK_VOLUME    = 1.0f;

        // ─────────────────────────────────────────────────────────────────────────
        // SETTINGS FIELDS
        // ─────────────────────────────────────────────────────────────────────────

        // --- Custom Sound group ---
        private final BooleanSetting      enableCustomSound;
        private final SelectSetting<String> soundType;
        private final ValueSetting<Float>  volume;
        private final ValueSetting<Float>  pitch;
        private final BooleanSetting      onlyCrits;

        // --- Vanilla Sounds group ---
        private final ValueSetting<Float>  sweepVolume;
        private final ValueSetting<Float>  critVolume;
        private final ValueSetting<Float>  knockbackVolume;

        public HitSoundsFeatureSettings() {
            super(false); // 1:1: Module по умолчанию выключен

            // enableCustomSound — использовать кастомный звук при ударе
            this.enableCustomSound = register(new BooleanSettingImpl(
                "enable_custom_sound",
                "Custom Sound",
                "Play a custom sound when hitting an entity",
                DEFAULT_ENABLE_CUSTOM_SOUND
            ));

            // soundType — выбор звука (16 вариантов)
            // 1:1: visible(this.enableCustomSound::isValue)
            this.soundType = register(new SelectSettingImpl<>(
                "sound_type",
                "Sound Type",
                "Custom hit sound type",
                DEFAULT_SOUND_TYPE,
                List.of(
                    "Hit", "8Bit", "Glass", "Drum Bass", "AimBooster",
                    "Plastic", "Blip", "Pop", "Bell", "Bonk",
                    "Bubble", "Get", "Magic Pok", "Off", "On", "Squish"
                )
            ));

            // volume — громкость кастомного звука
            // 1:1: range(0.1, 2.0), visible(enableCustomSound::isValue)
            this.volume = register(new FloatSettingImpl(
                "volume",
                "Volume",
                "Custom hit sound volume",
                DEFAULT_VOLUME,
                MIN_VOLUME,
                MAX_VOLUME,
                0.1f,
                "",
                1
            ));

            // pitch — тональность кастомного звука
            // 1:1: range(0.5, 2.0), visible(enableCustomSound::isValue)
            this.pitch = register(new FloatSettingImpl(
                "pitch",
                "Pitch",
                "Custom hit sound pitch",
                DEFAULT_PITCH,
                MIN_PITCH,
                MAX_PITCH,
                0.1f,
                "",
                1
            ));

            // onlyCrits — воспроизводить только при критических ударах
            // 1:1: visible(enableCustomSound::isValue)
            this.onlyCrits = register(new BooleanSettingImpl(
                "only_crits",
                "Only Crits",
                "Play sound only for critical hits",
                DEFAULT_ONLY_CRITS
            ));

            // sweepVolume — громкость sweep-атаки (vanilla)
            // 1:1: range(0.0, 2.0)
            this.sweepVolume = register(new FloatSettingImpl(
                "sweep_volume",
                "Sweep Volume",
                "Volume multiplier for sweep attack sound",
                DEFAULT_SWEEP_VOLUME,
                MIN_VANILLA_VOLUME,
                MAX_VANILLA_VOLUME,
                0.1f,
                "",
                1
            ));

            // critVolume — громкость крит-атаки (vanilla)
            this.critVolume = register(new FloatSettingImpl(
                "crit_volume",
                "Crit Volume",
                "Volume multiplier for critical hit sound",
                DEFAULT_CRIT_VOLUME,
                MIN_VANILLA_VOLUME,
                MAX_VANILLA_VOLUME,
                0.1f,
                "",
                1
            ));

            // knockbackVolume — громкость knockback-атаки (vanilla)
            this.knockbackVolume = register(new FloatSettingImpl(
                "knockback_volume",
                "Knockback Volume",
                "Volume multiplier for knockback hit sound",
                DEFAULT_KNOCKBACK_VOLUME,
                MIN_VANILLA_VOLUME,
                MAX_VANILLA_VOLUME,
                0.1f,
                "",
                1
            ));
        }

        /** @return включить кастомный звук (enableCustomSound) */
        @NotNull
        public BooleanSetting enableCustomSound() { return enableCustomSound; }

        /** @return тип кастомного звука из 16 вариантов (soundType) */
        @NotNull
        public SelectSetting<String> soundType() { return soundType; }

        /** @return громкость кастомного звука [0.1, 2.0] (volume) */
        @NotNull
        public ValueSetting<Float> volume() { return volume; }

        /** @return тональность кастомного звука [0.5, 2.0] (pitch) */
        @NotNull
        public ValueSetting<Float> pitch() { return pitch; }

        /** @return только при критах (onlyCrits) */
        @NotNull
        public BooleanSetting onlyCrits() { return onlyCrits; }

        /** @return множитель громкости sweep-удара [0.0, 2.0] (sweepVolume) */
        @NotNull
        public ValueSetting<Float> sweepVolume() { return sweepVolume; }

        /** @return множитель громкости крит-удара [0.0, 2.0] (critVolume) */
        @NotNull
        public ValueSetting<Float> critVolume() { return critVolume; }

        /** @return множитель громкости knockback-удара [0.0, 2.0] (knockbackVolume) */
        @NotNull
        public ValueSetting<Float> knockbackVolume() { return knockbackVolume; }
    }
}
