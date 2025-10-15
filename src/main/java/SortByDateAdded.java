import java.util.Comparator;

public class SortByDateAdded implements Comparator<Track> {
    @Override
    public int compare(Track t1, Track t2) {
        return t1.getDateAdded().compareTo(t2.getDateAdded());
    }
}