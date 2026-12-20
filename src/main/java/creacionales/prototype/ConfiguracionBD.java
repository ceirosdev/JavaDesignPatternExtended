package creacionales.prototype;

import static java.lang.IO.println;

public class ConfiguracionBD implements Cloneable {
    private String host;
    private int puerto;
    private String usuario;
    private String password;

    public ConfiguracionBD(String host, int puerto, String usuario, String password) {
        this.host = host;
        this.puerto = puerto;
        this.usuario = usuario;
        this.password = password;
    }

    // Métodos de acceso para leer y modificar los objetos clonados
    public int getPuerto() {
        return puerto;
    }

    public void setPuerto(int puerto) {
        this.puerto = puerto;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getHost() {
        return host;
    }

    // Sobrescribimos el método clone() para clonar la configuración
    @Override
    public ConfiguracionBD clone() {
        try {
            return (ConfiguracionBD) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Error al clonar");
        }
    }

    public void setHost(String host) {
        this.host = host;
    }

    public void mostrarConfiguracion() {
        println(
                "Servidor: " + host
                        + ", Puerto: " + puerto
                        + ", Usuario: " + usuario
                        + ", Contraseña: " + password);
    }
}
