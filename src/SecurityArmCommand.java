public class SecurityArmCommand implements Command {
    private final SecurityControl security;

    public SecurityArmCommand(SecurityControl security) { this.security = security; }

    @Override
    public void execute() { security.arm(); }
}
