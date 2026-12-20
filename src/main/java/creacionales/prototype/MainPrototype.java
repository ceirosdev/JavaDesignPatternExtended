package creacionales.prototype;

import static java.lang.IO.println;

// Creamos los objetos con la configuración que se va a clonar; después, con los métodos set, modificamos cada clonación.
public class MainPrototype {
    void main() {
        ConfiguracionBD servidorPrincipal =
                new ConfiguracionBD("mysql-principal", 3306, "admin", "1234");
        ConfiguracionBD replica1 = servidorPrincipal.clone();
        ConfiguracionBD replica2 = servidorPrincipal.clone();

        replica1.setHost("mysql-replica-1");
        replica2.setHost("mysql-replica-2");

        println("SERVIDOR PRINCIPAL");
        servidorPrincipal.mostrarConfiguracion();
        println();

        println("RÉPLICA 1");
        replica1.setPuerto(467);
        replica1.mostrarConfiguracion();
        println();

        println("RÉPLICA 2");
        replica2.setPuerto(345);
        replica2.mostrarConfiguracion();
    }
}
