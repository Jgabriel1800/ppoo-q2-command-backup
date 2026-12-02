import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Invoker do padrão Command com suporte a backup e restauração:
 *  - store(): grava em disco o histórico de comandos executados;
 *  - load():  lê o histórico do disco (recria os objetos de comando);
 *  - recuperar(): após uma falha, reexecuta os comandos na ordem.
 */
public class ControleRemoto {

    private final String arquivo;
    private List<Command> historico = new ArrayList<>();

    public ControleRemoto(String arquivo) { this.arquivo = arquivo; }

    public void executar(Command comando) {
        comando.execute();
        historico.add(comando);
        store(); // grava a cada comando: se a luz cair agora, nada se perde
    }

    /** Grava o histórico completo no arquivo. */
    public void store() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(arquivo))) {
            out.writeObject(historico);
        } catch (IOException e) {
            throw new RuntimeException("Falha ao gravar histórico", e);
        }
    }

    /** Lê o histórico gravado no arquivo. */
    @SuppressWarnings("unchecked")
    public List<Command> load() {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(arquivo))) {
            return (List<Command>) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException("Falha ao ler histórico", e);
        }
    }

    /** Recarrega os comandos e executa cada um na ordem em que foi gravado. */
    public void recuperar() {
        // AJUSTE: a versão da IA chamava executar(comando), que faz store()
        // a cada comando reexecutado. Como o novo controle começa com o
        // histórico vazio, o arquivo era SOBRESCRITO com uma lista parcial
        // (1 comando, depois 2, 3...). Se a luz caísse de novo no meio da
        // restauração, os comandos restantes seriam perdidos para sempre.
        // Agora a lista carregada vira o histórico atual e os comandos são
        // apenas reexecutados: o arquivo não é tocado durante a recuperação.
        historico = load();
        for (Command comando : historico) {
            comando.execute();
        }
    }

    public int tamanhoHistorico() { return historico.size(); }
}
