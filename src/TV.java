import java.io.Serializable;

/** Receiver: televisão. */
public class TV implements Serializable {
    private final String local;
    private boolean ligada;
    private int canal;
    private int volume;

    public TV(String local) { this.local = local; }

    public void on()  { ligada = true;  System.out.println(local + " - TV ligada"); }
    public void off() { ligada = false; System.out.println(local + " - TV desligada"); }
    public void setInputChannel(int canal) { this.canal = canal; System.out.println(local + " - TV no canal " + canal); }
    public void setVolume(int volume) { this.volume = volume; System.out.println(local + " - TV volume " + volume); }

    public String estado() {
        return local + " TV: " + (ligada ? "ligada, canal " + canal + ", volume " + volume : "desligada");
    }
}
