package creacionales.protoypoalumno;

public class App {

    // Guía. Rastrear la identidad de la referencia utilizada en cada llamada.
    void main() {
        Coche cochePrototipo = new Coche("Ford", 1993, 5);

        Coche nuevoCoche = cochePrototipo.clonar();
        nuevoCoche.especificaciones();

        Coche nuevoCoche2 = cochePrototipo.clonar();
        nuevoCoche2.especificaciones();

        Coche nuevoCoche3 = cochePrototipo.clonar();
        nuevoCoche2.especificaciones();
    }
}
