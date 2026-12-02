public class HottubCirculateCommand implements Command {
    private final Hottub hottub;

    public HottubCirculateCommand(Hottub hottub) { this.hottub = hottub; }

    @Override
    public void execute() { hottub.circulate(); }
}
