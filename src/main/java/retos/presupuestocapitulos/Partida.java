package retos.presupuestocapitulos;

public class Partida implements ElementoPresupuesto {

    private final String nombre;
    private final int coste;

    public Partida(String nombre, int coste) {
        this.nombre = nombre;
        this.coste = coste;
    }

    @Override
    public int coste() {
        return coste;
    }

    public String getNombre() {
        return nombre;
    }
}
