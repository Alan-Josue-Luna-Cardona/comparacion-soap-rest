package com.iungo.soap.endpoint;

import com.iungo.soap.model.CalcularDescuentoRequest;
import com.iungo.soap.model.CalcularDescuentoResponse;
import com.iungo.soap.service.DescuentoService;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

/**
 * Endpoint SOAP. Spring-WS enruta el mensaje entrante segun el namespace
 * y el nombre del elemento raiz (localPart) definidos en el XSD,
 * y lo entrega ya convertido a objeto Java (gracias a JAXB).
 */
@Endpoint
public class DescuentoEndpoint {

    private static final String NAMESPACE_URI = "http://iungo.com/soap/descuento";

    private final DescuentoService descuentoService;

    public DescuentoEndpoint(DescuentoService descuentoService) {
        this.descuentoService = descuentoService;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "calcularDescuentoRequest")
    @ResponsePayload
    public CalcularDescuentoResponse calcularDescuento(@RequestPayload CalcularDescuentoRequest request) {
        return descuentoService.calcular(request);
    }

}
