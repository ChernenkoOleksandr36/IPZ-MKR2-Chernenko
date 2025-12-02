package event;

import subscribers.Subscriber;
import java.util.ArrayList;
import java.util.List;

public class EventManager {
    private static EventManager instance;
    private List<Subscriber> subscribers;

    private EventManager() {
        subscribers = new ArrayList<>();
    }

    public static EventManager getInstance() {
        if (instance == null) {
            instance = new EventManager();
        }
        return instance;
    }

    public void subscribe(Subscriber subscriber) {
        if (!subscribers.contains(subscriber)) {
            subscribers.add(subscriber);
            System.out.println("Підписник " + subscriber.getClass().getSimpleName() + " доданий");
        }
    }

    public void unsubscribe(Subscriber subscriber) {
        subscribers.remove(subscriber);
        System.out.println("Підписник " + subscriber.getClass().getSimpleName() + " видалений");
    }

    public void notify(Event event) {
        System.out.println("\n--- EventManager отримав подію: " + event.getMessage() + " ---");
        for (Subscriber subscriber : subscribers) {
            subscriber.update(event);
        }
    }

    public int getSubscribersCount() {
        return subscribers.size();
    }
}
