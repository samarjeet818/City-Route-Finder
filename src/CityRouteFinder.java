import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CityRouteFinder {
    public static void main(String[] args) {
        Graph cityGraph = buildCityGraph();
        Scanner scanner = new Scanner(System.in);

        System.out.println("===== CITY ROUTE FINDER =====");
        System.out.println();
        printLocations(cityGraph.getLocations());

        String sourceInput = readLocations(scanner, "Enter source (name or number): ");
        String source = findLocation(sourceInput, cityGraph.getLocations());
        if (source == null) {
            System.out.println("Invalid source location");
            return;
        }

        System.out.println();
        String destinationInput = readLocations(scanner, "Enter destination (name or number): ");
        String destination = findLocation(destinationInput, cityGraph.getLocations());
        if (destination == null) {
            System.out.println("Invalid destination location");
            return;
        }

        Dijkstra dijkstra = new Dijkstra(cityGraph);
        RouteResult result = dijkstra.shortestPath(source, destination);
        printResult(result);
    }

    static Graph buildCityGraph() {
        Graph cityGraph = new Graph();
        cityGraph.addLocation("Central Bus Stand");
        cityGraph.addLocation("Railway Station");
        cityGraph.addLocation("Market Square");
        cityGraph.addLocation("College Junction");
        cityGraph.addLocation("City Hospital");
        cityGraph.addLocation("City Park");
        cityGraph.addLocation("Airport Crossing");

        cityGraph.addRoad("Central Bus Stand", "Railway Station", 4.0);
        cityGraph.addRoad("Central Bus Stand", "Market Square", 3.0);
        cityGraph.addRoad("Market Square", "College Junction", 2.0);
        cityGraph.addRoad("Railway Station", "College Junction", 5.0);
        cityGraph.addRoad("Railway Station", "City Hospital", 3.0);
        cityGraph.addRoad("City Hospital", "City Park", 4.0);
        cityGraph.addRoad("College Junction", "City Park", 3.0);
        cityGraph.addRoad("Market Square", "City Park", 8.0);
        cityGraph.addRoad("College Junction", "Airport Crossing", 6.0);
        cityGraph.addRoad("City Park", "Airport Crossing", 4.0);

        return cityGraph;
    }

    private static void printLocations(List<String> locations) {
        for (int index = 0; index < locations.size(); index++) {
            System.out.println((index + 1) + ". " + locations.get(index));
        }
        System.out.println();
    }

    static String readLocations(Scanner scanner, String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    static String findLocation(String input, List<String> locations) {
        String trimmedInput = input.trim();
        try {
            int menuNumber = Integer.parseInt(trimmedInput);
            if (menuNumber >= 1 && menuNumber <= locations.size()) {
                return locations.get(menuNumber - 1);
            }
            return null;
        } catch (NumberFormatException exception) {
            for (String location : locations) {
                if (location.equalsIgnoreCase(trimmedInput)) {
                    return location;
                }
            }
            return null;
        }
    }

    static void printResult(RouteResult result) {
        if (!result.isReachable()) {
            System.out.println("No route exists");
            return;
        }

        System.out.println();
        System.out.println("Shortest route:");
        System.out.println(String.join(" -> ", result.getPath()));
        System.out.println();
        System.out.println("Total distance: " + result.getTotalDistanceKm() + " km");
    }
}
