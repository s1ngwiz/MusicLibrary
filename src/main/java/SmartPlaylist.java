import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public abstract class SmartPlaylist extends Playlist {
    private final Collection<Track> allTracksSource;

    public SmartPlaylist(String name, Collection<Track> allTracksSource) {
        super(name);
        this.allTracksSource = allTracksSource;
    }

    public abstract boolean matches(Track track);

    @Override
    public List<Track> getTracks() {
        List<Track> filteredTracks = new ArrayList<>();
        for (Track track : allTracksSource) {
            if (matches(track)) {
                filteredTracks.add(track);
            }
        }
        return filteredTracks;
    }

    @Override
    public final void addTrack(Track track) {
        throw new UnsupportedOperationException("Cannot manually add tracks to a smart playlist.");
    }

    @Override
    public final void removeTrack(Track track) {
        throw new UnsupportedOperationException("Cannot manually remove tracks from a smart playlist.");
    }
}