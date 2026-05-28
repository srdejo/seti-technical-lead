package com.seti.bridge.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PedidoRespuestaDto {

    private String codigoEnvio;
    private String estado;
}
