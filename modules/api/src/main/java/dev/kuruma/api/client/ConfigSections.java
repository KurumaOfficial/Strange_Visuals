package dev.kuruma.api.client;

/** Registers independent client config data during feature installation. */
public interface ConfigSections {

    /** Claims the section's key and applies any already-loaded data. */
    void register(ConfigSection section);
}
