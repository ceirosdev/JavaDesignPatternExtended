package creacionales.abstractfactorytema;

class FabricaClara implements FabricaTema {

    public Boton crearBoton() {
        return new BotonClaro();
    }

    public Menu crearMenu() {
        return new MenuClaro();
    }

}
