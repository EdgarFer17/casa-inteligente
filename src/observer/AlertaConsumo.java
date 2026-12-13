package observer;

import composite.Dispositivo;
import composite.ElementoCasa;

public class AlertaConsumo implements ObservadorCasa {
    private ElementoCasa casa;
    private double limiteWatts;
    private boolean acimaDoLimite;

    public AlertaConsumo(ElementoCasa casa, double limiteWatts) {
        if (casa == null) {
            throw new IllegalArgumentException("A casa não pode ser nula.");
        }
        if (limiteWatts < 0) {
            throw new IllegalArgumentException("O limite em watts não pode ser negativo.");
        }
        this.casa = casa;
        this.limiteWatts = limiteWatts;
        this.acimaDoLimite = casa.consumoWatts() > limiteWatts;
    }

    @Override
    public void dispositivoMudou(Dispositivo d) {
        double consumoAtual = this.casa.consumoWatts();
        if (consumoAtual > this.limiteWatts) {
            if (!this.acimaDoLimite) {
                this.acimaDoLimite = true;
                System.out.println("ALERTA: consumo total ("
                        + Dispositivo.formatarWatts(consumoAtual)
                        + " W) ultrapassou o limite de "
                        + Dispositivo.formatarWatts(this.limiteWatts) + " W!");
            }
        } else {
            this.acimaDoLimite = false;
        }
    }
}
