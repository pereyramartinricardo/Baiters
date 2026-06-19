package com.example.demo.model;

public class EnEspera implements EstadoVehiculo {

    @Override
    public void iniciarViaje(VehiculoAbs vehiculo) {
        vehiculo.setEstado(new EnViaje());
    }

    @Override
    public void finalizarViaje(VehiculoAbs vehiculo) {
        throw new IllegalStateException(
                "El vehículo no está en viaje."
        );
    }

    @Override
    public void enviarAReparacion(VehiculoAbs vehiculo) {
        vehiculo.setEstado(new EnReparacion());
    }

    @Override
    public String getNombre() {
        return "En Espera";
    }
}