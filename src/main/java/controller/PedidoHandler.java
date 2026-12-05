package controller;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import connectionFactory.ConnectionFactory;
import dao.PedidoDao;
import model.Pedido;
import model.StatusPedido;
import repository.PedidoRepository;
import dao.ItemPedidoDao;
import dao.PagamentoDao;
import dao.PedidoDao;

import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class PedidoHandler implements HttpHandler {

    private final PedidoRepository repository;

    public PedidoHandler() {
        Connection conn = ConnectionFactory.getConnection();
        this.repository = new PedidoRepository(
                new PedidoDao(conn),
                new ItemPedidoDao(conn),
                new PagamentoDao(conn)
        );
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
        List<Pedido> pedidos;

        if (query != null && query.startsWith("id=")) {
            int id = Integer.parseInt(query.substring("id=".length()));
            Optional<Pedido> pedidoOpt = repository.buscarPorId(id);
            pedidos = pedidoOpt.map(Collections::singletonList).orElse(Collections.emptyList());

        } else if (query != null && query.startsWith("idCliente=")) {
            int idCliente = Integer.parseInt(query.substring("idCliente=".length()));
            pedidos = repository.buscarPorCliente(idCliente);

        } else if (query != null && query.startsWith("status=")) {
            String statusStr = query.substring("status=".length()).toUpperCase();
            pedidos = repository.buscarPorStatus(StatusPedido.valueOf(statusStr).name());

        } else {
            pedidos = repository.listarTodos();
        }

        HttpHelper.enviarJson(exchange, 200, pedidos);
    }

    private void handlePost(HttpExchange exchange) throws IOException {
        try (InputStreamReader reader = new InputStreamReader(exchange.getRequestBody(), StandardCharsets.UTF_8)) {
            Pedido novoPedido = HttpHelper.GSON.fromJson(reader, Pedido.class);

            if (novoPedido.getDataPedido() == null) {
                novoPedido.setDataPedido(LocalDate.now());
            }
            if (novoPedido.getValorPago() == null) {
                novoPedido.setValorPago(BigDecimal.ZERO);
            }

            repository.salvar(novoPedido);
            HttpHelper.enviarStatus(exchange, 201);
        }
    }

    private void handlePut(HttpExchange exchange) throws IOException {
        try (InputStreamReader reader = new InputStreamReader(exchange.getRequestBody(), StandardCharsets.UTF_8)) {
            Pedido dadosRecebidos = HttpHelper.GSON.fromJson(reader, Pedido.class);
            Optional<Pedido> pedidoOpt = repository.buscarPorId(dadosRecebidos.getIdPedido());

            if (pedidoOpt.isEmpty()) {
                HttpHelper.enviarStatus(exchange, 404);
                return;
            }

            Pedido pedidoExistente = pedidoOpt.get();
            pedidoExistente.setIdCliente(dadosRecebidos.getIdCliente());
            pedidoExistente.setIdFuncionario(dadosRecebidos.getIdFuncionario());
            pedidoExistente.setDataAgendada(dadosRecebidos.getDataAgendada());
            pedidoExistente.setHoraAgendada(dadosRecebidos.getHoraAgendada());
            pedidoExistente.setValorTotal(dadosRecebidos.getValorTotal());
            pedidoExistente.setValorPago(dadosRecebidos.getValorPago());
            pedidoExistente.setStatus(dadosRecebidos.getStatus());
            pedidoExistente.setTipoAtendimento(dadosRecebidos.getTipoAtendimento());
            pedidoExistente.setEndereco(dadosRecebidos.getEndereco());
            pedidoExistente.setDetalhesEspecificos(dadosRecebidos.getDetalhesEspecificos());

            boolean atualizado = repository.atualizar(pedidoExistente);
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
