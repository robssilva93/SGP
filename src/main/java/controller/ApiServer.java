package controller;

import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.net.InetSocketAddress;

public class ApiServer {

    public static void main(String[] args) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        server.createContext("/api/clientes", new ClienteHandler());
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