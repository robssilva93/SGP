package controller;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import dao.ClienteDao;
import model.Cliente;
import repository.ClienteRepository;

import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class ClienteHandler implements HttpHandler {

    private final ClienteRepository repository;

    public ClienteHandler() {
        this.repository = new ClienteRepository(new ClienteDao());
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
        List<Cliente> clientes;

        if (query != null && query.startsWith("id=")) {
            int id = Integer.parseInt(query.substring(3));
            Optional<Cliente> clienteOpt = repository.buscarPorId(id);
            clientes = clienteOpt.map(Collections::singletonList).orElse(Collections.emptyList());
        } else if (query != null && query.startsWith("nome=")) {
            String nomeBusca = URLDecoder.decode(query.substring(5), StandardCharsets.UTF_8);
            clientes = repository.buscarPorNome(nomeBusca);
        } else {
            clientes = repository.listarTodos();
        }

        HttpHelper.enviarJson(exchange, 200, clientes);
    }

    private void handlePost(HttpExchange exchange) throws IOException {
        try (InputStreamReader reader = new InputStreamReader(exchange.getRequestBody(), StandardCharsets.UTF_8)) {
            Cliente novoCliente = HttpHelper.GSON.fromJson(reader, Cliente.class);
            novoCliente.setDataCadastro(LocalDate.now());
            repository.salvar(novoCliente);
            HttpHelper.enviarStatus(exchange, 201);
        }
    }

    private void handlePut(HttpExchange exchange) throws IOException {
        try (InputStreamReader reader = new InputStreamReader(exchange.getRequestBody(), StandardCharsets.UTF_8)) {
            Cliente dadosRecebidos = HttpHelper.GSON.fromJson(reader, Cliente.class);
            Optional<Cliente> clienteOpt = repository.buscarPorId(dadosRecebidos.getIdCliente());

            if (clienteOpt.isEmpty()) {
                HttpHelper.enviarStatus(exchange, 404);
                return;
            }

            Cliente clienteExistente = clienteOpt.get();
            clienteExistente.setNome(dadosRecebidos.getNome());
            clienteExistente.setTelefone(dadosRecebidos.getTelefone());

            boolean atualizado = repository.atualizar(clienteExistente);
            HttpHelper.enviarStatus(exchange, atualizado ? 200 : 400);
        }
    }

    private void handleDelete(HttpExchange exchange) throws IOException {
        String query = exchange.getRequestURI().getQuery();

        if (query == null || !query.startsWith("id=")) {
            HttpHelper.enviarStatus(exchange, 400);
            return;
        }

        int id = Integer.parseInt(query.substring(3));
        boolean deletado = repository.deletar(id);
        HttpHelper.enviarStatus(exchange, deletado ? 200 : 404);
    }
}
