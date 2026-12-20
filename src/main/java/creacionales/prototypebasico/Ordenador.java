package creacionales.prototypebasico;

// Interfaz Prototype
// Guía. Contrato que comparten los tipos que implementan Ordenador.
interface Ordenador extends Cloneable {
    Ordenador clonar(); // Método clonar

    void especificaciones(); // Método especificaciones
}
