package service;

import model.*;
import repository.BombomRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public class BombomService implements InterfaceService<Bombom>{

    private final BombomRepository repo;

    public BombomService (BombomRepository repo) {
        this.repo = repo;
    }

    private boolean verificarExistencia(int id) {
        return repo.buscarPorId(id).isPresent();
    }

    private void validarBombom(Bombom bombom) {

        if (bombom == null) {
            throw new IllegalArgumentException(
                    "Bombom não pode ser nulo."
            );
        }

        if (bombom.getNome() == null ||
                bombom.getNome().isBlank()) {

            throw new IllegalArgumentException(
                    "O nome do bombom é obrigatório."
            );
        }

        if (bombom.getNome().length() > 50) {

            throw new IllegalArgumentException(
                    "O nome do bombom deve ter menos de 51 caracteres."
            );
        }

        if (bombom.getDescricao().length() > 500) {

            throw new IllegalArgumentException(
                    "A descrição do bombom deve ter menos de 501 caracteres."
            );
        }

        if (bombom.getPrecoFinal().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    "O preço final do bombom não pode ser negativo."
            );
        }

        if (bombom.getPrecoUnidade().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    "O preço unitário do bombom não pode ser negativo."
            );
        }

        if (bombom.getSaborBombom() != Sabor.CHOCOLATE && bombom.getSaborBombom() != Sabor.CHOCOLATE_BRANCO) {
            throw new IllegalArgumentException(
                    "Sabor do bombom inválido. Informe CHOCOLATE ou CHOCOLATE_BRANCO."
            );
        }

        if (bombom.getTipoRecheio() != TipoRecheio.CHOCOLATE && bombom.getTipoRecheio() != TipoRecheio.DOCE_DE_LEITE && bombom.getTipoRecheio() != TipoRecheio.MORANGO) {
            throw new IllegalArgumentException(
                    "Tipo de recheio inválido. Informe CHOCOLATE, DOCE_DE_LEITE ou MORANGO."
            );
        }
    }

    @Override
    public void salvar(Bombom bombom) {
        bombom.setPrecoFinal(bombom.getPrecoUnidade());
        validarBombom(bombom);
        repo.salvar(bombom);
    }

    @Override
    public Optional<Bombom> buscarPorId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID inválido");
        }
        return repo.buscarPorId(id);
    }

    @Override
    public List<Bombom> listarTodos() {
        return repo.listarTodos();
    }

    public List<Bombom> buscarPorNome(String nome) {
        return repo.buscarPorNome(nome);
    }

    @Override
    public boolean atualizar(Bombom bombom) {
        bombom.setPrecoFinal(bombom.getPrecoUnidade());
        validarBombom(bombom);
        return repo.atualizar(bombom);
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
