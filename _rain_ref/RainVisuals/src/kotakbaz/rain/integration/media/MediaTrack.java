package kotakbaz.rain.integration.media;

import java.awt.image.BufferedImage;

public record MediaTrack(
        String title,
        String artist,
        BufferedImage artwork,
        long position,
        long duration,
        boolean playing) {
    public String getTitle() {
        return title;
    }

    public String getArtist() {
        return artist;
    }

    public BufferedImage getArtwork() {
        return artwork;
    }

    public long getPosition() {
        return position;
    }

    public long getDuration() {
        return duration;
    }

    public boolean getPlaying() {
        return playing;
    }
}
