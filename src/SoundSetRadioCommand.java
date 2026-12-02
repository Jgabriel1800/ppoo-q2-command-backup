public class SoundSetRadioCommand implements Command {
    private final Sound sound;

    public SoundSetRadioCommand(Sound sound) { this.sound = sound; }

    @Override
    public void execute() { sound.setRadio(); }
}
