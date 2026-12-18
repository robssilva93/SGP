package dto;

import model.Sabor;
import model.TipoMassa;
import model.TipoRecheio;

import java.math.BigDecimal;

public class BombomDTO extends ProdutoDTO {

    private Sabor saborBombom;
    private TipoRecheio tipoRecheio;
    private BigDecimal precoUnidade;

    public BombomDTO() {

    }

    public BombomDTO(int idBombom, String nome, String descricao, Sabor saborBombom, TipoRecheio tipoRecheio, BigDecimal precoUnidade, BigDecimal precoFinal) {
        this.idProduto = idBombom;
        this.nome = nome;
        this.descricao = descricao;
        this.saborBombom = saborBombom;
        this.tipoRecheio = tipoRecheio;
        this.precoUnidade = precoUnidade;
        this.precoFinal = precoFinal;
    }

    public Sabor getSaborBombom() {
        return saborBombom;
    }

    public void setSaborBombom(Sabor saborBombom) {
        this.saborBombom = saborBombom;
    }

    public TipoRecheio getTipoRecheio() {
        return tipoRecheio;
    }

    public void setTipoRecheio(TipoRecheio tipoRecheio) {
        this.tipoRecheio = tipoRecheio;
    }

    public BigDecimal getPrecoUnidade() {
        return precoUnidade;
    }

    public void setPrecoUnidade(BigDecimal precoUnidade) {
        this.precoUnidade = precoUnidade;
    }
}
