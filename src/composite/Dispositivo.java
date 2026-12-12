package composite;

public abstract class Dispositivo implements ElementoCasa{
    public String nome;
    public double potencia;
    public boolean estado;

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
        this.estado = true;
    }

    @Override
    public void desligar() {
        this.estado = false;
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
}
