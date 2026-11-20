package dev.kuruma.core.client;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.kuruma.api.client.ChatMessages;
import dev.kuruma.api.client.ChatTranslation;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.core.config.ConfigSection;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.ArrayDeque;
import java.util.Locale;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The chat translator (System's "Транзлатор", made a bar over the chat line at the owner's wish
 * rather than a menu feature): a row of small chips in the chat line's own look - translation on or
 * off, the language one writes in, a swap, the language to send in, and whether others' messages
 * are translated too. Ctrl+T switches it. While on, a message (not a command) is held, translated
 * through the public MyMemory service and sent translated; if that fails nothing is sent and the
 * chat says so (the message stays in the history). Others' messages, when chosen, get their
 * translation into one's own language on a grey line under them, one request at a time.
 *
 * <p>Translation sends the text to MyMemory (api.mymemory.translated.net), whose free use has a
 * daily limit; nothing is sent while the translator is off.
 */
public final class ChatTranslator implements ChatTranslation, ConfigSection {

    /** The languages offered, by the code MyMemory takes; {@code AUTO} only for the language one writes in. */
    public enum Language {
        AUTO("autodetect", null), RU("ru", "Русский"), EN("en", "English"), UK("uk", "Українська"), DE("de", "Deutsch"),
        FR("fr", "Français"), ES("es", "Español"), IT("it", "Italiano"), PL("pl", "Polski"), PT("pt", "Português"),
        TR("tr", "Türkçe"), KK("kk", "Қазақша"), BE("be", "Беларуская"), ZH("zh", "中文"), JA("ja", "日本語"),
        KO("ko", "한국어");

        final String code;
        final String nativeName;

        Language(String code, String nativeName) {
            this.code = code;
            this.nativeName = nativeName;
        }
    }

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/translator");
    private static final String SERVICE = "https://api.mymemory.translated.net/get";
    private static final Duration TIMEOUT = Duration.ofSeconds(6);
    private static final int MAX_WAITING = 16;
    private static final int CHIP_HEIGHT = 12;
    private static final int GAP = 2;
    private static final int PAD = 4;

    private final Supplier<LocalizationService> lang;
    private final HttpClient http = HttpClient.newBuilder().connectTimeout(TIMEOUT).build();
    private final ArrayDeque<String> incomingQueue = new ArrayDeque<>();
    private boolean enabled;
    private boolean incoming;
    private Language from = Language.AUTO;
    private Language to = Language.EN;
    private Runnable changed = () -> { };
    /** Which language list is open over the bar: 0 none, 1 "from", 2 "to". */
    private int openList;
    private boolean sending;
    private boolean translatingIncoming;
    private boolean addingOwnLine;

    public ChatTranslator(Supplier<LocalizationService> lang, ChatMessages messages) {
        this.lang = lang;
        messages.addListener(this::received);
    }

    // --- the bar ---------------------------------------------------------------------------------

    private record Chip(int x, int width, String text) {
    }

    private Chip[] chips(Font font, int width) {
        String state = text(enabled ? "kuruma.translator.on" : "kuruma.translator.off");
        String source = from == Language.AUTO ? text("kuruma.translator.auto") : from.nativeName;
        String swap = "⇄";
        String target = to.nativeName;
        String others = text("kuruma.translator.incoming") + ": " + text(incoming ? "kuruma.translator.yes" : "kuruma.translator.no");
        String[] texts = {state, source, swap, target, others};
        Chip[] chips = new Chip[texts.length];
        int x = 2;
        for (int i = 0; i < texts.length; i++) {
            int chipWidth = font.width(texts[i]) + PAD * 2;
            chips[i] = new Chip(x, chipWidth, texts[i]);
            x += chipWidth + GAP;
        }
        return chips;
    }

    private static int barTop(int height) {
        return height - 14 - GAP - CHIP_HEIGHT;
    }

    private static boolean command(String typed) {
        return typed != null && typed.startsWith("/");
    }

