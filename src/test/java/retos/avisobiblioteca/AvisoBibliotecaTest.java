package retos.avisobiblioteca;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.junit.jupiter.api.Test;

class AvisoBibliotecaTest {

    @Test
    void mainMuestraLosAvisosYLosRechazosEsperados() {
        PrintStream salidaOriginal = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        try (PrintStream captura = new PrintStream(buffer, true, StandardCharsets.UTF_8)) {
            try {
                System.setOut(captura);
                new Main().main();
            } finally {
                System.setOut(salidaOriginal);
            }
            captura.flush();
        }
        String salida = buffer.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
        String esperada = String.join("\n", List.of(
                "Devolución / pantalla / 3",
                "Préstamo / correo / 1",
                "Reserva / pantalla / 1",
                "Aviso / correo / 2",
                "Renovación / correo / 1",
                "El asunto no puede estar vacío.",
                "La prioridad debe estar entre 1 y 3.")) + "\n";

        assertEquals(esperada, salida);
    }

    @Test
    void construyeAvisosConValoresPorDefectoEnCualquierOrdenYConservaElPrimero() {
        AvisoBuilder builder = new AvisoBuilder();

        Aviso devolucion = builder.asunto("Devolución").canal("pantalla").prioridad(3).construir();
        Aviso prestamo = builder.asunto("Préstamo").construir();
        Aviso reserva = builder.asunto("Reserva").canal("pantalla").construir();
        Aviso aviso = builder.asunto("Aviso").prioridad(2).construir();
        Aviso renovacion = builder.asunto("Renovación").prioridad(1).construir();
        Aviso traslado = builder.asunto("Traslado").prioridad(2).canal("pantalla").construir();

        assertEquals("Devolución / pantalla / 3", devolucion.toString());
        assertEquals("Préstamo / correo / 1", prestamo.toString());
        assertEquals("Reserva / pantalla / 1", reserva.toString());
        assertEquals("Aviso / correo / 2", aviso.toString());
        assertEquals("Renovación / correo / 1", renovacion.toString());
        assertEquals("Traslado / pantalla / 2", traslado.toString());
        assertEquals("Devolución / pantalla / 3", devolucion.toString());
    }

    @Test
    void rechazaAsuntosVaciosOSoloConEspacios() {
        AvisoBuilder builder = new AvisoBuilder();

        IllegalArgumentException vacio = assertThrows(IllegalArgumentException.class,
                () -> builder.asunto("").construir());
        IllegalArgumentException espacios = assertThrows(IllegalArgumentException.class,
                () -> builder.asunto("   ").construir());

        assertEquals("El asunto no puede estar vacío.", vacio.getMessage());
        assertEquals("El asunto no puede estar vacío.", espacios.getMessage());
    }

    @Test
    void rechazaPrioridadesFueraDeRango() {
        AvisoBuilder builder = new AvisoBuilder();

        IllegalArgumentException cero = assertThrows(IllegalArgumentException.class,
                () -> builder.asunto("Aviso").prioridad(0).construir());
        IllegalArgumentException cuatro = assertThrows(IllegalArgumentException.class,
                () -> builder.asunto("Aviso").prioridad(4).construir());

        assertEquals("La prioridad debe estar entre 1 y 3.", cero.getMessage());
        assertEquals("La prioridad debe estar entre 1 y 3.", cuatro.getMessage());
    }
}
