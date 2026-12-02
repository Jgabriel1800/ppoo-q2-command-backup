import java.io.Serializable;

/**
 * Interface do padrão Command.
 * Estende Serializable para que os comandos possam ser gravados em disco
 * pelo store() e recriados pelo load() do ControleRemoto.
 */
public interface Command extends Serializable {
    void execute();
}
