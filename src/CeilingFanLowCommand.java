public class CeilingFanLowCommand implements Command {
    private final CeilingFan fan;

    public CeilingFanLowCommand(CeilingFan fan) { this.fan = fan; }

    @Override
    public void execute() { fan.low(); }
}
