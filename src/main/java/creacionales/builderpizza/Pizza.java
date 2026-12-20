package creacionales.builderpizza;

import static java.lang.IO.println;

// Clase Pizza simplificada
public class Pizza {

    private String masa;
    private String tipo;
    private boolean extraQueso;

    // Constructor privado accesible desde Builder
    private Pizza(Builder builder) {
        this.masa = builder.masa;
        this.tipo = builder.tipo;
        this.extraQueso = builder.extraQueso;
    }

    public void mostrar() {
        println("Pizza: " + tipo + ", masa " + masa + ", extra queso: " + (extraQueso ? "sí" : "no"));
    }

    // Clase anidada estática Builder
    public static class Builder {

        private String masa;
        private String tipo;
        private boolean extraQueso = false;

        public Builder(String masa) {
            this.masa = masa;
        }

        public Builder tipo(String tipo) {
            this.tipo = tipo;
            return this;
        }

        public Builder extraQueso(boolean extraQueso) {
            this.extraQueso = extraQueso;
            return this;
        }

        public Pizza build() {
            return new Pizza(this);
        }
    }
}
