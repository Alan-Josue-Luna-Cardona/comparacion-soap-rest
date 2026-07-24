package com.iungo.rest.dto;

/**
 * Respuesta JSON del POST /api/descuento
 */
public class DescuentoResponse {

    private double precioOriginal;
    private double porcentajeDescuento;
    private double montoDescuento;
    private double precioFinal;

    public DescuentoResponse() {
    }

    public DescuentoResponse(double precioOriginal, double porcentajeDescuento,
                              double montoDescuento, double precioFinal) {
        this.precioOriginal = precioOriginal;
        this.porcentajeDescuento = porcentajeDescuento;
        this.montoDescuento = montoDescuento;
        this.precioFinal = precioFinal;
    }

    public double getPrecioOriginal() {
        return precioOriginal;
    }

    public void setPrecioOriginal(double precioOriginal) {
        this.precioOriginal = precioOriginal;
    }

    public double getPorcentajeDescuento() {
        return porcentajeDescuento;
    }

    public void setPorcentajeDescuento(double porcentajeDescuento) {
        this.porcentajeDescuento = porcentajeDescuento;
    }

    public double getMontoDescuento() {
        return montoDescuento;
    }

    public void setMontoDescuento(double montoDescuento) {
        this.montoDescuento = montoDescuento;
    }

    public double getPrecioFinal() {
        return precioFinal;
    }

    public void setPrecioFinal(double precioFinal) {
        this.precioFinal = precioFinal;
    }

}
