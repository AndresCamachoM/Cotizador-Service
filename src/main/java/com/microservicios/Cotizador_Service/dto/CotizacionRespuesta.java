package com.microservicios.Cotizador_Service.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class CotizacionRespuesta {
    private String tipoVehiculo;
    private double distancia;
    private double costo;
}
