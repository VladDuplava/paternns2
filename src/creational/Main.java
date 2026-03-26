package creational;// Файл: creational.Main.java

import creational.Factory.MacBook;
import creational.Factory.SimpleMacBookFactory;
import creational.abstract_factory.*;
import creational.builder.CustomMacBook;
import creational.factory_method.AirCreator;
import creational.factory_method.MacBookCreator;
import creational.factory_method.ProCreator;
import creational.prototype.DeveloperSetup;
import creational.singleton.ProductionLogger;

//Singleton у програмі може існувати тільки один об’єкт класу робиться конструктор роблять приватним
//створюється один статичний об'єкт
//всі отримують його через метод getInstance()

//Factory Method об’єкти створюються через спеціальний метод, а не через new. коли не знаємо наперед який саме об’єкт потрібен

//Abstract Factory створює групу пов’язаних об’єктів. коли є кілька варіантів системи (наприклад теми або платформи)

//Builder творення складного об’єкта крок за кроком. коли об’єкт має багато параметрів

//Prototype створення нового об’єкта через копіювання існуючого. коли створювати об’єкт з нуля довго копіювання базового обєкта

public class Main {
    public static void main(String[] args) {
        // 1. Singleton: Отримуємо доступ до логера
        ProductionLogger logger = ProductionLogger.getInstance();
        logger.log("Початок робочої зміни IT-відділу.");

        System.out.println("\n--- 1. Simple Factory ---");
        SimpleMacBookFactory simpleFactory = new SimpleMacBookFactory();
        MacBook simpleAir = simpleFactory.createMacBook("Air");
        simpleAir.assemble();

        System.out.println("\n--- 2. Factory Method ---");
        // Використовуємо фабричний метод через конкретних творців
        MacBookCreator airPlant = new AirCreator();
        airPlant.deliverToStore(); // Викличе BasicAir

        MacBookCreator proPlant = new ProCreator();
        proPlant.deliverToStore(); // Викличе BasicPro

        // 3. Builder: Збираємо потужний кастомний мак
        logger.log("\n3. Збираємо кастомний лептоп для тімліда.");
        CustomMacBook customPro = new CustomMacBook.CustomMacBookBuilder()
                .setChip("M3 Max")
                .setRam(128)
                .setStorage(2048)
                .build();
        System.out.println(customPro);

        // 4. Abstract Factory: Видаємо обладнання сумісне між собою
        logger.log("\n4. Комплектуємо сучасне робоче місце.");

        // Отримуємо фабрику через Provider, не використовуючи new для конкретних класів!
        AppleEcosystemFactory ecosystemFactory = EcosystemFactoryProvider.getFactory("Modern");

        Laptop modernLaptop = ecosystemFactory.createLaptop();
        Charger modernCharger = ecosystemFactory.createCharger();

        modernLaptop.showSpecs();
        modernCharger.charge();

        // 5. Prototype: Налаштовуємо середовище розробника
        logger.log("\n5 Клонуємо налаштування для нових розробників.");
        DeveloperSetup baseSetup = new DeveloperSetup("macOS Sonoma", "IntelliJ IDEA");
        DeveloperSetup dev1Setup = baseSetup.clone();
        DeveloperSetup dev2Setup = baseSetup.clone();
        dev2Setup.setInstalledIde("WebStorm"); // Трохи змінили клон
        dev1Setup.showSetup();
        dev2Setup.showSetup();

    }
}