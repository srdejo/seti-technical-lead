package com.seti.bridge.service;

import com.seti.bridge.mapper.PedidoRequestMapper;
import com.seti.bridge.mapper.PedidoResponseMapper;
import com.seti.bridge.model.EnviarPedidoRequest;
import com.seti.bridge.model.EnviarPedidoResponse;
import com.seti.bridge.model.PedidoRespuestaDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Slf4j
@Service
@RequiredArgsConstructor
public class PedidoService {

    private final RestClient restClient;
    private final PedidoRequestMapper requestMapper;
    private final PedidoResponseMapper responseMapper;

    @Value("${soap.endpoint.url}")
    private String soapEndpointUrl;

    public EnviarPedidoResponse enviarPedido(EnviarPedidoRequest request) {
        String soapXml = requestMapper.toSoapXml(request.getEnviarPedido());
        log.debug("Enviando SOAP XML a {}", soapEndpointUrl);

        String xmlResponse = restClient.post()
                .uri(soapEndpointUrl)
                .contentType(MediaType.TEXT_XML)
                .body(soapXml)
                .retrieve()
                .body(String.class);

        PedidoRespuestaDto respuesta = responseMapper.fromSoapXml(xmlResponse);
        return new EnviarPedidoResponse(respuesta);
    }
}
