import subscribers.AuthModule;
import subscribers.LoggingModule;
import subscribers.UserInterfaceModule;
import event.EventManager;
import event.Event;
import event.EventType;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Система керування подіями ===\n");

        // Створюємо модулі (вони автоматично підписуються на EventManager)
        AuthModule authModule = new AuthModule();
        LoggingModule loggingModule = new LoggingModule();
        UserInterfaceModule uiModule = new UserInterfaceModule();

        // Перевіряємо Singleton
        EventManager eventManager1 = EventManager.getInstance();
        EventManager eventManager2 = EventManager.getInstance();
        System.out.println("\nПеревірка Singleton:");
        System.out.println("eventManager1 == eventManager2: " + (eventManager1 == eventManager2));
        System.out.println("Кількість підписників: " + eventManager1.getSubscribersCount());

        System.out.println("\n=== Демонстрація роботи системи ===\n");

        // Сценарій 1: Користувач входить у систему
        authModule.loginUser("Sasha_Chernenko");

        // Сценарій 2: Користувач виходить з системи
        authModule.logoutUser("Sasha_Chernenko");

        // Сценарій 3: Виникає помилка доступу
        authModule.triggerAccessError();

        // Сценарій 4: UI модуль відправляє сповіщення
        uiModule.sendNotification("Заплановане технічне обслуговування завтра о 03:00");

        // Сценарій 5: Пряме створення події
        System.out.println("\n--- Пряме створення події ---");
        Event customEvent = new Event(EventType.SYSTEM_MESSAGE, "Тестова системна подія");
        EventManager.getInstance().notify(customEvent);

        System.out.println("\n=== Демонстрація завершена ===");
    }
}