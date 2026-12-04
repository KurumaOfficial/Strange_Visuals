package dev.kuruma.features.client.presence;

import java.io.IOException;

/** Opens a transport to a running chat application. */
@FunctionalInterface
public interface IpcConnector {

    /**
     * @return a connected transport
     * @throws IOException if no chat application is listening
     */
    IpcTransport open() throws IOException;
}
