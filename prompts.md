# Prompts utilizados – Questão 2 – Command (Backup e Restauração)

Ferramenta: **Claude (Anthropic)**.

Cada prompt abaixo traz o texto exato enviado, um resumo da resposta da IA, o que fizemos com ela e o commit (etapa) relacionado.

---

## Prompt 1 – Passo a passo

**Prompt enviado:**
> Me dê um passo a passo para implementar o padrão Command com os métodos store() e load(), para restaurar dispositivos depois de uma pane elétrica.

**Resumo da resposta da IA:**
1. Implementar os *receivers*: os dispositivos do diagrama, com seus métodos e o estado que guardam.
2. Criar a interface `Command` com `execute()`.
3. Criar um comando concreto para cada ação, guardando o dispositivo e os parâmetros (volume, canal, temperatura), para que ele possa ser repetido igual depois.
4. Criar o *invoker* (controle remoto), que executa os comandos e guarda um histórico.
5. `store()`: gravar o histórico em disco, de preferência a cada comando, para não perder nada numa pane.
6. `load()`: ler o histórico de volta.
7. Recuperação: chamar `load()` e depois `execute()` em cada comando, na ordem original.
8. No `main`, simular a pane: descartar os objetos, criar um controle novo e recuperar.

**O que fizemos com isso / por que melhora:** Implementamos nessa ordem. Para gravar, usamos serialização (`ObjectOutputStream`).

**Commit relacionado:** Etapas 1, 2, 3 e 4

---

## Prompt 2 – Problema encontrado

**Prompt enviado:**
> Ao gravar o histórico com ObjectOutputStream deu NotSerializableException: Light. O que isso significa?

**Resumo da resposta da IA:**
- A serialização grava o **grafo inteiro** de objetos. O comando tem um atributo que aponta para `Light`, então a lâmpada também precisa ser gravada.
- Só a interface `Command` era `Serializable`. `Light` não era, e por isso veio a exceção.
- Soluções: fazer os dispositivos implementarem `Serializable`, ou guardar só um identificador do dispositivo e reconectar depois do `load()`.
- Detalhe útil: gravando a lista inteira num único `writeObject`, comandos que apontam para o mesmo dispositivo continuam apontando para o mesmo objeto depois do `load()`.

**O que fizemos com isso / por que melhora:** Todos os dispositivos passaram a implementar `Serializable`.

**Commit relacionado:** Etapa 5

---

## Prompt 3 – Problema encontrado

**Prompt enviado:**
> No meu recuperar() eu chamo executar(), que também faz store(). Que problema isso pode causar se houver outra pane durante a restauração?

**Resumo da resposta da IA:**
- O controle novo começa com o histórico vazio. Cada `executar()` adiciona um comando e chama `store()`, que **sobrescreve** o arquivo com uma lista parcial: 1, depois 2, depois 3 comandos.
- Se a luz cair de novo no meio da restauração, o arquivo fica só com os comandos reexecutados até ali, e o resto se perde.
- Também são gravações desnecessárias em disco.
- Correção: no `recuperar()`, usar a lista carregada como histórico atual e chamar só `execute()`, sem `store()`.

**O que fizemos com isso / por que melhora:** Aplicamos essa correção. O `main` agora simula duas panes seguidas, e o histórico continua com os 17 comandos.

**Commit relacionado:** Etapa 6

---

*Observação: a primeira versão do código foi gerada a partir de um pedido da solução completa (01/12); os prompts acima foram feitos em 02/12 para refazer o processo passo a passo e entender cada ajuste.*
