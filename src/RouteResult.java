import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class RouteResult {
    private final List<String> path;
    private final double totalDistanceKm;

    public RouteResult(List<String> path, double totalDistanceKm) {
        this.path = Collections.unmodifiableList(new ArrayList<>(path));
        this.totalDistanceKm = totalDistanceKm;
    }

    public List<String> getPath() {
        return path;
    }

    public double getTotalDistanceKm() {
        return totalDistanceKm;
    }

    public boolean isReachable() {
        return !path.isEmpty();
    }
}
