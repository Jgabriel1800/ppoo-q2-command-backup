public class HottubJetsOffCommand implements Command {
    private final Hottub hottub;

    public HottubJetsOffCommand(Hottub hottub) { this.hottub = hottub; }

    @Override
    public void execute() { hottub.jetsOff(); }
}
