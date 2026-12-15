import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

public class Dijkstra {
    private final Graph graph;

    public Dijkstra(Graph graph) {
        if (graph == null) {
            throw new IllegalArgumentException("Graph must not be null");
        }
        this.graph = graph;
    }

    public RouteResult shortestPath(String source, String target) {
        if (!graph.hasLocation(source)) {
            throw new IllegalArgumentException("Unknown source location: " + source);
        }
        if (!graph.hasLocation(target)) {
            throw new IllegalArgumentException("Unknown destination location: " + target);
        }

        Map<String, Double> shortestDistance = new HashMap<>();
        Map<String, String> predecessor = new HashMap<>();
        for (String location : graph.getLocations()) {
            shortestDistance.put(location, Double.POSITIVE_INFINITY);
        }
        shortestDistance.put(source, 0.0);

        PriorityQueue<RouteState> priorityQueue = new PriorityQueue<>();
        priorityQueue.add(new RouteState(source, 0.0));

        while (!priorityQueue.isEmpty()) {
            RouteState currentState = priorityQueue.remove();
            String currentLocation = currentState.getLocation();
            double currentDistance = currentState.getDistanceKm();

            if (currentDistance > shortestDistance.get(currentLocation)) {
                continue;
            }
            if (currentLocation.equals(target)) {
                break;
            }

            for (Edge edge : graph.getNeighbours(currentLocation)) {
                String nextLocation = edge.getDestination();
                double newDistance = currentDistance + edge.getDistanceKm();
                if (newDistance < shortestDistance.get(nextLocation)) {
                    shortestDistance.put(nextLocation, newDistance);
                    predecessor.put(nextLocation, currentLocation);
                    priorityQueue.add(new RouteState(nextLocation, newDistance));
                }
            }
        }

        double totalDistance = shortestDistance.get(target);
        if (Double.isInfinite(totalDistance)) {
            return new RouteResult(new ArrayList<>(), totalDistance);
        }

        List<String> path = reconstructPath(source, target, predecessor);
        return new RouteResult(path, totalDistance);
    }

    private List<String> reconstructPath(String source, String target, Map<String, String> predecessor) {
        List<String> path = new ArrayList<>();
        String currentLocation = target;
        path.add(currentLocation);

        while (!currentLocation.equals(source)) {
            currentLocation = predecessor.get(currentLocation);
            if (currentLocation == null) {
                return new ArrayList<>();
            }
            path.add(currentLocation);
        }

        Collections.reverse(path);
        return path;
    }
}
