package command;

import java.util.List;

public class MacroComando implements Comando{

    public String nome;
    public List<Comando> comandos;

    public MacroComando(String nome, List<Comando> comandos){
        this.nome = nome;
        this.comandos = comandos;
    }

    @Override
    public void executar() {
        for (Comando c : comandos){
            c.executar();
        }
    }

    @Override
    public void desfazer() {
        for (int i = comandos.size() -1; i >=0 ; i--) {
            comandos.get(i).desfazer();
        }
    }

    @Override
    public String descricao() {
        return nome;
    }
}
