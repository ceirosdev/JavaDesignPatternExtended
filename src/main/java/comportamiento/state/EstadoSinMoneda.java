package comportamiento.state;

import static java.lang.IO.println;

// Guía. Relación con Estado. En el diagrama, «implementan».
public class EstadoSinMoneda implements Estado {

    private MaquinaExpendedora maquinaExpendedora;

    public EstadoSinMoneda(MaquinaExpendedora maquinaExpendedora) {
        this.maquinaExpendedora = maquinaExpendedora;
    }

    @Override
    public void insertarMoneda() {
        println("Moneda insertada.");
        // Cambiamos el estado de la máquina a "Con Moneda".
        maquinaExpendedora.setEstado(maquinaExpendedora.getEstadoConMoneda());
    }

    @Override
    public void devolverMoneda() {
        println("No hay moneda para devolver.");
    }

    @Override
    public void presionarBoton() {
        println("Inserte una moneda primero.");
    }

    @Override
    public void dispensar() {
        println("Inserte una moneda primero.");
    }
}
