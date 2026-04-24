import car.Car;
import car.CarFactory;
import engine.EngineType;

public class Demo {
    private static final CarFactory FACTORY = new CarFactory();

    public static void main(String[] args) {
        runFullCycleAllEngines();
        runReplaceEngine();
        runStopWhileMoving();
    }

    public static void runFullCycleAllEngines() {
        fullCycle(EngineType.GASOLINE);
        fullCycle(EngineType.ELECTRONIC);
        fullCycle(EngineType.HYBRID);
    }

    public static void runReplaceEngine() {
        System.out.println("=== Replace engine between drives ===");
        Car car = FACTORY.createCar(EngineType.GASOLINE);
        car.start();
        car.accelerate();
        car.accelerate();
        printState(car, "driving on gas");

        while (car.getSpeed() > 0) {
            car.brake();
        }
        car.stop();
        printState(car, "stopped");

        try {
            car.start();
            FACTORY.replaceEngine(car, EngineType.HYBRID);
        } catch (IllegalStateException e) {
            System.out.println("caught (replace while running): " + e.getMessage());
            car.stop();
        }

        FACTORY.replaceEngine(car, EngineType.HYBRID);
        printState(car, "after replace -> HYBRID");

        car.start();
        car.accelerate();
        printState(car, "driving on hybrid");

        while (car.getSpeed() > 0) {
            car.brake();
        }
        car.stop();
        System.out.println();
    }

    public static void runStopWhileMoving() {
        System.out.println("=== Stop while moving should fail ===");
        Car car = FACTORY.createCar(EngineType.ELECTRONIC);
        car.start();
        car.accelerate();
        try {
            car.stop();
        } catch (IllegalStateException e) {
            System.out.println("caught: " + e.getMessage());
        }
        car.brake();
        car.stop();
        System.out.println("recovered and stopped, running=" + car.isRunning());
        System.out.println();
    }

    private static void fullCycle(EngineType type) {
        System.out.println("=== Full cycle: " + type + " ===");
        Car car = FACTORY.createCar(type);
        car.start();
        printState(car, "start");

        for (int i = 0; i < 11; i++) {
            car.accelerate();
            printState(car, "accelerate");
        }
        car.accelerate();
        printState(car, "accelerate (top speed)");

        while (car.getSpeed() > 0) {
            car.brake();
            printState(car, "brake");
        }

        car.stop();
        System.out.println("stopped, running=" + car.isRunning());
        System.out.println();
    }

    private static void printState(Car car, String action) {
        System.out.println(pad(action) + " car=" + car.getSpeed() + " km/h, engine=" + car.getEngine().describe());
    }

    private static String pad(String s) {
        StringBuilder sb = new StringBuilder(s);
        while (sb.length() < 22) {
            sb.append(' ');
        }
        return sb.toString();
    }
}