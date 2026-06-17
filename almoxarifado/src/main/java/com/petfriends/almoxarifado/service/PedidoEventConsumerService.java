package com.petfriends.almoxarifado.service;

import com.petfriends.almoxarifado.domain.OrdemSeparacao;
import com.petfriends.almoxarifado.domain.EnderecoPrateleira;
import com.petfriends.almoxarifado.repository.OrdemSeparacaoRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.util.Map;
import java.util.function.Consumer;

@Configuration
public class PedidoEventConsumerService {

    private final OrdemSeparacaoRepository repository;

    public PedidoEventConsumerService(OrdemSeparacaoRepository repository) {
        this.repository = repository;
    }

    @Bean
    public Consumer<Map<String, Object>> receberPedidoCriado() {
        return payload -> {
            System.out.println("ALMOXARIFADO - Evento recebido: " + payload);

            Long pedidoId = Long.valueOf(payload.get("pedidoId").toString());

            EnderecoPrateleira localPadrao = new EnderecoPrateleira("Corredor A", 3, "Prateleira Superior");
            OrdemSeparacao novaOrdem = new OrdemSeparacao(pedidoId, "EM_PREPARACAO", localPadrao);

            repository.save(novaOrdem);
            System.out.println("ALMOXARIFADO - Ordem de separacao salva para o pedido: " + pedidoId);
        };
    }
}