package comportamiento.template;

public class Main {

    // Guía. Identificar los pasos fijos y los pasos redefinidos en una subclase.
    void main() {
        BebidaConCafeina te = new Te();
        te.prepararReceta(); // Prepara el té siguiendo los pasos de la receta.

        BebidaConCafeina cafe = new Cafe();
        cafe.prepararReceta(); // Prepara el café siguiendo los pasos de la receta.
    }
}
