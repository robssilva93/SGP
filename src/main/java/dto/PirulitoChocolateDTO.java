package dto;

import model.Sabor;

import java.math.BigDecimal;

public class PirulitoChocolateDTO extends ProdutoDTO {

    private Sabor saborPirulito;
    private BigDecimal precoUnidade;

    public PirulitoChocolateDTO(){

    }

    public PirulitoChocolateDTO(int idPirulito, String nome, String descricao, Sabor saborPirulito, BigDecimal precoUnidade, BigDecimal precoFinal) {
        this.idProduto = idPirulito;
        this.nome = nome;
        this.descricao = descricao;
        this.saborPirulito = saborPirulito;
        this.precoUnidade = precoUnidade;
        this.precoFinal = precoFinal;
    }

    public Sabor getSaborPirulito() {
        return saborPirulito;
    }

    public void setSaborPirulito(Sabor saborPirulito) {
        this.saborPirulito = saborPirulito;
    }

    public BigDecimal getPrecoUnidade() {
        return precoUnidade;
    }

    public void setPrecoUnidade(BigDecimal precoUnidade) {
        this.precoUnidade = precoUnidade;
    }
}
