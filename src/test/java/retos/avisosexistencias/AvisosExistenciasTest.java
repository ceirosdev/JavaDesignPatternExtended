package retos.avisosexistencias;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.junit.jupiter.api.Test;

class AvisosExistenciasTest {

    @Test
    void mainMuestraLosAvisosDeExistenciasEsperados() {
        String salida = capturarSalida(() -> new Main().main());
        String esperada = String.join("\n", List.of(
                "Panel: existencias actualizadas a 7",
                "Registro de auditoría: existencias actualizadas a 7",
                "Registro de auditoría: existencias actualizadas a 4")) + "\n";

        assertEquals(esperada, salida);
    }

    @Test
    void elRegistroDuplicadoPorIdentidadNoRepiteAvisosYElPanelRetiradoDejaDeRecibirlos() {
        Articulo articulo = new Articulo(10);
        PanelExistencias panel = new PanelExistencias();
        RegistroAuditoria registro = new RegistroAuditoria();

        String salidaAltas = capturarSalida(() -> {
            articulo.registrar(panel);
            articulo.registrar(panel);
            articulo.registrar(registro);
        });
        assertEquals("", salidaAltas);
        assertEquals(10, articulo.getExistencias());

        String salidaSiete = capturarSalida(() -> articulo.cambiarExistencias(7));
        assertEquals(String.join("\n", List.of(
                "Panel: existencias actualizadas a 7",
                "Registro de auditoría: existencias actualizadas a 7")) + "\n", salidaSiete);
        assertEquals(7, articulo.getExistencias());

        String salidaRetiro = capturarSalida(() -> articulo.retirar(panel));
        assertEquals("", salidaRetiro);

        String salidaCuatro = capturarSalida(() -> articulo.cambiarExistencias(4));
        assertEquals("Registro de auditoría: existencias actualizadas a 4\n", salidaCuatro);
        assertEquals(4, articulo.getExistencias());

        String salidaRepeticion = capturarSalida(() -> articulo.cambiarExistencias(4));
        assertEquals("", salidaRepeticion);
        assertEquals(4, articulo.getExistencias());
    }

    @Test
    void elPanelReRegistradoAlFinalRecibeElAvisoDespuesDelRegistro() {
        Articulo articulo = new Articulo(10);
        PanelExistencias panel = new PanelExistencias();
        RegistroAuditoria registro = new RegistroAuditoria();
        articulo.registrar(panel);
        articulo.registrar(panel);
        articulo.registrar(registro);

        capturarSalida(() -> articulo.cambiarExistencias(7));
        articulo.retirar(panel);
        capturarSalida(() -> articulo.cambiarExistencias(4));

        String salidaReRegistro = capturarSalida(() -> articulo.registrar(panel));
        assertEquals("", salidaReRegistro);

        String salidaCinco = capturarSalida(() -> articulo.cambiarExistencias(5));
        assertEquals(String.join("\n", List.of(
                "Registro de auditoría: existencias actualizadas a 5",
                "Panel: existencias actualizadas a 5")) + "\n", salidaCinco);
    }

    @Test
    void dosInstanciasDistintasDePanelRecibenCadaUnaSuAviso() {
        Articulo articulo = new Articulo(10);
        PanelExistencias panelUno = new PanelExistencias();
        PanelExistencias panelDos = new PanelExistencias();
        assertNotSame(panelUno, panelDos);

        String salidaAltas = capturarSalida(() -> {
            articulo.registrar(panelUno);
            articulo.registrar(panelDos);
        });
        assertEquals("", salidaAltas);

        String salidaSiete = capturarSalida(() -> articulo.cambiarExistencias(7));
        assertEquals(String.join("\n", List.of(
                "Panel: existencias actualizadas a 7",
                "Panel: existencias actualizadas a 7")) + "\n", salidaSiete);
    }

    private String capturarSalida(Runnable accion) {
        PrintStream salidaOriginal = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        try (PrintStream captura = new PrintStream(buffer, true, StandardCharsets.UTF_8)) {
            try {
                System.setOut(captura);
                accion.run();
            } finally {
                System.setOut(salidaOriginal);
            }
            captura.flush();
        }
        return buffer.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
    }
}
