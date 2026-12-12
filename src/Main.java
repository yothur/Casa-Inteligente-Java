import command.*;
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
        Grupo andarSuperior = new Grupo("Andar Superior");
        Grupo quarto = new Grupo("Quarto");

        sala.adicionar(new Lampada("Lâmpada da sala"));
        sala.adicionar(new Televisao("TV da sala"));
        cozinha.adicionar(new Lampada("Lâmpada da cozinha"));
        Lampada lampadaQuarto = new Lampada("Lâmpada do quarto");
        ArCondicionado arQuarto = new ArCondicionado("Ar do quarto");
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



        List<Comando> lista = new ArrayList<>();
        lista.add(new DesligarComando(terreo));
        lista.add(new DesligarComando(lampadaQuarto));
        lista.add(new AjustarTemperaturaComando(arQuarto, 22));
        lista.add(new LigarComando(arQuarto));
        MacroComando boaNoite = new MacroComando("Boa noite", lista);

        ControleRemoto controle = new ControleRemoto();

        casa.ligar();
        controle.definirBotao(0, boaNoite);
        controle.pressionar(0);
        controle.pressionar(3);
        System.out.println(arQuarto.getTemperatura());
        controle.desfazer();
        System.out.println(arQuarto.getTemperatura());
        controle.refazer();
        log.imprimir();
    }
}
