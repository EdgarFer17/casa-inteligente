package observer;

import composite.Dispositivo;
import composite.ElementoCasa;

public class PainelConsumo implements ObservadorCasa {
    private ElementoCasa casa;

    public PainelConsumo(ElementoCasa casa) {
        if (casa == null) {
            throw new IllegalArgumentException("A casa não pode ser nula.");
        }
        this.casa = casa;
    }

    @Override
    public void dispositivoMudou(Dispositivo d) {
        double consumoTotal = this.casa.consumoWatts();
        System.out.println("Painel: consumo total = " + Dispositivo.formatarWatts(consumoTotal) + " W");
    }
}
