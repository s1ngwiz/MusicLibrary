import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        MusicLibrary library = new MusicLibrary();

        Artist queen = new Artist("Queen");
        Album nightAtOpera = new Album("A Night at the Opera", queen, 1975);
        Track bohemian = new Track("Bohemian Rhapsody", queen, nightAtOpera, 355, "Rock");
        Track loveOfMyLife = new Track("Love of My Life", queen, nightAtOpera, 219, "Ballad");

        library.addTrack(bohemian);
        library.addTrack(loveOfMyLife);

        System.out.println("--- Поиск по артисту 'Queen' ---");
        System.out.println(library.searchByArtist("Queen"));

        System.out.println("\n--- Обычный плейлист ---");
        library.createPlaylist("My Favorites");
        library.addTrackToPlaylist(bohemian.getId(), "My Favorites");
        Playlist myPlaylist = library.getPlaylist("My Favorites");
        if (myPlaylist != null) {
            System.out.println("Треки: " + myPlaylist.getTracks());
        }

        System.out.println("\n--- Умный плейлист (треки длиннее 5 минут) ---");
        LongSongsPlaylist longSongs = new LongSongsPlaylist("Long Songs (>5 min)", library.getAllTracks(), 300);
        System.out.println("Треки: " + longSongs.getTracks());
    }
}