package model;

import java.math.BigDecimal;

public class Brigadeiro extends Produto{
    private boolean personalizado;
    private String tema;
    private SaborBrigadeiro saborBrigadeiro;
    private BigDecimal precoUnidade;

    public Brigadeiro() {}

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
