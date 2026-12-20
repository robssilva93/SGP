package controller;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import dto.PedidoDTO;
import facade.SgpFacade;
import model.StatusPedido;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class PedidoHandler implements HttpHandler {

    private final SgpFacade facade;

    public PedidoHandler(SgpFacade facade) {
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
        List<PedidoDTO> pedidos;

        if (query != null && query.startsWith("id=")) {
            int id = Integer.parseInt(query.substring("id=".length()));
            Optional<PedidoDTO> pedidoOpt = facade.buscarPorIdPedido(id);
            pedidos = pedidoOpt.map(Collections::singletonList).orElse(Collections.emptyList());

        } else if (query != null && query.startsWith("idCliente=")) {
            int idCliente = Integer.parseInt(query.substring("idCliente=".length()));
            pedidos = facade.buscarPorClientePedido(idCliente);

        } else if (query != null && query.startsWith("status=")) {
            String statusStr = query.substring("status=".length()).toUpperCase();
            pedidos = facade.buscarPorStatusPedido(StatusPedido.valueOf(statusStr).name());

        } else {
            pedidos = facade.listarTodosPedido();
        }

        HttpHelper.enviarJson(exchange, 200, pedidos);
    }

    private void handlePost(HttpExchange exchange) throws IOException {
        try (InputStreamReader reader = new InputStreamReader(exchange.getRequestBody(), StandardCharsets.UTF_8)) {
            PedidoDTO novoPedido = HttpHelper.GSON.fromJson(reader, PedidoDTO.class);

            if (novoPedido.getDataPedido() == null) {
                novoPedido.setDataPedido(LocalDate.now());
            }
            if (novoPedido.getValorPago() == null) {
                novoPedido.setValorPago(BigDecimal.ZERO);
            }

            facade.salvarPedido(novoPedido);
            HttpHelper.enviarStatus(exchange, 201);
        }
    }

    private void handlePut(HttpExchange exchange) throws IOException {
        try (InputStreamReader reader = new InputStreamReader(exchange.getRequestBody(), StandardCharsets.UTF_8)) {
            PedidoDTO dadosRecebidos = HttpHelper.GSON.fromJson(reader, PedidoDTO.class);
            Optional<PedidoDTO> pedidoOpt = facade.buscarPorIdPedido(dadosRecebidos.getIdPedido());

            if (pedidoOpt.isEmpty()) {
                HttpHelper.enviarStatus(exchange, 404);
                return;
            }

            PedidoDTO pedidoExistente = pedidoOpt.get();
            pedidoExistente.setIdPedido(dadosRecebidos.getIdPedido());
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

            // Repassa as listas vindas do React diretamente para a Facade/Service
            pedidoExistente.setItensPedido(dadosRecebidos.getItensPedido());
            pedidoExistente.setPagamentos(dadosRecebidos.getPagamentos());

            boolean atualizado = facade.atualizarPedido(pedidoExistente);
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
        boolean deletado = facade.deletarPedido(id);
        HttpHelper.enviarStatus(exchange, deletado ? 200 : 404);
    }
}