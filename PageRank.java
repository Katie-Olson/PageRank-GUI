package pagerank;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class PageRank {

    /**
     * Compute PageRank scores.
     *
     * @param P          Transition probability matrix (Map<origin, Map<destination, probability>>)
     * @param iterations Number of iterations
     * @param damping    Damping factor (usually 0.85)
     * @return Map of node ID -> PageRank score
     */
    public static Map<Long, Double> compute(
            Map<Long, Map<Long, Double>> P,
            int iterations,
            double damping) {

        // 1. Collect all nodes: origins + destinations
        Set<Long> allNodes = new HashSet<>();
        for (var entry : P.entrySet()) {
            allNodes.add(entry.getKey());                 // origin nodes
            allNodes.addAll(entry.getValue().keySet());   // destination nodes
        }

        int N = allNodes.size();

        // 2. Initialize rank for all nodes
        Map<Long, Double> rank = new HashMap<>();
        for (Long node : allNodes) {
            rank.put(node, 1.0 / N);
        }

        // 3. PageRank iterations
        for (int it = 0; it < iterations; it++) {
            Map<Long, Double> newRank = new HashMap<>();
            double teleport = (1.0 - damping) / N;

            // Initialize newRank with teleportation for all nodes
            for (Long node : allNodes) {
                newRank.put(node, teleport);
            }

            // Distribute rank through outgoing links
            for (var entry : P.entrySet()) {
                long origin = entry.getKey();
                double r = rank.getOrDefault(origin, 0.0);  // safe get

                Map<Long, Double> outgoing = entry.getValue();
                for (var e : outgoing.entrySet()) {
                    long dest = e.getKey();
                    double p = e.getValue();

                    // Add contribution to destination node
                    newRank.put(dest, newRank.getOrDefault(dest, 0.0) + damping * r * p);
                }
            }

            rank = newRank;
        }

        return rank;
    }
}