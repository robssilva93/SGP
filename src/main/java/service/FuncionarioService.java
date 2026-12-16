package service;

import model.Funcionario;
import repository.FuncionarioRepository;

import java.util.List;
import java.util.Optional;

public class FuncionarioService implements InterfaceService<Funcionario>{

    private final FuncionarioRepository repo;
    public FuncionarioService(FuncionarioRepository repo) {
        this.repo = repo;
    }

    private boolean verificarExistencia(int id) {

        return repo.buscarPorId(id).isPresent();
    }
    private void validarFuncionario(Funcionario funcionario) {

        if (funcionario == null) {
            throw new IllegalArgumentException(
                    "Funcionário não pode ser nulo."
            );
        }

        if (funcionario.getNomeFuncionario() == null ||
                funcionario.getNomeFuncionario().isBlank()) {

            throw new IllegalArgumentException(
                    "O nome do funcionário é obrigatório."
            );
        }
    }

    @Override
    public void salvar(Funcionario funcionario) {
        validarFuncionario(funcionario);
        repo.salvar(funcionario);
    }

    @Override
    public Optional<Funcionario> buscarPorId(int id) {

        Optional<Funcionario> funcionarioModel = repo.buscarPorId(id);

        if (id <= 0) {
            throw new IllegalArgumentException("ID inválido");
        }

        return funcionarioModel;
    }

    @Override
    public List<Funcionario> listarTodos() {
        return repo.listarTodos();
    }

    public List<Funcionario> buscarPorNome(String nome) {
        return repo.buscarPorNome(nome);
    }

    @Override
    public boolean atualizar(Funcionario funcionario) {

        validarFuncionario(funcionario);

        return repo.atualizar(funcionario);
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
