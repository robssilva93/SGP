package service;

import model.Cliente;
import repository.ClienteRepository;

import java.util.List;
import java.util.Optional;

public class ClienteService implements InterfaceService<Cliente> {

    private final ClienteRepository repo;
    public ClienteService(ClienteRepository repo) {
        this.repo = repo;
    }

    private boolean verificarExistencia(int id) {

        return repo.buscarPorId(id).isPresent();
    }
    private void validarCliente(Cliente cliente) {

        if (cliente == null) {
            throw new IllegalArgumentException(
                    "Cliente não pode ser nulo."
            );
        }

        if (cliente.getNome() == null ||
                cliente.getNome().isBlank()) {

            throw new IllegalArgumentException(
                    "O nome do cliente é obrigatório."
            );
        }

        if (cliente.getDataCadastro() == null ) {

            throw new IllegalArgumentException(
                    "a data do cadastro é obrigatório."
            );
        }
        /* if (cliente.getIdCliente() == null {*/

        if (cliente.getIdCliente() <= 0) {

            throw new IllegalArgumentException(
                    "O id do cliente não pode ser menor ou igual a zero."
            );
        }

        if (cliente.getTelefone() == null ||
                cliente.getTelefone().isBlank()) {

            throw new IllegalArgumentException(
                    "O telefone do cliente é obrigatório."
            );
        }
    }

    @Override
    public void salvar(Cliente cliente) {

        validarCliente(cliente);

        if(verificarExistencia(cliente.getIdCliente())){
            throw new IllegalArgumentException(
                    "O cliente já existe"
            );
        }
        repo.salvar(cliente);

    }

    @Override
    public Optional<Cliente> buscarPorId(int id) {

        if (id <= 0) {
            throw new IllegalArgumentException("ID inválido");
        }

        return repo.buscarPorId(id);
    }

    @Override
    public List<Cliente> listarTodos() {

        return repo.listarTodos();
    }

    @Override
    public boolean atualizar(Cliente cliente) {

        validarCliente(cliente);

        if(!verificarExistencia(cliente.getIdCliente())){
            return false;
        }
        return repo.atualizar(cliente);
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
