package dto;

import model.Sabor;
import model.SaborBrigadeiro;
import model.TipoRecheio;

import java.math.BigDecimal;

public class BrigadeiroDTO extends ProdutoDTO {

    private boolean personalizado;
    private String tema;
    private SaborBrigadeiro saborBrigadeiro;
    private BigDecimal precoUnidade;

    public BrigadeiroDTO() {

    }

    public BrigadeiroDTO(int idBrigadeiro, String nome, String descricao, boolean personalizado, String tema, SaborBrigadeiro saborBrigadeiro, BigDecimal precoUnidade, BigDecimal precoFinal) {
        this.idProduto = idBrigadeiro;
        this.nome = nome;
        this.descricao = descricao;
        this.personalizado = personalizado;
        this.tema = tema;
        this.saborBrigadeiro = saborBrigadeiro;
        this.precoUnidade = precoUnidade;
        this.precoFinal = precoFinal;
    }

    public boolean isPersonalizado() {
        return personalizado;
    }

    public void setPersonalizado(boolean personalizado) {
        this.personalizado = personalizado;
    }

    public String getTema() {
        return tema;
    }

    public void setTema(String tema) {
        this.tema = tema;
    }

    public SaborBrigadeiro getSaborBrigadeiro() {
        return saborBrigadeiro;
    }

    public void setSaborBrigadeiro(SaborBrigadeiro saborBrigadeiro) {
        this.saborBrigadeiro = saborBrigadeiro;
    }

    public BigDecimal getPrecoUnidade() {
        return precoUnidade;
    }

    public void setPrecoUnidade(BigDecimal precoUnidade) {
        this.precoUnidade = precoUnidade;
    }
}
