package creacionales.abstractfactorytema;

class Aplicacion {

    private final Boton boton;

    private final Menu menu;

    public Aplicacion(FabricaTema fabrica) {

        boton = fabrica.crearBoton();

        menu = fabrica.crearMenu();

    }

    public void mostrar() {

        boton.mostrar();

        menu.mostrar();

    }

}
