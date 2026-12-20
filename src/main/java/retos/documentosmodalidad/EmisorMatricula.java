package retos.documentosmodalidad;

public class EmisorMatricula {

    public void emitir(String modalidad) {
        emitir(fabricaPara(modalidad));
    }

    void emitir(FabricaDocumentos fabrica) {
        Documento confirmacion = fabrica.crearConfirmacion();
        Documento justificante = fabrica.crearJustificante();
        confirmacion.imprimir();
        justificante.imprimir();
    }

    private FabricaDocumentos fabricaPara(String modalidad) {
        if ("distancia".equals(modalidad)) {
            return new FabricaDistancia();
        }
        if ("presencial".equals(modalidad)) {
            return new FabricaPresencial();
        }
        throw new IllegalArgumentException("La modalidad debe ser «distancia» o «presencial».");
    }
}
