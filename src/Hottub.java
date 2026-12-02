import java.io.Serializable;

/** Receiver: banheira de hidromassagem. */
public class Hottub implements Serializable {
    private boolean circulando;
    private boolean jatos;
    private int temperatura = 25;

    public void circulate() { circulando = true; System.out.println("Banheira circulando a água"); }
    public void jetsOn()    { jatos = true;  System.out.println("Banheira: jatos ligados"); }
    public void jetsOff()   { jatos = false; System.out.println("Banheira: jatos desligados"); }
    public void setTemperature(int temperatura) {
        this.temperatura = temperatura;
        System.out.println("Banheira: temperatura ajustada para " + temperatura + "°C");
    }

    public String estado() {
        return "Banheira: " + (circulando ? "circulando" : "parada") + ", jatos "
                + (jatos ? "ligados" : "desligados") + ", " + temperatura + "°C";
    }
}
