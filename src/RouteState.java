public class RouteState implements Comparable<RouteState> {
    private final String location;
    private final double distanceKm;

    public RouteState(String location, double distanceKm) {
        this.location = location;
        this.distanceKm = distanceKm;
    }

    public String getLocation() {
        return location;
    }

    public double getDistanceKm() {
        return distanceKm;
    }

    @Override
    public int compareTo(RouteState other) {
        return Double.compare(distanceKm, other.distanceKm);
    }
}
