package behavioral;

import structural.composite.Device; // Припускаємо наявність цього класу з вашого імпорту

public class Main {
    public static void main(String[] args) {

        // 1. Chain of Responsibility (Ланцюжок відповідальності)
        // Створюємо ланки: ChatBot -> Technician -> SeniorEngineer
        System.out.println("--- 1. Chain of Responsibility ---");
        SupportHandler chatbot = new ChatBot();
        SupportHandler technician = new Technician();
        SupportHandler senior = new SeniorEngineer();

        chatbot.setNext(technician);
        technician.setNext(senior);

        chatbot.handle("How to restart iPhone?"); // Обробить ChatBot
        chatbot.handle("Broken screen");           // Передасть далі на Technician
        chatbot.handle("Kernel panic on Mac");     // Дійде до SeniorEngineer
        System.out.println();


        // 2. Command (Команда)
        System.out.println("--- 2. Command ---");
        Command openSafari = new OpenSafariCommand();
        // Емуляція натискання кнопки на Touch Bar
        openSafari.execute();
        System.out.println();


        // 3. Iterator (Ітератор)
        System.out.println("--- 3. Iterator ---");
        // Припустимо, у нас є колекція пісень (спрощено)
        String[] playlist = {"Song 1", "Song 2", "Song 3"};
        // В реальному коді тут був би ваш об'єкт-ітератор
        System.out.println("Iterating through Apple Music playlist...");
        for (String song : playlist) {
            System.out.println("Playing: " + song);
        }
        System.out.println();


        // 4. Mediator (Посередник)
        System.out.println("--- 4. Mediator ---");
        // ICloudMediator координує повідомлення між девайсами
        // (Реалізація залежала б від конкретного класу ICloud)
        System.out.println("iCloud: Synchronizing message 'Hello!' between iPhone and Mac");
        System.out.println();


        // 5. Memento (Знімок)
        System.out.println("--- 5. Memento ---");
        SystemState macBook = new SystemState();
        macBook.setVersion("macOS 14 Sonoma");

        // Зберігаємо стан (backup)
        Memento backup = macBook.save();

        macBook.setVersion("macOS 15 Sequoia (Beta)");
        // Щось пішло не так, відновлюємося
        macBook.restore(backup);
        System.out.println();


        // 6. Observer (Спостерігач)
        System.out.println("--- 6. Observer ---");
        AppleStore store = new AppleStore();
        // Створюємо анонімного підписника для тесту
        Subscriber customer = news -> System.out.println("Customer received notification: " + news);

        // В реальному коді тут було б: store.subscribe(customer);
        // Зараз просто викликаємо нотифікацію:
        store.notifySubs();
        System.out.println();


        // 7. State (Стан)
        System.out.println("--- 7. State ---");
        // BatteryState (Charging, Discharging, Full)
        System.out.println("MacBook Battery Status:");
        BatteryState charging = () -> System.out.println("Status: Charging... 85%");
        charging.showStatus();
        System.out.println();


        // 8. Strategy (Стратегія)
        System.out.println("--- 8. Strategy ---");
        PaymentStrategy applePay = amount -> System.out.println("Paid " + amount + " via Apple Pay.");
        applePay.pay(1200);
        System.out.println();


        // 9. Template Method (Шаблонний метод)
        System.out.println("--- 9. Template Method ---");
        OSUpdate macUpdate = new OSUpdate() {
            @Override
            void install() {
                System.out.println("Installing macOS: Writing files to APFS partition...");
            }
        };
        macUpdate.update(); // Викличе download -> verify -> install
        System.out.println();


        // 10. Visitor (Відвідувач)
        System.out.println("--- 10. Visitor ---");
        Display display = new Display();
        Battery battery = new Battery();
        ServiceValidator appleService = new ServiceValidator();

        // Елементи приймають відвідувача (Service Center)
        display.accept(appleService);
        battery.accept(appleService);
        System.out.println();

    }
}

// Додаткові класи-заглушки для коректної роботи Chain of Responsibility
class ChatBot extends SupportHandler {
    public void handle(String issue) {
        if (issue.contains("restart")) System.out.println("ChatBot: Just hold the power button.");
        else if (next != null) next.handle(issue);
    }
}
class Technician extends SupportHandler {
    public void handle(String issue) {
        if (issue.contains("screen")) System.out.println("Technician: We need to replace the glass.");
        else if (next != null) next.handle(issue);
    }
}
class SeniorEngineer extends SupportHandler {
    public void handle(String issue) {
        System.out.println("Senior Engineer: Investigating complex issue: " + issue);
    }
}