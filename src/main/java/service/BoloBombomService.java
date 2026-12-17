package service;

import model.*;
import repository.BemCasadoRepository;
import repository.BoloBombomRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public class BoloBombomService implements InterfaceService<BoloBombom> {
    private final BoloBombomRepository repo;

    public BoloBombomService(BoloBombomRepository repo) {
        this.repo = repo;
    }

    private boolean verificarExistencia(int id) {
        return repo.buscarPorId(id).isPresent();
    }

    private void validarBoloBombom(BoloBombom boloBombom) {

        if (boloBombom == null) {
            throw new IllegalArgumentException(
                    "Bolo Bombom não pode ser nulo."
            );
        }

        if (boloBombom.getNome() == null ||
                boloBombom.getNome().isBlank()) {

            throw new IllegalArgumentException(
                    "O nome do bolo bombom é obrigatório."
            );
        }

        if (boloBombom.getNome().length() > 50) {

            throw new IllegalArgumentException(
                    "O nome do bolo bombom deve ter menos de 51 caracteres."
            );
        }

        if (boloBombom.getDescricao().length() > 500) {

            throw new IllegalArgumentException(
                    "A descrição do bolo bombom deve ter menos de 501 caracteres."
            );
        }

        if (boloBombom.getPrecoFinal().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    "O preço final do bolo bombom não pode ser negativo."
            );
        }

        if (boloBombom.getPrecoUnidade().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    "O preço unitário do bolo bombom não pode ser negativo."
            );
        }

        if (boloBombom.getTipoMassa() != TipoMassa.BRANCA && boloBombom.getTipoMassa() != TipoMassa.CHOCOLATE) {
            throw new IllegalArgumentException(
                    "Tipo de massa inválida. Informe BRANCA ou CHOCOLATE."
            );
        }

        if (boloBombom.getTipoRecheio() != TipoRecheio.CHOCOLATE && boloBombom.getTipoRecheio() != TipoRecheio.DOCE_DE_LEITE && boloBombom.getTipoRecheio() != TipoRecheio.MORANGO) {
            throw new IllegalArgumentException(
                    "Tipo de recheio inválido. Informe CHOCOLATE, DOCE_DE_LEITE ou MORANGO."
            );
        }
    }

    @Override
    public void salvar(BoloBombom boloBombom) {
        boloBombom.setPrecoFinal(boloBombom.getPrecoUnidade());
        validarBoloBombom(boloBombom);
        repo.salvar(boloBombom);
    }

    @Override
    public Optional<BoloBombom> buscarPorId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID inválido");
        }
        return repo.buscarPorId(id);
    }

    @Override
    public List<BoloBombom> listarTodos() {
        return repo.listarTodos();
    }

    public List<BoloBombom> buscarPorNome(String nome) {
        return repo.buscarPorNome(nome);
    }

    @Override
    public boolean atualizar(BoloBombom boloBombom) {
        boloBombom.setPrecoFinal(boloBombom.getPrecoUnidade());
        validarBoloBombom(boloBombom);
        return repo.atualizar(boloBombom);
    }

    @Override
    public boolean deletar(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID inválido");
        }
        if(!verificarExistencia(id)){
            return false;
        }

        return repo.deletar(id);
    }
}
