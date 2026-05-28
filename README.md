# SETI Technical Lead — ACME Envío de Pedidos

## Descripción

API REST que actúa como puente hacia un servicio SOAP para el ciclo de abastecimiento de ACME.
Recibe pedidos en JSON, los transforma a XML (SOAP), los envía al servicio externo y retorna la respuesta en JSON.

> **Nota:**
> El servicio `soap-mock` (api-node) **no hace parte de los requisitos de la prueba técnica**.
> La prueba incluía el endpoint `https://run.mocky.io/v3/19217075-6d4e-4818-98bc-416d1feb7b84`,
> sin embargo dicho endpoint no se encontraba disponible (fue confirmado desde el inicio de la prueba).
> Por esta razón se implementó un mock local con Node.js que simula el comportamiento del servicio externo.

---

## Servicios

| Servicio      | Puerto | Descripción                                           |
|---------------|--------|-------------------------------------------------------|
| `api-bridge`  | 8080   | API REST Spring Boot                                  |
| `soap-mock`   | —      | Mock SOAP (Node.js, red interna) — éxito/fallo aleatorio |

---

## Levantar con Docker

```bash
docker-compose up --build
```

Detener:

```bash
docker-compose down
```

---

## Swagger UI

```
http://localhost:8080/swagger-ui.html
```

---

## Ejemplo de petición

`POST http://localhost:8080/api/v1/pedidos/enviar`

```json
{
  "enviarPedido": {
    "numPedido": "75630275",
    "cantidadPedido": "1",
    "codigoEAN": "00110000765191002104587",
    "nombreProducto": "Armario INVAL",
    "numDocumento": "1113987400",
    "direccion": "CR 72B 45 12 APT 301"
  }
}
```

Respuesta exitosa:

```json
{
  "enviarPedidoRespuesta": {
    "codigoEnvio": "80375472",
    "estado": "Entregado exitosamente al cliente"
  }
}
```

Respuesta fallida:

```json
{
  "enviarPedidoRespuesta": {
    "codigoEnvio": "-1",
    "estado": "Error al procesar el pedido, intente nuevamente"
  }
}
```
