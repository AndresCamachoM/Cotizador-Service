package com.microservicios.Cotizador_Service.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class CotizacionPeticion {

    private String tipoVehiculo;
    private double distancia;
}