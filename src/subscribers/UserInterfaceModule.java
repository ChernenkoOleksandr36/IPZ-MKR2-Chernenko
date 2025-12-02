package subscribers;

import event.Event;
import event.EventType;
import event.EventManager;

public class UserInterfaceModule implements Subscriber {
    private String moduleName;

    public UserInterfaceModule() {
        this.moduleName = "UserInterface";
        EventManager.getInstance().subscribe(this);
    }

    @Override
    public void update(Event event) {
        switch (event.getType()) {
            case USER_LOGIN:
                String username = (String) event.getData();
                System.out.println(moduleName + ". Ласкаво просимо, " + username + "!");
                System.out.println(moduleName + ". Завантажуємо ваші налаштування...");
                break;
            case USER_LOGOUT:
                System.out.println(moduleName + ". До побачення! Чекаємо на ваш повернення.");
                break;
            case ACCESS_ERROR:
                System.out.println(moduleName + ". Вибачте, сталася помилка доступу. Спробуйте пізніше.");
                break;
            case SYSTEM_MESSAGE:
                System.out.println(moduleName + ". Сповіщення: " + event.getMessage());
                break;
        }
    }

    public void sendNotification(String message) {
        Event event = new Event(EventType.SYSTEM_MESSAGE, message);
        EventManager.getInstance().notify(event);
    }

    public String getModuleName() {
        return moduleName;
    }
}
