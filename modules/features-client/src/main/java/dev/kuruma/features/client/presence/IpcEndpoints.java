package dev.kuruma.features.client.presence;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.UnaryOperator;

/** Where the chat application listens, and the connector that tries each place in turn. */
public final class IpcEndpoints {

    /** The application takes the first free number from 0 to 9. */
    static final int SLOTS = 10;
    private static final String NAME = "discord-ipc-";
    private static final String PIPE = "\\\\?\\pipe\\" + NAME;

    private IpcEndpoints() {
    }

    /** The connector for the operating software the game runs on. */
    public static IpcConnector forThisMachine() {
        boolean windows = System.getProperty("os.name", "").toLowerCase(Locale.ROOT).startsWith("windows");
        return windows ? IpcEndpoints::openPipe : () -> openSocket(unixSockets(System::getenv));
    }

    /**
     * The socket files to try on Linux and macOS, most likely first: the runtime folder (also where the
     * Flatpak and Snap builds keep theirs, in a folder of their own), then the temporary folders.
     */
    static List<Path> unixSockets(UnaryOperator<String> environment) {
        List<Path> folders = new ArrayList<>();
        String runtime = environment.apply("XDG_RUNTIME_DIR");
        if (runtime != null && !runtime.isBlank()) {
            folders.add(Path.of(runtime));
            folders.add(Path.of(runtime, "app", "com.discordapp.Discord"));
            folders.add(Path.of(runtime, "snap.discord"));
        }
        for (String variable : List.of("TMPDIR", "TMP", "TEMP")) {
            String value = environment.apply(variable);
            if (value != null && !value.isBlank()) {
                folders.add(Path.of(value));
            }
        }
        folders.add(Path.of("/tmp"));
        List<Path> sockets = new ArrayList<>();
        for (Path folder : folders) {
            for (int slot = 0; slot < SLOTS; slot++) {
                Path socket = folder.resolve(NAME + slot);
                if (!sockets.contains(socket)) {
                    sockets.add(socket);
                }
            }
        }
        return sockets;
    }

    /** The pipe names to try on Windows. */
    static List<String> pipeNames() {
        List<String> names = new ArrayList<>(SLOTS);
        for (int slot = 0; slot < SLOTS; slot++) {
            names.add(PIPE + slot);
        }
        return names;
    }

    private static IpcTransport openPipe() throws IOException {
        IOException last = null;
        for (String name : pipeNames()) {
            try {
                return WindowsPipeTransport.open(name);
            } catch (IOException failure) {
                last = failure;
            }
        }
        throw new IOException("no chat application pipe is open", last);
    }

    private static IpcTransport openSocket(List<Path> candidates) throws IOException {
        IOException last = null;
        for (Path socket : candidates) {
            if (!Files.exists(socket)) {
                continue;
            }
            try {
                return UnixSocketTransport.connect(socket);
            } catch (IOException failure) {
                last = failure;
            }
        }
        throw new IOException("no chat application socket is listening", last);
    }
}
