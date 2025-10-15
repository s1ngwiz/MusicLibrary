import java.util.Comparator;

public class SortByPopularity implements Comparator<Track> {
    @Override
    public int compare(Track t1, Track t2) {
        return Integer.compare(t2.getPlayCount(), t1.getPlayCount());
    }
}