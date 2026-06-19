package com.example.demo.model;

public class CriterioTarifaEstandar implements CriterioTarifa {

    private static final double TARIFA_POR_MINUTO = 25.0;

    @Override
    public double calcularImporte(int minutosTranscurridos) {
        return minutosTranscurridos * TARIFA_POR_MINUTO;
    }
}