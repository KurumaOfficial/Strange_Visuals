package kotakbaz.rain.module.modules.render;

import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.setting.Setting;
import kotakbaz.rain.setting.impl.BooleanSetting;
import kotakbaz.rain.setting.impl.ColorSetting;
import kotakbaz.rain.setting.impl.SliderSetting;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

import org.jetbrains.annotations.NotNull;

import java.awt.Color;
import java.util.Iterator;
import java.util.List;

public final class ItemHighliterModule extends ClientModule {
    @NotNull private static final List<ItemHighliterModuleHighlightEntry> highlights;
    @NotNull private static final ItemHighliterModuleHighlightEntry enderEye;
    @NotNull private static final ItemHighliterModuleHighlightEntry enderPearl;
    @NotNull private static final ItemHighliterModuleHighlightEntry totem;
    @NotNull private static final ItemHighliterModuleHighlightEntry netheriteScrap;
    @NotNull private static final ItemHighliterModuleHighlightEntry enchantedGoldenApple;
    @NotNull private static final ItemHighliterModuleHighlightEntry driedKelp;
    @NotNull private static final ItemHighliterModuleHighlightEntry experienceBottle;
    @NotNull private static final SliderSetting pulseMinAlpha;
    @NotNull private static final ItemHighliterModuleHighlightEntry goldenApple;
    @NotNull private static final ItemHighliterModuleHighlightEntry splashPotion;
    @NotNull private static final SliderSetting pulseSpeed;
    @NotNull private static final ItemHighliterModuleHighlightEntry sugar;
    @NotNull private static final ItemHighliterModuleHighlightEntry snowball;
    @NotNull private static final BooleanSetting pulse;
    @NotNull private static final ItemHighliterModuleHighlightEntry chorusFruit;
    @NotNull public static final ItemHighliterModule INSTANCE;
    private static final int ITEM_SIZE = 16;

    public static /* synthetic */ ItemHighliterModuleHighlightEntry highlightEntry$default(
            ItemHighliterModule itemHighliterModule,
            Item item,
            String string,
            Color color,
            String string2,
            String string3,
            int n,
            Object object) {
        if ((n & 8) != 0) {
            string2 = string;
        }
        if ((n & 0x10) != 0) {
            string3 = "Цвет";
        }
        return itemHighliterModule.highlightEntry(item, string, color, string2, string3);
    }

    private final Color resolveColor(Color color) {
        if (!((Boolean) pulse.getValue()).booleanValue()) {
            return color;
        }
        float f =
                RangesKt.coerceIn(
                        ((Number) pulseMinAlpha.getValue()).floatValue() / 100.0f, 0.0f, 1.0f);
        double d = (double) System.currentTimeMillis() / 1000.0;
        float f2 =
                (float)
                        ((Math.sin(
                                                d
                                                        * ((Number) pulseSpeed.getValue())
                                                                .doubleValue()
                                                        * 2.0
                                                        * Math.PI)
                                        + 1.0)
                                * 0.5);
        float f3 = f + (1.0f - f) * f2;
        int n = RangesKt.coerceIn(MathKt.roundToInt((float) color.getAlpha() * f3), 0, 255);
        return new Color(color.getRed(), color.getGreen(), color.getBlue(), n);
    }

    private final Color resolveItemColor(ItemStack itemStack) {
        ItemHighliterModuleHighlightEntry v0;
        Object object;
        block2:
        {
            if (!this.isEnabled() || itemStack.isEmpty()) {
                return null;
            }
            Iterable<ItemHighliterModuleHighlightEntry> candidates = highlights;
            boolean bl = false;
            Iterator iterator2 = candidates.iterator();
            while (iterator2.hasNext()) {
                Object t = iterator2.next();
                ItemHighliterModuleHighlightEntry itemHighliterModuleHighlightEntry =
                        (ItemHighliterModuleHighlightEntry) t;
                boolean bl2 = false;
                if (!((Boolean) itemHighliterModuleHighlightEntry.getToggle().getValue() != false
                        && itemStack.isOf(itemHighliterModuleHighlightEntry.getItem()))) continue;
                v0 = itemHighliterModuleHighlightEntry;
                break block2;
            }
            v0 = null;
        }
        ItemHighliterModuleHighlightEntry itemHighliterModuleHighlightEntry = v0;
        return itemHighliterModuleHighlightEntry != null
                        && (object = itemHighliterModuleHighlightEntry.getColor()) != null
                ? (Color) ((Setting) object).getValue()
                : null;
    }

