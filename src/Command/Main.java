package Command;

public class Main {
    public static void main(String[] args) {
        RemoteControl remote = new RemoteControl();

        Light livingRoomLight = new Light("гостиной");
        Door mainDoor = new Door();
        Thermostat thermostat = new Thermostat();

        ICommand lightOn = new LightOnCommand(livingRoomLight);
        ICommand doorOpen = new DoorOpenCommand(mainDoor);
        ICommand doorClose = new DoorCloseCommand(mainDoor);
        ICommand tempIncrease = new ThermostatIncreaseCommand(thermostat);

        System.out.println("--- Тестирование света ---");
        remote.executeCommand(lightOn);
        remote.undoLastCommand();

        System.out.println("\n--- Тестирование двери ---");
        remote.executeCommand(doorOpen);
        remote.executeCommand(doorClose);
        remote.undoLastCommand();

        System.out.println("\n--- Тестирование термостата ---");
        remote.executeCommand(tempIncrease);
        remote.executeCommand(tempIncrease);
        remote.undoLastCommand();

        System.out.println("\n--- Попытка отмены без команд ---");
        remote.undoLastCommand();
        remote.undoLastCommand();
        remote.undoLastCommand();
    }
}