package dev.kuruma.menu.screens.style8;

import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.platform.cursor.CursorTypes;
import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.start.StartScreenContext;
import dev.kuruma.render.Argb;
import dev.kuruma.render.Draw;
import dev.kuruma.render.FontFamily;
import dev.kuruma.render.Fonts;
import dev.kuruma.render.HsvColor;
import java.io.ByteArrayInputStream;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.SharedConstants;
import net.minecraft.util.Util;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.ConfirmScreen;
import net.minecraft.client.gui.screens.DirectJoinServerScreen;
import net.minecraft.client.gui.screens.FaviconTexture;
import net.minecraft.client.gui.screens.ManageServerScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.client.gui.screens.multiplayer.ServerSelectionList;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.ServerList;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.server.LanServer;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.server.network.EventLoopGroupHolder;
import net.minecraft.util.FormattedCharSequence;
import org.lwjgl.glfw.GLFW;

/**
 * Style 8's server list (ADR-0292), in place of vanilla's: a grid of cards, three or four across by as many
 * rows as the height holds, paged; on each card a dot and the ping, the name, the server's own description
 * (two lines, in its own colours), its address and the players in a pill. A row of buttons at the bottom
 * joins, connects directly, adds, edits, deletes and refreshes; the arrow keys, Enter, Delete and the wheel
 * work as the list's own do, and a double click joins.
 *
 * <p>Everything about the servers is the game's: the list ({@link ServerList}) is loaded by the vanilla
 * screen this one stands in for, each server is asked through its {@code ServerStatusPinger} (the same call,
 * the same states and texts the game's list gives them, so the status, the ping, the players, the icon and the
 * reason a server cannot be reached are the game's), and games on the local network come from the game's own
 * detector through the entries the vanilla screen keeps. Joining, adding, editing, deleting and direct connect
 * go through the game's own screens and the vanilla screen's {@code join}; this screen asks no server itself.
 */
final class Style8ServerListScreen extends Screen {

    private static final FontFamily FONT = FontFamily.SF_PRO_MEDIUM;
    private static final float OPEN_MS = 340.0F;
    private static final long DOUBLE_CLICK_MS = 350L;
    private static final int ICON_SIZE = 64;
    private static final float HEAD_Y = 14.0F;
    private static final float BACK_WIDTH = 68.0F;
    private static final float BACK_HEIGHT = 24.0F;
    private static final float PAGER_WIDTH = 140.0F;
    private static final float PAGER_BUTTON = 22.0F;
    private static final float BAR_HEIGHT = 26.0F;
    private static final float BAR_GAP = 8.0F;

    /** One card: a saved server, or a game found on the local network. */
    private record Item(String key, String name, String address, ServerData data, LanServer lan,
                        ServerSelectionList.NetworkServerEntry entry) {

        boolean isLan() {
            return lan != null;
        }
    }

    private enum Act { JOIN, DIRECT, ADD, EDIT, DELETE, REFRESH }

    /** A button of the bottom row, laid out when the screen is. */
    private record Bar(Act act, String label, float x, float width) {
    }

    private final StartScreenContext context;
    private final Screen vanillaScreen;
    private final JoinMultiplayerScreen vanilla;
    private final LocalizationService lang;
    private final ClientTheme theme;
    private final List<Item> items = new ArrayList<>();
    private final List<Style8Spring> cardHovers = new ArrayList<>();
    private final Map<String, Icon> icons = new HashMap<>();
    private final Style8Spring backHover = new Style8Spring(280.0, 22.0);
    private final Style8Spring prevHover = new Style8Spring(280.0, 22.0);
    private final Style8Spring nextHover = new Style8Spring(280.0, 22.0);
    private Style8Spring[] barHovers = new Style8Spring[0];
    private Bar[] bar = new Bar[0];
    private String selected;
    private int page;
    private long openedAt;
    private long lastFrame = System.nanoTime();
    private long lastClick;
    private boolean vanillaLive;
    private String title = "";
    private String backLabel = "";
    private String emptyLabel = "";
    private String emptyHint = "";
    private String scanLabel = "";
    private String pingingLabel = "";
    private String offlineLabel = "";
    private String lanLabel = "";

