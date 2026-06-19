package com.example.demo.model;

public class EnViaje implements EstadoVehiculo {

    @Override
    public void iniciarViaje(VehiculoAbs vehiculo) {
        throw new IllegalStateException(
                "El vehículo ya se encuentra en viaje."
        );
    }

    @Override
    public void finalizarViaje(VehiculoAbs vehiculo) {
        vehiculo.setEstado(new EnEspera());
    }

    @Override
    public void enviarAReparacion(VehiculoAbs vehiculo) {
        throw new IllegalStateException(
                "No se puede enviar a reparación un vehículo en viaje."
        );
    }

    @Override
    public String getNombre() {
        return "En Viaje";
    }
}