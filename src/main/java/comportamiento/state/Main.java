package comportamiento.state;

public class Main {

    // Guía. Seguir las transiciones y explicar por qué se repite un mensaje.
    void main() {
        // Creamos una nueva máquina expendedora.
        MaquinaExpendedora maquinaExpendedora = new MaquinaExpendedora();

        // Insertamos una moneda y presionamos el botón para dispensar un artículo.
        maquinaExpendedora.insertarMoneda();
        maquinaExpendedora.presionarBoton();

        // Insertamos otra moneda, pero decidimos devolverla antes de presionar el botón.
        maquinaExpendedora.insertarMoneda();
        maquinaExpendedora.devolverMoneda();

        // Intentamos presionar el botón sin haber insertado una moneda.
        maquinaExpendedora.presionarBoton();
    }
}
