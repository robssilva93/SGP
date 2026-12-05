package controller;

import com.sun.net.httpserver.HttpServer;
import dao.ClienteDao;
import facade.SgpFacade;
import repository.ClienteRepository;
import service.ClienteService;

import java.io.IOException;
import java.net.InetSocketAddress;

public class ApiServer {

    public static void main(String[] args) throws IOException {
        ClienteDao clienteDao = new ClienteDao();
        ClienteRepository clienteRepository = new ClienteRepository(clienteDao);
        ClienteService clienteService = new ClienteService(clienteRepository);
        SgpFacade facade = new SgpFacade(clienteService);


        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        server.createContext("/api/clientes", new ClienteHandler(facade));
        server.createContext("/api/funcionarios", new FuncionarioHandler());
        server.createContext("/api/produtos", new ProdutoHandler());
        server.createContext("/api/pedidos", new PedidoHandler());
        server.createContext("/api/itens-pedido", new ItemPedidoHandler());
        server.createContext("/api/pagamentos", new PagamentoHandler());

        server.setExecutor(null);
        server.start();
        System.out.println("API rodando em http://localhost:8080");
    }
}