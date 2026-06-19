package com.example.demo.model;

public class CriterioTarifaTemporalClimatico implements CriterioTarifa {

    private CriterioTarifa criterioBase;

    public CriterioTarifaTemporalClimatico() {
        this.criterioBase = new CriterioTarifaEstandar();
    }

    @Override
    public double calcularImporte(int minutosTranscurridos) {

        double costoBase =
                criterioBase.calcularImporte(minutosTranscurridos);

        return costoBase + 150;
    }
}