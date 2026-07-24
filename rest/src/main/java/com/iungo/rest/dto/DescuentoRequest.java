package com.iungo.rest.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

/**
 * Cuerpo JSON esperado en el POST /api/descuento
 * Ejemplo:
 * {
 *   "precio": 250.0,
 *   "porcentajeDescuento": 15
 * }
 */
public class DescuentoRequest {

    @NotNull(message = "precio es obligatorio")
    @DecimalMin(value = "0.0", message = "precio no puede ser negativo")
    private Double precio;

    @NotNull(message = "porcentajeDescuento es obligatorio")
    @Min(value = 0, message = "porcentajeDescuento debe ser >= 0")
    @Max(value = 100, message = "porcentajeDescuento debe ser <= 100")
    private Double porcentajeDescuento;

    public DescuentoRequest() {
    }

    public DescuentoRequest(Double precio, Double porcentajeDescuento) {
        this.precio = precio;
        this.porcentajeDescuento = porcentajeDescuento;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public Double getPorcentajeDescuento() {
        return porcentajeDescuento;
    }

    public void setPorcentajeDescuento(Double porcentajeDescuento) {
        this.porcentajeDescuento = porcentajeDescuento;
    }

}
