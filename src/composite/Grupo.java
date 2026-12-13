package composite;

import java.util.ArrayList;
import java.util.List;
import observer.ObservadorCasa;

public class Grupo implements ElementoCasa {
    private String nome;
    private List<ElementoCasa> filhos;

    public Grupo(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do grupo não pode ser vazio.");
        }
        this.nome = nome;
        this.filhos = new ArrayList<ElementoCasa>();
    }

    public void adicionar(ElementoCasa elemento) {
        if (elemento == null) {
            throw new IllegalArgumentException("O elemento não pode ser nulo.");
        }
        if (elemento == this || elemento.contem(this)) {
            throw new IllegalArgumentException("Um grupo não pode ser adicionado dentro de si mesmo.");
        }
        this.filhos.add(elemento);
    }

    public void remover(ElementoCasa elemento) {
        this.filhos.remove(elemento);
    }

    @Override
    public String nome() {
        return this.nome;
    }

    @Override
    public void ligar() {
        for (int i = 0; i < this.filhos.size(); i++) {
            this.filhos.get(i).ligar();
        }
    }

    @Override
    public void desligar() {
        for (int i = 0; i < this.filhos.size(); i++) {
            this.filhos.get(i).desligar();
        }
    }

    @Override
    public double consumoWatts() {
        double soma = 0.0;
        for (int i = 0; i < this.filhos.size(); i++) {
            soma = soma + this.filhos.get(i).consumoWatts();
        }
        return soma;
    }

    @Override
    public void exibir(int nivel) {
        String recuo = "";
        for (int i = 0; i < nivel; i++) {
            recuo = recuo + "  ";
        }
        System.out.println(recuo + this.nome + " (" + Dispositivo.formatarWatts(consumoWatts()) + " W)");
        for (int i = 0; i < this.filhos.size(); i++) {
            this.filhos.get(i).exibir(nivel + 1);
        }
    }

    @Override
    public void inscreverEmTodos(ObservadorCasa o) {
        for (int i = 0; i < this.filhos.size(); i++) {
            this.filhos.get(i).inscreverEmTodos(o);
        }
    }

    @Override
    public List<Dispositivo> obterDispositivos() {
        List<Dispositivo> lista = new ArrayList<Dispositivo>();
        for (int i = 0; i < this.filhos.size(); i++) {
            List<Dispositivo> dispositivosFilho = this.filhos.get(i).obterDispositivos();
            for (int j = 0; j < dispositivosFilho.size(); j++) {
                lista.add(dispositivosFilho.get(j));
            }
        }
        return lista;
    }

    @Override
    public boolean contem(ElementoCasa elemento) {
        if (this == elemento) {
            return true;
        }
        for (int i = 0; i < this.filhos.size(); i++) {
            if (this.filhos.get(i).contem(elemento)) {
                return true;
            }
        }
        return false;
    }
}
