public class HottubJetsOnCommand implements Command {
    private final Hottub hottub;

    public HottubJetsOnCommand(Hottub hottub) { this.hottub = hottub; }

    @Override
    public void execute() { hottub.jetsOn(); }
}
