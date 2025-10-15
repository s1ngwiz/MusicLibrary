import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MusicLibrary {
    private final Map<String, Track> allTracks = new HashMap<>();
    private final Map<String, Playlist> allPlaylists = new HashMap<>();

    public void addTrack(Track track) {
        if (track != null) {
            allTracks.put(track.getId(), track);
        }
    }

    public void createPlaylist(String name) {
        if (name != null && !name.isBlank() && !allPlaylists.containsKey(name)) {
            allPlaylists.put(name, new Playlist(name));
        }
    }

    public Playlist getPlaylist(String name) {
        return allPlaylists.get(name);
    }

    public Track getTrackById(String id) {
        return allTracks.get(id);
    }

    public Collection<Track> getAllTracks() {
        return new ArrayList<>(allTracks.values());
    }

    public void addTrackToPlaylist(String trackId, String playlistName) {
        Track track = getTrackById(trackId);
        Playlist playlist = getPlaylist(playlistName);
        if (track != null && playlist != null) {
            playlist.addTrack(track);
        }
    }

    public List<Track> searchByArtist(String artistName) {
        List<Track> results = new ArrayList<>();
        for (Track track : allTracks.values()) {
            if (track.getArtist().getName().equalsIgnoreCase(artistName)) {
                results.add(track);
            }
        }
        return results;
    }

    public List<Track> searchByYear(int year) {
        List<Track> results = new ArrayList<>();
        for (Track track : allTracks.values()) {
            if (track.getAlbum().getReleaseYear() == year) {
                results.add(track);
            }
        }
        return results;
    }
}