package dev.kuruma.api.setting;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.BooleanSupplier;
import java.util.function.Supplier;
import java.util.regex.Pattern;

/**
 * The scope in which one feature declares its settings.
 *
 * <pre>{@code
 * private final Settings settings = Settings.of("watermark");
 * private final EnumSetting<Style> style = settings.enumValue("style", Style.class, Style.MONO);
 * private final BooleanSetting colored = settings.when(() -> style.value() == Style.MONO).bool("coloredseparators", false);
 * }</pre>
 *
 * <p>Every setting created through a scope is appended to {@link #list()}, so a declared setting
 * cannot be forgotten, and its id is checked for uniqueness within the owner. {@link #when} and
 * {@link #unpersisted} return a view of the same scope that stamps the trait on the settings it
 * creates; traits are fixed at declaration and a setting is never reconfigured afterwards.
 */
public final class Settings {

    private static final Pattern OWNER_ID = Pattern.compile("[a-z][a-z0-9_]*");
    private static final Pattern SETTING_ID = Pattern.compile("[a-z][a-z0-9]*([._][a-z0-9]+)*");
    private static final BooleanSupplier ALWAYS = () -> true;

    /** Declaration state shared by a scope and all of its views. */
    private static final class Declarations {
        private final Set<String> ids = new HashSet<>();
        private final List<Setting<?>> ordered = new ArrayList<>();
        private final List<Setting<?>> view = Collections.unmodifiableList(ordered);
    }

    private final String ownerId;
    private final Declarations declarations;
    private final BooleanSupplier visibility;
    private final boolean persistent;
    private final GroupSetting group;

    private Settings(String ownerId, Declarations declarations, BooleanSupplier visibility, boolean persistent,
                     GroupSetting group) {
        this.ownerId = ownerId;
        this.declarations = declarations;
        this.visibility = visibility;
        this.persistent = persistent;
        this.group = group;
    }

    /**
     * Opens the scope of one owner.
     *
     * @param ownerId stable machine id of the feature, for example {@code watermark}
     * @throws IllegalArgumentException if the id is not lowercase {@code [a-z][a-z0-9_]*}
     */
    public static Settings of(String ownerId) {
        Objects.requireNonNull(ownerId, "ownerId");
        if (!OWNER_ID.matcher(ownerId).matches()) {
            throw new IllegalArgumentException("Owner id '" + ownerId + "' must match " + OWNER_ID.pattern());
        }
        return new Settings(ownerId, new Declarations(), ALWAYS, true, null);
    }

    /**
     * A view whose settings are visible only while {@code predicate} holds, in addition to any
     * condition this scope already carries. The predicate must be pure; it runs on every GUI frame.
     */
    public Settings when(BooleanSupplier predicate) {
        Objects.requireNonNull(predicate, "predicate");
        BooleanSupplier outer = visibility;
        BooleanSupplier combined = outer == ALWAYS ? predicate : () -> outer.getAsBoolean() && predicate.getAsBoolean();
        return new Settings(ownerId, declarations, combined, persistent, group);
    }

    /** A view whose settings the config does not store; use it for views over state persisted elsewhere. */
    public Settings unpersisted() {
        return new Settings(ownerId, declarations, visibility, false, group);
    }

    /**
     * A view whose settings join {@code group}. The group must belong to this scope; groups may
     * nest.
     *
     * @throws IllegalArgumentException if the group was declared by another scope
     */
    public Settings in(GroupSetting group) {
        Objects.requireNonNull(group, "group");
        if (!declarations.ordered.contains(group)) {
            throw new IllegalArgumentException("Group '" + group.id() + "' does not belong to '" + ownerId + "'");
        }
        return new Settings(ownerId, declarations, visibility, persistent, group);
    }

    /**
     * Declares a group; settings join it through {@link #in(GroupSetting)}.
     *
     * @param toggle whether the group has its own on/off toggle
     * @param enabledByDefault the toggle's default; ignored without a toggle
     */
    public GroupSetting group(String id, boolean toggle, boolean enabledByDefault) {
        return declare(new GroupSetting(spec(id), toggle, enabledByDefault));
    }

    /** A group without a toggle. */
    public GroupSetting group(String id) {
        return group(id, false, false);
    }

    /** Every setting declared through this scope and its views, in declaration order. Read-only. */
    public List<Setting<?>> list() {
        return declarations.view;
    }

    /** A menu action with no value in the config. */
    public ActionSetting action(String id, Runnable action) {
        return declare(new ActionSetting(unpersisted().spec(id), action));
    }

