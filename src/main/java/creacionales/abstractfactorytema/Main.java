package creacionales.abstractfactorytema;

public class Main {

    public void main(String[] args) {

        String tema = args.length > 0 ? args[0] : "oscuro";

        FabricaTema fabrica;

        if (tema.equals("oscuro")) {

            fabrica = new FabricaOscura();

        } else {

            fabrica = new FabricaClara();

        }

        Aplicacion app = new Aplicacion(fabrica);

        app.mostrar();

    }

}
