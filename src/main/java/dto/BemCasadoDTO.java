package dto;

import java.math.BigDecimal;

public class BemCasadoDTO extends ProdutoDTO {
    private BigDecimal precoUnidade;

    public BemCasadoDTO() {

    }

    public BemCasadoDTO(int idBemCasado, String nome, String descricao, BigDecimal precoUnidade) {
        this.idProduto = idBemCasado;
        this.nome = nome;
        this.descricao = descricao;
        this.precoUnidade = precoUnidade;
    }

    public BigDecimal getPrecoUnidade() {
        return precoUnidade;
    }

    public void setPrecoUnidade(BigDecimal precoUnidade) {
        this.precoUnidade = precoUnidade;
    }
}
