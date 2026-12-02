public class GarageDoorUpCommand implements Command {
    private final GarageDoor door;

    public GarageDoorUpCommand(GarageDoor door) { this.door = door; }

    @Override
    public void execute() { door.up(); }
}
