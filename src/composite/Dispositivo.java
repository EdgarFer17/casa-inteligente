package composite;

import java.util.ArrayList;
import java.util.List;
import observer.ObservadorCasa;

public abstract class Dispositivo implements ElementoCasa {
    private String nome;
    private double potenciaWatts;
    private boolean ligado;
    private List<ObservadorCasa> observadores;

    public Dispositivo(String nome, double potenciaWatts) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do dispositivo não pode ser vazio.");
        }
        if (potenciaWatts < 0) {
            throw new IllegalArgumentException("A potência não pode ser negativa.");
        }
        this.nome = nome;
        this.potenciaWatts = potenciaWatts;
        this.ligado = false;
        this.observadores = new ArrayList<ObservadorCasa>();
    }

    public static String formatarWatts(double watts) {
        if (watts == (long) watts) {
            return String.valueOf((long) watts);
        }
        return String.valueOf(watts);
    }

    @Override
    public String nome() {
        return this.nome;
    }

    public double getPotenciaWatts() {
        return this.potenciaWatts;
    }

    public boolean estaLigado() {
        return this.ligado;
    }

    @Override
    public double consumoWatts() {
        if (this.ligado) {
            return this.potenciaWatts;
        }
        return 0.0;
    }

    @Override
    public void ligar() {
        if (!this.ligado) {
            this.ligado = true;
            notificarObservadores();
        }
    }

    @Override
    public void desligar() {
        if (this.ligado) {
            this.ligado = false;
            notificarObservadores();
        }
    }

    public void inscrever(ObservadorCasa o) {
        if (o != null && !this.observadores.contains(o)) {
            this.observadores.add(o);
        }
    }

    public void cancelar(ObservadorCasa o) {
        this.observadores.remove(o);
    }

    private void notificarObservadores() {
        List<ObservadorCasa> copia = new ArrayList<ObservadorCasa>(this.observadores);
        for (int i = 0; i < copia.size(); i++) {
            copia.get(i).dispositivoMudou(this);
        }
    }

    @Override
    public void inscreverEmTodos(ObservadorCasa o) {
        inscrever(o);
    }

    @Override
    public void exibir(int nivel) {
        String recuo = "";
        for (int i = 0; i < nivel; i++) {
            recuo = recuo + "  ";
        }
        String estado = this.ligado ? "ligado" : "desligado";
        System.out.println(recuo + this.nome + " [" + estado + "]");
    }

    @Override
    public List<Dispositivo> obterDispositivos() {
        List<Dispositivo> lista = new ArrayList<Dispositivo>();
        lista.add(this);
        return lista;
    }

    @Override
    public boolean contem(ElementoCasa elemento) {
        return this == elemento;
    }
}
