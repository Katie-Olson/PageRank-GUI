package pagerank;

import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EventsReader {
	public static Map<Long, List<Event>> readEvents(String filename) throws IOException {
	    Map<Long, List<Event>> userEvents = new HashMap<>();

	    try (BufferedReader br = new BufferedReader(new FileReader(filename))) {

	        // 🔥 THIS LINE IS NEW — skip the header row
	        br.readLine();

	        String line;
	        while ((line = br.readLine()) != null) {
	            String[] p = line.split(",");

	            long timestamp = Long.parseLong(p[0]);
	            long visitorId = Long.parseLong(p[1]);
	            String eventType = p[2];
	            long itemId = Long.parseLong(p[3]);

	            Event e = new Event(timestamp, visitorId, eventType, itemId);
	            userEvents.computeIfAbsent(visitorId, k -> new ArrayList<>()).add(e);
	        }
	    }

	    return userEvents;
	}

}
