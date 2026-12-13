package command;

import java.util.Stack;

public class ControleRemoto {
    private Comando[] botoes;
    private Stack<Comando> pilhaDesfazer;
    private Stack<Comando> pilhaRefazer;

    public ControleRemoto() {
        this.botoes = new Comando[6];
        this.pilhaDesfazer = new Stack<Comando>();
        this.pilhaRefazer = new Stack<Comando>();
    }

    public void definirBotao(int numero, Comando comando) {
        if (numero < 0 || numero >= this.botoes.length) {
            System.out.println("Aviso: botão " + numero + " inválido (escolha de 0 a 5).");
            return;
        }
        this.botoes[numero] = comando;
    }

    public void pressionar(int numero) {
        if (numero < 0 || numero >= this.botoes.length) {
            System.out.println("Aviso: botão " + numero + " inválido (escolha de 0 a 5).");
            return;
        }
        Comando comando = this.botoes[numero];
        if (comando == null) {
            System.out.println("Aviso: botão " + numero + " está vazio.");
            return;
        }
        comando.executar();
        this.pilhaDesfazer.push(comando);
        this.pilhaRefazer.clear();
    }

    public void desfazer() {
        if (this.pilhaDesfazer.isEmpty()) {
            System.out.println("Aviso: não há nada para desfazer.");
            return;
        }
        Comando comando = this.pilhaDesfazer.pop();
        comando.desfazer();
        this.pilhaRefazer.push(comando);
    }

    public void refazer() {
        if (this.pilhaRefazer.isEmpty()) {
            System.out.println("Aviso: não há nada para refazer.");
            return;
        }
        Comando comando = this.pilhaRefazer.pop();
        comando.executar();
        this.pilhaDesfazer.push(comando);
    }
}
