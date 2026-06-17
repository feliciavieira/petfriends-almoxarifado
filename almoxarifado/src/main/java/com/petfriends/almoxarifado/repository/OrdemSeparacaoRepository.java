package com.petfriends.almoxarifado.repository;

import com.petfriends.almoxarifado.domain.OrdemSeparacao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface OrdemSeparacaoRepository extends JpaRepository<OrdemSeparacao, Long> {
    Optional<OrdemSeparacao> findByPedidoId(Long pedidoId);
}