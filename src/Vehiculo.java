public class Vehiculo {
    private EstadoGarantia estadoActual;

    public Vehiculo() {
        // Todo vehículo ingresa en estado de recepción
        this.estadoActual = new RecepcionState();
    }

    public void setEstado(EstadoGarantia estado) {
        this.estadoActual = estado;
    }

    public void diagnosticar() {
        estadoActual.diagnosticar(this);
    }

    public void reparar() {
        estadoActual.reparar(this);
    }

    public void entregar() {
        estadoActual.entregar(this);
    }
}