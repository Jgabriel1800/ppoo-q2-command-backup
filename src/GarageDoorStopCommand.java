public class GarageDoorStopCommand implements Command {
    private final GarageDoor door;

    public GarageDoorStopCommand(GarageDoor door) { this.door = door; }

    @Override
    public void execute() { door.stop(); }
}
