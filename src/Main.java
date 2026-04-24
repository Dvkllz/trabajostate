public class Main {
    public static void main(String[] args) {
        System.out.println("--- Ingreso de Nuevo Vehículo por Garantía ---");
        Vehiculo miVehiculo = new Vehiculo();

        // Intentos de saltar pasos (el patrón State lo impide)
        miVehiculo.reparar();
        miVehiculo.entregar();

        System.out.println("\n--- Flujo Correcto ---");
        miVehiculo.diagnosticar(); // Pasa a Diagnóstico
        miVehiculo.reparar();      // Pasa a Reparación
        miVehiculo.entregar();     // Pasa a Entregado

        System.out.println("\n--- Intento de modificación post-entrega ---");
        miVehiculo.reparar();      // Imprime error de proceso cerrado
    }
}