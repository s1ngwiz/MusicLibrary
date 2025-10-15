import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MusicLibraryTest {
    private MusicLibrary library;
    private Track track1;
    private Artist artist1;

    @BeforeEach
    void setUp() {
        library = new MusicLibrary();
        artist1 = new Artist("Queen");
        Album album1 = new Album("A Night at the Opera", artist1, 1975);
        track1 = new Track("Bohemian Rhapsody", artist1, album1, 355, "Rock");

        library.addTrack(track1);
    }

    @Test
    void testAddAndGetTrack() {
        Track foundTrack = library.getTrackById(track1.getId());
        assertEquals(track1, foundTrack);
    }

    @Test
    void testSearchByArtist() {
        List<Track> results = library.searchByArtist("Queen");
        assertEquals(1, results.size());
        assertTrue(results.contains(track1));
    }

    @Test
    void testSearchByYear() {
        List<Track> results = library.searchByYear(1975);
        assertEquals(1, results.size());
        assertTrue(results.contains(track1));
    }

    @Test
    void testCreateAndGetPlaylist() {
        library.createPlaylist("Rock Classics");
        Playlist playlist = library.getPlaylist("Rock Classics");
        assertNotNull(playlist);
        assertEquals("Rock Classics", playlist.getName());
    }
}