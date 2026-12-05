package facade;

import dto.ClienteDTO;
import model.Cliente;
import service.ClienteService;

import java.util.List;
import java.util.Optional;

public class SgpFacade {
    private final ClienteService clienteService;

    public SgpFacade(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    //CLIENTE
    public void salvar(ClienteDTO cliente) {
        clienteService.salvar(cliente);
    }
    public Optional<ClienteDTO> buscarPorId(int id) {
        return clienteService.buscarPorId(id);
    }
    public List<ClienteDTO> listarTodos() {
        return clienteService.listarTodos();
    }
    public List<ClienteDTO> buscarPorNome(String nome) {return clienteService.buscarPorNome(nome);}
    public boolean atualizar(ClienteDTO cliente) {
        return clienteService.atualizar(cliente);
    }
    public boolean deletar(int id) {
        return clienteService.deletar(id);
    }
}
