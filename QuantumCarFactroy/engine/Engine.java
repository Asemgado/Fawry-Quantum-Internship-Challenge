package engine;

public interface Engine {
    void increase();

    void decrease();

    void onCarSpeedChanged(int carSpeed);

    int getSpeed();

    String describe();
}
