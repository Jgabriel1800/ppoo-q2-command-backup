public class HottubSetTemperatureCommand implements Command {
    private final Hottub hottub;
    private final int temperatura;

    public HottubSetTemperatureCommand(Hottub hottub, int temperatura) {
        this.hottub = hottub;
        this.temperatura = temperatura;
    }

    @Override
    public void execute() { hottub.setTemperature(temperatura); }
}
