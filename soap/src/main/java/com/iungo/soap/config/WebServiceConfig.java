package com.iungo.soap.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.ws.config.annotation.EnableWs;
import org.springframework.ws.config.annotation.WsConfigurerAdapter;
import org.springframework.ws.transport.http.MessageDispatcherServlet;
import org.springframework.ws.wsdl.wsdl11.DefaultWsdl11Definition;
import org.springframework.xml.xsd.SimpleXsdSchema;
import org.springframework.xml.xsd.XsdSchema;

/**
 * Configuracion central del servicio SOAP.
 *
 * - messageDispatcherServlet: registra el endpoint /ws/* que recibe los mensajes SOAP.
 * - defaultWsdl11Definition: genera automaticamente el WSDL a partir del XSD
 *   (enfoque contract-first). Queda disponible en http://localhost:8081/ws/descuento.wsdl
 * - descuentoSchema: carga el XSD que define el contrato (types del WSDL).
 */
@EnableWs
@Configuration
public class WebServiceConfig extends WsConfigurerAdapter {

    @Bean
    public ServletRegistrationBean<MessageDispatcherServlet> messageDispatcherServlet(
            ApplicationContext applicationContext) {
        MessageDispatcherServlet servlet = new MessageDispatcherServlet();
        servlet.setApplicationContext(applicationContext);
        servlet.setTransformWsdlLocations(true);
        return new ServletRegistrationBean<>(servlet, "/ws/*");
    }

    @Bean(name = "descuento")
    public DefaultWsdl11Definition defaultWsdl11Definition(@Autowired XsdSchema descuentoSchema) {
        DefaultWsdl11Definition wsdl11Definition = new DefaultWsdl11Definition();
        wsdl11Definition.setPortTypeName("DescuentoPort");
        wsdl11Definition.setLocationUri("/ws");
        wsdl11Definition.setTargetNamespace("http://iungo.com/soap/descuento");
        wsdl11Definition.setSchema(descuentoSchema);
        return wsdl11Definition;
    }

    @Bean
    public XsdSchema descuentoSchema() {
        return new SimpleXsdSchema(new ClassPathResource("xsd/descuento.xsd"));
    }

}
