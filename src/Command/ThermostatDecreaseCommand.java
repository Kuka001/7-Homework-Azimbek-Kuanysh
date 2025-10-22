package Command;

public class ThermostatDecreaseCommand implements ICommand {
    private Thermostat thermostat;

    public ThermostatDecreaseCommand(Thermostat thermostat) {
        this.thermostat = thermostat;
    }

    public void execute() {
        thermostat.decreaseTemperature();
    }

    public void undo() {
        thermostat.increaseTemperature();
    }
}