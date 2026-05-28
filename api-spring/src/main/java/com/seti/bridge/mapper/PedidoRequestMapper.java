package com.seti.bridge.mapper;

import com.seti.bridge.model.PedidoDto;
import org.springframework.stereotype.Component;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.StringWriter;

@Component
public class PedidoRequestMapper {

    private static final String SOAPENV_NS = "http://schemas.xmlsoap.org/soap/envelope/";
    private static final String ACME_NS    = "http://WSDLs/EnvioPedidos/EnvioPedidosAcme";

    public String toSoapXml(PedidoDto pedido) {
        try {
            Document doc = DocumentBuilderFactory.newInstance().newDocumentBuilder().newDocument();

            Element envelope = doc.createElementNS(SOAPENV_NS, "soapenv:Envelope");
            envelope.setAttribute("xmlns:soapenv", SOAPENV_NS);
            envelope.setAttribute("xmlns:env", ACME_NS);
            doc.appendChild(envelope);

            envelope.appendChild(doc.createElementNS(SOAPENV_NS, "soapenv:Header"));

            Element body = doc.createElementNS(SOAPENV_NS, "soapenv:Body");
            envelope.appendChild(body);

            Element acme = doc.createElementNS(ACME_NS, "env:EnvioPedidoAcme");
            body.appendChild(acme);

            Element request = doc.createElement("EnvioPedidoRequest");
            acme.appendChild(request);

            addField(doc, request, "pedido",    pedido.getNumPedido());
            addField(doc, request, "Cantidad",  pedido.getCantidadPedido());
            addField(doc, request, "EAN",       pedido.getCodigoEAN());
            addField(doc, request, "Producto",  pedido.getNombreProducto());
            addField(doc, request, "Cedula",    pedido.getNumDocumento());
            addField(doc, request, "Direccion", pedido.getDireccion());

            StringWriter writer = new StringWriter();
            TransformerFactory.newInstance().newTransformer()
                    .transform(new DOMSource(doc), new StreamResult(writer));
            return writer.toString();

        } catch (Exception e) {
            throw new RuntimeException("Error al construir el XML SOAP", e);
        }
    }

    private void addField(Document doc, Element parent, String name, String value) {
        if (value == null) return;
        Element el = doc.createElement(name);
        el.setTextContent(value);
        parent.appendChild(el);
    }
}
