const express = require('express');

const app = express();
const PORT = 3000;
const NS = 'http://WSDLs/EnvioPedidos/EnvioPedidosAcme';

app.use(express.text({ type: ['text/xml', 'application/xml', 'application/soap+xml'] }));

const buildResponse = (codigo, mensaje) => `<?xml version="1.0" encoding="UTF-8"?>
<soapenv:Envelope
    xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
    xmlns:env="${NS}">
  <soapenv:Header/>
  <soapenv:Body>
    <env:EnvioPedidoAcmeResponse>
      <EnvioPedidoResponse>
        <Codigo>${codigo}</Codigo>
        <Mensaje>${mensaje}</Mensaje>
      </EnvioPedidoResponse>
    </env:EnvioPedidoAcmeResponse>
  </soapenv:Body>
</soapenv:Envelope>`;

app.post('/ws', (req, res) => {
  const success = Math.random() < 0.7;
  const timestamp = new Date().toISOString();
  const response = success
    ? buildResponse('80375472', 'Entregado exitosamente al cliente')
    : buildResponse('-1', 'Error al procesar el pedido, intente nuevamente');

  console.log(`\n[${timestamp}] POST /ws → ${success ? 'SUCCESS' : 'FAILURE'}`);
  console.log('--- XML REQUEST ---');
  console.log(req.body);
  console.log('--- XML RESPONSE ---');
  console.log(response);
  console.log('--------------------\n');

  res.set('Content-Type', 'text/xml;charset=UTF-8');
  res.send(response);
});

app.listen(PORT, () => {
  console.log(`SOAP Mock server listening on port ${PORT}`);
});
