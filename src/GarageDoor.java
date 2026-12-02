import java.io.Serializable;

/** Receiver: porta da garagem. */
public class GarageDoor implements Serializable {
    private String situacao = "fechada";

    public void up()   { situacao = "aberta";  System.out.println("Porta da garagem aberta"); }
    public void down() { situacao = "fechada"; System.out.println("Porta da garagem fechada"); }
    public void stop() { situacao = "parada";  System.out.println("Porta da garagem parada"); }

    public String estado() { return "Porta da garagem: " + situacao; }
}
