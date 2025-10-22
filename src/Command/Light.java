package Command;

public class Light {
    private String location;

    public Light(String location) {
        this.location = location;
    }

    public void on() {
        System.out.println("Свет в " + location + " включен");
    }

    public void off() {
        System.out.println("Свет в " + location + " выключен");
    }
}