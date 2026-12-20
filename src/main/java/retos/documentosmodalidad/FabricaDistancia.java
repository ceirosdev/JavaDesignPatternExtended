package retos.documentosmodalidad;

public class FabricaDistancia implements FabricaDocumentos {

    @Override
    public Documento crearConfirmacion() {
        return new ConfirmacionOnline();
    }

    @Override
    public Documento crearJustificante() {
        return new JustificanteAulaVirtual();
    }
}
