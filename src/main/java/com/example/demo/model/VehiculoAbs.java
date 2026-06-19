package com.example.demo.model;

import lombok.Getter;
import lombok.ToString;

@Getter
@ToString

public abstract class VehiculoAbs {

    private final String patente;
    private int bateria;
    private double tarifa;

    private EstadoVehiculo estado;

    public VehiculoAbs(String patente, int bateria, double tarifa) {
        this.patente = patente;
        this.bateria = bateria;
        this.tarifa = tarifa;
        this.estado = new EnEspera();
    }

    public EstadoVehiculo getEstado() {
        return estado;
    }

    public void setEstado(EstadoVehiculo estado) {
        this.estado = estado;
    }

    public void iniciarViaje() {
        estado.iniciarViaje(this);
    }

    public void finalizarViaje() {
        estado.finalizarViaje(this);
    }

    public void enviarAReparacion() {
        estado.enviarAReparacion(this);
    }

    public String obtenerEstadoActual() {
        return estado.getNombre();
    }
}