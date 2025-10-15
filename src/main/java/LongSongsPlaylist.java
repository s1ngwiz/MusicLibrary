import java.util.Collection;

public class LongSongsPlaylist extends SmartPlaylist {
    private final int minDurationSeconds;

    public LongSongsPlaylist(String name, Collection<Track> allTracksSource, int minDurationSeconds) {
        super(name, allTracksSource);
        this.minDurationSeconds = minDurationSeconds;
    }

    @Override
    public boolean matches(Track track) {
        return track.getDurationInSeconds() > minDurationSeconds;
    }
}