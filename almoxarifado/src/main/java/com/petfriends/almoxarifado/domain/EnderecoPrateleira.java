package com.petfriends.almoxarifado.domain;

import jakarta.persistence.Embeddable;
import java.util.Objects;

@Embeddable
public final class EnderecoPrateleira {

    private String corredor;
    private Integer prateleira;
    private String posicao;

    @Deprecated
    protected EnderecoPrateleira() {}

    public EnderecoPrateleira(String corredor, Integer prateleira, String posicao) {
        this.corredor = corredor;
        this.prateleira = prateleira;
        this.posicao = posicao;
    }

    public String getCorredor() { return corredor; }
    public Integer getPrateleira() { return prateleira; }
    public String getPosicao() { return posicao; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        EnderecoPrateleira that = (EnderecoPrateleira) o;
        return Objects.equals(corredor, that.corredor) &&
                Objects.equals(prateleira, that.prateleira) &&
                Objects.equals(posicao, that.posicao);
    }

    @Override
    public int hashCode() { return Objects.hash(corredor, prateleira, posicao); }
}