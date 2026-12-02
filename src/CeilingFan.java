import java.io.Serializable;

/** Receiver: ventilador de teto. */
public class CeilingFan implements Serializable {
    public static final int OFF = 0, LOW = 1, MEDIUM = 2, HIGH = 3;

    private final String local;
    private int speed = OFF;

    public CeilingFan(String local) { this.local = local; }

    public void high()   { speed = HIGH;   System.out.println(local + " - Ventilador em velocidade alta"); }
    public void medium() { speed = MEDIUM; System.out.println(local + " - Ventilador em velocidade média"); }
    public void low()    { speed = LOW;    System.out.println(local + " - Ventilador em velocidade baixa"); }
    public void off()    { speed = OFF;    System.out.println(local + " - Ventilador desligado"); }
    public int getSpeed() { return speed; }

    public String estado() {
        String[] nomes = {"desligado", "baixa", "média", "alta"};
        return local + " Ventilador: " + nomes[speed];
    }
}
