package composite;

import observer.ObservadorCasa;

public interface ElementoCasa {
    String nome();
    void ligar();
    void desligar();
    double consumoWatts();
    void exibir(int nivel);
    void inscreverEmTodos(ObservadorCasa o );
}
