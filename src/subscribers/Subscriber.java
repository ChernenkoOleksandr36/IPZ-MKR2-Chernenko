package subscribers;

import event.Event;

public interface Subscriber {
    void update(Event event);
}
