package com.iungo.rest.service;

import com.iungo.rest.dto.DescuentoRequest;
import com.iungo.rest.dto.DescuentoResponse;
import org.springframework.stereotype.Service;

@Service
public class DescuentoService {

    public DescuentoResponse calcular(DescuentoRequest request) {
        double precio = request.getPrecio();
        double porcentaje = request.getPorcentajeDescuento();

        double montoDescuento = precio * (porcentaje / 100.0);
        double precioFinal = precio - montoDescuento;

        return new DescuentoResponse(precio, porcentaje, montoDescuento, precioFinal);
    }

}
