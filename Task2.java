import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class Task2 {
    private static final int INF = Integer.MAX_VALUE;

    private static class Edge {
        final int destination;
        final int cost;

        Edge(int destination, int cost) {
            this.destination = destination;
            this.cost = cost;
        }
    }

    private static class State implements Comparable<State> {
        final int city;
        final int cost;

        State(int city, int cost) {
            this.city = city;
            this.cost = cost;
        }

        @Override
        public int compareTo(State other) {
            return Integer.compare(cost, other.cost);
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter output = new PrintWriter(System.out);

        int testCount = Integer.parseInt(readLine(reader));

        for (int test = 0; test < testCount; test++) {
            int cityCount = Integer.parseInt(readLine(reader));
            Map<String, Integer> cityIndexes = new HashMap<>();
            List<List<Edge>> graph = new ArrayList<>(cityCount);

            for (int i = 0; i < cityCount; i++) {
                graph.add(new ArrayList<>());
            }

            // Store city names and map neighbor indexes to graph vertices.
            for (int i = 0; i < cityCount; i++) {
                String cityName = readLine(reader);
                cityIndexes.put(cityName, i);

                int neighborCount = Integer.parseInt(readLine(reader));
                for (int j = 0; j < neighborCount; j++) {
                    StringTokenizer tokenizer = new StringTokenizer(readLine(reader));
                    int neighbor = Integer.parseInt(tokenizer.nextToken()) - 1;
                    int cost = Integer.parseInt(tokenizer.nextToken());

                    graph.get(i).add(new Edge(neighbor, cost));
                    graph.get(neighbor).add(new Edge(i, cost));
                }
            }

            int queryCount = Integer.parseInt(readLine(reader));
            Map<Integer, int[]> distanceCache = new HashMap<>();

            for (int i = 0; i < queryCount; i++) {
                StringTokenizer tokenizer = new StringTokenizer(readLine(reader));
                int source = cityIndexes.get(tokenizer.nextToken());
                int destination = cityIndexes.get(tokenizer.nextToken());

                int[] distances = distanceCache.get(source);
                if (distances == null) {
                    distances = dijkstra(source, graph);
                    distanceCache.put(source, distances);
                }

                output.println(distances[destination]);
            }
        }

        output.flush();
    }

    private static String readLine(BufferedReader reader) throws IOException {
        String line;
        do {
            line = reader.readLine();
        } while (line != null && line.trim().isEmpty());

        if (line == null) {
            throw new IOException("Unexpected end of input");
        }
        return line.trim();
    }

    private static int[] dijkstra(int source, List<List<Edge>> graph) {
        int[] distances = new int[graph.size()];
        Arrays.fill(distances, INF);
        distances[source] = 0;

        PriorityQueue<State> queue = new PriorityQueue<>();
        queue.add(new State(source, 0));

        while (!queue.isEmpty()) {
            State current = queue.poll();

            if (current.cost != distances[current.city]) {
                continue;
            }

            for (Edge edge : graph.get(current.city)) {
                int nextCost = current.cost + edge.cost;
                if (nextCost < distances[edge.destination]) {
                    distances[edge.destination] = nextCost;
                    queue.add(new State(edge.destination, nextCost));
                }
            }
        }

        return distances;
    }
}
