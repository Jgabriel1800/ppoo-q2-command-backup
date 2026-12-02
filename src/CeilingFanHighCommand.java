public class CeilingFanHighCommand implements Command {
    private final CeilingFan fan;

    public CeilingFanHighCommand(CeilingFan fan) { this.fan = fan; }

    @Override
    public void execute() { fan.high(); }
}
