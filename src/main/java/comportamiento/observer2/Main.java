package comportamiento.observer2;

public class Main {

    // Guía. Distinguir el evento comunicado de la regla que decide si hay alerta.
    void main() {
        Credito credito = new Credito();

        // Crear usuarios y agregarlos como observadores.
        Usuario cenec = new Usuario(3000); // Establecemos el umbral.
        credito.agregarObservador(cenec);

        // Simular cambios.
        credito.setimporteActual(5000); // Añadimos el importe del crédito.
    }
}