    private final ItemHighliterModuleHighlightEntry highlightEntry(
            Item item, String string, Color color, String string2, String string3) {
        BooleanSetting booleanSettingValue2 =
                this.booleanSetting(string, true, string2 + ".enabled");
        Setting settingValue2 =
                this.color(string3, color, string2 + ".color")
                        .setVisible(
                                () ->
                                        ItemHighliterModule.highlightEntry$lambda$0(
                                                booleanSettingValue2));
        return new ItemHighliterModuleHighlightEntry(
                item, booleanSettingValue2, (ColorSetting) settingValue2);
    }

    private static final boolean highlightEntry$lambda$0(BooleanSetting booleanSettingValue2) {
        return (Boolean) booleanSettingValue2.getValue();
    }

    private ItemHighliterModule() {
        super(
                "ItemHighliter",
                ModuleCategories.getRENDER(),
                "Подсвечивает выбранные предметы в инвентаре",
                "ItemHighliterModule");
    }

    private static final boolean pulseSpeed$lambda$0() {
        return (Boolean) pulse.getValue();
    }

    private static final boolean pulseMinAlpha$lambda$0() {
        return (Boolean) pulse.getValue();
    }

    public final void renderHighlight(
            @NotNull DrawContext drawContext, @NotNull ItemStack itemStack, int n, int n2) {
        Intrinsics.checkNotNullParameter(drawContext, "context");
        Intrinsics.checkNotNullParameter(itemStack, "stack");
        Color color = this.resolveItemColor(itemStack);
        if (color == null) {
            return;
        }
        Color color2 = color;
        drawContext.fill(n, n2, n + 16, n2 + 16, this.resolveColor(color2).getRGB());
    }

