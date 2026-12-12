package command;

import composite.ArCondicionado;

public class AjustarTemperaturaComando implements Comando{

    public ArCondicionado ar;
    public int graus;
    public int anterior;

    public AjustarTemperaturaComando(ArCondicionado ar, int graus){
        this.ar = ar;
        this.graus = graus;
    }

    @Override
    public void executar() {
        anterior = ar.getTemperatura();
        ar.setTemperatura(this.graus);
    }

    @Override
    public void desfazer() {
        ar.setTemperatura(this.anterior);
    }

    @Override
    public String descricao() {
        return "Ajustar " + ar.nome() + " para " + graus + " °C";
    }
}
