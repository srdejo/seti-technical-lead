package com.seti.bridge.model;

import jakarta.validation.Valid;
import lombok.Data;

@Data
public class EnviarPedidoRequest {

    @Valid
    private PedidoDto enviarPedido;
}
