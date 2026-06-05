import java.util.*;

public class SmartTrafficNavigation {

    static class Edge {
        String destination;
        int distance;
        String traffic;

        Edge(String destination, int distance, String traffic) {
            this.destination = destination;
            this.distance = distance;
            this.traffic = traffic;
        }

        int getEffectiveDistance() {
            switch (traffic.toLowerCase()) {
                case "high":
                    return distance + 10;
                case "medium":
                    return distance + 5;
                default:
                    return distance;
            }
        }
    }

    static Map<String, List<Edge>> graph = new HashMap<>();

    static void addRoad(String source,
                        String destination,
                        int distance,
                        String traffic) {

        graph.putIfAbsent(source, new ArrayList<>());
        graph.putIfAbsent(destination, new ArrayList<>());

        graph.get(source).add(
                new Edge(destination, distance, traffic));

        graph.get(destination).add(
                new Edge(source, distance, traffic));
    }

    static void shortestPath(String start, String end) {

        Map<String, Integer> dist = new HashMap<>();
        Map<String, String> previous = new HashMap<>();

        for (String city : graph.keySet()) {
            dist.put(city, Integer.MAX_VALUE);
        }

        dist.put(start, 0);

        PriorityQueue<String> pq =
                new PriorityQueue<>(
                        Comparator.comparingInt(dist::get));

        pq.add(start);

        while (!pq.isEmpty()) {

            String current = pq.poll();

            for (Edge edge : graph.get(current)) {

                int newDistance =
                        dist.get(current)
                                + edge.getEffectiveDistance();

                if (newDistance < dist.get(edge.destination)) {

                    dist.put(edge.destination,
                            newDistance);

                    previous.put(edge.destination,
                            current);

                    pq.add(edge.destination);
                }
            }
        }

        System.out.println("\n==============================");
        System.out.println(" BEST ROUTE FOUND ");
        System.out.println("==============================");

        List<String> path = new ArrayList<>();

        for (String at = end;
             at != null;
             at = previous.get(at)) {

            path.add(at);
        }

        Collections.reverse(path);

        System.out.println("Route : "
                + String.join(" -> ", path));

        System.out.println("Estimated Cost : "
                + dist.get(end));

        System.out.println("==============================");
    }

    static void displayRoads() {

        System.out.println("\nCITY ROAD NETWORK");

        for (String city : graph.keySet()) {

            System.out.println("\n" + city + " connected to:");

            for (Edge e : graph.get(city)) {

                System.out.println(
                        " -> " + e.destination
                                + " | Distance: "
                                + e.distance
                                + " km"
                                + " | Traffic: "
                                + e.traffic);
            }
        }
    }

    public static void main(String[] args) {
        addRoad("Mumbai", "Jaipur", 1150, "Medium");
addRoad("Jaipur", "Delhi", 280, "Low");
addRoad("Delhi", "Lucknow", 550, "Medium");
addRoad("Lucknow", "Patna", 530, "Low");
addRoad("Patna", "Ranchi", 330, "Medium");
addRoad("Ranchi", "Kolkata", 410, "Low");
addRoad("Kolkata", "Bhubaneswar", 440, "Medium");
addRoad("Bhubaneswar", "Raipur", 530, "Low");
addRoad("Raipur", "Hyderabad", 560, "Medium");
addRoad("Hyderabad", "Bengaluru", 570, "Low");
addRoad("Bengaluru", "Chennai", 350, "Medium");
addRoad("Chennai", "Thiruvananthapuram", 730, "Low");
       

        Scanner sc = new Scanner(System.in);

        System.out.println("=================================");
        System.out.println(" SMART TRAFFIC NAVIGATION SYSTEM ");
        System.out.println("=================================");

        displayRoads();

        System.out.print("\nEnter Start Location: ");
        String start = sc.next();

        System.out.print("Enter Destination: ");
        String end = sc.next();

        shortestPath(start, end);
    }
}