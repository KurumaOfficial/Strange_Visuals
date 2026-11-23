package dev.kuruma.api.client;

import dev.kuruma.api.setting.SelectOption;
import java.util.List;

/** The client's display name and the choices available in the appearance settings. */
public interface ClientBranding {

    String DEFAULT_ID = "kuruma";
    String DEFAULT_NAME = "Kuruma";

    String name();

    String selectedId();

    List<SelectOption> options();

    /** Selects an installed option by its stable id. */
    void select(String id);
}
