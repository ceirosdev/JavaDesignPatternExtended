package creacionales.abstractfactory;

import static java.lang.IO.println;

// Interfaz para el producto abstracto Silla
// Guía. Contrato que comparten los tipos que implementan Silla1.
interface Silla1 {
    void describir();
}

// Interfaz para el producto abstracto Sofá
// Guía. Contrato que comparten los tipos que implementan Sofa1.
interface Sofa1 {
    void describir();
}

// Interfaz para el producto abstracto Mesa
// Guía. Contrato que comparten los tipos que implementan Mesa1.
interface Mesa1 {
    void describir();
}

// Interfaz para la fábrica abstracta de muebles
// Guía. Contrato que comparten los tipos que implementan FabricaMuebles1.
interface FabricaMuebles1 {
    Silla1 crearSilla();

    Sofa1 crearSofa();

    Mesa1 crearMesa();
}

// Implementación concreta de la fábrica de muebles de estilo moderno
// Guía. Relación con FabricaMuebles1. En el diagrama, «implementan».
class FabricaMueblesModernos1 implements FabricaMuebles1 {
    @Override
    public Silla1 crearSilla() {
        return new SillaModerna1();
    }

    @Override
    public Sofa1 crearSofa() {
        return new SofaModerno1();
    }

    @Override
    public Mesa1 crearMesa() {
        return new MesaModerna1();
    }
}

// Implementación concreta de la fábrica de muebles de estilo victoriano
// Guía. Relación con FabricaMuebles1. En el diagrama, «implementan».
class FabricaMueblesVictorianos1 implements FabricaMuebles1 {
    @Override
    public Silla1 crearSilla() {
        return new SillaVictoriana1();
    }

    @Override
    public Sofa1 crearSofa() {
        return new SofaVictoriano1();
    }

    @Override
    public Mesa1 crearMesa() {
        return new MesaVictoriano1();
    }
}

// Implementación concreta del producto Silla moderna
// Guía. Relación con Silla1, Sofa1, Mesa1. En el diagrama, «cada pieza cumple su contrato».
class SillaModerna1 implements Silla1 {
    @Override
    public void describir() {
        println("Esta es una silla moderna.");
    }
}

// Implementación concreta del producto Sofá moderno
// Guía. Relación con Silla1, Sofa1, Mesa1. En el diagrama, «cada pieza cumple su contrato».
class SofaModerno1 implements Sofa1 {
    @Override
    public void describir() {
        println("Este es un sofá moderno.");
    }
}

// Guía. Relación con Silla1, Sofa1, Mesa1. En el diagrama, «cada pieza cumple su contrato».
class MesaModerna1 implements Mesa1 {
    @Override
    public void describir() {
        println("Esta es una mesa moderna.");
    }
}

// Implementación concreta del producto Silla victoriana
// Guía. Relación con Silla1, Sofa1, Mesa1. En el diagrama, «cada pieza cumple su contrato».
class SillaVictoriana1 implements Silla1 {
    @Override
    public void describir() {
        println("Esta es una silla victoriana.");
    }
}

// Implementación concreta del producto Sofá victoriano
// Guía. Relación con Silla1, Sofa1, Mesa1. En el diagrama, «cada pieza cumple su contrato».
class SofaVictoriano1 implements Sofa1 {
    @Override
    public void describir() {
        println("Este es un sofá victoriano.");
    }
}

class MesaVictoriano1 implements Mesa1 {
    @Override
    public void describir() {
        println("Esta es una mesa victoriana.");
    }
}

// Ejemplo de uso
public class abstractfactory2 {
    // Guía. Relacionar cada operación de la fábrica con una categoría de producto.
    void main() {
        // Crear una fábrica de muebles modernos
        FabricaMuebles1 fabricaModernos = new FabricaMueblesModernos1();

        // Utilizar la fábrica para crear muebles modernos
        Silla1 sillaModerna = fabricaModernos.crearSilla();
        Sofa1 sofaModerno = fabricaModernos.crearSofa();
        Mesa1 mesaModerna = fabricaModernos.crearMesa();

        sillaModerna.describir();
        sofaModerno.describir();
        mesaModerna.describir();

        // Crear una fábrica de muebles victorianos
        FabricaMuebles1 fabricaVictorianos = new FabricaMueblesVictorianos1();

        // Utilizar la fábrica para crear muebles victorianos
        Silla1 sillaVictoriana = fabricaVictorianos.crearSilla();
        Sofa1 sofaVictoriano = fabricaVictorianos.crearSofa();
        Mesa1 mesaVictoriano = fabricaVictorianos.crearMesa();

        sillaVictoriana.describir();
        sofaVictoriano.describir();
        mesaVictoriano.describir();
    }
}
