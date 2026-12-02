import java.io.Serializable;

/** Receiver: aparelho de som. */
public class Sound implements Serializable {
    private final String local;
    private boolean ligado;
    private String fonte = "-";
    private int volume;

    public Sound(String local) { this.local = local; }

    public void on()  { ligado = true;  System.out.println(local + " - Som ligado"); }
    public void off() { ligado = false; System.out.println(local + " - Som desligado"); }
    public void setCd()    { fonte = "CD";    System.out.println(local + " - Som tocando CD"); }
    public void setDvd()   { fonte = "DVD";   System.out.println(local + " - Som tocando DVD"); }
    public void setRadio() { fonte = "Rádio"; System.out.println(local + " - Som no rádio"); }
    public void setVolume(int volume) { this.volume = volume; System.out.println(local + " - Som volume " + volume); }

    public String estado() {
        return local + " Som: " + (ligado ? "ligado, fonte " + fonte + ", volume " + volume : "desligado");
    }
}
