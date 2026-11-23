package kotakbaz.rain.module;

import kotlin.collections.CollectionsKt;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

public final class ModuleCategories {
    @NotNull private static final ModuleCategory MODELS;
    @NotNull private static final ModuleCategory EVENTS;
    @NotNull private static final ModuleCategory CONFIGS;
    @NotNull private static final ModuleCategory BACK;
    @NotNull private static final ModuleCategory PLAYER;
    @NotNull private static final ModuleCategory POINTS;
    @NotNull private static final ModuleCategory RENDER;
    @NotNull private static final ModuleCategory LOCAL_CONFIGS;
    @NotNull private static final ModuleCategory HATS;
    @NotNull private static final ModuleCategory COSMETICS;
    @NotNull private static final ModuleCategory WINGS;
    @NotNull private static final List<ModuleCategory> categories;
    @NotNull private static final ModuleCategory CLOUD_CONFIGS;
    @NotNull private static final ModuleCategory HUD;
    @NotNull private static final ModuleCategory FRIENDS;

    static {
        RENDER =
                new ModuleCategory(
                        "Render",
                        "b",
                        "Визуальные модули",
                        null,
                        null,
                        false,
                        null,
                        false,
                        248,
                        null);
        PLAYER =
                new ModuleCategory(
                        "Player",
                        "c",
                        "Игровые упрощения и утилиты",
                        null,
                        null,
                        false,
                        null,
                        false,
                        248,
                        null);
        HUD =
                new ModuleCategory(
                        "Hud", "d", "Модули интерфейса", null, null, false, null, false, 248, null);
        FRIENDS =
                new ModuleCategory(
                        "Friends", "w", "Список друзей", null, null, false, null, false, 248, null);
        POINTS =
                new ModuleCategory(
                        "WayPoint",
                        "s",
                        "Метки и координаты",
                        null,
                        null,
                        false,
                        null,
                        false,
                        248,
                        null);
        LOCAL_CONFIGS =
                new ModuleCategory(
                        "Local",
                        "R",
                        "Локальные конфиги",
                        null,
                        null,
                        true,
                        null,
                        false,
                        216,
                        null);
        CLOUD_CONFIGS =
                new ModuleCategory(
                        "Cloud", "4", "Облачные конфиги", null, null, true, null, false, 216, null);
        ModuleCategory[] object = new ModuleCategory[] {LOCAL_CONFIGS, CLOUD_CONFIGS};
        CONFIGS =
                new ModuleCategory(
                        "Configs",
                        "e",
                        "Конфигурации клиента",
                        null,
                        null,
                        false,
                        CollectionsKt.listOf(object),
                        false,
                        184,
                        null);
        EVENTS =
                new ModuleCategory(
                        "Events",
                        "M",
                        "События сервера FunTime",
                        null,
                        null,
                        false,
                        null,
                        false,
                        248,
                        null);
        MODELS =
                new ModuleCategory(
                        "Models",
                        "u",
                        "Модельки и косметика",
                        "Название модели..",
                        "N",
                        false,
                        null,
                        false,
                        224,
                        null);
        HATS =
                new ModuleCategory(
                        "Hats", "Q", "Головные уборы", null, null, true, null, false, 216, null);
        WINGS =
                new ModuleCategory(
                        "Wings", "W", "Крылья", null, null, true, null, false, 216, null);
        BACK =
                new ModuleCategory(
                        "Back",
                        "T",
                        "Рюкзаки и аксессуары на спину",
                        null,
                        null,
                        true,
                        null,
                        false,
                        216,
                        null);
        object = new ModuleCategory[] {HATS, WINGS, BACK};
        COSMETICS =
                new ModuleCategory(
                        "Cosmetics",
                        "E",
                        "Косметика",
                        null,
                        null,
                        true,
                        CollectionsKt.listOf(object),
                        false,
                        24,
                        null);
        object =
                new ModuleCategory[] {
                    RENDER, PLAYER, HUD, FRIENDS, POINTS, MODELS, EVENTS, COSMETICS
                };
        List<ModuleCategory> visibleCandidates = CollectionsKt.listOf(object);
        boolean bl = false;
        Iterable<ModuleCategory> object2 = visibleCandidates;
        Collection collection = new ArrayList();
        boolean bl2 = false;
        Iterator iterator2 = object2.iterator();
        while (iterator2.hasNext()) {
            Object t = iterator2.next();
            ModuleCategory moduleCategory = (ModuleCategory) t;
            boolean bl3 = false;
            if (!moduleCategory.getVisible()) continue;
            collection.add(t);
        }
        categories = (List) collection;
    }

    @NotNull
    public static final ModuleCategory getHUD() {
        return HUD;
    }

    @NotNull
    public static final ModuleCategory getHATS() {
        return HATS;
    }

    @NotNull
    public static final ModuleCategory getEVENTS() {
        return EVENTS;
    }

    @NotNull
    public static final ModuleCategory getRENDER() {
        return RENDER;
    }

    @NotNull
    public static final ModuleCategory getLOCAL_CONFIGS() {
        return LOCAL_CONFIGS;
    }

    @NotNull
    public static final ModuleCategory getCLOUD_CONFIGS() {
        return CLOUD_CONFIGS;
    }

    @NotNull
    public static final ModuleCategory getCOSMETICS() {
        return COSMETICS;
    }

    @NotNull
    public static final ModuleCategory getBACK() {
        return BACK;
    }

    @NotNull
    public static final ModuleCategory getCONFIGS() {
        return CONFIGS;
    }

    @NotNull
    public static final List<ModuleCategory> getCategories() {
        return categories;
    }

    @NotNull
    public static final ModuleCategory getMODELS() {
        return MODELS;
    }

    @NotNull
    public static final ModuleCategory getWINGS() {
        return WINGS;
    }

    @NotNull
    public static final ModuleCategory getPOINTS() {
        return POINTS;
    }

    @NotNull
    public static final ModuleCategory getFRIENDS() {
        return FRIENDS;
    }

    @NotNull
    public static final ModuleCategory getPLAYER() {
        return PLAYER;
    }
}
