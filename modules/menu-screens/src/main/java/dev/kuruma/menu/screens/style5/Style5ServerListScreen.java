package dev.kuruma.menu.screens.style5;

import dev.kuruma.api.start.StartScreenContext;
import dev.kuruma.menu.screens.ServerPolling;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.gui.screens.ConfirmScreen;
import net.minecraft.client.gui.screens.DirectJoinServerScreen;
import net.minecraft.client.gui.screens.ManageServerScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.ServerList;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;

/**
 * Style 5's server list (ADR-0278), in place of vanilla's: a card to a server with its name and message of
 * the day, the players and the ping (green) or why it cannot be reached (red), a search field, and on the
 * chosen one buttons to join, edit and delete; at the bottom direct connect, refresh and add.
 *
 * <p>The list, its saving, the pinging, the joining and the lost-connection way back are vanilla's: the
 * screen it stands in for is initialised and pings the servers, and joining is its own {@code join}. Adding
 * and editing a server, direct connect and the delete question use the game's own forms, which return here;
 * after a change the list is opened again, which is also what refreshing does. LAN games and the
 * servers' icons are not shown.
 */
final class Style5ServerListScreen extends Style5ListScreen {

    private final JoinMultiplayerScreen servers;
    private int chosen = -1;
    private int ticks;

    Style5ServerListScreen(StartScreenContext context, Screen vanilla) {
        super(context, vanilla, "startscreen.style5.servers");
        this.servers = (JoinMultiplayerScreen) vanilla;
    }

    @Override
    protected void init() {
        vanilla.init(width, height);
        super.init();
        askPending();
    }

    /**
     * The game starts the question to a server from the row it draws, and this screen draws no such rows,
     * so it asks the servers still in the state {@code INITIAL} itself (ADR-0285, as style 8's list does).
     */
    private void askPending() {
        ServerList list = servers.getServers();
        List<ServerData> all = new ArrayList<>(list.size());
        for (int i = 0; i < list.size(); i++) {
            all.add(list.get(i));
        }
        ServerPolling.askPending(servers, minecraft, all);
    }

    @Override
    protected boolean searchable() {
        return true;
    }

    @Override
    public void tick() {
        super.tick();
        askPending();
        if (++ticks % 10 == 0) {
            refresh();
        }
    }

    @Override
    protected void build(List<Row> out, String text) {
        ServerList list = servers.getServers();
        for (int i = 0; i < list.size(); i++) {
            ServerData data = list.get(i);
            if (!text.isEmpty() && !data.name.toLowerCase(Locale.ROOT).contains(text)
                && !data.ip.toLowerCase(Locale.ROOT).contains(text)) {
                continue;
            }
            int index = i;
            String detail;
            int color = 0;
            switch (data.state()) {
                case SUCCESSFUL -> {
                    int online = data.players == null ? 0 : data.players.online();
                    int max = data.players == null ? 0 : data.players.max();
                    detail = online + "/" + max + "  " + data.ping + " " + lang.get("startscreen.style5.pause.ms");
                    color = Style5Kit.ACCENT;
                }
                case INCOMPATIBLE -> {
                    detail = data.version == null ? "" : data.version.getString();
                    color = Style5Kit.DANGER;
                }
                case UNREACHABLE -> {
                    detail = lang.get("startscreen.style5.servers.offline");
                    color = Style5Kit.DANGER;
                }
                default -> detail = lang.get("startscreen.style5.servers.pinging");
            }
            String motd = data.motd == null ? "" : firstLine(data.motd.getString());
            if (motd.isEmpty() && data.state() != ServerData.State.SUCCESSFUL) {
                motd = data.ip;
            }
            List<Chip> chips = new ArrayList<>(3);
            if (index == chosen) {
                chips.add(new Chip(Glyph.PLAY, () -> servers.join(data)));
                chips.add(new Chip(Glyph.EDIT, () -> edit(index, data)));
                chips.add(new Chip(Glyph.REMOVE, () -> delete(index, data)));
            }
            out.add(new Row(data.name, detail, index == chosen, false, color, () -> {
                chosen = index;
                refresh();
            }, chips, motd.isEmpty() ? data.ip : motd));
        }
    }

    @Override
    protected String emptyText(String search) {
        return lang.get(search.isEmpty() ? "startscreen.style5.servers.empty" : "startscreen.style5.servers.nomatch");
    }

    private static String firstLine(String text) {
        int end = text.indexOf('\n');
        return (end < 0 ? text : text.substring(0, end)).trim();
    }

    @Override
    protected List<Action> actions() {
        return List.of(new Action(lang.get("startscreen.style5.servers.direct"), this::direct),
            new Action(lang.get("startscreen.style5.servers.refresh"), this::reopen),
            new Action(lang.get("startscreen.style5.servers.add"), this::add));
    }

    /** Opens the list again from the file: new pings, and any change shows. */
    private void reopen() {
        minecraft.setScreen(new JoinMultiplayerScreen(servers.lastScreen));
    }

    private void add() {
        ServerData data = new ServerData(game("selectServer.defaultName"), "", ServerData.Type.OTHER);
        minecraft.setScreen(new ManageServerScreen(this, Component.translatable("manageServer.add.title"), confirmed -> {
            if (confirmed) {
                servers.getServers().add(data, false);
                servers.getServers().save();
                reopen();
            } else {
                minecraft.setScreen(this);
            }
        }, data));
    }

    private void edit(int index, ServerData data) {
        ServerData copy = new ServerData(data.name, data.ip, ServerData.Type.OTHER);
        copy.copyFrom(data);
        minecraft.setScreen(new ManageServerScreen(this, Component.translatable("manageServer.edit.title"), confirmed -> {
            if (confirmed) {
                data.name = copy.name;
                data.ip = copy.ip;
                data.copyFrom(copy);
                servers.getServers().save();
                reopen();
            } else {
                minecraft.setScreen(this);
            }
        }, copy));
    }

    private void delete(int index, ServerData data) {
        minecraft.setScreen(new ConfirmScreen(confirmed -> {
            if (confirmed) {
                servers.getServers().remove(data);
                servers.getServers().save();
                chosen = -1;
                reopen();
            } else {
                minecraft.setScreen(this);
            }
        }, Component.translatable("selectServer.deleteQuestion"),
            Component.translatable("selectServer.deleteWarning", data.name),
            Component.translatable("selectServer.deleteButton"), CommonComponents.GUI_CANCEL));
    }

    private void direct() {
        ServerData data = new ServerData(game("selectServer.defaultName"), "", ServerData.Type.OTHER);
        minecraft.setScreen(new DirectJoinServerScreen(this, confirmed -> {
            if (confirmed) {
                ServerList list = servers.getServers();
                ServerData existing = list.get(data.ip);
                if (existing == null) {
                    list.add(data, true);
                    list.save();
                    servers.join(data);
                } else {
                    servers.join(existing);
                }
            } else {
                minecraft.setScreen(this);
            }
        }, data));
    }
}
