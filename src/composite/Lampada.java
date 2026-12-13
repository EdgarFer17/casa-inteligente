package composite;

public class Lampada extends Dispositivo {
    public Lampada(String nome) {
        super(nome, 10.0);
    }

    public Lampada(String nome, double potenciaWatts) {
        super(nome, potenciaWatts);
    }
}
