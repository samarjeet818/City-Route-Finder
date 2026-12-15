# City Route Finder

## Repository Guide

Java source files are grouped in `src/`. The synopsis and project documentation remain at the repository root.

| File | Purpose |
| --- | --- |
| [src/CityRouteFinder.java](src/CityRouteFinder.java) | Console menu, sample city network, input validation, and result display |
| [src/Graph.java](src/Graph.java), [src/Edge.java](src/Edge.java) | Weighted graph and road connections |
| [src/Dijkstra.java](src/Dijkstra.java), [src/RouteState.java](src/RouteState.java), [src/RouteResult.java](src/RouteResult.java) | Shortest-path calculation and route result |
| [src/TestRoutes.java](src/TestRoutes.java) | Seven checks for required scenarios |
| [DSA_Project.pdf](DSA_Project.pdf) | Project synopsis and design |
| [README.md](README.md) | Project details and run instructions |
| [.gitignore](.gitignore) | Excludes compiled Java and IDE files from Git |

## Project Information

- **Student:** Samarjeet Singh
- **University:** Rungta International Skills University
- **Course:** Object Oriented Programming with Java
- **Course Code:** RU-200-01-00029
- **Project Number:** 88
- **Project Guide:** Mr. Santanu Sasmal

## Overview

City Route Finder is a Java console program that calculates the minimum-distance route between two locations in a small, predefined city road network. It models locations and roads as a weighted graph and uses Dijkstra's shortest-path algorithm to calculate a route.

The program uses predefined sample distances stored locally. They are for demonstration and are not verified real-world measurements. The application does not use live maps, GPS, traffic data, or external services.

## Problem Statement

When several roads connect two locations, comparing each possible route manually can be slow and may miss a shorter route. City Route Finder calculates the route with the lowest total distance between valid locations in its predefined network.

## Objectives

- Represent city locations and roads with a weighted graph.
- Accept a source and destination by menu number or complete location name.
- Find a minimum-distance route using Dijkstra's algorithm and a priority queue.
- Display the ordered route and total distance in kilometres.
- Handle invalid locations, identical endpoints, and unreachable destinations.

## City Network

Locations appear in this order:

1. Central Bus Stand
2. Railway Station
3. Market Square
4. College Junction
5. City Hospital
6. City Park
7. Airport Crossing

The network contains these two-way roads:

| Road connection | Distance |
| --- | ---: |
| Central Bus Stand — Railway Station | 4 km |
| Central Bus Stand — Market Square | 3 km |
| Market Square — College Junction | 2 km |
| Railway Station — College Junction | 5 km |
| Railway Station — City Hospital | 3 km |
| City Hospital — City Park | 4 km |
| College Junction — City Park | 3 km |
| Market Square — City Park | 8 km |
| College Junction — Airport Crossing | 6 km |
| City Park — Airport Crossing | 4 km |

## Technologies and Concepts

- Java 17 or later
- Object-oriented programming
- Weighted graph and adjacency list
- Dijkstra's shortest-path algorithm
- `PriorityQueue` and `Comparable`
- `HashMap`, `LinkedHashMap`, and `ArrayList`
- `Scanner` for console input

## Graph and Algorithm

Each location is a graph vertex. Each road is an edge weighted by its distance in kilometres. The adjacency list stores the outgoing roads for each location. Since roads are two-way, each road is stored in both locations' neighbour lists.

Dijkstra's algorithm starts the source at distance 0 and all other locations at infinity. It repeatedly removes the candidate with the smallest known distance from a min-priority queue. For each neighbouring road, it checks whether the new total is shorter; if so, it updates that location's distance and predecessor and adds the improved candidate to the queue. Once the destination is reached at its current best distance, predecessor links reconstruct the route.

For Central Bus Stand to City Park, the calculated minimum route is Central Bus Stand → Market Square → College Junction → City Park, with a total distance of 3 + 2 + 3 = 8 km.

## Main Classes

- **CityRouteFinder:** Builds the sample network, displays the menu, reads and validates locations, and prints the result.
- **Graph:** Stores locations and two-way roads in an adjacency list.
- **Edge:** Represents a neighbouring location and the distance of its road.
- **Dijkstra:** Finds a minimum-distance path and reconstructs it using predecessor records.
- **RouteState:** Stores one location and cumulative distance for the priority queue; `Comparable` orders smaller distances first.
- **RouteResult:** Carries the route, total distance, and reachability status to the main program.
- **TestRoutes:** Runs seven checks and reports PASS or FAIL for each.

## Compile and Run

Open a terminal in the project folder and compile the Java files:

```text
javac src/*.java
java -cp src CityRouteFinder
```

Enter a source and destination using either the menu number or the complete location name. Names are matched without regard to capitalization, and surrounding spaces are ignored.

To run the tests:

```text
java -cp src TestRoutes
```

## Example Run

```text
===== CITY ROUTE FINDER =====

1. Central Bus Stand
2. Railway Station
3. Market Square
4. College Junction
5. City Hospital
6. City Park
7. Airport Crossing

Enter source (name or number): 1

Enter destination (name or number): 6

Shortest route:
Central Bus Stand -> Market Square -> College Junction -> City Park

Total distance: 8.0 km
```

## Testing

`TestRoutes.java` checks the valid 8 km route, the same-location case, invalid source validation, a destination in a disconnected graph, selection of a lower-cost alternative, rejection of a negative road distance, and a pair of equal-cost paths.

## Complexity

- **Time:** O((V + E) log V), using an adjacency list and a binary min-heap.
- **Space:** O(V + E) for the graph, distance table, predecessor table, and priority-queue entries.

Here, V is the number of locations and E is the number of road connections.

## Limitations

- The graph contains only the predefined sample locations and distances.
- The distances are illustrative and are not verified real-world measurements.
- The result minimises distance only; it does not consider travel time, traffic, tolls, road conditions, or turn restrictions.
- A disconnected destination has no route.
- Dijkstra's algorithm requires non-negative road distances; the graph rejects negative values.

## Future Scope

Possible future work, subject to approval, includes using a verified larger road dataset, adding a graphical interface, or evaluating other route criteria with an appropriately designed weight model and algorithm. Any map or live-data integration would be a separate project phase.
