package kotakbaz.rain.integration.media;

import java.io.IOException;

public record MediaSession(String owner, MediaTrack media, Controls controls) {
    public enum Action {
        NEXT,
        PREVIOUS,
        PLAY_PAUSE
    }

    @FunctionalInterface
    public interface Controls {
        void send(Action action) throws IOException;
    }

    public MediaTrack getMedia() {
        return media;
    }

    public void next() throws IOException {
        controls.send(Action.NEXT);
    }

    public void previous() throws IOException {
        controls.send(Action.PREVIOUS);
    }

    public void playPause() throws IOException {
        controls.send(Action.PLAY_PAUSE);
    }
}
