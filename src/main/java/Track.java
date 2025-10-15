import java.time.LocalDateTime;
import java.util.Objects;

public class Track implements Comparable<Track> {
    private static long idCounter = 0;

    private final String id;
    private String title;
    private Artist artist;
    private Album album;
    private int durationInSeconds;
    private String genre;
    private int playCount;
    private final LocalDateTime dateAdded;

    public Track(String title, Artist artist, Album album, int durationInSeconds, String genre) {
        this.id = String.valueOf(idCounter++);
        this.title = title;
        this.artist = artist;
        this.album = album;
        this.durationInSeconds = durationInSeconds;
        this.genre = genre;
        this.playCount = 0;
        this.dateAdded = LocalDateTime.now();
    }

    public void incrementPlayCount() {
        this.playCount++;
    }

    public int getPlayCount() {
        return playCount;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public Artist getArtist() {
        return artist;
    }

    public Album getAlbum() {
        return album;
    }

    public int getDurationInSeconds() {
        return durationInSeconds;
    }

    public String getGenre() {
        return genre;
    }

    public LocalDateTime getDateAdded() {
        return dateAdded;
    }

    @Override
    public int compareTo(Track other) {
        return this.title.compareTo(other.title);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Track track = (Track) o;
        return Objects.equals(id, track.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return title + " - " + artist.getName();
    }
}