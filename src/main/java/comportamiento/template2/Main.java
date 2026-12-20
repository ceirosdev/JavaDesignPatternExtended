package comportamiento.template2;

public class Main {

    // Guía. Distinguir una variante de receta de una familia con otra secuencia.
    void main() {
        BebidaConCafeina te = new Te();
        te.prepararReceta(); // Prepara el té siguiendo los pasos de la receta.

        BebidaConCafeina cafe = new Cafe();
        cafe.prepararReceta(); // Prepara el café siguiendo los pasos de la receta.

        BebidaSinCafeina roiboo = new Roiboo();
        roiboo.prepararReceta();

        BebidaAlcoholica brugalNaranja = new BrugalNaranja();
        brugalNaranja.prepararReceta();
    }
}
