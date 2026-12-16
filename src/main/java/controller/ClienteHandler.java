package controller;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import dto.ClienteDTO;
import facade.SgpFacade;

import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class ClienteHandler implements HttpHandler {

    private final SgpFacade facade;

    public ClienteHandler(SgpFacade facade) {
        this.facade = facade;
    }

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        if (HttpHelper.configurarCorsEVerificarOptions(exchange)) return;

        String method = exchange.getRequestMethod();

        try {
            if ("GET".equalsIgnoreCase(method)) {
                handleGet(exchange);
                return;
            }

            if ("POST".equalsIgnoreCase(method)) {
                handlePost(exchange);
                return;
            }

            if ("PUT".equalsIgnoreCase(method)) {
                handlePut(exchange);
                return;
            }

            if ("DELETE".equalsIgnoreCase(method)) {
                handleDelete(exchange);
                return;
            }

            HttpHelper.enviarStatus(exchange, 405);
        } catch (NumberFormatException e) {
            HttpHelper.enviarStatus(exchange, 400);
        } catch (Exception e) {
            e.printStackTrace();
            HttpHelper.enviarStatus(exchange, 500);
        }
    }

    private void handleGet(HttpExchange exchange) throws IOException {
        String query = exchange.getRequestURI().getQuery();
        List<ClienteDTO> clientes;

        if (query != null && query.startsWith("id=")) {
            int id = Integer.parseInt(query.substring("id=".length()));
            Optional<ClienteDTO> clienteOpt = facade.buscarPorIdCliente(id);
            clientes = clienteOpt.map(Collections::singletonList).orElse(Collections.emptyList());
        } else if (query != null && query.startsWith("nome=")) {
            String nomeBusca = URLDecoder.decode(query.substring("nome=".length()), StandardCharsets.UTF_8);
            clientes = facade.buscarPorNomeCliente(nomeBusca);
        } else {
            clientes = facade.listarTodosCliente();
        }

        HttpHelper.enviarJson(exchange, 200, clientes);
    }

    private void handlePost(HttpExchange exchange) throws IOException {
        try (InputStreamReader reader = new InputStreamReader(exchange.getRequestBody(), StandardCharsets.UTF_8)) {
            ClienteDTO dto = HttpHelper.GSON.fromJson(reader, ClienteDTO.class);
            Integer idFuncLogado = HttpHelper.obterIdFuncionarioLogado(exchange);

            facade.salvarCliente(dto);
            HttpHelper.enviarStatus(exchange, 201);
        }
    }

    private void handlePut(HttpExchange exchange) throws IOException {
        try (InputStreamReader reader = new InputStreamReader(exchange.getRequestBody(), StandardCharsets.UTF_8)) {
            ClienteDTO dto = HttpHelper.GSON.fromJson(reader, ClienteDTO.class);
            Integer idFuncLogado = HttpHelper.obterIdFuncionarioLogado(exchange);

            boolean atualizado = facade.atualizarCliente(dto);
            HttpHelper.enviarStatus(exchange, atualizado ? 200 : 404);
        }
    }

    private void handleDelete(HttpExchange exchange) throws IOException {
        String query = exchange.getRequestURI().getQuery();

        if (query == null || !query.startsWith("id=")) {
            HttpHelper.enviarStatus(exchange, 400);
            return;
        }

        int id = Integer.parseInt(query.substring(3));
        boolean deletado = facade.deletarCliente(id);
        HttpHelper.enviarStatus(exchange, deletado ? 200 : 404);
    }
}
