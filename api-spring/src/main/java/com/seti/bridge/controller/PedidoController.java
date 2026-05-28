package com.seti.bridge.controller;

import com.seti.bridge.model.EnviarPedidoRequest;
import com.seti.bridge.model.EnviarPedidoResponse;
import com.seti.bridge.openapi.PedidoApi;
import com.seti.bridge.service.PedidoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class PedidoController implements PedidoApi {

    private final PedidoService pedidoService;

    @Override
    public ResponseEntity<EnviarPedidoResponse> enviarPedido(EnviarPedidoRequest request) {
        return ResponseEntity.ok(pedidoService.enviarPedido(request));
    }
}
