package pagerank;

public class Event {
	public long timestamp;
    public long visitorId;
    public long itemId;
    public String eventType;

    public Event(long timestamp, long visitorId, String eventType, long itemId) {
        this.timestamp = timestamp;
        this.visitorId = visitorId;
        this.eventType = eventType;
        this.itemId = itemId;
    }
    
    

}
