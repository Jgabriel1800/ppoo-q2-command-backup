# Uso de IA nesta questão – Command (Backup e Restauração)

A lista exige o uso de IA e a documentação de todo o uso. Ferramenta usada: **Claude (Anthropic)**,
em 01/12/2026. Cada passo proposto pela IA corresponde a um commit, listado na tabela abaixo.

## Prompt utilizado

> Faça essa lista de atividades, pode criar o repositório no meu github para cada questão, faça todas
> elas de acordo com o que a atividade precisa. Além de fazer tudo preciso que crie um script para eu e
> meu amigo David explicar as modificações que foram feitas e mandar para o professor.

(Anexos enviados junto: `Lista_Avaliativa_II.pdf` e `pagamento.zip`.)

## Passo a passo proposto pela IA (1 commit por passo)

| Passo | O que a IA propôs | Commit |
|---|---|---|
| 1 | Implementar os 7 dispositivos do diagrama (receivers) | Etapa 1 |
| 2 | Interface `Command` + um comando concreto por ação | Etapa 2 |
| 3 | Invoker `ControleRemoto` com histórico em memória e um `Main` | Etapa 3 |
| 4 | `store()`/`load()` com serialização, `Command extends Serializable`, simular a pane | Etapa 4 |

## O que não serviu totalmente e como ajustamos

| Proposta inicial | Por que não serviu totalmente | Ajuste e por que melhora | Commit |
|---|---|---|---|
| Só `Command` era `Serializable` | `NotSerializableException: Light` — o comando guarda o dispositivo e ele também é gravado | Todos os dispositivos implementam `Serializable`; referências compartilhadas são preservadas | Etapa 5 |
| `recuperar()` chamava `executar()` | Cada comando reexecutado fazia `store()` e sobrescrevia o backup com uma lista parcial; uma nova pane durante a restauração perderia comandos | `recuperar()` só chama `execute()` e adota a lista carregada como histórico; o arquivo fica intacto | Etapa 6 |

## Como verificamos

Compilamos e executamos o programa após cada etapa (`javac -d out src/*.java` e `java -cp out Main`),
conferindo a saída com o que o enunciado pede.
