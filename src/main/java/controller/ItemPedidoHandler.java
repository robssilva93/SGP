package controller;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import dao.ItemPedidoDao;
import model.ItemPedido;
import repository.ItemPedidoRepository;

import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class ItemPedidoHandler implements HttpHandler {

    private final ItemPedidoRepository repository;

    public ItemPedidoHandler() {
        this.repository = new ItemPedidoRepository(new ItemPedidoDao());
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
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
            HttpHelper.enviarStatus(exchange, 400);
        } catch (Exception e) {
            e.printStackTrace();
            HttpHelper.enviarStatus(exchange, 500);
        }
    }

    private void handleGet(HttpExchange exchange) throws IOException {
        String query = exchange.getRequestURI().getQuery();
        List<ItemPedido> itens;

        if (query != null && query.startsWith("id=")) {
            int id = Integer.parseInt(query.substring("id=".length()));
            Optional<ItemPedido> itemOpt = repository.buscarPorId(id);
            itens = itemOpt.map(Collections::singletonList).orElse(Collections.emptyList());
        } else if (query != null && query.startsWith("idPedido=")) {
            int idPedido = Integer.parseInt(query.substring("idPedido=".length()));
            itens = repository.buscarPorPedido(idPedido);
        } else {
            itens = repository.listarTodos();
        }

        HttpHelper.enviarJson(exchange, 200, itens);
    }

    private void handlePost(HttpExchange exchange) throws IOException {
        try (InputStreamReader reader = new InputStreamReader(exchange.getRequestBody(), StandardCharsets.UTF_8)) {
            ItemPedido novoItem = HttpHelper.GSON.fromJson(reader, ItemPedido.class);
            repository.salvar(novoItem);
            HttpHelper.enviarStatus(exchange, 201);
        }
    }

    private void handlePut(HttpExchange exchange) throws IOException {
        try (InputStreamReader reader = new InputStreamReader(exchange.getRequestBody(), StandardCharsets.UTF_8)) {
            ItemPedido dadosRecebidos = HttpHelper.GSON.fromJson(reader, ItemPedido.class);
            Optional<ItemPedido> itemOpt = repository.buscarPorId(dadosRecebidos.getIdItem());

            if (itemOpt.isEmpty()) {
                HttpHelper.enviarStatus(exchange, 404);
                return;
            }

            ItemPedido itemExistente = itemOpt.get();
            itemExistente.setIdPedido(dadosRecebidos.getIdPedido());
            itemExistente.setIdProduto(dadosRecebidos.getIdProduto());
            itemExistente.setQuantidade(dadosRecebidos.getQuantidade());
            itemExistente.setValorParcial(dadosRecebidos.getValorParcial());
            itemExistente.setObservacoes(dadosRecebidos.getObservacoes());

            boolean atualizado = repository.atualizar(itemExistente);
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
