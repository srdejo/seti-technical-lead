package com.seti.bridge.model;

import lombok.Data;

@Data
public class PedidoDto {

    private String numPedido;
    private String cantidadPedido;
    private String codigoEAN;
    private String nombreProducto;
    private String numDocumento;
    private String direccion;
}
