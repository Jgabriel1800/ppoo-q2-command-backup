import java.util.ArrayList;
import java.util.List;

/**
 * Invoker do padrão Command: executa comandos e guarda o histórico.
 */
public class ControleRemoto {

    private final List<Command> historico = new ArrayList<>();

    public void executar(Command comando) {
        comando.execute();
        historico.add(comando);
    }

    public int tamanhoHistorico() { return historico.size(); }
}
