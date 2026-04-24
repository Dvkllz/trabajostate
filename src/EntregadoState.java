public class EntregadoState implements EstadoGarantia {
    @Override
    public void diagnosticar(Vehiculo vehiculo) {
        System.out.println("Proceso cerrado: El vehículo ya fue entregado al propietario.");
    }

    @Override
    public void reparar(Vehiculo vehiculo) {
        System.out.println("Proceso cerrado: El vehículo ya fue entregado al propietario.");
    }

    @Override
    public void entregar(Vehiculo vehiculo) {
        System.out.println("El vehículo ya se encuentra en manos del cliente.");
    }
}