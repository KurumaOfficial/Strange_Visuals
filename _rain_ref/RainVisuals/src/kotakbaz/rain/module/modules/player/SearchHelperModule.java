package kotakbaz.rain.module.modules.player;

import kotakbaz.rain.client.RainClient;
import kotakbaz.rain.compat.KotlinDefaults;
import kotakbaz.rain.event.Subscribe;
import kotakbaz.rain.event.impl.ChatMessageEvent;
import kotakbaz.rain.event.impl.KeyEvent;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.module.modules.hud.NotifyModule;
import kotakbaz.rain.server.ServerContext;
import kotakbaz.rain.server.ServerFeaturePolicy;
import kotakbaz.rain.setting.ModeSetting;
import kotakbaz.rain.setting.impl.BindSetting;
import kotakbaz.rain.util.MinecraftAccess;
import kotakbaz.rain.util.entity.EntityUtils;
import kotakbaz.rain.util.text.PlayerNameSanitizer;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.ItemStack;

import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Locale;

public final class SearchHelperModule extends ClientModule {
    private static boolean keyPressed;
    @NotNull private static final String MODE_BY_KEY = "По кнопке";
    @NotNull private static final String MODE_FROM_HAND = "С руки";
    @NotNull public static final SearchHelperModule INSTANCE;
    @NotNull private static final ModeSetting searchMode;
    @NotNull private static final BindSetting searchKey;

    private static final boolean searchKey$lambda$0() {
        return Intrinsics.areEqual(searchMode.getValue(), MODE_BY_KEY);
    }

    private final boolean searchHeldItem() {
        ClientPlayerEntity clientPlayerEntity = MinecraftAccess.getMc().player;
        if (clientPlayerEntity == null) {
            return false;
        }
        ClientPlayerEntity clientPlayerEntity2 = clientPlayerEntity;
        ItemStack itemStack = clientPlayerEntity2.getMainHandStack();
        Intrinsics.checkNotNullExpressionValue(itemStack, "getMainHandItem(...)");
        ItemStack itemStack2 = clientPlayerEntity2.getOffHandStack();
        Intrinsics.checkNotNullExpressionValue(itemStack2, "getOffhandItem(...)");
        ItemStack itemStack3 = this.getHeldItem(itemStack, itemStack2);
        if (itemStack3 == null || itemStack3.isEmpty()) {
            NotifyModule.INSTANCE.showMessage(
                    this, "Держите в руке предмет, который хотите найти на аукционе.");
            return true;
        }
        String string = PlayerNameSanitizer.sanitizeName(EntityUtils.getName(itemStack3));
        if (((CharSequence) string).length() == 0) {
            NotifyModule.INSTANCE.showMessage(
                    this, "Не удалось определить название предмета для поиска");
            return true;
        }
        ClientPlayNetworkHandler clientPlayNetworkHandler =
                MinecraftAccess.getMc().getNetworkHandler();
        if (clientPlayNetworkHandler == null) {
            return false;
        }
        ClientPlayNetworkHandler clientPlayNetworkHandler2 = clientPlayNetworkHandler;
        clientPlayNetworkHandler2.sendChatCommand("ah search " + string);
        return true;
    }

    private SearchHelperModule() {
        super(
                "SearchHelper",
                ModuleCategories.getPLAYER(),
                "Поиск предмета в руке /ah search",
                "SearchHelperModule");
    }

    private final ItemStack getHeldItem(ItemStack itemStack, ItemStack itemStack2) {
        if (!itemStack.isEmpty()) {
            return itemStack;
        }
        if (!itemStack2.isEmpty()) {
            return itemStack2;
        }
        return null;
    }

    private final boolean isBareAhSearch(String string) {
        String string2 = ((Object) StringsKt.trim((CharSequence) string)).toString();
        if (((CharSequence) string2).length() == 0) {
            return false;
        }
        String stringAlias = string2;
        Locale locale = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
        String string3 = ((String) ((Object) stringAlias)).toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(string3, "toLowerCase(...)");
        String string4 = string3;
        if (!KotlinDefaults.startsWith$default(string4, "/ah", false, 2, null)) {
            return false;
        }
        Regex regex = new Regex("\\s+");
        CharSequence charSequence = string2;
        int n = 0;
        List<String> list = regex.split(charSequence, n);
        return list.size() == 2
                && StringsKt.equals((String) list.get(0), "/ah", true)
                && StringsKt.equals((String) list.get(1), "search", true);
    }

    static {
        INSTANCE = new SearchHelperModule();
        String[] stringArray = new String[2];
        stringArray[0] = MODE_FROM_HAND;
        stringArray[1] = MODE_BY_KEY;
        List<String> list = CollectionsKt.listOf(stringArray);
        stringArray = new String[2];
        stringArray[0] = "fromHand";
        stringArray[1] = "byKey";
        searchMode =
                ClientModule.mode$default(
                        INSTANCE,
                        "Режим",
                        list,
                        0,
                        "searchMode",
                        CollectionsKt.listOf(stringArray),
                        4,
                        null);
        searchKey =
                ClientModule.bind$default(INSTANCE, "Кнопка", 0, "searchKey", 2, null)
                        .setVisible(SearchHelperModule::searchKey$lambda$0);
        ServerFeaturePolicy.moduleOnFuntime$default(
                ServerFeaturePolicy.INSTANCE, INSTANCE, null, 2, null);
    }

    @Subscribe
    public final void onChat(@NotNull ChatMessageEvent chatMessageEvent) {
        Intrinsics.checkNotNullParameter(chatMessageEvent, "event");
        if (!chatMessageEvent.getSend()) {
            return;
        }
        if (!Intrinsics.areEqual(searchMode.getValue(), MODE_FROM_HAND)) {
            return;
        }
        if (!ServerContext.INSTANCE.isFunTime()) {
            return;
        }
        if (!this.isBareAhSearch(chatMessageEvent.getText())) {
            return;
        }
        if (this.searchHeldItem()) {
            chatMessageEvent.setCancel(true);
        }
    }

    @Override
    public void onDisable() {
        keyPressed = false;
    }

    @Subscribe
    public final void onKey(@NotNull KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(keyEvent, "event");
        Integer n = keyEvent.get(KeyEvent.Companion.getBUTTON());
        if (n == null) {
            return;
        }
        int n2 = n;
        if (Intrinsics.areEqual(keyEvent.get(KeyEvent.Companion.getMOUSE()), true)) {
            return;
        }
        if (((Number) searchKey.getValue()).intValue() == -1
                || n2 != ((Number) searchKey.getValue()).intValue()) {
            return;
        }
        if (Intrinsics.areEqual(keyEvent.get(KeyEvent.Companion.getRELEASE()), true)) {
            keyPressed = false;
            return;
        }
        if (!Intrinsics.areEqual(searchMode.getValue(), MODE_BY_KEY) || keyPressed) {
            return;
        }
        keyPressed = true;
        if (!ServerContext.INSTANCE.isFunTime()) {
            return;
        }
        if (MinecraftAccess.getMc().currentScreen != null
                || RainClient.INSTANCE.getCustomScreen() != null) {
            return;
        }
        this.searchHeldItem();
    }

    @Override
    public void onEnable() {
        keyPressed = false;
    }
}
