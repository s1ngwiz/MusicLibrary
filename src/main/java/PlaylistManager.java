import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class PlaylistManager {
    private final Gson gson;

    public PlaylistManager() {
        this.gson = new GsonBuilder().setPrettyPrinting().create();
    }

    public void exportPlaylist(Playlist playlist, String filename) {
        if (!filename.toLowerCase().endsWith(".json")) {
            filename += ".json";
        }
        try (FileWriter writer = new FileWriter(filename)) {
            gson.toJson(playlist, writer);
        } catch (IOException e) {
            System.err.println("Error exporting playlist: " + e.getMessage());
        }
    }

    public Playlist importPlaylist(String filename) {
        try (FileReader reader = new FileReader(filename)) {
            return gson.fromJson(reader, Playlist.class);
        } catch (IOException e) {
            System.err.println("Error importing playlist: " + e.getMessage());
            return null;
        }
    }
}