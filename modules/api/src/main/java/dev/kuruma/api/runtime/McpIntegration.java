package dev.kuruma.api.runtime;

import dev.kuruma.api.feature.FeatureCatalog;
import java.util.function.BooleanSupplier;

/** Optional local Model Context Protocol endpoint attached to the running client. */
public interface McpIntegration extends AutoCloseable {

    /** Fabric entrypoint key for this integration. */
    String ENTRYPOINT = "kuruma:mcp";

    /** Supplies the ready catalog and its configuration write status, for use on the client thread. */
    void start(FeatureCatalog features, BooleanSupplier writableConfig);

    /** Stops accepting work before the composition root saves and shuts down the runtime. */
    @Override
    void close();
}
