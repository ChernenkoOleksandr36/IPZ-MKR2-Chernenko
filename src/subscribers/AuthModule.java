package subscribers;

import event.Event;
import event.EventType;
import event.EventManager;

public class AuthModule implements Subscriber {
    private String moduleName;

    public AuthModule() {
        this.moduleName = "AuthModule";
        EventManager.getInstance().subscribe(this);
    }

    @Override
    public void update(Event event) {
        switch (event.getType()) {
            case USER_LOGIN:
                System.out.println(moduleName + ". Користувач авторизувався");
                break;
            case USER_LOGOUT:
                System.out.println(moduleName + ". Користувач вийшов");
                break;
            case ACCESS_ERROR:
                System.out.println(moduleName + ". Помилка доступу");
                break;
        }
    }

    public void loginUser(String username) {
        System.out.println("\n" + moduleName + " ініціював вхід користувача: " + username);
        Event event = new Event(EventType.USER_LOGIN, "Користувач " + username + " увійшов у систему", username);
        EventManager.getInstance().notify(event);
    }

    public void logoutUser(String username) {
        System.out.println("\n" + moduleName + " ініціював вихід користувача: " + username);
        Event event = new Event(EventType.USER_LOGOUT, "Користувач " + username + " вийшов з системи", username);
        EventManager.getInstance().notify(event);
    }

    public void triggerAccessError() {
        System.out.println("\n" + moduleName + " виявив помилку доступу");
        Event event = new Event(EventType.ACCESS_ERROR, "Помилка доступу до системи");
        EventManager.getInstance().notify(event);
    }

    public String getModuleName() {
        return moduleName;
    }
}
