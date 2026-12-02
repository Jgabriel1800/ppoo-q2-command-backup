public class SoundSetCdCommand implements Command {
    private final Sound sound;

    public SoundSetCdCommand(Sound sound) { this.sound = sound; }

    @Override
    public void execute() { sound.setCd(); }
}