    @Override
    public void drawBar(GuiGraphics graphics, int mouseX, int mouseY, int width, int height, String typed) {
        if (command(typed)) {
            openList = 0;
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        Font font = minecraft.font;
        int background = minecraft.options.getBackgroundColor(Integer.MIN_VALUE);
        int top = barTop(height);
        Chip[] chips = chips(font, width);
        for (int i = 0; i < chips.length; i++) {
            Chip chip = chips[i];
            boolean over = inside(mouseX, mouseY, chip.x, top, chip.width, CHIP_HEIGHT);
            graphics.fill(chip.x, top, chip.x + chip.width, top + CHIP_HEIGHT, over ? 0xA0303030 : background);
            int color = i == 0 ? (enabled ? 0xFF55FF55 : 0xFFAAAAAA) : i == 4 ? (incoming ? 0xFFFFFFFF : 0xFFAAAAAA) : 0xFFFFFFFF;
            if (!enabled && i > 0) {
                color = 0xFF808080;
            }
            graphics.drawString(font, chip.text, chip.x + PAD, top + 2, color, false);
        }
        Chip last = chips[chips.length - 1];
        String status = sending ? text("kuruma.translator.sending") : null;
        if (status != null) {
            graphics.drawString(font, status, last.x + last.width + GAP + 2, top + 2, 0xFFFFFF55, true);
        }
        if (openList != 0) {
            drawList(graphics, font, mouseX, mouseY, openList == 1 ? chips[1] : chips[3], top, background);
        }
    }

    private Language[] listed() {
        if (openList == 1) {
            return Language.values();
        }
        Language[] all = Language.values();
        Language[] withoutAuto = new Language[all.length - 1];
        System.arraycopy(all, 1, withoutAuto, 0, withoutAuto.length);
        return withoutAuto;
    }

    private String name(Language language) {
        return language == Language.AUTO ? text("kuruma.translator.auto") : language.nativeName;
    }

    private int listWidth(Font font) {
        int widest = 0;
        for (Language language : Language.values()) {
            widest = Math.max(widest, font.width(name(language)));
        }
        return widest + PAD * 2;
    }

    private void drawList(GuiGraphics graphics, Font font, int mouseX, int mouseY, Chip under, int top, int background) {
        Language[] languages = listed();
        Language chosen = openList == 1 ? from : to;
        int listWidth = listWidth(font);
        int bottom = top - GAP;
        int listTop = bottom - languages.length * CHIP_HEIGHT;
        graphics.fill(under.x, listTop, under.x + listWidth, bottom, 0xE0101010);
        for (int i = 0; i < languages.length; i++) {
            int rowY = listTop + i * CHIP_HEIGHT;
            if (inside(mouseX, mouseY, under.x, rowY, listWidth, CHIP_HEIGHT)) {
                graphics.fill(under.x, rowY, under.x + listWidth, rowY + CHIP_HEIGHT, 0x40FFFFFF);
            }
            graphics.drawString(font, name(languages[i]), under.x + PAD, rowY + 2,
                languages[i] == chosen ? 0xFF55FF55 : 0xFFFFFFFF, false);
        }
    }

    @Override
    public boolean clickBar(double mouseX, double mouseY, int button, int width, int height, String typed) {
        if (command(typed) || button != 0) {
            return false;
        }
        Font font = Minecraft.getInstance().font;
        int top = barTop(height);
        Chip[] chips = chips(font, width);
        if (openList != 0) {
            Chip under = openList == 1 ? chips[1] : chips[3];
            Language[] languages = listed();
            int listTop = top - GAP - languages.length * CHIP_HEIGHT;
            int index = (int) Math.floor((mouseY - listTop) / CHIP_HEIGHT);
            boolean onList = inside(mouseX, mouseY, under.x, listTop, listWidth(font), languages.length * CHIP_HEIGHT);
            if (onList && index >= 0 && index < languages.length) {
                if (openList == 1) {
                    from = languages[index];
                } else {
                    to = languages[index];
                }
                changed.run();
            }
            openList = 0;
            if (onList) {
                return true;
            }
        }
        for (int i = 0; i < chips.length; i++) {
            Chip chip = chips[i];
            if (!inside(mouseX, mouseY, chip.x, top, chip.width, CHIP_HEIGHT)) {
                continue;
            }
            switch (i) {
                case 0 -> enabled = !enabled;
                case 1 -> openList = 1;
                case 2 -> swap();
                case 3 -> openList = 2;
                default -> incoming = !incoming;
            }
            changed.run();
            return true;
        }
        return false;
    }

    /** Swaps the two languages; with "auto" as one's own, the target becomes it and "auto" stays out of the target. */
    private void swap() {
        if (from == Language.AUTO) {
            return;
        }
        Language old = from;
        from = to;
        to = old;
    }

    @Override
    public boolean key(int key, boolean control) {
        if (control && key == GLFW.GLFW_KEY_T) {
            enabled = !enabled;
            openList = 0;
            changed.run();
            return true;
        }
        if (key == GLFW.GLFW_KEY_ESCAPE && openList != 0) {
            openList = 0;
            return true;
        }
        return false;
    }

    private static boolean inside(double mouseX, double mouseY, int x, int y, int width, int height) {
        return mouseX >= x && mouseY >= y && mouseX < x + width && mouseY < y + height;
    }

    // --- sending ---------------------------------------------------------------------------------

    @Override
    public boolean send(String message, boolean addToHistory) {
        if (!enabled || message == null || message.isBlank() || command(message)) {
            return false;
        }
        Minecraft minecraft = Minecraft.getInstance();
        if (addToHistory) {
            minecraft.gui.getChat().addRecentChat(message);
        }
        if (sending) {
            note(text("kuruma.translator.busy"));
            return true;
        }
        sending = true;
        translate(message, from, to).whenComplete((translated, failure) -> minecraft.execute(() -> {
            sending = false;
            if (translated == null || translated.isBlank()) {
                note(text("kuruma.translator.failed"));
                return;
            }
            if (minecraft.player != null && minecraft.getConnection() != null) {
                minecraft.getConnection().sendChat(net.minecraft.util.StringUtil.trimChatMessage(
                    translated.strip().replaceAll("\\s+", " ")));
            }
        }));
        return true;
    }

    // --- incoming --------------------------------------------------------------------------------

    /**
     * A player's chat line: {@code <name> text} or {@code name: text} (also with », >, →, |), with up
     * to 40 characters of prefix (ranks, clans) before the name.
     */
    private static final java.util.regex.Pattern PLAYER_LINE = java.util.regex.Pattern.compile(
        "^.{0,40}?(?:<([A-Za-z0-9_]{1,16})>|([A-Za-z0-9_]{3,16}))\\s*(?:[:»>→|⇨]\\s+|(?<=>)\\s+)(.+)$");

    /** Others' chat lines, the text after the name only, while incoming translation is on. */
    private void received(Component message, boolean signed, boolean tagged) {
        if (!enabled || !incoming || addingOwnLine) {
            return;
        }
        java.util.regex.Matcher line = PLAYER_LINE.matcher(message.getString().strip());
        if (!line.matches()) {
            return;
        }
        String name = line.group(1) != null ? line.group(1) : line.group(2);
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player != null && minecraft.player.getGameProfile().name().equalsIgnoreCase(name)) {
            return;
        }
        String text = line.group(3).strip();
        if (text.isEmpty() || text.codePoints().noneMatch(Character::isLetter) || incomingQueue.size() >= MAX_WAITING) {
            return;
        }
        incomingQueue.add(text);
        nextIncoming();
    }

