package com.petfriends.almoxarifado.domain;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Objects;

@Entity
@Table(name = "ordens_separacao")
public class OrdemSeparacao implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private Long pedidoId;

    @Column(nullable = false)
    private String statusSeparacao;

    @Embedded
    private EnderecoPrateleira localizacaoEstoque;

    public OrdemSeparacao() {}

    public OrdemSeparacao(Long pedidoId, String statusSeparacao, EnderecoPrateleira localizacaoEstoque) {
        this.pedidoId = pedidoId;
        this.statusSeparacao = statusSeparacao;
        this.localizacaoEstoque = localizacaoEstoque;
    }

    public Long getId() { return id; }
    public Long getPedidoId() { return pedidoId; }
    public void setPedidoId(Long pedidoId) { this.pedidoId = pedidoId; }
    public String getStatusSeparacao() { return statusSeparacao; }
    public void setStatusSeparacao(String statusSeparacao) { this.statusSeparacao = statusSeparacao; }
    public EnderecoPrateleira getLocalizacaoEstoque() { return localizacaoEstoque; }
    public void setLocalizacaoEstoque(EnderecoPrateleira localizacaoEstoque) { this.localizacaoEstoque = localizacaoEstoque; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        OrdemSeparacao that = (OrdemSeparacao) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() { return Objects.hash(id); }
}