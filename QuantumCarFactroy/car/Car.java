package car;

import engine.Engine;

public class Car {
    private static final int MAX_SPEED = 200;
    private static final int SPEED_STEP = 20;

    private Engine engine;
    private int speed;
    private boolean running;

    public Car(Engine engine) {
        this.engine = engine;
    }

    public void setEngine(Engine engine) {
        if (running) {
            throw new IllegalStateException("Car must be stopped before replacing the engine");
        }
        this.engine = engine;
        this.engine.onCarSpeedChanged(speed);
    }

    public Engine getEngine() {
        return engine;
    }

    public int getSpeed() {
        return speed;
    }

    public boolean isRunning() {
        return running;
    }

    public void start() {
        if (running){
            throw new IllegalStateException("Car is already running");
        }
        running = true;
        speed = 0;
        engine.onCarSpeedChanged(0);
    }

    public void stop() {
        if (speed != 0) {
            throw new IllegalStateException("Car must be at 0 km/h before stopping (current: " + speed + ")");
        }
        running = false;
    }

    public void accelerate() {
        requireRunning();
        int target = Math.min(speed + SPEED_STEP, MAX_SPEED);
        while (speed < target) {
            engine.increase();
            speed++;
        }
        engine.onCarSpeedChanged(speed);
    }

    public void brake() {
        requireRunning();
        int target = Math.max(speed - SPEED_STEP, 0);
        while (speed > target) {
            engine.decrease();
            speed--;
        }
        engine.onCarSpeedChanged(speed);
    }

    private void requireRunning() {
        if (!running) {
            throw new IllegalStateException("Car is not running");
        }
    }
}
