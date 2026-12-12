import composite.ArCondicionado;
import composite.Grupo;
import composite.Lampada;
import composite.Televisao;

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
        quarto.adicionar(new Lampada("Lâmpada do quarto"));
        quarto.adicionar(new ArCondicionado("Ar do quarto"));

        terreo.adicionar(sala);
        terreo.adicionar(cozinha);
        andarSuperior.adicionar(quarto);
        casa.adicionar(terreo);
        casa.adicionar(andarSuperior);

        System.out.println(casa.consumoWatts());
        casa.ligar();
        System.out.println(casa.consumoWatts());
        sala.desligar();
        System.out.println(casa.consumoWatts());
        casa.exibir(0);
    }
}
