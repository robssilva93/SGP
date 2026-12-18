package controller;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import dao.PagamentoDao;
import dto.PagamentoDTO;
import facade.SgpFacade;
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

    private final SgpFacade facade;

    public PagamentoHandler(SgpFacade facade) {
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
        List<PagamentoDTO> pagamentos;

        if (query != null && query.startsWith("id=")) {
            int id = Integer.parseInt(query.substring("id=".length()));
            Optional<PagamentoDTO> pagOpt = facade.buscarPorIdPagamento(id);
            pagamentos = pagOpt.map(Collections::singletonList).orElse(Collections.emptyList());
        } else if (query != null && query.startsWith("idPedido=")) {
            int idPedido = Integer.parseInt(query.substring("idPedido=".length()));
            pagamentos = facade.buscarPorPedidoPagamento(idPedido);
        } else {
            pagamentos = facade.listarTodosPagamento();
        }

        HttpHelper.enviarJson(exchange, 200, pagamentos);
    }

    private void handlePost(HttpExchange exchange) throws IOException {
        try (InputStreamReader reader = new InputStreamReader(exchange.getRequestBody(), StandardCharsets.UTF_8)) {
            PagamentoDTO novoPagamento = HttpHelper.GSON.fromJson(reader, PagamentoDTO.class);

            if (novoPagamento.getDataPagamento() == null) {
                novoPagamento.setDataPagamento(LocalDate.now());
            }

            facade.salvarPagamento(novoPagamento);
            HttpHelper.enviarStatus(exchange, 201);
        }
    }

    private void handlePut(HttpExchange exchange) throws IOException {
        try (InputStreamReader reader = new InputStreamReader(exchange.getRequestBody(), StandardCharsets.UTF_8)) {
            PagamentoDTO dadosRecebidos = HttpHelper.GSON.fromJson(reader, PagamentoDTO.class);
            Optional<PagamentoDTO> pagOpt = facade.buscarPorIdPagamento(dadosRecebidos.getIdPagamento());

            if (pagOpt.isEmpty()) {
                HttpHelper.enviarStatus(exchange, 404);
                return;
            }

            PagamentoDTO pagExistente = pagOpt.get();
            pagExistente.setIdPedido(dadosRecebidos.getIdPedido());
            pagExistente.setValorPago(dadosRecebidos.getValorPago());
            pagExistente.setDataPagamento(dadosRecebidos.getDataPagamento());
            pagExistente.setComprovante(dadosRecebidos.getComprovante());

            boolean atualizado = facade.atualizarPagamento(pagExistente);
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
        boolean deletado = facade.deletarPagamento(id);
        HttpHelper.enviarStatus(exchange, deletado ? 200 : 404);
    }
}
