import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import car.Car;
import car.CarFactory;
import engine.EngineType;

public class InteractiveDemo {
    private static final CarFactory FACTORY = new CarFactory();
    private static final List<Car> FactoryLine = new ArrayList<>();
    private static final Scanner IN = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Quantum Car ===");
        while (true) {
            printMainMenu();
            switch (prompt("choice: ")) {
                case "1":
                    addCar();
                    break;
                case "2":
                    operateCar();
                    break;
                case "3":
                    deleteCar();
                    break;
                case "4":
                    listFactoryLine();
                    break;
                case "5":
                    System.out.println("bye");
                    return;
                default:
                    System.out.println("unknown option");
            }
        }
    }

    private static void printMainMenu() {
        System.out.println();
        System.out.println("Factory: " + FactoryLine.size() + " car(s)");
        System.out.println("  1) Add new car");
        System.out.println("  2) Operate a car");
        System.out.println("  3) Delete a car");
        System.out.println("  4) List factory");
        System.out.println("  5) Exit");
    }

    private static void addCar() {
        EngineType type = chooseEngineType();
        if (type == null) return;
        Car car = FACTORY.createCar(type);
        FactoryLine.add(car);
        System.out.println("added car #" + (FactoryLine.size() - 1) + " with " + type);
    }

    private static void deleteCar() {
        Car car = selectCar();
        if (car == null) return;
        FactoryLine.remove(car);
        System.out.println("deleted");
    }

    private static void listFactoryLine() {
        if (FactoryLine.isEmpty()) {
            System.out.println("factory is empty");
            return;
        }
        for (int i = 0; i < FactoryLine.size(); i++) {
            Car car = FactoryLine.get(i);
            System.out.println("  #" + i + " running=" + car.isRunning()
                    + " speed=" + car.getSpeed() + " km/h engine=" + car.getEngine().describe());
        }
    }

    private static void operateCar() {
        Car car = selectCar();
        if (car == null) return;
        while (true) {
            System.out.println();
            System.out.println("Car: running=" + car.isRunning()
                    + " speed=" + car.getSpeed() + " km/h engine=" + car.getEngine().describe());
            System.out.println("  1) Start");
            System.out.println("  2) Accelerate (+20)");
            System.out.println("  3) Brake (-20)");
            System.out.println("  4) Stop");
            System.out.println("  5) Replace engine");
            System.out.println("  6) Back");
            String choice = prompt("choice: ");
            try {
                switch (choice) {
                    case "1":
                        car.start();
                        break;
                    case "2":
                        car.accelerate();
                        break;
                    case "3":
                        car.brake();
                        break;
                    case "4":
                        car.stop();
                        break;
                    case "5":
                        EngineType type = chooseEngineType();
                        if (type != null) {
                            FACTORY.replaceEngine(car, type);
                            System.out.println("engine replaced with " + type);
                        }
                        break;
                    case "6":
                        return;
                    default:
                        System.out.println("unknown option");
                }
            } catch (IllegalStateException e) {
                System.out.println("error: " + e.getMessage());
            }
        }
    }

    private static Car selectCar() {
        if (FactoryLine.isEmpty()) {
            System.out.println("factory is empty");
            return null;
        }
        listFactoryLine();
        String raw = prompt("car #: ");
        try {
            int idx = Integer.parseInt(raw.trim());
            if (idx < 0 || idx >= FactoryLine.size()) {
                System.out.println("out of range");
                return null;
            }
            return FactoryLine.get(idx);
        } catch (NumberFormatException e) {
            System.out.println("not a number");
            return null;
        }
    }

    private static EngineType chooseEngineType() {
        System.out.println("  1) Gasoline");
        System.out.println("  2) Electronic");
        System.out.println("  3) Hybrid");
        switch (prompt("engine: ")) {
            case "1":
                return EngineType.GASOLINE;
            case "2":
                return EngineType.ELECTRONIC;
            case "3":
                return EngineType.HYBRID;
            default:
                System.out.println("unknown option");
                return null;
        }
    }

    private static String prompt(String label) {
        System.out.print(label);
        System.out.flush();
        if (!IN.hasNextLine()) {
            return "";
        }
        return IN.nextLine().trim();
    }
}
