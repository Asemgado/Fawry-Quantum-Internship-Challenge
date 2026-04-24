package engine;

public class ElectronicEngine implements Engine {
    private int speed;

    @Override
    public void increase() {
        speed++;
    }

    @Override
    public void decrease() {
        if (speed > 0) {
            speed--;
        }
    }

    @Override
    public void onCarSpeedChanged(int carSpeed) {
        speed = carSpeed;
    }

    @Override
    public int getSpeed() {
        return speed;
    }

    @Override
    public String describe() {
        return "ElectronicEngine(speed=" + speed + ")";
    }
}
