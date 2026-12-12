package composite;

import observer.ObservadorCasa;

import java.util.ArrayList;
import java.util.List;

public abstract class Dispositivo implements ElementoCasa{
    public String nome;
    public double potencia;
    public boolean estado;
    public List<ObservadorCasa> observadores = new ArrayList<>();

    public Dispositivo(String nome, double potencia){
        this.nome = nome;
        this.potencia = potencia;
        this.estado = false;
    }

    @Override
    public String nome() {
        return nome;
    }

    @Override
    public void ligar() {
        if (!this.estado) {
            this.estado = true;
            avisar();
        }
    }

    @Override
    public void desligar() {
        if (this.estado) {
            this.estado = false;
            avisar();
        }
    }

    @Override
    public double consumoWatts() {
        if (!this.estado){
            return 0;
        }
        return potencia;
    }

    @Override
    public void exibir(int nivel) {
        for (int i = 0; i < nivel; i++) {
            System.out.print("  ");
        }
        String texto = "desligado";
        if (this.estado){
            texto = "ligado";
        }
        System.out.println(this.nome + " [" + texto + "]");

    }

    public void inscrever(ObservadorCasa o){
        observadores.add(o);
    }

    public void cancelar(ObservadorCasa o){
        observadores.remove(o);
    }

    public void avisar(){
        for (ObservadorCasa o: observadores){
            o.dispositivoMudou(this);
        }
    }

    @Override
    public void inscreverEmTodos(ObservadorCasa o){
        inscrever(o);
    }

    @Override
    public List<Dispositivo> dispositivos(){
        List<Dispositivo> lista = new ArrayList<>();
        lista.add(this);
        return lista;
    }
}
