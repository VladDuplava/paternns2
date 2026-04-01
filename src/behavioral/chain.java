package behavioral;

//Техпідтримка Apple (Level 1 -> Level 2 -> Manager).

abstract class SupportHandler {
    protected SupportHandler next;
    public void setNext(SupportHandler next) { this.next = next; }
    public abstract void handle(String issue);
}
// Реалізації: ChatBot -> Technician -> SeniorEngineer