import java.time.LocalDateTime;

public class LogEntry {
    int id;
    String timestamp;
    String eventType;
    String description;
    String prevHash;
    String currentHash;

    public LogEntry(int id, String eventType, String description, String prevHash) {
        this.id = id;
        this.timestamp = LocalDateTime.now().toString();
        this.eventType = eventType;
        this.description = description;
        this.prevHash = prevHash;
    }

    public String getData() {
        return id + timestamp + eventType + description + prevHash;
    }
}