# Comparación SOAP vs REST — Calcular Descuento

Proyecto académico que implementa **la misma operación de negocio** —calcular
el precio final de un producto aplicando un porcentaje de descuento— usando
dos estilos de servicios distintos:

- **SOAP**, contract-first, con Spring-WS (contrato en XSD, WSDL generado automáticamente).
- **REST**, con Spring Boot (JSON sobre HTTP).

Operación: `calcularDescuento(precio, porcentajeDescuento) -> precioFinal`

---

## 1. Requisitos del proyecto

- **Java 17** o superior (JDK).
- **Maven 3.8+** (el proyecto usa Maven, con estructura multi-módulo).
- Conexión a internet la primera vez que se compile (Maven descarga las
  dependencias de Spring Boot / Spring-WS desde Maven Central).
- Opcional para pruebas: [Postman](https://www.postman.com/), [SoapUI](https://www.soapui.org/)
  o `curl` (ya viene instalado en la mayoría de sistemas Linux/Mac; en Windows
  se puede usar Git Bash o `curl.exe` desde PowerShell).

## 2. Estructura del proyecto

```
comparacion-soap-rest/
│
├── README.md
├── .gitignore
├── pom.xml                  <- POM padre (multi-módulo)
├── soap/                    <- Servicio SOAP (contract-first)
│   ├── pom.xml
│   └── src/main/
│       ├── java/com/iungo/soap/
│       │   ├── SoapApplication.java
│       │   ├── config/WebServiceConfig.java
│       │   ├── endpoint/DescuentoEndpoint.java
│       │   └── service/DescuentoService.java
│       └── resources/
│           ├── application.properties   (puerto 8081)
│           └── xsd/descuento.xsd        (contrato)
├── rest/                    <- Servicio REST
│   ├── pom.xml
│   └── src/main/
│       ├── java/com/iungo/rest/
│       │   ├── RestApplication.java
│       │   ├── controller/DescuentoController.java
│       │   ├── dto/DescuentoRequest.java
│       │   ├── dto/DescuentoResponse.java
│       │   ├── service/DescuentoService.java
│       │   └── exception/GlobalExceptionHandler.java
│       └── resources/
│           └── application.properties   (puerto 8080)
└── wsdl/
    └── servicio.wsdl        <- copia de referencia del WSDL (ver nota abajo)
```

> **Nota sobre el WSDL:** en el enfoque contract-first con Spring-WS, el
> archivo que se escribe a mano es el **XSD** (`soap/src/main/resources/xsd/descuento.xsd`).
> El **WSDL se genera automáticamente en tiempo de ejecución** a partir de ese
> XSD (ver `WebServiceConfig.java`). El archivo `wsdl/servicio.wsdl` es una
> copia de referencia con el mismo contenido que expone el servicio, incluida
> para que el WSDL quede documentado también como archivo estático. El WSDL
> "real" y siempre actualizado se obtiene con el servicio corriendo en:
> `http://localhost:8081/ws/descuento.wsdl`

## 3. Cómo ejecutar el proyecto

Cada servicio es una aplicación Spring Boot independiente (módulos separados
para poder correrlos al mismo tiempo, en puertos distintos).

### 3.1 Compilar todo (desde la raíz del repo)

```bash
mvn clean install
```

Esto compila ambos módulos. En el módulo `soap`, el plugin `jaxb2-maven-plugin`
genera automáticamente las clases Java (`CalcularDescuentoRequest`,
`CalcularDescuentoResponse`, etc.) a partir de `descuento.xsd` — por eso no
existen esas clases como código fuente escrito a mano, se generan en
`target/generated-sources` durante el build.

### 3.2 Levantar el servicio SOAP (puerto 8081)

```bash
cd soap
mvn spring-boot:run
```

WSDL disponible en: `http://localhost:8081/ws/descuento.wsdl`

### 3.3 Levantar el servicio REST (puerto 8080)

En otra terminal:

```bash
cd rest
mvn spring-boot:run
```

Endpoint disponible en: `http://localhost:8080/api/descuento`

---

## 4. Cómo consumir el servicio SOAP

### Opción A — `curl`

```bash
curl -X POST http://localhost:8081/ws \
  -H "Content-Type: text/xml;charset=UTF-8" \
  -d '<?xml version="1.0"?>
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                   xmlns:desc="http://iungo.com/soap/descuento">
   <soapenv:Header/>
   <soapenv:Body>
      <desc:calcularDescuentoRequest>
         <desc:precio>250.0</desc:precio>
         <desc:porcentajeDescuento>15</desc:porcentajeDescuento>
      </desc:calcularDescuentoRequest>
   </soapenv:Body>
</soapenv:Envelope>'
```

Respuesta esperada (resumida):

```xml
<SOAP-ENV:Envelope ...>
  <SOAP-ENV:Body>
    <ns2:calcularDescuentoResponse xmlns:ns2="http://iungo.com/soap/descuento">
      <ns2:precioOriginal>250.0</ns2:precioOriginal>
      <ns2:porcentajeDescuento>15.0</ns2:porcentajeDescuento>
      <ns2:montoDescuento>37.5</ns2:montoDescuento>
      <ns2:precioFinal>212.5</ns2:precioFinal>
    </ns2:calcularDescuentoResponse>
  </SOAP-ENV:Body>
</SOAP-ENV:Envelope>
```

### Opción B — SoapUI

1. `File > New SOAP Project`.
2. En "Initial WSDL" pegar: `http://localhost:8081/ws/descuento.wsdl`.
3. SoapUI genera automáticamente la petición de ejemplo (`calcularDescuento`).
4. Completar `precio` y `porcentajeDescuento`, y presionar ▶ (Submit request).

### Opción C — Postman

Postman puede importar el WSDL como colección (`Import > Link` con la URL del
WSDL), o se puede armar manualmente: método `POST`, URL `http://localhost:8081/ws`,
header `Content-Type: text/xml;charset=UTF-8`, y el mismo XML del ejemplo de `curl`
en el Body (raw).

---

## 5. Cómo consumir el servicio REST

### Opción A — `curl`

```bash
curl -X POST http://localhost:8080/api/descuento \
  -H "Content-Type: application/json" \
  -d '{"precio": 250.0, "porcentajeDescuento": 15}'
```

Respuesta esperada (200 OK):

```json
{
  "precioOriginal": 250.0,
  "porcentajeDescuento": 15.0,
  "montoDescuento": 37.5,
  "precioFinal": 212.5
}
```

Ejemplo de error de validación (400 Bad Request), porcentaje fuera de rango:

```bash
curl -X POST http://localhost:8080/api/descuento \
  -H "Content-Type: application/json" \
  -d '{"precio": 250.0, "porcentajeDescuento": 150}'
```

```json
{
  "status": 400,
  "error": "Solicitud invalida",
  "detalles": {
    "porcentajeDescuento": "porcentajeDescuento debe ser <= 100"
  }
}
```

### Opción B — Postman

1. Nueva petición `POST` a `http://localhost:8080/api/descuento`.
2. Pestaña `Body > raw > JSON`:
   ```json
   { "precio": 250.0, "porcentajeDescuento": 15 }
   ```
3. Enviar y verificar código `200 OK` y el JSON de respuesta.


---

## 6. Comparación entre SOAP y REST

Al implementar la misma operación con ambos enfoques, la diferencia más
notoria fue el nivel de formalidad: SOAP obliga a definir primero un contrato
estricto en XSD (tipos, mensajes, operación) y todo el mensaje viaja envuelto
en XML dentro de un `Envelope`, lo cual da mucha claridad sobre el formato
esperado pero implica más código de configuración (WSDL, binding, JAXB). REST
fue notablemente más rápido de implementar: un simple `@RestController` con
un DTO y un `@PostMapping` fue suficiente, aprovechando JSON, que es más
liviano y legible. En cuanto a cuándo usar cada uno, SOAP tendría sentido en
integraciones empresariales donde se requiere un contrato formal, seguridad
avanzada (WS-Security) o transacciones (por ejemplo, sistemas bancarios o de
gobierno que ya trabajan con SOAP); REST, en cambio, es la opción natural para
APIs públicas, aplicaciones web/móviles y microservicios modernos, donde se
prioriza simplicidad, ligereza y facilidad de consumo desde cualquier cliente
HTTP.

*(Este párrafo es un punto de partida — se recomienda ajustarlo con las
observaciones propias del grupo tras ejecutar y probar ambos servicios.)*

---

## 7. Referencia rápida: estructura del WSDL


- **`types`**: define, mediante un esquema XSD embebido, la estructura de los
  datos que viajan en los mensajes (equivalente a las "clases" o "modelos" del
  contrato).
- **`message`**: nombra cada mensaje de entrada/salida y lo asocia a un
  elemento definido en `types`.
- **`portType`**: define la(s) operación(es) del servicio como pares
  mensaje-entrada / mensaje-salida; es el contrato funcional, independiente
  del protocolo de transporte.
- **`binding`**: especifica cómo se transmiten esos mensajes en la práctica
  (protocolo SOAP sobre HTTP, estilo `document/literal`).
- **`service`**: agrupa uno o más `port` (binding + dirección física/URL) y
  le da nombre público al servicio, indicando dónde está desplegado.

---

