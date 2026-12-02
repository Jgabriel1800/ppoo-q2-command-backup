public class CeilingFanMediumCommand implements Command {
    private final CeilingFan fan;

    public CeilingFanMediumCommand(CeilingFan fan) { this.fan = fan; }

    @Override
    public void execute() { fan.medium(); }
}
