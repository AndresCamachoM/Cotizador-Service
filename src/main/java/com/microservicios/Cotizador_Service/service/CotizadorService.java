package com.microservicios.Cotizador_Service.service;

import com.microservicios.Cotizador_Service.dto.CotizacionPeticion;
import com.microservicios.Cotizador_Service.dto.CotizacionRespuesta;
import org.springframework.stereotype.Service;

@Service
public class CotizadorService {

    public CotizacionRespuesta calcularCosto(CotizacionPeticion request) {

        double costoPorKm;

        switch (request.getTipoVehiculo().toUpperCase()) {

            case "AUTO":
                costoPorKm = 150;
                break;

            case "MOTO":
                costoPorKm = 100;
                break;

            case "ELECTRICO":
                costoPorKm = 50;
                break;

            default:
                throw new IllegalArgumentException("Tipo de vehículo no válido.");
        }

        double costo = request.getDistancia() * costoPorKm;

        CotizacionRespuesta response = new CotizacionRespuesta();

        response.setTipoVehiculo(request.getTipoVehiculo());
        response.setDistancia(request.getDistancia());
        response.setCosto(costo);

        return response;
    }
}