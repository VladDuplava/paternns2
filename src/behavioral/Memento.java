package behavioral;

// 1. Сам об'єкт-знімок (зберігає дані)
public class Memento {
    private final String state;

    public Memento(String state) {
        this.state = state;
    }

    public String getState() {
        return state;
    }
}

// 2. Творець (Originator) - MacBook, стан якого ми хочемо зафіксувати
class SystemState {
    private String version;

    public void setVersion(String version) {
        System.out.println("Setting OS version to: " + version);
        this.version = version;
    }

    // Створюємо знімок
    public Memento save() {
        return new Memento(version);
    }

    // Відновлюємося зі знімка
    public void restore(Memento memento) {
        this.version = memento.getState();
        System.out.println("Restored to version: " + version);
    }
}