public class DiagnosticoState implements EstadoGarantia {
    @Override
    public void diagnosticar(Vehiculo vehiculo) {
        System.out.println("El vehículo ya está en fase de diagnóstico.");
    }

    @Override
    public void reparar(Vehiculo vehiculo) {
        System.out.println("Diagnóstico completado. Ingresando el vehículo al área de reparación...");
        vehiculo.setEstado(new ReparacionState());
    }

    @Override
    public void entregar(Vehiculo vehiculo) {
        System.out.println("Error: El vehículo está desarmado por diagnóstico, no se puede entregar.");
    }
}