package controller;

import com.sun.net.httpserver.HttpServer;
import dao.*;
import facade.SgpFacade;
import repository.*;
import service.*;

import java.io.IOException;
import java.net.InetSocketAddress;

public class ApiServer {

    public static void main(String[] args) throws IOException {
        SgpFacade facade = getFacade();

        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        server.createContext("/api/clientes", new ClienteHandler(facade));
        server.createContext("/api/funcionarios", new FuncionarioHandler(facade));
        server.createContext("/api/produtos", new ProdutoHandler(facade));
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
        ProdutoDao produtoDao = new ProdutoDao();
        ProdutoRepository produtoRepository = new ProdutoRepository(produtoDao);
        ProdutoService produtoService = new ProdutoService(produtoRepository);
        BemCasadoDao bemCasadoDao = new BemCasadoDao();
        BemCasadoRepository bemCasadoRepository = new BemCasadoRepository(bemCasadoDao);
        BemCasadoService bemCasadoService = new BemCasadoService(bemCasadoRepository);
        BoloBombomDao boloBombomDao = new BoloBombomDao();
        BoloBombomRepository boloBombomRepository = new BoloBombomRepository(boloBombomDao);
        BoloBombomService boloBombomService = new BoloBombomService(boloBombomRepository);
        BombomDao bombomDao = new BombomDao();
        BombomRepository bombomRepository = new BombomRepository(bombomDao);
        BombomService bombomService = new BombomService(bombomRepository);
        BrigadeiroDao brigadeiroDao = new BrigadeiroDao();
        BrigadeiroRepository brigadeiroRepository = new BrigadeiroRepository(brigadeiroDao);
        BrigadeiroService brigadeiroService = new BrigadeiroService(brigadeiroRepository);
        PirulitoChocolateDao pirulitoChocolateDao = new PirulitoChocolateDao();
        PirulitoChocolateRepository pirulitoChocolateRepository = new PirulitoChocolateRepository(pirulitoChocolateDao);
        PirulitoChocolateService pirulitoChocolateService = new PirulitoChocolateService(pirulitoChocolateRepository);
        BoloDao boloDao = new BoloDao();
        BoloRepository boloRepository = new BoloRepository(boloDao);
        BoloService boloService = new BoloService(boloRepository);
        return new SgpFacade(clienteService, funcionarioService, produtoService, bemCasadoService, boloBombomService, bombomService, brigadeiroService, pirulitoChocolateService, boloService);
    }
}