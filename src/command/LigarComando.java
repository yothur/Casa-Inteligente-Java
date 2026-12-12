package command;

import composite.Dispositivo;
import composite.ElementoCasa;

import java.util.ArrayList;
import java.util.List;

public class LigarComando implements Comando{
    public ElementoCasa elemento;
    public List<Dispositivo> desligados = new ArrayList<>();

    public LigarComando(ElementoCasa elemento){
        this.elemento = elemento;
    }

    @Override
    public void executar() {
        desligados.clear();
        for (Dispositivo d : elemento.dispositivos()){
            if (!d.estado){
                desligados.add(d);
            }
        }
        elemento.ligar();
    }

    @Override
    public void desfazer() {
        for (Dispositivo d : desligados){
            d.desligar();
        }
    }

    @Override
    public String descricao() {
        return "Ligar " + elemento.nome();
    }
}
