package com.seti.bridge.mapper;

import com.seti.bridge.model.PedidoRespuestaDto;
import org.springframework.stereotype.Component;
import org.w3c.dom.Document;

import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathFactory;
import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;

@Component
public class PedidoResponseMapper {

    public PedidoRespuestaDto fromSoapXml(String xml) {
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setNamespaceAware(true);
            Document doc = factory.newDocumentBuilder()
                    .parse(new ByteArrayInputStream(xml.getBytes(StandardCharsets.UTF_8)));

            XPath xpath = XPathFactory.newInstance().newXPath();
            String codigo = xpath.evaluate("//Codigo", doc).trim();
            String mensaje = xpath.evaluate("//Mensaje", doc).trim();

            return new PedidoRespuestaDto(codigo, mensaje);
        } catch (Exception e) {
            throw new RuntimeException("Error al procesar la respuesta SOAP", e);
        }
    }
}