    public BooleanSetting bool(String id, boolean defaultValue) {
        return declare(new BooleanSetting(spec(id), defaultValue));
    }

    /** @throws IllegalArgumentException if the range is empty or does not contain the default */
    public IntSetting integer(String id, int defaultValue, int min, int max) {
        return declare(new IntSetting(spec(id), defaultValue, min, max));
    }

    /** @throws IllegalArgumentException if the range is not finite or does not contain the default */
    public FloatSetting floating(String id, float defaultValue, float min, float max) {
        return floating(id, defaultValue, min, max, -1);
    }

    /** Declares a bounded decimal setting with the given precision (0–9 digits, or -1 for continuous). */
    public FloatSetting floating(String id, float defaultValue, float min, float max, int decimalPlaces) {
        return declare(new FloatSetting(spec(id), defaultValue, min, max, decimalPlaces, Math.pow(10, -decimalPlaces)));
    }

    /** Declares a bounded float whose values advance in multiples of the given decimal step. */
    public FloatSetting steppedFloat(String id, float defaultValue, float min, float max, float step) {
        if (!Float.isFinite(step) || step <= 0.0f) {
            throw new IllegalArgumentException("Setting '" + id + "': invalid step " + step);
        }
        BigDecimal decimal = new BigDecimal(Float.toString(step)).stripTrailingZeros();
        return declare(new FloatSetting(spec(id), defaultValue, min, max, Math.max(0, decimal.scale()), decimal.doubleValue()));
    }

    /** @throws IllegalArgumentException if the default is longer than {@code maxLength} or has control characters */
    public StringSetting string(String id, String defaultValue, int maxLength) {
        return declare(new StringSetting(spec(id), defaultValue, maxLength));
    }

    public <E extends Enum<E>> EnumSetting<E> enumValue(String id, Class<E> enumType, E defaultValue) {
        return declare(new EnumSetting<>(spec(id), enumType, defaultValue));
    }

    /** @throws IllegalArgumentException if {@code defaultKey} is not a valid key code */
    public KeyBindSetting keyBind(String id, int defaultKey) {
        return declare(new KeyBindSetting(spec(id), defaultKey));
    }

    public ColorSetting color(String id, int defaultArgb) {
        return declare(new ColorSetting(spec(id), defaultArgb));
    }

    public MultiColorSetting multiColor(String id, MultiColor defaultValue) {
        return declare(new MultiColorSetting(spec(id), defaultValue));
    }

    /** A shader theme per item; {@code defaultValue} is what a fresh config holds. */
    public ItemThemesSetting itemThemes(String id, ItemThemes defaultValue) {
        return declare(new ItemThemesSetting(spec(id), defaultValue));
    }

    /**
     * @param allowedOptions the options offered to the user, in display order
     * @param selectedByDefault the default selection, in selection order
     * @throws IllegalArgumentException if a list repeats an option or the default is not allowed
     */
    public <E extends Enum<E>> MultiSelectSetting<E> multiSelect(
        String id, Class<E> enumType, List<E> allowedOptions, List<E> selectedByDefault) {
        return declare(new MultiSelectSetting<>(spec(id), MultiSelect.of(enumType, allowedOptions, selectedByDefault)));
    }

    /**
     * @param options source of the current options; it is first consulted on
     *     {@link DynamicSelectSetting#refresh()}, never during this call
     */
    public DynamicSelectSetting dynamicSelect(String id, String defaultOptionId, Supplier<List<SelectOption>> options) {
        return declare(new DynamicSelectSetting(spec(id), defaultOptionId, options));
    }

    private SettingSpec spec(String id) {
        Objects.requireNonNull(id, "id");
        if (!SETTING_ID.matcher(id).matches()) {
            throw new IllegalArgumentException(
                "Setting id '" + id + "' of '" + ownerId + "' must match " + SETTING_ID.pattern());
        }
        if (declarations.ids.contains(id)) {
            throw new IllegalArgumentException("Duplicate setting id '" + id + "' in '" + ownerId + "'");
        }
        String keyPrefix = "setting." + ownerId + "." + id;
        return new SettingSpec(id, keyPrefix + ".name", keyPrefix + ".desc", visibility, persistent, group);
    }

    /** Records a setting only after its constructor accepted the arguments. */
    private <S extends Setting<?>> S declare(S setting) {
        declarations.ids.add(setting.id());
        declarations.ordered.add(setting);
        if (group != null) {
            group.add(setting);
        }
        return setting;
    }
}
