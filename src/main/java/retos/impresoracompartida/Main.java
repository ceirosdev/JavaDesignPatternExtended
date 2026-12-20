package retos.impresoracompartida;

public class Main {

    // Patrón Command: encapsula imprimir un documento y cancelar una impresión como
    // acciones reasignables que dos botones ejecutan sin conocer su implementación, y
    // trata el botón sin configurar con un aviso que no falla.
    void main() {
        Boton primerBoton = new Boton();
        Boton segundoBoton = new Boton();

        primerBoton.asignarAccion(new ImprimirDocumento("informe.pdf"));
        primerBoton.pulsar();

        primerBoton.asignarAccion(new CancelarImpresion());
        primerBoton.pulsar();

        segundoBoton.pulsar();
    }
}
