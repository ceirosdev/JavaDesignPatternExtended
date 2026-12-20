package retos.documentosmodalidad;

public class FabricaPresencial implements FabricaDocumentos {

    @Override
    public Documento crearConfirmacion() {
        return new ConfirmacionPresencial();
    }

    @Override
    public Documento crearJustificante() {
        return new JustificanteAulaFisica();
    }
}
