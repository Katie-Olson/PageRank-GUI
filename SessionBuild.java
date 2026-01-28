package pagerank;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

public class SessionBuild {
	public static List<List<Long>> buildSessions(Map<Long, List<Event>> userEvents) {
        List<List<Long>> sessions = new ArrayList<>();

        for (List<Event> events : userEvents.values()) {
            events.sort(Comparator.comparingLong(e -> e.timestamp));

            List<Long> session = new ArrayList<>();
            long lastTime = -1;

            for (Event e : events) {
                if (lastTime != -1 && e.timestamp - lastTime > 30L * 60L * 1000L) {
                    if (!session.isEmpty()) sessions.add(new ArrayList<>(session));
                    session.clear();
                }
                session.add(e.itemId);
                lastTime = e.timestamp;
            }

            if (!session.isEmpty()) sessions.add(session);
        }

        return sessions;
    }

}
