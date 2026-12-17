package service;

import model.BemCasado;
import repository.BemCasadoRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public class BemCasadoService implements InterfaceService<BemCasado>{

    private final BemCasadoRepository repo;
    public BemCasadoService(BemCasadoRepository repo) {
        this.repo = repo;
    }

    private boolean verificarExistencia(int id) {
        return repo.buscarPorId(id).isPresent();
    }

    private void validarBemCasado(BemCasado bemCasado) {

        if (bemCasado == null) {
            throw new IllegalArgumentException(
                    "Bem casado não pode ser nulo."
            );
        }

        if (bemCasado.getNome() == null ||
                bemCasado.getNome().isBlank()) {

            throw new IllegalArgumentException(
                    "O nome do bem casado é obrigatório."
            );
        }

        if (bemCasado.getNome().length() > 50) {

            throw new IllegalArgumentException(
                    "O nome do bem casado deve ter menos de 51 caracteres."
            );
        }

        if (bemCasado.getDescricao().length() > 500) {

            throw new IllegalArgumentException(
                    "A descrição do bem casado deve ter menos de 501 caracteres."
            );
        }

        if (bemCasado.getPrecoFinal().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    "O preço final do bem casado não pode ser negativo."
            );
        }

        if (bemCasado.getPrecoUnidade().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    "O preço unitário do bem casado não pode ser negativo."
            );
        }
    }

    @Override
    public void salvar(BemCasado bemCasado) {
        bemCasado.setPrecoFinal(bemCasado.getPrecoUnidade());
        validarBemCasado(bemCasado);
        repo.salvar(bemCasado);
    }

    @Override
    public Optional<BemCasado> buscarPorId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID inválido");
        }
        return repo.buscarPorId(id);
    }

    @Override
    public List<BemCasado> listarTodos() {
        return repo.listarTodos();
    }

    public List<BemCasado> buscarPorNome(String nome) {
        return repo.buscarPorNome(nome);
    }

    @Override
    public boolean atualizar(BemCasado bemCasado) {
        bemCasado.setPrecoFinal(bemCasado.getPrecoUnidade());
        validarBemCasado(bemCasado);
        return repo.atualizar(bemCasado);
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
