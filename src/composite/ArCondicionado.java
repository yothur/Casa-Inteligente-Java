package composite;

public class ArCondicionado extends Dispositivo{

    public int temperatura = 24;

    public int getTemperatura(){
        return temperatura;
    }
    public void setTemperatura(int temperatura){
        this.temperatura = temperatura;
    }

    public ArCondicionado(String nome) {
        super(nome, 1200);
    }
}
