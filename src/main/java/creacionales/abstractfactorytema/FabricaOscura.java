package creacionales.abstractfactorytema;

class FabricaOscura implements FabricaTema {

    public Boton crearBoton() {
        return new BotonOscuro();
    }

    public Menu crearMenu() {
        return new MenuOscuro();
    }

}
