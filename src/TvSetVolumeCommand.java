public class TvSetVolumeCommand implements Command {
    private final TV tv;
    private final int volume;

    public TvSetVolumeCommand(TV tv, int volume) {
        this.tv = tv;
        this.volume = volume;
    }

    @Override
    public void execute() { tv.setVolume(volume); }
}
