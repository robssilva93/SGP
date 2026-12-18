package dto;

import model.TipoMassa;
import model.TipoRecheio;

import java.math.BigDecimal;

public class BoloBombomDTO extends ProdutoDTO{
    private TipoMassa tipoMassa;
    private TipoRecheio tipoRecheio;
    private BigDecimal precoUnidade;

    public BoloBombomDTO() {

    }

    public BoloBombomDTO(int idBoloBombom, String nome, String descricao, TipoMassa tipoMassa, TipoRecheio tipoRecheio, BigDecimal precoUnidade, BigDecimal precoFinal) {
        this.idProduto = idBoloBombom;
        this.nome = nome;
        this.descricao = descricao;
        this.tipoMassa = tipoMassa;
        this.tipoRecheio = tipoRecheio;
        this.precoUnidade = precoUnidade;
        this.precoFinal = precoFinal;
    }

    public TipoMassa getTipoMassa() {
        return tipoMassa;
    }

    public void setTipoMassa(TipoMassa tipoMassa) {
        this.tipoMassa = tipoMassa;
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
