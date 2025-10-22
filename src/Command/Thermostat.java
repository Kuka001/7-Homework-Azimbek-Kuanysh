package Command;

public class Thermostat {
    private int temperature = 20;

    public void increaseTemperature() {
        temperature++;
        System.out.println("Температура увеличена до " + temperature + " градусов");
    }

    public void decreaseTemperature() {
        temperature--;
        System.out.println("Температура уменьшена до " + temperature + " градусов");
    }
}