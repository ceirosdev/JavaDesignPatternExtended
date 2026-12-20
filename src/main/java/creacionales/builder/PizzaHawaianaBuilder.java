package creacionales.builder;

// Implementación concreta del Builder para la pizza hawaiana
// Guía. Relación con PizzaBuilder. En el diagrama, «implementan».
class PizzaHawaianaBuilder implements PizzaBuilder {

    private Pizza pizza;

    public PizzaHawaianaBuilder() {
        pizza = new Pizza("Fina", "Tomate", "Piña y Jamón", "Familiar");
    }

    @Override
    public void construirMasa() {
        pizza.masa = "gruesa";
    }

    @Override
    public void construirSalsa() {
        pizza.salsa = "tomate con orégano";
    }

    @Override
    public void construirRelleno() {
        pizza.relleno = "piña, jamón y queso";
    }

    @Override
    public void construirSize() {
        pizza.size = "pequeña";
    }

    @Override
    public Pizza getPizza() {
        return pizza;
    }
}
