package command;

import composite.Dispositivo;
import composite.ElementoCasa;

import java.util.ArrayList;
import java.util.List;

public class DesligarComando implements Comando{

    public ElementoCasa elemento;
    public List<Dispositivo> ligados = new ArrayList<>();

    public DesligarComando(ElementoCasa elemento){
        this.elemento = elemento;
    }

    @Override
    public void executar() {
        ligados.clear();
        for (Dispositivo d : elemento.dispositivos()){
            if (d.estado){
                ligados.add(d);
            }
        }
        elemento.desligar();
    }

    @Override
    public void desfazer() {
        for (Dispositivo d : ligados){
            d.ligar();
        }
    }

    @Override
    public String descricao() {
        return "Desligar " + elemento.nome();
    }
}
