package observer;

import composite.Dispositivo;
import composite.Grupo;

public class PainelConsumo implements ObservadorCasa{

    public Grupo casa;

    public PainelConsumo(Grupo casa){
       this.casa = casa;
    }

    @Override
    public void dispositivoMudou(Dispositivo d) {
        System.out.println("Painel: consumo total = " + (int) casa.consumoWatts() + " W");
    }
}
