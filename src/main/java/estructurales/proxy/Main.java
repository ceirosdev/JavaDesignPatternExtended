package estructurales.proxy;

public class Main {

    // Guía. Distinguir construcción diferida de reutilización del objeto real.
    void main() {
        Documento documento = new ProxyDocumento("documento.pdf");

        // El documento se carga y muestra en el primer acceso.
        documento.mostrar();

        // El documento se muestra sin cargar nuevamente en el segundo acceso.
        documento.mostrar();
    }
}
