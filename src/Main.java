import command.AjustarTemperaturaComando;
import command.Comando;
import command.ControleRemoto;
import command.DesligarComando;
import command.LigarComando;
import command.MacroComando;
import composite.ArCondicionado;
import composite.Grupo;
import composite.Lampada;
import composite.Televisao;
import observer.AlertaConsumo;
import observer.LogEventos;
import observer.PainelConsumo;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        Grupo casa = new Grupo("Casa");
        Grupo terreo = new Grupo("Térreo");
        Grupo sala = new Grupo("Sala");
        Grupo cozinha = new Grupo("Cozinha");
        Grupo andarSuperior = new Grupo("Andar superior");
        Grupo quarto = new Grupo("Quarto");

        Lampada lampadaSala = new Lampada("Lâmpada da sala");
        Televisao tvSala = new Televisao("TV da sala");
        Lampada lampadaCozinha = new Lampada("Lâmpada da cozinha");
        Lampada lampadaQuarto = new Lampada("Lâmpada do quarto");
        ArCondicionado arQuarto = new ArCondicionado("Ar do quarto");

        sala.adicionar(lampadaSala);
        sala.adicionar(tvSala);
        cozinha.adicionar(lampadaCozinha);
        quarto.adicionar(lampadaQuarto);
        quarto.adicionar(arQuarto);

        terreo.adicionar(sala);
        terreo.adicionar(cozinha);
        andarSuperior.adicionar(quarto);
        casa.adicionar(terreo);
        casa.adicionar(andarSuperior);

        PainelConsumo painel = new PainelConsumo(casa);
        LogEventos log = new LogEventos();
        AlertaConsumo alerta = new AlertaConsumo(casa, 1000);

        casa.inscreverEmTodos(painel);
        casa.inscreverEmTodos(log);
        casa.inscreverEmTodos(alerta);

        List<Comando> comandosBoaNoite = new ArrayList<>();
        comandosBoaNoite.add(new DesligarComando(terreo));
        comandosBoaNoite.add(new DesligarComando(lampadaQuarto));
        comandosBoaNoite.add(new AjustarTemperaturaComando(arQuarto, 22));
        comandosBoaNoite.add(new LigarComando(arQuarto));
        MacroComando boaNoite = new MacroComando("Boa noite", comandosBoaNoite);

        ControleRemoto controle = new ControleRemoto();
        controle.definirBotao(0, new LigarComando(sala));
        controle.definirBotao(1, new LigarComando(lampadaCozinha));
        controle.definirBotao(2, boaNoite);
        controle.definirBotao(3, new AjustarTemperaturaComando(arQuarto, 18));

        System.out.println("Passo 1 (início): " + (int) casa.consumoWatts() + " W");

        controle.pressionar(0);
        System.out.println("Passo 2 (pressionar 0): " + (int) casa.consumoWatts() + " W");

        controle.pressionar(1);
        System.out.println("Passo 3 (pressionar 1): " + (int) casa.consumoWatts() + " W");

        controle.pressionar(2);
        System.out.println("Passo 4 (pressionar 2): " + (int) casa.consumoWatts() + " W");

        controle.desfazer();
        System.out.println("Passo 5 (desfazer): " + (int) casa.consumoWatts() + " W");

        controle.refazer();
        System.out.println("Passo 6 (refazer): " + (int) casa.consumoWatts() + " W");

        controle.pressionar(3);
        System.out.println("Passo 7 (pressionar 3): " + (int) casa.consumoWatts() + " W");

        controle.desfazer();
        System.out.println("Passo 8 (desfazer): " + (int) casa.consumoWatts() + " W");

        controle.desfazer();
        System.out.println("Passo 9 (desfazer): " + (int) casa.consumoWatts() + " W");

        controle.desfazer();
        controle.desfazer();
        System.out.println("Passo 10 (desfazer duas vezes): " + (int) casa.consumoWatts() + " W");

        controle.desfazer();
        System.out.println("Passo 11 (desfazer): " + (int) casa.consumoWatts() + " W");

        System.out.println("--- Log de eventos ---");
        log.imprimir();
    }
}