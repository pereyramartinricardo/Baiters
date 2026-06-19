package com.example.demo.model;

import java.util.UUID;
import lombok.Getter;
import lombok.ToString;

@Getter
@ToString
public abstract class UsuarioAbs {

    private UUID id;
    private String nombre;

    public UsuarioAbs(UUID id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public abstract double calcularCosto(int minutosTranscurridos);

}