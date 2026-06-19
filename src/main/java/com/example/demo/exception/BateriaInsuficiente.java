package com.example.demo.exception;

public class BateriaInsuficiente extends RuntimeException {

    public BateriaInsuficiente(String patente) {
        super("El vehículo con patente "
                + patente
                + " posee batería insuficiente.");
    }
}