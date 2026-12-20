package comportamiento.state;

import static java.lang.IO.println;

// Guía. Relación con Estado. En el diagrama, «implementan».
public class EstadoConMoneda implements Estado {

    private MaquinaExpendedora maquinaExpendedora;

    public EstadoConMoneda(MaquinaExpendedora maquinaExpendedora) {
        this.maquinaExpendedora = maquinaExpendedora;
    }

    @Override
    public void insertarMoneda() {
        println("Ya hay una moneda insertada.");
    }

    @Override
    public void devolverMoneda() {
        println("Moneda devuelta.");
        // Cambiamos el estado de la máquina a "Sin Moneda".
        maquinaExpendedora.setEstado(maquinaExpendedora.getEstadoSinMoneda());
    }

    @Override
    public void presionarBoton() {
        println("Botón presionado.");
        // Cambiamos el estado de la máquina a "Dispensando".
        maquinaExpendedora.setEstado(maquinaExpendedora.getEstadoDispensando());
    }

    @Override
    public void dispensar() {
        println("No se ha dispensado ningún artículo.");
    }
}
