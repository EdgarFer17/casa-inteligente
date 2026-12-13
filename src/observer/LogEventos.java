package observer;

import composite.Dispositivo;
import java.util.ArrayList;
import java.util.List;

public class LogEventos implements ObservadorCasa {
    private List<String> eventos;

    public LogEventos() {
        this.eventos = new ArrayList<String>();
    }

    @Override
    public void dispositivoMudou(Dispositivo d) {
        String estado = d.estaLigado() ? "ligado" : "desligado";
        this.eventos.add(d.nome() + ": " + estado);
    }

    public void imprimir() {
        for (int i = 0; i < this.eventos.size(); i++) {
            System.out.println(this.eventos.get(i));
        }
    }

    public List<String> getEventos() {
        return new ArrayList<String>(this.eventos);
    }
}
