package observer;

import composite.Dispositivo;
import composite.Grupo;

public class AlertaConsumo implements ObservadorCasa{

    public Grupo casa;
    public double limite;
    public boolean acima = false;

    public AlertaConsumo(Grupo casa, double limite){
        this.casa = casa;
        this.limite = limite;
    }

    @Override
    public void dispositivoMudou(Dispositivo d) {
        boolean passouLimite = casa.consumoWatts() > limite;
        if (passouLimite && !acima){
            System.out.println("Alerta: consumo passou de " + (int) limite + " W");
        }
        acima = passouLimite;
    }
}
