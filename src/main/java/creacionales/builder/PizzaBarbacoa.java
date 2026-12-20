package creacionales.builder;

// Implementación concreta del Builder para la pizza barbacoa
// Guía. Relación con PizzaBuilder. En el diagrama, «implementan».
class PizzaBarbacoa implements PizzaBuilder {

    private Pizza pizza;

    public PizzaBarbacoa() {
        pizza = new Pizza("Fina", "Tomate", "carne buena", "Familiar");
    }

    @Override
    public void construirMasa() {
        pizza.masa = "supergruesa";
    }

    @Override
    public void construirSalsa() {
        pizza.salsa = "barbacoa";
    }

    @Override
    public void construirRelleno() {
        pizza.relleno = "carne buena de verdad";
    }

    @Override
    public void construirSize() {
        pizza.size = "extra familiar";
    }

    @Override
    public Pizza getPizza() {
        return pizza;
    }
}
