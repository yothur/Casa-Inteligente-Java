package command;

import java.util.ArrayList;
import java.util.List;

public class ControleRemoto {

    public Comando[] botoes = new Comando[6];
    public List<Comando> historico = new ArrayList<>();
    public List<Comando> refazer = new ArrayList<>();

    public void definirBotao(int numero,  Comando comando){
        botoes[numero] = comando;
    }

    public void pressionar(int numero){
        if (numero < 0 || numero > 5 || botoes[numero] == null){
            System.out.println("Botão vazio");
            return;
        }
        Comando c = botoes[numero];
        c.executar();
        historico.add(c);
        refazer.clear();
    }

    public void desfazer(){
        if (historico.isEmpty()) {
            System.out.println("Nada para desfazer");
            return;
        }
        Comando c = historico.removeLast();
        c.desfazer();
        refazer.add(c);
    }

    public void refazer() {
        if (refazer.isEmpty()){
            System.out.println("Nada para refazer");
            return;
        }
        Comando c = refazer.removeLast();
        c.executar();
        historico.add(c);
    }
}
