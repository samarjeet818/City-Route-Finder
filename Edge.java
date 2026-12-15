public class Edge {
    private final String destination;
    private final double distanceKm;

    public Edge(String destination, double distanceKm) {
        if (destination == null || destination.trim().isEmpty()) {
            throw new IllegalArgumentException("Destination must not be empty");
        }
        if (distanceKm < 0.0 || !Double.isFinite(distanceKm)) {
            throw new IllegalArgumentException("Road distance must be non-negative and finite");
        }
        this.destination = destination;
        this.distanceKm = distanceKm;
    }

    public String getDestination() {
        return destination;
    }

    public double getDistanceKm() {
        return distanceKm;
    }
}
