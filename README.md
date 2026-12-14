LlanquihueTour

👤 Autor del proyecto

Nombre completo: Javier Navarrete
Carrera: Ingeniería en Informática
Sede: San Joaquin

📘 Descripción general del sistema

Este proyecto corresponde al desarrollo de un sistema orientado a objetos en Java para la agencia de turismo Llanquihue Tour.
Su objetivo es organizar y representar la información de las personas relacionadas con la agencia, utilizando clases que permiten almacenar datos personales, direcciones e información de los empleados.
Durante su desarrollo se aplicaron conceptos fundamentales de programación orientada a objetos, como encapsulamiento, composición y herencia.

🧱 Estructura del proyecto

LlanquihueTour/
└── src/
├── app/
│   └── Main.java
│
├── model/
│   ├── Direccion.java
│   ├── Persona.java
│   ├── Empleado.java
│   ├── Registrable.java
│   ├── GuiaTuristico.java
│   └── Vehiculo.java
│
├── service/
│   └── PersonaService.java
│
├── util/
│   └── ArchivoUtil.java
│
├── data/
│   └── GestorEntidades.java
│
└── ui/
└── MenuPrincipal.java


Descripción de las clases

- Direccion: almacena calle, número, comuna y región.
- Persona: almacena nombre, RUT, correo, teléfono y dirección.
- Empleado: hereda de Persona y agrega cargo y sueldo.
- Main: crea los objetos y muestra sus datos en consola.
- Registrable: interfaz que establece el método mostrarResumen() para las clases que necesitan mostrar información.
- GuiaTuristico: hereda de Empleado y agrega la especialidad del guía turístico.
- Vehiculo: almacena patente, marca, modelo y año del vehículo.
- PersonaService: permite administrar personas, cargarlas en listas, buscar registros y validar información.
- ArchivoUtil: permite leer información desde archivos de texto.
- GestorEntidades: administra las entidades registradas mediante un ArrayList, permitiendo agregar y mostrar guías turísticos y vehículos.
- MenuPrincipal: muestra el menú interactivo mediante JOptionPane y permite registrar guías turísticos, vehículos y visualizar las entidades ingresadas.

⚙️ Instrucciones para ejecutar el proyecto

Clonar el repositorio desde GitHub.
Abrir el proyecto en IntelliJ IDEA.
Abrir Main.java, ubicado en el paquete app.
Ejecutar el método main.
Revisar los resultados en la consola.

🛠️ Tecnologías utilizadas

Java
IntelliJ IDEA
Git
GitHub

📌 Conceptos aplicados

Encapsulamiento (private)
Constructores
Getters y Setters
Composición
Herencia
Método toString()
Interfaces (Registrable)
Implements
Polimorfismo
Sobreescritura de metodos (@override)
Uso de ArrayList
Instanceof
JOptinePane
Menu Interactivo
Registro y visualizacion de guias turisticos y vehiculos

🔗 Repositorio

https://github.com/javnavarretel-commits/LlanquihueTour

## 🎥 Video explicativo

[Ver presentación de LlanquihueTour] (video/Presentacion_LlanquihueTour.mp4)