**GUÍA DE ESTUDIO Y PRÁCTICA**

Patrones de diseño\
en Java

Guía del alumnado

Programación de 1.º de DAM y DAW

Proyecto de Eclipse con nivel de lenguaje Java 21 o superior

# Índice

[Mapa de patrones](#mapa)

[Creacionales](#familia1)

[Singleton](#patron1)

[Factory Method](#patron2)

[Abstract Factory](#patron3)

[Builder](#patron4)

[Prototype](#patron5)

[Estructurales](#familia6)

[Adapter](#patron6)

[Composite](#patron7)

[Decorator](#patron8)

[Facade](#patron9)

[Proxy](#patron10)

[De comportamiento](#familia11)

[Command](#patron11)

[Observer](#patron12)

[State](#patron13)

[Strategy](#patron14)

[Template Method](#patron15)

[Ocho retos de aplicación](#retos)

[Inventario de fuentes y verificación](#inventario)

Cada ficha incluye una imagen de las relaciones y los archivos Java completos. Crea el paquete indicado y copia cada archivo con su nombre exacto. Los comentarios nuevos se identifican con «Guía». En las prácticas de pago se usan datos ficticios. En una receta se ha acortado un mensaje de consola personal.

Abre el proyecto en Eclipse como proyecto existente y ejecuta la clase indicada en cada ficha con Run As → Java Application. Las clases Main de distintos paquetes son independientes. Usa el nombre cualificado para distinguirlas.

# <a id="mapa"></a>Mapa de patrones

| **Patrón** | **Familia** | **Problema que resuelve** | **Ejercicios por paquete** |
| --- | --- | --- | --- |
| Singleton | Creacionales | Compartir una única referencia de servicio | singleton (2) |
| Factory Method | Creacionales | Delegar qué clase concreta se instancia | factorymethod, factorymethod2 (2), factorymethod3, factorymethod4, factoryMethodPersona |
| Abstract Factory | Creacionales | Construir familias de productos compatibles | abstractfactory (3) |
| Builder | Creacionales | Construir con opciones o pasos sucesivos | builder, builder1, builderVideojuegos, builderpizza |
| Prototype | Creacionales | Crear un objeto a partir de otro existente | prototypebasico, prototype, prototype1, protoypoalumno |
| Adapter | Estructurales | Traducir entre interfaces incompatibles | AdapterBásico, adapter, adapter2 |
| Composite | Estructurales | Tratar hojas y contenedores con el mismo contrato | Composite |
| Decorator | Estructurales | Añadir comportamiento mediante envoltorios | decorator0, decorator, decorator2 |
| Facade | Estructurales | Simplificar el acceso a varios subsistemas | Facade, facadebasico, facadebasicoPortatil |
| Proxy | Estructurales | Controlar el acceso al objeto real | proxy |
| Command | De comportamiento | Representar una petición mediante un objeto | command |
| Observer | De comportamiento | Avisar a suscriptores ante un cambio | observer, observer2, observer3, observable3 |
| State | De comportamiento | Variar la respuesta según el estado actual | state |
| Strategy | De comportamiento | Elegir un algoritmo intercambiable | strategy, strategy2, strategy3 |
| Template Method | De comportamiento | Fijar la secuencia y delegar pasos variables | template, template2 |

La cifra entre paréntesis indica cuántas clases main contiene ese paquete.

# <a id="familia1"></a>Creacionales

## <a id="patron1"></a>Singleton

**Situación.** Dos módulos de una aplicación necesitan compartir un registro de diagnóstico durante la misma ejecución.

**Uso.** El constructor privado controla la creación y el método estático entrega la referencia común. Conviene cuando duplicar el servicio sería un error de diseño.

**Colaboración en el proyecto.** Singleton1 crea la instancia en getInstance() y la guarda en un campo estático. El cliente pide la referencia dos veces y comprueba su identidad con ==.

### Dos situaciones profesionales

- En un terminal de almacén, varios módulos comparten un registrador de errores.
- En una aplicación de escritorio, varias ventanas consultan el mismo servicio de preferencias.

**Error frecuente y diseño más sencillo.** El acceso global puede ocultar dependencias y dificultar pruebas. La inicialización perezosa de este ejemplo tampoco es segura ante accesos concurrentes. Si una sola clase necesita el objeto, basta crearlo allí y pasarlo al consumidor.

### Dos instancias independientes

**Paquete y clase de entrada.** singleton.EjercicioSinSingleton

**Objetivo.** Distinguir dos objetos de dos referencias al mismo objeto.

**Enunciado reconstruido.** Crea dos objetos, llama al mismo método y comprueba mediante identidad si ambos nombres apuntan al mismo objeto.

**Clases y responsabilidades.** EjercicioSinSingleton combina el objeto de prueba y el punto de entrada.

**Recorrido.** El main ejecuta dos expresiones new, invoca mostrarMensaje() dos veces y evalúa objeto1 == objeto2. Los sufijos de las referencias pueden cambiar entre ejecuciones.

Cómo colaboran los tipos

![EjercicioSinSingleton → Objeto 1/Objeto 2: new dos veces; Objeto 1/Objeto 2 → EjercicioSinSingleton: compara con ==](image.png)

Código completo del ejercicio

EjercicioSinSingleton.java

package singleton;

 

public class EjercicioSinSingleton {

   // Constructor público para permitir la creación de instancias desde fuera de la clase

   public EjercicioSinSingleton() {}

 

   // Método de ejemplo para mostrar el funcionamiento

   public void mostrarMensaje() {

   System.out.println("¡Ejercicio sin singleton.");

   }

 

   // Guía. Distinguir dos objetos de dos referencias al mismo objeto.

   public static void main(String\[\] args) {

   // Crear dos instancias del objeto, pero son diferentes objetos

   EjercicioSinSingleton objeto1 = new EjercicioSinSingleton();

   EjercicioSinSingleton objeto2 = new EjercicioSinSingleton();

 

   // Usar las instancias para llamar al método mostrarMensaje

   objeto1.mostrarMensaje();

   objeto2.mostrarMensaje();

 

   // Verificar si son la misma instancia

   if (objeto1 == objeto2) {

   System.out.println("Es la misma instancia"+objeto1+ ""+objeto2);

   } else {

   System.out.println("Son instancias diferentes ");

   System.out.println("instancia 1 "+objeto1);

   System.out.println("instancia 2 "+objeto2);

 

   }

   }

}

**Fragmento del original.** EjercicioSinSingleton.java

`if (objeto1 == objeto2) {`

**Salida comprobada.** Consola de la clase de entrada.

`¡Ejercicio sin singleton.`

`¡Ejercicio sin singleton.`

`Son instancias diferentes `

`instancia 1 singleton.EjercicioSinSingleton@2a139a55`

`instancia 2 singleton.EjercicioSinSingleton@14ae5a5`

### Una referencia compartida

**Paquete y clase de entrada.** singleton.Singleton1

**Objetivo.** Relacionar el campo estático, el constructor privado y el control de identidad.

**Enunciado reconstruido.** Restringe la creación de objetos y comprueba qué sucede al solicitar la instancia dos veces.

**Clases y responsabilidades.** Singleton1 posee el constructor privado y el campo estático instance.

**Recorrido.** La primera llamada a getInstance() crea el objeto cuando instance vale null. La segunda devuelve la referencia guardada. El main compara con ==. El comentario menciona showMessage y el método existente se llama mostrarMensaje.

Cómo colaboran los tipos

![Singleton1 (main) → Singleton1.getInstance(): pide dos veces; Singleton1.getInstance() → Singleton1 (instance): crea si falta y devuelve](image.png)

Código completo del ejercicio

Singleton1.java

package singleton;

 

public class Singleton1 {

   private static Singleton1 instance;

 

   // Constructor privado para evitar la creación de instancias desde fuera de la clase

   private Singleton1() {}

 

   // Método estático para obtener la única instancia de la clase

   public static Singleton1 getInstance() {

   if (instance == null) {

   instance = new Singleton1();

   }

   return instance;

   }

 

   // Método de ejemplo para mostrar el funcionamiento del Singleton

   public void mostrarMensaje() {

   System.out.println("¡Hola! Soy un Singleton en verdad ave.");

   }

 

   // Guía. Relacionar el campo estático, el constructor privado y el control de identidad.

   public static void main(String\[\] args) {

   // Obtener la instancia del Singleton

   Singleton1 singleton = Singleton1.getInstance();

   Singleton1 singleton1=Singleton1.getInstance();

 

   // Usar la instancia para llamar al método showMessage

   singleton.mostrarMensaje();

   singleton1.mostrarMensaje();

   if (singleton1==singleton) {

   System.out.println("es la misma instancia");

   System.out.println("instancia 1 "+singleton);

   System.out.println("instancia 1 "+singleton1);

   }else {

   System.out.println("es diferente");

 

   }

 

   }

   }

**Fragmento del original.** Singleton1.java

`if (instance == null) {`

**Salida comprobada.** Consola de la clase de entrada.

`¡Hola! Soy un Singleton en verdad ave.`

`¡Hola! Soy un Singleton en verdad ave.`

`es la misma instancia`

`instancia 1 singleton.Singleton1@2a139a55`

`instancia 1 singleton.Singleton1@2a139a55`

**Ejercicio sin singleton**

package singleton;

public class EjercicioSinSingleton {

   // Constructor público para permitir la creación de instancias desde fuera de la clase

   public EjercicioSinSingleton() {}

   // Método de ejemplo para mostrar el funcionamiento

   public void mostrarMensaje() {

   System.out.println("¡Ejercicio sin singleton.");

   }

   public static void main(String\[\] args) {

   // Crear dos instancias del objeto, pero son diferentes objetos

   EjercicioSinSingleton objeto1 = new EjercicioSinSingleton();

   EjercicioSinSingleton objeto2 = new EjercicioSinSingleton();

   // Usar las instancias para llamar al método mostrarMensaje

   objeto1.mostrarMensaje();

   objeto2.mostrarMensaje();

   // Verificar si son la misma instancia

   if (objeto1 == objeto2) {

   System.out.println("Es la misma instancia"+objeto1+ ""+objeto2);

   } else {

   System.out.println("Son instancias diferentes ");

   System.out.println("instancia 1 "+objeto1);

   System.out.println("instancia 2 "+objeto2);

   

   }

   }

}

## <a id="patron2"></a>Factory Method

**Situación.** Un catálogo vende artículos distintos y cada tipo necesita su propia clase.

**Uso.** Una operación de creación declarada en el creador devuelve el tipo común. Cada creador concreto elige la clase que instancia. Compensa cuando se añaden tipos independientes.

**Colaboración en el proyecto.** Fabrica declara crearProducto(), FabricaRopa devuelve Ropa y el cliente trabaja con Producto. En las variantes de personas, crearPersona() devuelve Persona.

### Dos situaciones profesionales

- Un importador de expedientes puede delegar la creación de su lector en variantes CSV y XML.
- Un módulo de logística puede crear etiquetas distintas para cada transportista mediante un método común.

**Error frecuente y diseño más sencillo.** Crear decenas de subclases para una selección estable de dos casos puede ser innecesario. Un constructor directo basta para un solo tipo. Aquí el cliente elige la fábrica y opera con el producto. En la forma clásica, el creador también puede definir una operación que usa su propio método fábrica.

### Catálogo con tres creadores

**Paquete y clase de entrada.** factorymethod.MainFactoryMethod

**Objetivo.** Usar un producto a través de su interfaz después de crearlo.

**Enunciado reconstruido.** Simula la venta de un electrodoméstico, una prenda y un vehículo mediante sus respectivas fábricas.

**Clases y responsabilidades.** Fabrica declara crearProducto(). FabricaElectrodomestico, FabricaRopa y FabricaVehiculo crean Electrodomestico, Ropa y Vehiculo. Producto define venta().

**Recorrido.** El cliente elige una fábrica en cada caso, pide el producto y llama a venta(). Algunos comentarios repiten «electrodoméstico» en bloques que crean ropa o vehículos.

Cómo colaboran los tipos

![MainFactoryMethod → Fabrica: usa crearProducto(); FabricaElectrodomestico/FabricaRopa/FabricaVehiculo → Fabrica: extienden; FabricaElectrodomestico/FabricaRopa/FabricaVehiculo → Electrodomestico/Ropa/Vehiculo: crean respectivamente; Electrodomestico/Ropa/Vehiculo → Producto: implementan](image.png)

Código completo del ejercicio

MainFactoryMethod.java

package factorymethod;

 

//Ejemplo de uso

public class MainFactoryMethod {

 // Guía. Usar un producto a través de su interfaz después de crearlo.

 public static void main(String\[\] args) {

   // Crear una fábrica de electrodomésticos

   Fabrica fabricaElectrodomestico = new FabricaElectrodomestico();

   // Utilizar la fábrica para crear un electrodoméstico

   Producto electrodomestico = fabricaElectrodomestico.crearProducto();

   // Operar con el electrodoméstico

   electrodomestico.venta();

 

   //crear ropa

 

   Fabrica fabricaRopa = new FabricaRopa();

   // Utilizar la fábrica para crear un electrodoméstico

   Producto ropa = fabricaRopa.crearProducto();

   // Operar con el electrodoméstico

   ropa.venta();

 

   //crear vehiculo

 

   Fabrica fabricaVehiculo = new FabricaVehiculo();

   // Utilizar la fábrica para crear un electrodoméstico

   Producto vehiculo = fabricaVehiculo.crearProducto();

   // Operar con el electrodoméstico

   vehiculo.venta();

 

 }

 

}

Electrodomestico.java

package factorymethod;

 

//Implementación de productos concretos: electrodomésticos

// Guía. Relación con Producto. En el diagrama, «implementan».

class Electrodomestico implements Producto {

@Override

public void venta() {

   System.out.println("Venta de electrodoméstico.");

}

}

Fabrica.java

package factorymethod;

 

//Clase base para la fábrica de productos

abstract class Fabrica {

public abstract Producto crearProducto();

}

FabricaElectrodomestico.java

package factorymethod;

 

//Implementación de fábrica para electrodomésticos

// Guía. Relación con Fabrica. En el diagrama, «extienden».

class FabricaElectrodomestico extends Fabrica {

@Override

public Producto crearProducto() {

   return new Electrodomestico();

}

}

FabricaRopa.java

package factorymethod;

 

//Implementación de fábrica para electrodomésticos

// Guía. Relación con Fabrica. En el diagrama, «extienden».

class FabricaRopa extends Fabrica {

@Override

public Producto crearProducto() {

   return new Ropa();

}

}

FabricaVehiculo.java

package factorymethod;

 

//Implementación de fábrica para electrodomésticos

// Guía. Relación con Fabrica. En el diagrama, «extienden».

class FabricaVehiculo extends Fabrica {

@Override

public Producto crearProducto() {

   return new Vehiculo();

}

}

Producto.java

package factorymethod;

 

// Guía. Contrato que comparten los tipos que implementan Producto.

interface Producto {

   void venta();

   }

Ropa.java

package factorymethod;

 

//Implementación de productos concretos: electrodomésticos

// Guía. Relación con Producto. En el diagrama, «implementan».

class Ropa implements Producto {

@Override

public void venta() {

   System.out.println("Venta de Ropa.");

}

}

Vehiculo.java

package factorymethod;

 

//Implementación de productos concretos: electrodomésticos

// Guía. Relación con Producto. En el diagrama, «implementan».

class Vehiculo implements Producto {

@Override

public void venta() {

   System.out.println("Venta de Vehículo.");

}

}

**Fragmento del original.** MainFactoryMethod.java

`Producto vehiculo = fabricaVehiculo.crearProducto();`

**Salida comprobada.** Consola de la clase de entrada.

`Venta de electrodoméstico.`

`Venta de Ropa.`

`Venta de Vehículo.`

### Ventas con precio

**Paquete y clase de entrada.** factorymethod2.FactoryMethod1

**Objetivo.** Añadir una operación al contrato de producto y comprobar sus implementaciones.

**Enunciado reconstruido.** Amplía el catálogo a cuatro tipos y muestra la venta y el precio de cada uno.

**Clases y responsabilidades.** Fabrica y Producto definen los contratos. FabricaElectrodomesticos, FabricaRopa, FabricaVehiculo y FabricaOrdenadores crean cada artículo.

**Recorrido.** El main obtiene sucesivamente los cuatro productos, llama a venta() y después a precio(). Esta variante incluye vehículos y ordenadores en la misma ejecución.

Cómo colaboran los tipos

![FactoryMethod1 → Fabrica: usa crearProducto(); FabricaElectrodomesticos/FabricaRopa/FabricaVehiculo/FabricaOrdenadores → Fabrica: extienden; FabricaElectrodomesticos/FabricaRopa/FabricaVehiculo/FabricaOrdenadores → Electrodomestico/Ropa/Vehiculo/Ordenadores: crean respectivamente; Electrodomestico/Ropa/Vehiculo/Ordenadores → Producto: implementan](image.png)

Código completo del ejercicio

FactoryMethod1.java

package factorymethod2;

 

//Interfaz para productos

// Guía. Contrato que comparten los tipos que implementan Producto.

interface Producto {

 void venta();

 void precio();

 

}

 

//Implementación de productos concretos: electrodomésticos

// Guía. Relación con Producto. En el diagrama, «implementan».

class Electrodomestico implements Producto {

 @Override

 public void venta() {

   System.out.println("Venta de electrodoméstico.");

 }

 @Override

 public void precio() {

   System.out.println("el electrodomestico vale 1000 euros");

 

 }

 

}

 

//Implementación de productos concretos: ropa

// Guía. Relación con Producto. En el diagrama, «implementan».

class Ropa implements Producto {

 @Override

 public void venta() {

   System.out.println("Venta de ropa.");

 }

 @Override

 public void precio() {

   System.out.println("la ropa vale 300 euros");

 

 }

}

 

// Guía. Relación con Producto. En el diagrama, «implementan».

class Vehiculo implements Producto{

 

   @Override

   public void venta() {

   System.out.println("Venta de vehiculo.");

 

   }

   @Override

   public void precio() {

   System.out.println("el vehiculo vale 50000 euros");

 

   }

 

}

 

// Guía. Relación con Producto. En el diagrama, «implementan».

class Ordenadores implements Producto{

   @Override

   public void venta() {

   System.out.println("Venta de ordenadores.");

 

   }

   @Override

   public void precio() {

   System.out.println("el ordenador vale 800 euros");

 

   }

 

}

 

//Clase base para la fábrica de productos

abstract class Fabrica {

 public abstract Producto crearProducto();

}

 

//Implementación de fábrica para electrodomésticos

// Guía. Relación con Fabrica. En el diagrama, «extienden».

class FabricaElectrodomesticos extends Fabrica {

 @Override

 public Producto crearProducto() {

   return new Electrodomestico();

 }

}

 

//Implementación de fábrica para ropa

// Guía. Relación con Fabrica. En el diagrama, «extienden».

class FabricaRopa extends Fabrica {

 @Override

 public Producto crearProducto() {

   return new Ropa();

 }

}

 

//implementacion de fábrica para vehículos

// Guía. Relación con Fabrica. En el diagrama, «extienden».

class FabricaVehiculo extends Fabrica{

 

   @Override

   public Producto crearProducto() {

   // TODO Auto-generated method stub

   return new Vehiculo();

   }

 

}

// Guía. Relación con Fabrica. En el diagrama, «extienden».

class FabricaOrdenadores extends Fabrica{

   @Override

   public Producto crearProducto() {

   // TODO Auto-generated method stub

   return new Ordenadores();

   }

 

}

 

 

//Ejemplo de uso

public class FactoryMethod1 {

 // Guía. Añadir una operación al contrato de producto y comprobar sus implementaciones.

 public static void main(String\[\] args) {

   // Crear una fábrica de electrodomésticos

   Fabrica fabricaElectrodomesticos = new FabricaElectrodomesticos();

   // Utilizar la fábrica para crear un electrodoméstico

   Producto electrodomestico = fabricaElectrodomesticos.crearProducto();

   // Operar con el electrodoméstico

   electrodomestico.venta();

   electrodomestico.precio();

 

   // Crear una fábrica de ropa

   Fabrica fabricaRopa = new FabricaRopa();

   // Utilizar la fábrica para crear ropa

   Producto ropa = fabricaRopa.crearProducto();

   // Operar con la ropa

   ropa.venta();

   ropa.precio();

   //crear fabrica de veniculo

   Fabrica fabricavehiculo=new FabricaVehiculo();

   Producto vehiculo=fabricavehiculo.crearProducto();

   vehiculo.venta();

   vehiculo.precio();

   //crear ordenadores

   Fabrica fabricaordenadores=new FabricaOrdenadores();

 

   Producto ordenadores=fabricaordenadores.crearProducto();

   ordenadores.venta();

   ordenadores.precio();

 }

}

**Fragmento del original.** FactoryMethod1.java

`ordenadores.precio();`

**Salida comprobada.** Consola de la clase de entrada.

`Venta de electrodoméstico.`

`el electrodomestico vale 1000 euros`

`Venta de ropa.`

`la ropa vale 300 euros`

`Venta de vehiculo.`

`el vehiculo vale 50000 euros`

`Venta de ordenadores.`

`el ordenador vale 800 euros`

### Profesores y alumnos

**Paquete y clase de entrada.** factorymethod2.FactoryMethod2

**Objetivo.** Aplicar polimorfismo a tipos de un dominio diferente al catálogo.

**Enunciado reconstruido.** Crea un profesor y un alumno utilizando creadores distintos y muestra su acción.

**Clases y responsabilidades.** Factory define crearPersona(); FabricaProfesores y FabricaAlumno crean Profesores y Alumno, que implementan Persona.

**Recorrido.** El cliente pide una Persona a cada fábrica e invoca accion(). Los comentarios del main hablan de artículos de una versión anterior. Aquí las clases concretas representan personas.

Cómo colaboran los tipos

![FactoryMethod2 → Factory: usa crearPersona(); FabricaProfesores/FabricaAlumno → Factory: extienden; FabricaProfesores/FabricaAlumno → Profesores/Alumno: crean respectivamente; Profesores/Alumno → Persona: implementan](image.png)

Código completo del ejercicio

FactoryMethod2.java

package factorymethod2;

 

//Interfaz para productos

// Guía. Contrato que comparten los tipos que implementan Persona.

interface Persona {

void accion();

}

 

//Implementación de productos concretos: electrodomésticos

// Guía. Relación con Persona. En el diagrama, «implementan».

class Profesores implements Persona {

@Override

public void accion() {

   System.out.println("El profesor da clases.");

}

}

 

//Implementación de productos concretos: ropa

// Guía. Relación con Persona. En el diagrama, «implementan».

class Alumno implements Persona {

@Override

public void accion() {

   System.out.println("El alumno asiste a clase");

}

}

 

 

 

//Clase base para la fábrica de productos

abstract class Factory {

public abstract Persona crearPersona();

}

 

//Implementación de fábrica para electrodomésticos

// Guía. Relación con Factory. En el diagrama, «extienden».

class FabricaProfesores extends Factory {

@Override

public Persona crearPersona() {

   return new Profesores();

}

}

 

//Implementación de fábrica para ropa

// Guía. Relación con Factory. En el diagrama, «extienden».

class FabricaAlumno extends Factory {

@Override

public Persona crearPersona() {

   return new Alumno();

}

}

 

 

 

//Ejemplo de uso

public class FactoryMethod2 {

// Guía. Aplicar polimorfismo a tipos de un dominio diferente al catálogo.

public static void main(String\[\] args) {

   // Crear una fábrica de electrodomésticos

   Factory fabricaProfesores = new FabricaProfesores();

   // Utilizar la fábrica para crear un electrodoméstico

   Persona profesores = fabricaProfesores.crearPersona();

   // Operar con el electrodoméstico

   profesores.accion();

 

   // Crear una fábrica de ropa

   Factory fabricaAlumno = new FabricaAlumno();

   // Utilizar la fábrica para crear ropa

   Persona alumno = fabricaAlumno.crearPersona();

   // Operar con la ropa

   alumno.accion();

 

 

 

 

}

}

**Fragmento del original.** FactoryMethod2.java

`Persona alumno = fabricaAlumno.crearPersona();`

**Salida comprobada.** Consola de la clase de entrada.

`El profesor da clases.`

`El alumno asiste a clase`

### Departamentos y acciones

**Paquete y clase de entrada.** factorymethod3.FactoryMethod2

**Objetivo.** Ampliar una familia de creadores y comprobar dos operaciones por producto.

**Enunciado reconstruido.** Crea tres perfiles del centro y muestra su acción y su mensaje sobre el cobro.

**Clases y responsabilidades.** Factory es el creador abstracto. DepartamentoProfesores, DepartamentoAlumno y DepartamentoAdministrativo crean Profesores, Alumno y Administrativo mediante el contrato Persona.

**Recorrido.** El main crea un objeto por departamento y llama a accion() y cobrar(). El método de cobro imprime texto. La nueva variante amplía el contrato y añade el perfil administrativo.

Cómo colaboran los tipos

![FactoryMethod2 → Factory: usa crearPersona(); DepartamentoProfesores/DepartamentoAlumno/DepartamentoAdministrativo → Factory: extienden; DepartamentoProfesores/DepartamentoAlumno/DepartamentoAdministrativo → Profesores/Alumno/Administrativo: crean respectivamente; Profesores/Alumno/Administrativo → Persona: implementan](image.png)

Código completo del ejercicio

FactoryMethod2.java

package factorymethod3;

 

//Interfaz para productos

// Guía. Contrato que comparten los tipos que implementan Persona.

interface Persona {

void accion();

void cobrar();

}

 

//Implementación de productos concretos: electrodomésticos

// Guía. Relación con Persona. En el diagrama, «implementan».

class Profesores implements Persona {

@Override

public void accion() {

   System.out.println("El profesor da clases.");

}

@Override

public void cobrar() {

   System.out.println("El profesor debería cobrar mas.");

}

 

 

}

 

//Implementación de productos concretos: ropa

// Guía. Relación con Persona. En el diagrama, «implementan».

class Alumno implements Persona {

@Override

public void accion() {

   System.out.println("El alumno asiste a clase");

}

@Override

public void cobrar() {

   System.out.println("El alumno cobra si no aprueba.");

}

 

}

 

//Implementación de persona administrativo

// Guía. Relación con Persona. En el diagrama, «implementan».

class Administrativo implements Persona {

@Override

public void accion() {

 System.out.println("El administrativo curra");

}

@Override

public void cobrar() {

 System.out.println("El administrativo cobra bastante.");

}

 

}

 

 

 

 

//Clase base para la fábrica de productos

abstract class Factory {

public abstract Persona crearPersona();

}

 

//Implementación de fábrica para electrodomésticos

// Guía. Relación con Factory. En el diagrama, «extienden».

class DepartamentoProfesores extends Factory {

@Override

public Persona crearPersona() {

   return new Profesores();

}

}

 

//Implementación de fábrica para ropa

// Guía. Relación con Factory. En el diagrama, «extienden».

class DepartamentoAlumno extends Factory {

@Override

public Persona crearPersona() {

   return new Alumno();

}

}

 

// Guía. Relación con Factory. En el diagrama, «extienden».

class DepartamentoAdministrativo extends Factory {

@Override

public Persona crearPersona() {

   return new Administrativo();

}

}

 

 

//Ejemplo de uso

public class FactoryMethod2 {

// Guía. Ampliar una familia de creadores y comprobar dos operaciones por producto.

public static void main(String\[\] args) {

   // Crear una fábrica de electrodomésticos

   Factory departureProfesores = new DepartamentoProfesores();

   // Utilizar la fábrica para crear un electrodoméstico

   Persona profesores = departureProfesores.crearPersona();

   // Operar con el electrodoméstico

   profesores.accion();

   profesores.cobrar();

 

   // Crear una fábrica de ropa

   Factory departureAlumno = new DepartamentoAlumno();

   // Utilizar la fábrica para crear ropa

   Persona alumno = departureAlumno.crearPersona();

   // Operar con la ropa

   alumno.accion();

   alumno.cobrar();

 

   //administrativo

   Factory departureadmin=new DepartamentoAdministrativo();

   Persona administrativo=departureadmin.crearPersona();

   administrativo.accion();

   administrativo.cobrar();

}

}

**Fragmento del original.** FactoryMethod2.java

`administrativo.cobrar();`

**Salida comprobada.** Consola de la clase de entrada.

`El profesor da clases.`

`El profesor debería cobrar mas.`

`El alumno asiste a clase`

`El alumno cobra si no aprueba.`

`El administrativo curra`

`El administrativo cobra bastante.`

### Catálogo con ordenadores

**Paquete y clase de entrada.** factorymethod4.MainFactoryMethod

**Objetivo.** Cambiar el conjunto de creadores sin alterar el contrato que usa el cliente.

**Enunciado reconstruido.** Sustituye el vehículo por un ordenador en una demostración de tres ventas.

**Clases y responsabilidades.** FabricaElectrodomestico, FabricaRopa y FabricaOrdenadores producen sus respectivos Producto. Ordenadores implementa venta().

**Recorrido.** El cliente solicita cada producto a su creador y ejecuta venta(). En comparación con factorymethod2.FactoryMethod1, esta variante usa archivos separados y el recorrido muestra solo la venta.

Cómo colaboran los tipos

![MainFactoryMethod → Fabrica: usa crearProducto(); FabricaElectrodomestico/FabricaRopa/FabricaOrdenadores → Fabrica: extienden; FabricaElectrodomestico/FabricaRopa/FabricaOrdenadores → Electrodomestico/Ropa/Ordenadores: crean respectivamente; Electrodomestico/Ropa/Ordenadores → Producto: implementan](image.png)

Código completo del ejercicio

MainFactoryMethod.java

package factorymethod4;

 

 

 

 

 

 

 

//Ejemplo de uso

public class MainFactoryMethod {

 // Guía. Cambiar el conjunto de creadores sin alterar el contrato que usa el cliente.

 public static void main(String\[\] args) {

   // Crear una fábrica de electrodomésticos

   Fabrica fabricaElectrodomestico = new FabricaElectrodomestico();

   // Utilizar la fábrica para crear un electrodoméstico

   Producto electrodomestico = fabricaElectrodomestico.crearProducto();

   // Operar con el electrodoméstico

   electrodomestico.venta();

 

   Fabrica fabricaRopa = new FabricaRopa();

   // Utilizar la fábrica para crear un electrodoméstico

   Producto ropa = fabricaRopa.crearProducto();

   // Operar con el electrodoméstico

   ropa.venta();

 

 

   Fabrica fabricaOrdenadores = new FabricaOrdenadores();

   // Utilizar la fábrica para crear un electrodoméstico

   Producto ordenador = fabricaOrdenadores.crearProducto();

   // Operar con el electrodoméstico

   ordenador.venta();

 }

}

Electrodomestico.java

package factorymethod4;

 

//Implementación de productos concretos: electrodomésticos

// Guía. Relación con Producto. En el diagrama, «implementan».

class Electrodomestico implements Producto {

@Override

public void venta() {

   System.out.println("Venta de electrodoméstico.");

}

}

Fabrica.java

package factorymethod4;

 

//Clase base para la fábrica de productos

abstract class Fabrica {

public abstract Producto crearProducto();

}

FabricaElectrodomestico.java

package factorymethod4;

 

//Implementación de fábrica para electrodomésticos

// Guía. Relación con Fabrica. En el diagrama, «extienden».

class FabricaElectrodomestico extends Fabrica {

@Override

public Producto crearProducto() {

   return new Electrodomestico();

}

}

FabricaOrdenadores.java

package factorymethod4;

 

//Implementación de fábrica para electrodomésticos

// Guía. Relación con Fabrica. En el diagrama, «extienden».

class FabricaOrdenadores extends Fabrica {

@Override

public Producto crearProducto() {

   return new Ordenadores();

}

}

FabricaRopa.java

package factorymethod4;

 

//Implementación de fábrica para electrodomésticos

// Guía. Relación con Fabrica. En el diagrama, «extienden».

class FabricaRopa extends Fabrica {

@Override

public Producto crearProducto() {

   return new Ropa();

}

}

Ordenadores.java

package factorymethod4;

 

//Implementación de productos concretos: electrodomésticos

// Guía. Relación con Producto. En el diagrama, «implementan».

class Ordenadores implements Producto {

@Override

public void venta() {

   System.out.println("Venta de Ordenadores.");

}

}

Producto.java

package factorymethod4;

 

// Guía. Contrato que comparten los tipos que implementan Producto.

interface Producto {

   void venta();

   }

Ropa.java

package factorymethod4;

 

//Implementación de productos concretos: electrodomésticos

// Guía. Relación con Producto. En el diagrama, «implementan».

class Ropa implements Producto {

@Override

public void venta() {

   System.out.println("Venta de Ropa.");

}

}

**Fragmento del original.** MainFactoryMethod.java

`Producto ordenador = fabricaOrdenadores.crearProducto();`

**Salida comprobada.** Consola de la clase de entrada.

`Venta de electrodoméstico.`

`Venta de Ropa.`

`Venta de Ordenadores.`

### Creación de profesores

**Paquete y clase de entrada.** factoryMethodPersona.MainFactoryMethod

**Objetivo.** Distinguir la creación de otra instancia de la modificación de una referencia externa.

**Enunciado reconstruido.** Crea dos objetos Persona mediante la misma fábrica y muestra su acción.

**Clases y responsabilidades.** Fabrica declara crearPersona(), FabricaProfesor crea Profesor y Persona define accion().

**Recorrido.** El main crea el primer Profesor y llama a accion(). El método auxiliar crear(...) vuelve a llamar a la fábrica. La asignación a objeto dentro de crear cambia el parámetro local.

Cómo colaboran los tipos

![MainFactoryMethod → Fabrica: llama a crearPersona(); FabricaProfesor → Fabrica: extiende; FabricaProfesor → Profesor: crea; Profesor → Persona: implementa](image.png)

Código completo del ejercicio

MainFactoryMethod.java

package factoryMethodPersona;

 

 

//Ejemplo de uso

public class MainFactoryMethod {

 // Guía. Distinguir la creación de otra instancia de la modificación de una referencia

 // externa.

 public static void main(String\[\] args) {

   // Crear una fábrica de electrodomésticos

   Fabrica fabricaProfesor = new FabricaProfesor();

   // Utilizar la fábrica para crear un electrodoméstico

 

 

   Persona profesor = fabricaProfesor.crearPersona();

   // Operar con el electrodoméstico

   profesor.accion();

 

   crear(profesor,fabricaProfesor);

 

 

 }

 

 public static void crear(Persona objeto,Fabrica fabricaProfesor) {

   objeto =fabricaProfesor.crearPersona();

   objeto.accion();

 

 }

 

}

Fabrica.java

package factoryMethodPersona;

 

//Clase base para la fábrica de productos

abstract class Fabrica {

public abstract Persona crearPersona();

}

FabricaProfesor.java

package factoryMethodPersona;

 

//Implementación de fábrica para electrodomésticos

// Guía. Relación con Fabrica. En el diagrama, «extiende».

class FabricaProfesor extends Fabrica {

@Override

public Persona crearPersona() {

   return new Profesor();

}

}

Persona.java

package factoryMethodPersona;

 

// Guía. Contrato que comparten los tipos que implementan Persona.

interface Persona {

   void accion();

   }

Profesor.java

package factoryMethodPersona;

 

//Implementación de productos concretos: electrodomésticos

// Guía. Relación con Persona. En el diagrama, «implementa».

class Profesor implements Persona {

@Override

public void accion() {

   System.out.println("El profesor da clases:");

}

}

**Fragmento del original.** MainFactoryMethod.java

`objeto =fabricaProfesor.crearPersona();`

**Salida comprobada.** Consola de la clase de entrada.

`El profesor da clases:`

`El profesor da clases:`

## <a id="patron3"></a>Abstract Factory

**Situación.** Un catálogo debe montar una habitación sin mezclar muebles de estilos incompatibles.

**Uso.** Una fábrica ofrece varios métodos para obtener objetos relacionados. Elegir la fábrica selecciona la familia completa.

**Colaboración en el proyecto.** FabricaMuebles declara los métodos y FabricaMueblesModernos o FabricaMueblesVictorianos crean un juego coherente de Silla, Sofa, Mesa y Lampara.

### Dos situaciones profesionales

- Un editor de quioscos usa una fábrica de controles adaptados a cada tipo de pantalla.
- Una plataforma de comercio crea, para cada mercado, un conjunto compatible de formato de precios, comprobante y reglas de presentación.

**Error frecuente y diseño más sencillo.** Elegir una fábrica diferente para cada pieza rompe la coherencia. Si solo se necesita una clase de producto, basta un método fábrica. Añadir una categoría de producto obliga a revisar todas las fábricas.

### Dos familias de muebles y cuatro productos

**Paquete y clase de entrada.** abstractfactory.abstractfactory1

**Objetivo.** Reconocer dónde se garantiza la compatibilidad entre productos de una familia.

**Enunciado reconstruido.** Genera conjuntos modernos y victorianos con silla, sofá, mesa y lámpara.

**Clases y responsabilidades.** FabricaMuebles es el contrato de fábrica. FabricaMueblesModernos y FabricaMueblesVictorianos crean las variantes de Silla, Sofa, Mesa y Lampara.

**Recorrido.** El main elige ambas fábricas, crea cuatro piezas de cada estilo y solicita su descripción. Añadir una nueva pieza requeriría actualizar ambas fábricas.

Cómo colaboran los tipos

![abstractfactory1 → FabricaMuebles: pide las cuatro piezas; FabricaMueblesModernos/FabricaMueblesVictorianos → FabricaMuebles: implementan; FabricaMueblesModernos/FabricaMueblesVictorianos → SillaModerna, SofaModerno/MesaModerna, LamparaModerna/SillaVictoriana, SofaVictoriano/MesaVictoriana, LamparaVictoriana: cada fábrica crea su familia; SillaModerna, SofaModerno/MesaModerna, LamparaModerna/SillaVictoriana, SofaVictoriano/MesaVictoriana, LamparaVictoriana → Silla, Sofa/Mesa, Lampara: cada pieza cumple su contrato](image.png)

Código completo del ejercicio

abstractfactory1.java

package abstractfactory;

 

// Interfaz para el producto abstracto Silla

// Guía. Contrato que comparten los tipos que implementan Silla.

interface Silla {

   void describir();

}

 

// Interfaz para el producto abstracto Sofá

// Guía. Contrato que comparten los tipos que implementan Sofa.

interface Sofa {

   void describir();

}

 

// Guía. Contrato que comparten los tipos que implementan Mesa.

interface Mesa{

   void describir();

}

// Guía. Contrato que comparten los tipos que implementan Lampara.

interface Lampara{

   void describirLampara();

}

 

// Interfaz para la fábrica abstracta de muebles

// Guía. Contrato que comparten los tipos que implementan FabricaMuebles.

interface FabricaMuebles {

   Silla crearSilla();

   Sofa crearSofa();

   Mesa crearMesa();

   Lampara crearLampara();

}

 

 

// Implementación concreta de la fábrica de muebles de estilo moderno

// Guía. Relación con FabricaMuebles. En el diagrama, «implementan».

class FabricaMueblesModernos implements FabricaMuebles {

   @Override

   public Silla crearSilla() {

   return new SillaModerna();

   }

 

   @Override

   public Sofa crearSofa() {

   return new SofaModerno();

   }

   @Override

   public Mesa crearMesa() {

   return new MesaModerna();

   }

   @Override

   public Lampara crearLampara() {

   return new LamparaModerna();

   }

 

}

//crear fabrica de muebles victoriano

//Implementación concreta de la fábrica de muebles de estilo moderno

// Guía. Relación con FabricaMuebles. En el diagrama, «implementan».

class FabricaMueblesVictorianos implements FabricaMuebles {

 @Override

 public Silla crearSilla() {

   return new SillaVictoriana();

 }

 

 @Override

 public Sofa crearSofa() {

   return new SofaVictoriana();

 }

 @Override

 public Mesa crearMesa() {

   return new MesaVictoriana();

 }

 @Override

 public Lampara crearLampara() {

   return new LamparaVictoriana();

 }

 

}

 

 

// Implementación concreta del producto Silla moderna

// Guía. Relación con Silla, Sofa / Mesa, Lampara. En el diagrama, «cada pieza cumple su

// contrato».

class SillaModerna implements Silla {

   @Override

   public void describir() {

   System.out.println("Esta es una silla moderna.");

   }

}

 

// Implementación concreta del producto Sofá moderno

// Guía. Relación con Silla, Sofa / Mesa, Lampara. En el diagrama, «cada pieza cumple su

// contrato».

class SofaModerno implements Sofa {

   @Override

   public void describir() {

   System.out.println("Este es un sofá moderno.");

   }

}

 

// Guía. Relación con Silla, Sofa / Mesa, Lampara. En el diagrama, «cada pieza cumple su

// contrato».

class MesaModerna implements Mesa{

   @Override

   public void describir() {

   System.out.println("Este es una mesa moderna.");

   }

}

// Guía. Relación con Silla, Sofa / Mesa, Lampara. En el diagrama, «cada pieza cumple su

// contrato».

class LamparaModerna implements Lampara{

   @Override

   public void describirLampara() {

   System.out.println("Este es una lampara moderna.");

   }

}

 

 

 

 

//muebles victorianas

// Guía. Relación con Silla, Sofa / Mesa, Lampara. En el diagrama, «cada pieza cumple su

// contrato».

class SillaVictoriana implements Silla{

   @Override

   public void describir() {

   System.out.println("Este es una silla victoriana.");

   }

}

 

//muebles victorianas

class SofaVictoriana implements Sofa{

   @Override

  public void describir() {

   System.out.println("Este es un sofa victoriana.");

  }

}

 

//muebles victorianas

// Guía. Relación con Silla, Sofa / Mesa, Lampara. En el diagrama, «cada pieza cumple su

// contrato».

class MesaVictoriana implements Mesa{

   @Override

  public void describir() {

   System.out.println("Este es una mesa victoriana.");

  }

}

// Guía. Relación con Silla, Sofa / Mesa, Lampara. En el diagrama, «cada pieza cumple su

// contrato».

class LamparaVictoriana implements Lampara{

   @Override

   public void describirLampara() {

   System.out.println("Este es una lampara victoriana.");

   }

}

 

// Ejemplo de uso

public class abstractfactory1 {

   // Guía. Reconocer dónde se garantiza la compatibilidad entre productos de una familia.

   public static void main(String\[\] args) {

   // Crear una fábrica de muebles modernos

   FabricaMuebles fabricaModernos = new FabricaMueblesModernos();

   FabricaMuebles fabricavictoriano= new FabricaMueblesVictorianos();

   // Utilizar la fábrica para crear muebles modernos

   Silla sillaModerna = fabricaModernos.crearSilla();

   Sofa sofaModerno = fabricaModernos.crearSofa();

   Mesa mesaModerna=fabricaModernos.crearMesa();

   Lampara lamparaModerna=fabricaModernos.crearLampara();

   sillaModerna.describir();

   sofaModerno.describir();

   mesaModerna.describir();

   lamparaModerna.describirLampara();

 

 

   //muebles victorianos

   Silla sillavictoriano = fabricavictoriano.crearSilla();

   Sofa sofavictoriano = fabricavictoriano.crearSofa();

   Mesa mesavictoriano=fabricavictoriano.crearMesa();

   Lampara lamparavictoriana=fabricavictoriano.crearLampara();

   sillavictoriano.describir();

   sofavictoriano.describir();

   mesavictoriano.describir();

   lamparavictoriana.describirLampara();

 

 

   }

}

**Fragmento del original.** abstractfactory1.java

`Lampara lamparaModerna=fabricaModernos.crearLampara();`

**Salida comprobada.** Consola de la clase de entrada.

`Esta es una silla moderna.`

`Este es un sofá moderno.`

`Este es una mesa moderna.`

`Este es una lampara moderna.`

`Este es una silla victoriana.`

`Este es un sofa victoriana.`

`Este es una mesa victoriana.`

`Este es una lampara victoriana.`

### Familias de tres piezas

**Paquete y clase de entrada.** abstractfactory.abstractfactory2

**Objetivo.** Relacionar cada operación de la fábrica con una categoría de producto.

**Enunciado reconstruido.** Construye dos juegos de muebles coherentes, cada uno con silla, sofá y mesa.

**Clases y responsabilidades.** FabricaMuebles1 agrupa las operaciones que devuelven Silla1, Sofa1 y Mesa1. Las fábricas modernas y victorianas llevan el sufijo 1.

**Recorrido.** El main crea un conjunto moderno y otro victoriano y describe las tres piezas de cada uno. En esta versión el contrato de fábrica tiene tres operaciones de creación.

Cómo colaboran los tipos

![abstractfactory2 → FabricaMuebles1: pide las tres piezas; FabricaMueblesModernos1/FabricaMueblesVictorianos1 → FabricaMuebles1: implementan; FabricaMueblesModernos1/FabricaMueblesVictorianos1 → SillaModerna1, SofaModerno1/MesaModerna1/SillaVictoriana1, SofaVictoriano1/MesaVictoriana1: cada fábrica crea su familia; SillaModerna1, SofaModerno1/MesaModerna1/SillaVictoriana1, SofaVictoriano1/MesaVictoriana1 → Silla1, Sofa1, Mesa1: cada pieza cumple su contrato](image.png)

Código completo del ejercicio

abstractfactory2.java

package abstractfactory;

 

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

//mesa

// Guía. Contrato que comparten los tipos que implementan Mesa1.

interface Mesa1{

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

   // TODO Auto-generated method stub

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

   // TODO Auto-generated method stub

   return new MesaVictoriano1();

   }

}

 

// Implementación concreta del producto Silla moderna

// Guía. Relación con Silla1, Sofa1, Mesa1. En el diagrama, «cada pieza cumple su contrato».

class SillaModerna1 implements Silla1 {

   @Override

   public void describir() {

   System.out.println("Esta es una silla moderna.");

   }

}

 

// Implementación concreta del producto Sofá moderno

// Guía. Relación con Silla1, Sofa1, Mesa1. En el diagrama, «cada pieza cumple su contrato».

class SofaModerno1 implements Sofa1 {

   @Override

   public void describir() {

   System.out.println("Este es un sofá moderno.");

   }

}

 

// Guía. Relación con Silla1, Sofa1, Mesa1. En el diagrama, «cada pieza cumple su contrato».

class MesaModerna1 implements Mesa1{

 

   @Override

   public void describir() {

   System.out.println("Este es una mesa moderna.");

 

   }

 

}

 

// Implementación concreta del producto Silla victoriana

// Guía. Relación con Silla1, Sofa1, Mesa1. En el diagrama, «cada pieza cumple su contrato».

class SillaVictoriana1 implements Silla1 {

   @Override

   public void describir() {

   System.out.println("Esta es una silla victoriana.");

   }

}

 

// Implementación concreta del producto Sofá victoriano

// Guía. Relación con Silla1, Sofa1, Mesa1. En el diagrama, «cada pieza cumple su contrato».

class SofaVictoriano1 implements Sofa1 {

   @Override

   public void describir() {

   System.out.println("Este es un sofá victoriano.");

   }

}

class MesaVictoriano1 implements Mesa1{

 

   @Override

   public void describir() {

   System.out.println("Esta es una mesa victoriana.");

 

   }

 

}

 

// Ejemplo de uso

public class abstractfactory2 {

   // Guía. Relacionar cada operación de la fábrica con una categoría de producto.

   public static void main(String\[\] args) {

   // Crear una fábrica de muebles modernos

   FabricaMuebles1 fabricaModernos = new FabricaMueblesModernos1();

   // Utilizar la fábrica para crear muebles modernos

   Silla1 sillaModerna = fabricaModernos.crearSilla();

   Sofa1 sofaModerno = fabricaModernos.crearSofa();

   Mesa1 mesaModerna=fabricaModernos.crearMesa();

 

   sillaModerna.describir();

   sofaModerno.describir();

   mesaModerna.describir();

 

   // Crear una fábrica de muebles victorianos

   FabricaMuebles1 fabricaVictorianos = new FabricaMueblesVictorianos1();

   // Utilizar la fábrica para crear muebles victorianos

   Silla1 sillaVictoriana = fabricaVictorianos.crearSilla();

   Sofa1 sofaVictoriano = fabricaVictorianos.crearSofa();

   Mesa1 mesaVictoriano=fabricaVictorianos.crearMesa();

 

   sillaVictoriana.describir();

   sofaVictoriano.describir();

   mesaVictoriano.describir();

 

 

 

 

 

   }

 

 

 

 

 

}

**Fragmento del original.** abstractfactory2.java

`Mesa1 mesaVictoriano=fabricaVictorianos.crearMesa();`

**Salida comprobada.** Consola de la clase de entrada.

`Esta es una silla moderna.`

`Este es un sofá moderno.`

`Este es una mesa moderna.`

`Esta es una silla victoriana.`

`Este es un sofá victoriano.`

`Esta es una mesa victoriana.`

### Familias de FP

**Paquete y clase de entrada.** abstractfactory.abstractfactory3

**Objetivo.** Identificar una fábrica de familia aunque el cliente declare clases concretas.

**Enunciado reconstruido.** Genera una pareja profesor y alumno para Sanidad, Informática y Administración.

**Clases y responsabilidades.** CentroFp define crearProfesor() y crearAlumno(). CentroFpSanitaria, CentroFpInformatica y CentroFpAdministrativa crean productos compatibles de los contratos ProfesorFp y AlumnoFp.

**Recorrido.** El main crea dos objetos de cada rama y llama a describirProfesor() y describirAlumnor(). Los productos usan interfaces, aunque el cliente declara las fábricas con sus tipos concretos.

Cómo colaboran los tipos

![abstractfactory3 → CentroFpSanitaria/CentroFpInformatica/CentroFpAdministrativa: pide profesor y alumno; CentroFpSanitaria/CentroFpInformatica/CentroFpAdministrativa → CentroFp: implementan; CentroFpSanitaria/CentroFpInformatica/CentroFpAdministrativa → ProfesorFpSanitaria, AlumnoFpSanitaria/ProfesorFpInformatica, AlumnoFpInformatica/ProfesorFpAdministrativa, AlumnoFpAdministrativa: crean la pareja de su rama; ProfesorFpSanitaria, AlumnoFpSanitaria/ProfesorFpInformatica, AlumnoFpInformatica/ProfesorFpAdministrativa, AlumnoFpAdministrativa → ProfesorFp, AlumnoFp: cumplen sus contratos](image.png)

Código completo del ejercicio

abstractfactory3.java

package abstractfactory;

 

//Interfaz para el producto abstracto profesorfp

// Guía. Contrato que comparten los tipos que implementan ProfesorFp.

interface ProfesorFp {

   void describirProfesor();

}

 

//Interfaz para el producto abstracto alumnofp

// Guía. Contrato que comparten los tipos que implementan AlumnoFp.

interface AlumnoFp {

   void describirAlumnor();

}

 

 

//Interfaz para la fábrica abstracta de centrofp

// Guía. Contrato que comparten los tipos que implementan CentroFp.

interface CentroFp {

   ProfesorFp crearProfesor();

   AlumnoFp crearAlumno();

   }

 

//Implementación concreta de la fábrica de alumnos y profesores

// Guía. Relación con CentroFp. En el diagrama, «implementan».

class CentroFpSanitaria implements CentroFp {

   @Override

   public ProfesorFp crearProfesor() {

   return new ProfesorFpSanitaria();

   }

 

   @Override

   public AlumnoFp crearAlumno() {

   return new AlumnoFpSanitaria();

   }

}

//Implementación concreta de profesores rama sanitaria

// Guía. Relación con ProfesorFp, AlumnoFp. En el diagrama, «cumplen sus contratos».

class ProfesorFpSanitaria implements ProfesorFp {

   @Override

   public void describirProfesor() {

   System.out.println("Este profesor es de la rama sanitaria.");

   }

}

 

//Implementación concreta del alumnos rama sanitaria

// Guía. Relación con ProfesorFp, AlumnoFp. En el diagrama, «cumplen sus contratos».

class AlumnoFpSanitaria implements AlumnoFp {

   @Override

   public void describirAlumnor() {

   System.out.println("Este alumno es de la rama sanitaria.");

   }

}

//fp rama informatica

// Guía. Relación con CentroFp. En el diagrama, «implementan».

class CentroFpInformatica implements CentroFp {

   @Override

   public ProfesorFp crearProfesor() {

   return new ProfesorFpInformatica();

   }

 

   @Override

   public AlumnoFp crearAlumno() {

   return new AlumnoFpInformatica();

   }

}

//Implementación concreta de profesores rama informatica

// Guía. Relación con ProfesorFp, AlumnoFp. En el diagrama, «cumplen sus contratos».

class ProfesorFpInformatica implements ProfesorFp {

   @Override

   public void describirProfesor() {

   System.out.println("Este profesor es de la rama informatica.");

   }

}

 

//Implementación concreta del alumnos rama informatica

// Guía. Relación con ProfesorFp, AlumnoFp. En el diagrama, «cumplen sus contratos».

class AlumnoFpInformatica implements AlumnoFp {

   @Override

   public void describirAlumnor() {

   System.out.println("Este alumno es de la rama informatica.");

   }

}

 

//implementacion de la rama administrativa

 

// Guía. Relación con CentroFp. En el diagrama, «implementan».

class CentroFpAdministrativa implements CentroFp {

   @Override

   public ProfesorFp crearProfesor() {

   return new ProfesorFpAdministrativa();

   }

 

   @Override

   public AlumnoFp crearAlumno() {

   return new AlumnoFpAdministrativa();

   }

}

//Implementación concreta de profesores rama sanitaria

// Guía. Relación con ProfesorFp, AlumnoFp. En el diagrama, «cumplen sus contratos».

class ProfesorFpAdministrativa implements ProfesorFp {

   @Override

   public void describirProfesor() {

   System.out.println("Este profesor es de la rama administrativa.");

   }

}

 

//Implementación concreta del alumnos rama sanitaria

// Guía. Relación con ProfesorFp, AlumnoFp. En el diagrama, «cumplen sus contratos».

class AlumnoFpAdministrativa implements AlumnoFp {

   @Override

   public void describirAlumnor() {

   System.out.println("Este alumno es de la rama administrativa.");

   }

}

 

 

 

 

//Ejemplo de uso

public class abstractfactory3 {

   // Guía. Identificar una fábrica de familia aunque el cliente declare clases concretas.

   public static void main(String\[\] args) {

   //rama sanitaria

   CentroFpSanitaria ramasanitaria = new CentroFpSanitaria();

 

   ProfesorFp profesorFpsanitaria = ramasanitaria.crearProfesor();

   AlumnoFp alumnoFpSanitaria = ramasanitaria.crearAlumno();

 

   profesorFpsanitaria.describirProfesor();

   alumnoFpSanitaria.describirAlumnor();

 

   //rama informatica

   CentroFpInformatica ramainformatica = new CentroFpInformatica();

 

   ProfesorFp profesorFpinformatica = ramainformatica.crearProfesor();

   AlumnoFp alumnoFpinformatica = ramainformatica.crearAlumno();

 

   profesorFpinformatica.describirProfesor();

   alumnoFpinformatica.describirAlumnor();

 

   // rama administrativa

   //rama informatica

   CentroFpAdministrativa ramaAdministrativa = new CentroFpAdministrativa();

 

   ProfesorFp profesorFpAdministrativa = ramaAdministrativa.crearProfesor();

   AlumnoFp alumnoFpAdministrativa = ramaAdministrativa.crearAlumno();

 

   profesorFpAdministrativa.describirProfesor();

   alumnoFpAdministrativa.describirAlumnor();

 

 

   }

}

**Fragmento del original.** abstractfactory3.java

`AlumnoFp alumnoFpAdministrativa = ramaAdministrativa.crearAlumno();`

**Salida comprobada.** Consola de la clase de entrada.

`Este profesor es de la rama sanitaria.`

`Este alumno es de la rama sanitaria.`

`Este profesor es de la rama informatica.`

`Este alumno es de la rama informatica.`

`Este profesor es de la rama administrativa.`

`Este alumno es de la rama administrativa.`

## <a id="patron4"></a>Builder

**Situación.** Un pedido puede incluir muchos datos opcionales y resulta difícil recordar el orden de los parámetros del constructor.

**Uso.** El constructor auxiliar recoge los datos por pasos y entrega el objeto terminado. Puede incorporar un director para repetir una secuencia común.

**Colaboración en el proyecto.** Cocina dirige a PizzaBuilder y sus tres implementaciones. En builderpizza, Pizza.Builder recoge opciones con llamadas encadenadas y build() crea Pizza.

### Dos situaciones profesionales

- Un generador de informes recoge títulos, filtros y formato antes de generar la configuración.
- Un configurador de puesto de trabajo prepara un pedido con monitor, teclado y accesorios elegidos por el usuario.

**Error frecuente y diseño más sencillo.** Permitir construir un producto incompleto traslada el fallo al cliente. Para dos parámetros obligatorios bien diferenciados, un constructor suele ser suficiente.

### Tres recetas desde la misma cocina

**Paquete y clase de entrada.** builder.MainBuilder

**Objetivo.** Diferenciar la secuencia del director de los datos aportados por cada receta.

**Enunciado reconstruido.** Prepara pizzas hawaiana, barbacoa y de verduras conservando un mismo orden de elaboración.

**Clases y responsabilidades.** Cocina dirige la preparación, PizzaBuilder define los pasos y PizzaHawaianaBuilder, PizzaBarbacoa y PizzaVerduras fijan los ingredientes de Pizza.

**Recorrido.** Para cada receta, el main instala un constructor. Cocina llama a los pasos de masa, salsa, relleno y tamaño. Después se recupera la Pizza y se imprime.

Cómo colaboran los tipos

![MainBuilder → Cocina: elige receta y pide construir; Cocina → PizzaBuilder: ordena los pasos; PizzaHawaianaBuilder/PizzaBarbacoa/PizzaVerduras → PizzaBuilder: implementan; PizzaHawaianaBuilder/PizzaBarbacoa/PizzaVerduras → Pizza: configuran masa, salsa, relleno y tamaño](image.png)

Código completo del ejercicio

MainBuilder.java

package builder;

 

 

 

 

 

//Ejemplo de uso

public class MainBuilder {

 // Guía. Diferenciar la secuencia del director de los datos aportados por cada receta.

 public static void main(String\[\] args) {

   Cocina cocina = new Cocina();

   PizzaBuilder builder = new PizzaHawaianaBuilder();

 

   PizzaBuilder builder2=new PizzaBarbacoa();

 

   PizzaBuilder builder3=new PizzaVerduras();

 

   //pizza hawaiana

   cocina.setBuilder(builder);

   cocina.construirPizza();

   Pizza pizza = cocina.getPizza();

   pizza.mostrar();

   //pizza barbacoa

   cocina.setBuilder(builder2);

   cocina.construirPizza();

   Pizza pizza2 = cocina.getPizza();

   pizza2.mostrar();

   //pizza verduras

   cocina.setBuilder(builder3);

   cocina.construirPizza();

   Pizza pizza3 = cocina.getPizza();

   pizza3.mostrar();

 

 

 

 }

}

Cocina.java

package builder;

 

//Clase Director que utiliza el Builder para construir pizzas

// Guía. Relación con PizzaBuilder. En el diagrama, «ordena los pasos».

class Cocina {

private PizzaBuilder builder;

 

public void setBuilder(PizzaBuilder builder) {

   this.builder = builder;

}

 

 

public Pizza getPizza() {

   return builder.getPizza();

}

 

public void construirPizza() {

   builder.construirMasa();

   builder.construirSalsa();

   builder.construirRelleno();

   builder.construirSize();

}

}

Pizza.java

package builder;

 

//Clase Pizza que queremos construir

class Pizza {

   //atributos de la pizza

String masa;

String salsa;

String relleno;

String size;

   //constructor

public Pizza(String masa, String salsa, String relleno, String size) {

   this.masa = masa;

   this.salsa = salsa;

   this.relleno = relleno;

}

 

//metodo para mostrar los datos de la pizza

public void mostrar() {

   System.out.println("Pizza: Masa-" + masa + ", Salsa-" + salsa + ", Relleno-" + relleno

   +" ,Size:"+size);

}

}

PizzaBarbacoa.java

package builder;

 

 

 

 

//Implementación concreta del Builder para Pizza Hawaiana

// Guía. Relación con PizzaBuilder. En el diagrama, «implementan».

class PizzaBarbacoa implements PizzaBuilder {

private Pizza pizza;

 

public PizzaBarbacoa() {

   pizza = new Pizza("Fina", "Tomate", "carne buena","Familiar");

}

 

@Override

public void construirMasa() {

   pizza.masa="super gruesa";

}

 

@Override

public void construirSalsa() {

   pizza.salsa="barbacoa";

}

 

@Override

public void construirRelleno() {

   pizza.relleno="carne to wena en verdad";

}

@Override

public void construirSize() {

  pizza.size="extra familiar";

}

 

 

@Override

public Pizza getPizza() {

   return pizza;

}

}

PizzaBuilder.java

package builder;

 

//Interfaz Builder para construir pizzas

// Guía. Contrato que comparten los tipos que implementan PizzaBuilder.

interface PizzaBuilder {

void construirMasa();

void construirSalsa();

void construirRelleno();

Pizza getPizza();

void construirSize();

}

PizzaHawaianaBuilder.java

package builder;

 

 

 

 

//Implementación concreta del Builder para Pizza Hawaiana

// Guía. Relación con PizzaBuilder. En el diagrama, «implementan».

class PizzaHawaianaBuilder implements PizzaBuilder {

private Pizza pizza;

 

public PizzaHawaianaBuilder() {

   pizza = new Pizza("Fina", "Tomate", "Piña y Jamón","Familiar");

}

 

@Override

public void construirMasa() {

   pizza.masa="gruesa";

}

 

@Override

public void construirSalsa() {

   pizza.salsa="Tomate con oregano";

}

 

@Override

public void construirRelleno() {

   pizza.relleno="Piña, jamon y queso";

}

@Override

public void construirSize() {

  pizza.size="pequeña";

}

 

 

@Override

public Pizza getPizza() {

   return pizza;

}

}

PizzaVerduras.java

package builder;

 

 

 

 

//Implementación concreta del Builder para Pizza Hawaiana

// Guía. Relación con PizzaBuilder. En el diagrama, «implementan».

class PizzaVerduras implements PizzaBuilder {

private Pizza pizza;

 

public PizzaVerduras() {

   pizza = new Pizza("Fina", "Tomate", "carne buena","Familiar");

}

 

@Override

public void construirMasa() {

   pizza.masa="muy fina";

}

 

@Override

public void construirSalsa() {

   pizza.salsa="boloñesa";

}

 

@Override

public void construirRelleno() {

   pizza.relleno="verduras de todo tipo";

}

@Override

public void construirSize() {

  pizza.size="familiar";

}

 

 

@Override

public Pizza getPizza() {

   return pizza;

}

}

**Fragmento del original.** MainBuilder.java

`cocina.construirPizza();`

**Salida comprobada.** Consola de la clase de entrada.

`Pizza: Masa-gruesa, Salsa-Tomate con oregano, Relleno-Piña, jamon y queso ,Size:pequeña`

`Pizza: Masa-super gruesa, Salsa-barbacoa, Relleno-carne to wena en verdad ,Size:extra familiar`

`Pizza: Masa-muy fina, Salsa-boloñesa, Relleno-verduras de todo tipo ,Size:familiar`

### Una ficha de producto encadenada

**Paquete y clase de entrada.** builder1.BuilderMain1

**Objetivo.** Explicar para qué devuelve this cada método de configuración.

**Enunciado reconstruido.** Construye una ficha de camiseta indicando los seis datos mediante llamadas encadenadas.

**Clases y responsabilidades.** ProductoBuilder, declarado en ProductBuilder.java, guarda la configuración. Producto contiene los datos de la ficha y los imprime.

**Recorrido.** Cada llamada guarda un dato y devuelve el constructor auxiliar. build() construye Producto. El main lo usa sin un director separado.

Cómo colaboran los tipos

![BuilderMain1 → ProductoBuilder: encadena datos; ProductoBuilder → Producto: construye con build()](image.png)

Código completo del ejercicio

BuilderMain1.java

package builder1;

 

 

 

public class BuilderMain1 {

 // Guía. Explicar para qué devuelve this cada método de configuración.

 public static void main(String\[\] args) {

   // Usando el Builder para construir un Producto

   Producto producto = new ProductoBuilder()

   .nombre("Camiseta")

   .descripcion("Camiseta de Star Trek")

   .precio(20.0)

   .fabricante("Microsoft")

   .stock(30)

   .talla(12.0)

   .build();

 

   // Imprimir detalles del producto

   producto.imprimirDetalles();

 }

}

ProductBuilder.java

package builder1;

 

//Clase Builder para construir productos

// Guía. Relación con Producto. En el diagrama, «construye con build()».

class ProductoBuilder {

private String nombre;

private String descripcion;

private double precio;

private String fabricante;

private int stock;

private double talla;

 

// Métodos para establecer los atributos del producto

 

public ProductoBuilder nombre(String nombre) {

   this.nombre = nombre;

   return this;

}

 

public ProductoBuilder descripcion(String descripcion) {

 

   this.descripcion = descripcion;

   return this;

}

 

public ProductoBuilder precio(double precio) {

   this.precio = precio;

   return this;

}

public ProductoBuilder fabricante(String fabricante) {

   this.fabricante=fabricante;

   return this;

}

public ProductoBuilder stock(int stock) {

   this.stock=stock;

   return this;

}

 

public ProductoBuilder talla(double talla) {

   this.talla=talla;

   return this;

}

 

//Método build para construir el objeto Producto

public Producto build() {

   return new Producto(nombre, descripcion,precio, fabricante,stock,talla);

}

}

Producto.java

package builder1;

 

//Clase Producto

class Producto {

private String nombre;

private String descripcion;

private double precio;

private String fabricante;

private int stock;

private double talla;

 

//definimos rl constructor

public Producto(String nombre,String descripcion, double precio, String fabricante, int stock, double talla) {

   this.nombre = nombre;

   this.descripcion=descripcion;

   this.precio = precio;

   this.fabricante=fabricante;

   this.stock=stock;

   this.talla=talla;

}

//definimos getter

public int getStock() {

   return stock;

}

 

public double getTalla() {

   return talla;

}

public void setTalla(double talla) {

   this.talla = talla;

}

public String getFabricante() {

   return fabricante;

}

 

// Getters

public String getNombre() {

   return nombre;

}

 

public double getPrecio() {

   return precio;

}

 

public String getDescripcion() {

   return descripcion;

}

 

//Método para imprimir los detalles del producto

public void imprimirDetalles() {

System.out.println("Nombre: " + nombre);

System.out.println("Descripción: " + descripcion);

System.out.println("Precio: " + precio);

System.out.println("Fabricante: " + fabricante);

System.out.println("Stock: " + stock);

System.out.println("Talla: " + talla);

}

 

}

**Fragmento del original.** BuilderMain1.java

`.build();`

**Salida comprobada.** Consola de la clase de entrada.

`Nombre: Camiseta`

`Descripción: Camiseta de Star Trek`

`Precio: 20.0`

`Fabricante: Microsoft`

`Stock: 30`

`Talla: 12.0`

### La ficha reproducida en otro paquete

**Paquete y clase de entrada.** builderVideojuegos.BuilderMain1

**Objetivo.** Comparar dos implementaciones equivalentes en paquetes diferentes.

**Enunciado reconstruido.** Construye la misma ficha y verifica qué cambia con respecto a builder1.

**Clases y responsabilidades.** ProductoBuilder y Producto repiten la misma lógica, con nombres de clases iguales en otro paquete.

**Recorrido.** La cadena de setters y la salida coinciden con builder1. La diferencia comprobada en los tres archivos es la declaración del paquete. El producto del ejemplo sigue siendo una camiseta.

Cómo colaboran los tipos

![BuilderMain1 → ProductoBuilder: encadena datos; ProductoBuilder → Producto: construye con build()](image.png)

Código completo del ejercicio

BuilderMain1.java

package builderVideojuegos;

 

 

 

public class BuilderMain1 {

 // Guía. Comparar dos implementaciones equivalentes en paquetes diferentes.

 public static void main(String\[\] args) {

   // Usando el Builder para construir un Producto

   Producto producto = new ProductoBuilder()

   .nombre("Camiseta")

   .descripcion("Camiseta de Star Trek")

   .precio(20.0)

   .fabricante("Microsoft")

   .stock(30)

   .talla(12.0)

   .build();

 

   // Imprimir detalles del producto

   producto.imprimirDetalles();

 }

}

ProductBuilder.java

package builderVideojuegos;

 

//Clase Builder para construir productos

// Guía. Relación con Producto. En el diagrama, «construye con build()».

class ProductoBuilder {

private String nombre;

private String descripcion;

private double precio;

private String fabricante;

private int stock;

private double talla;

 

// Métodos para establecer los atributos del producto

 

public ProductoBuilder nombre(String nombre) {

   this.nombre = nombre;

   return this;

}

 

public ProductoBuilder descripcion(String descripcion) {

 

   this.descripcion = descripcion;

   return this;

}

 

public ProductoBuilder precio(double precio) {

   this.precio = precio;

   return this;

}

public ProductoBuilder fabricante(String fabricante) {

   this.fabricante=fabricante;

   return this;

}

public ProductoBuilder stock(int stock) {

   this.stock=stock;

   return this;

}

 

public ProductoBuilder talla(double talla) {

   this.talla=talla;

   return this;

}

 

//Método build para construir el objeto Producto

public Producto build() {

   return new Producto(nombre, descripcion,precio, fabricante,stock,talla);

}

}

Producto.java

package builderVideojuegos;

 

//Clase Producto

class Producto {

private String nombre;

private String descripcion;

private double precio;

private String fabricante;

private int stock;

private double talla;

 

//definimos rl constructor

public Producto(String nombre,String descripcion, double precio, String fabricante, int stock, double talla) {

   this.nombre = nombre;

   this.descripcion=descripcion;

   this.precio = precio;

   this.fabricante=fabricante;

   this.stock=stock;

   this.talla=talla;

}

//definimos getter

public int getStock() {

   return stock;

}

 

public double getTalla() {

   return talla;

}

public void setTalla(double talla) {

   this.talla = talla;

}

public String getFabricante() {

   return fabricante;

}

 

// Getters

public String getNombre() {

   return nombre;

}

 

public double getPrecio() {

   return precio;

}

 

public String getDescripcion() {

   return descripcion;

}

 

//Método para imprimir los detalles del producto

public void imprimirDetalles() {

System.out.println("Nombre: " + nombre);

System.out.println("Descripción: " + descripcion);

System.out.println("Precio: " + precio);

System.out.println("Fabricante: " + fabricante);

System.out.println("Stock: " + stock);

System.out.println("Talla: " + talla);

}

 

}

**Fragmento del original.** BuilderMain1.java

`.talla(12.0)`

**Salida comprobada.** Consola de la clase de entrada.

`Nombre: Camiseta`

`Descripción: Camiseta de Star Trek`

`Precio: 20.0`

`Fabricante: Microsoft`

`Stock: 30`

`Talla: 12.0`

### Una pizza con opciones

**Paquete y clase de entrada.** builderpizza.MainSimplificado

**Objetivo.** Distinguir opciones obligatorias y opcionales en una clase anidada.

**Enunciado reconstruido.** Construye una pizza con masa fina y elige su tipo y extra de queso.

**Clases y responsabilidades.** Pizza.Builder es la clase anidada estática. Recibe la masa al crearse, reúne las opciones y entrega Pizza.

**Recorrido.** El main crea Pizza.Builder con la masa, indica el tipo y el queso y ejecuta build(). El objeto final copia la configuración desde el constructor auxiliar.

Cómo colaboran los tipos

![MainSimplificado → Pizza.Builder: fija masa y opciones; Pizza.Builder → Pizza: construye con build()](image.png)

Código completo del ejercicio

MainSimplificado.java

package builderpizza;

 

public class MainSimplificado {

   // Guía. Distinguir opciones obligatorias y opcionales en una clase anidada.

   public static void main(String\[\] args) {

   Pizza hawaiana = new Pizza.Builder("Fina")

   .tipo("Hawaiana")

   .extraQueso(true)

   .build();

 

   hawaiana.mostrar(); // Muestra los atributos establecidos

   }

}

Pizza.java

package builderpizza;

 

//Pizza.java (simplificada)

public class Pizza {

 private String masa;

 private String tipo;

 private boolean extraQueso;

 

 // Constructor privado accesible desde Builder

 private Pizza(Builder builder) {

   this.masa = builder.masa;

   this.tipo = builder.tipo;

   this.extraQueso = builder.extraQueso;

 }

 

 public void mostrar() {

   System.out.println("Pizza: " + tipo + ", Masa-" + masa + ", ExtraQueso-" + extraQueso);

 }

 

 // Clase interna Builder

 public static class Builder {

   private String masa;

   private String tipo;

   private boolean extraQueso = false;

 

   public Builder(String masa) {

   this.masa = masa;

   }

 

   public Builder tipo(String tipo) {

   this.tipo = tipo;

   return this;

   }

 

   public Builder extraQueso(boolean extraQueso) {

   this.extraQueso = extraQueso;

   return this;

   }

 

   public Pizza build() {

   return new Pizza(this);

   }

 }

}

**Fragmento del original.** MainSimplificado.java

`Pizza hawaiana = new Pizza.Builder("Fina")`

**Salida comprobada.** Consola de la clase de entrada.

`Pizza: Hawaiana, Masa-Fina, ExtraQueso-true`

Otro ejemplo de Factory Method

PATRON DE DISEÑO ABSTRACFACTORY

  Vamos a usar un caso sencillo: una aplicación con tema claro y tema oscuro.

Cada tema tiene dos elementos relacionados:

\- Un botón.

\- Un menú.

Queremos que el botón y el menú pertenezcan siempre al mismo tema.

1\. Los componentes

Estas interfaces y clases las utilizaremos en las dos versiones:

interface Boton {

   void mostrar();

}

interface Menu {

   void mostrar();

}

class BotonClaro implements Boton {

   public void mostrar() {

   System.out.println("Botón de tema claro");

   }

}

class MenuClaro implements Menu {

   public void mostrar() {

   System.out.println("Menú de tema claro");

   }

}

class BotonOscuro implements Boton {

   public void mostrar() {

   System.out.println("Botón de tema oscuro");

   }

}

class MenuOscuro implements Menu {

   public void mostrar() {

   System.out.println("Menú de tema oscuro");

   }

}

2\. Primero, sin Abstract Factory

La aplicación crea directamente los componentes:

public class Main {

   public static void main(String\[\] args) {

   String tema = "oscuro";

   Boton boton;

   Menu menu;

   if (tema.equals("oscuro")) {

   boton = new BotonOscuro();

   menu = new MenuOscuro();

   } else {

   boton = new BotonClaro();

   menu = new MenuClaro();

   }

   boton.mostrar();

   menu.mostrar();

   }

}

Funciona. Para una aplicación tan pequeña, esta solución puede ser suficiente.

El problema aparece cuando más partes de la aplicación tienen que crear componentes: una ventana, un formulario, una pantalla de ajustes… Todas pueden acabar repitiendo la selección del tema.

Además, podemos equivocarnos y mezclar elementos:

Boton boton = new BotonOscuro();

Menu menu = new MenuClaro(); // Se ha mezclado el tema

Java acepta este código: ambos objetos cumplen sus interfaces, pero visualmente no forman una familia coherente.

3\. Ahora, con Abstract Factory

En lugar de crear cada componente por separado, elegimos una fábrica que crea todos los componentes de un tema.

Primero definimos qué debe poder crear cualquier fábrica:

interface FabricaTema {

   Boton crearBoton();

   Menu crearMenu();

}

Esta es la Abstract Factory. Aunque se llame así, en Java puede representarse con una interfaz; no necesita ser una clase abstract.

Después creamos una fábrica para cada familia:

class FabricaClara implements FabricaTema {

   public Boton crearBoton() {

   return new BotonClaro();

   }

   public Menu crearMenu() {

   return new MenuClaro();

   }

}

class FabricaOscura implements FabricaTema {

   public Boton crearBoton() {

   return new BotonOscuro();

   }

   public Menu crearMenu() {

   return new MenuOscuro();

   }

}

La aplicación recibe una fábrica y le pide sus componentes:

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

Por último, elegimos la familia al arrancar:

public class Main {

   public static void main(String\[\] args) {

   String tema = "oscuro";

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

La salida es:

Botón de tema oscuro

Menú de tema oscuro

## <a id="patron5"></a>

## Prototype

**Situación.** El usuario configura un ordenador y quiere duplicar esa configuración para cambiar solo el almacenamiento.

**Uso.** El nuevo ejemplar parte de un objeto existente. La operación de copia debe decidir qué datos mutables se duplican y cuáles se comparten.

**Colaboración en el proyecto.** Ordenador declara clonar(), OrdenadorSobremesa implementa la copia con su constructor de copia y MainOrdenador modifica el ejemplar obtenido. En prototype1, Persona utiliza super.clone().

### Dos situaciones profesionales

- Un editor gráfico copia una forma con su estilo antes de desplazarla.
- Un sistema de reservas duplica la plantilla de una sala y sustituye los recursos de un evento.
- Otro ejemplo real es para crear algo parecido a un pool de conexiones.

**Error frecuente y diseño más sencillo.** Una copia superficial conserva referencias a objetos mutables compartidos. Con un objeto de dos campos, un constructor de copia directo puede bastar sin una interfaz de prototipos.

### Clonar y modificar un procesador

**Paquete y clase de entrada.** prototypebasico.MainOrdenador

**Objetivo.** Comprobar el alcance de una modificación sobre una copia.

**Enunciado reconstruido.** Obtén dos sobremesas desde un prototipo y cambia el procesador de la segunda copia.

**Clases y responsabilidades.** Ordenador declara clonar(); OrdenadorSobremesa guarda el procesador y fabrica copias mediante su constructor de copia.

**Recorrido.** El main clona dos veces, imprime ambos resultados y modifica con setProcesador() solo la segunda copia. Después vuelve a mostrarla.

Cómo colaboran los tipos

![MainOrdenador → OrdenadorSobremesa: llama a clonar(); OrdenadorSobremesa → Ordenador: implementa; OrdenadorSobremesa → OrdenadorSobremesa: constructor de copia](image.png)

Código completo del ejercicio

MainOrdenador.java

 

package prototypebasico;

 

//Clase Client que utiliza el Prototype

public class MainOrdenador {

 // Guía. Comprobar el alcance de una modificación sobre una copia.

 public static void main(String\[\] args) {

   // Crear un prototipo de ordenador de sobremesa

   OrdenadorSobremesa ordenadorSobremesaPrototipo = new OrdenadorSobremesa("Intel i5");

 

 

   // Clonar el ordenador de sobremesa prototipo para crear un nuevo ordenador

   OrdenadorSobremesa nuevoOrdenador1 = ordenadorSobremesaPrototipo.clonar();

   System.out.println("Primer ordenador clonado:");

   nuevoOrdenador1.especificaciones();

 

   // Clonar el ordenador de sobremesa prototipo para crear otro ordenador nuevo

   OrdenadorSobremesa nuevoOrdenador2 = ordenadorSobremesaPrototipo.clonar();

   System.out.println("\\nSegundo ordenador clonado:");

   nuevoOrdenador2.especificaciones();

   nuevoOrdenador2.setProcesador("intel i9 en verdad ave");

   System.out.println("\\n modificado el procesador canio");

   nuevoOrdenador2.especificaciones();

 

 

 

 }

}

Ordenador.java

package prototypebasico;

 

//Interfaz Prototype

// Guía. Contrato que comparten los tipos que implementan Ordenador.

interface Ordenador extends Cloneable {

Ordenador clonar(); //metodo clonar

void especificaciones(); //metodo especificaciones

}

OrdenadorSobremesa.java

package prototypebasico;

 

//Implementación concreta de Prototype para un ordenador de sobremesa

// Guía. Relación con Ordenador. En el diagrama, «implementa».

class OrdenadorSobremesa implements Ordenador {

private String procesador;

 

 

public OrdenadorSobremesa(String procesador) {

   this.setProcesador(procesador);

 

}

 

// Constructor de copia para clonar el ordenador de sobremesa

public OrdenadorSobremesa(OrdenadorSobremesa otroOrdenador) {

   this.setProcesador(otroOrdenador.getProcesador());

 

}

 

@Override

public OrdenadorSobremesa clonar() {

   return new OrdenadorSobremesa(this);

}

 

@Override

public void especificaciones() {

   System.out.println("Especificaciones del ordenador de sobremesa:");

   System.out.println("Procesador: " + getProcesador());

 

}

 

public String getProcesador() {

   return procesador;

}

 

public void setProcesador(String procesador) {

   this.procesador = procesador;

}

}

**Fragmento del original.** MainOrdenador.java

`nuevoOrdenador2.setProcesador("intel i9 en verdad ave");`

**Salida comprobada.** Consola de la clase de entrada.

`Primer ordenador clonado:`

`Especificaciones del ordenador de sobremesa:`

`Procesador: Intel i5`

` `

`Segundo ordenador clonado:`

`Especificaciones del ordenador de sobremesa:`

`Procesador: Intel i5`

` `

` modificado el procesador canio`

`Especificaciones del ordenador de sobremesa:`

`Procesador: intel i9 en verdad ave`

### Copias con configuración de hardware

**Paquete y clase de entrada.** prototype.MainOrdenador

**Objetivo.** Distinguir lo que se guarda de lo que se imprime al depurar una copia.

**Enunciado reconstruido.** Duplica ordenadores con datos de hardware, cambia el almacenamiento de una copia y revisa qué muestra cada variante.

**Clases y responsabilidades.** Ordenador define clonar(). OrdenadorSobremesa y OrdenadorSobremesa2 aportan sus constructores de copia. La segunda añade color.

**Recorrido.** Se crean dos copias del primer prototipo y se asignan 1024 al almacenamiento de la segunda. especificaciones() en OrdenadorSobremesa solo imprime el procesador. La copia de OrdenadorSobremesa2 sí muestra RAM, almacenamiento, placa y color.

Cómo colaboran los tipos

![MainOrdenador → OrdenadorSobremesa/OrdenadorSobremesa2: llama a clonar(); OrdenadorSobremesa/OrdenadorSobremesa2 → Ordenador: implementan; OrdenadorSobremesa/OrdenadorSobremesa2 → OrdenadorSobremesa/OrdenadorSobremesa2: cada tipo usa su constructor de copia](image.png)

Código completo del ejercicio

MainOrdenador.java

package prototype;

 

//Clase Client que utiliza el Prototype

public class MainOrdenador {

 // Guía. Distinguir lo que se guarda de lo que se imprime al depurar una copia.

 public static void main(String\[\] args) {

   // Crear un prototipo de ordenador de sobremesa

   OrdenadorSobremesa ordenadorSobremesaPrototipo = new OrdenadorSobremesa("Intel i5", 8, 512,"Gigabyte 360fx");

   OrdenadorSobremesa2 ordenadorSobremesaPrototipo2=new OrdenadorSobremesa2("Intel i5", 8, 512,"Gigabyte 360fx","verde");

 

   // Clonar el ordenador de sobremesa prototipo para crear un nuevo ordenador

   OrdenadorSobremesa nuevoOrdenador1 = ordenadorSobremesaPrototipo.clonar();

   //

   System.out.println("Primer ordenador clonado:");

   nuevoOrdenador1.especificaciones();

 

   // Clonar el ordenador de sobremesa prototipo para crear otro ordenador nuevo

   OrdenadorSobremesa nuevoOrdenador2 = ordenadorSobremesaPrototipo.clonar();

   System.out.println("\\nSegundo ordenador clonado:");

   nuevoOrdenador2.especificaciones();

 

   // Modificar las especificaciones del segundo ordenador clonado

   nuevoOrdenador2.almacenamiento = 1024;

   System.out.println("\\nSegundo ordenador clonado modificado:");

   nuevoOrdenador2.especificaciones();

   //ordenador clonado y con atributo color

 

   OrdenadorSobremesa2 nuevoOrdenador3 = ordenadorSobremesaPrototipo2.clonar();

   System.out.println("\\nSegundo ordenador clonado:");

   nuevoOrdenador3.especificaciones();

 

 

 }

}

Ordenador.java

package prototype;

 

//Interfaz Prototype

// Guía. Contrato que comparten los tipos que implementan Ordenador.

interface Ordenador extends Cloneable {

 

   Ordenador clonar(); //metodo clonar

   void especificaciones(); // metodo especificaciones

 

}

OrdenadorSobremesa.java

package prototype;

 

//Implementación concreta de Prototype para un ordenador de sobremesa

// Guía. Relación con Ordenador. En el diagrama, «implementan».

class OrdenadorSobremesa implements Ordenador {

private String procesador;

private int ram;

int almacenamiento;

private String placa;

 

public OrdenadorSobremesa(String procesador, int ram, int almacenamiento, String placa) {

   this.procesador = procesador;

   this.ram = ram;

   this.almacenamiento = almacenamiento;

   this.placa=placa;

}

 

// Constructor de copia para clonar el ordenador de sobremesa

public OrdenadorSobremesa(OrdenadorSobremesa otroOrdenador) {

   this.procesador = otroOrdenador.procesador;

   this.ram = otroOrdenador.ram;

   this.almacenamiento = otroOrdenador.almacenamiento;

   this.placa=otroOrdenador.placa;

}

 

@Override

public OrdenadorSobremesa clonar() {

   return new OrdenadorSobremesa(this);

}

 

@Override

public void especificaciones() {

   System.out.println("Especificaciones del ordenador de sobremesa:");

   System.out.println("Procesador: " + procesador);

 

}

}

OrdenadorSobremesa2.java

package prototype;

 

//Implementación concreta de Prototype para un ordenador de sobremesa

// Guía. Relación con Ordenador. En el diagrama, «implementan».

class OrdenadorSobremesa2 implements Ordenador {

private String procesador;

private int ram;

int almacenamiento;

private String placa;

private String color;

 

public OrdenadorSobremesa2(String procesador, int ram, int almacenamiento, String placa, String color) {

   this.procesador = procesador;

   this.ram = ram;

   this.almacenamiento = almacenamiento;

   this.placa=placa;

   this.color=color;

}

 

// Constructor de copia para clonar el ordenador de sobremesa

public OrdenadorSobremesa2(OrdenadorSobremesa2 otroOrdenador) {

   this.procesador = otroOrdenador.procesador;

   this.ram = otroOrdenador.ram;

   this.almacenamiento = otroOrdenador.almacenamiento;

   this.placa=otroOrdenador.placa;

   this.color=otroOrdenador.color;

}

 

 

@Override

public OrdenadorSobremesa2 clonar() {

   return new OrdenadorSobremesa2(this);

}

 

@Override

public void especificaciones() {

   System.out.println("Especificaciones del ordenador de sobremesa:");

   System.out.println("Procesador: " + procesador);

   System.out.println("RAM: " + ram + "GB");

   System.out.println("Almacenamiento: " + almacenamiento + "GB");

   System.out.println("Placa; "+placa);

   System.out.println("Color:" +color);

}

}

**Fragmento del original.** MainOrdenador.java

`nuevoOrdenador2.almacenamiento = 1024;`

**Salida comprobada.** Consola de la clase de entrada.

`Primer ordenador clonado:`

`Especificaciones del ordenador de sobremesa:`

`Procesador: Intel i5`

` `

`Segundo ordenador clonado:`

`Especificaciones del ordenador de sobremesa:`

`Procesador: Intel i5`

` `

`Segundo ordenador clonado modificado:`

`Especificaciones del ordenador de sobremesa:`

`Procesador: Intel i5`

` `

`Segundo ordenador clonado:`

`Especificaciones del ordenador de sobremesa:`

`Procesador: Intel i5`

`RAM: 8GB`

`Almacenamiento: 512GB`

`Placa; Gigabyte 360fx`

`Color:verde`

### Identidad y copia superficial

**Paquete y clase de entrada.** prototype1.MainPersona

**Objetivo.** Explicar qué copia super.clone() cuando un campo mantiene una referencia.

**Enunciado reconstruido.** Copia una persona y cambia el nombre de la copia sin alterar el nombre original.

**Clases y responsabilidades.** Persona implementa Cloneable y usa super.clone(). MainPersona convierte el resultado a Persona.

**Recorrido.** Se imprimen ambos nombres antes y después de cambiar el de la copia. El nombre es String y reasignarlo en un objeto no cambia el campo del otro. Con un atributo mutable referenciado, super.clone() compartiría ese atributo.

Cómo colaboran los tipos

![MainPersona → Persona: clona y cambia el nombre; Persona → Cloneable: implementa; Persona → Persona: copia con super.clone()](image.png)

Código completo del ejercicio

MainPersona.java

package prototype1;

 

 

public class MainPersona {

   // Guía. Explicar qué copia super.clone() cuando un campo mantiene una referencia.

   public static void main(String\[\] args) throws CloneNotSupportedException {

   // Creamos una persona original

   Persona personaOriginal = new Persona("Juan");

 

   // Clonamos la persona original

   Persona personaClonada = (Persona) personaOriginal.clone();

 

   // Mostramos los nombres

   System.out.println("Persona original: " + personaOriginal.getNombre());

   System.out.println("Persona clonada: " + personaClonada.getNombre());

 

   // Modificamos el nombre de la persona clonada

   personaClonada.setNombre("Pedro");

 

   // Mostramos los nombres nuevamente para confirmar que la modificación no afecta a la original

   System.out.println("Persona original después de modificar el clon: " + personaOriginal.getNombre());

   System.out.println("Persona clonada después de modificarla: " + personaClonada.getNombre());

   }

}

Persona.java

package prototype1;

 

//Clase Persona

// Guía. Relación con Cloneable. En el diagrama, «implementa».

class Persona implements Cloneable {

 private String nombre;

 

 public Persona(String nombre) {

   this.nombre = nombre;

 }

 

 public void setNombre(String nombre) {

   this.nombre = nombre;

 }

 

 public String getNombre() {

   return nombre;

 }

 // Sobrescribir el método clone() que da la interfaz cloneable

 @Override

 public Object clone() throws CloneNotSupportedException {

   return super.clone();

 }

}

**Fragmento del original.** MainPersona.java

`Persona personaClonada = (Persona) personaOriginal.clone();`

**Salida comprobada.** Consola de la clase de entrada.

`Persona original: Juan`

`Persona clonada: Juan`

`Persona original después de modificar el clon: Juan`

`Persona clonada después de modificarla: Pedro`

### Copias de un coche

**Paquete y clase de entrada.** protoypoalumno.App

**Objetivo.** Rastrear la identidad de la referencia utilizada en cada llamada.

**Enunciado reconstruido.** Crea un Ford de 1993 con cinco puertas y revisa qué referencias se usan para mostrar sus copias.

**Clases y responsabilidades.** Vehiculo define clonar(); Coche concentra los datos y la copia. App es la entrada.

**Recorrido.** El código crea tres copias. Tras crear nuevoCoche3, vuelve a imprimir nuevoCoche2. Las tres impresiones coinciden, pero la última no corresponde a la tercera referencia.

Cómo colaboran los tipos

![App → Coche: clona el prototipo; Coche → Vehiculo: implementa; Coche → Coche: constructor de copia](image.png)

Código completo del ejercicio

App.java

package protoypoalumno;

 

public class App {

 

   // Guía. Rastrear la identidad de la referencia utilizada en cada llamada.

   public static void main(String\[\] args) {

 

   Coche cochePrototipo = new Coche("Ford", 1993, 5);

 

   Coche nuevoCoche = cochePrototipo.clonar();

   nuevoCoche.especificaciones();

 

   Coche nuevoCoche2 = cochePrototipo.clonar();

   nuevoCoche2.especificaciones();

 

   Coche nuevoCoche3 = cochePrototipo.clonar();

   nuevoCoche2.especificaciones();

 

 

   }

 

}

Coche.java

package protoypoalumno;

 

// Guía. Relación con Vehiculo. En el diagrama, «implementa».

public class Coche implements Vehiculo{

 

   private String marca;

   private int anio;

   private int puertas;

 

   public Coche(String marca, int anio, int puertas) {

   this.marca = marca;

   this.anio = anio;

   this.puertas = puertas;

   }

 

   public Coche(Coche otroCoche) {

   this.marca = otroCoche.marca;

   this.anio = otroCoche.anio;

   this.puertas = otroCoche.puertas;

   }

 

 

 

   @Override

   public Coche clonar() {

   return new Coche(this);

   }

 

   @Override

   public void especificaciones() {

 

   System.out.println("Especificaciones del coche: ");

   System.out.println("Marca: " + marca);

   System.out.println("Año: " + anio);

   System.out.println("Puertas: " + puertas);

   }

 

}

Vehiculo.java

package protoypoalumno;

 

// Guía. Contrato que comparten los tipos que implementan Vehiculo.

public interface Vehiculo extends Cloneable{

 

   Vehiculo clonar();

   void especificaciones();

}

**Fragmento del original.** App.java

`Coche nuevoCoche3 = cochePrototipo.clonar();`

**Salida comprobada.** Consola de la clase de entrada.

`Especificaciones del coche: `

`Marca: Ford`

`Año: 1993`

`Puertas: 5`

`Especificaciones del coche: `

`Marca: Ford`

`Año: 1993`

`Puertas: 5`

`Especificaciones del coche: `

`Marca: Ford`

`Año: 1993`

`Puertas: 5`

# Creando un pool de conexiones

package prototype;

Usamos implements cloneable, que nos permite clonar

  package prototype;

public class ConfiguracionBD implements Cloneable {

   private String host;

   private int puerto;

   private String usuario;

   private String password;

   public ConfiguracionBD(String host, int puerto,

   String usuario, String password) {

   this.host = host;

   this.puerto = puerto;

   this.usuario = usuario;

   this.password = password;

   }

//hemos añadido set para poder modificar los objetos clonados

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

//sobreescribimos el constructor al clonar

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

   System.out.println(

   "Host: " + host +

   ", Puerto: " + puerto +

   ", Usuario: " + usuario +

   ", Password: " + password

   );

   }

}

//creamos los objetos, añadimos la configuración que se va a clonar,  pero con set, podemos ir modificando la clonacion

package prototype;

public class MainPrototype {

   public static void main(String\[\] args) {

   ConfiguracionBD servidorPrincipal =

   new ConfiguracionBD(

   "mysql-principal",

   3306,

   "admin",

   "1234");

   ConfiguracionBD replica1 = servidorPrincipal.clone();

   ConfiguracionBD replica2 = servidorPrincipal.clone();

   replica1.setHost("mysql-replica-1");

   replica2.setHost("mysql-replica-2");

   System.out.println("SERVIDOR PRINCIPAL");

   servidorPrincipal.mostrarConfiguracion();

   System.out.println();

   System.out.println("REPLICA 1");

   replica1.setPuerto(467);

   replica1.mostrarConfiguracion();

   System.out.println();

   System.out.println("REPLICA 2");

   replica2.setPuerto(345);

   replica2.mostrarConfiguracion();

   }

}

# <a id="familia6"></a>Estructurales

## <a id="patron6"></a>Adapter

**Situación.** Un programa pide el área de cualquier Forma y una clase existente calcula el área con otro nombre de método.

**Uso.** El adaptador expone la interfaz esperada y traduce la llamada a la clase disponible.

**Colaboración en el proyecto.** Forma es el contrato, Circulo es el adaptado y CirculoAdapter implementa obtenerArea() delegando en obtenerAreaCirculo(). Cuadrado ya implementa Forma directamente.

### Dos situaciones profesionales

- Una aplicación de comercio adapta el resultado de un transportista a su interfaz de seguimiento.
- Un sistema de climatización adapta mediciones en Fahrenheit a un contrato de lectura en Celsius.

**El patrón Adapter se utiliza cuando tienes una clase que funciona correctamente, pero su interfaz no es compatible con lo que espera tu aplicación.**

**Error frecuente y diseño más sencillo.** Mezclar el valor almacenado con otro que recibe el método crea dos fuentes para el mismo dato. Si controlas ambas clases, una interfaz común directa puede bastar.

### Un círculo compatible con Forma

**Paquete y clase de entrada.** AdapterBásico.Main

**Objetivo.** Predecir qué métodos son visibles según el tipo declarado.

**Enunciado reconstruido.** Obtén el área de un círculo a través de Forma y explica cuándo se puede llamar a mensaje().

**Clases y responsabilidades.** Forma exige obtenerArea(); Circulo calcula mediante obtenerAreaCirculo(); CirculoAdapter traduce la llamada. Cuadrado ya cumple Forma y su uso está comentado.

**Recorrido.** Se envuelve el mismo círculo de radio 3 con dos adaptadores. Ambas referencias acceden a obtenerArea(). La referencia declarada CirculoAdapter puede invocar también mensaje(), como indican los comentarios.

Cómo colaboran los tipos

![Main → CirculoAdapter: envuelve un Circulo; CirculoAdapter → Forma: implementa; CirculoAdapter → Circulo: delega el cálculo de área; Cuadrado → Forma: implementa directamente](image.png)

Código completo del ejercicio

Main.java

package AdapterBásico;

 

public class Main {

   // Guía. Predecir qué métodos son visibles según el tipo declarado.

   public static void main(String\[\] args) {

   // Cuadrado cuadrado = new Cuadrado(5);

   // System.out.println("Área del cuadrado: " + cuadrado.obtenerArea());

 

   Circulo circulo = new Circulo(3);

   //Forma circo = new CirculoAdapter(circulo);

   Forma circuloAdaptado=new CirculoAdapter(circulo);

   CirculoAdapter circuloAdaptado2=new CirculoAdapter(circulo);

 

   //si intento acceder a mensaje que es un metodo de circulo Adapter no puedo

   //porque solo puedo acceder a los metodos que son implementados de la interfaz forma

   System.out.println("Área del círculo invocando a circuloadapatao: " + circuloAdaptado.obtenerArea());

 

 

   //en este caso si puedo hacerlo

   System.out.println("Área del círculo invocando a circuloadaptado2:  " + circuloAdaptado2.obtenerArea());

   System.out.println("informe: " + circuloAdaptado2.mensaje());

   //si intento acceder a los metodos de circuloadapter no puedo salvo a

   }

}

Circulo.java

package AdapterBásico;

 

class Circulo {

   private double radio;

 

   public Circulo(double radio) {

   this.radio = radio;

   }

 

   public double obtenerAreaCirculo() {

   return Math.PI \* radio \* radio;

   }

}

CirculoAdapter.java

package AdapterBásico;

 

// Guía. Relación con Forma. En el diagrama, «implementa».

class CirculoAdapter implements Forma {

   private Circulo circulo;

 

   public CirculoAdapter(Circulo circulo) {

   this.circulo = circulo;

   }

 

   @Override

   public double obtenerArea() {

   return circulo.obtenerAreaCirculo();

   }

   public String mensaje() {

   return "Hola";

 

   }

}

Cuadrado.java

package AdapterBásico;

 

// Guía. Relación con Forma. En el diagrama, «implementa directamente».

class Cuadrado implements Forma {

   private double lado;

 

   public Cuadrado(double lado) {

   this.lado = lado;

   }

 

   @Override

   public double obtenerArea() {

   return lado \* lado;

   }

}

Forma.java

package AdapterBásico;

 

// Guía. Contrato que comparten los tipos que implementan Forma.

interface Forma {

   double obtenerArea();

 

}

**Fragmento del original.** Main.java

`Forma circuloAdaptado=new CirculoAdapter(circulo);`

**Salida comprobada.** Consola de la clase de entrada.

`Área del círculo invocando a circuloadapatao: 28.274333882308138`

`Área del círculo invocando a circuloadaptado2:  28.274333882308138`

`informe: Hola`

### De Celsius a Fahrenheit

**Paquete y clase de entrada.** adapter.Main

**Objetivo.** Separar adaptación, almacenamiento de datos y conversión numérica.

**Enunciado reconstruido.** Convierte 25 °C a Fahrenheit e identifica quién proporciona el valor y quién hace el cálculo.

**Clases y responsabilidades.** TemperatureConverter es el contrato, CelsiusTemperature almacena el dato, TemperatureAdapter coordina y CelsiusToFahrenheitConverter aplica la fórmula.

**Recorrido.** El main crea el dato y lo entrega al adaptador. Al convertir, el adaptador lee el valor del objeto almacenado y construye el conversor. Su argumento formal resulta redundante en esta implementación.

Cómo colaboran los tipos

![Main → TemperatureAdapter: pide la conversión; TemperatureAdapter → TemperatureConverter: implementa; TemperatureAdapter → CelsiusTemperature: lee el valor; TemperatureAdapter → CelsiusToFahrenheitConverter: delega la fórmula; CelsiusToFahrenheitConverter → TemperatureConverter: implementa](image.png)

Código completo del ejercicio

Main.java

package adapter;

 

//Paso 5: En el método main, utiliza el adaptador para convertir la temperatura de Celsius a Fahrenheit

public class Main {

 // Guía. Separar adaptación, almacenamiento de datos y conversión numérica.

 public static void main(String\[\] args) {

   // Crear una temperatura en Celsius

   double temp=25;

   CelsiusTemperature celsiusTemp = new CelsiusTemperature(temp);

 

   // Crear un adaptador y pasar la temperatura en Celsius

   TemperatureAdapter adapter = new TemperatureAdapter(celsiusTemp);

 

   // Utilizar el adaptador para convertir la temperatura a Fahrenheit

   double fahrenheitTemp = adapter.convertCelsiusToFahrenheit(celsiusTemp.getValue());

 

   // Imprimir el resultado

   System.out.println("la temperatura en grados es: "+temp);

   System.out.println("La temperatura en Fahrenheit: " + fahrenheitTemp);

 }

}

CelsiusTemperature.java

package adapter;

 

//Paso 3: Crea la clase CelsiusTemperature para representar una temperatura en grados Celsius

class CelsiusTemperature {

 private double value;

 

 public CelsiusTemperature(double value) {

   this.value = value;

 }

 

 public double getValue() {

   return value;

 }

}

CelsiusToFahrenheitConverter.java

package adapter;

 

//Paso 2: Implementa la clase CelsiusToFahrenheitConverter que implementa la interfaz TemperatureConverter

// Guía. Relación con TemperatureConverter. En el diagrama, «implementa».

class CelsiusToFahrenheitConverter implements TemperatureConverter {

 @Override

 public double convertCelsiusToFahrenheit(double celsius) {

   return (celsius \* 9 / 5) + 32;

 }

}

TemperatureAdapter.java

package adapter;

 

//Paso 4: Implementa el adaptador TemperatureAdapter para adaptar CelsiusTemperature a TemperatureConverter

// Guía. Relación con TemperatureConverter. En el diagrama, «implementa».

class TemperatureAdapter implements TemperatureConverter {

 private CelsiusTemperature celsiusTemperature;

 

 public TemperatureAdapter(CelsiusTemperature celsiusTemperature) {

   this.celsiusTemperature = celsiusTemperature;

 }

 

 @Override

 public double convertCelsiusToFahrenheit(double celsius) {

   return new CelsiusToFahrenheitConverter().convertCelsiusToFahrenheit(celsiusTemperature.getValue());

 }

}

TemperatureConverter.java

package adapter;

 

//Paso 1: Define la interfaz TemperatureConverter

// Guía. Contrato que comparten los tipos que implementan TemperatureConverter.

interface TemperatureConverter {

 double convertCelsiusToFahrenheit(double celsius);

}

**Fragmento del original.** Main.java

`double fahrenheitTemp = adapter.convertCelsiusToFahrenheit(celsiusTemp.getValue());`

**Salida comprobada.** Consola de la clase de entrada.

`la temperatura en grados es: 25.0`

`La temperatura en Fahrenheit: 77.0`

### De kilómetros a millas

**Paquete y clase de entrada.** adapter2.Main

**Objetivo.** Detectar un parámetro redundante mediante el recorrido del dato.

**Enunciado reconstruido.** Convierte 10 kilómetros a millas con la interfaz de distancia.

**Clases y responsabilidades.** Kilometros almacena el valor, DistanciaAdapter implementa DistanciaConverter y KmAMillasConverter multiplica por 0.621371.

**Recorrido.** El main construye el dato y llama al adaptador. Este vuelve a leer los kilómetros almacenados, igual que en adapter. Los comentarios heredados que mencionan temperatura se refieren aquí a distancia.

Cómo colaboran los tipos

![Main → DistanciaAdapter: pide la conversión; DistanciaAdapter → DistanciaConverter: implementa; DistanciaAdapter → Kilometros: lee el valor; DistanciaAdapter → KmAMillasConverter: delega la fórmula; KmAMillasConverter → DistanciaConverter: implementa](image.png)

Código completo del ejercicio

Main.java

package adapter2;

 

//Paso 5: En el método main, utiliza el adaptador para convertir la temperatura de Celsius a Fahrenheit

public class Main {

 // Guía. Detectar un parámetro redundante mediante el recorrido del dato.

 public static void main(String\[\] args) {

   // Crear una temperatura en kilometros

   double kilometros=10;

   Kilometros kilometrosTemp = new Kilometros(kilometros);

 

   // Crear un adaptador y pasar los kilometros a millas

   DistanciaAdapter adapter = new DistanciaAdapter(kilometrosTemp);

 

   // Utilizar el adaptador para convertir kilometros a millas, aqui realiza la conversion

   double millasTemp = adapter.convertKilometrosAMillas(kilometrosTemp.getValue());

 

   // Imprimir el resultado

   System.out.println("la distancia en kilometros es: "+kilometros);

   System.out.println("La distancia en Millas: " + millasTemp);

 }

}

DistanciaAdapter.java

package adapter2;

 

//Paso 4: Implementa el adaptador TemperatureAdapter para adaptar CelsiusTemperature a TemperatureConverter

// Guía. Relación con DistanciaConverter. En el diagrama, «implementa».

class DistanciaAdapter implements DistanciaConverter {

 private Kilometros kilometros;

 

 public DistanciaAdapter(Kilometros kilometros) {

   this.kilometros = kilometros;

 }

 

 @Override

 public double convertKilometrosAMillas(double kilometrosValue) {

   return new KmAMillasConverter().convertKilometrosAMillas(kilometros.getValue());

 }

}

DistanciaConverter.java

package adapter2;

 

//Paso 1: Define la interfaz TemperatureConverter

// Guía. Contrato que comparten los tipos que implementan DistanciaConverter.

interface DistanciaConverter {

 double convertKilometrosAMillas(double kilometros);

}

Kilometros.java

package adapter2;

 

//Paso 3: Crea la clase Kilometros para representar los kilometros

class Kilometros {

 private double value;

 

 public Kilometros(double value) {

   this.value = value;

 }

 

 public double getValue() {

   return value;

 }

}

KmAMillasConverter.java

package adapter2;

 

//Paso 2: Implementa la clase KmAMillasConverter que implementa la interfaz DistanciaConverter

// Guía. Relación con DistanciaConverter. En el diagrama, «implementa».

class KmAMillasConverter implements DistanciaConverter {

 @Override

 public double convertKilometrosAMillas(double kilometros) {

   return (kilometros \* 0.621371);

 }

}

**Fragmento del original.** Main.java

`double millasTemp = adapter.convertKilometrosAMillas(kilometrosTemp.getValue());`

**Salida comprobada.** Consola de la clase de entrada.

`la distancia en kilometros es: 10.0`

`La distancia en Millas: 6.21371`

Imaginemos que tenemos una api con un método en concreto, que no podemos cambiar, y queremos usar nuestro propio método.

# Ejemplo: pasarela de pagos

**. Interfaz que espera la aplicación**

**MetodoPago.java**

package adapter;

 

/\*

\* Todos los métodos de pago deberán tener

\* un método pagar().

\*/

public interface MetodoPago {

 

void pagar(double cantidad);

 

}

**2. Método de pago normal**

**PagoContado.java**

package adapter;

 

/\*

\* Pago al contado.

\* Implementa directamente la interfaz.

\*/

public class PagoContado implements MetodoPago {

 

@Override

public void pagar(double cantidad) {

 

System.out.println(

"Pago al contado de " + cantidad + " €");

 

}

 

}

**3. Clase externa (no podemos modificarla)**

**BizumAPI.java**

package adapter;

 

/\*

\* Simula una librería externa.

\*

\* Observa que NO tiene el método pagar().

\* Utiliza enviarDinero().

\*/

public class BizumAPI {

 

public void enviarDinero(double importe) {

 

System.out.println(

"Bizum enviado: " + importe + " €");

 

}

 

}

**4. Adapter**

**BizumAdapter.java**

package adapter;

 

/\*

\* Adaptador que convierte la interfaz de

\* Bizum a la interfaz que espera la aplicación.

\*/

public class BizumAdapter implements MetodoPago {

 

private BizumAPI bizum;

 

public BizumAdapter(BizumAPI bizum) {

 

this.bizum = bizum;

 

}

 

@Override

public void pagar(double cantidad) {

 

// Traducción

bizum.enviarDinero(cantidad);

 

}

 

}

**5. Programa principal**

**Main.java**

package adapter;

 

public class Main {

 

public static void main(String\[\] args) {

 

System.out.println("=== PAGO AL CONTADO ===");

 

MetodoPago contado = new PagoContado();

 

contado.pagar(50);

 

System.out.println();

 

System.out.println("=== PAGO CON BIZUM ===");

 

/\*

\* La aplicación espera un MetodoPago.

\* Como Bizum no implementa esa interfaz,

\* utilizamos un Adapter.

\*/

MetodoPago bizum =

new BizumAdapter(new BizumAPI());

 

bizum.pagar(75);

 

}

 

}

 

**Salida**

\=== PAGO AL CONTADO ===

Pago al contado de 50.0 €

 

\=== PAGO CON BIZUM ===

Bizum enviado: 75.0 €

**Esquema para el manual**

MetodoPago

▲

│

\-----------------

│ │

PagoContado BizumAdapter

│

▼

BizumAPI

**¿Cuándo usar Adapter?**

Cuando una clase ya existe y funciona correctamente, pero su interfaz no es compatible con la que utiliza nuestra aplicación.

**Ventajas**

- Reutiliza código existente.
- No es necesario modificar librerías externas.
- Permite integrar servicios de terceros fácilmente.
- Reduce el acoplamiento entre nuestra aplicación y las APIs externas.

**Ejemplos reales**

- Integrar Bizum, PayPal o Stripe en una tienda online.
- Conectar distintas APIs de mensajería (WhatsApp, Telegram, Discord).
- Adaptar diferentes bases de datos.
- Integrar empresas de transporte (SEUR, MRW, Correos).

Añade una sección sobre las desventajasAdapta el texto a un formato más académicoIncluye un ejemplo con PayPal

## <a id="patron7"></a>

## Composite

**Situación.** Un explorador debe mostrar archivos y carpetas que pueden contener otras carpetas.

**Uso.** Una hoja y un contenedor comparten una operación. El contenedor llama a esa operación sobre sus hijos y permite recorrer el árbol.

**Colaboración en el proyecto.** Archivo y Directorio implementan Componente. Directorio.mostrar() imprime su nombre y visita cada Componente de su lista.

### Dos situaciones profesionales

- Un editor de interfaces muestra botones y paneles que contienen otros controles.
- Un presupuesto de obra calcula el total de partidas y capítulos anidados mediante una misma operación.

**Error frecuente y diseño más sencillo.** Añadir un contenedor como descendiente de sí mismo crea un ciclo. Una lista plana es suficiente cuando hay un solo nivel.

### Archivos dentro de un directorio

**Paquete y clase de entrada.** Composite.Main

**Objetivo.** Reconocer la llamada recursiva potencial que permite anidar componentes.

**Enunciado reconstruido.** Construye un directorio, agrega dos archivos y muestra el contenido mediante una operación común.

**Clases y responsabilidades.** Componente declara mostrar(); Archivo aporta la hoja y Directorio contiene componentes.

**Recorrido.** El main añade ambos Archivo al Directorio. Al mostrar, el directorio imprime su nombre y delega en cada hijo. El diseño permite anidar directorios aunque el main usa un único nivel.

Cómo colaboran los tipos

![Main → Directorio: agrega archivos y ordena mostrar; Directorio → Componente: implementa y contiene hijos; Directorio → Archivo: delega mostrar(); Archivo → Componente: implementa](image.png)

Código completo del ejercicio

Main.java

package Composite;

 

public class Main {

   // Guía. Reconocer la llamada recursiva potencial que permite anidar componentes.

   public static void main(String\[\] args) {

   Archivo archivo1 = new Archivo("archivo1.txt");

   Archivo archivo2 = new Archivo("archivo2.txt");

 

   Directorio directorio = new Directorio("mi\_directorio");

   directorio.agregar(archivo1);

   directorio.agregar(archivo2);

 

   directorio.mostrar();

   }

}

Archivo.java

package Composite;

 

// Guía. Relación con Componente. En el diagrama, «implementa».

public class Archivo implements Componente {

   private String nombre;

 

   public Archivo(String nombre) {

   this.nombre = nombre;

   }

 

   @Override

   public void mostrar() { //sobreescribimos el metodo mostrar

   System.out.println("Archivo: " + nombre);

   }

}

Componente.java

package Composite;

 

// Guía. Contrato que comparten los tipos que implementan Componente.

public interface Componente {

   void mostrar(); //metodo

}

Directorio.java

package Composite;

 

 

 

import java.util.ArrayList;

import java.util.List;

 

// Guía. Relación con Componente. En el diagrama, «implementa y contiene hijos».

public class Directorio implements Componente {

 

   private String nombre;

   private ArrayList\<Componente\> componentes = new ArrayList\<\>();

 

   public Directorio(String nombre) {

   this.nombre = nombre;

   }

 

   public void agregar(Componente componente) {

   componentes.add(componente);

   }

 

   @Override

   public void mostrar() { //sobreescribimos mostrar

   System.out.println("Directorio: " + nombre);

   for (Componente componente : componentes) {

   componente.mostrar();

   }

   }

}

**Fragmento del original.** Main.java

`directorio.mostrar();`

**Salida comprobada.** Consola de la clase de entrada.

`Directorio: mi_directorio`

`Archivo: archivo1.txt`

`Archivo: archivo2.txt`

## <a id="patron8"></a>

# EJEMPLO REAL

**Ejercicio: Creación de packs de productos mediante el patrón Composite**

Una tienda de informática vende productos individuales, como ratones, teclados y monitores. Cada producto tiene un nombre y un precio.

La empresa quiere ofrecer también **packs de productos**, por ejemplo un "Pack Oficina" compuesto por un ratón, un teclado y un monitor.

Además, en el futuro podrían existir packs más complejos formados por otros packs y productos individuales.

Se pide desarrollar una aplicación utilizando el patrón de diseño **Composite** que permita tratar de la misma forma un producto individual y un pack de productos.

La aplicación deberá:

1. Definir una interfaz común para todos los elementos que puedan venderse.
2. Crear una clase para representar productos individuales.
3. Crear una clase para representar packs de productos.
4. Permitir añadir productos o packs dentro de un pack.
5. Mostrar los elementos que contiene un pack.
6. Calcular automáticamente el precio total de un pack sumando los precios de todos sus elementos.

**Ejemplo de ejecución esperado**

Pack: Pack Oficina

 

Ratón -\> 20.0 €

Teclado -\> 30.0 €

Monitor -\> 150.0 €

 

Precio total: 200.0 €

Que problema tendríamos si usamos poo tradicional

**Problema 1**

Un pack solo puede contener artículos.

Pack Oficina

├─ Ratón

├─ Teclado

└─ Monitor

Pero no podrías hacer:

Pack Informática

│

├─ Pack Oficina

└─ Impresora

porque el pack solo admite:

ArrayList\<Articulo\>

**Problema 2**

Tendrías que tratar los objetos de forma diferente:

Articulo articulo;

PackProductos pack;

Y preguntar continuamente:

¿Es un artículo?

¿Es un pack?

Ejemplo sin poo

**1. SIN COMPOSITE**

**¿Qué problema tiene?**

Un pack solo puede contener artículos.

Pack Oficina

├─ Ratón

├─ Teclado

└─ Monitor

Pero no podríamos crear:

Pack Informática

│

├─ Pack Oficina

└─ Impresora

porque el pack almacena únicamente objetos de tipo Articulo.

**Articulo.java**

package sincomposite;

 

/\*

 \* Representa un producto individual.

 \*/

public class Articulo {

 

   private String nombre;

   private double precio;

 

   public Articulo(String nombre, double precio) {

 

   this.nombre = nombre;

   this.precio = precio;

 

   }

 

   public double getPrecio() {

   return precio;

   }

 

   public String getNombre() {

   return nombre;

   }

 

}

**PackProductos.java**

package sincomposite;

 

import java.util.ArrayList;

 

/\*

 \* Un pack solo puede contener artículos.

 \*/

public class PackProductos {

 

   private String nombre;

 

   private ArrayList\<Articulo\> articulos =

   new ArrayList\<\>();

 

   public PackProductos(String nombre) {

 

   this.nombre = nombre;

 

   }

 

   public void agregarArticulo(Articulo articulo) {

 

   articulos.add(articulo);

 

   }

 

   public double calcularPrecio() {

 

   double total = 0;

 

   for (Articulo articulo : articulos) {

 

   total += articulo.getPrecio();

 

   }

 

   return total;

   }

 

   public void mostrar() {

 

   System.out.println("Pack: " + nombre);

 

   for (Articulo articulo : articulos) {

 

   System.out.println(

   articulo.getNombre()

   \+ " -\> "

   \+ articulo.getPrecio()

   \+ " €");

 

   }

 

   System.out.println(

   "Total: "

   \+ calcularPrecio()

   \+ " €");

   }

 

}

**Main.java**

package sincomposite;

 

public class Main {

 

   public static void main(String\[\] args) {

 

   Articulo raton =

   new Articulo("Ratón", 20);

 

   Articulo teclado =

   new Articulo("Teclado", 30);

 

   Articulo monitor =

   new Articulo("Monitor", 150);

 

   PackProductos pack =

   new PackProductos("Pack Oficina");

 

   pack.agregarArticulo(raton);

   pack.agregarArticulo(teclado);

   pack.agregarArticulo(monitor);

 

   pack.mostrar();

   }

 

}

**Problema detectado**

Si intentas hacer:

PackProductos packGamer =

   new PackProductos("Pack Gamer");

 

packGamer.agregarArticulo(packOficina);

obtienes error.

¿Por qué?

Porque:

agregarArticulo()

solo acepta:

Articulo

**2. CON COMPOSITE**

Ahora vamos a tratar:

Artículo

y

Pack

como si fueran el mismo tipo.

**Producto.java**

package composite;

 

/\*

 \* Componente común.

 \*

 \* Tanto los artículos como los packs

 \* deberán implementar esta interfaz.

 \*/

public interface Producto {

 

   double obtenerPrecio();

 

   void mostrar();

 

}

**Articulo.java**

package composite;

 

/\*

 \* Producto individual (Leaf).

 \*/

public class Articulo implements Producto {

 

   private String nombre;

   private double precio;

 

   public Articulo(String nombre,

   double precio) {

 

   this.nombre = nombre;

   this.precio = precio;

 

   }

 

   @Override

   public double obtenerPrecio() {

 

   return precio;

 

   }

 

   @Override

   public void mostrar() {

 

   System.out.println(

   nombre + " -\> "

   \+ precio + " €");

 

   }

 

}

**PackProductos.java**

package composite;

 

import java.util.ArrayList;

 

/\*

 \* Composite.

 \*

 \* Puede contener cualquier Producto:

 \* artículos o incluso otros packs.

 \*/

public class PackProductos

   implements Producto {

 

   private String nombre;

 

   private ArrayList\<Producto\> productos =

   new ArrayList\<\>();

 

   public PackProductos(String nombre) {

 

   this.nombre = nombre;

 

   }

 

   public void agregar(Producto producto) {

 

   productos.add(producto);

 

   }

 

   @Override

   public double obtenerPrecio() {

 

   double total = 0;

 

   for (Producto producto : productos) {

 

   total += producto.obtenerPrecio();

 

   }

 

   return total;

   }

 

   @Override

   public void mostrar() {

 

   System.out.println("Pack: " + nombre);

 

   for (Producto producto : productos) {

 

   producto.mostrar();

 

   }

 

   System.out.println(

   "Total: "

   \+ obtenerPrecio()

   \+ " €");

   }

 

}

**Main.java**

package composite;

 

public class Main {

 

   public static void main(String\[\] args) {

 

   Articulo raton =

   new Articulo("Ratón", 20);

 

   Articulo teclado =

   new Articulo("Teclado", 30);

 

   Articulo monitor =

   new Articulo("Monitor", 150);

 

   Articulo webcam =

   new Articulo("Webcam", 50);

 

   PackProductos packOficina =

   new PackProductos("Pack Oficina");

 

   packOficina.agregar(raton);

   packOficina.agregar(teclado);

   packOficina.agregar(monitor);

 

   PackProductos packStreaming =

   new PackProductos("Pack Streaming");

 

   packStreaming.agregar(webcam);

 

   PackProductos packInformatica =

   new PackProductos(

   "Pack Informática");

 

   packInformatica.agregar(packOficina);

   packInformatica.agregar(packStreaming);

 

   packInformatica.mostrar();

 

   }

 

}

**¿Qué hemos ganado?**

Ahora podemos crear:

Pack Informática

│

├─ Pack Oficina

│   ├─ Ratón

│   ├─ Teclado

│   └─ Monitor

│

└─ Pack Streaming

   └─ Webcam

Porque:

PackProductos

es un:

Producto

y

Articulo

también es un:

Producto

## Decorator

**Situación.** Un mensaje puede llevar resumen, encabezado y pie en combinaciones distintas.

**Uso.** Cada decorador implementa la misma interfaz que el objeto que envuelve. Delega la operación y modifica su resultado.

**Colaboración en el proyecto.** MensajeBasico aporta el contenido. MensajeConResumen y MensajeConEncabezado anteponen texto y MensajeConPieDePagina lo añade al final.

### Dos situaciones profesionales

- Un sistema de exportación encadena cifrado y compresión según el formato elegido.
- Un sistema de avisos incorpora una nota de confidencialidad o una firma a mensajes de distintos orígenes.

**Error frecuente y diseño más sencillo.** Cambiar el orden de los envoltorios puede cambiar el resultado. Si solo existe una ampliación fija y breve, puede bastar integrarla en la operación original.

![](image.png)

Delegación en decorator.Main. El recorrido empieza en el envoltorio exterior.

### Encabezado y pie de página

**Paquete y clase de entrada.** decorator0.Main

**Objetivo.** Reconstruir la salida siguiendo la concatenación de cada envoltorio.

**Enunciado reconstruido.** Compón un mensaje a partir de un cuerpo y dos envoltorios y comprueba qué texto acaba en cada línea.

**Clases y responsabilidades.** MensajeBasico da el texto base. MensajeConPiePagina y MensajeConEncabezado implementan Mensaje y envuelven otro Mensaje.

**Recorrido.** El envoltorio exterior añade el encabezado. La ejecución comprobada deja «texto.» en el centro y el literal «\*\*\*\*Pie de pagina\*\*\*\*\*» abajo. Para entenderlo, sigue la concatenación de MensajeConPiePagina y sus argumentos. El método antepone el campo piePagina al contenido envuelto.

Cómo colaboran los tipos

![Main → MensajeConEncabezado: obtiene contenido; MensajeConEncabezado → MensajeConPiePagina: envuelve; MensajeConPiePagina → MensajeBasico: envuelve; MensajeConEncabezado/MensajeConPiePagina/MensajeBasico → Mensaje: implementan](image.png)

Código completo del ejercicio

Main.java

package decorator0;

 

public class Main {

   // Guía. Reconstruir la salida siguiendo la concatenación de cada envoltorio.

   public static void main(String\[\] args) {

 

   Mensaje mensaje = new MensajeBasico("\*\*\*\*Pie de pagina\*\*\*\*\*");

   // Decorar el mensaje con un encabezado y un pie de página

   Mensaje mensajeDecorado = new MensajeConEncabezado(

   new MensajeConPiePagina(mensaje,"texto."),"\*\*\*\*encabezado\*\*\*\*\*");

   System.out.println(mensajeDecorado.obtenerContenido());

   }

 

}

Mensaje.java

package decorator0;

 

// Guía. Contrato que comparten los tipos que implementan Mensaje.

interface Mensaje {

   String obtenerContenido();

}

MensajeBasico.java

package decorator0;

 

// Guía. Relación con Mensaje. En el diagrama, «implementan».

class MensajeBasico implements Mensaje {

   private String contenido;

 

   public MensajeBasico(String contenido) {

   this.contenido = contenido;

   }

   @Override

   public String obtenerContenido() {

   return contenido;

   }

}

MensajeConEncabezado.java

package decorator0;

 

// Guía. Relación con MensajeConPiePagina. En el diagrama, «envuelve».

class MensajeConEncabezado implements Mensaje {

   private Mensaje mensaje;

   private String encabezado;

 

   public MensajeConEncabezado(Mensaje mensaje, String encabezado) {

   this.mensaje = mensaje;

   this.encabezado = encabezado;

   }

   @Override

   public String obtenerContenido() {

   return encabezado + "\\n" + mensaje.obtenerContenido();

   }

}

MensajeConPiePagina.java

package decorator0;

 

// Guía. Relación con MensajeBasico. En el diagrama, «envuelve».

public class MensajeConPiePagina implements Mensaje{

   private Mensaje mensaje;

   private String piePagina;

 

   public MensajeConPiePagina(Mensaje mensaje, String piePagina) {

   this.mensaje = mensaje;

   this.piePagina = piePagina;

   }

   @Override

   public String obtenerContenido() {

   // TODO Auto-generated method stub

   return piePagina + "\\n" + mensaje.obtenerContenido();

   }

 

}

**Fragmento del original.** Main.java

`new MensajeConPiePagina(mensaje,"texto."),"****encabezado*****");`

**Salida comprobada.** Consola de la clase de entrada.

`****encabezado*****`

`texto.`

`****Pie de pagina*****`

### Resumen, encabezado y pie combinados

**Paquete y clase de entrada.** decorator.Main

**Objetivo.** Distinguir el orden de delegación del orden final de presentación.

**Enunciado reconstruido.** Rodea un saludo con tres ampliaciones y predice el orden de las cuatro líneas.

**Clases y responsabilidades.** MensajeBasico es el componente; MensajeConResumen, MensajeConEncabezado y MensajeConPieDePagina son los tres envoltorios.

**Recorrido.** obtenerContenido() entra por el resumen, atraviesa el encabezado y el pie y llega al texto base. Al devolver los resultados se añaden el pie al final y los otros dos al principio.

Cómo colaboran los tipos

![Main → MensajeConResumen: obtiene contenido; MensajeConResumen → MensajeConEncabezado: envuelve; MensajeConEncabezado → MensajeConPieDePagina: envuelve; MensajeConPieDePagina → MensajeBasico: envuelve; MensajeConResumen/MensajeConEncabezado/MensajeConPieDePagina/MensajeBasico → Mensaje: implementan](image.png)

Código completo del ejercicio

Main.java

package decorator;

 

public class Main {

   // Guía. Distinguir el orden de delegación del orden final de presentación.

   public static void main(String\[\] args) {

   Mensaje mensaje = new MensajeBasico("¡Hola, mundo!");

 

   // Decorar el mensaje con un encabezado y un pie de página

   Mensaje mensajeDecorado = new MensajeConResumen(

   new MensajeConEncabezado(

   new MensajeConPieDePagina(mensaje,

   "Saludos desde mi programa."),

   "Mensaje importante:"

   ),

   "Resumen del mensaje:"

   );

 

   System.out.println(mensajeDecorado.obtenerContenido());

   }

 

 

}

Mensaje.java

package decorator;

 

// Guía. Contrato que comparten los tipos que implementan Mensaje.

interface Mensaje {

   String obtenerContenido();

}

MensajeBasico.java

package decorator;

 

// Guía. Relación con Mensaje. En el diagrama, «implementan».

class MensajeBasico implements Mensaje {

   private String contenido;

 

   public MensajeBasico(String contenido) {

   this.contenido = contenido;

   }

 

   @Override

   public String obtenerContenido() {

   return contenido;

   }

}

MensajeConEncabezado.java

package decorator;

 

// Guía. Relación con MensajeConPieDePagina. En el diagrama, «envuelve».

class MensajeConEncabezado implements Mensaje {

   private Mensaje mensaje;

   private String encabezado;

 

   public MensajeConEncabezado(Mensaje mensaje, String encabezado) {

   this.mensaje = mensaje;

   this.encabezado = encabezado;

   }

 

   @Override

   public String obtenerContenido() {

   return encabezado + "\\n" + mensaje.obtenerContenido();

   }

}

MensajeConPieDePagina.java

package decorator;

 

// Guía. Relación con MensajeBasico. En el diagrama, «envuelve».

class MensajeConPieDePagina implements Mensaje {

   private Mensaje mensaje;

   private String pieDePagina;

 

   public MensajeConPieDePagina(Mensaje mensaje, String pieDePagina) {

   this.mensaje = mensaje;

   this.pieDePagina = pieDePagina;

   }

 

   @Override

   public String obtenerContenido() {

   return mensaje.obtenerContenido() + "\\n" + pieDePagina;

   }

}

MensajeConResumen.java

package decorator;

 

// Guía. Relación con MensajeConEncabezado. En el diagrama, «envuelve».

class MensajeConResumen implements Mensaje {

   private Mensaje mensaje;

   private String resumen;

 

   public MensajeConResumen(Mensaje mensaje, String resumen) {

   this.mensaje = mensaje;

   this.resumen = resumen;

   }

 

 

   @Override

   public String obtenerContenido() {

   // TODO Auto-generated method stub

   return resumen + "\\n" + mensaje.obtenerContenido();

   }

}

**Fragmento del original.** Main.java

`System.out.println(mensajeDecorado.obtenerContenido());`

**Salida comprobada.** Consola de la clase de entrada.

`Resumen del mensaje:`

`Mensaje importante:`

`¡Hola, mundo!`

`Saludos desde mi programa.`

### Extras de una compra

**Paquete y clase de entrada.** decorator2.Main

**Objetivo.** Extender el resultado conservando el contrato original.

**Enunciado reconstruido.** Añade un anuncio de extras a la confirmación de una compra de coche.

**Clases y responsabilidades.** Compra es el contrato común. CompraBasica contiene la confirmación y CompraConExtras la envuelve.

**Recorrido.** El main construye la CompraBasica, la envuelve con CompraConExtras y pide el contenido. El aviso aparece antes del agradecimiento. El ejemplo cambia texto y no calcula un precio adicional.

Cómo colaboran los tipos

![Main → CompraConExtras: obtiene contenido; CompraConExtras → CompraBasica: envuelve; CompraConExtras/CompraBasica → Compra: implementan](image.png)

Código completo del ejercicio

Main.java

package decorator2;

 

public class Main {

   // Guía. Extender el resultado conservando el contrato original.

   public static void main(String\[\] args) {

   Compra compra = new CompraBasica("Gracias por la compra de su coche");

 

   // Decorar el mensaje con un encabezado y un pie de página

   Compra mensajeDecorado =

   new CompraConExtras(compra,

   "¡¡¡¡Su coche tiene varios extras!!!");

 

   System.out.println(mensajeDecorado.obtenerContenido());

   }

 

 

}

Compra.java

package decorator2;

 

// Guía. Contrato que comparten los tipos que implementan Compra.

interface Compra {

   String obtenerContenido();

}

CompraBasica.java

package decorator2;

 

// Guía. Relación con Compra. En el diagrama, «implementan».

class CompraBasica implements Compra {

   private String contenido;

 

   public CompraBasica(String contenido) {

   this.contenido = contenido;

   }

 

   @Override

   public String obtenerContenido() {

   return contenido;

   }

}

CompraConExtras.java

package decorator2;

 

// Guía. Relación con CompraBasica. En el diagrama, «envuelve».

class CompraConExtras implements Compra {

   private Compra compra;

   private String encabezado;

 

   public CompraConExtras(Compra compra, String encabezado) {

   this.compra = compra;

   this.encabezado = encabezado;

   }

 

   @Override

   public String obtenerContenido() {

   return encabezado + "\\n" + compra.obtenerContenido();

   }

}

**Fragmento del original.** Main.java

`new CompraConExtras(compra,`

**Salida comprobada.** Consola de la clase de entrada.

`¡¡¡¡Su coche tiene varios extras!!!`

`Gracias por la compra de su coche`

## <a id="patron9"></a>Facade

**Situación.** Arrancar un coche exige coordinar combustible, motor y climatización.

**Uso.** Una fachada ofrece operaciones de alto nivel y concentra la coordinación de un subsistema.

**Colaboración en el proyecto.** FacadeAuto recibe la petición de arranque y llama en orden a BombaCombustible, Motor y AireAcondicionado. El cliente invoca encenderAuto() o apagarAuto().

### Cuando vamos a trabajar con varios procesos que queremos centralizar, de manera que no tengamos que llamar a los subprocesos por separado.

### Dos situaciones profesionales

- Una aplicación de vídeo expone una operación de exportación que coordina audio, imagen y escritura.
- Un sistema de matrículas ofrece una operación de confirmación que coordina expediente, justificante y registro.

**Error frecuente y diseño más sencillo.** La fachada se vuelve difícil de mantener si concentra reglas ajenas al subsistema. Una llamada directa basta cuando solo hay un servicio con una operación.

### Operaciones de tres cuentas

**Paquete y clase de entrada.** Facade.Main

**Objetivo.** Encontrar la clase que centraliza el acceso a varios subsistemas.

**Enunciado reconstruido.** Ejecuta depósitos, retiradas y operaciones de inversión desde una sola clase.

**Clases y responsabilidades.** AccountFacade ofrece operaciones diseñadas para el cliente y delega en SavingsAccount, CheckingAccount e InvestmentAccount.

**Recorrido.** Se deposita y retira en ahorro, se repite en cuenta corriente y luego se compra y vende inversión. La ejecución muestra mensajes de simulación.

Cómo colaboran los tipos

![Main → AccountFacade: solicita operaciones; AccountFacade → SavingsAccount/CheckingAccount/InvestmentAccount: delega según el tipo de operación](image.png)

Código completo del ejercicio

Main.java

package Facade;

 

public class Main {

   // Guía. Encontrar la clase que centraliza el acceso a varios subsistemas.

   public static void main(String\[\] args) {

   AccountFacade accountFacade = new AccountFacade();

 

   accountFacade.depositToSavings(1000);

   accountFacade.withdrawFromSavings(200);

 

   accountFacade.depositToChecking(500);

   accountFacade.withdrawFromChecking(100);

 

   accountFacade.buyInvestment(300);

   accountFacade.sellInvestment(150);

   }

}

AccountFacade.java

package Facade;

 

 

// Guía. Relación con SavingsAccount / CheckingAccount / InvestmentAccount. En el diagrama,

// «delega según el tipo de operación».

public class AccountFacade {

   private SavingsAccount savingsAccount;

   private CheckingAccount checkingAccount;

   private InvestmentAccount investmentAccount;

 

   public AccountFacade() {

   savingsAccount = new SavingsAccount();

   checkingAccount = new CheckingAccount();

   investmentAccount = new InvestmentAccount();

   }

 

   public void depositToSavings(double amount) {

   savingsAccount.deposit(amount);

   }

 

   public void withdrawFromSavings(double amount) {

   savingsAccount.withdraw(amount);

   }

 

   public void depositToChecking(double amount) {

   checkingAccount.deposit(amount);

   }

 

   public void withdrawFromChecking(double amount) {

   checkingAccount.withdraw(amount);

   }

 

   public void buyInvestment(double amount) {

   investmentAccount.buy(amount);

   }

 

   public void sellInvestment(double amount) {

   investmentAccount.sell(amount);

   }

}

CheckingAccount.java

package Facade;

 

 

public class CheckingAccount {

   public void deposit(double amount) {

   System.out.println("Deposited " + amount + " to Checking Account");

   }

 

   public void withdraw(double amount) {

   System.out.println("Withdrew " + amount + " from Checking Account");

   }

}

InvestmentAccount.java

package Facade;

 

 

public class InvestmentAccount {

   public void buy(double amount) {

   System.out.println("Bought investment worth " + amount);

   }

 

   public void sell(double amount) {

   System.out.println("Sold investment worth " + amount);

   }

}

SavingsAccount.java

package Facade;

 

 

public class SavingsAccount {

   public void deposit(double amount) {

   System.out.println("Deposited " + amount + " to Savings Account");

   }

 

   public void withdraw(double amount) {

   System.out.println("Withdrew " + amount + " from Savings Account");

   }

}

**Fragmento del original.** Main.java

`accountFacade.buyInvestment(300);`

**Salida comprobada.** Consola de la clase de entrada.

`Deposited 1000.0 to Savings Account`

`Withdrew 200.0 from Savings Account`

`Deposited 500.0 to Checking Account`

`Withdrew 100.0 from Checking Account`

`Bought investment worth 300.0`

`Sold investment worth 150.0`

### Arranque y parada de un coche

**Paquete y clase de entrada.** facadebasico.Main

**Objetivo.** Identificar qué orden depende de la fachada y cuál del cliente.

**Enunciado reconstruido.** Coordina el combustible, el motor y la climatización desde dos operaciones de alto nivel.

**Clases y responsabilidades.** FacadeAuto maneja BombaCombustible, Motor y AireAcondicionado.

**Recorrido.** El main invoca encenderAuto() y apagarAuto(). La fachada arranca primero el combustible, luego el motor y al final el aire. Al apagar, detiene el aire antes del motor.

Cómo colaboran los tipos

![Main → FacadeAuto: enciende y apaga; FacadeAuto → BombaCombustible/Motor/AireAcondicionado: coordina los subsistemas](image.png)

Código completo del ejercicio

Main.java

package facadebasico;

public class Main {

   // Guía. Identificar qué orden depende de la fachada y cuál del cliente.

   public static void main(String\[\] args) {

   FacadeAuto auto = new FacadeAuto();

   auto.encenderAuto();

   auto.apagarAuto();

   }

}

AireAcondicionado.java

package facadebasico;

 

public class AireAcondicionado {

   public void encender() {

   System.out.println("Aire acondicionado encendido.");

   }

 

   public void apagar() {

   System.out.println("Aire acondicionado apagado.");

   }

}

BombaCombustible.java

package facadebasico;

 

public class BombaCombustible {

   public void bombear() {

   System.out.println("Combustible bombeado.");

   }

}

FacadeAuto.java

package facadebasico;

 

// Guía. Relación con BombaCombustible / Motor / AireAcondicionado. En el diagrama,

// «coordina los subsistemas».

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

   System.out.println("Auto encendido.");

   }

 

   public void apagarAuto() {

   aireAcondicionado.apagar();

   motor.apagar();

   System.out.println("Auto apagado.");

   }

}

Motor.java

package facadebasico;

 

public class Motor {

   public void encender() {

   System.out.println("Motor encendido.");

   }

 

   public void apagar() {

   System.out.println("Motor apagado.");

   }

}

**Fragmento del original.** Main.java

`auto.encenderAuto();`

**Salida comprobada.** Consola de la clase de entrada.

`Combustible bombeado.`

`Motor encendido.`

`Aire acondicionado encendido.`

`Auto encendido.`

`Aire acondicionado apagado.`

`Motor apagado.`

`Auto apagado.`

### Arranque y parada de un portátil

**Paquete y clase de entrada.** facadebasicoPortatil.Main

**Objetivo.** Comparar las secuencias de encendido y apagado en una interfaz reducida.

**Enunciado reconstruido.** Simula el encendido y apagado con una fachada que orqueste tres subsistemas.

**Clases y responsabilidades.** FacadePortatil coordina Portatil, Ventilador e IniciarWindows.

**Recorrido.** Primero aparecen portátil, ventilador y Windows. La parada imprime ventilador, portátil y finalmente Windows. Ese orden pertenece al ejemplo de consola y no modela un protocolo real de apagado.

Cómo colaboran los tipos

![Main → FacadePortatil: enciende y apaga; FacadePortatil → Portatil/Ventilador/IniciarWindows: coordina los subsistemas](image.png)

Código completo del ejercicio

Main.java

package facadebasicoPortatil;

public class Main {

   // Guía. Comparar las secuencias de encendido y apagado en una interfaz reducida.

   public static void main(String\[\] args) {

   FacadePortatil portatil = new FacadePortatil();

   portatil.encenderPortatil();

   System.out.println("\*\*\*\*\*\*\*\*\*\*\*\*\*\*\*\*\*\*");

   portatil.apagarPortatil();

   }

}

FacadePortatil.java

package facadebasicoPortatil;

 

// Guía. Relación con Portatil / Ventilador / IniciarWindows. En el diagrama, «coordina los

// subsistemas».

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

IniciarWindows.java

package facadebasicoPortatil;

 

public class IniciarWindows {

   public void iniciar() {

   System.out.println("Windows iniciado.");

   }

 

   public void cerrar() {

   // TODO Auto-generated method stub

   System.out.println("Windows cerrado.");

   }

}

Portatil.java

package facadebasicoPortatil;

 

public class Portatil {

   public void encender() {

   System.out.println("Portatil encendido.");

   }

 

   public void apagar() {

   System.out.println("Portatil apagado.");

   }

}

Ventilador.java

package facadebasicoPortatil;

 

public class Ventilador {

   public void encender() {

   System.out.println("Ventilador encendido.");

   }

 

   public void apagar() {

   System.out.println("ventilador apagado.");

   }

}

**Fragmento del original.** Main.java

`portatil.apagarPortatil();`

**Salida comprobada.** Consola de la clase de entrada.

`Portatil encendido.`

`Ventilador encendido.`

`Windows iniciado.`

`******************`

`ventilador apagado.`

`Portatil apagado.`

`Windows cerrado.`

**Ejemplo Real**

Estos 

**Patrón Facade: Simplificación de subsistemas complejos**

**Problema**

En muchas aplicaciones empresariales una única operación puede requerir la ejecución de varios procesos internos.

Por ejemplo, al realizar una compra en una tienda online es necesario:

- Comprobar el stock.
- Procesar el pago.
- Generar la factura.
- Gestionar el envío.

Si el cliente tuviera que invocar cada subsistema manualmente, el código se volvería complejo y difícil de mantener.

**Solución sin Facade**

**Descripción**

El cliente interactúa directamente con todos los subsistemas.

**Diagrama simplificado**

Cliente

   \|

   +--\> Stock

   \|

   +--\> Pago

   \|

   +--\> Facturación

   \|

   +--\> Envío

**Código**

**Main.java**

public class Main {

 

   public static void main(String\[\] args) {

 

   Stock stock = new Stock();

   Pago pago = new Pago();

   Facturacion factura = new Facturacion();

   Envio envio = new Envio();

 

   stock.comprobarProducto();

   pago.realizarPago();

   factura.generarFactura();

   envio.generarEnvio();

   }

}

**Stock.java**

public class Stock {

 

   public void comprobarProducto() {

 

   System.out.println(

   "Stock comprobado");

   }

}

**Pago.java**

public class Pago {

 

   public void realizarPago() {

 

   System.out.println(

   "Pago realizado");

   }

}

**Facturacion.java**

public class Facturacion {

 

   public void generarFactura() {

 

   System.out.println(

   "Factura generada");

   }

}

**Envio.java**

public class Envio {

 

   public void generarEnvio() {

 

   System.out.println(

   "Envío preparado");

   }

}

**Inconvenientes**

El cliente necesita conocer todos los subsistemas:

Stock

Pago

Facturacion

Envio

Si mañana añadimos nuevos procesos:

Auditoría

Notificaciones

Control de fraude

tendremos que modificar el código cliente.

**Solución con Facade**

**Descripción**

Creamos una clase que actúa como punto único de acceso al sistema.

El cliente sólo interactúa con la fachada.

**Diagrama**

Cliente

   \|

   v

CompraFacade

   \|

   +--\> Stock

   \|

   +--\> Pago

   \|

   +--\> Facturación

   \|

   +--\> Envío

**Código**

**CompraFacade.java**

public class CompraFacade {

 

   private Stock stock =

   new Stock();

 

   private Pago pago =

   new Pago();

 

   private Facturacion factura =

   new Facturacion();

 

   private Envio envio =

   new Envio();

 

   public void realizarCompra() {

 

   stock.comprobarProducto();

 

   pago.realizarPago();

 

   factura.generarFactura();

 

   envio.generarEnvio();

   }

}

**Main.java**

public class Main {

 

   public static void main(String\[\] args) {

 

   CompraFacade compra =

   new CompraFacade();

 

   compra.realizarCompra();

   }

}

**Salida**

Stock comprobado

 

Pago realizado

 

Factura generada

 

Envío preparado

**Caso real**

**Tienda online**

Cuando un usuario pulsa:

Realizar compra

internamente se ejecutan múltiples procesos:

Validar producto

 

Comprobar stock

 

Procesar pago

 

Generar factura

 

Preparar envío

 

Enviar confirmación

Sin embargo, para el cliente todo se reduce a:

compraFacade.realizarCompra();

**Ventajas del patrón Facade**

**Simplifica el uso del sistema**

En lugar de:

stock.comprobar();

 

pago.realizar();

 

factura.generar();

 

envio.preparar();

utilizamos:

compraFacade.realizarCompra();

**Reduce el acoplamiento**

El cliente no conoce los detalles internos.

Sólo interactúa con:

CompraFacade

**Facilita el mantenimiento**

Si añadimos:

Auditoría

Logs

Notificaciones

podemos hacerlo dentro de la fachada sin modificar al cliente.

**Oculta complejidad**

El usuario no necesita saber qué procesos se ejecutan internamente.

**Relación con otros patrones**

**Diferencia con Proxy**

**Facade**

Simplifica varios subsistemas

Ejemplo:

compraFacade.realizarCompra();

**Proxy**

Controla el acceso a un objeto

Ejemplo:

documentoProxy.abrir();

**Diferencia con Command**

**Facade**

Agrupa varias operaciones complejas detrás de una única llamada.

**Command**

Encapsula una acción dentro de una clase independiente.

GuardarPedidoCommand

GenerarFacturaCommand

**Analogía sencilla**

Imagina la recepción de un hotel.

El cliente quiere:

Reservar habitación

La recepción se encarga de:

- Consultar disponibilidad.
- Registrar los datos.
- Generar la reserva.
- Activar la tarjeta de acceso.

El cliente sólo realiza una acción:

Reservar habitación

La recepción actúa como una **Facade** que simplifica todos los procesos internos.

**Conclusión**

El patrón **Facade** proporciona una interfaz sencilla para acceder a un conjunto de subsistemas complejos.

Resulta especialmente útil cuando:

- Existen muchos procesos relacionados.
- Queremos simplificar el uso de una aplicación.
- Buscamos reducir el acoplamiento entre componentes.
- Deseamos ocultar la complejidad interna del sistema.

**Idea clave:**

Facade actúa como una puerta de entrada única que centraliza varios procesos complejos en una única operación sencilla para el cliente.

   

## <a id="patron10"></a>Proxy

**Situación.** Abrir todos los documentos al arrancar puede volver lenta una aplicación que suele consultar uno solo.

**Uso.** El proxy presenta el mismo contrato que el objeto real y controla cuándo se crea o cuándo se accede a él.

**Colaboración en el proyecto.** ProxyDocumento y DocumentoReal implementan Documento. En la primera llamada a mostrar(), el proxy construye el objeto real y lo conserva para las siguientes.

### Dos situaciones profesionales

- Un gestor documental difiere la lectura de un informe hasta abrir su previsualización.
- Un cliente de inventario representa un servicio remoto mediante un objeto que controla el acceso antes de delegar.

Básicamente el proxy se coloca delante del objeto, si cumple una serie de condiciones deja pasar, lo más parecido a un portero de un pub, que deja entrar según cumpla una serie de condiciones, que problema soluciona. En definitiva para crear el objeto pasa por el proxy. 

**Casos reales**

- Cualquier sistema que necesita comprobación previa, comprobación de credenciales
- Comprobación de existencia de un documento, antes de mostrarlo.

**Error frecuente y diseño más sencillo.** Crear el objeto real en el constructor del proxy elimina la carga diferida. Si el recurso es pequeño y siempre se usa, la creación directa simplifica el diseño.

### Un documento que se carga al abrirlo

**Paquete y clase de entrada.** proxy.Main

**Objetivo.** Distinguir construcción diferida de reutilización del objeto real.

**Enunciado reconstruido.** Solicita dos veces la vista del mismo documento y verifica cuántas veces aparece la carga.

**Clases y responsabilidades.** Documento es el contrato, ProxyDocumento controla la instanciación y DocumentoReal simula la carga y la presentación.

**Recorrido.** El main crea el proxy. En la primera llamada, el proxy construye DocumentoReal y muestra. En la segunda reutiliza la referencia. cargarDesdeDisco() imprime un mensaje y no lee un PDF.

Cómo colaboran los tipos

![Main → ProxyDocumento: llama dos veces a mostrar(); ProxyDocumento → DocumentoReal: lo crea la primera vez y delega; ProxyDocumento/DocumentoReal → Documento: implementan](image.png)

Código completo del ejercicio

Main.java

package proxy;

public class Main {

   // Guía. Distinguir construcción diferida de reutilización del objeto real.

   public static void main(String\[\] args) {

   Documento documento = new ProxyDocumento("documento.pdf");

 

   // El documento se carga y muestra en el primer acceso

   documento.mostrar();

 

   // El documento se muestra sin cargar nuevamente en el segundo acceso

   documento.mostrar();

   }

}

Documento.java

package proxy;

 

// Guía. Contrato que comparten los tipos que implementan Documento.

public interface Documento {

   void mostrar();

}

DocumentoReal.java

package proxy;

 

// Guía. Relación con Documento. En el diagrama, «implementan».

public class DocumentoReal implements Documento {

   private String nombre;

 

   public DocumentoReal(String nombre) {

   this.nombre = nombre;

   cargarDesdeDisco(nombre);

   }

 

   private void cargarDesdeDisco(String nombre) {

   System.out.println("Cargando " + nombre);

   }

 

   @Override

   public void mostrar() {

   System.out.println("Mostrando " + nombre);

   }

}

ProxyDocumento.java

package proxy;

 

// Guía. Relación con DocumentoReal. En el diagrama, «lo crea la primera vez y delega».

public class ProxyDocumento implements Documento {

   private DocumentoReal documentoReal;

   private String nombre;

 

   public ProxyDocumento(String nombre) {

   this.nombre = nombre;

   }

 

   @Override

   public void mostrar() {

   if (documentoReal == null) {

   documentoReal = new DocumentoReal(nombre);

   }

   documentoReal.mostrar();

   }

}

**Fragmento del original.** Main.java

`documento.mostrar();`

**Salida comprobada.** Consola de la clase de entrada.

`Cargando documento.pdf`

`Mostrando documento.pdf`

`Mostrando documento.pdf`

## EJEMPLO REAL

Hay que tener en cuenta que los patrones en general van a dotar de mayor abstracción y en este caso vamos a separar la comprobación por un lado y el control de acceso, dotando a su vez de mayor seguridad en el código. La escalabilidad y legibilidad de las que suelen formar parte en las propiedades de los patrones de diseño, permiten que el código sea fácil de modificar, ampliar y leer, ya que los programadores serán capaces con ayuda o no de la IA, de identificar estos patrones y por tanto de poder realizar los cambios en el código.

**Patrón Proxy: Control de acceso mediante comprobación de credenciales**

**Problema**

Supongamos que tenemos una aplicación bancaria que permite consultar el saldo de una cuenta.

Antes de mostrar la información debemos comprobar que el usuario y la contraseña son correctos.

Veamos dos posibles soluciones.

**Solución sin Proxy**

**Descripción**

La propia clase encargada de mostrar el saldo también realiza la validación de credenciales.

Esto funciona, pero mezcla dos responsabilidades:

- Validar usuarios.
- Gestionar operaciones bancarias.

**Diagrama simplificado**

Cliente

   \|

   v

ServicioBancario

 

**Código**

**Main.java**

package proxy;

 

public class Main {

 

   public static void main(String\[\] args) {

 

   ServicioBancario servicio =

   new ServicioBancario();

 

   servicio.consultarSaldo(

   "admin",

   "1234"

   );

   }

}

**ServicioBancario.java**

package proxy;

 

public class ServicioBancario {

 

   public void consultarSaldo(

   String usuario,

   String password) {

 

   if (usuario.equals("admin")

   \&\& password.equals("1234")) {

 

   System.out.println(

   "Saldo: 1500 €");

 

   } else {

 

   System.out.println(

   "Credenciales incorrectas");

   }

   }

}

**Salida**

Saldo: 1500 €

o

Credenciales incorrectas

**Inconvenientes**

La clase tiene varias responsabilidades:

ServicioBancario

se encarga de:

- Validar credenciales.
- Gestionar la operación bancaria.

Si mañana añadimos:

- Registro de accesos.
- Control de permisos.
- Bloqueo de usuarios.
- Auditoría.

tendremos que modificar continuamente la misma clase.

**Solución con Proxy**

**Descripción**

Introducimos una clase intermedia.

Esta clase actuará como un vigilante o portero.

Antes de acceder al servicio bancario comprobará las credenciales.

**Analogía real**

Cliente

   \|

   v

 Portero

   \|

   v

 Discoteca

El cliente no accede directamente.

Primero pasa por el portero.

El portero decide:

- Puede entrar.
- No puede entrar.

**Aplicado al software**

Cliente

   \|

   v

Proxy

   \|

   v

Servicio Real

El Proxy controla el acceso al objeto real.

**Diagrama**

   Servicio

   ▲

   \|

   \----------------------

   \|                    \|

   \|                    \|

   \|                    \|

   \|                    \|

   v                    v

 

ProxyServicio      ServicioBancarioReal

 

   \|

   \|

   v

 

ServicioBancarioReal

**Código**

**Servicio.java**

package proxy;

 

public interface Servicio {

 

   void consultarSaldo(

   String usuario,

   String password);

}

**ServicioBancarioReal.java**

package proxy;

 

public class ServicioBancarioReal

   implements Servicio {

 

   @Override

   public void consultarSaldo(

   String usuario,

   String password) {

 

   System.out.println(

   "Saldo: 1500 €");

   }

}

**ProxyServicioBancario.java**

package proxy;

 

public class ProxyServicioBancario

   implements Servicio {

 

   private ServicioBancarioReal real =

   new ServicioBancarioReal();

 

   @Override

   public void consultarSaldo(

   String usuario,

   String password) {

 

   if (usuario.equals("admin")

   \&\& password.equals("1234")) {

 

   real.consultarSaldo(

   usuario,

   password);

 

   } else {

 

   System.out.println(

   "Acceso denegado");

   }

   }

}

**Main.java**

package proxy;

 

public class Main {

 

   public static void main(String\[\] args) {

 

   Servicio servicio =

   new ProxyServicioBancario();

 

   servicio.consultarSaldo(

   "admin",

   "1234");

   }

}

**Salida**

Saldo: 1500 €

o

Acceso denegado

**Ventajas del Proxy**

**Separación de responsabilidades**

El servicio real sólo hace una cosa:

ServicioBancarioReal

Gestionar operaciones bancarias.

El Proxy sólo hace una cosa:

ProxyServicioBancario

Controlar el acceso.

**Más mantenible**

Si mañana queremos añadir:

- Logs.
- Control de roles.
- Auditoría.
- Monitorización.
- Cache.

Lo añadimos en el Proxy sin tocar el servicio real.

**Mayor seguridad**

Todas las peticiones pasan obligatoriamente por:

ProxyServicioBancario

Por lo tanto:

Cliente

   \|

   v

Proxy

   \|

   v

Servicio Real

El acceso queda centralizado.

**Caso real**

Un banco online.

Usuario

   \|

   v

Proxy de Seguridad

   \|

   v

Cuenta Bancaria

El Proxy verifica:

- Usuario.
- Contraseña.
- Token OTP.
- Permisos.

Sólo entonces permite acceder a:

consultarSaldo();

 

realizarTransferencia();

 

descargarMovimientos();

**Resumen**

**Sin Proxy**

Cliente

   \|

   v

ServicioBancario

La clase valida y ejecuta la operación.

**Con Proxy**

Cliente

   \|

   v

ProxyServicioBancario

   \|

   v

ServicioBancarioReal

El Proxy se convierte en el "portero de discoteca" que controla quién puede entrar.

**El patrón Proxy proporciona un representante o intermediario de otro objeto para controlar el acceso al mismo.** Esta gestión puede incluir seguridad, validación, auditoría, cache o carga diferida de recursos.

# <a id="familia11"></a>

# De comportamiento

## <a id="patron11"></a>Command

**Situación.** El mismo botón de un mando debe ejecutar acciones diferentes según su configuración.

**Uso.** Cada petición se encapsula en un objeto ejecutable. El invocador puede usarla sin conocer el receptor ni los detalles de la acción.

Podríamos decir que para cada acción la encapsulamos, creando una clase independiente, hay que recordar que los patrones de diseño, permiten el trabajo en equipo, distribuir responsabilidades, escalabilidad, legibilidad, y dotar de mayor abstracción y seguridad.

**Colaboración en el proyecto.** RemoteControl llama a Command.execute(). LightOnCommand y LightOffCommand piden a Light que cambie su estado simulado.

### Dos situaciones profesionales

- Un editor de texto conserva operaciones de edición para poder deshacerlas.
- Una mesa de ayuda encola solicitudes de generación de informes para ejecutarlas más tarde.

**Error frecuente y diseño más sencillo.** El patrón no proporciona deshacer por sí solo. Hay que guardar los datos necesarios para revertir. Para un botón con una única acción fija, una llamada directa puede bastar.

### Dos acciones para el mismo botón

**Paquete y clase de entrada.** command.Main

**Objetivo.** Separar el botón, la petición concreta y el receptor de la operación.

**Enunciado reconstruido.** Programa un mando para encender una luz y reasígnalo para apagarla.

**Clases y responsabilidades.** Command declara execute(); LightOnCommand y LightOffCommand guardan Light; RemoteControl actúa como invocador.

**Recorrido.** El cliente enlaza cada comando con la misma luz. En cada pressButton(), el mando ejecuta el comando instalado y este llama a on() u off(). La salida observada difiere de los literales en los comentarios del main.

Cómo colaboran los tipos

![Main → RemoteControl: asigna y pulsa; RemoteControl → Command: llama a execute(); LightOnCommand/LightOffCommand → Command: implementan; LightOnCommand/LightOffCommand → Light: llaman a on() u off()](image.png)

Código completo del ejercicio

Main.java

package command;

 

//Client

public class Main {

 // Guía. Separar el botón, la petición concreta y el receptor de la operación.

 public static void main(String\[\] args) {

   //creamos objeto light

   Light light = new Light();

  // 2. Creamos comandos concretos 'LightOnCommand' y 'LightOffCommand'.

   // Estos comandos reciben el objeto 'Light' para poder interactuar con él.

   Command lightOn = new LightOnCommand(light);

   Command lightOff = new LightOffCommand(light);

  // 3. Creamos el objeto 'RemoteControl', que actúa como el invocador.

   // Este objeto no conoce los detalles de lo que hace cada comando,

   // solo se encarga de ejecutar el comando que se le asigna.

   RemoteControl remote = new RemoteControl();

  // 4. Asignamos el comando 'lightOn' al control remoto y presionamos el botón.

   // Esto ejecuta el método 'execute()' del comando 'LightOnCommand',

   // el cual enciende la luz llamando al método 'on()' del objeto 'Light'.

   remote.setCommand(lightOn);

   remote.pressButton(); // The light is on

 

   remote.setCommand(lightOff);

   remote.pressButton(); // The light is off

 }

}

Command.java

package command;

 

//Command interface

// Guía. Contrato que comparten los tipos que implementan Command.

public interface Command {

 void execute();

}

Light.java

package command;

 

//Receiver class

public class Light {

// metodos on off, me muestra el mensaje

 public void on() {

   System.out.println("The luz esta encendida");

 }

 

 public void off() {

   System.out.println("la luz esta apagada");

 }

}

LightOffCommand.java

package command;

 

//Concrete Command to turn off the light

// Guía. Relación con Command. En el diagrama, «implementan».

public class LightOffCommand implements Command {

//asociacion asi puedes usar metodo off y on

   private Light light;

 

   //constructor

 public LightOffCommand(Light light) {

   this.light = light;

 }

 

 //sobreescribes el metodo execute de command

 @Override

 public void execute() {

   light.off();

 }

}

LightOnCommand.java

package command;

 

// Guía. Relación con Command. En el diagrama, «implementan».

public class LightOnCommand implements Command {

   private Light light;

 

   public LightOnCommand(Light light) {

   this.light = light;

   }

 

   @Override

   public void execute() {

   light.on();

   }

}

RemoteControl.java

package command;

 

// Guía. Relación con Command. En el diagrama, «llama a execute()».

public class RemoteControl {

   //asociacion con command

   private Command command;

   //constructor implicito,

   public void setCommand(Command command) {

   this.command = command;

   }

 

   //nvocamos metodo execute

   public void pressButton() {

   command.execute();

   }

}

**Fragmento del original.** Main.java

`remote.pressButton(); // The light is on`

**Salida comprobada.** Consola de la clase de entrada.

`The luz esta encendida`

`la luz esta apagada`

## Ejemplo Real

**Patrón Command: Encapsulación de acciones**

**Problema**

En muchas aplicaciones existen numerosas acciones que pueden ejecutarse desde distintos lugares del sistema.

Por ejemplo, en una aplicación de gestión académica:

- Guardar alumno.
- Eliminar alumno.
- Exportar PDF.
- Enviar correo.
- Generar certificado.

Una solución habitual consiste en agrupar todas estas operaciones dentro de una única clase.

A medida que la aplicación crece, esta clase acumula cada vez más responsabilidades, dificultando su mantenimiento y evolución.

**Solución sin Command**

**Descripción**

Todas las acciones se encuentran centralizadas en una única clase.

**Diagrama simplificado**

Main

 \|

 v

SistemaAlumnos

 \|

 ├─ guardarAlumno()

 ├─ eliminarAlumno()

 ├─ exportarPDF()

 ├─ enviarCorreo()

 └─ generarCertificado()

**Código**

**SistemaAlumnos.java**

public class SistemaAlumnos {

 

   public void guardarAlumno() {

   System.out.println("Alumno guardado");

   }

 

   public void eliminarAlumno() {

   System.out.println("Alumno eliminado");

   }

 

   public void exportarPDF() {

   System.out.println("PDF exportado");

   }

}

**Main.java**

public class Main {

 

   public static void main(String\[\] args) {

 

   SistemaAlumnos sistema =

   new SistemaAlumnos();

 

   sistema.guardarAlumno();

   sistema.exportarPDF();

   }

}

**Ventajas**

- Fácil de entender.
- Adecuado para aplicaciones pequeñas.
- Menor número de clases.

**Inconvenientes**

A medida que aparecen nuevas funcionalidades:

Guardar alumno

Eliminar alumno

Exportar PDF

Enviar correo

Generar certificado

Emitir diploma

Crear matrícula

...

la clase principal crece continuamente.

Esto provoca:

- Más acoplamiento.
- Mayor dificultad de mantenimiento.
- Mayor riesgo de errores.
- Conflictos cuando varios desarrolladores modifican el mismo fichero.

**Solución con Command**

**Descripción**

Cada acción se encapsula dentro de una clase independiente.

Todas las acciones comparten una interfaz común.

**Idea principal**

Convertimos cada operación en un objeto.

En lugar de tener:

guardarAlumno();

tendremos:

new GuardarAlumnoCommand();

**Diagrama**

   Command

   ▲

   \|

   \-----------------------------

   \|                           \|

   \|                           \|

   v                           v

 

GuardarAlumnoCommand     ExportarPDFCommand

 

   \|                           \|

   \|                           \|

   -------------+--------------

   \|

   v

 

   Main

**Código**

**Command.java**

public interface Command {

 

   void ejecutar();

}

**GuardarAlumnoCommand.java**

public class GuardarAlumnoCommand

   implements Command {

 

   @Override

   public void ejecutar() {

 

   System.out.println(

   "Alumno guardado");

   }

}

**ExportarPDFCommand.java**

public class ExportarPDFCommand

   implements Command {

 

   @Override

   public void ejecutar() {

 

   System.out.println(

   "PDF exportado");

   }

}

**Main.java**

public class Main {

 

   public static void main(String\[\] args) {

 

   Command guardar =

   new GuardarAlumnoCommand();

 

   Command exportar =

   new ExportarPDFCommand();

 

   guardar.ejecutar();

   exportar.ejecutar();

   }

}

 

**Resultado**

Alumno guardado

PDF exportado

**Caso real**

**Aplicación de gestión académica**

Imaginemos el siguiente menú:

\[Guardar Alumno\]

\[Eliminar Alumno\]

\[Exportar PDF\]

\[Enviar Correo\]

\[Generar Certificado\]

Cada botón puede estar asociado a un comando independiente:

GuardarAlumnoCommand

EliminarAlumnoCommand

ExportarPDFCommand

EnviarCorreoCommand

GenerarCertificadoCommand

Cuando el usuario pulsa un botón:

comando.ejecutar();

El sistema ejecuta la acción correspondiente sin necesidad de conocer su implementación interna.

**Ventajas del patrón Command**

**Separación de responsabilidades**

Cada clase realiza una única tarea.

GuardarAlumnoCommand

solo guarda alumnos.

ExportarPDFCommand

solo exporta documentos.

**Trabajo en equipo**

Varios desarrolladores pueden trabajar simultáneamente:

- Desarrollador 1 → GuardarAlumnoCommand
- Desarrollador 2 → EnviarCorreoCommand
- Desarrollador 3 → ExportarPDFCommand

Reduciendo conflictos de integración.

**Escalabilidad**

Si surge una nueva funcionalidad:

GenerarDiplomaCommand

simplemente creamos una nueva clase.

No es necesario modificar las existentes.

**Mantenimiento**

Si aparece un error en una operación concreta:

EnviarCorreoCommand

sabemos exactamente dónde localizar el código.

**Reutilización**

Un mismo comando puede ejecutarse desde:

- Un botón.
- Un menú.
- Una API REST.
- Una tarea programada.
- Un proceso automático.

**Relación con otros patrones**

**Diferencia con Facade**

**Facade** agrupa varias operaciones.

facade.realizarMatricula();

Internamente puede llamar a:

guardarAlumno();

generarFactura();

enviarCorreo();

Su objetivo es simplificar el acceso a varios subsistemas.

**Diferencia con Command**

**Command** separa cada acción en una clase independiente.

GuardarAlumnoCommand

GenerarFacturaCommand

EnviarCorreoCommand

Su objetivo es encapsular acciones.

**Conclusión**

El patrón **Command** permite encapsular una acción dentro de un objeto independiente.

Resulta especialmente útil cuando:

- Existen muchas operaciones diferentes.
- Varios desarrolladores trabajan simultáneamente en el proyecto.
- Se desea mejorar la organización del código.
- Se busca facilitar la escalabilidad y el mantenimiento.
- Es necesario implementar funcionalidades como deshacer (Ctrl+Z), colas de tareas o automatizaciones.

**Idea clave:**

Cada acción importante del sistema se convierte en una clase independiente con una única responsabilidad. Esto reduce el acoplamiento, mejora la mantenibilidad y facilita la evolución de la aplicación.

## <a id="patron12"></a>Observer

### Observer sirve para que un objeto avise automáticamente a otros objetos cuando ocurre un evento o cambia su estado. Supongamos que llega un pedido y por tanto tienen que estar avisados el resto de los departamentos, pues eso es lo que hace avisar. Pero a efectos reales, se puede hacer para notificaciones en un ERP, en el caso anterior de un aviso, o un tienda online.

### Aviso por límite de crédito

**Paquete y clase de entrada.** observer2.Main

**Objetivo.** Distinguir el evento comunicado de la regla que decide si hay alerta.

**Enunciado reconstruido.** Registra un usuario con límite de 3000 y comunica un importe de 5000.

**Clases y responsabilidades.** Credito publica el importe; Observer declara extraer(); Usuario compara con su límite.

**Recorrido.** El main registra al usuario y modifica el importe mediante setimporteActual(). Usuario imprime solo cuando importe supera el límite. Las referencias a temperatura de algunos comentarios son heredadas.

Cómo colaboran los tipos

![Main → Credito: registra usuario y cambia importe; Credito → Observer: llama a extraer(); Usuario → Observer: implementa y comprueba el límite](image.png)

Código completo del ejercicio

Main.java

package observer2;

 

public class Main {

   // Guía. Distinguir el evento comunicado de la regla que decide si hay alerta.

   public static void main(String\[\] args) {

   // 

   Credito credito = new Credito();

 

   // Crear usuarios y agregarlos como observadores

   Usuario cenec = new Usuario(3000);  //ESTABLECEMOS EL UMBRAL

   credito.agregarObservador(cenec);

   // Simular cambios 

 

   credito.setimporteActual(5000);; //AÑADIMOS el importe del crédito

 

 

   }

}

Credito.java

package observer2;

 

import java.util.ArrayList;

import java.util.List;

 

// Guía. Relación con Observer. En el diagrama, «llama a extraer()».

class Credito {

   private List\<Observer\> observadores = new ArrayList\<\>();

   private double importeActual;

 

   public void agregarObservador(Observer observador) {

   observadores.add(observador);

   }

 

   public void eliminarObservador(Observer observador) {

   observadores.remove(observador);

   }

 

   public void setimporteActual(double importe) {

   this.importeActual = importe;

   notificarObservadores();

   }

 

   private void notificarObservadores() {

   for (Observer observador : observadores) {

   observador.extraer(importeActual);

   }

   }

}

Observer.java

package observer2;

 

// Guía. Contrato que comparten los tipos que implementan Observer.

interface Observer {

   void extraer(double importe);

}

Usuario.java

package observer2;

 

// Guía. Relación con Observer. En el diagrama, «implementa y comprueba el límite».

class Usuario implements Observer {

   private double limite;

 

   public Usuario(double limite) {

   this.limite = limite;

   }

 

   @Override

   public void extraer(double importe) {

   if (importe \> limite) {

   System.out.println("¡Alerta! Ha excedido el limite de crédito " + limite + " euros.");

   }

   }

}

**Fragmento del original.** Main.java

`credito.setimporteActual(5000);; //AÑADIMOS LA TEMPERATURA`

**Salida comprobada.** Consola de la clase de entrada.

`¡Alerta! Ha excedido el limite de crédito 3000.0 euros.`

**`Opción:`**

`Añadir otro usuario:`

`El resultado tiene que ser ejemplo:`

`notificar observadores******************`

`Su importe es de:5000.0 euros.`

`¡Alerta! Ha excedido el limite de crédito 3000.0 euros.`

`notificar observadores******************`

`Su importe es de:1000.0 euros.`

`¡Enhorabuena! No ha excedido el limite de crédito 4000.0 euros.`

### Aviso por temperatura

**Paquete y clase de entrada.** observer3.Main

**Objetivo.** Localizar dónde se aplica el límite y qué ocurre si se supera.

**Enunciado reconstruido.** Suscribe un usuario con un umbral de 30 grados y registra una lectura de 80.

**Clases y responsabilidades.** SensorTemperatura notifica a los Observer. Usuario decide si la lectura supera el umbral.

**Recorrido.** El cliente registra a Usuario e invoca setTemperatura(80). El sensor notifica la lectura. El observador genera el mensaje por superar estrictamente 30.

Cómo colaboran los tipos

![Main → SensorTemperatura: registra usuario y cambia lectura; SensorTemperatura → Observer: llama a actualizar(); Usuario → Observer: implementa y compara el umbral](image.png)

Código completo del ejercicio

Main.java

package observer3;

 

public class Main {

   // Guía. Localizar dónde se aplica el límite y qué ocurre si se supera.

   public static void main(String\[\] args) {

   // Crear el sensor de temperatura

   SensorTemperatura sensor = new SensorTemperatura();

 

   // Crear usuarios y agregarlos como observadores

   Usuario cenec = new Usuario(30);  //ESTABLECEMOS EL UMBRAL

   sensor.agregarObservador(cenec);

   // Simular cambios en la temperatura

 

   sensor.setTemperatura(80); //AÑADIMOS LA TEMPERATURA

 

 

   }

}

Observer.java

package observer3;

 

// Guía. Contrato que comparten los tipos que implementan Observer.

interface Observer {

   void actualizar(double temperatura);

}

SensorTemperatura.java

package observer3;

 

import java.util.ArrayList;

import java.util.List;

 

// Guía. Relación con Observer. En el diagrama, «llama a actualizar()».

class SensorTemperatura {

   private List\<Observer\> observadores = new ArrayList\<\>();

   private double temperaturaActual;

 

   public void agregarObservador(Observer observador) {

   observadores.add(observador);

   }

 

   public void eliminarObservador(Observer observador) {

   observadores.remove(observador);

   }

 

   public void setTemperatura(double temperatura) {

   this.temperaturaActual = temperatura;

   notificarObservadores();

   }

 

   private void notificarObservadores() {

   for (Observer observador : observadores) {

   observador.actualizar(temperaturaActual);

   }

   }

}

Usuario.java

package observer3;

 

// Guía. Relación con Observer. En el diagrama, «implementa y compara el umbral».

class Usuario implements Observer {

   private double umbral;

 

   public Usuario(double umbral) {

   this.umbral = umbral;

   }

 

   @Override

   public void actualizar(double temperatura) {

   if (temperatura \> umbral) {

   System.out.println("¡Alerta! La temperatura ha superado el umbral de " + umbral + " grados.");

   }

   }

}

**Fragmento del original.** Main.java

`sensor.setTemperatura(80); //AÑADIMOS LA TEMPERATURA`

**Salida comprobada.** Consola de la clase de entrada.

`¡Alerta! La temperatura ha superado el umbral de 30.0 grados.`

### Suscriptores de un canal de vídeo

**Paquete y clase de entrada.** observable3.Main

**Objetivo.** Ver cómo un emisor avisa a varios receptores mediante el mismo contrato.

**Enunciado reconstruido.** Registra dos suscriptores y publica un vídeo para que reciban el título.

**Clases y responsabilidades.** CanalYoutube publica, Usuario reacciona y Suscriptor es la interfaz declarada en Observer.java.

**Recorrido.** El main registra a Ana y Luis. subirVideo() anuncia la publicación y recorre los suscriptores para comunicar el título. Es una simulación local de publicación y notificación.

Cómo colaboran los tipos

![Main → CanalYoutube: registra y publica; CanalYoutube → Suscriptor: notifica el título; Usuario → Suscriptor: implementa](image.png)

Código completo del ejercicio

Main.java

package observable3;

 

public class Main {

 

   // Guía. Ver cómo un emisor avisa a varios receptores mediante el mismo contrato.

   public static void main(String\[\] args) {

 

   CanalYoutube canal = new CanalYoutube();

 

   Usuario u1 = new Usuario("Ana");

   Usuario u2 = new Usuario("Luis");

 

   canal.agregarSuscriptor(u1);

   canal.agregarSuscriptor(u2);

 

   canal.subirVideo("Patrón Observer explicado");

   }

}

CanalYoutube.java

package observable3;

 

import java.util.ArrayList;

import java.util.List;

 

// Guía. Relación con Suscriptor. En el diagrama, «notifica el título».

class CanalYoutube {

 

   private List\<Suscriptor\> suscriptores = new ArrayList\<\>();

 

   public void agregarSuscriptor(Suscriptor s) {

   suscriptores.add(s);

   }

 

   public void subirVideo(String titulo) {

   System.out.println("Nuevo vídeo subido: " + titulo);

   notificar(titulo);

   }

 

   private void notificar(String video) {

   for (Suscriptor s : suscriptores) {

   s.actualizar(video);

   }

   }

}

Observer.java

package observable3;

 

// Guía. Contrato que comparten los tipos que implementan Suscriptor.

interface Suscriptor {

   void actualizar(String video);

}

Usuario.java

package observable3;

 

// Guía. Relación con Suscriptor. En el diagrama, «implementa».

class Usuario implements Suscriptor {

 

   private String nombre;

 

   public Usuario(String nombre) {

   this.nombre = nombre;

   }

 

   @Override

   public void actualizar(String video) {

   System.out.println(nombre + " ha sido notificado del nuevo vídeo: " + video);

   }

}

**Fragmento del original.** Main.java

`canal.subirVideo("Patrón Observer explicado");`

**Salida comprobada.** Consola de la clase de entrada.

`Nuevo vídeo subido: Patrón Observer explicado`

`Ana ha sido notificado del nuevo vídeo: Patrón Observer explicado`

`Luis ha sido notificado del nuevo vídeo: Patrón Observer explicado`

## <a id="patron13"></a>State

**Situación.** El mismo botón de una máquina expendedora se comporta de forma diferente según haya recibido una moneda.

**Uso.** El contexto delega la acción en su estado actual. Una acción también puede provocar la transición a otro estado.

**Colaboración en el proyecto.** MaquinaExpendedora mantiene EstadoSinMoneda, EstadoConMoneda y EstadoDispensando. Los estados concretos deciden qué hacer y cuándo cambiar el estado actual.

### Dos situaciones profesionales

- Un pedido permite cancelar durante la preparación y cambia sus acciones tras el envío.
- Un reproductor responde al botón principal según esté detenido, reproduciendo o en pausa.

**Error frecuente y diseño más sencillo.** Repartir transiciones sin revisarlas puede dejar estados sin salida. Para dos estados y una regla pequeña, una condición sencilla puede bastar.

![](image.png)

Transiciones de MaquinaExpendedora. Dispensar ocurre dentro de la pulsación.

### Compra, devolución y pulsación sin moneda

**Paquete y clase de entrada.** state.Main

**Objetivo.** Seguir las transiciones y explicar por qué se repite un mensaje.

**Enunciado reconstruido.** Simula tres recorridos en una expendedora y sigue su estado tras cada acción.

**Clases y responsabilidades.** MaquinaExpendedora es el contexto; Estado es el contrato; EstadoSinMoneda, EstadoConMoneda y EstadoDispensando son las variantes.

**Recorrido.** Insertar cambia a con moneda; pulsar conduce a dispensar y vuelve a sin moneda. La segunda moneda se devuelve. La última pulsación sin moneda imprime dos veces el aviso porque el contexto llama también a dispensar().

Cómo colaboran los tipos

![Main → MaquinaExpendedora: inserta, devuelve y pulsa; MaquinaExpendedora → Estado: delega en el estado actual; EstadoSinMoneda/EstadoConMoneda/EstadoDispensando → Estado: implementan; EstadoSinMoneda/EstadoConMoneda/EstadoDispensando → MaquinaExpendedora: cambian el estado en la transición](image.png)

Código completo del ejercicio

Main.java

package state;

 

public class Main {

   // Guía. Seguir las transiciones y explicar por qué se repite un mensaje.

   public static void main(String\[\] args) {

   // Creamos una nueva máquina expendedora

   MaquinaExpendedora maquinaExpendedora = new MaquinaExpendedora();

 

   // Insertamos una moneda y presionamos el botón para dispensar un artículo

   maquinaExpendedora.insertarMoneda();

   maquinaExpendedora.presionarBoton();

 

   // Insertamos otra moneda, pero decidimos devolverla antes de presionar el botón

   maquinaExpendedora.insertarMoneda();

   maquinaExpendedora.devolverMoneda();

 

   // Intentamos presionar el botón sin haber insertado una moneda

   maquinaExpendedora.presionarBoton();

   }

}

Estado.java

package state;

//Interfaz del Estado

// Guía. Contrato que comparten los tipos que implementan Estado.

public interface Estado {

 void insertarMoneda();

 void devolverMoneda();

 void presionarBoton();

 void dispensar();

}

EstadoConMoneda.java

package state;

 

// Guía. Relación con Estado. En el diagrama, «implementan».

public class EstadoConMoneda implements Estado {

   private MaquinaExpendedora maquinaExpendedora;

 

   public EstadoConMoneda(MaquinaExpendedora maquinaExpendedora) {

   this.maquinaExpendedora = maquinaExpendedora;

   }

   @Override

   public void insertarMoneda() {

   System.out.println("Ya hay una moneda insertada.");

   }

   @Override

   public void devolverMoneda() {

   System.out.println("Moneda devuelta.");

   // Cambiamos el estado de la máquina a "Sin Moneda"

   maquinaExpendedora.setEstado(maquinaExpendedora.getEstadoSinMoneda());

   }

 

   @Override

   public void presionarBoton() {

   System.out.println("Botón presionado.");

   // Cambiamos el estado de la máquina a "Dispensando"

   maquinaExpendedora.setEstado(maquinaExpendedora.getEstadoDispensando());

   }

 

   @Override

   public void dispensar() {

   System.out.println("No se ha dispensado ningún artículo.");

   }

}

EstadoDispensando.java

package state;

 

// Guía. Relación con Estado. En el diagrama, «implementan».

public class EstadoDispensando implements Estado {

   private MaquinaExpendedora maquinaExpendedora;

 

   public EstadoDispensando(MaquinaExpendedora maquinaExpendedora) {

   this.maquinaExpendedora = maquinaExpendedora;

   }

 

   @Override

   public void insertarMoneda() {

   System.out.println("Espere a que termine la dispensación.");

   }

 

   @Override

   public void devolverMoneda() {

   System.out.println("No se puede devolver la moneda mientras se está dispensando.");

   }

 

   @Override

   public void presionarBoton() {

   System.out.println("Ya se está dispensando.");

   }

 

   @Override

   public void dispensar() {

   System.out.println("Artículo dispensado.");

   // Cambiamos el estado de la máquina a "Sin Moneda" después de dispensar el artículo

   maquinaExpendedora.setEstado(maquinaExpendedora.getEstadoSinMoneda());

   }

}

EstadoSinMoneda.java

package state;

 

// Guía. Relación con Estado. En el diagrama, «implementan».

public class EstadoSinMoneda implements Estado {

   private MaquinaExpendedora maquinaExpendedora;

 

   public EstadoSinMoneda(MaquinaExpendedora maquinaExpendedora) {

   this.maquinaExpendedora = maquinaExpendedora;

   }

 

   @Override

   public void insertarMoneda() {

   System.out.println("Moneda insertada.");

   // Cambiamos el estado de la máquina a "Con Moneda"

   maquinaExpendedora.setEstado(maquinaExpendedora.getEstadoConMoneda());

   }

 

   @Override

   public void devolverMoneda() {

   System.out.println("No hay moneda para devolver.");

   }

 

   @Override

   public void presionarBoton() {

   System.out.println("Inserte una moneda primero.");

   }

 

   @Override

   public void dispensar() {

   System.out.println("Inserte una moneda primero.");

   }

}

MaquinaExpendedora.java

package state;

 

// Guía. Relación con Estado. En el diagrama, «delega en el estado actual».

public class MaquinaExpendedora {

   // Definimos los diferentes estados de la máquina

   private Estado estadoSinMoneda;

   private Estado estadoConMoneda;

   private Estado estadoDispensando;

 

   // Este es el estado actual de la máquina

   private Estado estadoActual;

 

   // Constructor de la máquina expendedora

   public MaquinaExpendedora() {

   // Inicializamos los estados concretos

   estadoSinMoneda = new EstadoSinMoneda(this);

   estadoConMoneda = new EstadoConMoneda(this);

   estadoDispensando = new EstadoDispensando(this);

 

   // La máquina empieza sin moneda insertada

   estadoActual = estadoSinMoneda;

   }

 

   // Método para insertar una moneda

   public void insertarMoneda() {

   estadoActual.insertarMoneda();

   }

 

   // Método para devolver una moneda

   public void devolverMoneda() {

   estadoActual.devolverMoneda();

   }

 

   // Método para presionar el botón

   public void presionarBoton() {

   estadoActual.presionarBoton();

   estadoActual.dispensar();

   }

 

   // Método para cambiar el estado actual de la máquina

   void setEstado(Estado estado) {

   this.estadoActual = estado;

   }

 

   // Métodos para obtener los estados

   public Estado getEstadoSinMoneda() {

   return estadoSinMoneda;

   }

 

   public Estado getEstadoConMoneda() {

   return estadoConMoneda;

   }

 

   public Estado getEstadoDispensando() {

   return estadoDispensando;

   }

}

**Fragmento del original.** MaquinaExpendedora.java

`estadoActual.dispensar();`

**Salida comprobada.** Consola de la clase de entrada.

`Moneda insertada.`

`Botón presionado.`

`Artículo dispensado.`

`Moneda insertada.`

`Moneda devuelta.`

`Inserte una moneda primero.`

`Inserte una moneda primero.`

**Ejemplo Real**

Caso de empresa · Una tienda cobra cuando confirma el stock

Un cliente compra unas zapatillas por 80 €. La tienda autoriza el pago con tarjeta mientras el almacén comprueba que queda su talla. Si hay stock, cobra el importe. Si se ha agotado, cancela la autorización. Y si el pago ya se cobró y el cliente devuelve el pedido, tramita un reembolso.

El problema aparece cuando distintos procesos actúan sobre el mismo pago. Imagina que el almacén confirma el stock tarde e intenta cobrar después de que atención al cliente ya haya cancelado la autorización. ¿Qué debe hacer el programa al recibir cobrar()? Depende de lo que ya haya ocurrido con ese pago. La separación entre autorizar y cobrar existe en Stripe. El ejercicio simula esas decisiones en Java, sin conectar con su AP.

**Patrón State · Autorización, cobro y reembolso en una tienda online**

**El problema**

Un cliente compra unas zapatillas por **80 €**. La tienda autoriza el pago con tarjeta y espera a que el almacén confirme si hay stock. Si queda la talla, cobra el importe. Si se ha agotado, cancela la autorización. Si el dinero ya se cobró y el cliente devuelve el pedido, la tienda tramita un reembolso.

Imagina que atención al cliente cancela la autorización y, unos minutos después, el almacén recibe una confirmación de stock atrasada e intenta cobrar. El sistema debe rechazar ese cobro. **La misma operación, cobrar(), es válida cuando el pago está autorizado y se rechaza cuando está cancelado.**

Este ejercicio simula el flujo en Java. Cada pago empieza autorizado y el programa trabaja en memoria. Stripe documenta la separación entre autorizar un pago y capturar después el importe. [Autorización y captura en Stripe](https://docs.stripe.com/payments/place-a-hold-on-a-payment-method)

| **Estado actual** | **Operación** | **Resultado** |
| --- | --- | --- |
| Autorizado | Cobrar | Pasa a cobrado. |
| Autorizado | Cancelar | Pasa a cancelado. |
| Cobrado | Reembolsar | Pasa a reembolsado. |
| Cobrado | Cancelar | Se rechaza y se indica que debe tramitarse un reembolso. |
| Cancelado o reembolsado | Cobrar, cancelar o reembolsar | Se rechaza y conserva su estado. |

**Parte 1 · Solución con enum y condicionales**

Crea el paquete sinstate. La clase PagoConEnum guarda el estado en un atributo. Cada operación consulta ese atributo y decide qué hacer.

**sinstate/PagoConEnum.java**

package sinstate;

public class PagoConEnum {

   private enum Estado {

   AUTORIZADO, COBRADO, CANCELADO, REEMBOLSADO

   }

   private Estado estado = Estado.AUTORIZADO;

   public void cobrar() {

   if (estado != Estado.AUTORIZADO) {

   throw new IllegalStateException(

   "Solo se puede cobrar un pago autorizado."

   );

   }

   estado = Estado.COBRADO;

   }

   public void cancelar() {

   if (estado == Estado.COBRADO) {

   throw new IllegalStateException(

   "El pago ya se cobró. Solicita un reembolso."

   );

   }

   if (estado != Estado.AUTORIZADO) {

   throw new IllegalStateException(

   "Solo se puede cancelar un pago autorizado."

   );

   }

   estado = Estado.CANCELADO;

   }

   public void reembolsar() {

   if (estado != Estado.COBRADO) {

   throw new IllegalStateException(

   "Solo se puede reembolsar un pago cobrado."

   );

   }

   estado = Estado.REEMBOLSADO;

   }

}

**sinstate/Demo.java**

package sinstate;

public class Demo {

   public static void main(String\[\] args) {

   PagoConEnum conStock = new PagoConEnum();

   conStock.cobrar();

   try {

   conStock.cancelar();

   throw new AssertionError("El pago cobrado debía rechazar la cancelación.");

   } catch (IllegalStateException error) {

   System.out.println(error.getMessage());

   }

   conStock.reembolsar();

   System.out.println("Reembolso registrado.");

   PagoConEnum sinStock = new PagoConEnum();

   sinStock.cancelar();

   try {

   sinStock.cobrar();

   throw new AssertionError("El pago cancelado debía rechazar el cobro.");

   } catch (IllegalStateException error) {

   System.out.println(error.getMessage());

   }

   }

}

**Antes de ejecutar**, sigue el segundo pago. cancelar() cambia su estado a CANCELADO. Cuando el almacén intenta cobrar, cobrar() comprueba el estado y lanza una excepción antes de poder cambiarlo a COBRADO.

**¿Qué ocurre si la empresa añade otra fase?**

Supón que la tienda empieza a poner ciertos pagos **en revisión**. Durante esa fase se permite cancelar, pero un intento de cobro debe mostrar un aviso específico. Cuando el equipo aprueba la revisión, el pago vuelve a estar autorizado.

Con el enum hay que añadir EN\_REVISION y revisar las condiciones de cobrar() y cancelar(), además de incorporar las operaciones para iniciar y aprobar la revisión. Para conocer las reglas completas de esa fase, hay que buscarlas en varios métodos. **State permite reunir en una clase las decisiones de una misma fase.**

**Parte 2 · Solución con el patrón State**

Crea el paquete constate. PagoConState conserva el estado actual y delega en él. Cada clase de estado implementa las operaciones que admite. La interfaz proporciona el rechazo por defecto.

**constate/PagoConState.java**

package constate;

public class PagoConState {

   private EstadoPago estado = new Autorizado();

   public void cobrar() {

   estado.cobrar(this);

   }

   public void cancelar() {

   estado.cancelar(this);

   }

   public void reembolsar() {

   estado.reembolsar(this);

   }

   void cambiarEstado(EstadoPago nuevoEstado) {

   estado = nuevoEstado;

   }

}

PagoConState es el **contexto** del patrón. El argumento this identifica el pago sobre el que actúa el estado. Por ejemplo, Autorizado recibe ese pago y puede cambiarlo a Cobrado después de aceptar la operación.

**constate/EstadoPago.java**

package constate;

interface EstadoPago {

   default void cobrar(PagoConState pago) {

   throw new IllegalStateException(

   "Solo se puede cobrar un pago autorizado."

   );

   }

   default void cancelar(PagoConState pago) {

   throw new IllegalStateException(

   "Solo se puede cancelar un pago autorizado."

   );

   }

   default void reembolsar(PagoConState pago) {

   throw new IllegalStateException(

   "Solo se puede reembolsar un pago cobrado."

   );

   }

}

Un método default tiene una implementación que la clase puede usar directamente o sobrescribir. Por ejemplo, Autorizado sobrescribe cobrar() y cancelar(). Si se intenta reembolsar un pago autorizado, se ejecuta el rechazo definido en la interfaz.

**constate/Autorizado.java**

package constate;

final class Autorizado implements EstadoPago {

   @Override

   public void cobrar(PagoConState pago) {

   pago.cambiarEstado(new Cobrado());

   }

   @Override

   public void cancelar(PagoConState pago) {

   pago.cambiarEstado(new Cancelado());

   }

}

**constate/Cobrado.java**

package constate;

final class Cobrado implements EstadoPago {

   @Override

   public void cancelar(PagoConState pago) {

   throw new IllegalStateException(

   "El pago ya se cobró. Solicita un reembolso."

   );

   }

   @Override

   public void reembolsar(PagoConState pago) {

   pago.cambiarEstado(new Reembolsado());

   }

}

**constate/Cancelado.java**

package constate;

final class Cancelado implements EstadoPago {

}

**constate/Reembolsado.java**

package constate;

final class Reembolsado implements EstadoPago {

}

Cancelado y Reembolsado representan dos resultados distintos del proceso. En este ejercicio ambos son estados finales, por eso usan las tres respuestas por defecto de EstadoPago.

**constate/Demo.java**

package constate;

public class Demo {

   public static void main(String\[\] args) {

   PagoConState conStock = new PagoConState();

   conStock.cobrar();

   try {

   conStock.cancelar();

   throw new AssertionError("El pago cobrado debía rechazar la cancelación.");

   } catch (IllegalStateException error) {

   System.out.println(error.getMessage());

   }

   conStock.reembolsar();

   System.out.println("Reembolso registrado.");

   PagoConState sinStock = new PagoConState();

   sinStock.cancelar();

   try {

   sinStock.cobrar();

   throw new AssertionError("El pago cancelado debía rechazar el cobro.");

   } catch (IllegalStateException error) {

   System.out.println(error.getMessage());

   }

   }

}

**Comprobación y comparación**

Ejecuta sinstate.Demo y después constate.Demo. El cuerpo de ambas demos hace las mismas llamadas y debe mostrar las mismas tres líneas:

El pago ya se cobró. Solicita un reembolso.

Reembolso registrado.

Solo se puede cobrar un pago autorizado.

Pon un punto de ruptura en la primera llamada a cancelar() de cada demo. Con PagoConEnum, entrarás en un método que consulta un atributo y elige una rama. Con PagoConState, la llamada pasa al objeto Cobrado, que contiene la regla. **El pago sigue siendo el mismo objeto. Al cambiar el objeto que representa su estado, cambia la respuesta a la siguiente operación.**

| **Pregunta** | **Con enum** | **Con State** |
| --- | --- | --- |
| ¿Qué representa el estado actual? | Un valor de Estado. | Un objeto que implementa EstadoPago. |
| ¿Dónde se decide si se puede cancelar? | En los condicionales de PagoConEnum.cancelar(). | En la implementación de cancelar() del estado actual. |
| ¿Qué cuesta ampliar la lógica? | Hay que revisar las operaciones afectadas por el nuevo estado. | Hay más clases, y las reglas de la nueva fase se concentran en su clase. |

**Ejercicio para el alumnado · Añadir una revisión**

Implementa **En revisión** en ambos paquetes con estas reglas:

1. Un pago autorizado puede entrar en revisión mediante iniciarRevision().
2. Un pago en revisión puede cancelarse.
3. Si alguien intenta cobrarlo, aparece «El pago está en revisión».
4. Si el equipo llama a aprobarRevision(), el pago vuelve a autorizado y ya se puede cobrar.

## <a id="patron14"></a>Strategy

**Situación.** El importe de una venta debe poder tramitarse con varios procedimientos de pago.

**Uso.** El contexto delega un algoritmo en una implementación intercambiable del mismo contrato. El cliente selecciona la estrategia.

**Colaboración en el proyecto.** ContextoPago delega el importe en EstrategiaPago, implementada por PagoCredito y PagoPayPal. El ejemplo crea otro contexto al elegir la segunda estrategia.

### Dos situaciones profesionales

- Un planificador cambia el cálculo de rutas entre mínima distancia y mínimo tiempo.
- Una tienda elige el cálculo de envío por peso o por tarifa plana.

**Error frecuente y diseño más sencillo.** Repetir en el contexto las condiciones que pertenecen a cada algoritmo impide añadir alternativas con facilidad. Una fórmula fija no necesita una estrategia.

### Simulación con tarjeta y PayPal

**Paquete y clase de entrada.** strategy.Main

**Objetivo.** Separar la selección de una estrategia de la ejecución del pago.

**Enunciado reconstruido.** Ejecuta dos pagos de importe distinto con un contrato común y estrategias diferentes.

**Clases y responsabilidades.** ContextoPago conserva EstrategiaPago. PagoCredito y PagoPayPal implementan la operación de pago.

**Recorrido.** El main selecciona la estrategia de tarjeta para 100 y crea otro contexto con PayPal para 50. Solo se imprimen mensajes de demostración.

Cómo colaboran los tipos

![Main → ContextoPago: selecciona estrategia y paga; ContextoPago → EstrategiaPago: delega en pago(); PagoCredito/PagoPayPal → EstrategiaPago: implementan](image.png)

Código completo del ejercicio

Main.java

package strategy;

 

//Ejemplo de uso

public class Main {

 // Guía. Separar la selección de una estrategia de la ejecución del pago.

 public static void main(String\[\] args) {

   // Seleccionamos la estrategia de pago

   EstrategiaPago creditCardStrategy = new PagoCredito("0000 0000 0000 0000", "12/30", "000");

   EstrategiaPago paypalStrategy = new PagoPayPal("alumno@example.com", "dato-demo");

 

   // Contexto con la estrategia de pago con tarjeta de crédito

   ContextoPago context = new ContextoPago(creditCardStrategy);

   context.pay(100.0);

 

   // Cambiamos la estrategia de pago a PayPal

   context = new ContextoPago(paypalStrategy);

   context.pay(50.0);

 }

}

ContextoPago.java

package strategy;

 

//Contexto que utiliza una estrategia de pago

// Guía. Relación con EstrategiaPago. En el diagrama, «delega en pago()».

class ContextoPago {

 private EstrategiaPago estrategiaPago;

 

 public ContextoPago(EstrategiaPago estrategiaPago) {

   this.estrategiaPago = estrategiaPago;

 }

 

 public void pay(double importe) {

   estrategiaPago.pago(importe);

 }

}

EstrategiaPago.java

package strategy;

 

//creando la interfaz

// Guía. Contrato que comparten los tipos que implementan EstrategiaPago.

interface EstrategiaPago {

   void pago(double importe);

}

PagoCredito.java

package strategy;

 

//Estrategia de pago con tarjeta de crédito

// Guía. Relación con EstrategiaPago. En el diagrama, «implementan».

class PagoCredito implements EstrategiaPago {

 private String numeroTarjeta;

 private String expirationDate;

 private String cvv;

 

 public PagoCredito(String NumeroTarjeta, String fechaExpiracion, String cvv) {

   this.numeroTarjeta = NumeroTarjeta;

   this.expirationDate = fechaExpiracion;

   this.cvv = cvv;

 }

 

 @Override

 public void pago(double importe) {

   System.out.println("Pagando " + importe + " Tarjeta de crédito: " + numeroTarjeta);

 }

}

PagoPayPal.java

package strategy;

 

//Estrategia de pago con PayPal

// Guía. Relación con EstrategiaPago. En el diagrama, «implementan».

class PagoPayPal implements EstrategiaPago {

 private String email;

 private String password;

 

 public PagoPayPal(String email, String password) {

   this.email = email;

   this.password = password;

 }

 

 @Override

 public void pago(double importe) {

   System.out.println("Pagando " + importe + " usando PAYPAL: " + email);

 }

}

**Fragmento del original.** Main.java

`context = new ContextoPago(paypalStrategy);`

**Salida comprobada.** Consola de la clase de entrada.

`Pagando 100.0 Tarjeta de crédito: [número de ejemplo omitido]`

`Pagando 50.0 usando PAYPAL: [correo omitido]`

### Tres procedimientos de pago

**Paquete y clase de entrada.** strategy2.Main

**Objetivo.** Ampliar el repertorio con un algoritmo sin alterar el contrato.

**Enunciado reconstruido.** Añade un tercer procedimiento a la demostración y tramita tres importes.

**Clases y responsabilidades.** PaymentContext recibe PaymentStrategy. CreditCardPayment, PayPalPayment y BitcoinPayment aportan los comportamientos.

**Recorrido.** Se crean tres contextos sucesivos. Se simulan 100 con tarjeta, 50 con PayPal y 150 con Bitcoin sin cambiar el contrato de pago.

Cómo colaboran los tipos

![Main → PaymentContext: selecciona estrategia y paga; PaymentContext → PaymentStrategy: delega en pay(); CreditCardPayment/PayPalPayment/BitcoinPayment → PaymentStrategy: implementan](image.png)

Código completo del ejercicio

Main.java

package strategy2;

 

//Ejemplo de uso

public class Main {

 // Guía. Ampliar el repertorio con un algoritmo sin alterar el contrato.

 public static void main(String\[\] args) {

   // Seleccionamos la estrategia de pago

   PaymentStrategy creditCardStrategy = new CreditCardPayment("0000 0000 0000 0000", "12/30", "000");

   PaymentStrategy paypalStrategy = new PayPalPayment("alumno@example.com", "dato-demo");

   PaymentStrategy bitcoinStrategy = new BitcoinPayment("dato-demo");

 

   // Contexto con la estrategia de pago con tarjeta de crédito

   PaymentContext context = new PaymentContext(creditCardStrategy);

   context.pay(100.0);

 

   // Cambiamos la estrategia de pago a PayPal

   context = new PaymentContext(paypalStrategy);

   context.pay(50.0);

 

   context = new PaymentContext(bitcoinStrategy);

   context.pay(150.0);

 }

}

BitcoinPayment.java

package strategy2;

 

//Estrategia de pago con PayPal

// Guía. Relación con PaymentStrategy. En el diagrama, «implementan».

class BitcoinPayment implements PaymentStrategy {

 private String codigo;

 

 public BitcoinPayment(String codigo) {

   this.codigo = codigo;

 

 }

 

 @Override

 public void pay(double amount) {

   System.out.println("Pagando " + amount + " usando BItcoin: " + codigo);

 }

}

CreditCardPayment.java

package strategy2;

 

//Estrategia de pago con tarjeta de crédito

// Guía. Relación con PaymentStrategy. En el diagrama, «implementan».

class CreditCardPayment implements PaymentStrategy {

 private String cardNumber;

 private String expirationDate;

 private String cvv;

 

 public CreditCardPayment(String cardNumber, String expirationDate, String cvv) {

   this.cardNumber = cardNumber;

   this.expirationDate = expirationDate;

   this.cvv = cvv;

 }

 

 @Override

 public void pay(double amount) {

   System.out.println("Pagando " + amount + " Tarjeta de crédito: " + cardNumber);

 }

}

PaymentContext.java

package strategy2;

 

//Contexto que utiliza una estrategia de pago

// Guía. Relación con PaymentStrategy. En el diagrama, «delega en pay()».

class PaymentContext {

 private PaymentStrategy paymentStrategy;

 

 public PaymentContext(PaymentStrategy paymentStrategy) {

   this.paymentStrategy = paymentStrategy;

 }

 

 public void pay(double amount) {

   paymentStrategy.pay(amount);

 }

}

PaymentStrategy.java

package strategy2;

 

// Guía. Contrato que comparten los tipos que implementan PaymentStrategy.

interface PaymentStrategy {

   void pay(double amount);

}

PayPalPayment.java

package strategy2;

 

//Estrategia de pago con PayPal

// Guía. Relación con PaymentStrategy. En el diagrama, «implementan».

class PayPalPayment implements PaymentStrategy {

 private String email;

 private String password;

 

 public PayPalPayment(String email, String password) {

   this.email = email;

   this.password = password;

 }

 

 @Override

 public void pay(double amount) {

   System.out.println("Pagando " + amount + " usando PAYPAL: " + email);

 }

}

**Fragmento del original.** Main.java

`context.pay(150.0);`

**Salida comprobada.** Consola de la clase de entrada.

`Pagando 100.0 Tarjeta de crédito: [número de ejemplo omitido]`

`Pagando 50.0 usando PAYPAL: [correo omitido]`

`Pagando 150.0 usando BItcoin: [dato de ejemplo omitido]`

### Interfaz en español y contexto en inglés

**Paquete y clase de entrada.** strategy3.Main

**Objetivo.** Comparar dos diseños equivalentes aunque cambien nombres de tipos.

**Enunciado reconstruido.** Repite los dos pagos e identifica los nombres que cambian respecto a strategy.

**Clases y responsabilidades.** PaymentContext conserva EstrategiaPago y delega en PagoCredito o PagoPayPal.

**Recorrido.** El recorrido y las cantidades coinciden con strategy. Aquí el contexto se llama PaymentContext. La variante strategy2 amplía el repertorio con un tercer método.

Cómo colaboran los tipos

![Main → PaymentContext: selecciona estrategia y paga; PaymentContext → EstrategiaPago: delega en pago(); PagoCredito/PagoPayPal → EstrategiaPago: implementan](image.png)

Código completo del ejercicio

Main.java

package strategy3;

 

//Ejemplo de uso

public class Main {

 // Guía. Comparar dos diseños equivalentes aunque cambien nombres de tipos.

 public static void main(String\[\] args) {

   // Seleccionamos la estrategia de pago

   EstrategiaPago creditCardStrategy = new PagoCredito("0000 0000 0000 0000", "12/30", "000");

   EstrategiaPago paypalStrategy = new PagoPayPal("alumno@example.com", "dato-demo");

 

   // Contexto con la estrategia de pago con tarjeta de crédito

   PaymentContext context = new PaymentContext(creditCardStrategy);

   context.pay(100.0);

 

   // Cambiamos la estrategia de pago a PayPal

   context = new PaymentContext(paypalStrategy);

   context.pay(50.0);

 }

}

EstrategiaPago.java

package strategy3;

 

//creando la interfaz

// Guía. Contrato que comparten los tipos que implementan EstrategiaPago.

interface EstrategiaPago {

   void pago(double importe);

}

PagoCredito.java

package strategy3;

 

//Estrategia de pago con tarjeta de crédito

// Guía. Relación con EstrategiaPago. En el diagrama, «implementan».

class PagoCredito implements EstrategiaPago {

 private String numeroTarjeta;

 private String expirationDate;

 private String cvv;

 

 public PagoCredito(String NumeroTarjeta, String fechaExpiracion, String cvv) {

   this.numeroTarjeta = NumeroTarjeta;

   this.expirationDate = fechaExpiracion;

   this.cvv = cvv;

 }

 

 @Override

 public void pago(double importe) {

   System.out.println("Pagando " + importe + " Tarjeta de crédito: " + numeroTarjeta);

 }

}

PagoPayPal.java

package strategy3;

 

//Estrategia de pago con PayPal

// Guía. Relación con EstrategiaPago. En el diagrama, «implementan».

class PagoPayPal implements EstrategiaPago {

 private String email;

 private String password;

 

 public PagoPayPal(String email, String password) {

   this.email = email;

   this.password = password;

 }

 

 @Override

 public void pago(double importe) {

   System.out.println("Pagando " + importe + " usando PAYPAL: " + email);

 }

}

PaymentContext.java

package strategy3;

 

//Contexto que utiliza una estrategia de pago

// Guía. Relación con EstrategiaPago. En el diagrama, «delega en pago()».

class PaymentContext {

 private EstrategiaPago estrategiaPago;

 

 public PaymentContext(EstrategiaPago estrategiaPago) {

   this.estrategiaPago = estrategiaPago;

 }

 

 public void pay(double amount) {

   estrategiaPago.pago(amount);

 }

}

**Fragmento del original.** Main.java

`context = new PaymentContext(paypalStrategy);`

**Salida comprobada.** Consola de la clase de entrada.

`Pagando 100.0 Tarjeta de crédito: [número de ejemplo omitido]`

`Pagando 50.0 usando PAYPAL: [correo omitido]`

## <a id="patron15"></a>Template Method

**Situación.** Varias bebidas comparten un orden de preparación, aunque cada una tiene pasos propios.

**Uso.** Una clase base fija el orden de un algoritmo. Las subclases implementan los pasos variables.

**Colaboración en el proyecto.** BebidaConCafeina.prepararReceta() fija la secuencia. Te y Cafe aportan su preparación y sus ingredientes finales.

### Dos situaciones profesionales

- Un importador de nóminas fija leer, validar y guardar, con distintas lecturas según el formato.
- Una rutina de informes fija cargar datos, formatear y publicar, con variantes de presentación.

**Error frecuente y diseño más sencillo.** Si demasiados pasos necesitan un orden diferente, aumenta el acoplamiento a la clase base. Para una sola receta basta un método ordinario.

### Un orden común para café y té

**Paquete y clase de entrada.** template.Main

**Objetivo.** Identificar los pasos fijos y los pasos redefinidos en una subclase.

**Enunciado reconstruido.** Prepara café y té con una secuencia fija y pasos variables.

**Clases y responsabilidades.** BebidaConCafeina fija prepararReceta(); Te y Cafe implementan los pasos específicos.

**Recorrido.** El main prepara té y después café. En cada caso se hierve agua, se prepara la bebida, se sirve y se añaden ingredientes.

Cómo colaboran los tipos

![Main → BebidaConCafeina: invoca prepararReceta(); Te/Cafe → BebidaConCafeina: extienden y definen los pasos variables](image.png)

Código completo del ejercicio

Main.java

package template;

 

public class Main {

   // Guía. Identificar los pasos fijos y los pasos redefinidos en una subclase.

   public static void main(String\[\] args) {

   BebidaConCafeina te = new Te();

   te.prepararReceta(); // Prepara el té siguiendo los pasos de la receta

 

   BebidaConCafeina cafe = new Cafe();

   cafe.prepararReceta(); // Prepara el café siguiendo los pasos de la receta

   }

}

BebidaConCafeina.java

package template;

 

//Clase abstracta que define el método template

public abstract class BebidaConCafeina {

 // Método template

 public final void prepararReceta() {

   hervirAgua();

   preparar();

   servirEnTaza();

   agregarCondimentos();

 }

 

 // Métodos concretos

 public void hervirAgua() {

   System.out.println("Hirviendo agua");

 }

 

 public void servirEnTaza() {

   System.out.println("Sirviendo en la taza");

 }

 

 // Métodos abstractos que deben ser implementados por las subclases

 abstract void preparar();

 abstract void agregarCondimentos();

}

Cafe.java

package template;

 

// Guía. Relación con BebidaConCafeina. En el diagrama, «extienden y definen los pasos

// variables».

public class Cafe extends BebidaConCafeina {

   @Override

   void preparar() {

   System.out.println("Filtrando el café");

   }

 

   @Override

   void agregarCondimentos() {

   System.out.println("Agregando azúcar y leche");

   }

}

Te.java

package template;

 

//Clase concreta que implementa los métodos abstractos

// Guía. Relación con BebidaConCafeina. En el diagrama, «extienden y definen los pasos

// variables».

public class Te extends BebidaConCafeina {

 @Override

 void preparar() {

   System.out.println("Remojando el té");

 }

 

 @Override

 void agregarCondimentos() {

   System.out.println("Agregando limón");

 }

}

**Fragmento del original.** Main.java

`te.prepararReceta(); // Prepara el té siguiendo los pasos de la receta`

**Salida comprobada.** Consola de la clase de entrada.

`Hirviendo agua`

`Remojando el té`

`Sirviendo en la taza`

`Agregando limón`

`Hirviendo agua`

`Filtrando el café`

`Sirviendo en la taza`

`Agregando azúcar y leche`

### Varias familias de recetas

**Paquete y clase de entrada.** template2.Main

**Objetivo.** Distinguir una variante de receta de una familia con otra secuencia.

**Enunciado reconstruido.** Prepara cuatro bebidas y compara qué pasos comparten y qué secuencias cambian.

**Clases y responsabilidades.** BebidaConCafeina, BebidaSinCafeina y BebidaAlcoholica definen sus plantillas. Te, Cafe, Roiboo y BrugalNaranja concretan los pasos.

**Recorrido.** El main ejecuta té, café, roiboo y bebida con ron. Cada familia tiene su plantilla. En BebidaAlcoholica se abre botella y se sirve en copa. Respeta la grafía Roiboo del proyecto.

Cómo colaboran los tipos

![Main → BebidaConCafeina: prepara té y café; Main → BebidaSinCafeina: prepara roiboo; Main → BebidaAlcoholica: prepara brugal naranja; Te/Cafe → BebidaConCafeina: extienden; Roiboo → BebidaSinCafeina: extiende; BrugalNaranja → BebidaAlcoholica: extiende](image.png)

Código completo del ejercicio

Main.java

package template2;

 

public class Main {

   // Guía. Distinguir una variante de receta de una familia con otra secuencia.

   public static void main(String\[\] args) {

   BebidaConCafeina te = new Te();

   te.prepararReceta(); // Prepara el té siguiendo los pasos de la receta

 

   BebidaConCafeina cafe = new Cafe();

   cafe.prepararReceta(); // Prepara el café siguiendo los pasos de la receta

 

   BebidaSinCafeina roiboo=new Roiboo();

   roiboo.prepararReceta();

 

   BebidaAlcoholica brugalNaranja=new BrugalNaranja();

   brugalNaranja.prepararReceta();

   }

}

BebidaAlcoholica.java

package template2;

 

//Clase abstracta que define el método template

public abstract class BebidaAlcoholica {

 // Método template

 public final void prepararReceta() {

   abriendoBotella();

   preparar();

   servirEnCopa();

   agregarCondimentos();

 

 }

 

 

 

 // Métodos concretos

 public void abriendoBotella() {

   System.out.println("Abriendo la botella de alcohol");

 }

 

 public void servirEnCopa() {

   System.out.println("Sirviendo en la copa");

 }

 

 // Métodos abstractos que deben ser implementados por las subclases

 abstract void preparar();

 abstract void agregarCondimentos();

}

BebidaConCafeina.java

package template2;

 

//Clase abstracta que define el método template

public abstract class BebidaConCafeina {

 // Método template

 public final void prepararReceta() {

   hervirAgua();

   preparar();

   servirEnTaza();

   agregarCondimentos();

 }

 

 // Métodos concretos

 public void hervirAgua() {

   System.out.println("Hirviendo agua");

 }

 

 public void servirEnTaza() {

   System.out.println("Sirviendo en la taza");

 }

 

 // Métodos abstractos que deben ser implementados por las subclases

 abstract void preparar();

 abstract void agregarCondimentos();

}

BebidaSinCafeina.java

package template2;

 

//Clase abstracta que define el método template

public abstract class BebidaSinCafeina {

 // Método template

 public final void prepararReceta() {

   hervirAgua();

   preparar();

   servirEnTaza();

   agregarCondimentos();

 }

 

 // Métodos concretos

 public void hervirAgua() {

   System.out.println("Hirviendo agua");

 }

 

 public void servirEnTaza() {

   System.out.println("Sirviendo en la taza");

 }

 

 // Métodos abstractos que deben ser implementados por las subclases

 abstract void preparar();

 abstract void agregarCondimentos();

}

BrugalNaranja.java

package template2;

 

// Guía. Relación con BebidaAlcoholica. En el diagrama, «extiende».

public class BrugalNaranja extends BebidaAlcoholica {

   @Override

   void preparar() {

   System.out.println("Sirviendo con hielo y echando fanta de naranja");

   }

 

   @Override

   void agregarCondimentos() {

   System.out.println("Agregando rodaja de naranja");

   }

}

Cafe.java

package template2;

 

// Guía. Relación con BebidaConCafeina. En el diagrama, «extienden».

public class Cafe extends BebidaConCafeina {

   @Override

   void preparar() {

   System.out.println("Filtrando el café");

   }

 

   @Override

   void agregarCondimentos() {

   System.out.println("Agregando azúcar y leche");

   }

}

Roiboo.java

package template2;

 

// Guía. Relación con BebidaSinCafeina. En el diagrama, «extiende».

public class Roiboo extends BebidaSinCafeina {

   @Override

   void preparar() {

   System.out.println("Mojando el roiboo");

   }

 

   @Override

   void agregarCondimentos() {

   System.out.println("agregando azucar");

   }

}

Te.java

package template2;

 

//Clase concreta que implementa los métodos abstractos

// Guía. Relación con BebidaConCafeina. En el diagrama, «extienden».

public class Te extends BebidaConCafeina {

 @Override

 void preparar() {

   System.out.println("Remojando el té");

 }

 

 @Override

 void agregarCondimentos() {

   System.out.println("Agregando limón");

 }

}

**Fragmento del original.** Main.java

`BebidaSinCafeina roiboo=new Roiboo();`

**Salida comprobada.** Consola de la clase de entrada.

`Hirviendo agua`

`Remojando el té`

`Sirviendo en la taza`

`Agregando limón`

`Hirviendo agua`

`Filtrando el café`

`Sirviendo en la taza`

`Agregando azúcar y leche`

`Hirviendo agua`

`Mojando el roiboo`

`Sirviendo en la taza`

`agregando azucar`

`Abriendo la botella de alcohol`

`Sirviendo con hielo y echando fanta de naranja`

`Sirviendo en la copa [inciso personal omitido]`

`Agregando rodaja de naranja`

## Ejemplo real

**. El problema**

Imagina una tienda online que vende dos tipos de productos:

- **Productos físicos:** ordenadores, ratones, teclados...
- **Productos digitales:** videojuegos, licencias de software...

Todos los pedidos siguen estos pasos:

1. Comprobar disponibilidad.
2. Procesar el pago.
3. Preparar el producto.
4. Entregar el producto.
5. Enviar confirmación.

Pero hay diferencias:

| **Paso** | **Producto físico** | **Producto digital** |
| --- | --- | --- |
| Disponibilidad | Comprobar stock | Comprobar licencia |
| Pago | Procesar pago | Procesar pago |
| Preparación | Empaquetar | Generar clave |
| Entrega | Enviar paquete | Enviar enlace |
| Confirmación | Enviar confirmación | Enviar confirmación |

**¿Qué queremos conseguir?**

Que todos los pedidos sigan el mismo proceso, pero que cada tipo implemente sus propios pasos.

Esto es precisamente lo que resuelve Template Method. [\[refactoring.guru\]](https://refactoring.guru/es/design-patterns/template-method)

**2. Clase abstracta Pedido.java**

public abstract class Pedido {

 

   // TEMPLATE METHOD

   // Define el orden del proceso

   public final void procesarPedido() {

 

   comprobarDisponibilidad();

   procesarPago();

   prepararProducto();

   entregarProducto();

   enviarConfirmacion();

   }

 

   // Pasos que cambian según el pedido

   protected abstract void comprobarDisponibilidad();

 

   protected abstract void prepararProducto();

 

   protected abstract void entregarProducto();

 

   // Pasos comunes a todos los pedidos

   protected void procesarPago() {

   System.out.println("Procesando pago...");

   }

 

   protected void enviarConfirmacion() {

   System.out.println("Enviando confirmación al cliente");

   }

}

**Fíjate:**

public final void procesarPedido()

Es final porque no queremos que las clases hijas cambien la estructura del proceso.

Sin embargo, pueden implementar los métodos abstractos.

**3. PedidoFisico.java**

public class PedidoFisico extends Pedido {

 

   @Override

   protected void comprobarDisponibilidad() {

   System.out.println("Comprobando stock...");

   }

 

   @Override

   protected void prepararProducto() {

   System.out.println("Empaquetando producto...");

   }

 

   @Override

   protected void entregarProducto() {

   System.out.println("Enviando paquete...");

   }

}

**4. PedidoDigital.java**

public class PedidoDigital extends Pedido {

 

   @Override

   protected void comprobarDisponibilidad() {

   System.out.println("Comprobando licencia...");

   }

 

   @Override

   protected void prepararProducto() {

   System.out.println("Generando clave de licencia...");

   }

 

   @Override

   protected void entregarProducto() {

   System.out.println("Enviando enlace de descarga...");

   }

}

**5. Main.java**

public class Main {

 

   public static void main(String\[\] args) {

 

   // Pedido físico

   Pedido pedido1 = new PedidoFisico();

 

   System.out.println("PEDIDO FÍSICO");

   pedido1.procesarPedido();

 

   System.out.println();

 

   // Pedido digital

   Pedido pedido2 = new PedidoDigital();

 

   System.out.println("PEDIDO DIGITAL");

   pedido2.procesarPedido();

   }

}

**6. Resultado**

**Pedido físico:**

PEDIDO FÍSICO

Comprobando stock...

Procesando pago...

Empaquetando producto...

Enviando paquete...

Enviando confirmación al cliente

**Pedido digital:**

PEDIDO DIGITAL

Comprobando licencia...

Procesando pago...

Generando clave de licencia...

Enviando enlace de descarga...

Enviando confirmación al cliente

*Este ejemplo simula las operaciones imprimiendo mensajes; no realiza pagos ni envíos reales.*

**7. ¿Qué ganamos utilizando Template Method?**

**Ventaja 1. Evitamos repetir código**

No necesitamos escribir procesarPago() ni enviarConfirmacion() en cada clase.

**Ventaja 2. Mantenemos el orden**

Todos los pedidos deben seguir la misma secuencia.

Una clase hija no puede sobrescribir procesarPedido().

**Ventaja 3. Podemos ampliar fácilmente**

Imagina que mañana vendemos cursos online.

Únicamente creamos:

public class PedidoCursoOnline extends Pedido {

 

   @Override

   protected void comprobarDisponibilidad() {

   System.out.println("Comprobando plazas...");

   }

 

   @Override

   protected void prepararProducto() {

   System.out.println("Creando acceso al curso...");

   }

 

   @Override

   protected void entregarProducto() {

   System.out.println("Enviando credenciales...");

   }

}

No tenemos que modificar la clase Pedido.

**8. ¿En qué se diferencia de Facade?**

Esta es la parte importante porque acabamos de ver Facade.

| **Facade** | **Template Method** |
| --- | --- |
| Simplifica el acceso a varios subsistemas. | Define un algoritmo común. |
| Oculta la complejidad. | Permite personalizar determinados pasos. |
| Se apoya en la composición. | Se apoya en la herencia. |
| compra.realizarCompra() | pedido.procesarPedido() |

**Aunque ambos pueden representar procesos, resuelven problemas diferentes.**

**Quédate con esto**

**Facade:**

Tengo varios sistemas y quiero utilizarlos fácilmente desde una única clase.

**Template Method:**

Tengo varios tipos de objetos que siguen el mismo proceso, pero algunos pasos se realizan de manera diferente.

**Ejercicio de ampliación para tus alumnos**

Partiendo del código anterior:

1. Crear una clase PedidoSuscripcion.
2. Comprobar que la suscripción está disponible.
3. Activar la suscripción.
4. Enviar las credenciales al cliente.
5. Añadir un método común generarFactura() que se ejecute después del pago.

# <a id="retos"></a>Nueve  retos de aplicación

En cada entrega, justifica tu elección y usa el ejemplo como primera comprobación. Puedes elegir otro diseño si satisface los requisitos y explicas por qué.

## Reto 1. Configuración de un aviso de biblioteca

La biblioteca prepara avisos de préstamo con asunto obligatorio y datos opcionales.

**Requisitos.** Prepara un aviso con asunto obligatorio y permite indicar canal y prioridad en cualquier orden. Si se omiten, usa «correo» y prioridad 1. Admite prioridades de 1 a 3. Rechaza asuntos vacíos y prioridades fuera de rango. Un aviso ya finalizado conserva sus datos si se siguen preparando otros.

**Ejemplo.** «Devolución», canal «pantalla», prioridad 3 produce «Devolución / pantalla / 3». Con solo «Préstamo», el resultado es «Préstamo / correo / 1».

**Criterios de entrega.** Entrega el programa, dos avisos válidos y una prueba que muestre el rechazo de una prioridad 4.

- ¿Qué patrón elegirías?
- ¿Qué parte del problema resuelve?

## Reto 2. Una lectura para el panel del invernadero

El panel del invernadero acepta lecturas en Celsius. El sensor anterior solo ofrece un método que devuelve Fahrenheit y su clase pertenece a otro equipo.

**Requisitos.** Integra el sensor sin modificar su clase ni el contrato del panel. Una consulta debe devolver el valor en Celsius. Repite con dos temperaturas, incluida una bajo cero.

**Ejemplo.** 68 °F produce 20.0 °C. 14 °F produce −10.0 °C.

**Criterios de entrega.** Entrega ambos casos y señala la única clase que conoce la fórmula de conversión.

- ¿Qué patrón elegirías?
- ¿Qué parte del problema resuelve?

## Reto 3. El transporte de los pedidos

Una papelería vende con entrega normal y entrega rápida. Las tarifas se calculan de forma diferente.

**Requisitos.** Calcula un envío normal como 300 céntimos más 50 por kilo y un envío rápido como 600 más 80 por kilo. Usa pesos enteros positivos. Permite cambiar la modalidad manteniendo el mismo pedido. Rechaza pesos menores que uno.

**Ejemplo.** Para 2 kg, el importe normal es 400 céntimos y el rápido 760.

**Criterios de entrega.** Entrega ambas liquidaciones del mismo pedido y una prueba con 0 kg.

- ¿Qué patrón elegirías?
- ¿Qué parte del problema resuelve?

## Reto 4. Presupuesto por capítulos

Una empresa agrupa partidas de obra en capítulos y subcapítulos. Quiere sumar tanto una partida individual como un capítulo completo.

**Requisitos.** Usa euros enteros para este ejercicio. Cada partida aporta su coste. Un capítulo puede contener partidas y capítulos de cualquier profundidad y devuelve la suma de sus elementos. Un capítulo vacío vale cero. Trabaja con árboles, donde un capítulo nunca es descendiente de sí mismo.

**Ejemplo.** Material 120 €, montaje 80 €, subcapítulo 50 € y 30 €. El capítulo completo suma 280 €.

**Criterios de entrega.** Entrega el árbol del ejemplo, el total de una partida y el total de un capítulo vacío.

- ¿Qué patrón elegirías?
- ¿Qué parte del problema resuelve?

## Reto 5. Avisos de existencias

En un almacén, el panel y el registro de auditoría necesitan reaccionar cuando cambia el stock de un artículo.

**Requisitos.** Permite registrar y retirar receptores en ejecución. Al cambiar las existencias, comunica el nuevo valor a los receptores activos. Si el valor se repite, no comuniques un cambio. Un receptor registrado dos veces recibe un solo aviso por cambio.

**Ejemplo.** Con ambos receptores, cambiar de 10 a 7 genera dos avisos. Tras retirar el panel y bajar a 4, avisa solo al registro. Repetir 4 no genera avisos.

**Criterios de entrega.** Entrega la secuencia completa e incluye una prueba de registro duplicado.

- ¿Qué patrón elegirías?
- ¿Qué parte del problema resuelve?

## Reto 6. Salida de una impresora compartida

En una sala de prácticas, dos botones físicos controlan una impresora. La función de cada botón se configura al iniciar la sesión.

**Requisitos.** Representa imprimir un documento y cancelar una impresión como acciones reasignables. Prueba el mismo botón con las dos acciones. Al pulsar un botón sin configurar, avisa sin fallar.

**Ejemplo.** Después de asignar la impresión de «informe.pdf», la pulsación muestra «Imprimiendo informe.pdf». Después de reasignar, muestra «Impresión cancelada».

**Criterios de entrega.** Entrega la demostración y la prueba del botón sin configurar.

- ¿Qué patrón elegirías?
- ¿Qué parte del problema resuelve?

## Reto 7. Juego de documentos por modalidad

Una academia emite dos documentos por matrícula: una confirmación y un justificante. Ofrece modalidad a distancia y presencial.

**Requisitos.** Cada modalidad debe producir ambos documentos, con mensajes propios y coherentes. El proceso de emisión usa las mismas llamadas para las dos modalidades. Para una modalidad desconocida, rechaza la petición con un mensaje claro.

**Ejemplo.** Para distancia, emite «Confirmación online» y «Justificante con acceso al aula virtual». Para presencial, emite «Confirmación presencial» y «Justificante con aula física».

**Criterios de entrega.** Entrega la emisión de las dos modalidades y una petición con modalidad inválida.

- ¿Qué patrón elegirías?
- ¿Qué parte del problema resuelve?

## Reto 8. Visor de informes con marcas opcionales

La coordinación abre informes de varios departamentos. Preparar el contenido simula una operación costosa y algunos informes deben llevar marcas adicionales.

**Requisitos.** Cada informe puede consultarse de la misma forma. Difíere la carga hasta la primera consulta y reutiliza el resultado. Permite añadir encabezado y aviso de confidencialidad por separado o juntos, sin repetir la carga. Verifica qué ocurre con un informe que nunca se consulta.

**Ejemplo.** Al abrir dos veces «Ventas» con encabezado y confidencialidad, se carga una sola vez y se muestran dos versiones con ambas marcas. Un segundo informe sin abrir no se carga.

**Criterios de entrega.** Entrega el recorrido de consola y un esquema de las clases que intervienen. Comprueba también un informe sin marcas.

- ¿Qué patrón elegirías?
- ¿Qué parte del problema resuelve?

## RETO 9. ERP ACADÉMICO MULTIPATRÓN

Desarrollar el backend de un pequeño ERP académico para gestionar:

- Usuarios
- Cursos
- Matrículas
- Certificados
- Notificaciones

Aplicando varios patrones de diseño estudiados durante el curso.

**Situación real**

Una academia online quiere crear una aplicación para gestionar:

1. Alumnos
2. Profesores
3. Administradores
4. Los alumnos podrán:
5. Matricularse
6. Pagar cursos
7. Finalizar cursos
8. Recibir certificados
9. Además, el sistema deberá:
10. Registrar eventos
11. Enviar notificaciones
12. Controlar estados de matrículas

## Patrones obligatorios

**✅** **Singleton**

**Problema**

Todos los módulos deben registrar información en un único sistema de logs.

**Debes crear**

Logger

**Requisitos**

- Sólo puede existir una instancia.
- Debe tener:

log(String mensaje);

**Ejemplo**

\[INFO\] Alumno matriculado.

**✅** **Factory Method**

**Problema**

La academia tiene distintos tipos de usuarios.

**Debes crear**

UsuarioFactory

que permita crear:

Alumno

Profesor

Administrador

**Pista**

No permitas hacer:

new Alumno();

directamente desde Main.

**✅** **Builder**

**Problema**

Los cursos poseen muchos atributos.

Título

Profesor

Duración

Precio

Descripción

**Debes crear**

CursoBuilder

**Ejemplo esperado**

Curso curso =

   new CursoBuilder()

   .setTitulo(...)

   .setProfesor(...)

   .setPrecio(...)

   .build();

**✅** **Facade**

**Problema**

Matricular a un alumno implica varios pasos.

**Debes crear**

MatriculaFacade

que internamente realice:

Comprobar alumno

Comprobar curso

Registrar matrícula

Generar log

Desde Main sólo podrá utilizarse:

matriculaFacade.realizarMatricula();

**✅** **Observer**

**Problema**

Cuando un alumno finaliza un curso deben producirse varias acciones.

**Eventos**

Curso finalizado

**Observadores**

EmailObserver

 

AuditoriaObserver

DashboardObserver

**Cada observador hará algo distinto**

Por ejemplo:

Email enviado

Auditoría registrada

Dashboard actualizado

**✅** **Strategy**

**Problema**

La nota final puede calcularse de varias formas.

**Debes implementar**

CalculoExamenes

 

CalculoProyectoFinal

 

CalculoEvaluacionContinua

**Ejemplo**

curso.setStrategy(

   new CalculoExamenes());

**✅** **State**

**Problema**

Una matrícula pasa por varios estados.

**Estados obligatorios**

Pendiente

↓

Pagada

↓

Activa

 

↓

Finalizada

**Restricciones**

No debe utilizarse:

if(estado.equals(...))

ni

switch

La transición debe controlarse mediante objetos estado.

**✅** **Command**

**Problema**

Los administradores pueden ejecutar acciones.

**Debes crear**

CerrarCursoCommand

GenerarInformeCommand

ExportarPDFCommand

Todas deben implementar:

Command

**✅** **Decorator**

**Problema**

Los certificados pueden incluir opciones adicionales.

**Certificado básico**

Certificado

**Decoradores**

FirmaDigitalDecorator

CodigoQRDecorator

LogoDecorator

**Ejemplo**

Certificado certificado =

   new CodigoQRDecorator(

   new FirmaDigitalDecorator(

   new CertificadoBasico()

   )

   );

**✅** **Proxy**

**Problema**

Las notas sólo pueden consultarse con permisos adecuados.

**Debes crear**

NotaProxy

**Debe comprobar**

Alumno propietario

Profesor

Administrador

Si el usuario no tiene permisos:

Acceso denegado

**Estructura mínima sugerida**

erp

 

├── usuarios

│

├── cursos

│

├── matriculas

│

├── certificados

│

├── logs

│

├── singleton

│

├── factory

│

├── builder

│

├── facade

│

├── observer

│

├── strategy

│

├── state

│

├── command

│

├── decorator

│

└── proxy

**Escenario de prueba final**

En Main debes demostrar lo siguiente:

**Paso 1**

Crear usuarios mediante Factory.

**Paso 2**

Crear un curso mediante Builder.

**Paso 3**

Matricular un alumno utilizando Facade.

**Paso 4**

Cambiar el estado de la matrícula:

Pendiente

↓

Pagada

↓

Activa

↓

Finalizada

**Paso 5**

Cuando finalice el curso:

Observer

debe notificar:

Email

Auditoría

Dashboard

 

**Paso 6**

Generar un certificado:

Certificado

\+

Firma Digital

\+

Código QR

utilizando Decorator.

**Paso 7**

Intentar consultar una nota desde un usuario sin permisos.

Debe actuar:

Proxy

**Paso 8**

Ejecutar un comando administrativo:

GenerarInformeCommand

<a id="inventario"></a>Inventario de fuentes y verificación

Se revisaron 167 archivos .java y se localizaron 41 clases de entrada. El inventario incluye las fuentes auxiliares, aunque algunas declaran varios tipos. Los comentarios del proyecto se contrastaron con el código que se ejecuta. Los nombres se conservan según las declaraciones del proyecto.

| **Paquete** | **Clases de entrada** | **Archivos Java del paquete** |
| --- | --- | --- |
| abstractfactory | abstractfactory1, abstractfactory2, abstractfactory3 | abstractfactory1.java, abstractfactory2.java, abstractfactory3.java |
| adapter | Main | CelsiusTemperature.java, CelsiusToFahrenheitConverter.java, Main.java, TemperatureAdapter.java, TemperatureConverter.java |
| adapter2 | Main | DistanciaAdapter.java, DistanciaConverter.java, Kilometros.java, KmAMillasConverter.java, Main.java |
| AdapterBásico | Main | Circulo.java, CirculoAdapter.java, Cuadrado.java, Forma.java, Main.java |
| builder | MainBuilder | Cocina.java, MainBuilder.java, Pizza.java, PizzaBarbacoa.java, PizzaBuilder.java, PizzaHawaianaBuilder.java, PizzaVerduras.java |
| builder1 | BuilderMain1 | BuilderMain1.java, ProductBuilder.java, Producto.java |
| builderpizza | MainSimplificado | MainSimplificado.java, Pizza.java |
| builderVideojuegos | BuilderMain1 | BuilderMain1.java, ProductBuilder.java, Producto.java |
| command | Main | Command.java, Light.java, LightOffCommand.java, LightOnCommand.java, Main.java, RemoteControl.java |
| Composite | Main | Archivo.java, Componente.java, Directorio.java, Main.java |
| decorator | Main | Main.java, Mensaje.java, MensajeBasico.java, MensajeConEncabezado.java, MensajeConPieDePagina.java, MensajeConResumen.java |
| decorator0 | Main | Main.java, Mensaje.java, MensajeBasico.java, MensajeConEncabezado.java, MensajeConPiePagina.java |
| decorator2 | Main | Compra.java, CompraBasica.java, CompraConExtras.java, Main.java |
| Facade | Main | AccountFacade.java, CheckingAccount.java, InvestmentAccount.java, Main.java, SavingsAccount.java |
| facadebasico | Main | AireAcondicionado.java, BombaCombustible.java, FacadeAuto.java, Main.java, Motor.java |
| facadebasicoPortatil | Main | FacadePortatil.java, IniciarWindows.java, Main.java, Portatil.java, Ventilador.java |
| factorymethod | MainFactoryMethod | Electrodomestico.java, Fabrica.java, FabricaElectrodomestico.java, FabricaRopa.java, FabricaVehiculo.java, MainFactoryMethod.java, Producto.java, Ropa.java, Vehiculo.java |
| factorymethod2 | FactoryMethod1, FactoryMethod2 | FactoryMethod1.java, FactoryMethod2.java |
| factorymethod3 | FactoryMethod2 | FactoryMethod2.java |
| factorymethod4 | MainFactoryMethod | Electrodomestico.java, Fabrica.java, FabricaElectrodomestico.java, FabricaOrdenadores.java, FabricaRopa.java, MainFactoryMethod.java, Ordenadores.java, Producto.java, Ropa.java |
| factoryMethodPersona | MainFactoryMethod | Fabrica.java, FabricaProfesor.java, MainFactoryMethod.java, Persona.java, Profesor.java |
| observable3 | Main | CanalYoutube.java, Main.java, Observer.java, Usuario.java |
| observer | Main | BarraEstado.java, Main.java, Observer.java, SistemaVentaProductos.java |
| observer2 | Main | Credito.java, Main.java, Observer.java, Usuario.java |
| observer3 | Main | Main.java, Observer.java, SensorTemperatura.java, Usuario.java |
| prototype | MainOrdenador | MainOrdenador.java, Ordenador.java, OrdenadorSobremesa.java, OrdenadorSobremesa2.java |
| prototype1 | MainPersona | MainPersona.java, Persona.java |
| prototypebasico | MainOrdenador | MainOrdenador.java, Ordenador.java, OrdenadorSobremesa.java |
| protoypoalumno | App | App.java, Coche.java, Vehiculo.java |
| proxy | Main | Documento.java, DocumentoReal.java, Main.java, ProxyDocumento.java |
| singleton | EjercicioSinSingleton, Singleton1 | EjercicioSinSingleton.java, Singleton1.java |
| state | Main | Estado.java, EstadoConMoneda.java, EstadoDispensando.java, EstadoSinMoneda.java, Main.java, MaquinaExpendedora.java |
| strategy | Main | ContextoPago.java, EstrategiaPago.java, Main.java, PagoCredito.java, PagoPayPal.java |
| strategy2 | Main | BitcoinPayment.java, CreditCardPayment.java, Main.java, PayPalPayment.java, PaymentContext.java, PaymentStrategy.java |
| strategy3 | Main | EstrategiaPago.java, Main.java, PagoCredito.java, PagoPayPal.java, PaymentContext.java |
| template | Main | BebidaConCafeina.java, Cafe.java, Main.java, Te.java |
| template2 | Main | BebidaAlcoholica.java, BebidaConCafeina.java, BebidaSinCafeina.java, BrugalNaranja.java, Cafe.java, Main.java, Roiboo.java, Te.java |

Los 167 archivos compilaron juntos con OpenJDK 21 y se ejecutaron los 41 puntos de entrada. Eclipse declara cumplimiento y destino Java 21. Su archivo .classpath referencia un JDK con nombre local jdk-23. Si Eclipse marca ese contenedor como ausente, selecciona un JDK instalado compatible y conserva el nivel del proyecto en 21.

La comprobación se hizo desde consola. Queda pendiente reproducirla en la instalación de Eclipse del aula. En las transcripciones de salida se han omitido identificadores de pago, una dirección de correo y un inciso personal. En Singleton los sufijos de identidad son propios de la ejecución registrada.
