# Questão 2 – Backup e Restauração (Padrão Command com store()/load())

Lista Avaliativa II – Padrões de Projetos Orientados a Objetos.

**Problema:** a casa é automatizada por um controle remoto universal. Após uma pane elétrica,
os dispositivos devem voltar exatamente ao estado em que estavam. Para isso, cada comando
executado é gravado em disco (`store()`) e, depois da falha, os comandos são recarregados
(`load()`) e executados novamente na mesma ordem.

**Dispositivos do diagrama:** Sound, TV, CeilingFan, GarageDoor, Hottub, Light, SecurityControl.

## Como executar

```bash
javac -d out src/*.java
java -cp out Main
```

## Estrutura (papéis do padrão Command)

| Papel | Classes |
|---|---|
| **Command** | `Command` (interface, `Serializable`) |
| **ConcreteCommand** | 25 comandos, um por ação: `LightOnCommand`, `TvSetVolumeCommand`, `HottubSetTemperatureCommand`... |
| **Receiver** | `Light`, `TV`, `Sound`, `CeilingFan`, `GarageDoor`, `Hottub`, `SecurityControl` |
| **Invoker** | `ControleRemoto` — `executar()`, **`store()`**, **`load()`**, `recuperar()` |
| **Client** | `Main` — configura a casa, simula a pane e a restauração |

## Como funciona o backup

1. Cada `executar(cmd)` chama `cmd.execute()`, adiciona ao histórico e chama `store()`.
2. `store()` serializa a lista inteira em `historico.dat`.
3. Após a pane, um novo `ControleRemoto` chama `recuperar()`: `load()` recria os comandos (com seus
   dispositivos) e cada `execute()` é chamado na ordem original.

A evolução completa está no histórico de commits. Os prompts usados com a IA estão em [prompts.md](prompts.md).
