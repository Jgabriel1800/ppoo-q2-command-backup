import java.io.Serializable;

/** Receiver: lâmpada. */
public class Light implements Serializable {
    private final String local;
    private boolean ligada;

    public Light(String local) { this.local = local; }

    public void on()  { ligada = true;  System.out.println(local + " - Luz ligada"); }
    public void off() { ligada = false; System.out.println(local + " - Luz desligada"); }

    public String estado() { return local + " Luz: " + (ligada ? "ligada" : "desligada"); }
}
