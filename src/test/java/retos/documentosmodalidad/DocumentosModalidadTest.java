package retos.documentosmodalidad;

import static java.lang.IO.println;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class DocumentosModalidadTest {

    @Test
    void mainMuestraLasDosModalidadesYElRechazoDeLaModalidadInvalida() {
        String salida = capturarSalida(() -> new Main().main());
        String esperada = String.join("\n", List.of(
                "Confirmación online",
                "Justificante con acceso al aula virtual",
                "Confirmación presencial",
                "Justificante con aula física",
                "La modalidad debe ser «distancia» o «presencial».")) + "\n";

        assertEquals(esperada, salida);
    }

    @Test
    void elContratoDeDocumentoYTodoDeFabricaTienenLasOperacionesEsperadas() throws Exception {
        assertTrue(Documento.class.isInterface());
        Method imprimir = Documento.class.getMethod("imprimir");
        assertEquals(void.class, imprimir.getReturnType());
        assertEquals(0, imprimir.getParameterCount());

        assertTrue(FabricaDocumentos.class.isInterface());
        Method crearConfirmacion = FabricaDocumentos.class.getMethod("crearConfirmacion");
        assertEquals(Documento.class, crearConfirmacion.getReturnType());
        assertEquals(0, crearConfirmacion.getParameterCount());
        Method crearJustificante = FabricaDocumentos.class.getMethod("crearJustificante");
        assertEquals(Documento.class, crearJustificante.getReturnType());
        assertEquals(0, crearJustificante.getParameterCount());

        assertTrue(FabricaDocumentos.class.isAssignableFrom(FabricaDistancia.class));
        assertTrue(FabricaDocumentos.class.isAssignableFrom(FabricaPresencial.class));
    }

    @Test
    void emitirProduceLosDocumentosExactosDeCadaModalidad() {
        String salidaDistancia = capturarSalida(() -> new EmisorMatricula().emitir("distancia"));
        assertEquals(String.join("\n", List.of(
                "Confirmación online",
                "Justificante con acceso al aula virtual")) + "\n", salidaDistancia);

        String salidaPresencial = capturarSalida(() -> new EmisorMatricula().emitir("presencial"));
        assertEquals(String.join("\n", List.of(
                "Confirmación presencial",
                "Justificante con aula física")) + "\n", salidaPresencial);
    }

    @Test
    void cadaFabricaCreaLosDocumentosDeSuModalidadConSuMensajePropio() {
        FabricaDistancia distancia = new FabricaDistancia();
        Documento confirmacionOnline = distancia.crearConfirmacion();
        Documento justificanteVirtual = distancia.crearJustificante();
        assertInstanceOf(ConfirmacionOnline.class, confirmacionOnline);
        assertInstanceOf(JustificanteAulaVirtual.class, justificanteVirtual);
        String salidaDistancia = capturarSalida(() -> {
            confirmacionOnline.imprimir();
            justificanteVirtual.imprimir();
        });
        assertEquals(String.join("\n", List.of(
                "Confirmación online",
                "Justificante con acceso al aula virtual")) + "\n", salidaDistancia);

        FabricaPresencial presencial = new FabricaPresencial();
        Documento confirmacionPresencial = presencial.crearConfirmacion();
        Documento justificanteFisico = presencial.crearJustificante();
        assertInstanceOf(ConfirmacionPresencial.class, confirmacionPresencial);
        assertInstanceOf(JustificanteAulaFisica.class, justificanteFisico);
        String salidaPresencial = capturarSalida(() -> {
            confirmacionPresencial.imprimir();
            justificanteFisico.imprimir();
        });
        assertEquals(String.join("\n", List.of(
                "Confirmación presencial",
                "Justificante con aula física")) + "\n", salidaPresencial);
    }

    @Test
    void elMismoProcesoDeEmisionCreaEImprimeEnOrdenConCualquierFabrica() {
        FabricaRegistradora fabricaUno = new FabricaRegistradora(
                "Confirmación registrada uno", "Justificante registrado uno");
        String salidaUno = capturarSalida(() -> new EmisorMatricula().emitir(fabricaUno));

        assertEquals(String.join("\n", List.of(
                "Confirmación registrada uno",
                "Justificante registrado uno")) + "\n", salidaUno);
        assertEquals(List.of(
                "crearConfirmacion",
                "crearJustificante",
                "imprimir:Confirmación registrada uno",
                "imprimir:Justificante registrado uno"), fabricaUno.eventos);

        FabricaRegistradora fabricaDos = new FabricaRegistradora(
                "Confirmación registrada dos", "Justificante registrado dos");
        String salidaDos = capturarSalida(() -> new EmisorMatricula().emitir(fabricaDos));

        assertEquals(String.join("\n", List.of(
                "Confirmación registrada dos",
                "Justificante registrado dos")) + "\n", salidaDos);
        assertEquals(List.of(
                "crearConfirmacion",
                "crearJustificante",
                "imprimir:Confirmación registrada dos",
                "imprimir:Justificante registrado dos"), fabricaDos.eventos);
    }

    @Test
    void lasModalidadesInvalidasLanzanExcepcionConElMensajeEsperado() {
        EmisorMatricula emisor = new EmisorMatricula();

        for (String modalidad : List.of("hibrida", "Distancia", "", "  ")) {
            IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                    () -> emisor.emitir(modalidad));
            assertEquals("La modalidad debe ser «distancia» o «presencial».", error.getMessage());
        }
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

    private static final class FabricaRegistradora implements FabricaDocumentos {

        private final List<String> eventos = new ArrayList<>();
        private final String mensajeConfirmacion;
        private final String mensajeJustificante;

        private FabricaRegistradora(String mensajeConfirmacion, String mensajeJustificante) {
            this.mensajeConfirmacion = mensajeConfirmacion;
            this.mensajeJustificante = mensajeJustificante;
        }

        @Override
        public Documento crearConfirmacion() {
            eventos.add("crearConfirmacion");
            return new DocumentoRegistrado(mensajeConfirmacion, eventos);
        }

        @Override
        public Documento crearJustificante() {
            eventos.add("crearJustificante");
            return new DocumentoRegistrado(mensajeJustificante, eventos);
        }
    }

    private static final class DocumentoRegistrado implements Documento {

        private final String mensaje;
        private final List<String> eventos;

        private DocumentoRegistrado(String mensaje, List<String> eventos) {
            this.mensaje = mensaje;
            this.eventos = eventos;
        }

        @Override
        public void imprimir() {
            eventos.add("imprimir:" + mensaje);
            println(mensaje);
        }
    }
}
