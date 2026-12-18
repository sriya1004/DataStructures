package hotelrestaurant;

import java.util.*;

public class LocationGraph {

    private Map<String, List<Edge>> graph = new HashMap<>();

    class Edge {
        String destination;
        double distance;

        Edge(String destination, double distance) {
            this.destination = destination;
            this.distance = distance;
        }
    }

    class Node implements Comparable<Node> {
        String location;
        double distance;

        Node(String location, double distance) {
            this.location = location;
            this.distance = distance;
        }

        public int compareTo(Node other) {
            return Double.compare(this.distance, other.distance);
        }
    }

    public void addLocation(String location) {
        graph.putIfAbsent(location.toLowerCase(),
                          new ArrayList<>());
    }

    public void addConnection(String source,
                              String destination,
                              double distance) {

        if (distance <= 0) {
            System.out.println("Distance must be positive.");
            return;
        }

        addLocation(source);
        addLocation(destination);

        source = source.toLowerCase();
        destination = destination.toLowerCase();

        updateEdge(source, destination, distance);
        updateEdge(destination, source, distance);

        System.out.println("Location connection added!");
    }

    private void updateEdge(String source, String destination,
                            double distance) {
        List<Edge> edges = graph.get(source);

        edges.removeIf(e -> e.destination.equals(destination));
        edges.add(new Edge(destination, distance));
    }

    public void displayLocations() {
        System.out.println("\n--- Location Connections ---");

        for (String location : graph.keySet()) {
            System.out.print(location + " -> ");

            for (Edge edge : graph.get(location)) {
                System.out.print(edge.destination +
                    " (" + edge.distance + " km), ");
            }

            System.out.println();
        }
    }

    public void shortestPath(String start, String end) {

        start = start.toLowerCase();
        end = end.toLowerCase();

        if (!graph.containsKey(start) || !graph.containsKey(end)) {
            System.out.println("Location not found!");
            return;
        }

        Map<String, Double> distances = new HashMap<>();
        Map<String, String> previous = new HashMap<>();

        PriorityQueue<Node> pq = new PriorityQueue<>();

        for (String location : graph.keySet()) {
            distances.put(location, Double.POSITIVE_INFINITY);
        }

        distances.put(start, 0.0);
        pq.add(new Node(start, 0));

        while (!pq.isEmpty()) {

            Node current = pq.poll();

            if (current.distance > distances.get(current.location)) {
                continue;
            }

            if (current.location.equals(end)) {
                break;
            }

            for (Edge edge : graph.get(current.location)) {

                double newDistance =
                    current.distance + edge.distance;

                if (newDistance < distances.get(edge.destination)) {

                    distances.put(edge.destination, newDistance);

                    previous.put(edge.destination, current.location);

                    pq.add(new Node(edge.destination, newDistance));
                }
            }
        }

        if (distances.get(end) == Double.POSITIVE_INFINITY) {
            System.out.println("No route available!");
            return;
        }

        List<String> path = new ArrayList<>();
        String current = end;

        while (current != null) {
            path.add(current);
            current = previous.get(current);
        }

        Collections.reverse(path);

        System.out.println("\nShortest Route: " +
                           String.join(" -> ", path));

        System.out.println("Total Distance: " +
                           distances.get(end) + " km");
    }
}