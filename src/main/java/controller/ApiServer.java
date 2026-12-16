package controller;

import com.sun.net.httpserver.HttpServer;
import dao.ClienteDao;
import dao.FuncionarioDao;
import facade.SgpFacade;
import repository.ClienteRepository;
import repository.FuncionarioRepository;
import service.ClienteService;
import service.FuncionarioService;

import java.io.IOException;
import java.net.InetSocketAddress;

public class ApiServer {

    public static void main(String[] args) throws IOException {
        SgpFacade facade = getFacade();

        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        server.createContext("/api/clientes", new ClienteHandler(facade));
        server.createContext("/api/funcionarios", new FuncionarioHandler(facade));
        server.createContext("/api/produtos", new ProdutoHandler());
        server.createContext("/api/pedidos", new PedidoHandler());
        server.createContext("/api/itens-pedido", new ItemPedidoHandler());
        server.createContext("/api/pagamentos", new PagamentoHandler());

        server.setExecutor(null);
        server.start();
        System.out.println("API rodando em http://localhost:8080");
    }

    private static SgpFacade getFacade() {
        ClienteDao clienteDao = new ClienteDao();
        ClienteRepository clienteRepository = new ClienteRepository(clienteDao);
        ClienteService clienteService = new ClienteService(clienteRepository);
        FuncionarioDao funcionarioDao = new FuncionarioDao();
        FuncionarioRepository funcionarioRepository = new FuncionarioRepository(funcionarioDao);
        FuncionarioService funcionarioService = new FuncionarioService(funcionarioRepository);
        SgpFacade facade = new SgpFacade(clienteService, funcionarioService);
        return facade;
    }
}