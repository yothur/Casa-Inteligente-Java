package observer;

import composite.Dispositivo;

import java.util.ArrayList;
import java.util.List;

public class LogEventos implements ObservadorCasa{
    public List<String> eventos = new ArrayList<>();


    @Override
    public void dispositivoMudou(Dispositivo d) {
        String texto = "desligado";
        if (d.estado){
            texto = "ligado";
        }
        eventos.add(d.nome() + ": " + texto);
    }

    public void imprimir(){
        for (String evento : eventos){
            System.out.println(evento);
        }
    }
}
