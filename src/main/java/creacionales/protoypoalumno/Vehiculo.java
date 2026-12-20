package creacionales.protoypoalumno;

// Guía. Contrato que comparten los tipos que implementan Vehiculo.
public interface Vehiculo extends Cloneable {
    Vehiculo clonar();

    void especificaciones();
}
