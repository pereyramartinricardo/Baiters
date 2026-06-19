package com.example.demo.model;

public interface EstadoVehiculo {

    void iniciarViaje(VehiculoAbs vehiculo);

    void finalizarViaje(VehiculoAbs vehiculo);

    void enviarAReparacion(VehiculoAbs vehiculo);

    String getNombre();
}