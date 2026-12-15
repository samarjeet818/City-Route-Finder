import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Graph {
    private final Map<String, ArrayList<Edge>> adjacencyList;

    public Graph() {
        adjacencyList = new LinkedHashMap<>();
    }

    public void addLocation(String location) {
        if (location == null || location.trim().isEmpty()) {
            throw new IllegalArgumentException("Location name must not be empty");
        }
        adjacencyList.putIfAbsent(location, new ArrayList<>());
    }

    public void addRoad(String firstLocation, String secondLocation, double distanceKm) {
        if (distanceKm < 0.0 || !Double.isFinite(distanceKm)) {
            throw new IllegalArgumentException("Road distance must be non-negative and finite");
        }
        if (!adjacencyList.containsKey(firstLocation) || !adjacencyList.containsKey(secondLocation)) {
            throw new IllegalArgumentException("Both locations must be added before their road");
        }

        adjacencyList.get(firstLocation).add(new Edge(secondLocation, distanceKm));
        adjacencyList.get(secondLocation).add(new Edge(firstLocation, distanceKm));
    }

    public List<Edge> getNeighbours(String location) {
        List<Edge> neighbours = adjacencyList.get(location);
        if (neighbours == null) {
            throw new IllegalArgumentException("Unknown location: " + location);
        }
        return new ArrayList<>(neighbours);
    }

    public List<String> getLocations() {
        return new ArrayList<>(adjacencyList.keySet());
    }

    public boolean hasLocation(String location) {
        return adjacencyList.containsKey(location);
    }
}
