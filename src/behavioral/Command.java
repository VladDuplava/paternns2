package behavioral;

//Кнопки на Touch Bar (кожна кнопка — окремий об'єкт-команда).

interface Command { void execute(); }
class OpenSafariCommand implements Command { public void execute() { System.out.println("Safari opened"); } }