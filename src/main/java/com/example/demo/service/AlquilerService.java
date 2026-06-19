package com.example.demo.service;

import com.example.demo.dto.DesbloqueoRequestDTO;
import com.example.demo.dto.DesbloqueoResponseDTO;
import com.example.demo.exception.BateriaInsuficiente;
import com.example.demo.exception.VehiculoNoEncontrado;
import com.example.demo.model.*;
import com.example.demo.payment.ProcesadorPago;
import com.example.demo.payment.ProcesadorPagoFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
public class AlquilerService {

    private final List<EstacionAnclaje> estaciones = new ArrayList<>();
    private final List<UsuarioAbs> usuarios = new ArrayList<>();

    // Búsqueda instantánea por patente
    private final Map<String, VehiculoAbs> vehiculosPorPatente =
            new HashMap<>();

    private final ProcesadorPagoFactory pagoFactory;

    public AlquilerService(ProcesadorPagoFactory pagoFactory) {
        this.pagoFactory = pagoFactory;
    }

    public DesbloqueoResponseDTO procesarDesbloqueo(
            DesbloqueoRequestDTO request) {

        UsuarioAbs usuario =
                buscarUsuarioPorId(request.getIdUsuario());

        if (usuario == null) {
            throw new RuntimeException(
                    "Usuario no registrado en el sistema."
            );
        }

        VehiculoAbs vehiculo =
                buscarVehiculoPorPatente(request.getPatente());

        if (vehiculo == null) {
            throw new VehiculoNoEncontrado(
                    request.getPatente()
            );
        }

        if (vehiculo.getBateria() < 15) {
            throw new BateriaInsuficiente(
                    request.getPatente()
            );
        }
        
        vehiculo.iniciarViaje();

        double importeFinal = vehiculo.getTarifa();

        if (usuario instanceof UsuarioPrem) {
            importeFinal *= 0.85;
        }

        ProcesadorPago procesadorPago =
                pagoFactory.obtenerProcesador(
                        request.getMetodoPago());

        procesadorPago.procesarCobro(importeFinal);

        return new DesbloqueoResponseDTO(
                vehiculo.getPatente(),
                importeFinal,
                "Desbloqueo exitoso."
        );
    }

    // BÚSQUEDA O(1)

    private VehiculoAbs buscarVehiculoPorPatente(
            String patente) {

        return vehiculosPorPatente.get(
                patente.toUpperCase()
        );
    }

    // BÚSQUEDA DE USUARIO

    private UsuarioAbs buscarUsuarioPorId(
            UUID idUsuario) {

        for (UsuarioAbs usuario : usuarios) {

            if (usuario.getId().equals(idUsuario)) {
                return usuario;
            }
        }

        return null;
    }

    // REGISTRO DE VEHÍCULOS

    public void registrarVehiculo(
            VehiculoAbs vehiculo) {

        vehiculosPorPatente.put(
                vehiculo.getPatente().toUpperCase(),
                vehiculo
        );
    }
}
