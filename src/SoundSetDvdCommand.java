public class SoundSetDvdCommand implements Command {
    private final Sound sound;

    public SoundSetDvdCommand(Sound sound) { this.sound = sound; }

    @Override
    public void execute() { sound.setDvd(); }
}
