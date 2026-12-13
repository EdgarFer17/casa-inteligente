package command;

import composite.ArCondicionado;
import java.util.Stack;

public class AjustarTemperaturaComando implements Comando {
    private ArCondicionado ar;
    private int novaTemperatura;
    private Stack<Integer> historicoTemperaturas;

    public AjustarTemperaturaComando(ArCondicionado ar, int graus) {
        if (ar == null) {
            throw new IllegalArgumentException("O ar-condicionado não pode ser nulo.");
        }
        this.ar = ar;
        this.novaTemperatura = graus;
        this.historicoTemperaturas = new Stack<Integer>();
    }

    @Override
    public void executar() {
        this.historicoTemperaturas.push(Integer.valueOf(this.ar.getTemperatura()));
        this.ar.ajustarTemperatura(this.novaTemperatura);
    }

    @Override
    public void desfazer() {
        if (this.historicoTemperaturas.isEmpty()) {
            return;
        }
        int temperaturaAnterior = this.historicoTemperaturas.pop().intValue();
        this.ar.ajustarTemperatura(temperaturaAnterior);
    }

    @Override
    public String descricao() {
        return "Ajustar " + this.ar.nome() + " para " + this.novaTemperatura + " °C";
    }
}
