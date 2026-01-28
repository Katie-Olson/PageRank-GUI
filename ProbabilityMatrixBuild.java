package pagerank;

import java.util.HashMap;
import java.util.Map;

public class ProbabilityMatrixBuild {
	public static Map<Long, Map<Long, Double>> normalize(
            Map<Long, Map<Long, Integer>> transitions) {

        Map<Long, Map<Long, Double>> P = new HashMap<>();

        for (var entry : transitions.entrySet()) {
            long i = entry.getKey();
            Map<Long, Integer> row = entry.getValue();

            double sum = 0;
            for (int c : row.values()) sum += c;

            Map<Long, Double> probRow = new HashMap<>();
            for (var e : row.entrySet()) {
                probRow.put(e.getKey(), e.getValue() / sum);
            }

            P.put(i, probRow);
        }

        return P;
    }
}
