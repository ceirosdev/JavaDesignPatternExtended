package estructurales.facadebasico;

public class Main {
    // Guía. Identificar qué orden depende de la fachada y cuál del cliente.
    void main() {
        FacadeAuto auto = new FacadeAuto();

        auto.encenderAuto();
        auto.apagarAuto();
    }
}
