public class SecurityDisarmCommand implements Command {
    private final SecurityControl security;

    public SecurityDisarmCommand(SecurityControl security) { this.security = security; }

    @Override
    public void execute() { security.disarm(); }
}
