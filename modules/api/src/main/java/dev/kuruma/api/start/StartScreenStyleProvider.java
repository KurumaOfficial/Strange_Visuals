package dev.kuruma.api.start;

import java.util.List;

/** A module that contributes start screen styles. Discovered through the {@link #ENTRYPOINT}. */
public interface StartScreenStyleProvider {

    String ENTRYPOINT = "kuruma:theme_start";

    List<StartScreenStyle> provideStyles();
}
