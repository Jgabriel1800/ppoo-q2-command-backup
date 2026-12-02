# Questão 2 – Backup e Restauração (Padrão Command com store()/load())

Lista Avaliativa II – Padrões de Projetos Orientados a Objetos.

**Problema:** a casa é automatizada por um controle remoto universal. Após uma pane elétrica,
os dispositivos devem voltar exatamente ao estado em que estavam. Para isso, cada comando
executado é gravado em disco (`store()`) e, depois da falha, os comandos são recarregados
(`load()`) e executados novamente na mesma ordem.

**Dispositivos do diagrama:** Sound, TV, CeilingFan, GarageDoor, Hottub, Light, SecurityControl.
