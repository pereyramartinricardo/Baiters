package com.example.demo.model;

import java.util.UUID;
import lombok.Getter;
import lombok.ToString;

@Getter
@ToString

public class UsuarioEstandar extends UsuarioAbs {

    private TipoPago tipoPago;
    private double saldo;

    private CriterioTarifa criterioTarifa;

    public UsuarioEstandar(
            UUID id,
            String nombre,
            TipoPago tipoPago,
            double saldo) {

        super(id, nombre);

        this.tipoPago = tipoPago;
        this.saldo = saldo;
        this.criterioTarifa = new CriterioTarifaEstandar();
    }

    @Override
    public double calcularCosto(int minutosTranscurridos) {
        return criterioTarifa.calcularImporte(minutosTranscurridos);
    }

    public void descontarSaldo(double importe) {

        if (saldo < importe) {
            throw new RuntimeException("Saldo insuficiente.");
        }

        saldo -= importe;
    }
}   