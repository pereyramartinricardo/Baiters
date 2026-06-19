package com.example.demo.model;

public class CriterioTarifaHoraPico implements CriterioTarifa {

    private static final double TARIFA_POR_MINUTO = 25.0;
    private static final double RECARGO = 0.40;

    @Override
    public double calcularImporte(int minutosTranscurridos) {

        double costoBase = minutosTranscurridos * TARIFA_POR_MINUTO;

        return costoBase + (costoBase * RECARGO);
    }
}