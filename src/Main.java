public class Main {
    private static final String ARQUIVO = "historico.dat";

    public static void main(String[] args) {
        Light luzSala = new Light("Sala");
        Light luzCozinha = new Light("Cozinha");
        TV tv = new TV("Sala");
        Sound som = new Sound("Sala");
        CeilingFan ventilador = new CeilingFan("Quarto");
        GarageDoor garagem = new GarageDoor();
        Hottub banheira = new Hottub();
        SecurityControl alarme = new SecurityControl();

        new java.io.File(ARQUIVO).delete(); // começa a simulação do zero
        ControleRemoto controle = new ControleRemoto(ARQUIVO);

        System.out.println("=== Configurando a casa ===");
        controle.executar(new LightOnCommand(luzSala));
        controle.executar(new LightOnCommand(luzCozinha));
        controle.executar(new LightOffCommand(luzCozinha));
        controle.executar(new TvOnCommand(tv));
        controle.executar(new TvSetInputChannelCommand(tv, 7));
        controle.executar(new TvSetVolumeCommand(tv, 15));
        controle.executar(new SoundOnCommand(som));
        controle.executar(new SoundSetRadioCommand(som));
        controle.executar(new SoundSetVolumeCommand(som, 8));
        controle.executar(new CeilingFanHighCommand(ventilador));
        controle.executar(new CeilingFanMediumCommand(ventilador));
        controle.executar(new GarageDoorUpCommand(garagem));
        controle.executar(new GarageDoorDownCommand(garagem));
        controle.executar(new HottubCirculateCommand(banheira));
        controle.executar(new HottubJetsOnCommand(banheira));
        controle.executar(new HottubSetTemperatureCommand(banheira, 38));
        controle.executar(new SecurityArmCommand(alarme));

        System.out.println("\n=== Estado da casa ===");
        System.out.println(luzSala.estado());
        System.out.println(luzCozinha.estado());
        System.out.println(tv.estado());
        System.out.println(som.estado());
        System.out.println(ventilador.estado());
        System.out.println(garagem.estado());
        System.out.println(banheira.estado());
        System.out.println(alarme.estado());

        // ---------- PANE ELÉTRICA ----------
        // Tudo que estava na memória se perde: dispositivos e controle.
        System.out.println("\n*** PANE ELÉTRICA! Memória perdida ***");
        luzSala = null; luzCozinha = null; tv = null; som = null;
        ventilador = null; garagem = null; banheira = null; alarme = null;
        controle = null;

        // ---------- RESTAURAÇÃO ----------
        System.out.println("\n=== Restaurando a partir do disco ===");
        ControleRemoto novoControle = new ControleRemoto(ARQUIVO);
        novoControle.recuperar();
        System.out.println("Comandos no histórico: " + novoControle.tamanhoHistorico());

        // Depois de restaurada, a casa continua funcionando normalmente
        // e uma segunda pane também deve ser recuperada sem duplicar nada.
        System.out.println("\n*** SEGUNDA PANE ELÉTRICA! ***");
        novoControle = null;
        ControleRemoto controle3 = new ControleRemoto(ARQUIVO);
        controle3.recuperar();
        System.out.println("Comandos no histórico: " + controle3.tamanhoHistorico());
    }
}