    /** A server's icon as the game draws it: its texture and the bytes it was made from. */
    private static final class Icon {
        FaviconTexture texture;
        byte[] bytes;
        boolean shown;
    }

    Style8ServerListScreen(StartScreenContext context, Screen vanilla) {
        super(vanilla.getTitle());
        this.context = context;
        this.vanillaScreen = vanilla;
        this.vanilla = (JoinMultiplayerScreen) vanilla;
        this.lang = context.services().require(LocalizationService.class);
        this.theme = context.services().require(ClientTheme.class);
    }

    // ---- the game's list --------------------------------------------------------------------------

    /**
     * Starts the vanilla screen the first time, and again after another screen has taken its place (leaving
     * a screen ends the game's search for local games and its pings): it loads the list, starts the search for
     * local games and builds the entries; its own layout is never drawn.
     */
    @Override
    protected void init() {
        if (!vanillaLive) {
            vanillaScreen.init(width, height);
            vanillaLive = true;
        }
        title = lang.get("startscreen.style8.servers");
        backLabel = lang.get("startscreen.style8.servers.back");
        emptyLabel = lang.get("startscreen.style8.servers.empty");
        emptyHint = lang.get("startscreen.style8.servers.hint");
        scanLabel = lang.get("startscreen.style8.servers.scanning");
        pingingLabel = lang.get("startscreen.style8.servers.pinging");
        offlineLabel = lang.get("startscreen.style8.servers.offline");
        lanLabel = lang.get("startscreen.style8.servers.lan");
        layoutBar();
        openedAt = Util.getMillis();
        collect();
        askPending();
    }

    @Override
    public void tick() {
        super.tick();
        vanillaScreen.tick();
        collect();
        askPending();
    }

    @Override
    public void removed() {
        vanillaScreen.removed();
        vanillaLive = false;
        for (Icon icon : icons.values()) {
            if (icon.texture != null) {
                icon.texture.close();
            }
        }
        icons.clear();
    }

    @Override
    public void onClose() {
        vanillaScreen.onClose();
    }

    /** The cards: the saved servers in the list's order, then the local games the game has found. */
    private void collect() {
        items.clear();
        ServerList list = vanilla.getServers();
        if (list == null) {
            return;
        }
        for (int i = 0; i < list.size(); i++) {
            ServerData data = list.get(i);
            items.add(new Item("s:" + data.ip + "|" + data.name, data.name, data.ip, data, null, null));
        }
        if (vanilla.serverSelectionList != null) {
            for (ServerSelectionList.Entry entry : vanilla.serverSelectionList.children()) {
                if (entry instanceof ServerSelectionList.NetworkServerEntry lan) {
                    LanServer found = lan.serverData;
                    items.add(new Item("l:" + found.getAddress() + "|" + found.getMotd(), found.getMotd(),
                        found.getAddress(), null, found, lan));
                }
            }
        }
        while (cardHovers.size() < items.size()) {
            cardHovers.add(new Style8Spring(280.0, 22.0));
        }
        page = Style8ServerGrid.clampPage(page, items.size(), Style8ServerGrid.layout(width, height).perPage());
        if (selected != null && indexOf(selected) < 0) {
            selected = null;
        }
    }

