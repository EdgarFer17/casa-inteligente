package command;

import composite.Dispositivo;
import composite.ElementoCasa;
import java.util.List;
import java.util.Stack;

public class DesligarComando implements Comando {
    private ElementoCasa elemento;
    private Stack<List<Dispositivo>> historicoDispositivos;
    private Stack<boolean[]> historicoEstados;

    public DesligarComando(ElementoCasa elemento) {
        if (elemento == null) {
            throw new IllegalArgumentException("O elemento não pode ser nulo.");
        }
        this.elemento = elemento;
        this.historicoDispositivos = new Stack<List<Dispositivo>>();
        this.historicoEstados = new Stack<boolean[]>();
    }

    @Override
    public void executar() {
        List<Dispositivo> dispositivos = this.elemento.obterDispositivos();
        boolean[] estadosAnteriores = new boolean[dispositivos.size()];
        for (int i = 0; i < dispositivos.size(); i++) {
            estadosAnteriores[i] = dispositivos.get(i).estaLigado();
        }
        this.historicoDispositivos.push(dispositivos);
        this.historicoEstados.push(estadosAnteriores);

        this.elemento.desligar();
    }

    @Override
    public void desfazer() {
        if (this.historicoDispositivos.isEmpty()) {
            return;
        }
        List<Dispositivo> dispositivos = this.historicoDispositivos.pop();
        boolean[] estadosAnteriores = this.historicoEstados.pop();

        for (int i = 0; i < dispositivos.size(); i++) {
            if (estadosAnteriores[i]) {
                dispositivos.get(i).ligar();
            } else {
                dispositivos.get(i).desligar();
            }
        }
    }

    @Override
    public String descricao() {
        return "Desligar " + this.elemento.nome();
    }
}
