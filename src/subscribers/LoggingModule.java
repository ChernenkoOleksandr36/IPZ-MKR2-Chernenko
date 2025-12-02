package subscribers;

import event.Event;
import event.EventType;
import event.EventManager;

public class LoggingModule implements Subscriber {
    private String moduleName;

    public LoggingModule() {
        this.moduleName = "LoggingModule";
        EventManager.getInstance().subscribe(this);
    }

    @Override
    public void update(Event event) {
        String logMessage = String.format("[LOG] %s: %s | Тип: %s | Дані: %s",
                java.time.LocalDateTime.now(),
                event.getMessage(),
                event.getType(),
                event.getData());

        System.out.println(moduleName + ": " + logMessage);

        // Тут можна додати запис у файл
        // Files.write(Paths.get("app.log"), (logMessage + "\n").getBytes(), StandardOpenOption.APPEND);
    }

    public String getModuleName() {
        return moduleName;
    }
}
