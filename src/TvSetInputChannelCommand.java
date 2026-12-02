public class TvSetInputChannelCommand implements Command {
    private final TV tv;
    private final int canal;

    public TvSetInputChannelCommand(TV tv, int canal) {
        this.tv = tv;
        this.canal = canal;
    }

    @Override
    public void execute() { tv.setInputChannel(canal); }
}
