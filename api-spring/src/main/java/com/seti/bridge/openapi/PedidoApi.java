package com.seti.bridge.openapi;

import com.seti.bridge.model.EnviarPedidoRequest;
import com.seti.bridge.model.EnviarPedidoResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Tag(name = "Pedidos", description = "Envío de pedidos ACME")
@RequestMapping("/api/v1/pedidos")
public interface PedidoApi {

    @PostMapping("/enviar")
    @Operation(
        summary = "Enviar pedido",
        description = "Recibe el pedido en JSON, lo transforma a SOAP/XML y retorna la respuesta del sistema de envíos",
        requestBody = @RequestBody(
            required = true,
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = EnviarPedidoRequest.class),
                examples = @ExampleObject(
                    name = "Pedido de prueba",
                    value = """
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
                            """
                )
            )
        )
    )
    ResponseEntity<EnviarPedidoResponse> enviarPedido(@Valid @org.springframework.web.bind.annotation.RequestBody EnviarPedidoRequest request);
}
