package controller;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import dao.PagamentoDao;
import model.Pagamento;
import repository.PagamentoRepository;

import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class PagamentoHandler implements HttpHandler {

    private final PagamentoRepository repository;

    public PagamentoHandler() {
        this.repository = new PagamentoRepository(new PagamentoDao());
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
        List<Pagamento> pagamentos;

        if (query != null && query.startsWith("id=")) {
            int id = Integer.parseInt(query.substring("id=".length()));
            Optional<Pagamento> pagOpt = repository.buscarPorId(id);
            pagamentos = pagOpt.map(Collections::singletonList).orElse(Collections.emptyList());
        } else if (query != null && query.startsWith("idPedido=")) {
            int idPedido = Integer.parseInt(query.substring("idPedido=".length()));
            pagamentos = repository.buscarPorPedido(idPedido);
        } else {
            pagamentos = repository.listarTodos();
        }

        HttpHelper.enviarJson(exchange, 200, pagamentos);
    }

    private void handlePost(HttpExchange exchange) throws IOException {
        try (InputStreamReader reader = new InputStreamReader(exchange.getRequestBody(), StandardCharsets.UTF_8)) {
            Pagamento novoPagamento = HttpHelper.GSON.fromJson(reader, Pagamento.class);

            if (novoPagamento.getDataPagamento() == null) {
                novoPagamento.setDataPagamento(LocalDate.now());
            }

            repository.salvar(novoPagamento);
            HttpHelper.enviarStatus(exchange, 201);
        }
    }

    private void handlePut(HttpExchange exchange) throws IOException {
        try (InputStreamReader reader = new InputStreamReader(exchange.getRequestBody(), StandardCharsets.UTF_8)) {
            Pagamento dadosRecebidos = HttpHelper.GSON.fromJson(reader, Pagamento.class);
            Optional<Pagamento> pagOpt = repository.buscarPorId(dadosRecebidos.getIdPagamento());

            if (pagOpt.isEmpty()) {
                HttpHelper.enviarStatus(exchange, 404);
                return;
            }

            Pagamento pagExistente = pagOpt.get();
            pagExistente.setIdPedido(dadosRecebidos.getIdPedido());
            pagExistente.setValorPago(dadosRecebidos.getValorPago());
            pagExistente.setDataPagamento(dadosRecebidos.getDataPagamento());
            pagExistente.setComprovante(dadosRecebidos.getComprovante());

            boolean atualizado = repository.atualizar(pagExistente);
            HttpHelper.enviarStatus(exchange, atualizado ? 200 : 400);
        }
    }

    private void handleDelete(HttpExchange exchange) throws IOException {
        String query = exchange.getRequestURI().getQuery();

        if (query == null || !query.startsWith("id=")) {
            HttpHelper.enviarStatus(exchange, 400);
            return;
        }

        int id = Integer.parseInt(query.substring("id=".length()));
        boolean deletado = repository.deletar(id);
        HttpHelper.enviarStatus(exchange, deletado ? 200 : 404);
    }
}
