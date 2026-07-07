package com.microservicios.Cotizador_Service.controller;

import com.microservicios.Cotizador_Service.dto.CotizacionPeticion;
import com.microservicios.Cotizador_Service.dto.CotizacionRespuesta;
import com.microservicios.Cotizador_Service.service.CotizadorService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cotizaciones")
public class CotizadorController {

    private final CotizadorService service;

    public CotizadorController(CotizadorService service) {
        this.service = service;
    }

    @PostMapping
    public CotizacionRespuesta calcularCosto(@RequestBody CotizacionPeticion request) {
        return service.calcularCosto(request);
    }
}