    private void nextIncoming() {
        if (translatingIncoming || incomingQueue.isEmpty()) {
            return;
        }
        String text = incomingQueue.poll();
        translatingIncoming = true;
        Language mine = from != Language.AUTO ? from : gameLanguage();
        Minecraft minecraft = Minecraft.getInstance();
        translate(text, Language.AUTO, mine).whenComplete((translated, failure) -> minecraft.execute(() -> {
            translatingIncoming = false;
            if (translated != null && !translated.isBlank() && !same(translated, text)) {
                line(Component.literal("  ↳ ").withStyle(ChatFormatting.DARK_GRAY)
                    .append(Component.literal(translated).withStyle(ChatFormatting.GRAY, ChatFormatting.ITALIC)));
            }
            nextIncoming();
        }));
    }

    private static boolean same(String a, String b) {
        return a.strip().equalsIgnoreCase(b.strip());
    }

    private static Language gameLanguage() {
        String code = Minecraft.getInstance().options.languageCode;
        String prefix = code == null ? "en" : code.toLowerCase(Locale.ROOT).split("_")[0];
        for (Language language : Language.values()) {
            if (language != Language.AUTO && language.code.equals(prefix)) {
                return language;
            }
        }
        return Language.EN;
    }

    private void note(String text) {
        line(Component.literal("[" + text("kuruma.translator.name") + "] ").withStyle(ChatFormatting.DARK_GRAY)
            .append(Component.literal(text).withStyle(ChatFormatting.GRAY)));
    }

