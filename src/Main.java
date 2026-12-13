import command.AjustarTemperaturaComando;
import command.Comando;
import command.ControleRemoto;
import command.DesligarComando;
import command.LigarComando;
import command.MacroComando;
import composite.ArCondicionado;
import composite.Dispositivo;
import composite.Grupo;
import composite.Lampada;
import composite.Televisao;
import java.util.ArrayList;
import java.util.List;
import observer.AlertaConsumo;
import observer.LogEventos;
import observer.PainelConsumo;

public class Main {
    public static void main(String[] args) {
        Grupo casa = new Grupo("Casa");

        Grupo terreo = new Grupo("Térreo");
        Grupo sala = new Grupo("Sala");
        Lampada lampadaSala = new Lampada("Lâmpada da sala");
        Televisao tvSala = new Televisao("TV da sala");
        sala.adicionar(lampadaSala);
        sala.adicionar(tvSala);

        Grupo cozinha = new Grupo("Cozinha");
        Lampada lampadaCozinha = new Lampada("Lâmpada da cozinha");
        cozinha.adicionar(lampadaCozinha);

        terreo.adicionar(sala);
        terreo.adicionar(cozinha);

        Grupo andarSuperior = new Grupo("Andar superior");
        Grupo quarto = new Grupo("Quarto");
        Lampada lampadaQuarto = new Lampada("Lâmpada do quarto");
        ArCondicionado arQuarto = new ArCondicionado("Ar do quarto");
        quarto.adicionar(lampadaQuarto);
        quarto.adicionar(arQuarto);

        andarSuperior.adicionar(quarto);

        casa.adicionar(terreo);
        casa.adicionar(andarSuperior);

        PainelConsumo painel = new PainelConsumo(casa);
        LogEventos log = new LogEventos();
        AlertaConsumo alerta = new AlertaConsumo(casa, 1000.0);

        casa.inscreverEmTodos(painel);
        casa.inscreverEmTodos(log);
        casa.inscreverEmTodos(alerta);

        List<Comando> comandosBoaNoite = new ArrayList<Comando>();
        comandosBoaNoite.add(new DesligarComando(terreo));
        comandosBoaNoite.add(new DesligarComando(lampadaQuarto));
        comandosBoaNoite.add(new AjustarTemperaturaComando(arQuarto, 22));
        comandosBoaNoite.add(new LigarComando(arQuarto));
        MacroComando cenaBoaNoite = new MacroComando("Cena Boa noite", comandosBoaNoite);

        ControleRemoto controle = new ControleRemoto();
        controle.definirBotao(0, new LigarComando(sala));
        controle.definirBotao(1, new LigarComando(lampadaCozinha));
        controle.definirBotao(2, cenaBoaNoite);
        controle.definirBotao(3, new AjustarTemperaturaComando(arQuarto, 18));

        System.out.println("=== Passo 1: Início (tudo desligado) ===");
        casa.exibir(0);
        imprimirConsumoTotal(casa);

        System.out.println("\n=== Passo 2: pressionar(0) -> Ligar a sala ===");
        controle.pressionar(0);
        imprimirConsumoTotal(casa);

        System.out.println("\n=== Passo 3: pressionar(1) -> Ligar a lâmpada da cozinha ===");
        controle.pressionar(1);
        imprimirConsumoTotal(casa);

        System.out.println("\n=== Passo 4: pressionar(2) -> Cena \"Boa noite\" ===");
        controle.pressionar(2);
        System.out.println("Temperatura do ar: " + arQuarto.getTemperatura() + " °C");
        imprimirConsumoTotal(casa);

        System.out.println("\n=== Passo 5: desfazer() ===");
        controle.desfazer();
        System.out.println("Temperatura do ar: " + arQuarto.getTemperatura() + " °C");
        imprimirConsumoTotal(casa);

        System.out.println("\n=== Passo 6: refazer() ===");
        controle.refazer();
        System.out.println("Temperatura do ar: " + arQuarto.getTemperatura() + " °C");
        imprimirConsumoTotal(casa);

        System.out.println("\n=== Passo 7: pressionar(3) -> Ajustar o ar para 18 °C ===");
        controle.pressionar(3);
        System.out.println("Temperatura do ar: " + arQuarto.getTemperatura() + " °C");
        imprimirConsumoTotal(casa);

        System.out.println("\n=== Passo 8: desfazer() ===");
        controle.desfazer();
        System.out.println("Temperatura do ar: " + arQuarto.getTemperatura() + " °C");
        imprimirConsumoTotal(casa);

        System.out.println("\n=== Passo 9: desfazer() -> Cena \"Boa noite\" desfeita ===");
        controle.desfazer();
        System.out.println("Temperatura do ar: " + arQuarto.getTemperatura() + " °C");
        imprimirConsumoTotal(casa);

        System.out.println("\n=== Passo 10: desfazer() duas vezes ===");
        controle.desfazer();
        controle.desfazer();
        imprimirConsumoTotal(casa);

        System.out.println("\n=== Passo 11: desfazer() (pilha vazia) ===");
        controle.desfazer();
        imprimirConsumoTotal(casa);

        System.out.println("\n=== Log de Eventos ===");
        log.imprimir();
    }

    private static void imprimirConsumoTotal(Grupo casa) {
        System.out.println("Consumo total: " + Dispositivo.formatarWatts(casa.consumoWatts()) + " W");
    }
}
