# AgenciaLlanquihueTour

## Descripción

Este proyecto corresponde a la Evaluación Final Transversal de la asignatura Desarrollo Orientado a Objetos I.

El sistema simula la administración de una agencia de turismo, permitiendo registrar pasajeros, administrar paquetes turísticos y gestionar reservas mediante una interfaz gráfica desarrollada en Java Swing.

La información se almacena en archivos de texto, permitiendo mantener los datos incluso después de cerrar el programa.

---

## Funcionalidades

El sistema permite:

- Registrar pasajeros.
- Buscar y modificar pasajeros.
- Registrar reservas.
- Modificar reservas.
- Modificar paquetes turísticos.
- Asignar automáticamente un guía según el idioma del pasajero.
- Actualizar automáticamente los cupos disponibles.
- Validar datos ingresados.
- Manejar excepciones personalizadas.
- Leer y guardar información en archivos .txt.

---

## Principios de Programación Orientada a Objetos aplicados

Durante el desarrollo del proyecto se utilizaron los siguientes conceptos:

- Encapsulamiento.
- Herencia.
- Polimorfismo.
- Composición.
- Interfaces.
- Sobreescritura de métodos.
- Manejo de excepciones.
- Colecciones (ArrayList).

---

## Organización del proyecto

El proyecto está organizado en distintos paquetes:

- app
- data
- exceptions
- gui
- interfaces
- model
- service
- utils

---

## Clases principales

### Persona

Clase base utilizada para representar personas dentro del sistema.

### Pasajero

Representa a un pasajero que puede realizar reservas.

### GuiaLocal

Representa a un guía turístico disponible según idioma.

### Direccion

Almacena la dirección de una persona.

### PaqueteTuristico

Contiene toda la información de un paquete turístico.

### Itinerario

Representa el recorrido y horario del paquete.

### Reserva

Representa una reserva realizada por un pasajero.

### GestorAgencia

Administra las colecciones y la lógica principal del sistema.

### LectorArchivos

Carga la información desde archivos de texto.

### EscritorArchivos

Guarda los cambios realizados en los archivos de texto.

---

## Tecnologías utilizadas

- Java
- Java Swing
- IntelliJ IDEA
- Git
- GitHub

---

## Cómo ejecutar

1. Abrir el proyecto en IntelliJ IDEA.
2. Ejecutar la clase Main.
3. Utilizar la interfaz para administrar pasajeros, paquetes y reservas.

---

## Autor

Eduardo Riveros
Analista Programador
Duoc UC