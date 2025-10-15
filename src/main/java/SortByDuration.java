import java.util.Comparator;

public class SortByDuration implements Comparator<Track> {
    @Override
    public int compare(Track t1, Track t2) {
        return Integer.compare(t1.getDurationInSeconds(), t2.getDurationInSeconds());
    }
}