package comportamiento.state;

// Interfaz del Estado.

// Guía. Contrato que comparten los tipos que implementan Estado.
public interface Estado {

    void insertarMoneda();

    void devolverMoneda();

    void presionarBoton();

    void dispensar();
}
