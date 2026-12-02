public class SoundOnCommand implements Command {
    private final Sound sound;

    public SoundOnCommand(Sound sound) { this.sound = sound; }

    @Override
    public void execute() { sound.on(); }
}
