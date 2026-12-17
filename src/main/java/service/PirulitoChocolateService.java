package service;

import model.Brigadeiro;
import model.PirulitoChocolate;
import model.Sabor;
import model.SaborBrigadeiro;
import repository.PirulitoChocolateRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public class PirulitoChocolateService implements InterfaceService<PirulitoChocolate> {

    private final PirulitoChocolateRepository repo;

    public PirulitoChocolateService (PirulitoChocolateRepository repo) {
        this.repo = repo;
    }

    private boolean verificarExistencia(int id) {
        return repo.buscarPorId(id).isPresent();
    }

    private void validarPirulitoChocolate(PirulitoChocolate pirulitoChocolate) {

        if (pirulitoChocolate == null) {
            throw new IllegalArgumentException(
                    "Pirulito chocolate não pode ser nulo."
            );
        }

        if (pirulitoChocolate.getNome() == null ||
                pirulitoChocolate.getNome().isBlank()) {

            throw new IllegalArgumentException(
                    "O nome do pirulito chocolate é obrigatório."
            );
        }

        if (pirulitoChocolate.getNome().length() > 50) {

            throw new IllegalArgumentException(
                    "O nome do pirulito chocolate deve ter menos de 51 caracteres."
            );
        }

        if (pirulitoChocolate.getDescricao().length() > 500) {

            throw new IllegalArgumentException(
                    "A descrição do pirulito chocolate deve ter menos de 501 caracteres."
            );
        }

        if (pirulitoChocolate.getPrecoFinal().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    "O preço final do pirulito chocolate não pode ser negativo."
            );
        }

        if (pirulitoChocolate.getPrecoUnidade().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    "O preço unitário do pirulito chocolate não pode ser negativo."
            );
        }

        if (pirulitoChocolate.getSaborPirulito() != Sabor.CHOCOLATE && pirulitoChocolate.getSaborPirulito() != Sabor.CHOCOLATE_BRANCO) {
            throw new IllegalArgumentException(
                    "Sabor do pirulito chocolate inválido. Informe CHOCOLATE ou CHOCOLATE_BRANCO."
            );
        }
    }

    @Override
    public void salvar(PirulitoChocolate pirulitoChocolate) {
        pirulitoChocolate.setPrecoFinal(pirulitoChocolate.getPrecoUnidade());
        validarPirulitoChocolate(pirulitoChocolate);
        repo.salvar(pirulitoChocolate);
    }

    @Override
    public Optional<PirulitoChocolate> buscarPorId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID inválido");
        }
        return repo.buscarPorId(id);
    }

    @Override
    public List<PirulitoChocolate> listarTodos() {
        return repo.listarTodos();
    }

    public List<PirulitoChocolate> buscarPorNome(String nome) {
        return repo.buscarPorNome(nome);
    }

    @Override
    public boolean atualizar(PirulitoChocolate pirulitoChocolate) {
        pirulitoChocolate.setPrecoFinal(pirulitoChocolate.getPrecoUnidade());
        validarPirulitoChocolate(pirulitoChocolate);
        return repo.atualizar(pirulitoChocolate);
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
