package retos.presupuestocapitulos;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.junit.jupiter.api.Test;

class PresupuestoCapitulosTest {

    @Test
    void mainMuestraElArbolDelPresupuestoYLosTotales() {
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
                "Capítulo principal",
                "  Material: 120 €",
                "  Montaje: 80 €",
                "  Subcapítulo",
                "    Partida: 50 €",
                "    Partida: 30 €",
                "Total capítulo principal: 280 €",
                "Total partida Material: 120 €",
                "Total capítulo vacío: 0 €")) + "\n";

        assertEquals(esperada, salida);
    }

    @Test
    void losCostesSeSumanDeFormaRecursivaATravesDelArbol() {
        Partida material = new Partida("Material", 120);
        Partida montaje = new Partida("Montaje", 80);
        Capitulo subcapitulo = new Capitulo("Subcapítulo");
        subcapitulo.agregar(new Partida("Partida", 50));
        subcapitulo.agregar(new Partida("Partida", 30));
        Capitulo principal = new Capitulo("Capítulo principal");
        principal.agregar(material);
        principal.agregar(montaje);
        principal.agregar(subcapitulo);

        assertEquals(120, material.coste());
        assertEquals(80, montaje.coste());
        assertEquals(80, subcapitulo.coste());
        assertEquals(280, principal.coste());

        Capitulo vacio = new Capitulo("Capítulo vacío");
        assertEquals(0, vacio.coste());

        Capitulo nivelUno = new Capitulo("Nivel uno");
        Capitulo nivelDos = new Capitulo("Nivel dos");
        nivelDos.agregar(new Partida("Partida", 10));
        nivelUno.agregar(nivelDos);
        assertEquals(10, nivelUno.coste());
    }

    @Test
    void agregarUnCapituloQueProvocaUnCicloLanzaExcepcionSinCambiarElArbol() {
        Capitulo principal = new Capitulo("Capítulo principal");
        Capitulo hijo = new Capitulo("Subcapítulo hijo");
        Capitulo nieto = new Capitulo("Subcapítulo nieto");
        principal.agregar(hijo);
        hijo.agregar(nieto);

        IllegalArgumentException errorAutoagregado = assertThrows(IllegalArgumentException.class,
                () -> principal.agregar(principal));
        assertEquals("Un capítulo no puede ser descendiente de sí mismo.", errorAutoagregado.getMessage());
        assertEquals(1, principal.getElementos().size());
        assertTrue(principal.getElementos().contains(hijo));

        IllegalArgumentException errorHijo = assertThrows(IllegalArgumentException.class,
                () -> hijo.agregar(principal));
        assertEquals("Un capítulo no puede ser descendiente de sí mismo.", errorHijo.getMessage());
        assertEquals(1, hijo.getElementos().size());
        assertTrue(hijo.getElementos().contains(nieto));

        IllegalArgumentException errorNieto = assertThrows(IllegalArgumentException.class,
                () -> nieto.agregar(principal));
        assertEquals("Un capítulo no puede ser descendiente de sí mismo.", errorNieto.getMessage());
        assertTrue(nieto.getElementos().isEmpty());

        assertEquals(1, principal.getElementos().size());
        assertTrue(principal.getElementos().contains(hijo));
        assertEquals(1, hijo.getElementos().size());
        assertTrue(hijo.getElementos().contains(nieto));
        assertTrue(nieto.getElementos().isEmpty());
    }
}
