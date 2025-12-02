package event;

public class Event {
    private EventType type;
    private String message;
    private Object data;

    public Event(EventType type, String message) {
        this.type = type;
        this.message = message;
    }

    public Event(EventType type, String message, Object data) {
        this(type, message);
        this.data = data;
    }

    public EventType getType() {
        return type;
    }

    public String getMessage() {
        return message;
    }

    public Object getData() {
        return data;
    }

    @Override
    public String toString() {
        return "Event{" +
                "type=" + type +
                ", message='" + message + '\'' +
                ", data=" + data +
                '}';
    }
}
