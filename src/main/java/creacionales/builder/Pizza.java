package creacionales.builder;

import static java.lang.IO.println;

// Clase Pizza que queremos construir
class Pizza {

    // Atributos de la pizza
    String masa;
    String salsa;
    String relleno;
    String size;

    // Constructor
    public Pizza(String masa, String salsa, String relleno, String size) {
        this.masa = masa;
        this.salsa = salsa;
        this.relleno = relleno;
        this.size = size;
    }

    // Método para mostrar los datos de la pizza
    public void mostrar() {
        println("Pizza: Masa-" + masa + ", Salsa-" + salsa + ", Relleno-" + relleno + ", Tamaño-" + size);
    }
}
