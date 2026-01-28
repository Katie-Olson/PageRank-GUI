package pagerank;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TransitionMatrixBuild {
	public static Map<Long, Map<Long, Integer>> buildTransitions(List<List<Long>> sessions) {
        Map<Long, Map<Long, Integer>> transitions = new HashMap<>();

        for (List<Long> session : sessions) {
            for (int i = 0; i < session.size() - 1; i++) {
                long a = session.get(i);
                long b = session.get(i + 1);

                transitions
                    .computeIfAbsent(a, k -> new HashMap<>())
                    .merge(b, 1, Integer::sum);
            }
        }

        return transitions;
    }

}
