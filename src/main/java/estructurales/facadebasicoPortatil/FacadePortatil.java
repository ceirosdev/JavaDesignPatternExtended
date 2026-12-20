package estructurales.facadebasicoPortatil;

// Guía. Relación con Portatil / Ventilador / IniciarWindows. En el diagrama, «coordina los subsistemas».
public class FacadePortatil {
    private Portatil portatil;
    private IniciarWindows iniciarWindows;
    private Ventilador ventilador;

    public FacadePortatil() {
        this.portatil = new Portatil();
        this.iniciarWindows = new IniciarWindows();
        this.ventilador = new Ventilador();
    }

    public void encenderPortatil() {
        portatil.encender();
        ventilador.encender();
        iniciarWindows.iniciar();
    }

    public void apagarPortatil() {
        ventilador.apagar();
        portatil.apagar();
        iniciarWindows.cerrar();
    }
}
