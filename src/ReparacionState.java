public class ReparacionState implements EstadoGarantia {
    @Override
    public void diagnosticar(Vehiculo vehiculo) {
        System.out.println("Error: El diagnóstico ya fue superado.");
    }

    @Override
    public void reparar(Vehiculo vehiculo) {
        System.out.println("El vehículo ya se encuentra en proceso de reparación.");
    }

    @Override
    public void entregar(Vehiculo vehiculo) {
        System.out.println("Reparación finalizada. El vehículo ha sido lavado y está listo para entrega.");
        vehiculo.setEstado(new EntregadoState());
    }
}