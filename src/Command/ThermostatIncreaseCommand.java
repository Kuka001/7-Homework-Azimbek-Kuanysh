package Command;

public class ThermostatIncreaseCommand implements ICommand {
    private Thermostat thermostat;

    public ThermostatIncreaseCommand(Thermostat thermostat) {
        this.thermostat = thermostat;
    }

    public void execute() {
        thermostat.increaseTemperature();
    }

    public void undo() {
        thermostat.decreaseTemperature();
    }
}