package comportamiento.state;

import static java.lang.IO.println;

// Guía. Relación con Estado. En el diagrama, «implementan».
public class EstadoDispensando implements Estado {

    private MaquinaExpendedora maquinaExpendedora;

    public EstadoDispensando(MaquinaExpendedora maquinaExpendedora) {
        this.maquinaExpendedora = maquinaExpendedora;
    }

    @Override
    public void insertarMoneda() {
        println("Espere a que termine la dispensación.");
    }

    @Override
    public void devolverMoneda() {
        println("No se puede devolver la moneda mientras se está dispensando.");
    }

    @Override
    public void presionarBoton() {
        println("Ya se está dispensando.");
    }

    @Override
    public void dispensar() {
        println("Artículo dispensado.");
        // Cambiamos el estado de la máquina a "Sin Moneda" después de dispensar el artículo.
        maquinaExpendedora.setEstado(maquinaExpendedora.getEstadoSinMoneda());
    }
}
