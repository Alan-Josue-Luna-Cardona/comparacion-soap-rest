package com.iungo.soap.service;

import com.iungo.soap.model.CalcularDescuentoRequest;
import com.iungo.soap.model.CalcularDescuentoResponse;
import org.springframework.stereotype.Service;

/**
 * Contiene la unica operacion de negocio del proyecto: calcular el precio
 * final de un producto aplicando un porcentaje de descuento.
 *
 * Nota: com.iungo.soap.model.* son clases generadas automaticamente por el
 * plugin jaxb2-maven-plugin a partir de descuento.xsd durante "mvn compile".
 * No existen en el codigo fuente hasta que se ejecuta el build.
 */
@Service
public class DescuentoService {

    public CalcularDescuentoResponse calcular(CalcularDescuentoRequest request) {
        double precio = request.getPrecio();
        double porcentaje = request.getPorcentajeDescuento();

        if (precio < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        if (porcentaje < 0 || porcentaje > 100) {
            throw new IllegalArgumentException("El porcentaje debe estar entre 0 y 100");
        }

        double montoDescuento = precio * (porcentaje / 100.0);
        double precioFinal = precio - montoDescuento;

        CalcularDescuentoResponse response = new CalcularDescuentoResponse();
        response.setPrecioOriginal(precio);
        response.setPorcentajeDescuento(porcentaje);
        response.setMontoDescuento(montoDescuento);
        response.setPrecioFinal(precioFinal);
        return response;
    }

}
