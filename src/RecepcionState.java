public class RecepcionState implements EstadoGarantia {
    @Override
    public void diagnosticar(Vehiculo vehiculo) {
        System.out.println("Iniciando el diagnóstico del vehículo. Identificando fallas...");
        vehiculo.setEstado(new DiagnosticoState());
    }

    @Override
    public void reparar(Vehiculo vehiculo) {
        System.out.println("Error: No se puede reparar un vehículo sin un diagnóstico previo.");
    }

    @Override
    public void entregar(Vehiculo vehiculo) {
        System.out.println("Error: El vehículo acaba de ingresar, no puede ser entregado.");
    }
}