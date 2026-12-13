package command;

import java.util.ArrayList;
import java.util.List;

public class MacroComando implements Comando {
    private String nome;
    private List<Comando> comandos;

    public MacroComando(String nome, List<Comando> comandos) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome da macro não pode ser vazio.");
        }
        if (comandos == null) {
            throw new IllegalArgumentException("A lista de comandos não pode ser nula.");
        }
        this.nome = nome;
        this.comandos = new ArrayList<Comando>(comandos);
    }

    @Override
    public void executar() {
        for (int i = 0; i < this.comandos.size(); i++) {
            this.comandos.get(i).executar();
        }
    }

    @Override
    public void desfazer() {
        for (int i = this.comandos.size() - 1; i >= 0; i--) {
            this.comandos.get(i).desfazer();
        }
    }

    @Override
    public String descricao() {
        return this.nome;
    }
}
