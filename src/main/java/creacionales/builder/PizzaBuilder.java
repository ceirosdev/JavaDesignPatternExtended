package creacionales.builder;

// Interfaz Builder para construir pizzas
// Guía. Contrato que comparten los tipos que implementan PizzaBuilder.
interface PizzaBuilder {

    void construirMasa();

    void construirSalsa();

    void construirRelleno();

    Pizza getPizza();

    void construirSize();
}
