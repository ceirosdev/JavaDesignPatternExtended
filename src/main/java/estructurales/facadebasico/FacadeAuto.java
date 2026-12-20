package estructurales.facadebasico;

import static java.lang.IO.println;

// Guía. Relación con BombaCombustible / Motor / AireAcondicionado. En el diagrama, «coordina los subsistemas».
public class FacadeAuto {
    private Motor motor;
    private BombaCombustible bombaCombustible;
    private AireAcondicionado aireAcondicionado;

    public FacadeAuto() {
        this.motor = new Motor();
        this.bombaCombustible = new BombaCombustible();
        this.aireAcondicionado = new AireAcondicionado();
    }

    public void encenderAuto() {
        bombaCombustible.bombear();
        motor.encender();
        aireAcondicionado.encender();
        println("Auto encendido.");
    }

    public void apagarAuto() {
        aireAcondicionado.apagar();
        motor.apagar();
        println("Auto apagado.");
    }
}
