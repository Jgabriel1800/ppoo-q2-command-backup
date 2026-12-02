public class GarageDoorDownCommand implements Command {
    private final GarageDoor door;

    public GarageDoorDownCommand(GarageDoor door) { this.door = door; }

    @Override
    public void execute() { door.down(); }
}