    static {
        INSTANCE = new ItemHighliterModule();
        pulse = INSTANCE.booleanSetting("Пульсация", false, "pulse");
        pulseSpeed =
                INSTANCE.slider("Скорость пульсации", 2.0f, 0.1f, 8.0f, 0.1f, "pulseSpeed")
                        .setVisible(ItemHighliterModule::pulseSpeed$lambda$0);
        pulseMinAlpha =
                INSTANCE.slider("Прозрачность", 30.0f, 0.0f, 100.0f, 1.0f, "pulseMinAlpha")
                        .setVisible(ItemHighliterModule::pulseMinAlpha$lambda$0);
        Item item = Items.ENDER_EYE;
        Intrinsics.checkNotNullExpressionValue(item, "ENDER_EYE");
        enderEye =
                ItemHighliterModule.highlightEntry$default(
                        INSTANCE,
                        item,
                        "Дезореинтация",
                        new Color(255, 84, 84, 255),
                        null,
                        null,
                        24,
                        null);
        Item item2 = Items.SUGAR;
        Intrinsics.checkNotNullExpressionValue(item2, "SUGAR");
        sugar =
                ItemHighliterModule.highlightEntry$default(
                        INSTANCE,
                        item2,
                        "Явная пыль",
                        new Color(255, 255, 255, 255),
                        null,
                        null,
                        24,
                        null);
        Item item3 = Items.TOTEM_OF_UNDYING;
        Intrinsics.checkNotNullExpressionValue(item3, "TOTEM_OF_UNDYING");
        totem =
                ItemHighliterModule.highlightEntry$default(
                        INSTANCE,
                        item3,
                        "Тотем",
                        new Color(126, 255, 111, 255),
                        null,
                        null,
                        24,
                        null);
        Item item4 = Items.EXPERIENCE_BOTTLE;
        Intrinsics.checkNotNullExpressionValue(item4, "EXPERIENCE_BOTTLE");
        experienceBottle =
                ItemHighliterModule.highlightEntry$default(
                        INSTANCE,
                        item4,
                        "Пузырёк опыта",
                        new Color(89, 255, 150, 255),
                        null,
                        null,
                        24,
                        null);
        Item item5 = Items.NETHERITE_SCRAP;
        Intrinsics.checkNotNullExpressionValue(item5, "NETHERITE_SCRAP");
        netheriteScrap =
                ItemHighliterModule.highlightEntry$default(
                        INSTANCE,
                        item5,
                        "Трапка",
                        new Color(125, 125, 125, 255),
                        null,
                        null,
                        24,
                        null);
        Item item6 = Items.DRIED_KELP;
        Intrinsics.checkNotNullExpressionValue(item6, "DRIED_KELP");
        driedKelp =
                ItemHighliterModule.highlightEntry$default(
                        INSTANCE,
                        item6,
                        "Пласт",
                        new Color(140, 176, 88, 255),
                        null,
                        null,
                        24,
                        null);
        Item item7 = Items.GOLDEN_APPLE;
        Intrinsics.checkNotNullExpressionValue(item7, "GOLDEN_APPLE");
        goldenApple =
                ItemHighliterModule.highlightEntry$default(
                        INSTANCE,
                        item7,
                        "Золотое яблоко",
                        new Color(255, 210, 64, 255),
                        null,
                        null,
                        24,
                        null);
        Item item8 = Items.ENCHANTED_GOLDEN_APPLE;
        Intrinsics.checkNotNullExpressionValue(item8, "ENCHANTED_GOLDEN_APPLE");
        enchantedGoldenApple =
                ItemHighliterModule.highlightEntry$default(
                        INSTANCE,
                        item8,
                        "Зачарованое яблоко",
                        new Color(255, 104, 220, 255),
                        null,
                        null,
                        24,
                        null);
        Item item9 = Items.CHORUS_FRUIT;
        Intrinsics.checkNotNullExpressionValue(item9, "CHORUS_FRUIT");
        chorusFruit =
                ItemHighliterModule.highlightEntry$default(
                        INSTANCE,
                        item9,
                        "Хорус",
                        new Color(198, 118, 255, 255),
                        null,
                        null,
                        24,
                        null);
        Item item10 = Items.ENDER_PEARL;
        Intrinsics.checkNotNullExpressionValue(item10, "ENDER_PEARL");
        enderPearl =
                ItemHighliterModule.highlightEntry$default(
                        INSTANCE,
                        item10,
                        "Эндер жемчуг",
                        new Color(87, 255, 220, 255),
                        null,
                        null,
                        24,
                        null);
        Item item11 = Items.SNOWBALL;
        Intrinsics.checkNotNullExpressionValue(item11, "SNOWBALL");
        snowball =
                ItemHighliterModule.highlightEntry$default(
                        INSTANCE,
                        item11,
                        "Снежок заморозка",
                        new Color(210, 244, 255, 255),
                        null,
                        null,
                        24,
                        null);
        Item item12 = Items.SPLASH_POTION;
        Intrinsics.checkNotNullExpressionValue(item12, "SPLASH_POTION");
        splashPotion =
                ItemHighliterModule.highlightEntry$default(
                        INSTANCE,
                        item12,
                        "Взрывное зелье",
                        new Color(112, 170, 255, 255),
                        null,
                        null,
                        24,
                        null);
        ItemHighliterModuleHighlightEntry[] itemHighliterModuleHighlightEntryArray =
                new ItemHighliterModuleHighlightEntry[12];
        itemHighliterModuleHighlightEntryArray[0] = enderEye;
        itemHighliterModuleHighlightEntryArray[1] = sugar;
        itemHighliterModuleHighlightEntryArray[2] = totem;
        itemHighliterModuleHighlightEntryArray[3] = experienceBottle;
        itemHighliterModuleHighlightEntryArray[4] = netheriteScrap;
        itemHighliterModuleHighlightEntryArray[5] = driedKelp;
        itemHighliterModuleHighlightEntryArray[6] = goldenApple;
        itemHighliterModuleHighlightEntryArray[7] = enchantedGoldenApple;
        itemHighliterModuleHighlightEntryArray[8] = chorusFruit;
        itemHighliterModuleHighlightEntryArray[9] = enderPearl;
        itemHighliterModuleHighlightEntryArray[10] = snowball;
        itemHighliterModuleHighlightEntryArray[11] = splashPotion;
        highlights = CollectionsKt.listOf(itemHighliterModuleHighlightEntryArray);
    }
}
