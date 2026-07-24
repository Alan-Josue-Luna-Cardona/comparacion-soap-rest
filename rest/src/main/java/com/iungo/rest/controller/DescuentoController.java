package com.iungo.rest.controller;

import com.iungo.rest.dto.DescuentoRequest;
import com.iungo.rest.dto.DescuentoResponse;
import com.iungo.rest.service.DescuentoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Version REST de la misma operacion expuesta por SOAP.
 *
 * POST /api/descuento
 * Body:  { "precio": 250.0, "porcentajeDescuento": 15 }
 * 200:   { "precioOriginal":250.0,"porcentajeDescuento":15.0,"montoDescuento":37.5,"precioFinal":212.5 }
 * 400:   si el body no cumple las validaciones (precio negativo, porcentaje fuera de 0-100, etc.)
 */
@RestController
@RequestMapping("/api/descuento")
public class DescuentoController {

    private final DescuentoService descuentoService;

    public DescuentoController(DescuentoService descuentoService) {
        this.descuentoService = descuentoService;
    }

    @PostMapping
    public ResponseEntity<DescuentoResponse> calcular(@Valid @RequestBody DescuentoRequest request) {
        DescuentoResponse response = descuentoService.calcular(request);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

}
