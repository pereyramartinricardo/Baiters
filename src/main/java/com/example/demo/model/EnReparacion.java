package com.example.demo.model;

public class EnReparacion implements EstadoVehiculo {

    @Override
    public void iniciarViaje(VehiculoAbs vehiculo) {
        throw new IllegalStateException(
                "No se puede iniciar un viaje. El vehículo está en reparación."
        );
    }

    @Override
    public void finalizarViaje(VehiculoAbs vehiculo) {
        throw new IllegalStateException(
                "El vehículo no está en viaje."
        );
    }

    @Override
    public void enviarAReparacion(VehiculoAbs vehiculo) {
        throw new IllegalStateException(
                "El vehículo ya se encuentra en reparación."
        );
    }

    @Override
    public String getNombre() {
        return "En Reparación";
    }
}