package service;

import dto.ClienteDTO;
import model.Cliente;
import repository.ClienteRepository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ClienteService implements InterfaceService<ClienteDTO> {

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

        if (cliente.getTelefone() == null ||
                cliente.getTelefone().isBlank()) {

            throw new IllegalArgumentException(
                    "O telefone do cliente é obrigatório."
            );
        }
    }

    @Override
    public void salvar(ClienteDTO cliente) {

        Cliente clienteModel = toModel(cliente);
        clienteModel.setDataCadastro(LocalDate.now());

        validarCliente(clienteModel);

        if(verificarExistencia(cliente.getIdCliente())){
            throw new IllegalArgumentException(
                    "O cliente já existe"
            );
        }
        repo.salvar(clienteModel);

    }

    @Override
    public Optional<ClienteDTO> buscarPorId(int id) {

        Optional<Cliente> clienteModel = repo.buscarPorId(id);
        Optional<ClienteDTO> clienteDTO = Optional.of(toDTO(clienteModel.get()));

        if (id <= 0) {
            throw new IllegalArgumentException("ID inválido");
        }

        return clienteDTO;
    }

    @Override
    public List<ClienteDTO> listarTodos() {

        List<Cliente> listaCliente = repo.listarTodos();
        List<ClienteDTO> listaClienteDto = new ArrayList<>();
        for (Cliente c : listaCliente) {
            listaClienteDto.add(toDTO(c));
        }

        return listaClienteDto;
    }

    public List<ClienteDTO> buscarPorNome(String nome) {

        List<Cliente> listaCliente = repo.buscarPorNome(nome);
        List<ClienteDTO> listaClienteDto = new ArrayList<>();
        for (Cliente c : listaCliente) {
            listaClienteDto.add(toDTO(c));
        }

        return listaClienteDto;
    }

    @Override
    public boolean atualizar(ClienteDTO cliente) {

        Cliente clienteModel = toModel(cliente);
        clienteModel.setDataCadastro(LocalDate.now());
        validarCliente(clienteModel);

        if(!verificarExistencia(cliente.getIdCliente())){
            return false;
        }
        return repo.atualizar(clienteModel);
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

    // Converte DTO (vindo do Handler/Facade) -> Model (para o Repository/DAO)
    public static Cliente toModel(ClienteDTO dto) {
        Cliente cliente = new Cliente();
        cliente.setIdCliente(dto.getIdCliente());
        cliente.setNome(dto.getNome());
        cliente.setTelefone(dto.getTelefone());
        cliente.setDataCadastro(dto.getDataCadastro());
        return cliente;
    }

    // Converte Model (vindo do Repository/DAO) -> DTO (para devolver ao Facade/Handler)
    public static ClienteDTO toDTO(Cliente model) {
        return new ClienteDTO(
                model.getIdCliente(),
                model.getNome(),
                model.getTelefone(),
                model.getDataCadastro()
        );
    }
}
