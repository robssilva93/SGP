package facade;

import dto.ClienteDTO;
import dto.FuncionarioDTO;
import model.Cliente;
import model.Funcionario;
import service.ClienteService;
import service.FuncionarioService;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class SgpFacade {
    private final ClienteService clienteService;
    private final FuncionarioService funcionarioService;

    public SgpFacade(ClienteService clienteService, FuncionarioService funcionarioService) {
        this.clienteService = clienteService;
        this.funcionarioService = funcionarioService;
    }

    //CLIENTE
    public void salvarCliente(ClienteDTO cliente) {
        Cliente clienteModel = toModelCliente(cliente);
        clienteService.salvar(clienteModel);
    }
    public Optional<ClienteDTO> buscarPorIdCliente(int id) {
        return Optional.of(toDTOCliente(clienteService.buscarPorId(id).get()));
    }
    public List<ClienteDTO> listarTodosCliente() {
        List<Cliente> listaCliente = clienteService.listarTodos();
        List<ClienteDTO> listaClienteDto = new ArrayList<>();
        for (Cliente c : listaCliente) {
            listaClienteDto.add(toDTOCliente(c));
        }
        return listaClienteDto;
    }
    public List<ClienteDTO> buscarPorNomeCliente(String nome) {
        List<Cliente> listaCliente = clienteService.buscarPorNome(nome);
        List<ClienteDTO> listaClienteDto = new ArrayList<>();
        for (Cliente c : listaCliente) {
            listaClienteDto.add(toDTOCliente(c));
        }
        return listaClienteDto;
    }
    public boolean atualizarCliente(ClienteDTO cliente) {
        Cliente clienteModel = toModelCliente(cliente);
        return clienteService.atualizar(clienteModel);
    }
    public boolean deletarCliente(int id) {
        return clienteService.deletar(id);
    }


    // CONVERSÕES DE CLIENTE
    public static Cliente toModelCliente(ClienteDTO dto) {
        Cliente cliente = new Cliente();
        cliente.setIdCliente(dto.getIdCliente());
        cliente.setNome(dto.getNome());
        cliente.setTelefone(dto.getTelefone());
        return cliente;
    }
    public static ClienteDTO toDTOCliente(Cliente model) {
        return new ClienteDTO(
                model.getIdCliente(),
                model.getNome(),
                model.getTelefone()
        );
    }

    //FUNCIONARIO
    public void salvarFuncionario(FuncionarioDTO funcionario) {
        Funcionario funcionarioModel = toModelFuncionario(funcionario);
        funcionarioService.salvar(funcionarioModel);
    }
    public Optional<FuncionarioDTO> buscarPorIdFuncionario(int id) {
        return Optional.of(toDTOFuncionario(funcionarioService.buscarPorId(id).get()));
    }
    public List<FuncionarioDTO> listarTodosFuncionario() {
        List<Funcionario> listaFuncionario = funcionarioService.listarTodos();
        List<FuncionarioDTO> listaFuncionarioDto = new ArrayList<>();
        for (Funcionario f : listaFuncionario) {
            listaFuncionarioDto.add(toDTOFuncionario(f));
        }
        return listaFuncionarioDto;
    }
    public List<FuncionarioDTO> buscarPorNomeFuncionario(String nome) {
        List<Funcionario> listaFuncionario = funcionarioService.buscarPorNome(nome);
        List<FuncionarioDTO> listaFuncionarioDto = new ArrayList<>();
        for (Funcionario f : listaFuncionario) {
            listaFuncionarioDto.add(toDTOFuncionario(f));
        }
        return listaFuncionarioDto;
    }
    public boolean atualizarFuncionario(FuncionarioDTO funcionario) {
        Funcionario funcionarioModel = toModelFuncionario(funcionario);
        return funcionarioService.atualizar(funcionarioModel);
    }
    public boolean deletarFuncionario(int id) {
        return funcionarioService.deletar(id);
    }

    // CONVERSÕES DE FUNCIONÁRIO
    public static Funcionario toModelFuncionario(FuncionarioDTO dto) {
        Funcionario funcionario = new Funcionario();
        funcionario.setIdFuncionario(dto.getIdFuncionario());
        funcionario.setNomeFuncionario(dto.getNomeFuncionario());
        funcionario.setLogin(dto.getLogin());
        funcionario.setSenha(dto.getSenha());
        funcionario.setCargo(dto.getCargo());
        return funcionario;
    }
    public static FuncionarioDTO toDTOFuncionario(Funcionario model) {
        return new FuncionarioDTO(
                model.getIdFuncionario(),
                model.getNomeFuncionario(),
                model.getLogin(),
                model.getSenha(),
                model.getCargo()
        );
    }
}
