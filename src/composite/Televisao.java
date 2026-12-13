package composite;

public class Televisao extends Dispositivo {
    public Televisao(String nome) {
        super(nome, 100.0);
    }

    public Televisao(String nome, double potenciaWatts) {
        super(nome, potenciaWatts);
    }
}