    private int indexOf(String key) {
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).key().equals(key)) {
                return i;
            }
        }
        return -1;
    }

    private Item chosen() {
        int index = selected == null ? -1 : indexOf(selected);
        return index < 0 ? null : items.get(index);
    }

    /**
     * Asks every server not yet asked, as the game's list does when it first draws a server: the same
     * pinger, the same states and the same texts when the name cannot be found or the server does not
     * answer. The question itself goes out on a worker thread, because finding the address can block.
     */
    private void askPending() {
        for (Item item : items) {
            ServerData data = item.data();
            if (data == null || data.state() != ServerData.State.INITIAL) {
                continue;
            }
            data.setState(ServerData.State.PINGING);
            data.ping = -1L;
            data.motd = CommonComponents.EMPTY;
            data.status = CommonComponents.EMPTY;
            Util.backgroundExecutor().execute(() -> ask(data));
        }
    }

    private void ask(ServerData data) {
        try {
            vanilla.getPinger().pingServer(data, () -> minecraft.execute(() -> vanilla.getServers().save()), () -> {
                data.setState(data.protocol == SharedConstants.getCurrentVersion().protocolVersion()
                    ? ServerData.State.SUCCESSFUL : ServerData.State.INCOMPATIBLE);
                minecraft.execute(() -> vanilla.getServers().save());
            }, EventLoopGroupHolder.remote(minecraft.options.useNativeTransport()));
        } catch (UnknownHostException e) {
            data.setState(ServerData.State.UNREACHABLE);
            data.motd = Component.translatable("multiplayer.status.cannot_resolve").withColor(0xFFFF5555);
        } catch (Exception e) {
            data.setState(ServerData.State.UNREACHABLE);
            data.motd = Component.translatable("multiplayer.status.cannot_connect").withColor(0xFFFF5555);
        }
    }

    // ---- layout of the bottom row ------------------------------------------------------------------

    private void layoutBar() {
        Act[] acts = Act.values();
        String[] keys = {"join", "direct", "add", "edit", "delete", "refresh"};
        float[] least = {108.0F, 114.0F, 96.0F, 60.0F, 68.0F, 74.0F};
        bar = new Bar[acts.length];
        float x = Style8ServerGrid.MARGIN;
        for (int i = 0; i < acts.length; i++) {
            String label = lang.get("startscreen.style8.servers." + keys[i]);
            float w = Math.max(least[i], Fonts.width(FONT, 8.0F, label) + 26.0F);
            bar[i] = new Bar(acts[i], label, x, w);
            x += w + BAR_GAP;
        }
        if (barHovers.length != bar.length) {
            barHovers = new Style8Spring[bar.length];
            for (int i = 0; i < barHovers.length; i++) {
                barHovers[i] = new Style8Spring(280.0, 22.0);
            }
        }
    }

    private float barY() {
        return height - 38.0F;
    }

    private boolean enabled(Act act) {
        Item item = chosen();
        return switch (act) {
            case JOIN -> item != null;
            case EDIT, DELETE -> item != null && !item.isLan();
            default -> true;
        };
    }

    // ---- drawing -----------------------------------------------------------------------------------

    private static int alpha(int rgb, float alpha) {
        return Math.clamp(Math.round(alpha), 0, 255) << 24 | rgb & 0xFFFFFF;
    }

    private int cool() {
        return HsvColor.lighten(theme.accent() & 0xFFFFFF, 0.25F);
    }

    private float visibility() {
        float t = Math.min((Util.getMillis() - openedAt) / OPEN_MS, 1.0F);
        return 1.0F - (1.0F - t) * (1.0F - t);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        long now = System.nanoTime();
        double seconds = Math.min((now - lastFrame) / 1_000_000_000.0, 0.05);
        lastFrame = now;
        float visible = visibility();
        renderBackground(graphics, mouseX, mouseY, partialTick);
        boolean pointing = drawHeader(graphics, mouseX, mouseY, seconds, visible);
        pointing |= drawGrid(graphics, mouseX, mouseY, seconds, visible);
        pointing |= drawBar(graphics, mouseX, mouseY, seconds, visible);
        if (pointing) {
            graphics.requestCursor(CursorTypes.POINTING_HAND);
        }
    }

    private static boolean inside(double x, double y, float left, float top, float w, float h) {
        return x >= left && x <= left + w && y >= top && y <= top + h;
    }

    /** A small button: dark glass, an outline that takes the accent as the pointer comes, the label centred. */
    private void button(GuiGraphics graphics, float x, float y, float w, float h, String label, boolean on, float hover,
                        float visible, boolean primary) {
        float live = on ? 1.0F : 0.4F;
        float lift = on ? hover : 0.0F;
        Draw.roundRect(graphics, x, y, w, h, 6.0F, alpha(0x0E0F14, (150 + lift * 60) * visible * live));
        int edge = primary && on ? cool() : Argb.mix(0xFF000000 | 0xFFFFFF, 0xFF000000 | cool(), lift) & 0xFFFFFF;
        Draw.outline(graphics, x, y, w, h, 6.0F, 1.0F, alpha(edge, ((primary && on ? 150 : 22) + lift * 80) * visible * live));
        if (!label.isEmpty()) {
            int text = alpha(Argb.mix(0xFFD7DCE6, 0xFFFFFFFF, lift) & 0xFFFFFF, (215 + lift * 40) * visible * live);
            Draw.centeredText(graphics, FONT, 8.0F, label, x + w * 0.5F, y + (h - 8.0F) * 0.5F, text);
        }
    }

    private void chevron(GuiGraphics graphics, float x, float y, boolean right, boolean on, float hover, float visible) {
        float cx = x + PAGER_BUTTON * 0.5F;
        float cy = y + PAGER_BUTTON * 0.5F;
        float dir = right ? 1.0F : -1.0F;
        int color = alpha(Argb.mix(0xFFB8C0D0, 0xFFFFFFFF, hover) & 0xFFFFFF, (on ? 235 : 90) * visible);
        Draw.line(graphics, cx - 1.5F * dir, cy - 4.0F, cx + 2.0F * dir, cy, 1.2F, color);
        Draw.line(graphics, cx + 2.0F * dir, cy, cx - 1.5F * dir, cy + 4.0F, 1.2F, color);
    }

    private boolean drawHeader(GuiGraphics graphics, int mouseX, int mouseY, double seconds, float visible) {
        boolean pointing = false;
        float backX = Style8ServerGrid.MARGIN;
        boolean backOver = inside(mouseX, mouseY, backX, HEAD_Y, BACK_WIDTH, BACK_HEIGHT);
        backHover.step(backOver ? 1.0 : 0.0, seconds);
        button(graphics, backX, HEAD_Y, BACK_WIDTH, BACK_HEIGHT, "", true, backHover.get(), visible, false);
        float arrowY = HEAD_Y + BACK_HEIGHT * 0.5F;
        int arrow = alpha(Argb.mix(0xFFB8C0D0, 0xFFFFFFFF, backHover.get()) & 0xFFFFFF, 235 * visible);
        Draw.line(graphics, backX + 17.0F, arrowY - 4.0F, backX + 13.0F, arrowY, 1.2F, arrow);
        Draw.line(graphics, backX + 13.0F, arrowY, backX + 17.0F, arrowY + 4.0F, 1.2F, arrow);
        Draw.text(graphics, FONT, 8.0F, backLabel, backX + 24.0F, HEAD_Y + (BACK_HEIGHT - 8.0F) * 0.5F, arrow);
        pointing |= backOver;

        float titleX = backX + BACK_WIDTH + 16.0F;
        Draw.text(graphics, FONT, 10.0F, title, titleX, HEAD_Y + 4.0F, alpha(0xFFFFFF, 240 * visible));
        float scanX = titleX + Fonts.width(FONT, 10.0F, title) + 14.0F;
        Draw.text(graphics, FONT, 6.8F, scanLabel, scanX, HEAD_Y + 8.0F, alpha(0x758298, 190 * visible));

        Style8ServerGrid.Layout grid = Style8ServerGrid.layout(width, height);
        int pages = Style8ServerGrid.pages(items.size(), grid.perPage());
        float pageX = width - Style8ServerGrid.MARGIN - PAGER_WIDTH;
        float nextX = pageX + PAGER_WIDTH - PAGER_BUTTON;
        boolean canPrev = page > 0;
        boolean canNext = page < pages - 1;
        boolean prevOver = canPrev && inside(mouseX, mouseY, pageX, HEAD_Y, PAGER_BUTTON, PAGER_BUTTON);
        boolean nextOver = canNext && inside(mouseX, mouseY, nextX, HEAD_Y, PAGER_BUTTON, PAGER_BUTTON);
        prevHover.step(prevOver ? 1.0 : 0.0, seconds);
        nextHover.step(nextOver ? 1.0 : 0.0, seconds);
        button(graphics, pageX, HEAD_Y, PAGER_BUTTON, PAGER_BUTTON, "", canPrev, prevHover.get(), visible, false);
        chevron(graphics, pageX, HEAD_Y, false, canPrev, prevHover.get(), visible);
        button(graphics, nextX, HEAD_Y, PAGER_BUTTON, PAGER_BUTTON, "", canNext, nextHover.get(), visible, false);
        chevron(graphics, nextX, HEAD_Y, true, canNext, nextHover.get(), visible);
        Draw.centeredText(graphics, FONT, 7.5F, (page + 1) + " / " + pages, pageX + PAGER_WIDTH * 0.5F,
            HEAD_Y + (PAGER_BUTTON - 7.5F) * 0.5F, alpha(0xD8E0EE, 230 * visible));
        return pointing | prevOver | nextOver;
    }

    private boolean drawGrid(GuiGraphics graphics, int mouseX, int mouseY, double seconds, float visible) {
        Style8ServerGrid.Layout grid = Style8ServerGrid.layout(width, height);
        if (items.isEmpty()) {
            float mid = grid.top() + grid.height() * 0.45F;
            Draw.centeredText(graphics, FONT, 9.5F, emptyLabel, width * 0.5F, mid, alpha(0x6A758A, 180 * visible));
            Draw.centeredText(graphics, FONT, 7.0F, emptyHint, width * 0.5F, mid + 16.0F, alpha(0x4B5568, 160 * visible));
            return false;
        }
        boolean pointing = false;
        int first = page * grid.perPage();
        int last = Math.min(items.size(), first + grid.perPage());
        for (int i = first; i < last; i++) {
            int slot = i - first;
            float x = grid.cardX(slot % grid.cols());
            float y = grid.cardY(slot / grid.cols());
            Item item = items.get(i);
            boolean over = inside(mouseX, mouseY, x, y, grid.cardWidth(), grid.cardHeight());
            Style8Spring spring = cardHovers.get(i);
            spring.step(over ? 1.0 : 0.0, seconds);
            float hover = spring.get();
            boolean on = item.key().equals(selected);
            pointing |= over;

            Draw.roundRect(graphics, x, y, grid.cardWidth(), grid.cardHeight(), 7.0F,
                alpha(on ? 0x141C2B : 0x0C0E14, (on ? 230 : 150 + hover * 45) * visible));
            int edge = on ? cool() : hover > 0.05F ? 0x6080A8 : 0x242A38;
            Draw.outline(graphics, x, y, grid.cardWidth(), grid.cardHeight(), 7.0F, 1.0F,
                alpha(edge, (on ? 255 : 25 + hover * 85) * visible));
            if (on || hover > 0.05F) {
                Draw.roundRect(graphics, x + 2.0F, y + 4.0F, 2.5F, grid.cardHeight() - 8.0F, 1.2F,
                    alpha(cool(), (on ? 240 : hover * 180) * visible));
            }
            drawCard(graphics, item, x, y, grid.cardWidth(), grid.cardHeight(), visible);
        }
        return pointing;
    }

    private void text(GuiGraphics graphics, String text, float size, float x, float y, int color) {
        if (Fonts.covers(FONT, text)) {
            Draw.text(graphics, FONT, size, text, x, y, color);
        } else {
            graphics.drawString(font, text, Math.round(x), Math.round(y), color, true);
        }
    }

    private float measure(String text, float size) {
        return Fonts.covers(FONT, text) ? Fonts.width(FONT, size, text) : font.width(text);
    }

    private void drawCard(GuiGraphics graphics, Item item, float x, float y, float w, float h, float visible) {
        ServerData data = item.data();
        boolean up = data != null && data.state() == ServerData.State.SUCCESSFUL;
        boolean asking = data != null && (data.state() == ServerData.State.INITIAL || data.state() == ServerData.State.PINGING);
        boolean unreachable = data != null && data.state() == ServerData.State.UNREACHABLE;
        boolean incompatible = data != null && data.state() == ServerData.State.INCOMPATIBLE;

        int dot = item.isLan() ? cool() : unreachable ? 0xF87171 : incompatible ? 0xFBBF24
            : up ? Style8ServerGrid.pingColor(data.ping) : Style8ServerGrid.pingColor(-1L);
        Draw.roundRect(graphics, x + 9.0F, y + 6.0F, 6.0F, 6.0F, 3.0F, alpha(dot, 240 * visible));

        float nameX = x + 20.0F;
        Icon icon = data == null ? null : icon(data);
        if (icon != null && icon.shown) {
            graphics.blit(RenderPipelines.GUI_TEXTURED, icon.texture.textureLocation(), Math.round(nameX), Math.round(y + 4.0F),
                0.0F, 0.0F, 12, 12, ICON_SIZE, ICON_SIZE, ICON_SIZE, ICON_SIZE, alpha(0xFFFFFF, 255 * visible));
            nameX += 16.0F;
        }

        String tag = item.isLan() ? lanLabel : up ? data.ping + " ms" : unreachable ? offlineLabel
            : incompatible ? (data.version == null ? "" : data.version.getString()) : asking ? "• • •" : "";
        int tagColor = unreachable ? 0xF87171 : incompatible ? 0xFBBF24 : item.isLan() ? cool() : up ? 0x88CCAA : 0x758298;
        float tagWidth = measure(tag, 6.5F);
        float tagLimit = Math.max(40.0F, w * 0.4F);
        String shownTag = tagWidth > tagLimit ? Style8ServerGrid.fit(tag, tagLimit, s -> measure(s, 6.5F)) : tag;
        tagWidth = measure(shownTag, 6.5F);
        text(graphics, shownTag, 6.5F, x + w - 10.0F - tagWidth, y + 5.5F, alpha(tagColor, 220 * visible));

        String name = Style8ServerGrid.fit(item.name().isEmpty() ? item.address() : item.name(),
            Math.max(20.0F, w - (nameX - x) - tagWidth - 22.0F), s -> measure(s, 8.0F));
        text(graphics, name, 8.0F, nameX, y + 4.0F, alpha(0xFFFFFF, 245 * visible));

        int motdWidth = Math.round(w - 22.0F);
        if (data != null && data.motd != null && !data.motd.getString().isEmpty()) {
            List<FormattedCharSequence> lines = font.split(data.motd, motdWidth);
            for (int l = 0; l < Math.min(2, lines.size()); l++) {
                graphics.drawString(font, lines.get(l), Math.round(x + 12.0F), Math.round(y + 17.0F + l * 10.0F),
                    alpha(0xFFFFFF, 235 * visible), true);
            }
        } else if (asking) {
            text(graphics, pingingLabel, 7.0F, x + 12.0F, y + 18.0F, alpha(0x758298, 190 * visible));
        } else if (item.isLan()) {
            text(graphics, lanLabel, 7.0F, x + 12.0F, y + 18.0F, alpha(0x758298, 190 * visible));
        }

        String address = item.isLan() ? "" : item.address();
        String players = up && data.status != null ? data.status.getString() : "";
        float pillWidth = players.isEmpty() ? 0.0F : measure(players, 6.5F) + 10.0F;
        float addressRoom = Math.max(20.0F, w - 24.0F - pillWidth - 8.0F);
        text(graphics, Style8ServerGrid.fit(address, addressRoom, s -> measure(s, 6.8F)), 6.8F, x + 12.0F, y + h - 14.0F,
            alpha(0x566278, 180 * visible));
        if (!players.isEmpty()) {
            float pillX = x + w - pillWidth - 8.0F;
            float pillY = y + h - 16.0F;
            Draw.roundRect(graphics, pillX, pillY, pillWidth, 12.0F, 4.0F, alpha(0x111624, 180 * visible));
            Draw.outline(graphics, pillX, pillY, pillWidth, 12.0F, 4.0F, 1.0F, alpha(0x283850, 200 * visible));
            text(graphics, players, 6.5F, pillX + 5.0F, pillY + 3.0F, alpha(0x8A98B0, 220 * visible));
        }
    }

    /**
     * The server's icon as the game draws it: the bytes the answer carried, read as a 64 by 64 picture into a
     * texture of the game's. Nothing is drawn for a server that sent none.
     */
    private Icon icon(ServerData data) {
        byte[] bytes = data.getIconBytes();
        if (bytes == null) {
            return null;
        }
        Icon icon = icons.computeIfAbsent(data.ip, ip -> new Icon());
        if (!Arrays.equals(bytes, icon.bytes)) {
            icon.bytes = bytes;
            icon.shown = false;
            try (ByteArrayInputStream in = new ByteArrayInputStream(bytes); NativeImage image = NativeImage.read(in)) {
                if (image.getWidth() == ICON_SIZE && image.getHeight() == ICON_SIZE) {
                    if (icon.texture == null) {
                        icon.texture = FaviconTexture.forServer(minecraft.getTextureManager(), data.ip);
                    }
                    icon.texture.upload(image);
                    icon.shown = true;
                }
            } catch (Exception e) {
                // A broken icon is left out, as the game's list leaves it out.
                icon.shown = false;
            }
        }
        return icon;
    }

    private boolean drawBar(GuiGraphics graphics, int mouseX, int mouseY, double seconds, float visible) {
        boolean pointing = false;
        float y = barY();
        for (int i = 0; i < bar.length; i++) {
            Bar b = bar[i];
            boolean on = enabled(b.act());
            boolean over = on && inside(mouseX, mouseY, b.x(), y, b.width(), BAR_HEIGHT);
            barHovers[i].step(over ? 1.0 : 0.0, seconds);
            button(graphics, b.x(), y, b.width(), BAR_HEIGHT, b.label(), on, barHovers[i].get(), visible, b.act() == Act.JOIN);
            pointing |= over;
        }
        return pointing;
    }

    @Override
    public void renderBackground(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.renderBackground(graphics, mouseX, mouseY, partialTick);
    }

    // ---- input -------------------------------------------------------------------------------------

    private void click() {
        SoundManager sounds = minecraft.getSoundManager();
        sounds.play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0F));
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        if (event.button() != 0) {
            return super.mouseClicked(event, doubleClick);
        }
        double mx = event.x();
        double my = event.y();
        if (inside(mx, my, Style8ServerGrid.MARGIN, HEAD_Y, BACK_WIDTH, BACK_HEIGHT)) {
            click();
            onClose();
            return true;
        }
        Style8ServerGrid.Layout grid = Style8ServerGrid.layout(width, height);
        int pages = Style8ServerGrid.pages(items.size(), grid.perPage());
        float pageX = width - Style8ServerGrid.MARGIN - PAGER_WIDTH;
        float nextX = pageX + PAGER_WIDTH - PAGER_BUTTON;
        if (page > 0 && inside(mx, my, pageX, HEAD_Y, PAGER_BUTTON, PAGER_BUTTON)) {
            page--;
            click();
            return true;
        }
        if (page < pages - 1 && inside(mx, my, nextX, HEAD_Y, PAGER_BUTTON, PAGER_BUTTON)) {
            page++;
            click();
            return true;
        }
        int first = page * grid.perPage();
        int last = Math.min(items.size(), first + grid.perPage());
        for (int i = first; i < last; i++) {
            int slot = i - first;
            if (inside(mx, my, grid.cardX(slot % grid.cols()), grid.cardY(slot / grid.cols()), grid.cardWidth(), grid.cardHeight())) {
                click();
                long now = Util.getMillis();
                Item item = items.get(i);
                if (item.key().equals(selected) && (doubleClick || now - lastClick < DOUBLE_CLICK_MS)) {
                    join(item);
                } else {
                    selected = item.key();
                    lastClick = now;
                }
                return true;
            }
        }
        for (Bar b : bar) {
            if (enabled(b.act()) && inside(mx, my, b.x(), barY(), b.width(), BAR_HEIGHT)) {
                click();
                run(b.act());
                return true;
            }
        }
        return super.mouseClicked(event, doubleClick);
    }

    @Override
    public boolean keyPressed(KeyEvent event) {
        Style8ServerGrid.Layout grid = Style8ServerGrid.layout(width, height);
        int key = event.key();
        int index = selected == null ? -1 : indexOf(selected);
        int step = switch (key) {
            case GLFW.GLFW_KEY_LEFT -> -1;
            case GLFW.GLFW_KEY_RIGHT -> 1;
            case GLFW.GLFW_KEY_UP -> -grid.cols();
            case GLFW.GLFW_KEY_DOWN -> grid.cols();
            default -> 0;
        };
        if (step != 0) {
            int next = Style8ServerGrid.move(index, step, items.size());
            if (next >= 0) {
                selected = items.get(next).key();
                page = Style8ServerGrid.pageOf(next, grid.perPage());
            }
            return true;
        }
        Item item = chosen();
        if (item != null && (key == GLFW.GLFW_KEY_ENTER || key == GLFW.GLFW_KEY_KP_ENTER)) {
            join(item);
            return true;
        }
        if (item != null && !item.isLan() && (key == GLFW.GLFW_KEY_DELETE || key == GLFW.GLFW_KEY_BACKSPACE)) {
            delete(item);
            return true;
        }
        return super.keyPressed(event);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        int pages = Style8ServerGrid.pages(items.size(), Style8ServerGrid.layout(width, height).perPage());
        if (scrollY > 0 && page > 0) {
            page--;
        } else if (scrollY < 0 && page < pages - 1) {
            page++;
        }
        return true;
    }

    // ---- what the buttons do: the game's own screens -------------------------------------------------

    private void run(Act act) {
        Item item = chosen();
        switch (act) {
            case JOIN -> join(item);
            case DIRECT -> direct();
            case ADD -> add();
            case EDIT -> edit(item);
            case DELETE -> delete(item);
            case REFRESH -> reopen();
        }
    }

    private void join(Item item) {
        if (item == null) {
            return;
        }
        if (item.isLan()) {
            item.entry().join();
        } else {
            vanilla.join(item.data());
        }
    }

    /** Opens the list again from the file: new questions to every server, and any change shows. */
    private void reopen() {
        minecraft.setScreen(new JoinMultiplayerScreen(vanilla.lastScreen));
    }

    private void add() {
        ServerData data = new ServerData(Component.translatable("selectServer.defaultName").getString(), "", ServerData.Type.OTHER);
        minecraft.setScreen(new ManageServerScreen(this, Component.translatable("manageServer.add.title"), confirmed -> {
            if (confirmed) {
                vanilla.getServers().add(data, false);
                vanilla.getServers().save();
                reopen();
            } else {
                minecraft.setScreen(this);
            }
        }, data));
    }

    private void edit(Item item) {
        if (item == null || item.isLan()) {
            return;
        }
        ServerData data = item.data();
        ServerData copy = new ServerData(data.name, data.ip, ServerData.Type.OTHER);
        copy.copyFrom(data);
        minecraft.setScreen(new ManageServerScreen(this, Component.translatable("manageServer.edit.title"), confirmed -> {
            if (confirmed) {
                data.name = copy.name;
                data.ip = copy.ip;
                data.copyFrom(copy);
                vanilla.getServers().save();
                reopen();
            } else {
                minecraft.setScreen(this);
            }
        }, copy));
    }

    private void delete(Item item) {
        if (item == null || item.isLan()) {
            return;
        }
        ServerData data = item.data();
        minecraft.setScreen(new ConfirmScreen(confirmed -> {
            if (confirmed) {
                vanilla.getServers().remove(data);
                vanilla.getServers().save();
                selected = null;
                reopen();
            } else {
                minecraft.setScreen(this);
            }
        }, Component.translatable("selectServer.deleteQuestion"),
            Component.translatable("selectServer.deleteWarning", data.name),
            Component.translatable("selectServer.deleteButton"), CommonComponents.GUI_CANCEL));
    }

    private void direct() {
        ServerData data = new ServerData(Component.translatable("selectServer.defaultName").getString(), "", ServerData.Type.OTHER);
        minecraft.setScreen(new DirectJoinServerScreen(this, confirmed -> {
            if (confirmed) {
                ServerList list = vanilla.getServers();
                ServerData existing = list.get(data.ip);
                if (existing == null) {
                    list.add(data, true);
                    list.save();
                    vanilla.join(data);
                } else {
                    vanilla.join(existing);
                }
            } else {
                minecraft.setScreen(this);
            }
        }, data));
    }
}