    private void line(Component component) {
        addingOwnLine = true;
        try {
            Minecraft.getInstance().gui.getChat().addMessage(component);
        } finally {
            addingOwnLine = false;
        }
    }

    // --- the service ------------------------------------------------------------------------------

    /** The translation of {@code text}, or {@code null} when the service did not give one. Never throws. */
    private CompletableFuture<String> translate(String text, Language source, Language target) {
        if (source == target) {
            return CompletableFuture.completedFuture(text);
        }
        String query = SERVICE + "?q=" + URLEncoder.encode(text, StandardCharsets.UTF_8) + "&langpair="
            + URLEncoder.encode(source.code + "|" + target.code, StandardCharsets.UTF_8);
        HttpRequest request = HttpRequest.newBuilder(URI.create(query)).timeout(TIMEOUT).header("User-Agent", "Kuruma").GET().build();
        return http.sendAsync(request, HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8))
            .thenApply(response -> response.statusCode() / 100 == 2 ? parse(response.body()) : null)
            .exceptionally(failure -> {
                LOGGER.warn("Translation failed: {}", failure.toString());
                return null;
            });
    }

    /** {@code responseData.translatedText}, entities undone; {@code null} for an error answer. */
    static String parse(String body) {
        JsonElement root = JsonParser.parseString(body);
        if (!root.isJsonObject()) {
            return null;
        }
        JsonObject object = root.getAsJsonObject();
        JsonElement status = object.get("responseStatus");
        if (status != null && status.isJsonPrimitive() && !"200".equals(status.getAsString())) {
            return null;
        }
        JsonElement data = object.get("responseData");
        if (data == null || !data.isJsonObject() || !data.getAsJsonObject().has("translatedText")) {
            return null;
        }
        JsonElement translated = data.getAsJsonObject().get("translatedText");
        if (translated == null || !translated.isJsonPrimitive()) {
            return null;
        }
        String text = translated.getAsString();
        if (text.contains("INVALID TARGET LANGUAGE") || text.contains("PLEASE SELECT TWO DISTINCT")) {
            return null;
        }
        return text.replace("&#39;", "'").replace("&quot;", "\"").replace("&lt;", "<").replace("&gt;", ">")
            .replace("&amp;", "&");
    }

    private String text(String key) {
        return lang.get().get(key);
    }

    // --- config -------------------------------------------------------------------------------------

    @Override
    public String key() {
        return "chattranslator";
    }

    @Override
    public void read(JsonObject stored) {
        enabled = bool(stored, "enabled", false);
        incoming = bool(stored, "incoming", false);
        from = language(stored, "from", Language.AUTO, true);
        to = language(stored, "to", Language.EN, false);
    }

    @Override
    public void write(JsonObject block) {
        block.addProperty("enabled", enabled);
        block.addProperty("incoming", incoming);
        block.addProperty("from", from.name());
        block.addProperty("to", to.name());
    }

    @Override
    public void listen(Runnable changed) {
        this.changed = changed;
    }

    private static boolean bool(JsonObject stored, String name, boolean fallback) {
        JsonElement value = stored.get(name);
        return value != null && value.isJsonPrimitive() && value.getAsJsonPrimitive().isBoolean() ? value.getAsBoolean() : fallback;
    }

    private static Language language(JsonObject stored, String name, Language fallback, boolean autoAllowed) {
        JsonElement value = stored.get(name);
        if (value == null || !value.isJsonPrimitive()) {
            return fallback;
        }
        for (Language language : Language.values()) {
            if (language.name().equals(value.getAsString()) && (autoAllowed || language != Language.AUTO)) {
                return language;
            }
        }
        return fallback;
    }
}
