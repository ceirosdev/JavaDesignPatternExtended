package creacionales.builderpizza;

public class MainSimplificado {

    // Guía. Distinguir opciones obligatorias y opcionales en una clase anidada.
    void main() {
        Pizza hawaiana =
                new Pizza.Builder("fina")
                        .tipo("hawaiana")
                        .extraQueso(true)
                        .build();

        hawaiana.mostrar(); // Muestra los atributos establecidos
    }
}
