import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

public class Dijkstra {
    private static final class Candidate {
        final int vertex;
        final long distance;

        Candidate(int vertex, long distance) {
            this.vertex = vertex;
            this.distance = distance;
        }
    }

    // Each directed edge is [from, to, weight]. Vertex IDs start at zero.
    static long[] shortestDistances(int vertexCount, int[][] edges, int source) {
        if (source < 0 || source >= vertexCount) {
            throw new IllegalArgumentException("Source must be a valid vertex");
        }
        List<List<int[]>> outgoing = new ArrayList<>(vertexCount);
        for (int i = 0; i < vertexCount; i++) outgoing.add(new ArrayList<>());
        for (int[] edge : edges) {
            if (edge[2] < 0) throw new IllegalArgumentException("Weights must be nonnegative");
            outgoing.get(edge[0]).add(edge);
        }

        long[] distance = new long[vertexCount];
        Arrays.fill(distance, Long.MAX_VALUE);
        distance[source] = 0;
        PriorityQueue<Candidate> queue =
            new PriorityQueue<>(Comparator.comparingLong(candidate -> candidate.distance));
        queue.add(new Candidate(source, 0));
        while (!queue.isEmpty()) {
            Candidate current = queue.remove();
            if (current.distance != distance[current.vertex]) continue;
            for (int[] edge : outgoing.get(current.vertex)) {
                int next = edge[1];
                long proposed = current.distance + edge[2];
                if (proposed < distance[next]) {
                    distance[next] = proposed;
                    queue.add(new Candidate(next, proposed));
                }
            }
        }
        return distance;
    }

    public static void main(String[] args) {
        int[][] edges = {{0, 1, 7}, {0, 2, 2}, {2, 1, 1}, {1, 3, 3}};
        long[] distance = shortestDistances(5, edges, 0);
        for (int i = 0; i < distance.length; i++) {
            String cost = distance[i] == Long.MAX_VALUE ? "unreachable" : Long.toString(distance[i]);
            System.out.println(i + " -> " + cost);
        }
    }
}
