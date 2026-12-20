package creacionales.builder;

// Ejemplo de uso
public class MainBuilder {

    // Guía. Diferenciar la secuencia del director de los datos aportados por cada receta.
    void main() {
        Cocina cocina = new Cocina();
        PizzaBuilder builder = new PizzaHawaianaBuilder();
        PizzaBuilder builder2 = new PizzaBarbacoa();
        PizzaBuilder builder3 = new PizzaVerduras();

        // Pizza hawaiana
        cocina.setBuilder(builder);
        cocina.construirPizza();
        Pizza pizza = cocina.getPizza();
        pizza.mostrar();

        // Pizza barbacoa
        cocina.setBuilder(builder2);
        cocina.construirPizza();
        Pizza pizza2 = cocina.getPizza();
        pizza2.mostrar();

        // Pizza de verduras
        cocina.setBuilder(builder3);
        cocina.construirPizza();
        Pizza pizza3 = cocina.getPizza();
        pizza3.mostrar();
    }
}
