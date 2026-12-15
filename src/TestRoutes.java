import java.util.Arrays;
import java.util.List;

public class TestRoutes {
    private static int passedTests;
    private static int failedTests;

    public static void main(String[] args) {
        testValidRoute();
        testSameLocation();
        testInvalidSource();
        testUnreachableDestination();
        testAlternativePaths();
        testNegativeDistance();
        testEqualCostPaths();

        System.out.println();
        System.out.println("Test summary: " + passedTests + " passed, " + failedTests + " failed");
        if (failedTests > 0) {
            System.exit(1);
        }
    }

    private static void testValidRoute() {
        Graph graph = CityRouteFinder.buildCityGraph();
        RouteResult result = new Dijkstra(graph).shortestPath("Central Bus Stand", "City Park");
        List<String> expectedPath = Arrays.asList(
                "Central Bus Stand", "Market Square", "College Junction", "City Park");
        check("Valid route", result.isReachable()
                && result.getTotalDistanceKm() == 8.0
                && result.getPath().equals(expectedPath));
    }

    private static void testSameLocation() {
        Graph graph = CityRouteFinder.buildCityGraph();
        RouteResult result = new Dijkstra(graph).shortestPath("City Park", "City Park");
        check("Same location", result.isReachable()
                && result.getTotalDistanceKm() == 0.0
                && result.getPath().equals(List.of("City Park")));
    }

    private static void testInvalidSource() {
        List<String> locations = CityRouteFinder.buildCityGraph().getLocations();
        String source = CityRouteFinder.findLocation("Unknown Place", locations);
        check("Invalid source", source == null);
    }

    private static void testUnreachableDestination() {
        Graph graph = new Graph();
        graph.addLocation("Start");
        graph.addLocation("Isolated");
        RouteResult result = new Dijkstra(graph).shortestPath("Start", "Isolated");
        check("Unreachable destination", !result.isReachable()
                && result.getPath().isEmpty());
    }

    private static void testAlternativePaths() {
        Graph graph = CityRouteFinder.buildCityGraph();
        RouteResult result = new Dijkstra(graph).shortestPath("Central Bus Stand", "City Park");
        check("Alternative paths", result.isReachable()
                && result.getTotalDistanceKm() < 11.0
                && result.getTotalDistanceKm() == 8.0);
    }

    private static void testNegativeDistance() {
        Graph graph = new Graph();
        graph.addLocation("First");
        graph.addLocation("Second");
        boolean rejected = false;
        try {
            graph.addRoad("First", "Second", -1.0);
        } catch (IllegalArgumentException exception) {
            rejected = true;
        }
        check("Negative distance", rejected
                && graph.getNeighbours("First").isEmpty()
                && graph.getNeighbours("Second").isEmpty());
    }

    private static void testEqualCostPaths() {
        Graph graph = new Graph();
        graph.addLocation("Start");
        graph.addLocation("North");
        graph.addLocation("South");
        graph.addLocation("Finish");
        graph.addRoad("Start", "North", 2.0);
        graph.addRoad("North", "Finish", 2.0);
        graph.addRoad("Start", "South", 2.0);
        graph.addRoad("South", "Finish", 2.0);

        RouteResult result = new Dijkstra(graph).shortestPath("Start", "Finish");
        boolean isMinimumRoute = result.getPath().equals(List.of("Start", "North", "Finish"))
                || result.getPath().equals(List.of("Start", "South", "Finish"));
        check("Equal-cost paths", result.isReachable()
                && result.getTotalDistanceKm() == 4.0
                && isMinimumRoute);
    }

    private static void check(String testName, boolean condition) {
        if (condition) {
            passedTests++;
            System.out.println("PASS: " + testName);
        } else {
            failedTests++;
            System.out.println("FAIL: " + testName);
        }
    }
}
