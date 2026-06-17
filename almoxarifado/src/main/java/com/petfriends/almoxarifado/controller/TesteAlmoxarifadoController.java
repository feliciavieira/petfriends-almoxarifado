package com.petfriends.almoxarifado.controller;

import org.springframework.cloud.stream.binder.test.InputDestination;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.HashMap;
import java.util.Map;

@RestController
public class TesteAlmoxarifadoController {

    private final InputDestination inputDestination;

    public TesteAlmoxarifadoController(InputDestination inputDestination) {
        this.inputDestination = inputDestination;
    }

    @GetMapping("/teste/pedido-criado")
    public String simularPedidoCriado(@RequestParam Long id) {
        Map<String, Object> payload = new HashMap<>();
        payload.put("pedidoId", id);

        inputDestination.send(MessageBuilder.withPayload(payload).build(), "petfriends.pedidos.events");

        return "Sucesso! Evento de Pedido Criado (ID: " + id + ") enviado para o Almoxarifado internamente. Olhe o console!";
    }
}