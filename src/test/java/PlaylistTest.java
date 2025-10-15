import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PlaylistTest {
    private Playlist playlist;
    private Track track1;

    @BeforeEach
    void setUp() {
        playlist = new Playlist("My Favorites");
        Artist artist = new Artist("Test Artist");
        Album album = new Album("Test Album", artist, 2025);
        track1 = new Track("Track 1", artist, album, 180, "Rock");
    }

    @Test
    void testAddTrack() {
        playlist.addTrack(track1);
        assertEquals(1, playlist.getTracks().size());
    }

    @Test
    void testAddDuplicateTrack() {
        playlist.addTrack(track1);
        playlist.addTrack(track1);
        assertEquals(1, playlist.getTracks().size());
    }
}