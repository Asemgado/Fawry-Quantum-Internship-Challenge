package engine;

public class MixedHybridEngine implements Engine {
    private static final int ELECTRIC_MAX_SPEED = 50;

    private final GasolineEngine gas = new GasolineEngine();
    private final ElectronicEngine electric = new ElectronicEngine();
    private Engine active = electric;

    @Override
    public void increase() {
        active.increase();
    }

    @Override
    public void decrease() {
        active.decrease();
    }

    @Override
    public void onCarSpeedChanged(int carSpeed) {
        Engine next = (carSpeed < ELECTRIC_MAX_SPEED) ? electric : gas;
        if (next != active) {
            active.onCarSpeedChanged(0);
            active = next;
        }
        active.onCarSpeedChanged(carSpeed);
    }

    @Override
    public int getSpeed() {
        return active.getSpeed();
    }

    @Override
    public String describe() {
        String activeLabel = (active == electric) ? "electric" : "gas";
        return "MixedHybridEngine(active=" + activeLabel
                + ", electric=" + electric.getSpeed()
                + ", gas=" + gas.getSpeed() + ")";
    }
}
