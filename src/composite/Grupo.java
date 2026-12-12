package composite;

import observer.ObservadorCasa;

import java.util.ArrayList;
import java.util.List;

public class Grupo implements ElementoCasa{

    public String nome;

    public Grupo(String nome) {
        this.nome = nome;
    }

    public List<ElementoCasa> elementosCasa = new ArrayList<>();

    public boolean adicionar(ElementoCasa elementoCasa){
        if (elementoCasa == this){
            throw new IllegalArgumentException("um grupo não pode ser adicionado dentro de si mesmo");

        }
        return elementosCasa.add(elementoCasa);
    }

    public boolean remover(ElementoCasa elementoCasa){
        return elementosCasa.remove(elementoCasa);
    }

    @Override
    public String nome() {
        return nome;
    }

    @Override
    public void ligar(){
        for (ElementoCasa elementoCasa : elementosCasa){
            elementoCasa.ligar();
        }
    }
    @Override
    public void desligar(){
        for (ElementoCasa elementoCasa : elementosCasa){
            elementoCasa.desligar();
        }
    }

    @Override
    public double consumoWatts(){
        double soma = 0;
        for (ElementoCasa elementoCasa : elementosCasa){
            soma += elementoCasa.consumoWatts();
        }
        return soma;
    }

    @Override
    public void exibir(int nivel) {
        for (int i = 0; i < nivel; i++) {
            System.out.print("  ");
        }
        System.out.println(this.nome + " (" + (int) consumoWatts() + " W" + ")");
        for (ElementoCasa elementoCasa : elementosCasa){
            elementoCasa.exibir(nivel + 1);
        }
    }

    @Override
    public void inscreverEmTodos(ObservadorCasa o){
        for (ElementoCasa elementoCasa : elementosCasa){
            elementoCasa.inscreverEmTodos(o);
        }
    }

    @Override
    public List<Dispositivo> dispositivos(){
        List<Dispositivo> lista = new ArrayList<>();
        for (ElementoCasa elementoCasa: elementosCasa){
            lista.addAll(elementoCasa.dispositivos());
        }
        return lista;
    }
}
