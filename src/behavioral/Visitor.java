package behavioral;

// 1. Інтерфейс відвідувача
public interface Visitor {
    void visit(Display display);
    void visit(Battery battery);
}

// 2. Інтерфейс елемента, який приймає відвідувача
interface Element {
    void accept(Visitor visitor);
}

// 3. Конкретні компоненти Mac
class Display implements Element {
    public void accept(Visitor visitor) { visitor.visit(this); }
    public String getResolution() { return "5K Retina"; }
}

class Battery implements Element {
    public void accept(Visitor visitor) { visitor.visit(this); }
    public int getHealth() { return 85; }
}

// 4. Конкретний відвідувач - Сервісний Центр
class ServiceValidator implements Visitor {
    @Override
    public void visit(Display display) {
        System.out.println("Checking display: " + display.getResolution() + " - OK");
    }

    @Override
    public void visit(Battery battery) {
        System.out.println("Checking battery health: " + battery.getHealth() + "% - Service Recommended");
    }
}