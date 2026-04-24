# Patrón de Diseño State - Gestión de Garantía Automotriz

Este repositorio contiene la implementación práctica del Patrón de Diseño de Comportamiento "State" (Estado), aplicado a un caso de estudio real: el proceso de gestión de garantía de un vehículo en un taller de concesionario.

## Descripción del Proyecto

El sistema simula las distintas fases por las que pasa un automóvil al ingresar por fallas técnicas. El patrón State se utiliza para controlar estrictamente las acciones permitidas dependiendo de la etapa actual del proceso, evitando el uso de condicionales complejos y respetando el Principio de Responsabilidad Única (SRP) y el Principio de Abierto/Cerrado (OCP).

Los estados definidos en el flujo son:
1. Recepción
2. Diagnóstico
3. Reparación
4. Entregado

Cada estado encapsula su propia lógica, impidiendo que el usuario salte pasos (por ejemplo, intentar reparar un vehículo sin un diagnóstico previo).

## Tecnologías Utilizadas

* **Backend:** Java (Lógica pura del patrón de diseño).
* **Frontend:** HTML5, CSS3 y Vanilla JavaScript (Manipulación directa del DOM sin dependencias, frameworks, ni métodos de arreglos restringidos).
* **Entorno de Desarrollo:** IntelliJ IDEA.

## Estructura del Código

* `EstadoGarantia.java`: Interfaz principal que define los métodos `diagnosticar()`, `reparar()` y `entregar()`.
* `RecepcionState.java` / `DiagnosticoState.java` / `ReparacionState.java` / `EntregadoState.java`: Clases concretas que implementan la interfaz y manejan las transiciones.
* `Vehiculo.java`: Clase de contexto que mantiene el estado actual y delega las acciones.
* `Main.java`: Clase de prueba para la ejecución en consola.
* `index.html`: Interfaz gráfica interactiva para el usuario final.

## Contexto Académico

* **Institución:** Universidad Cooperativa de Colombia
* **Curso:** Patrones de Software
* **Semestre:** Cuarto
* **Docente:** Jhonatan Andres Mideros Narvaez
* **Desarrollado por:** josué David Guerrero Vélez
