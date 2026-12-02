import java.io.Serializable;

/** Receiver: alarme/controle de segurança. */
public class SecurityControl implements Serializable {
    private boolean armado;

    public void arm()    { armado = true;  System.out.println("Alarme armado"); }
    public void disarm() { armado = false; System.out.println("Alarme desarmado"); }

    public String estado() { return "Alarme: " + (armado ? "armado" : "desarmado"); }
}
