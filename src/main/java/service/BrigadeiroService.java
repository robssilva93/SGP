package service;

import model.*;
import repository.BrigadeiroRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public class BrigadeiroService implements InterfaceService<Brigadeiro> {

    private final BrigadeiroRepository repo;

    public BrigadeiroService (BrigadeiroRepository repo) {
        this.repo = repo;
    }

    private boolean verificarExistencia(int id) {
        return repo.buscarPorId(id).isPresent();
    }

    private void validarBrigadeiro(Brigadeiro brigadeiro) {

        if (brigadeiro == null) {
            throw new IllegalArgumentException(
                    "Brigadeiro não pode ser nulo."
            );
        }

        if (brigadeiro.getNome() == null ||
                brigadeiro.getNome().isBlank()) {

            throw new IllegalArgumentException(
                    "O nome do brigadeiro é obrigatório."
            );
        }

        if (brigadeiro.getNome().length() > 50) {

            throw new IllegalArgumentException(
                    "O nome do brigadeiro deve ter menos de 51 caracteres."
            );
        }

        if (brigadeiro.getDescricao().length() > 500) {

            throw new IllegalArgumentException(
                    "A descrição do brigadeiro deve ter menos de 501 caracteres."
            );
        }

        if (brigadeiro.getPrecoFinal().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    "O preço final do brigadeiro não pode ser negativo."
            );
        }

        if (brigadeiro.getPrecoUnidade().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    "O preço unitário do brigadeiro não pode ser negativo."
            );
        }

        if (brigadeiro.getTema().length() > 30) {

            throw new IllegalArgumentException(
                    "O tema do brigadeiro deve ter menos de 31 caracteres."
            );
        }

        //REGRA DO BRIGADEIRO PERSONALIZADO
        if (brigadeiro.isPersonalizado()) {
            brigadeiro.setSaborBrigadeiro(SaborBrigadeiro.LEITE_NINHO);
        } else {
            brigadeiro.setTema(null);
        }

        if (brigadeiro.getSaborBrigadeiro() != SaborBrigadeiro.AMENDOIM && brigadeiro.getSaborBrigadeiro() != SaborBrigadeiro.CASADINHO && brigadeiro.getSaborBrigadeiro() != SaborBrigadeiro.COCO && brigadeiro.getSaborBrigadeiro() != SaborBrigadeiro.TRADICIONAL && brigadeiro.getSaborBrigadeiro() != SaborBrigadeiro.LEITE_NINHO) {
            throw new IllegalArgumentException(
                    "Sabor de brigadeiro inválido. Informe AMENDOIM, CASADINHO, COCO, TRADICIONAL ou LEITE_NINHO."
            );
        }
    }

    @Override
    public void salvar(Brigadeiro brigadeiro) {
        brigadeiro.setPrecoFinal(brigadeiro.getPrecoUnidade());
        validarBrigadeiro(brigadeiro);
        repo.salvar(brigadeiro);
    }

    @Override
    public Optional<Brigadeiro> buscarPorId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID inválido");
        }
        return repo.buscarPorId(id);
    }

    @Override
    public List<Brigadeiro> listarTodos() {
        return repo.listarTodos();
    }

    public List<Brigadeiro> buscarPorNome(String nome) {
        return repo.buscarPorNome(nome);
    }

    @Override
    public boolean atualizar(Brigadeiro brigadeiro) {
        brigadeiro.setPrecoFinal(brigadeiro.getPrecoUnidade());
        validarBrigadeiro(brigadeiro);
        return repo.atualizar(brigadeiro);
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
