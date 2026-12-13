package composite;

public class ArCondicionado extends Dispositivo {
    private int temperatura;

    public ArCondicionado(String nome) {
        super(nome, 1200.0);
        this.temperatura = 24;
    }

    public ArCondicionado(String nome, double potenciaWatts) {
        super(nome, potenciaWatts);
        this.temperatura = 24;
    }

    public int getTemperatura() {
        return this.temperatura;
    }

    public void ajustarTemperatura(int graus) {
        this.temperatura = graus;
    }
}
